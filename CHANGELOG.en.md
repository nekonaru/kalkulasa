# Changelog

## v10.0.0

Senja Lumbung: a new visual identity for Kalkulasa with burnt coral as the action color, deep teal ink for heroes, and livelier motion.

### New features

- **Senja Lumbung palette.** Burnt coral replaces teal as the primary color for buttons and the cashier, deep teal becomes the secondary color and hero surface, warm paper stays the canvas, and dark mode uses warm brown with a bright coral accent. Main text contrast is verified above 4.5:1 in light and dark mode.
- **Floating dark navigation dock.** Five tabs now live in a dark ink capsule; the active tab gets a filled coral capsule with bright icon and label, and scales up with an expressive spring, with the haptic tick kept from before.
- **Home hero with lumbung rings.** The hero surface uses a three-stop gradient from teal ink to deep blue, concentric coral rings in the top right corner, a sunset marker dot, asymmetric corners, revenue counting up with animation, and the net profit pill kept readable as text.
- **Staggered entrance on Home.** Greeting, backup banner, hero, stats, quick actions, target, health score, receivables, and trend enter in turn with fade, an 18dp rise, and scale from 0.97, then stop completely under reduced motion.
- **Pulsing cashier bar.** The cashier bar total briefly scales up with a spring each time an item is added, with the same asymmetric corners as other cards.
- **Sunset home screen widget.** The widget card uses a warm paper background with a stroke, a coral Cashier button with bright text, and a sand Stock button with ink text.

### Improvements

- **Expressive shapes across the app.** Card radii grow to 28dp with a calmer bottom start corner, the search field becomes a 20dp squircle, icon medallions become 35 percent squircles, and the settings button follows the same profile.
- **Shared components refreshed.** StatCard gains a coral, amber, and teal gradient accent at the top; section headers use a vertical gradient bar; cards use the brightest surface with a softer border; selected filter chips follow coral; bar charts use 14dp corners and the donut uses a 30px stroke.
- **Bar chart color roles swap.** Unselected bars use coral and the selected bar uses teal, still with the selected day summary as text for TalkBack.
- **Component screenshot goldens updated** so they stay an accurate visual reference.

## v9.9.0

A fresh face for Kalkulasa: design system, navigation and main screens renewed.

### New features

- **Updated Lumbung design system.** The teal, cream and amber palette is recalibrated for light and dark mode, with a more expressive type scale, tabular figures, softer card radii and spring-based motion tokens.
- **Floating navigation dock.** Five tabs live in a capsule dock with an animated selection indicator, gently scaling icons, a haptic tick, tab semantics for TalkBack, and the tablet rail kept intact.
- **New bento Home.** A gradient revenue hero with a seven-day sparkline and net profit pill, stat cards, compact quick actions, targets with gradient progress bars, a business health score ring, receivables summary, trend chart with a profit line and ranked best sellers.
- **Livelier Finance and Reports.** Cash balance sits on a gradient hero with receivable and payable chips, the finance menu uses icon medallions and badges, the profit and loss report highlights net profit and margin, and the reports page now scrolls.
- **New onboarding and lock screen.** The brand mark is drawn as a Compose vector, entrance animations are staggered, a local data privacy note is shown, and a subtle shake marks a wrong PIN.
- **Gradient cashier summary bar** with a large total and a contrasting pay button.

### Improvements

- **Shared components redesigned.** Cards, list rows, chips, shimmer skeletons, empty states, error states, bar charts and donut charts now use amber accents, hairline borders and motion that respects reduced motion.
- **Component screenshot goldens updated** so they stay an accurate visual reference.

## v9.8.0

Kalkulasa test coverage and display tidiness refinement.

### Improvements

- **Unit tests for the six remaining use cases.** Deposit (clamped remainder, totals, withdrawal validation), Member (tiers, per-tier discount, non-positive subtotal), Loyalty points (floor per thousand, negative total), Advanced finance (budget percentage capped at 100, cash difference, status), Advanced promotion (nominal/percent vouchers with caps, wholesale price, 11 percent VAT, voucher validation), and Receipt (header, items, decimal quantity, discount line, payment labels).
- **Old duplicate tests merged.** `V3PromosiUseCaseTest` is removed because its content is fully covered by the three more thorough new tests.
- **Tidier empty state.** The body text is no longer rendered when empty.
- **Animated Stock list.** Product rows animate placement when the filter or data changes, consistent with other lists.

## v9.7.0

Kalkulasa history search refinement.

### New features

- **Search in Sales History.** The search field filters history by transaction ID or payment method directly in the database through Paging 3, debounced by 150ms. The period revenue total hides while a search is active so it does not mislead.

### Improvements

- **Paged search query in the DAO**, so thousands of transactions still load in pages of 30 instead of all at once.

## v9.6.0

Kalkulasa interaction and composition performance refinement.

### New features

- **Pull to refresh on Home.** Pulling the list down reloads the summary, trend and balance; the indicator hides as soon as a new state arrives.

### Improvements

- **Compose stability configuration.** Immutable domain models (Product, Sale, Customer, and more) are declared stable through `compose-stability.conf`, reducing needless recomposition on the screens that use them.
- **Animated Finance history.** History rows now animate placement when the list changes, consistent with the other lists.

## v9.5.0

Second closing phase of Kalkulasa Alive and Smooth: live badges and localization.

### New features

- **Receivable and payable badges in the Finance hub.** The Receivables and Payables menu cards show the unpaid total in rupiah when it is above zero, straight from the existing DAO flows.

### Improvements

- **The barcode label is now a resource**, consistent with the rest of the app strings.
- **Baseline Profile regenerated through a Gradle Managed Device** with the hardened generator: 2,473 KB, shipping in the release APK.

## v9.4.0

Closing phase of Kalkulasa Alive and Smooth: accessibility audit.

### Improvements

- **Section headers become semantic headings.** TalkBack can jump between sections across the whole app.
- **Stat cards read as one unit.** Label and value are announced together in a single focus instead of two.
- **Content types on lazy lists.** The cashier grid and sales history tag their content type so Compose reuses composition more efficiently while scrolling.

## v9.3.0

Adaptive phase of Kalkulasa Alive and Smooth.

### New features

- **Stock master-detail on wide screens.** At 840dp and above, the product list sits on the left and the selected product detail is always visible on the right; phones keep the bottom sheet. The detail body is reused by both.
- **Large-font screenshot.** StatCard is captured at font scale 1.3x as evidence that text is not clipped when the user enlarges fonts.

### Improvements

- **Adaptive Finance grid.** Columns now follow screen width with a minimum of 160dp per card, so tablets show more than two columns while phones stay at two.

## v9.2.0

Closing phase of Kalkulasa Alive and Smooth: onboarding, screenshot tests, and profile.

### New features

- **Onboarding shows the core benefits.** Three icon rows explain the cashier with automatic stock deduction, stock-in with automatic cost, and profit plus cash balance reports.
- **Screenshot tests widened.** The bar chart, the dark-mode composition donut, and the error and empty states now have reference PNGs verified on every unit test, next to the light/dark StatCard and shared fields.

### Improvements

- **More robust Baseline Profile generator**: UI nodes are re-found through `Until.findObject` right before clicking, avoiding `StaleObjectException` when a navigation transition replaces the UI. The shipped Baseline Profile stays the last successful generation.

## v9.1.0

Phase 2 of Kalkulasa Alive and Smooth: trimmed daily flows.

### New features

