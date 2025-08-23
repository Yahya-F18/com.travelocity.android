package com.expedia.bookings.sdui.triplist;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.Window;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.screenshotdetector.ScreenshotDetector;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.trips.provider.TripInviteProvider;
import com.google.android.material.snackbar.Snackbar;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenShotProviderTripsImpl.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J&\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010!J\"\u0010\"\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020\u0017H\u0016J\u0018\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/ScreenShotProviderTripsImpl;", "Lcom/expedia/bookings/sdui/triplist/ScreenShotTripsProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "screenshotDetector", "Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "tripInviteProvider", "Lcom/expedia/trips/provider/TripInviteProvider;", "shareUtil", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/trips/provider/TripInviteProvider;Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;)V", "getScreenshotDetector", "()Lcom/expedia/bookings/androidcommon/screenshotdetector/ScreenshotDetector;", "getTripInviteProvider", "()Lcom/expedia/trips/provider/TripInviteProvider;", "isEnableScreenshotSharingTID", "", "isVariant1", "isVariant2", "startScreenshotDetector", "", "contentResolver", "Landroid/content/ContentResolver;", "context", "Landroid/content/Context;", "callCreateTripInviteService", "tripId", "", "pageName", "customerPlacementId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showIntentWithText", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "lob", "logError", "error", "clearObservers", "showInfoSnackBar", GrowthMobileProviderImpl.MESSAGE, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ScreenShotProviderTripsImpl implements ScreenShotTripsProvider {
    public static final int $stable = 8;

    @NotNull
    private final ScreenshotDetector screenshotDetector;

    @NotNull
    private final IShareUtils shareUtil;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripInviteProvider tripInviteProvider;

    public ScreenShotProviderTripsImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull ScreenshotDetector screenshotDetector, @NotNull SystemEventLogger systemEventLogger, @NotNull TripInviteProvider tripInviteProvider, @NotNull IShareUtils shareUtil) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(screenshotDetector, "screenshotDetector");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(tripInviteProvider, "tripInviteProvider");
        Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
        this.tnLEvaluator = tnLEvaluator;
        this.screenshotDetector = screenshotDetector;
        this.systemEventLogger = systemEventLogger;
        this.tripInviteProvider = tripInviteProvider;
        this.shareUtil = shareUtil;
    }

    private final void logError(String error) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new ScreenShotDetectionEvent(), C41076s.m123584f(new Pair(Constants.SCREEN_SHOT_DETECTION_ERROR, error)), null, 4, null);
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public Object callCreateTripInviteService(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Unit> continuation) {
        Object objCreateTripInvite = getTripInviteProvider().createTripInvite(str, null, AbstractC46506w0.INSTANCE.m146518b(null), str2, str3, continuation);
        return objCreateTripInvite == C23268a.m68194g() ? objCreateTripInvite : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public void clearObservers() {
        getScreenshotDetector().stopDetecting();
        getTripInviteProvider().onClear();
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    @NotNull
    public ScreenshotDetector getScreenshotDetector() {
        return this.screenshotDetector;
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    @NotNull
    public TripInviteProvider getTripInviteProvider() {
        return this.tripInviteProvider;
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public boolean isEnableScreenshotSharingTID() {
        return isVariant1() || isVariant2();
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public boolean isVariant1() {
        return this.tnLEvaluator.isVariantOne(TnLMVTValue.SCREENSHOT_SHARING_TID, true);
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public boolean isVariant2() {
        return this.tnLEvaluator.isVariantTwo(TnLMVTValue.SCREENSHOT_SHARING_TID, true);
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public void showInfoSnackBar(@NotNull String message, @NotNull Context context) {
        Window window;
        View decorView;
        View rootView;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ContextExtensionsKt.activity(context);
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootView = decorView.getRootView()) != null) {
            Snackbar.m51575o0(rootView, message, -1).mo51544a0();
        }
        logError(message);
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public void showIntentWithText(@NotNull Context context, @NotNull ShareParams shareParams, String lob) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        Intent growthShareIntent = this.shareUtil.getGrowthShareIntent(context, shareParams, lob);
        if (growthShareIntent != null) {
            context.startActivity(growthShareIntent);
        }
    }

    @Override // com.expedia.bookings.sdui.triplist.ScreenShotTripsProvider
    public void startScreenshotDetector(@NotNull ContentResolver contentResolver, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(context, "context");
        getScreenshotDetector().startDetecting(contentResolver);
    }
}
