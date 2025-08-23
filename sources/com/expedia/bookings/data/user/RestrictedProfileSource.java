package com.expedia.bookings.data.user;

import android.app.Activity;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RestrictedProfileSource.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/user/RestrictedProfileSource;", "", "<init>", "()V", "isRestrictedProfile", "", "activity", "Landroid/app/Activity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RestrictedProfileSource {
    public static final int $stable = 0;

    public final boolean isRestrictedProfile(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return DeviceUtils.isRestrictedProfile(activity);
    }
}