- **Home quick actions.** Pro mode now has a Cashier, Stock, and Finance action row below the greeting, alongside the Warung mode big sell button.
- **Quick tender chips in the cashier.** Tendered amount gets 20k, 50k, and 100k chips besides the Exact cash button.
- **Stock filters.** The Products tab can now be filtered to All, Low stock, and Archived right on screen.
- **Finance menu search.** A search field filters the 28 entry points by label, and group headers only appear when they have results.

## v9.0.0

Phase 1 of Kalkulasa Alive and Smooth: visual identity and motion choreography.

### New features

- **Skeleton loading.** Lists now use theme-following pulsing placeholder rows (`KalkulasaSkeletonList`), static under reduced motion.
- **Touchable trend chart.** Tap a column to select a day, the selected column is highlighted, and the selected-day summary appears below the chart as its TalkBack description.
- **Animated donut.** Expense composition sweeps in when the period changes and appears in full instantly under reduced motion.

### Improvements

- **Tabular numbers in every text style.** Amounts and counts no longer change width as values update.
- **Shared states on Home and History.** The Home error uses `KalkulasaErrorState`, chips use catalog components, and initial history loading uses skeletons.
- **Touchable Reports bar chart** with a selected-point value summary.
- **Concentric-ring empty-state illustration** in theme colors.

## v8.4.0

Closing release of Kalkulasa Alive: product detail, undo, field migration, and screenshot tests.

### New features

- **Product detail as a bottom sheet.** Tapping a product in Stock now opens a sheet with stock, minimum stock, buy/sell/wholesale prices, and barcode, with Edit, Stock in, and Archive/Restore actions.
- **Product archive undo.** Archiving or restoring a product shows a snackbar with an Undo action that restores the previous state.
- **Component screenshot tests.** Roborazzi records light/dark StatCards and the shared fields layout as reference PNGs under `src/test/screenshots`, verified on every unit test run. Tests use a stub Application so production SQLCipher never loads on the JVM.
- **Baseline Profile regenerated via Gradle Managed Device**: 2,464 KB including the latest product detail and shared field code, shipped in the release APK.

### Improvements

- **AmountField migration widened.** Buy price, sell price, and wholesale price fields in the product dialog now use the same shared component as Finance, Receivables, and Payables.

## v8.3.0

Closing phase of Kalkulasa Alive: full-flow tests and reproducible profile generation.

### Improvements

- **Smoke tests now cover the Finance flow.** From home, the test opens the Finance tab, scrolls the grouped menu grid, opens Receivables, and proves the Receivables screen appears. Eight instrumented tests in total.
- **Baseline Profile generation uses a Gradle Managed Device.** The baselineprofile module now uses the managed pixel6Api35 device (AGP 8.13 allDevices.register) and no longer depends on whichever emulators are running on the host.
- **Baseline Profile regenerated.** The latest 2,473 KB profile (23,933 lines) includes the startup code, cashier search, and all-tab journeys, and ships in the release APK.

## v8.2.0

Phase 3 of Kalkulasa Alive: report charts and shared field migration.

### New features

- **Revenue trend chart in Reports.** The report period now shows an animated daily bar chart based on the selected period data, with a total description for TalkBack.
- **Expense composition donut in Statements.** The Categories tab now opens with a donut diagram and percentage legend before the detailed list.
- **Shared amount fields in Receivables and Payables.** Add and pay flows for receivables and payables now use the same `AmountField` as Finance.

### Improvements

- **Stock search uses the shared SearchField** with a built-in search icon.
- **Period chips and report states use catalog components.** Reports and sales history now consistently use `KalkulasaChipRow`, `KalkulasaFilterChip`, `KalkulasaLoadingState`, and `KalkulasaErrorState`.
- **Daily trend repository for arbitrary periods.** `dailyPointsBetween` serves Reports for every period, including this month.

## v8.1.0

Phase 2 of Kalkulasa Alive: compact cashier and grouped Finance hub.

### Improvements

- **Compact cashier is now full-screen for products.** The product grid takes the full screen height and the cart moves to a sticky total summary bar at the bottom, which opens payment as a bottom sheet. The summary row itself is tappable to open the same sheet.
- **Two-pane threshold aligned to 600dp.** Screens 600dp wide or more use permanent two panes, matching the navigation rail threshold.
- **Grouped Finance hub.** The 28 entry points are now split into Operations, People, Partners, and More with section headers, and their cards use the shared components.
- **Payment sheet closes itself after saving.** After a successful sale, the cashier bottom sheet closes and the receipt dialog appears.

## v8.0.0

Phase 1 of Kalkulasa Alive: shared component catalog and motion system.

### New features

- **New shared components.** `KalkulasaCard`, `KalkulasaListRow`, `AmountField` (built-in Rp prefix and digit filtering), `SearchField`, `KalkulasaFilterChip`, `KalkulasaChipRow`, `KalkulasaLoadingState`, and `KalkulasaErrorState` now live in the component package and are used by the Finance, Cashier, and Sales History screens.
- **Ringed empty-state illustration.** The icon halo now includes two concentric rings in theme colors.
- **Direction-aware navigation transitions.** Tab changes follow destination order (forward from the right, back from the left) for both enter and pop, still skipped under reduced motion.
- **Animated list items.** The cashier product grid and sales history list animate item placement when results change.
- **Cashier haptics.** Adding a product triggers light haptics, and the receipt dialog shows a success check that springs in.

### Improvements

- **Touchable animated trend chart.** Bars grow when data changes, the selected column is highlighted in the secondary color, tapping a column updates the selected-day summary, and the TalkBack description follows the selection. Reduced motion shows the full chart instantly.
- **Finance FAB shrinks on scroll.** The add-expense button collapses to a compact icon once the list moves and expands again at the top.
- **Sales history uses shared states.** Period chips, loading, and error now use the same catalog components as other screens.

## v7.14.0

Kalkulasa Smooth toolchain refinement.

### Improvements

- **Android Gradle Plugin 8.13.2.** Upgraded from 8.7.3 to the latest stable 8.x line, with official compile SDK 36 support so the `suppressUnsupportedCompileSdk` bypass is no longer needed and has been removed.
- **Gradle wrapper 8.13.** Upgraded from 8.9 to 8.13 to match the new AGP.
- **Benchmark/Macrobenchmark 1.3.4.** The baselineprofile plugin and macrobenchmark library move up one patch from 1.3.3.
- **README** now states building from source requires Android SDK API 36.

## v7.13.0

Kalkulasa Smooth platform target refinement.

### Improvements

- **Android 16 (API 36) target.** Compile SDK and target SDK are now 36 in both the app and baselineprofile modules, with build-tools 36.0.0. The `OldTargetApi` lint warning is gone.
- **CI and release install SDK 36.** Workflows install platform-tools, the android-36 platform, and build-tools 36.0.0 before building, so the bump is consistent everywhere.
- **Baseline Profile still ships** and native libraries are verified 16KB page aligned on the API 36 target APK.

## v7.12.0

Kalkulasa Smooth build and profile refinement.

### Improvements

- **Test dependencies move into the version catalog.** Four androidTest dependencies that were still string literals now use `libs.versions.toml`, bumped to the latest stable versions: ext-junit 1.3.0, runner 1.7.0, and espresso-core 3.7.0.
- **The baselineprofile module uses the same catalog** for runner and ext-junit.
- **Bundle language split disabled.** Bundle configuration turns off per-language splits because language switching happens at runtime and distribution uses a single APK.

## v7.11.0

Kalkulasa Smooth backup streaming and i18n refinement.

### Improvements

