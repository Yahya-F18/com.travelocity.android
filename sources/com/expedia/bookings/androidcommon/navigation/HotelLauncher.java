package com.expedia.bookings.androidcommon.navigation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.deeplink.HotelExtras;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelLauncher.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J0\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J!\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0012H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J<\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u0012H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J2\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010 \u001a\u00020\u0012H&J4\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H&J\u0018\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0007H&J\u001c\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H&J \u0010+\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020$H&¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/navigation/HotelLauncher;", "", "startHotelSearch", "", "context", "Landroid/content/Context;", "searchParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "startHotelPinnedSearch", "startHotelInfoSite", "goToHotels", CancelUrlParams.intent, "Landroid/content/Intent;", "animOptions", "Landroid/os/Bundle;", "expediaFlags", "", "showSearchForm", "", "showAccountSignIn", "isOneKeySignIn", "(Landroid/content/Context;Ljava/lang/Boolean;)V", "showCreateAccount", "goToSortAndFilter", "fromPackages", "startSharedUILodgingSearchForm", "startActivity", "uri", "Landroid/net/Uri;", "shouldPlayAnimation", Constants.OPEN_LAUNCH_SCREEN_ON_BACK, Constants.SAVE_PREVIOUS_HOTEL_PAGE, "isInternalDeepLink", "openFullScreenGallery", "startSRPContainer", "url", "", "startPDPContainer", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/data/hotels/Hotel;", "backFromPDPContainer", HotelExtras.EXTRA_HOTEL_SEARCH_PARAMS, "startCompareContainer", "openWebView", "title", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface HotelLauncher {

    /* compiled from: HotelLauncher.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToHotels$default(HotelLauncher hotelLauncher, Context context, Bundle bundle, int i14, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToHotels");
            }
            if ((i15 & 2) != 0) {
                bundle = null;
            }
            if ((i15 & 4) != 0) {
                i14 = 0;
            }
            if ((i15 & 8) != 0) {
                z14 = false;
            }
            hotelLauncher.goToHotels(context, bundle, i14, z14);
        }

        public static /* synthetic */ void showAccountSignIn$default(HotelLauncher hotelLauncher, Context context, Boolean bool, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAccountSignIn");
            }
            if ((i14 & 2) != 0) {
                bool = Boolean.FALSE;
            }
            hotelLauncher.showAccountSignIn(context, bool);
        }

        public static /* synthetic */ void startActivity$default(HotelLauncher hotelLauncher, Context context, Uri uri, boolean z14, boolean z15, boolean z16, boolean z17, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startActivity");
            }
            if ((i14 & 16) != 0) {
                z16 = false;
            }
            if ((i14 & 32) != 0) {
                z17 = false;
            }
            hotelLauncher.startActivity(context, uri, z14, z15, z16, z17);
        }

        public static /* synthetic */ void startCompareContainer$default(HotelLauncher hotelLauncher, Context context, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCompareContainer");
            }
            if ((i14 & 2) != 0) {
                str = null;
            }
            hotelLauncher.startCompareContainer(context, str);
        }

        public static /* synthetic */ void startPDPContainer$default(HotelLauncher hotelLauncher, Context context, HotelSearchParams hotelSearchParams, String str, Hotel hotel, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPDPContainer");
            }
            if ((i14 & 2) != 0) {
                hotelSearchParams = null;
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            if ((i14 & 8) != 0) {
                hotel = null;
            }
            hotelLauncher.startPDPContainer(context, hotelSearchParams, str, hotel);
        }

        public static /* synthetic */ void startSRPContainer$default(HotelLauncher hotelLauncher, Context context, HotelSearchParams hotelSearchParams, String str, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startSRPContainer");
            }
            if ((i14 & 2) != 0) {
                hotelSearchParams = null;
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            hotelLauncher.startSRPContainer(context, hotelSearchParams, str, z14);
        }
    }

    @NotNull
    HotelSearchParams backFromPDPContainer(@NotNull Intent intent, @NotNull HotelSearchParams hotelSearchParams);

    void goToHotels(@NotNull Context context, @NotNull Intent intent);

    void goToHotels(@NotNull Context context, Bundle animOptions, int expediaFlags, boolean showSearchForm);

    void goToSortAndFilter(@NotNull Context context, boolean fromPackages);

    void openFullScreenGallery(@NotNull Context context);

    void openWebView(@NotNull Context context, @NotNull String url, @NotNull String title);

    void showAccountSignIn(@NotNull Context context, Boolean isOneKeySignIn);

    void showCreateAccount(@NotNull Context context);

    void startActivity(@NotNull Context context, @NotNull Uri uri, boolean shouldPlayAnimation, boolean openLaunchScreenOnBack, boolean savePreviousHotelPage, boolean isInternalDeepLink);

    void startCompareContainer(@NotNull Context context, String url);

    void startHotelInfoSite(@NotNull Context context, @NotNull HotelSearchParams searchParams);

    void startHotelPinnedSearch(@NotNull Context context, @NotNull HotelSearchParams searchParams);

    void startHotelSearch(@NotNull Context context, @NotNull HotelSearchParams searchParams);

    void startPDPContainer(@NotNull Context context, HotelSearchParams searchParams, String url, Hotel hotel);

    void startSRPContainer(@NotNull Context context, HotelSearchParams searchParams, String url, boolean isInternalDeepLink);

    void startSharedUILodgingSearchForm(@NotNull Context context, @NotNull HotelSearchParams searchParams);
}
