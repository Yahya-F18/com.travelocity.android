package p599s8;

import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.InterfaceC4892b;
import androidx.work.InterfaceC4897d0;
import java.util.HashMap;
import java.util.Map;
import p567r8.InterfaceC63861w;
import p731x8.C81815u;

/* compiled from: DelayedWorkTracker.java */
/* renamed from: s8.a */
/* loaded from: classes12.dex */
public class C68045a {

    /* renamed from: e */
    public static final String f272098e = AbstractC4957v.m23600i("DelayedWorkTracker");

    /* renamed from: a */
    public final InterfaceC63861w f272099a;

    /* renamed from: b */
    public final InterfaceC4897d0 f272100b;

    /* renamed from: c */
    public final InterfaceC4892b f272101c;

    /* renamed from: d */
    public final Map<String, Runnable> f272102d = new HashMap();

    /* compiled from: DelayedWorkTracker.java */
    /* renamed from: s8.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C81815u f272103d;

        public a(C81815u c81815u) {
            this.f272103d = c81815u;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4957v.m23598e().mo23601a(C68045a.f272098e, "Scheduling work " + this.f272103d.id);
            C68045a.this.f272099a.mo198668a(this.f272103d);
        }
    }

    public C68045a(@NonNull InterfaceC63861w interfaceC63861w, @NonNull InterfaceC4897d0 interfaceC4897d0, @NonNull InterfaceC4892b interfaceC4892b) {
        this.f272099a = interfaceC63861w;
        this.f272100b = interfaceC4897d0;
        this.f272101c = interfaceC4892b;
    }

    /* renamed from: a */
    public void m213557a(@NonNull C81815u c81815u, long j14) {
        Runnable runnableRemove = this.f272102d.remove(c81815u.id);
        if (runnableRemove != null) {
            this.f272100b.mo23366a(runnableRemove);
        }
        a aVar = new a(c81815u);
        this.f272102d.put(c81815u.id, aVar);
        this.f272100b.mo23367b(j14 - this.f272101c.currentTimeMillis(), aVar);
    }

    /* renamed from: b */
    public void m213558b(@NonNull String str) {
        Runnable runnableRemove = this.f272102d.remove(str);
        if (runnableRemove != null) {
            this.f272100b.mo23366a(runnableRemove);
        }
    }
}
