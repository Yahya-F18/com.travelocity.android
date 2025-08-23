package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.legacy.LoggingProvider;
import com.expedia.analytics.legacy.NoOpLoggingProvider;
import com.expedia.analytics.legacy.RemoteDebugLoggingProviderImpl;
import com.expedia.bookings.activity.BaseExpediaBookingApp;
import com.expedia.bookings.firebase.FirebaseCrashlyticsLoggerImpl;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.notification.NotificationTokenChangeHandler;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.server.NetworkConnectivityDispatcher;
import com.expedia.bookings.services.NonFatalLogger;
import com.google.firebase.C19306c;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import jn3.C37337h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po3.C60766e;
import po3.C60769h;

/* compiled from: FirebaseModule.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010$\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001cH\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010(\u001a\u00020%H\u0001¢\u0006\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/dagger/FirebaseModule;", "", "<init>", "()V", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "crashlyticsLogger", "Lcom/expedia/analytics/legacy/LoggingProvider;", "provideLoggingProvider", "(Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)Lcom/expedia/analytics/legacy/LoggingProvider;", "provideFirebaseCrashlyticsLogger", "()Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/bookings/dagger/CrashlyticsUtils;", "crashlyticsUtils", "Lcom/expedia/bookings/services/NonFatalLogger;", "providesNonFatalLogger", "(Lcom/expedia/bookings/dagger/CrashlyticsUtils;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)Lcom/expedia/bookings/services/NonFatalLogger;", "Landroid/content/Context;", "context", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "provideFireBaseAnalytics", "(Landroid/content/Context;)Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lcom/google/firebase/messaging/FirebaseMessaging;", "provideFirebaseMessaging$project_travelocityRelease", "()Lcom/google/firebase/messaging/FirebaseMessaging;", "provideFirebaseMessaging", "firebaseMessaging", "Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;", "connectivityDispatcher", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "provideFirebaseTokenKeeper$project_travelocityRelease", "(Lcom/google/firebase/messaging/FirebaseMessaging;Lcom/expedia/bookings/server/NetworkConnectivityDispatcher;)Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "provideFirebaseTokenKeeper", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/NotificationTokenChangeHandler;", "provideNotificationTokenChangeHandler$project_travelocityRelease", "(Lcom/expedia/bookings/notification/FirebaseTokenKeeper;)Lcom/expedia/bookings/notification/NotificationTokenChangeHandler;", "provideNotificationTokenChangeHandler", "Lpo3/e;", "provideFirebasePerformance$project_travelocityRelease", "()Lpo3/e;", "provideFirebasePerformance", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FirebaseModule {
    public static final int $stable = 0;

    @NotNull
    public static final FirebaseModule INSTANCE = new FirebaseModule();

    private FirebaseModule() {
    }

    @NotNull
    public final FirebaseAnalytics provideFireBaseAnalytics(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        return firebaseAnalytics;
    }

    @NotNull
    public final FirebaseCrashlyticsLogger provideFirebaseCrashlyticsLogger() {
        C37337h c37337hM111590b = C37337h.m111590b();
        Intrinsics.checkNotNullExpressionValue(c37337hM111590b, "getInstance(...)");
        return new FirebaseCrashlyticsLoggerImpl(c37337hM111590b);
    }

    @NotNull
    public final FirebaseMessaging provideFirebaseMessaging$project_travelocityRelease() {
        FirebaseMessaging firebaseMessagingM53368q = FirebaseMessaging.m53368q();
        Intrinsics.checkNotNullExpressionValue(firebaseMessagingM53368q, "getInstance(...)");
        return firebaseMessagingM53368q;
    }

    @NotNull
    public final C60766e provideFirebasePerformance$project_travelocityRelease() {
        return C60769h.m189721a(C19306c.f63828a);
    }

    @NotNull
    public final FirebaseTokenKeeper provideFirebaseTokenKeeper$project_travelocityRelease(@NotNull FirebaseMessaging firebaseMessaging, @NotNull NetworkConnectivityDispatcher connectivityDispatcher) {
        Intrinsics.checkNotNullParameter(firebaseMessaging, "firebaseMessaging");
        Intrinsics.checkNotNullParameter(connectivityDispatcher, "connectivityDispatcher");
        return new FirebaseTokenKeeper(firebaseMessaging, connectivityDispatcher);
    }

    @NotNull
    public final LoggingProvider provideLoggingProvider(@NotNull FirebaseCrashlyticsLogger crashlyticsLogger) {
        Intrinsics.checkNotNullParameter(crashlyticsLogger, "crashlyticsLogger");
        return BaseExpediaBookingApp.isAutomation() ? new NoOpLoggingProvider() : new RemoteDebugLoggingProviderImpl(crashlyticsLogger);
    }

    @NotNull
    public final NotificationTokenChangeHandler provideNotificationTokenChangeHandler$project_travelocityRelease(@NotNull FirebaseTokenKeeper firebaseTokenKeeper) {
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        return new NotificationTokenChangeHandler(firebaseTokenKeeper);
    }

    @NotNull
    public final NonFatalLogger providesNonFatalLogger(@NotNull CrashlyticsUtils crashlyticsUtils, @NotNull FirebaseCrashlyticsLogger crashlyticsLogger) {
        Intrinsics.checkNotNullParameter(crashlyticsUtils, "crashlyticsUtils");
        Intrinsics.checkNotNullParameter(crashlyticsLogger, "crashlyticsLogger");
        return new CrashlyticsNonFatalLogger(crashlyticsUtils, crashlyticsLogger, BaseExpediaBookingApp.isAutomation());
    }
}
