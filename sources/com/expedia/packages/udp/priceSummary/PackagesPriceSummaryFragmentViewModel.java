package com.expedia.packages.udp.priceSummary;

import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.udp.data.PackagesPriceTableViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPriceSummaryFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0005H&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "", "getToolBarTitle", "", "setData", "", "data", "Lcom/expedia/packages/data/PricePresentationDialogData;", "getPriceTableViewModel", "Lcom/expedia/packages/udp/data/PackagesPriceTableViewModel;", "isTalkBackEnabled", "", "trackCloseAnalytics", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesPriceSummaryFragmentViewModel {
    @NotNull
    PackagesPriceTableViewModel getPriceTableViewModel();

    @NotNull
    String getToolBarTitle();

    boolean isTalkBackEnabled();

    void setData(@NotNull PricePresentationDialogData data);

    void trackCloseAnalytics();
}
