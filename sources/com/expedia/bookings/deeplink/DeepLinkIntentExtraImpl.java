package com.expedia.bookings.deeplink;

import kotlin.Metadata;

/* compiled from: DeepLinkIntentExtra.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeepLinkIntentExtraImpl;", "Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;", "<init>", "()V", "getOpenLaunchScreenOnBack", "", "setOpenLaunchScreenOnBack", "", "value", "getSkipSearchFormOnBack", "setSkipSearchFormOnBack", "getSkipTripHomeOnBack", "setSkipTripHomeOnBack", "getSavePreviousHotelPage", "setSavePreviousHotelPage", "getShowCloseButton", "setShowCloseButton", "getIsInternalDeepLink", "setIsInternalDeepLink", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeepLinkIntentExtraImpl implements DeepLinkIntentExtra {
    private static boolean isInternalDeepLink;
    private static boolean savePreviousHotelPage;
    private static boolean showCloseButton;
    private static boolean openLaunchScreenOnBack = true;
    private static boolean skipSearchFormOnBack = true;
    private static boolean skipTripHomeOnBack = true;

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public boolean getIsInternalDeepLink() {
        return isInternalDeepLink;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public boolean getOpenLaunchScreenOnBack() {
        return openLaunchScreenOnBack;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public boolean getSavePreviousHotelPage() {
        return savePreviousHotelPage;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public boolean getShowCloseButton() {
        return showCloseButton;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public boolean getSkipSearchFormOnBack() {
        return skipSearchFormOnBack;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public boolean getSkipTripHomeOnBack() {
        return skipTripHomeOnBack;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public void setIsInternalDeepLink(boolean value) {
        isInternalDeepLink = value;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public void setOpenLaunchScreenOnBack(boolean value) {
        openLaunchScreenOnBack = value;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public void setSavePreviousHotelPage(boolean value) {
        savePreviousHotelPage = value;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public void setShowCloseButton(boolean value) {
        showCloseButton = value;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public void setSkipSearchFormOnBack(boolean value) {
        skipSearchFormOnBack = value;
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkIntentExtra
    public void setSkipTripHomeOnBack(boolean value) {
        skipTripHomeOnBack = value;
    }
}
