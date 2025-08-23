package cg0;

import android.content.Context;
import com.datadog.android.core.internal.system.SystemInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpSystemInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcg0/h;", "Lcg0/i;", "<init>", "()V", "Landroid/content/Context;", "context", "", "register", "(Landroid/content/Context;)V", "unregister", "Lcom/datadog/android/core/internal/system/a;", "getLatestSystemInfo", "()Lcom/datadog/android/core/internal/system/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cg0.h */
/* loaded from: classes17.dex */
public final class C8159h implements InterfaceC8160i {
    @Override // cg0.InterfaceC8160i
    @NotNull
    public SystemInfo getLatestSystemInfo() {
        return new SystemInfo(false, 0, false, false, 15, null);
    }

    @Override // cg0.InterfaceC8160i
    public void register(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // cg0.InterfaceC8160i
    public void unregister(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