- **Backups now export by streaming.** JSON is written table by table directly to the destination stream (MediaStore Downloads or the app file), without building the whole JSONObject and backup string in memory. The file format is unchanged and older versions can still restore it.
- **Failed backups clean up.** If an export fails midway, the pending MediaStore entry is deleted and the user gets an error message instead of a truncated file.
- **Remaining counted strings are plurals.** Customer points and visits labels, loaded previous sale, skipped import rows, supplier frequency, and months ago now use `<plurals>`. Lint `PluralsCandidate` warnings drop from 12 to 0.
- **Backup round-trip is instrumented-tested.** An emulator test exports a populated database through the stream and restores it into a fresh database, then verifies the content.

## v7.10.0

Kalkulasa Smooth i18n, launcher icon, and cold-start path refinement.

### Improvements

- **Counted strings are now plurals.** Widget low stock, days since the last backup, stock-take results, and imports (preview and done) use `<plurals>` with correct English singulars ("1 product", "1 day"). Lint `PluralsCandidate` warnings drop from 22 to 12.
- **Launcher icons in the right bucket.** The 432px foreground and monochrome icons move from plain `drawable` to `drawable-xxxhdpi`, per the adaptive icon specification. The `IconLocation` lint warning is gone.
- **Root cold start is parallelized.** Business profile and PIN status reads now run concurrently, shortening splash time.
- **Home settings read once.** Home refresh reads warung mode and widget selection in a single DataStore snapshot instead of two reads.

## v7.9.0

Kalkulasa Smooth threading and resource hygiene refinement.

### Improvements

- **Data Tools CSV exports leave the main thread.** CSV building now runs on the Default dispatcher and file writing on the IO dispatcher, so large catalog exports no longer freeze the UI.
- **Unused resources removed.** 31 strings and 2 colors reported unused by lint are deleted from both languages and colors.xml.
- **Instrumented receivable and payable payment tests.** Receivables: partial payments record, overpayment is rejected without changing the balance, and full settlement closes it. Payables: overpayment is rejected without a history row, and a valid payment writes a `payable_payment` row.
- **Six instrumented tests in total**, covering migration, transaction search, sale-cancel, payments, and UI smoke.

## v7.8.0

Kalkulasa Smooth testing and accessibility refinement.

### New features

- **Finance shortcut.** The launcher shortcut and `kalkulasa://finance` deep link now open the Finance tab, completing Cashier, Stock and Reports.
- **Trend chart is TalkBack friendly.** The trend canvas carries a content description with the 7-day revenue total in rupiah format.

### Testing improvements

- **Sale and cancellation integration test.** An emulator instrumented test runs a real recordSale with voucher and deposit, then proves cancellation restores stock, voucher quota and customer deposit, and marks the sale cancelled.
- **Four instrumented tests now green on two emulators**: schema migration, transaction search, sale-cancel, and UI smoke.
- **Baseline Profile regenerated**: 2,492 KB including the latest Home chart path.
- **Native libraries verified 16KB aligned.** All 12 `.so` files in the release APK pass the 16KB page alignment check for Android 15 devices.

## v7.7.0

Kalkulasa Smooth search semantics refinement.

### Improvements

- **Cashier search results are merged from two sources.** FTS only matches token prefixes, so results are now the union of FTS hits and the SQL substring query without duplicates, still pinned first. The old in-memory filter is only a last resort and also covers partial barcodes.
- **Cashier search rules are unit tested.** Merging, deduplication, ordering, the result cap and the fallback moved to `CashierSearchUseCase` with five unit tests.
- **Global transaction search is now bounded SQL.** Search in Data Tools no longer loads the latest 500 transactions into memory on every query; the DAO matches ID or payment method directly in the database with a limit of 20.
- **Instrumented transaction search test.** The new query is covered by an emulator test for payment method, ID fragment, newest-first ordering and the limit.
- **Baseline Profile regenerated** with typing in the cashier search. The latest 2,506 KB profile ships in the release APK.

## v7.6.0

Kalkulasa Smooth cashier search and UI testing refinement.

### Improvements

- **Cashier product search uses FTS.** Typed queries now go through the `product_fts` index with a 150ms debounce instead of filtering the whole active catalog in memory on every keystroke. Results stay pinned-first, and the old substring search remains as fallback when FTS returns nothing.
- **First UI smoke test.** A Compose instrumented test launches MainActivity and proves the app reaches onboarding or home, then that the Cashier tab opens. Both catalog tests are now green on an emulator.
- **Baseline Profile regenerated.** The latest 2,481 KB profile includes the cashier search changes and ships in the release APK.

### Testing note

The smoke test accepts both emulator starting states: fresh onboarding (the Start button sits below the fold of the form) or a home screen with an existing profile. Both pass on two API 35 emulators.

## v7.5.0

Kalkulasa Smooth measurement and control refinement.

### New features

- **Biometric unlock switch.** In Security settings, users can turn off the fingerprint/face offer on the PIN screen. The PIN stays the primary way in.
- **Wider Baseline Profile journeys.** The generator now visits every tab (Cashier, Stock, Finance, Reports, Home), not just startup and Cashier.
- **Measurable startup benchmark.** The `StartupBenchmarks` class (Macrobenchmark, cold start, 5 iterations) is now available for repeated measurement on physical devices.
- **CI compiles the baselineprofile module.** Generator and benchmark changes are caught earlier.

### Improvements

- **Home fully drawn is reported.** `ReportDrawnWhen` marks Home ready after the initial load finishes, so profiles and startup metrics include that async path.
- **History scroll position survives.** A resume refresh no longer resets the position; the top is only used when the period changes.
- **Consistent screen typography.** The last inline font sizes on the cashier pay button and chart labels are replaced by theme styles.

## v7.4.0

Kalkulasa Smooth architecture refinement: typed navigation, Baseline Profile, and a fresh-install FTS fix.

### New features

- **Type-safe navigation for every route.** All 44 destinations now use `@Serializable` objects and data classes (`navigate(HomeRoute)`, `composable<CashierRoute>`), replacing string constants. Supplier detail uses `SupplierDetailRoute(supplier)`.
- **Official Baseline Profile.** The `:baselineprofile` module with Macrobenchmark generates a startup profile from real journeys (launch, onboarding, Home, Cashier). The 1,810 KB profile now ships in the release APK as `assets/dexopt/baseline.prof`.
- **ProfileInstaller in the app.** The profile installs automatically on user devices.

### Bug fixes

- **FTS now exists on fresh installs.** The `product_fts` and `customer_fts` virtual tables were previously created only by the 20 to 21 migration, so fresh v21 installs did not have them and search only ran through the fallback. `FTS_CALLBACK` now ensures the tables and triggers exist on every database open, including healing older databases.
- **Root state without route strings.** `RootState.Ready` carries a `needsOnboarding` boolean; the NavHost picks the matching typed start destination.
- **The migration instrumented test is now genuinely green on an emulator**, including checks for all six FTS triggers.

## v7.3.0

Further Kalkulasa Smooth refinement: finance hub, paging, live widget, and locale.

### New features

- **Finance menu is now a two-column grid.** Twenty-eight entry points are grouped as compact icon cards instead of text buttons stacked inside the balance card.
- **Sales history uses Paging 3.** Pages of 30 transactions load incrementally from Room, with loading, error and retry states for the initial load and following pages.
- **Live-data widget.** The home widget shows today revenue and the low-stock count from a cache refreshed on every home refresh.
- **Reactive deep links.** Shortcuts and widget actions tapped while the app is already running or still locked now open the correct tab.
- **Dates follow the app language.** Month names and decimal numbers use the locale setting; currency stays IDR.

### Improvements

- **Balance card only holds balance and capital actions.** Financial history is directly visible below the menu without scrolling past dozens of buttons.
- **Period revenue is computed by the database.** History totals no longer depend on pages already loaded.
- **Widget updates instantly.** Every home refresh broadcasts an update to placed widgets.

