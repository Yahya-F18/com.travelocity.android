package com.expedia.bookings.androidcommon.communicationCenter;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.C3731a;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UtilsExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, m122960d2 = {"shouldShowRequestPermissionRationale", "", "Landroid/content/Context;", "isDarkModeOn", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UtilsExtensionsKt {
    public static final boolean isDarkModeOn(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean shouldShowRequestPermissionRationale(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(context);
        if (appCompatActivityFindActivity != null) {
            return C3731a.m16212j(appCompatActivityFindActivity, "android.permission.POST_NOTIFICATIONS");
        }
        return false;
    }
}
