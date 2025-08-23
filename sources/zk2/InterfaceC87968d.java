package zk2;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PermissionRequesterHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lzk2/d;", "", "", "permission", "Landroid/content/Context;", "context", "", "shouldShowPermissionPrompt", "(Ljava/lang/String;Landroid/content/Context;)Z", "", "onPermissionRequested", "(Ljava/lang/String;Landroid/content/Context;)V", "isGranted", "onPermissionResult", "(Ljava/lang/String;ZLandroid/content/Context;)V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zk2.d */
/* loaded from: classes2.dex */
public interface InterfaceC87968d {
    void onPermissionRequested(@NotNull String permission, @NotNull Context context);

    void onPermissionResult(@NotNull String permission, boolean isGranted, @NotNull Context context);

    boolean shouldShowPermissionPrompt(@NotNull String permission, @NotNull Context context);
}
