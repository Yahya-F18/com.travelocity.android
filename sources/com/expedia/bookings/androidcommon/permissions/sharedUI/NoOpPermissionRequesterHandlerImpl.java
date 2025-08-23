package com.expedia.bookings.androidcommon.permissions.sharedUI;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zk2.InterfaceC87968d;

/* compiled from: NoOpPermissionRequesterHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/sharedUI/NoOpPermissionRequesterHandlerImpl;", "Lzk2/d;", "<init>", "()V", "", "permission", "Landroid/content/Context;", "context", "", "onPermissionRequested", "(Ljava/lang/String;Landroid/content/Context;)V", "", "isGranted", "onPermissionResult", "(Ljava/lang/String;ZLandroid/content/Context;)V", "shouldShowPermissionPrompt", "(Ljava/lang/String;Landroid/content/Context;)Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NoOpPermissionRequesterHandlerImpl implements InterfaceC87968d {
    public static final int $stable = 0;

    @Override // zk2.InterfaceC87968d
    public void onPermissionRequested(@NotNull String permission, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // zk2.InterfaceC87968d
    public void onPermissionResult(@NotNull String permission, boolean isGranted, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // zk2.InterfaceC87968d
    public boolean shouldShowPermissionPrompt(@NotNull String permission, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }
}
