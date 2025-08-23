package com.expedia.bookings.deeplink;

import kotlin.Metadata;

/* compiled from: DeepLinkIntentExtra.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeepLinkIntentExtra;", "", "getOpenLaunchScreenOnBack", "", "setOpenLaunchScreenOnBack", "", "value", "getSkipSearchFormOnBack", "setSkipSearchFormOnBack", "getSkipTripHomeOnBack", "setSkipTripHomeOnBack", "getSavePreviousHotelPage", "setSavePreviousHotelPage", "getShowCloseButton", "setShowCloseButton", "getIsInternalDeepLink", "setIsInternalDeepLink", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeepLinkIntentExtra {
    boolean getIsInternalDeepLink();

    boolean getOpenLaunchScreenOnBack();

    boolean getSavePreviousHotelPage();

    boolean getShowCloseButton();

    boolean getSkipSearchFormOnBack();

    boolean getSkipTripHomeOnBack();

    void setIsInternalDeepLink(boolean value);

    void setOpenLaunchScreenOnBack(boolean value);

    void setSavePreviousHotelPage(boolean value);

    void setShowCloseButton(boolean value);

    void setSkipSearchFormOnBack(boolean value);

    void setSkipTripHomeOnBack(boolean value);
}
