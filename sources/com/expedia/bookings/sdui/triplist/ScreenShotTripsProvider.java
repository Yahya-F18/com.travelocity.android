package com.expedia.bookings.sdui.triplist;

import android.content.ContentResolver;
import android.content.Context;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.trips.provider.TripInviteProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenShotTripsProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011H&J&\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u000fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "", "screenshotDetector", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "getScreenshotDetector", "()Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "tripInviteProvider", "Lcom/expedia/trips/provider/TripInviteProvider;", "getTripInviteProvider", "()Lcom/expedia/trips/provider/TripInviteProvider;", "isEnableScreenshotSharingTID", "", "isVariant1", "isVariant2", "showIntentWithText", "", "context", "Landroid/content/Context;", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "lob", "", "startScreenshotDetector", "contentResolver", "Landroid/content/ContentResolver;", "showInfoSnackBar", GrowthMobileProviderImpl.MESSAGE, "callCreateTripInviteService", "tripId", "pageName", "customerPlacementId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearObservers", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ScreenShotTripsProvider {

    /* compiled from: ScreenShotTripsProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void showIntentWithText$default(ScreenShotTripsProvider screenShotTripsProvider, Context context, ShareParams shareParams, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showIntentWithText");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            screenShotTripsProvider.showIntentWithText(context, shareParams, str);
        }
    }

    Object callCreateTripInviteService(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Unit> continuation);

    void clearObservers();

    @NotNull
    ScreenshotDetector getScreenshotDetector();

    @NotNull
    TripInviteProvider getTripInviteProvider();

    boolean isEnableScreenshotSharingTID();

    boolean isVariant1();

    boolean isVariant2();

    void showInfoSnackBar(@NotNull String message, @NotNull Context context);

    void showIntentWithText(@NotNull Context context, @NotNull ShareParams shareParams, String lob);

    void startScreenshotDetector(@NotNull ContentResolver contentResolver, @NotNull Context context);
}