## v7.2.0

Kalkulasa Smooth refinement: remaining consistency, adaptivity, and unlock security.

### New features

- **Biometric unlock.** On the PIN screen, a biometric button appears when the device supports enrolled fingerprint or face. The PIN remains the fallback and is unchanged.
- **Adaptive navigation.** Screens 600dp wide or more use a navigation rail on the left; phones keep the bottom navigation bar.
- **Unit-tested backup reminder logic.** Backup age calculation moved to the domain layer with unit test coverage.

### Improvements

- **Standard back arrow on every screen.** The last 12 screens that used a text button now use the same arrow.
- **Official home widget chip labels.** Summary, health, trend, best sellers and target labels now use string resources and scroll when narrow.
- **Settings read directly during home refresh.** Avoids stale initial values on the first cold start.
- **Shift and pro finance lists are now lazy.** Rows load keyed on demand instead of all at once.
- **Typed supplier detail argument.** Navigation uses a StringType `navArgument` instead of manual encoding.
- **Product pin button touch target is 48dp.** Follows the accessibility standard.
- **Shared components use spacing tokens.** Redundant font weight overrides removed.

## v7.1.0

Next phases of Kalkulasa Smooth: motion, performance, flows, native and accessibility.

### New features

- **Central motion.** Duration and easing tokens in `KalkulasaMotion`, slide and fade transitions between screens, animated stat values, animated change display in the cashier, and press feedback on product cards.
- **Reduced motion respected.** Every animation is skipped when the user turns system animations off.
- **App shortcuts.** Cashier, Stock and Reports shortcuts from the launcher.
- **`kalkulasa://` deep links.** Open the cashier, stock or reports tab directly, including after the PIN lock is unlocked.
- **Widget quick actions.** Cashier and Stock buttons right on the home widget.
- **Home backup reminder.** Appears when data was never backed up or the last backup is older than seven days.
- **Predictive back.** Back navigation follows the system gesture on Android 13 and above.

### Improvements

- **Home refresh no longer stacks.** Only one refresh runs at a time, and only visible widgets are loaded.
- **Lighter trend chart.** Text measurement and the maximum value are cached per data set.
- **Widget chips fully work.** Health, trend and best sellers now really follow the chip selection.
- **Standard back arrow on 25 screens**, replacing the text "Kembali" button.
- **Splash without a second loading screen.** Splash waits until the root state is resolved.

### Accessibility

- Kasbon icon and employee date arrows now have spoken labels.
- Edit and delete category labels fixed.

## v7.0.0

Phase 1 of Kalkulasa Smooth: design system.

### Improvements

- **Semantic colors now respect dark theme.** Success, danger and amber are read from an extended color scheme, so 15 screens adapt to dark mode automatically without raw color values.
- **Central shape scale.** Cards, chips and sheets use `KalkulasaShapes` through `MaterialTheme.shapes`.
- **Spacing scale available.** `KalkulasaSpacing` tokens for consistent padding and gaps.
- **Complete typography.** Every Material 3 style is now defined, not just seven.
- **Loading screen follows the theme.** The static teal background is replaced by the theme color so it does not glare in dark mode.
- **Empty state icon halo uses the theme primary** with alpha instead of a hardcoded hex.

## v6.5.0

Phase 6 and the final phase of Kalkulasa Stability: UX and bilingual.

### Improvements

- **Report PDF labels now follow the app language.** Every title, profit and loss row, top product line and footer uses string resources, so exported PDF follows Bahasa Indonesia or English from the setting.
- **The last two UI labels now use string resources.** The remaining label on batch payment and the present label on employee ranking are translated.
- **PDF number format follows the device locale.** The margin percentage uses the current locale instead of a fixed one.

### Note

With this release, all Kalkulasa Stability phases are complete. FTS search, instrumented tests, security hardening, feature depth and bilingual coverage now run together.

## v6.4.0

Phase 5 of Kalkulasa Stability: depth for existing features.

### Bug fixes

- **Cancelling a sale now restores voucher quota.** The related voucher usage is retired and the used count is decremented, so quota is not lost.
- **Cancelling a sale now refunds deposit.** Deposit consumed by the sale is credited back to the named customer.
- **Split payment validation.** The second payment amount must be greater than zero and must not exceed the sale total. A dedicated error message is shown at the cashier.
- **Deposit validation at the cashier.** Deposit can only be used on sales with a named customer and cannot exceed the sale total.
- **Expiry list no longer shows depleted batches.** Batches with zero stock are hidden and the reported amount is capped at the product's current stock.

## v6.3.0

Phase 4 of Kalkulasa Stability: security hardening.

### Improvements

- **Employee PINs use salted PBKDF2** with 120,000 iterations, replacing unsalted SHA-256. Legacy hashes are still verified as a fallback.
- **FileProvider is restricted** to the `cache/exports` folder instead of the whole internal directory.
- PIN verification still runs on the CPU dispatcher so it never blocks the UI.

### Note

Optional backup encryption is not part of this release because it would change the backup format and cross-device restore flow. Backups remain plaintext and should be stored privately.

## v6.2.0

Phase 3 of Kalkulasa Stability: instrumented tests and error resilience.

### New features

- **First instrumented test.** An Android test verifies database schema version 21 and the presence of every table, including FTS tables.
- **Instrumented test dependencies** added: JUnit4 ext, runner, Room testing and Espresso.

### Improvements

- CI now also compiles the androidTest APK, so schema and migration regressions are caught earlier.

## v6.1.0

Phase 2 of Kalkulasa Stability: full FTS search and a performance foundation.

### New features

- **Full FTS search.** Virtual tables `product_fts` and `customer_fts` with automatic triggers on insert, update and delete. Global search uses the FTS index with a fallback to the previous search.

### Improvements

- FTS queries skip Room schema verification because virtual tables are created through migration SQL.
- Automatic v20 to v21 database migration with no data loss.

## v6.0.0

Deep audit and fixes for anomalies in existing features.

### High fixes

- **Sale total now matches the amount received.** Wholesale prices and per-item discounts are applied when the sale is stored, not only in the cashier UI.
- **Cash flow uses the amount actually paid** in the payment period, not the invoice nominal at transaction time.
- **Batch payroll uses real advances** per employee and period, not a fictional 20% cut; advances outside the period are left untouched.
- **Vouchers are fully validated** inside the transaction: validity period, minimum spend and quota. Usage is recorded in history.
- **Empty backups are rejected.** Files with all core tables empty no longer wipe the database.

### Other fixes

- Sale cancellation still needs work to restore voucher quota and deposits; this is recorded as follow-up.

## v5.7.0

The closing technical debt release: widget, a customizable dashboard and accessibility fixes.

### New features

- **Home screen widget.** A Kalkulasa shortcut on the home screen that opens the app with one tap.
- **Customizable dashboard.** Choose which widgets appear on Home: statistics, health score, trend, best sellers or targets.

### Improvements

- **Accessibility.** Icon buttons in the cart and categories now carry content descriptions for TalkBack.

### Note

Full FTS search is not included. The existing global search still uses LIKE on indexed tables and works for shop-sized catalogs.

## v5.6.0

Employee additions: capped advance deductions and batch payroll.

### New features

- **Controlled advance deductions.** An advance deduction never exceeds the unpaid wage remaining in the current period.
- **Batch payroll.** See wages, advance deductions and net pay for all active employees on one screen and pay them all at once.

### Improvements

- **Tested advance and payroll rules.** `KasbonPayrollUseCase` holds deduction and total pay calculations as pure Kotlin with unit tests.

## v5.5.0

Finance additions: multiple cash accounts and a yearly budget summary.

### New features

