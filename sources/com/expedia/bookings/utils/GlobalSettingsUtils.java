package com.expedia.bookings.utils;

import android.content.Context;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalSettingsUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/utils/GlobalSettingsUtils;", "", "<init>", "()V", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GlobalSettingsUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: GlobalSettingsUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/GlobalSettingsUtils$Companion;", "", "<init>", "()V", "getAnimatorDurationScale", "", "context", "Landroid/content/Context;", "isDontKeepActivitiesEnabled", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final float getAnimatorDurationScale(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        }

        @JvmStatic
        public final boolean isDontKeepActivitiesEnabled(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Settings.Global.getInt(context.getContentResolver(), "always_finish_activities", 0) != 0;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final float getAnimatorDurationScale(@NotNull Context context) {
        return INSTANCE.getAnimatorDurationScale(context);
    }

    @JvmStatic
    public static final boolean isDontKeepActivitiesEnabled(@NotNull Context context) {
        return INSTANCE.isDontKeepActivitiesEnabled(context);
    }
}
