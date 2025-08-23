package com.expedia.packages.udp.priceSummary;

import com.expedia.bookings.androidcommon.utils.AccessibilityState;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.udp.data.PackagesPriceTableViewModel;
import com.expedia.packages.udp.extensions.PackagesUdpExtensions;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPriceSummaryFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModelImpl;", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragmentViewModel;", "priceTableViewModelFactory", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceTableViewModelFactory;", "accessibilityState", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;", "pkgUDPTracking", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "<init>", "(Lcom/expedia/packages/udp/priceSummary/PackagesPriceTableViewModelFactory;Lcom/expedia/bookings/androidcommon/utils/AccessibilityState;Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;)V", "pricePresentationData", "Lcom/expedia/packages/data/PricePresentationDialogData;", "getPriceTableViewModel", "Lcom/expedia/packages/udp/data/PackagesPriceTableViewModel;", "getToolBarTitle", "", "setData", "", "data", "isTalkBackEnabled", "", "trackCloseAnalytics", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesPriceSummaryFragmentViewModelImpl implements PackagesPriceSummaryFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final AccessibilityState accessibilityState;

    @NotNull
    private final PackagesUDPTracking pkgUDPTracking;
    private PricePresentationDialogData pricePresentationData;

    @NotNull
    private final PackagesPriceTableViewModelFactory priceTableViewModelFactory;

    public PackagesPriceSummaryFragmentViewModelImpl(@NotNull PackagesPriceTableViewModelFactory priceTableViewModelFactory, @NotNull AccessibilityState accessibilityState, @NotNull PackagesUDPTracking pkgUDPTracking) {
        Intrinsics.checkNotNullParameter(priceTableViewModelFactory, "priceTableViewModelFactory");
        Intrinsics.checkNotNullParameter(accessibilityState, "accessibilityState");
        Intrinsics.checkNotNullParameter(pkgUDPTracking, "pkgUDPTracking");
        this.priceTableViewModelFactory = priceTableViewModelFactory;
        this.accessibilityState = accessibilityState;
        this.pkgUDPTracking = pkgUDPTracking;
    }

    @Override // com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel
    @NotNull
    public PackagesPriceTableViewModel getPriceTableViewModel() {
        PackagesPriceTableViewModelFactory packagesPriceTableViewModelFactory = this.priceTableViewModelFactory;
        PricePresentationDialogData pricePresentationDialogData = this.pricePresentationData;
        if (pricePresentationDialogData == null) {
            Intrinsics.m123828w("pricePresentationData");
            pricePresentationDialogData = null;
        }
        return packagesPriceTableViewModelFactory.create(pricePresentationDialogData);
    }

    @Override // com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel
    @NotNull
    public String getToolBarTitle() {
        PricePresentationDialogData pricePresentationDialogData = this.pricePresentationData;
        if (pricePresentationDialogData == null) {
            Intrinsics.m123828w("pricePresentationData");
            pricePresentationDialogData = null;
        }
        return pricePresentationDialogData.getToolbarData().getTitle();
    }

    @Override // com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel
    public boolean isTalkBackEnabled() {
        return this.accessibilityState.isEnabled();
    }

    @Override // com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel
    public void setData(@NotNull PricePresentationDialogData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.pricePresentationData = data;
    }

    @Override // com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragmentViewModel
    public void trackCloseAnalytics() {
        PackagesUDPTracking packagesUDPTracking = this.pkgUDPTracking;
        PackagesUdpExtensions packagesUdpExtensions = PackagesUdpExtensions.INSTANCE;
        PricePresentationDialogData pricePresentationDialogData = this.pricePresentationData;
        if (pricePresentationDialogData == null) {
            Intrinsics.m123828w("pricePresentationData");
            pricePresentationDialogData = null;
        }
        packagesUDPTracking.trackClickEvent(packagesUdpExtensions.toAnalytics(pricePresentationDialogData.getCloseAnalytics()));
    }
}