- **Multiple cash accounts.** Create several cash accounts with their own names and opening balances and view the list.
- **Yearly budget summary.** Monthly budgets aggregated per year to see the total budget set.

### Improvements

- **Tested yearly budget rules.** `BudgetTahunanUseCase` groups budgets by year and computes remainders as pure Kotlin with unit tests.
- **Backup format v20** includes cash accounts. Older backups still restore.
- **Automatic v19 to v20 database migration** with no data loss.

## v5.4.0

Warehouse additions: lead-time restock, unit conversion and location transfers.

### New features

- **Lead-time restock.** Reorder quantity is computed from average daily sales times supplier lead time plus safety stock, for low-stock products.
- **Unit conversion.** Convert cartons to pieces and back, with a combined carton and piece display.
- **Location transfers.** Move a product from one location to another with a movement record.

### Improvements

- **Tested conversion rules.** `KonversiSatuanUseCase` holds two-way conversion and display formatting as pure Kotlin with unit tests.

## v5.3.0

Cashier additions: customer-specific vouchers and per-item discounts.

### New features

- **Customer vouchers.** A voucher with CUSTOMER scope only applies when the entered customer name matches its owner; GLOBAL vouchers still apply to every sale.
- **Per-item discounts.** Each cart line can carry its own rupiah discount. Line discounts reduce the line total before transaction discounts are computed and are stored per sale item.

## v5.2.0

Final finance additions: batch supplier payment and a VAT report.

### New features

- **Batch supplier payment.** Select several supplier bills at once, enter each payment portion and settle them in one transaction.
- **VAT report.** Calculate 11% output VAT from a pre-tax total.

### Improvements

- **Tested tax and batch rules.** `PpnBatchUseCase` holds VAT calculation and payment portion validation as pure Kotlin with unit tests.

## v5.1.0

Employee additions: roles, per-employee PINs, shifts and overtime.

### New features

- **Employee roles.** Each employee carries a Cashier or Manager role as a basis for access differences.
- **Per-employee PINs.** Set a six-digit PIN for an employee; verification runs on the CPU dispatcher so it never blocks the UI.
- **Work shifts.** Create shifts with start and end times in minutes.
- **Overtime.** Record overtime minutes; pay is proportional to the daily wage over an eight-hour day.

### Improvements

- **Tested shift rules.** `ShiftUseCase` holds overtime minutes and pay calculations as pure Kotlin with unit tests.
- **Backup format v19** includes employee PINs, shifts, overtime and roles. Older backups still restore.
- **Automatic v18 to v19 database migration** with no data loss.

## v5.0.0

The closing release of the UMKM Pro Suite: daily automatic backup and quick sale from favorite products.

### New features

- **Daily automatic backup.** Once a day the app saves a JSON backup into the app folder when Settings is opened. This complements, rather than replaces, manual backup.
- **Quick sale.** Favorite products appear as shortcuts at the cashier; one tap adds them to the cart.

### Note

Home screen widgets, a customizable dashboard, a full accessibility audit, FTS search, per-employee PINs, shifts, overtime and several other advanced items remain technical debt and are not part of this release.

## v4.9.0

CRM additions: WhatsApp broadcast, customer segmentation and member card codes.

### New features

- **Customer segmentation.** Filter by tag and minimum total spend to choose message recipients.
- **WhatsApp broadcast.** Select several customers at once and send one message personalized with each name.
- **Member card code.** A unique KLK-MEMBER prefixed ID for each customer, shown alongside the tier.

### Improvements

- **Tested segmentation rules.** `SegmentasiUseCase` holds tag matching and minimum spend as pure Kotlin with unit tests.

## v4.8.0

Finance additions: period cash flow and supplier payable aging.

### New features

- **Period cash flow.** Cash in from sales, receivables and capital, and cash out from purchases, expenses, drawings, debt payments and advances, for today, 7 days, 30 days or this month.
- **Supplier payable aging.** Unsettled supplier debt grouped into not due, 1-30 days, 31-60 days and over 60 days.

### Improvements

- **Tested cash flow rules.** `ArusKasUseCase` summarizes all cash components as pure Kotlin with unit tests.

## v4.7.0

Warehouse additions: expiry alerts and purchase price history.

### New features

- **Expiry alerts.** A list of batches expiring within the next seven days with their stock quantities.
- **Purchase price history.** View unit price changes from stock-in records for each product.

## v4.6.0

Cashier additions: split payments, deposit usage and a 58 mm receipt.

### New features

- **Split payments.** One sale can use a second payment method with its own amount, for example cash plus transfer.
- **Pay with deposit.** A customer's deposit balance can be used as part of payment and is deducted automatically.
- **58 mm receipt.** A 32-character plain-text layout for thermal printers, with centered store name and totals.

### Improvements

- **Tested receipt rules.** `Struk58UseCase` holds line width, centering and detail formatting as pure Kotlin with unit tests.

## v4.5.0

Phase 6 and the final phase of the Kalkulasa UMKM Pro Suite: daily opening and closing checklists.

### New features

- **Daily checklist.** Create opening and closing tasks and tick their status each day. Status is stored per date so daily progress never mixes.

### Improvements

- **Backup format v18** includes checklist items and logs. Older backups still restore.
- **Automatic v17 to v18 database migration** with no data loss.

### Note

Home screen widgets, scheduled backups, a customizable dashboard, a full accessibility audit and FTS search are not part of this release and remain technical debt.

## v4.4.0

Phase 5 of the Kalkulasa UMKM Pro Suite: CRM with RFM scoring and birthday reminders.

### New features

- **Customer RFM score.** A 1 to 5 score from visit count and total spend, sorted by value.
- **Birthday reminder.** Days until a customer's birthday computed from the stored birth date.

### Improvements

- **Tested CRM rules.** `CrmUseCase` holds RFM and birthday calculations as pure Kotlin with unit tests.
- **Backup format v17** includes customer birth dates. Older backups still restore.
- **Automatic v16 to v17 database migration** with no data loss.

## v4.3.0

Phase 4 of the Kalkulasa UMKM Pro Suite: employee performance ranking and a digital payslip.

### New features

- **Employee ranking.** Order employees this month by wages paid, days present and a 0 to 100 performance score.
- **Digital payslip.** Share wage, advance, overtime and net paid through WhatsApp or another app.

### Improvements

- **Tested pro employee rules.** `KaryawanProUseCase` holds score calculation and payslip formatting as pure Kotlin with unit tests.

## v4.2.0

Phase 3 of the Kalkulasa UMKM Pro Suite: recurring expenses and profit sharing.

### New features

- **Recurring expenses.** A list of routine costs with category, amount and monthly due day. One tap records it as a real expense.
- **Profit sharing.** Set recipients and profit percentages. Total shares never exceed net profit.

### Improvements

- **Tested pro finance rules.** `KeuanganProUseCase` holds month-day clamping and profit allocation as pure Kotlin with unit tests.
- **Backup format v16** includes recurring expenses and profit shares. Older backups still restore.
- **Automatic v15 to v16 database migration** with no data loss.

## v4.1.0

Phase 2 of the Kalkulasa UMKM Pro Suite: suppliers with lead time, stock transfers and internal barcodes.

### New features

- **Suppliers and lead time.** Store supplier name, phone and delivery lead time in days. Lead time feeds a more realistic restock suggestion.
- **Stock transfers.** Move products between locations or shelves with a movement record and item detail.
- **Internal barcode.** Generate a KLK-prefixed unique code for products without a barcode, ready to share or print.

### Improvements

- **Tested warehouse rules.** `GudangUseCase` holds lead-time restock, barcode format and expiry detection as pure Kotlin with unit tests.
- **Backup format v15** includes suppliers, transfers and transfer items. Older backups still restore.
- **Automatic v14 to v15 database migration** with no data loss.

