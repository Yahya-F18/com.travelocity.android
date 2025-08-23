package com.expedia.bookings.androidcommon.featureconfig;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.utils.Log;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SatelliteFeatureConfigManager.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/featureconfig/SatelliteFeatureConfigManager;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "cacheFeatureConfig", "", "supportedFeatureIds", "", "", "isEnabled", "", "featureString", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SatelliteFeatureConfigManager {

    @NotNull
    public static final String PREFS_FILE_NAME = "featureConfig";

    @NotNull
    public static final String PREFS_SUPPORTED_FEATURE_SET = "supportedFeatures";

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SatelliteFeatureConfigManager.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0007J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/featureconfig/SatelliteFeatureConfigManager$Companion;", "", "<init>", "()V", "PREFS_SUPPORTED_FEATURE_SET", "", "PREFS_FILE_NAME", "isFeatureEnabled", "", "context", "Landroid/content/Context;", "featureString", "cacheFeatureConfig", "", "supportedFeatureIds", "", "isEnabled", "isFeatureConfigPresent", "clearFeatureConfig", "getFeatureConfigPreferences", "Landroid/content/SharedPreferences;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SharedPreferences getFeatureConfigPreferences(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SatelliteFeatureConfigManager.PREFS_FILE_NAME, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        @JvmStatic
        public final void cacheFeatureConfig(@NotNull Context context, @NotNull List<String> supportedFeatureIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(supportedFeatureIds, "supportedFeatureIds");
            new SatelliteFeatureConfigManager(getFeatureConfigPreferences(context)).cacheFeatureConfig(supportedFeatureIds);
        }

        @JvmStatic
        public final void clearFeatureConfig(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            getFeatureConfigPreferences(context).edit().clear().apply();
        }

        @JvmStatic
        public final boolean isEnabled(@NotNull Context context, @NotNull String featureString) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(featureString, "featureString");
            Set<String> stringSet = getFeatureConfigPreferences(context).getStringSet(SatelliteFeatureConfigManager.PREFS_SUPPORTED_FEATURE_SET, C41081x.m123629e());
            return BoolExtensionsKt.orFalse(stringSet != null ? Boolean.valueOf(stringSet.contains(featureString)) : null);
        }

        @JvmStatic
        public final boolean isFeatureConfigPresent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Set<String> stringSet = getFeatureConfigPreferences(context).getStringSet(SatelliteFeatureConfigManager.PREFS_SUPPORTED_FEATURE_SET, C41081x.m123629e());
            return !(stringSet == null || stringSet.isEmpty());
        }

        @JvmStatic
        public final boolean isFeatureEnabled(@NotNull Context context, @NotNull String featureString) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(featureString, "featureString");
            return isEnabled(context, featureString);
        }

        private Companion() {
        }
    }

    public SatelliteFeatureConfigManager(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    @JvmStatic
    public static final void cacheFeatureConfig(@NotNull Context context, @NotNull List<String> list) {
        INSTANCE.cacheFeatureConfig(context, list);
    }

    @JvmStatic
    public static final void clearFeatureConfig(@NotNull Context context) {
        INSTANCE.clearFeatureConfig(context);
    }

    @JvmStatic
    public static final boolean isEnabled(@NotNull Context context, @NotNull String str) {
        return INSTANCE.isEnabled(context, str);
    }

    @JvmStatic
    public static final boolean isFeatureConfigPresent(@NotNull Context context) {
        return INSTANCE.isFeatureConfigPresent(context);
    }

    @JvmStatic
    public static final boolean isFeatureEnabled(@NotNull Context context, @NotNull String str) {
        return INSTANCE.isFeatureEnabled(context, str);
    }

    public final void cacheFeatureConfig(@NotNull List<String> supportedFeatureIds) {
        Intrinsics.checkNotNullParameter(supportedFeatureIds, "supportedFeatureIds");
        Set<String> setV1 = CollectionsKt.m123362v1(supportedFeatureIds);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putStringSet(PREFS_SUPPORTED_FEATURE_SET, setV1);
        editorEdit.apply();
        Log.m40552d("ABACUS_DOWNLOAD", "cache flags and tests: " + setV1.size());
    }

    public final boolean isEnabled(@NotNull String featureString) {
        Intrinsics.checkNotNullParameter(featureString, "featureString");
        Set<String> stringSet = this.sharedPreferences.getStringSet(PREFS_SUPPORTED_FEATURE_SET, C41081x.m123629e());
        return BoolExtensionsKt.orFalse(stringSet != null ? Boolean.valueOf(stringSet.contains(featureString)) : null);
    }
}
