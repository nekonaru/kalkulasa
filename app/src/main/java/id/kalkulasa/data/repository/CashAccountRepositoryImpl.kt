package id.kalkulasa.data.repository

import id.kalkulasa.data.local.KalkulasaDatabase
import id.kalkulasa.data.local.entity.CashAccountEntity
import id.kalkulasa.domain.model.CashAccount
import id.kalkulasa.domain.repository.CashAccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CashAccountRepositoryImpl @Inject constructor(
    private val db: KalkulasaDatabase,
    private val deviceId: String,
) : CashAccountRepository {

    override fun observeActive(): Flow<List<CashAccount>> =
        db.cashAccountDao().observeActive().map { rows ->
            rows.map { CashAccount(it.id, it.nama, it.saldoAwal) }
        }

    override suspend fun add(nama: String, saldoAwal: Long): Result<Unit> = runCatching {
        require(nama.isNotBlank()) { "Nama kas wajib diisi" }
        db.cashAccountDao().upsert(
            CashAccountEntity(
                id = RepositorySupport.newId(), nama = nama.trim(),
                saldoAwal = saldoAwal.coerceAtLeast(0L), aktif = true,
                updatedAt = RepositorySupport.now(), deviceId = deviceId,
            ),
        )
        RepositorySupport.log(db.changeLogDao(), "cash_account", nama, "INSERT")
    }
}