## v4.0.0

Phase 1 of the Kalkulasa UMKM Pro Suite: preorders and product bundles at the cashier.

### New features

- **Preorders.** Record a customer order before stock is available, then mark it sold or cancelled from one screen. The preorder total is computed from products and quantities.
- **Product bundles.** Create a package of several products at a special price. The bundle price is capped at the normal total of its items.
- **Tested pro cashier rules.** `PreorderBundlingUseCase` holds bundle price, split payment and per-line discount validation as pure Kotlin with unit tests.

### Improvements

- **Cashier structure prepared** for split payments, deposit usage and per-line discounts through new columns on sales and sale items.
- **Backup format v14** includes preorders, preorder items, bundles, bundle items and voucher usage. Older backups still restore.
- **Automatic v13 to v14 database migration** with no data loss.

## v3.5.0

An optimization release that makes the app lighter, faster and smoother without new features.

### Performance improvements

- **Home no longer runs 58 queries on open.** Duplicate load triggers were removed and the monthly report is computed once, cutting queries dramatically.
- **Cash balance is now one query.** Eight separate aggregates were merged into a single scalar-subquery statement in SQLite.
- **Inventory value no longer loads the entire product table into memory.** The `SUM` is done directly in SQL.
- **Financial Statements are lighter.** Queries run in parallel, the duplicate `netCapital` call is gone, and inventory reuses the existing aggregate.
- **The cashier is more responsive.** One product observer and one customer observer, cart lookup uses an id map, and member discount reuses the same customer list.
- **Sales and bulk stock take are batched.** Dozens to hundreds of statements per transaction were reduced to a few bulk operations.
- **PIN verification no longer blocks the main thread.** PBKDF2 runs on the CPU dispatcher.
- **Reports and history are no longer loaded twice** when a screen first opens.
- **Global search debounces for 250 ms** so it does not read data on every keystroke.
- **Backup restore limit lowered to 25 MB** and files with unknown size are rejected, preventing out-of-memory failures.

### Bug fixes

- Added a `LazyColumn` key for best-selling products.
- Attendance report groups data per employee once instead of filtering repeatedly.

## v3.4.0

Phase 5 and the final phase of the Kalkulasa UMKM Suite: master data export and global search.

### New features

- **Master data CSV export.** Download product, customer and supplier debt lists as CSV ready for a spreadsheet.
- **Global search.** Search products by name or barcode and transactions by ID or payment method from a single field.

### Improvements

- **Correct CSV escaping.** Each cell is quoted and embedded quotes are doubled, so commas do not break columns.
- **Exported files are shared through FileProvider** with temporary read permission and no permanent storage permission.

## v3.3.0

Phase 4 of the Kalkulasa UMKM Suite: customer notes, tags and a digital member card.

### New features

- **Customer notes and tags.** Save a tag and free-form note per customer from a dedicated CRM screen.
- **Digital member card.** Share a customer's name, points and visit count through WhatsApp or another app.

### Improvements

- **Backup format v13** includes customer notes and tags. Older backups still restore.
- **Automatic v12 to v13 database migration** with no data loss.

## v3.2.0

Phase 3 of the Kalkulasa UMKM Suite: monthly budgets and daily cash reconciliation.

### New features

- **Monthly budgets per category.** Set a budget for each expense category and see usage progress against the current month's budget.
- **Daily cash reconciliation.** Record the physical cash count, compare it with the system balance and save the difference as an audit history.

### Improvements

- **Tested advanced finance rules.** `KeuanganLanjutanUseCase` holds budget percentage and cash difference logic without Android dependencies.
- **Backup format v12** includes budgets and reconciliation history. Older backups still restore.
- **Automatic v11 to v12 database migration** with no data loss.

## v3.1.0

Phase 2 of the Kalkulasa UMKM Suite: storage locations, unit conversion, batches and expiry dates.

### New features

- **Location and shelf.** Every product can carry a storage location from the stock form.
- **Unit conversion.** Products can define a conversion unit and quantity, for example one carton equals 12 pieces.
- **Batch number.** Each stock-in entry can record a batch number for traceability.
- **Expiry date.** Stock-in can store an expiry date in yyyy-MM-dd format, recorded in the movement history.

### Improvements

- **Backup format v11** includes locations, conversions, batches and expiry. Older backups still restore.
- **Automatic v10 to v11 database migration** with no data loss.

## v3.0.0

Phase 1 of the Kalkulasa UMKM Suite: promotional cashier, members, vouchers, deposits, wholesale pricing and VAT.

### New features

- **Automatic member tiers.** Regular, Silver, Gold and Platinum from lifetime spend, with 5%, 10% and 15% discounts applied automatically when a customer name is entered.
- **Vouchers and coupons.** Code, amount or percent type, minimum spend, quota and validity period. Codes are validated and quotas consumed in the same sale transaction.
- **Customer deposits.** Record advances, view balances per customer and use them for payment. Balances are computed from all deposits minus usage.
- **Wholesale pricing.** Products can carry a wholesale price and minimum quantity. The effective price is applied automatically in the cart once the threshold is met.
- **Favorite products.** Mark favorites in the stock form for cashier shortcuts.
- **Optional VAT.** Enable 11% VAT from the cashier settings; the amount is calculated after discounts and stored per sale.

### Improvements

- **Pure, tested promotion rules.** `MemberUseCase`, `PromosiLanjutanUseCase` and `DepositUseCase` hold logic without Android dependencies, with unit tests for tiers, vouchers, wholesale, VAT and deposits.
- **Backup format v10** includes vouchers, deposits and the new product and sale columns. Older backups still restore.
- **Automatic v9 to v10 database migration** with no data loss.

## v2.8.0

Closing the remaining audit findings, plus payment history and an attendance report.

### New features

- **Supplier Payment History.** Every supplier payment is recorded automatically; view the list and this month's total from Accounts Payable.
- **Attendance Report.** Present days and total wage per employee for today, 7 days, 30 days or this month.

### Improvements

- **Product profit now accounts for discounts.** Discounts are allocated proportionally to items in a sale, so "most profitable products" and "highest margin" are no longer overstated.
- **Employee advances are no longer counted twice.** Advances deducted during payroll are marked as used and removed from the balance sheet assets.
- **Salary payment is safer.** An in-flight flag and a repository guard reject a second payment for an already settled period.
- **Health score uses one current-month definition**, matching the revenue card, Reports and Insights.
- **Receipts, receivable reminders and restock messages follow the app language.**
- **Error snackbars no longer show raw technical exception text.**
- **CSV import is capped at 5 MB** to prevent out-of-memory failures.
- **Activity History shows correct labels** for capital, attendance, advances, profile, targets and payments.
- **Receivables aging is more honest.** Items without a due date always stay "not yet due", and a one-day partial overdue counts as a day.

### Bug fixes

- **Insights most frequent customer** is computed from this month's transactions instead of lifetime visits.
- **Backup format v9** includes payment history and the kasbon used flag; older backups still restore.
- **Automatic v8 to v9 database migration** with no data loss.

## v2.7.0

Cross-module number consistency, point and backup fixes, plus activity history, receivables aging and business insights.

### New features

- **Activity History.** A timeline of the last 200 changes to sales, products, customers, employees, expenses and other data.
- **Receivables Aging.** Outstanding receivables grouped into four buckets: not yet due, 1-30 days, 31-60 days and over 60 days.
- **Business Insights.** Average transaction value, busiest hour and day, most frequent customer and highest-margin product for the current month.

### Improvements

