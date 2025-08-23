package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.C4636b;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.utils.AsynchronousPersistenceSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedPreferencesModule.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/SharedPreferencesModule;", "", "<init>", "()V", "provideSharedPreferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "provideUniqueIdentifierPersistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "sharedPreferences", "provideDefaultPersistenceProvider", "bexApiBucketingPreferencesProvider", "provideUniqueIdentifierSharedPreferences", "provideSplashScreenAnimationPreferences", "provideFeatureConfigPersistence", "provideForceBucketPersistence", "provideDeeplinkTraceIdPersistence", "provideProfileCompletenessPersistence", "provideTakeOverPersistence", "providePropertyComparePersistence", "provideCacheControlStaleIfErrorPersistence", "provideCustomHeaderPersistence", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SharedPreferencesModule {
    public static final int $stable = 0;

    @NotNull
    public static final SharedPreferencesModule INSTANCE = new SharedPreferencesModule();

    private SharedPreferencesModule() {
    }

    @NotNull
    public final PersistenceProvider bexApiBucketingPreferencesProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("PREF_DEVICE_ID", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideCacheControlStaleIfErrorPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.CACHE_CONTROL, 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideCustomHeaderPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("CustomHeaderSharedPreferences", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideDeeplinkTraceIdPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("deeplinkTraceSharedPrefs", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideDefaultPersistenceProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesM22110a = C4636b.m22110a(context);
        Intrinsics.m123812g(sharedPreferencesM22110a);
        return new AsynchronousPersistenceSource(sharedPreferencesM22110a);
    }

    @NotNull
    public final PersistenceProvider provideFeatureConfigPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(SatelliteFeatureConfigManager.PREFS_FILE_NAME, 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideForceBucketPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("ForceBucketPrefs", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideProfileCompletenessPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("ProfileCompletenessSharedPreferences", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider providePropertyComparePersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("lodgingComparePreferences", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final SharedPreferences provideSharedPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesM22110a = C4636b.m22110a(context);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesM22110a, "getDefaultSharedPreferences(...)");
        return sharedPreferencesM22110a;
    }

    @NotNull
    public final PersistenceProvider provideSplashScreenAnimationPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("splashScreenSharedPreferencesInstance", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideTakeOverPersistence(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(Constants.TRIP_OVERVIEW_PAGE_TAKE_OVER, 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final PersistenceProvider provideUniqueIdentifierPersistenceProvider(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    public final SharedPreferences provideUniqueIdentifierSharedPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("PREF_DEVICE_ID", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }
}
