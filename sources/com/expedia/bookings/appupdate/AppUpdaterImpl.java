package com.expedia.bookings.appupdate;

import android.content.SharedPreferences;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.Constants;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AbstractC19121d;
import com.google.android.play.core.appupdate.C19116a;
import com.google.android.play.core.appupdate.InterfaceC19118b;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;

/* compiled from: AppUpdaterImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 12\u00020\u0001:\u000221B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00132\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0016*\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0016*\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0013\u0010 \u001a\u00020\n*\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/appupdate/AppUpdaterImpl;", "Lcom/expedia/bookings/appupdate/AppUpdater;", "Lcom/google/android/play/core/appupdate/b;", "appUpdateManager", "Lcom/expedia/bookings/appupdate/AppUpdateEligibilityCheck;", "appUpdateEligibilityCheck", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "Landroid/content/SharedPreferences;", "sharedPreferences", "", Constants.APP_VERSION_COOKIE, "<init>", "(Lcom/google/android/play/core/appupdate/b;Lcom/expedia/bookings/appupdate/AppUpdateEligibilityCheck;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Landroid/content/SharedPreferences;Ljava/lang/String;)V", "Lcom/google/android/play/core/appupdate/a;", "info", "Lf/b;", "Landroidx/activity/result/IntentSenderRequest;", "launcher", "", "showImmediateUpdateDialog", "(Lcom/google/android/play/core/appupdate/a;Lf/b;)V", "", "shouldCheckForAppUpdate", "()Z", "", "data", "logToTelemetry", "(Ljava/util/Map;)V", "isUpdateInProgress", "(Lcom/google/android/play/core/appupdate/a;)Z", "isUpdateAvailable", "updateAvailabilityString", "(Lcom/google/android/play/core/appupdate/a;)Ljava/lang/String;", "showUpdateDialogIfEligible", "(Lf/b;)V", "resumeUpdateIfInProgress", "Landroidx/activity/result/ActivityResult;", "result", "handleUpdateResult", "(Landroidx/activity/result/ActivityResult;)V", "recommendedUpdateBannerDismissed", "()V", "shouldShowRecommendedUpdate", "Lcom/google/android/play/core/appupdate/b;", "Lcom/expedia/bookings/appupdate/AppUpdateEligibilityCheck;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Landroid/content/SharedPreferences;", "Ljava/lang/String;", "Companion", "AppUpdateState", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AppUpdaterImpl implements AppUpdater {

    @NotNull
    public static final String VERSION_KEY = "recommended_update_version_";

    @NotNull
    public static final String VERSION_KEY_TIME = "recommended_update_time_";

    @NotNull
    private final AppUpdateEligibilityCheck appUpdateEligibilityCheck;

    @NotNull
    private final InterfaceC19118b appUpdateManager;

    @NotNull
    private final String appVersion;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private final SharedPreferences sharedPreferences;
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AppUpdaterImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/appupdate/AppUpdaterImpl$AppUpdateState;", "", "<init>", "(Ljava/lang/String;I)V", "REQUESTED", "FAILED_TO_REQUEST", "COMPLETE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class AppUpdateState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppUpdateState[] $VALUES;
        public static final AppUpdateState REQUESTED = new AppUpdateState("REQUESTED", 0);
        public static final AppUpdateState FAILED_TO_REQUEST = new AppUpdateState("FAILED_TO_REQUEST", 1);
        public static final AppUpdateState COMPLETE = new AppUpdateState("COMPLETE", 2);

        private static final /* synthetic */ AppUpdateState[] $values() {
            return new AppUpdateState[]{REQUESTED, FAILED_TO_REQUEST, COMPLETE};
        }

        static {
            AppUpdateState[] appUpdateStateArr$values = $values();
            $VALUES = appUpdateStateArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(appUpdateStateArr$values);
        }

        private AppUpdateState(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<AppUpdateState> getEntries() {
            return $ENTRIES;
        }

        public static AppUpdateState valueOf(String str) {
            return (AppUpdateState) Enum.valueOf(AppUpdateState.class, str);
        }

        public static AppUpdateState[] values() {
            return (AppUpdateState[]) $VALUES.clone();
        }
    }

    public AppUpdaterImpl(@NotNull InterfaceC19118b appUpdateManager, @NotNull AppUpdateEligibilityCheck appUpdateEligibilityCheck, @NotNull SystemEventLogger logger, @NotNull SharedPreferences sharedPreferences, @NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(appUpdateManager, "appUpdateManager");
        Intrinsics.checkNotNullParameter(appUpdateEligibilityCheck, "appUpdateEligibilityCheck");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        this.appUpdateManager = appUpdateManager;
        this.appUpdateEligibilityCheck = appUpdateEligibilityCheck;
        this.logger = logger;
        this.sharedPreferences = sharedPreferences;
        this.appVersion = appVersion;
    }

    private final boolean isUpdateAvailable(C19116a c19116a) {
        return c19116a.m52121c() == 2;
    }

    private final boolean isUpdateInProgress(C19116a c19116a) {
        return c19116a.m52121c() == 3;
    }

    private final void logToTelemetry(Map<String, String> data) {
        SystemEventLogger.DefaultImpls.log$default(this.logger, new AppUpdateEvent(), C41077t.m123597q(C41076s.m123584f(TuplesKt.m122991a("updateType", "IMMEDIATE")), data), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resumeUpdateIfInProgress$lambda$2(AppUpdaterImpl appUpdaterImpl, AbstractC26144b abstractC26144b, C19116a c19116a) {
        Intrinsics.m123812g(c19116a);
        if (appUpdaterImpl.isUpdateInProgress(c19116a)) {
            appUpdaterImpl.showImmediateUpdateDialog(c19116a, abstractC26144b);
        }
        return Unit.f159932a;
    }

    private final boolean shouldCheckForAppUpdate() {
        return this.appUpdateEligibilityCheck.shouldCheckForAppUpdate();
    }

    private final void showImmediateUpdateDialog(C19116a info, AbstractC26144b<IntentSenderRequest> launcher) {
        logToTelemetry(C41077t.m123594n(TuplesKt.m122991a("updateState", (this.appUpdateManager.mo52126a(info, launcher, AbstractC19121d.m52129c(1)) ? AppUpdateState.REQUESTED : AppUpdateState.FAILED_TO_REQUEST).name()), TuplesKt.m122991a("updateAvailability", updateAvailabilityString(info))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showUpdateDialogIfEligible$lambda$0(AppUpdaterImpl appUpdaterImpl, AbstractC26144b abstractC26144b, C19116a c19116a) {
        Intrinsics.m123812g(c19116a);
        if (appUpdaterImpl.isUpdateAvailable(c19116a) && c19116a.m52119a(1)) {
            appUpdaterImpl.showImmediateUpdateDialog(c19116a, abstractC26144b);
        }
        return Unit.f159932a;
    }

    private final String updateAvailabilityString(C19116a c19116a) {
        int iM52121c = c19116a.m52121c();
        return iM52121c != 1 ? iM52121c != 2 ? iM52121c != 3 ? "UNKNOWN" : "DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS" : "UPDATE_AVAILABLE" : "UPDATE_NOT_AVAILABLE";
    }

    @Override // com.expedia.bookings.appupdate.AppUpdater
    public void handleUpdateResult(@NotNull ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        logToTelemetry(C41077t.m123594n(TuplesKt.m122991a("resultCode", String.valueOf(result.m4785b())), TuplesKt.m122991a("updateState", "COMPLETE")));
    }

    @Override // com.expedia.bookings.appupdate.AppUpdater
    public void recommendedUpdateBannerDismissed() {
        String str = VERSION_KEY + this.appVersion;
        this.sharedPreferences.edit().putInt(str, this.sharedPreferences.getInt(str, 0) + 1).putString(VERSION_KEY_TIME + this.appVersion, LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)).apply();
    }

    @Override // com.expedia.bookings.appupdate.AppUpdater
    public void resumeUpdateIfInProgress(@NotNull final AbstractC26144b<IntentSenderRequest> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        if (shouldCheckForAppUpdate()) {
            Task<C19116a> taskMo52127b = this.appUpdateManager.mo52127b();
            Intrinsics.checkNotNullExpressionValue(taskMo52127b, "getAppUpdateInfo(...)");
            final Function1 function1 = new Function1() { // from class: com.expedia.bookings.appupdate.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppUpdaterImpl.resumeUpdateIfInProgress$lambda$2(this.f48193d, launcher, (C19116a) obj);
                }
            };
            taskMo52127b.addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.bookings.appupdate.d
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
    }

    @Override // com.expedia.bookings.appupdate.AppUpdater
    public boolean shouldShowRecommendedUpdate() {
        String str = VERSION_KEY + this.appVersion;
        String str2 = VERSION_KEY_TIME + this.appVersion;
        int i14 = this.sharedPreferences.getInt(str, 0);
        String string = this.sharedPreferences.getString(str2, null);
        if (string == null) {
            return true;
        }
        return i14 < 3 && LocalDate.now().isAfter(LocalDate.parse(string, DateTimeFormatter.ISO_LOCAL_DATE).plusDays(6L));
    }

    @Override // com.expedia.bookings.appupdate.AppUpdater
    public void showUpdateDialogIfEligible(@NotNull final AbstractC26144b<IntentSenderRequest> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        if (shouldCheckForAppUpdate()) {
            Task<C19116a> taskMo52127b = this.appUpdateManager.mo52127b();
            Intrinsics.checkNotNullExpressionValue(taskMo52127b, "getAppUpdateInfo(...)");
            final Function1 function1 = new Function1() { // from class: com.expedia.bookings.appupdate.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppUpdaterImpl.showUpdateDialogIfEligible$lambda$0(this.f48190d, launcher, (C19116a) obj);
                }
            };
            taskMo52127b.addOnSuccessListener(new OnSuccessListener() { // from class: com.expedia.bookings.appupdate.b
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
    }
}