- **Inventory value now has one definition.** Reports, Home and the balance sheet all exclude archived products.
- **Points are no longer wasted** when combined discounts exceed the subtotal; only points actually used are deducted.
- **Financial Statements and Sales History** now show an error message and a Retry button when a query fails.
- **PIN removal waits for verification** before closing the dialog, and a corrupt PIN hash no longer crashes the app.
- **Version 1 backups can be restored again** after adjusting the core-table validation.
- **Bulk stock take shows active products only.**
- **Negative profit is shown in red** in the most profitable products list.

### Documentation fixes

- The barcode scanning and display language FAQs now match the actual implementation.

## v2.6.0

Export and security fixes from the audit, plus barcode scanning and bulk stock take.

### New features

- **Barcode scanning at the cashier.** Type or scan a product code from a keyboard-wedge scanner, then press Enter to add it to the cart. No camera permission needed.
- **Bulk stock take.** Enter physical counts for all products in one screen and save every adjustment in a single transaction.

### Improvements

- **CSV and PDF export now works.** The FileProvider path was corrected so report files can actually be shared.
- **PIN is protected with salted PBKDF2** at 120,000 iterations. Legacy hashes are upgraded on successful verification.
- **Removing a PIN requires the current PIN**, so the lock cannot be disabled from an already unlocked screen.
- **Reports, Home and import no longer stay stuck loading** when a query fails; they show an error and a Retry button.
- **CI runs lint**, and the release workflow runs unit tests before publishing the APK.

### Bug fixes

- **Redeemed points are refunded** when a sale is cancelled. Customers previously lost them permanently.
- **Backup format v8** stores the redeemed point count per sale; older backups still restore.
- **Automatic v7 to v8 database migration** with no data loss.
- **Indonesian resource locale fixed** from `in` to `id` for per-app language on Android 13 and above.
- **Overflow guard** on cart totals with very large quantities.
- **Resource qualifier conflict removed** by dropping the legacy locale code.

## v2.5.0

Richer discounts and loyalty, sales targets, and backup hardening from the data layer audit.

### New features

- **Percentage discount at the cashier.** Choose Rupiah or Percent; the discount is calculated from the subtotal and never exceeds it.
- **Loyalty point redemption.** Named customers can exchange points for a discount (1 point = Rp100). Point deduction and earning happen in one database transaction.
- **Sales targets.** Set daily and monthly targets from Finance; the home screen shows revenue progress against them.

### Improvements

- **Safer backups.** Files with an invalid structure, unknown version or missing core tables are rejected before any data is erased. Export runs in one transaction for a consistent snapshot.
- **Cash payments are validated.** The cashier rejects a Tunai sale when the tendered amount is below the total.
- **Last sale lookup is faster** using a SQL query filtered to SELESAI with a one-row limit.
- **Full kasbon and payroll history** is shown instead of a 100-row cap.
- **Balance sheet shows negative cash** as-is, so overdrafts are not hidden.

### Bug fixes

- **Discounts above the subtotal are rejected** in the repository, not just hidden on screen.
- **Backup format v7** includes sales targets; older backups still restore.
- **Automatic v6 to v7 database migration** with no data loss.
- **Promotion and redemption rules** live in a pure use case with unit tests.

## v2.4.0

Detailed financial statements and further fixes from the UI, navigation and cash consistency audit.

### New features

- **Full Financial Statements.** The Balance Sheet tab shows current assets (cash, receivables, inventory, employee advances), supplier liabilities and net equity.
- **Cash Detail.** Every cash inflow and outflow component, including supplier debt payments and employee advances that were previously missing.
- **Expense Categories.** Operating expenses grouped by category with percentages for today, 7 days, 30 days or this month.

### Improvements

- **Cash balance now reflects every money flow.** Supplier debt payments and employee advances reduce cash; salary and its expense are written in one database transaction.
- **Finance screen refreshes on return** from other screens, so the balance is never stale.
- **Labels and messages follow the app language**, including cancelled status, stock, units sold and snackbar messages.

### Bug fixes

- **Crash when opening the "no supplier" detail** is fixed with a dedicated route token.
- **Pay salary button is no longer locked** after a partial payment; the remainder can still be paid.
- **Receivable snackbar** now distinguishes a new debt from a recorded payment.
- **Backup error messages** show readable text instead of technical codes.
- **Financial statements no longer mix periods** when filters change quickly.
- **Retained earnings and balance sheet rules** moved to a pure use case with unit tests.

## v2.3.0

Deep audit and anomaly fixes, plus an offline-capable Accounts Payable module.

### New features

- **Supplier debt ledger.** Record supplier bills with amount, due date and note. Total unpaid debt appears in the Finance summary.
- **Debt payments.** Pay any portion; overpayment is rejected and a debt settles automatically when fully paid.
- **Filter and search.** Separate unpaid and settled debts, search by supplier and flag overdue bills.
- **Supplier confirmation.** Send a payment reminder through WhatsApp or any other available app.

### Improvements

- **Backup format v6** includes supplier debts and attendance records, which were previously left out. Older backups still restore.
- **Automatic v5 to v6 database migration** with no data loss.

### Bug fixes

- **CSV import preserves fractional stock.** A quantity of 2.5 kg used to be silently imported as 2 kg.
- **CSV error line numbers** now match a text editor even when the file contains blank lines.
- **Cancelling a credit sale** no longer removes received cash from the balance.
- **Zero purchase price is rejected** during stock-in, protecting the weighted average cost.
- **Reports no longer mix periods** when switched quickly; exports use the range currently on screen.
- **PDF and CSV export no longer crash** when writing fails or no receiving app is installed.
- **Failed salary payments** are now reported instead of appearing successful, and the Paid label shows correctly.
- **Stricter validation** for oversized numbers, negative quantities, negative discounts and empty customer names.
- **Consistent rupiah rounding** across the cashier cart, sales, stock-in and inventory value.
- **Business name still saves** when the profile row is missing after a restore.
- **Saved message follows the app language** instead of always showing Indonesian.

## v2.2.0

Employees and Payroll module, the next offline-capable step of the phase 3 roadmap.

### New features

- **Employee records.** Add, edit and deactivate employees with name, role, phone and daily wage.
- **Daily attendance.** Mark Present, Permit, Sick or Absent per employee per date; wages come from Present days and are snapshotted so later wage edits never rewrite history.
- **Advances (kasbon).** Record money drawn early by an employee; automatically deducted at payout.
- **Payroll.** Calculate each employee's wage for this or previous months and pay in one tap. Payment is recorded as an expense in the Gaji category.
- **Payroll history** preserved with employee name and period.

### Improvements

- **Backup format v5** includes employees, attendance, advances and payroll history; older backups still restore.
- **Automatic v4 to v5 database migration** with no data loss.

## v2.1.0

Performance optimizations, no new features.

### Improvements

- **Faster home screen.** All independent reads (revenue, profit, low stock, receivables, health score) now run concurrently instead of sequentially.
- **Much lighter trend chart.** Previously 14 SQL queries per refresh, now 2 aggregate queries; days without sales still appear with zero.
- **Report exports no longer block the UI.** PDF/CSV file writing moved to the IO thread.
- **Date and currency formatters are thread-safe**, avoiding garbled values under concurrent calls.

## v2.0.0

Management features hardened and the UI cleaned up.

### New features

- **Set product pins from Stok.** Adding or editing a product now has a "Pin at the cashier" option; pinned products appear first in Kasir without having to open Kasir.
- **Pin state is preserved when a product is edited.**

### Improvements

- **Backup format v4** stores product pin state; older backups still restore.
- **.kotlin** compiler metadata is no longer tracked in git.

## v1.9.0

