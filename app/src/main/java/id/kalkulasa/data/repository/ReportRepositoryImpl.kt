package id.kalkulasa.data.repository

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import dagger.hilt.android.qualifiers.ApplicationContext
import id.kalkulasa.R
import id.kalkulasa.core.util.DateFormatter
import id.kalkulasa.core.util.RupiahFormatter
import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.domain.model.PeriodReport
import id.kalkulasa.domain.repository.ReportRepository
import id.kalkulasa.domain.usecase.HitungHppUseCase
import java.io.ByteArrayOutputStream
import java.util.Locale
import javax.inject.Inject

class ReportRepositoryImpl @Inject constructor(
    private val db: KalkulasaDatabase,
    @ApplicationContext private val context: Context,
) : ReportRepository {

    override suspend fun reportBetween(from: Long, to: Long): PeriodReport {
        val omzet = db.saleDao().sumRevenueBetween(from, to)
        val hpp = db.saleDao().sumCogsBetween(from, to)
        val pengeluaran = db.expenseDao().sumBetween(from, to)
        val labaKotor = HitungHppUseCase.grossProfit(omzet, hpp)
        val labaBersih = HitungHppUseCase.netProfit(labaKotor, pengeluaran)
        val jumlahTransaksi = db.saleDao().countBetween(from, to)
        val inventoryValue = db.productDao().inventoryValue()
        return PeriodReport(
            omzet = omzet,
            hpp = hpp,
            pengeluaran = pengeluaran,
            labaKotor = labaKotor,
            labaBersih = labaBersih,
            marginPersen = HitungHppUseCase.marginPercent(labaBersih, omzet),
            jumlahTransaksi = jumlahTransaksi,
            nilaiPersediaan = inventoryValue,
        )
    }

    override suspend fun exportCsv(from: Long, to: Long): String {
        val sales = db.saleDao().getBetween(from, to).filter { it.status == "SELESAI" }
        val builder = StringBuilder()
        builder.append("Waktu,Status,Metode bayar,Subtotal,Diskon,Total\n")
        sales.forEach { sale ->
            builder.append(DateFormatter.formatDateTime(sale.waktu)).append(',')
                .append(sale.status).append(',')
                .append(sale.metodeBayar).append(',')
                .append(sale.subtotal).append(',')
                .append(sale.diskon).append(',')
                .append(sale.total).append('\n')
        }
        return builder.toString()
    }

    override suspend fun exportPdfBytes(from: Long, to: Long): ByteArray {
        val profile = db.businessProfileDao().getProfile()
        val report = reportBetween(from, to)
        val topProducts = db.saleDao().topProductsBetween(from, to, 5)

        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4 at 72dpi
        val page = document.startPage(pageInfo)
        val canvas = page.canvas
        val title = Paint().apply { textSize = 22f; isFakeBoldText = true; color = 0xFF0F4C5C.toInt() }
        val heading = Paint().apply { textSize = 14f; isFakeBoldText = true; color = 0xFF0F4C5C.toInt() }
        val body = Paint().apply { textSize = 12f; color = 0xFF0A2A33.toInt() }
        val muted = Paint().apply { textSize = 10f; color = 0xFF5A6B70.toInt() }

        var y = 60f
        canvas.drawText(context.getString(R.string.app_name), 40f, y, title)
        y += 24f
        canvas.drawText(profile?.namaUsaha ?: context.getString(R.string.report_business_fallback), 40f, y, body)
        y += 18f
        canvas.drawText(
            context.getString(
                R.string.report_period,
                DateFormatter.formatDayMonthYear(from),
                DateFormatter.formatDayMonthYear(to),
            ),
            40f, y, muted,
        )
        y += 34f
        canvas.drawText(context.getString(R.string.report_profit_heading), 40f, y, heading)
        y += 24f
        val rows = listOf(
            context.getString(R.string.report_omzet) to RupiahFormatter.format(report.omzet),
            context.getString(R.string.report_cogs) to RupiahFormatter.format(report.hpp),
            context.getString(R.string.report_gross_profit) to RupiahFormatter.format(report.labaKotor),
            context.getString(R.string.report_operational_expense) to RupiahFormatter.format(report.pengeluaran),
            context.getString(R.string.report_net_profit) to RupiahFormatter.format(report.labaBersih),
            context.getString(R.string.report_margin) to String.format(Locale.getDefault(), "%.1f%%", report.marginPersen),
            context.getString(R.string.report_transaction_count) to report.jumlahTransaksi.toString(),
            context.getString(R.string.report_inventory_value) to RupiahFormatter.format(report.nilaiPersediaan),
        )
        rows.forEach { (label, value) ->
            canvas.drawText(label, 40f, y, body)
            canvas.drawText(value, 400f, y, body)
            y += 22f
        }
        y += 14f
        canvas.drawText(context.getString(R.string.report_top_products), 40f, y, heading)
        y += 22f
        if (topProducts.isEmpty()) {
            canvas.drawText(context.getString(R.string.report_no_sales), 40f, y, body)
        } else {
            topProducts.forEach { product ->
                canvas.drawText(
                    context.getString(
                        R.string.report_sold_suffix,
                        "${product.namaProduk} - ${DateFormatter.formatQty(product.qty)}",
                    ),
                    40f, y, body,
                )
                y += 20f
            }
        }
        y = 800f
        canvas.drawText(context.getString(R.string.report_footer), 40f, y, muted)
        document.finishPage(page)
        val out = ByteArrayOutputStream()
        document.writeTo(out)
        document.close()
        return out.toByteArray()
    }

    override suspend fun shareText(from: Long, to: Long): String = buildString {
        val profile = db.businessProfileDao().getProfile()
        val report = reportBetween(from, to)
        appendLine("Laporan ${profile?.namaUsaha ?: "Usaha"}")
        appendLine("Periode ${DateFormatter.formatDayMonthYear(from)} - ${DateFormatter.formatDayMonthYear(to)}")
        appendLine()
        appendLine("Omzet: ${RupiahFormatter.format(report.omzet)}")
        appendLine("Modal per barang terjual: ${RupiahFormatter.format(report.hpp)}")
        appendLine("Laba kotor: ${RupiahFormatter.format(report.labaKotor)}")
        appendLine("Pengeluaran operasional: ${RupiahFormatter.format(report.pengeluaran)}")
        appendLine("Untung bersih: ${RupiahFormatter.format(report.labaBersih)}")
        appendLine("Margin: ${String.format(java.util.Locale.forLanguageTag("id-ID"), "%.1f%%", report.marginPersen)}")
        appendLine("Jumlah transaksi: ${report.jumlahTransaksi}")
    }
}
