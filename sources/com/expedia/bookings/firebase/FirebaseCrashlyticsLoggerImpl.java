package com.expedia.bookings.firebase;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import jn3.C37337h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FirebaseCrashlyticsLoggerImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0018J\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0016\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/firebase/FirebaseCrashlyticsLoggerImpl;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Ljn3/h;", "firebaseCrashlytics", "<init>", "(Ljn3/h;)V", "Lkotlin/Function0;", "", "block", "runCatchingWithLogging", "(Lkotlin/jvm/functions/Function0;)V", "", GrowthMobileProviderImpl.MESSAGE, "logMessage", "(Ljava/lang/String;)V", "", "exception", "logException", "(Ljava/lang/Throwable;)V", Element.JSON_PROPERTY_KEY, "", "value", "setCustomKey", "(Ljava/lang/String;I)V", "(Ljava/lang/String;Ljava/lang/String;)V", "", "(Ljava/lang/String;Z)V", "userId", "setUserId", "Ljn3/h;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FirebaseCrashlyticsLoggerImpl implements FirebaseCrashlyticsLogger {
    public static final int $stable = 8;

    @NotNull
    private final C37337h firebaseCrashlytics;

    public FirebaseCrashlyticsLoggerImpl(@NotNull C37337h firebaseCrashlytics) {
        Intrinsics.checkNotNullParameter(firebaseCrashlytics, "firebaseCrashlytics");
        this.firebaseCrashlytics = firebaseCrashlytics;
    }

    private final void runCatchingWithLogging(Function0<Unit> block) {
        try {
            block.invoke();
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger
    public void logException(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        try {
            this.firebaseCrashlytics.m111593e(exception);
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger
    public void logMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            this.firebaseCrashlytics.m111592d(message);
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger
    public void setCustomKey(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.firebaseCrashlytics.m111595g(key, value);
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger
    public void setUserId(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        try {
            this.firebaseCrashlytics.m111598j(userId);
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger
    public void setCustomKey(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            this.firebaseCrashlytics.m111596h(key, value);
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }

    @Override // com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger
    public void setCustomKey(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.firebaseCrashlytics.m111597i(key, value);
        } catch (Exception e14) {
            Log.m41491e("Error while calling Firebase Crashlytics", e14);
        }
    }
}