Follow-up audit of core features, focused on data consistency and clarity.

### Improvements

- **Safer sale cancellation.** Cancelling twice no longer returns stock twice; an already-cancelled sale is rejected.
- **Loyalty points are reversed on cancellation.** Points, visit count and customer spend are rolled back with the cancelled transaction.
- **Trend chart on Beranda** now shows a date label under each bar for easier reading.
- **Net profit in Reports** is green when positive and red when negative.
- **Sales history** refreshes when you return from the cashier.

## v1.8.0

Follow-up audit, data-flow fixes, and per-supplier purchase details.

### New features

- **Per-supplier purchase detail.** Tap a supplier on the Suppliers screen to see all purchases from that supplier over 30 days, 90 days or 12 months, with the period total.
- **Exact-cash button** on the amount-received field for cash payments: one tap fills the amount equal to the total.

### Improvements

- **Reports are always fresh** when you return from the cashier, so revenue and profit update immediately.
- **Repeat last sale now checks stock**: products with insufficient stock are skipped instead of being added and failing at save time.

## v1.7.0

Repeat-sale shortcut to cut cashier time.

### New features

- **Repeat last sale.** One tap on Kasir loads the last completed sale into the cart; archived or out-of-stock products are skipped automatically.

## v1.6.0

Cleaner design and quick access to best-sellers at the cashier.

### New features

- **Best-sellers pinned to the top of the cashier.** Tap pin on a product card; pinned products surface first, then the rest. Ideal for frequently bought items.
- **Time-aware greeting on Beranda.** Good morning, afternoon or evening follows the device clock.

### Improvements

- **Product pin state persists** and travels with backups.
- **Beranda header** remembers your business name with a time-aware greeting.

## v1.5.0

Design polish, the Suppliers module, and a fuller finance history.

### New features

- **Suppliers module.** A new screen in Finance listing suppliers from your purchase history (supplier entered free-form, e.g. "Distributor Jawa"), total spend per supplier, number of transactions, and last purchase date.
- **Stock purchases in finance history.** Every stock-in is now recorded in Finance history as an outflow labeled with the supplier.
- **Roomier stat cards, smaller tonal icons, friendlier empty states.**

### Improvements

- **Design components simplified and unified** (20dp rounded corners, tonal chips).

## v1.4.0

Complete sales history and CSV product import, plus removal of deprecated code.

### New features

- **Sales history.** A new screen with all transactions per period (7, 30, 90 days), period revenue, share-receipt and cancel-with-restock actions. Reach it from Cashier > View all transactions.
- **Import products from CSV.** Prepare a text file with columns nama, satuan, harga_beli, harga_jual, stok, stok_minimum, barcode (optional), kategori (optional). Import hundreds of rows in seconds. Get a format example directly from the app.
- **Advanced CSV parser.** Supports comma or semicolon delimiters, quoted cells with embedded delimiters, optional header row, BOM handling, and Indonesian number format (dot thousands, comma decimals).

### Improvements

- **Deprecated Locale APIs replaced** with Locale.forLanguageTag("id-ID") across the codebase; no more deprecation warnings.
- **Modern WhatsApp icon** on the Piutang and low-stock screens.

## v1.3.0

Advanced cashier and reporting features, plus performance and UI/UX polish.

### New features

- **Change calculator (Cash).** When paying with cash, enter the amount received and Kalkulasa computes the change instantly.
- **Product category management.** Add, rename, and delete categories directly from the Products tab in Stok.
- **Most profitable products.** Reports show the five most profitable products for the selected period, with units sold and profit.

### Improvements

- **Branded splash screen** with the Kalkulasa logo.
- **Compatibility and code hygiene**: replaced deprecated Locale calls, modernized the WhatsApp icon.
- **Piutang screen reminder icon** switched to the auto-mirrored variant.

## v1.2.0

What is new: Warung mode for first-time sellers, customer loyalty points, and automatic restock suggestions.

### New features

- **Warung mode.** A super-simple experience for owners who are just learning: big buttons, only the numbers that matter. Switch anytime in Settings > Display mode.
- **Customers and loyalty points.** Enter a customer name at the cashier (optional); every 1,000 rupiah earns 1 point. The Customers screen shows points history, visits and total spent per customer, with point resets.
- **Restock suggestions.** Kalkulasa flags products below their minimum stock and computes how many units to reorder (target twice the minimum), ready to share as a WhatsApp message to your supplier.
- **Customer names on all sales.** Names are not only for Hutang sales; any named sale accumulates loyalty points.

### Improvements

- **CSV export** no longer includes cancelled sales.
- **Automatic database migration v2 to v3**; old data is safe.
- **Backup format v3** includes customer and points data; restoring v1 and v2 backups is still supported.

## v1.1.0

Customer debt tracking, shareable digital receipts, and a business health score right on the home screen.

### New features

- **Receivables module.** Record customer debt from sales (pick Hutang at the cashier) or manually; partial or full payments with overpayment rejected; debt book with Unpaid / Paid tabs; remind customers via WhatsApp with one tap.
- **Credit sales at the cashier.** Pick Hutang, enter the customer name, and the sale records plus the debt appears automatically in the receivables book. Cancelling a credit sale deletes its debt.
- **Digital receipt.** After a sale is saved, share the receipt via WhatsApp or any app; receipts can also be shared per transaction from today's list.
- **Business health score.** The home screen shows a 0-100 score with Prima / Sehat / Cukup / Perlu perhatian verdicts, built from margin, profit, inventory, receivables and cash, with the three most impactful suggestions.
- **In-app language switch.** Settings > Language: Bahasa Indonesia (default) or English, applied instantly.

### Improvements

- **Bahasa Indonesia is now the project default** across the app, README, repo metadata and release notes; English stays as the second language.
- **More accurate cash balance**: credit sales are not counted as cash; debt payments count when collected.
- **Faster stock history** (single join query, no N+1).
- **Safer backup**: backup versions supported up to the latest schema, files validated fully before replacement, 100 MB cap.

### Bug fixes

- **Backup restore no longer risks a crash**; parsing and restore now run on the IO thread inside an atomic database transaction.
- **First-launch SQLCipher crash** fixed by loading the native library in Application.
- **Network permission no longer declared** after removing the unused WorkManager; the manifest now has zero runtime permissions.

## v1.0.0

First release of Kalkulasa: offline stock and cash recording for small businesses, with a one-tap cashier and automatic average cost.

### New features

- **One-tap cashier.** Tap products into the cart, apply a rupiah discount, pick cash / transfer / QRIS as a payment label, and sales deduct stock with average cost recorded per item.
- **Product and stock management.** Create, edit, search, archive and restore products; stock in with purchase price; stock adjustment with reasons; full movement history.
- **Automatic average cost (HPP).** Stock in recalculates weighted-average cost, and historical profit never shifts when prices change.
- **Low stock warnings.** Beranda and Stok highlight products at or below their minimum stock.
- **Finance module.** Starting and additional capital, private draws kept separate, operating expenses per category, and a live cash balance.
- **Dashboard.** Omzet, net profit, transaction count, low-stock count, 7-day revenue trend and best sellers.
- **Reports.** Simple profit and loss for today, 7 days, 30 days or this month; inventory value; PDF and CSV export; share a text summary via WhatsApp.
- **Encrypted local database.** SQLCipher database with the key sealed by the Android Keystore; no network, no permissions, no account.
- **Backup and restore.** Full JSON backup to the Downloads folder and restore on the same or a new phone.
- **PIN lock and themes.** Optional 6-digit PIN, plus light, dark and system themes.
- **Bahasa Indonesia and English.** Bahasa Indonesia is the default; English follows the device language.
