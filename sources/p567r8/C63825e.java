package p567r8;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.work.InterfaceC4897d0;
import p308i3.C33549g;

/* compiled from: DefaultRunnableScheduler.java */
/* renamed from: r8.e */
/* loaded from: classes12.dex */
public class C63825e implements InterfaceC4897d0 {

    /* renamed from: a */
    public final Handler f254561a = C33549g.m99656a(Looper.getMainLooper());

    @Override // androidx.work.InterfaceC4897d0
    /* renamed from: a */
    public void mo23366a(@NonNull Runnable runnable) {
        this.f254561a.removeCallbacks(runnable);
    }

    @Override // androidx.work.InterfaceC4897d0
    /* renamed from: b */
    public void mo23367b(long j14, @NonNull Runnable runnable) {
        this.f254561a.postDelayed(runnable, j14);
    }
}
