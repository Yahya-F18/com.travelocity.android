package cg0;

import android.content.Context;
import com.datadog.android.core.internal.system.SystemInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcg0/i;", "", "Landroid/content/Context;", "context", "", "register", "(Landroid/content/Context;)V", "unregister", "Lcom/datadog/android/core/internal/system/a;", "getLatestSystemInfo", "()Lcom/datadog/android/core/internal/system/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cg0.i */
/* loaded from: classes17.dex */
public interface InterfaceC8160i {
    @NotNull
    SystemInfo getLatestSystemInfo();

    void register(@NotNull Context context);

    void unregister(@NotNull Context context);
}
