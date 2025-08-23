package com.expedia.bookings.packages.p084vm;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.shared.p088vm.AbstractHeaderViewHolderViewModel;
import com.expedia.hotels.C15181R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageHeaderViewHolderViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/packages/vm/PackageHeaderViewHolderViewModel;", "Lcom/expedia/bookings/shared/vm/AbstractHeaderViewHolderViewModel;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "numberOfResults", "", "atleastOneFilterApplied", "", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;IZ)V", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getNumberOfResults", "()I", "getAtleastOneFilterApplied", "()Z", "getPriceHeaderText", "", "formatResultsHeaderWithOriginalCount", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageHeaderViewHolderViewModel extends AbstractHeaderViewHolderViewModel {
    public static final int $stable = 8;
    private final boolean atleastOneFilterApplied;
    private final int numberOfResults;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final StringSource stringSource;

    public PackageHeaderViewHolderViewModel(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull StringSource stringSource, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.pointOfSaleSource = pointOfSaleSource;
        this.stringSource = stringSource;
        this.numberOfResults = i14;
        this.atleastOneFilterApplied = z14;
    }

    private final String formatResultsHeaderWithOriginalCount(int numberOfResults) {
        return this.stringSource.fetchQuantityString(C15181R.plurals.hotel_results_with_total_default_header_TEMPLATE, numberOfResults, Integer.valueOf(numberOfResults));
    }

    public final boolean getAtleastOneFilterApplied() {
        return this.atleastOneFilterApplied;
    }

    public final int getNumberOfResults() {
        return this.numberOfResults;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        return this.pointOfSaleSource;
    }

    @Override // com.expedia.bookings.shared.p088vm.AbstractHeaderViewHolderViewModel
    @NotNull
    public String getPriceHeaderText() {
        String strFetchQuantityString;
        boolean zSupportsPackagesHSRIncludesHeader = this.pointOfSaleSource.getPointOfSale().supportsPackagesHSRIncludesHeader();
        if (this.atleastOneFilterApplied) {
            strFetchQuantityString = formatResultsHeaderWithOriginalCount(this.numberOfResults);
        } else {
            StringSource stringSource = this.stringSource;
            int i14 = C15181R.plurals.hotel_results_default_header_TEMPLATE;
            int i15 = this.numberOfResults;
            strFetchQuantityString = stringSource.fetchQuantityString(i14, i15, Integer.valueOf(i15));
        }
        return (!zSupportsPackagesHSRIncludesHeader || this.numberOfResults <= 0) ? strFetchQuantityString : this.stringSource.template(C9869R.string.package_flights_result_header_TEMPLATE).put("number", strFetchQuantityString).format().toString();
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }
}
