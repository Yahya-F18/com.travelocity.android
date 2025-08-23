package kn3;

import androidx.annotation.NonNull;
import go3.InterfaceC30522a;
import go3.InterfaceC30523b;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import qn3.AbstractC62696f0;
import qn3.AbstractC62698g0;

/* compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* renamed from: kn3.d */
/* loaded from: classes10.dex */
public final class C40945d implements InterfaceC40942a {

    /* renamed from: c */
    public static final InterfaceC40949h f159464c = new b();

    /* renamed from: a */
    public final InterfaceC30522a<InterfaceC40942a> f159465a;

    /* renamed from: b */
    public final AtomicReference<InterfaceC40942a> f159466b = new AtomicReference<>(null);

    /* compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    /* renamed from: kn3.d$b */
    public static final class b implements InterfaceC40949h {
        public b() {
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: a */
        public File mo122773a() {
            return null;
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: b */
        public AbstractC62696f0.a mo122774b() {
            return null;
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: c */
        public File mo122775c() {
            return null;
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: d */
        public File mo122776d() {
            return null;
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: e */
        public File mo122777e() {
            return null;
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: f */
        public File mo122778f() {
            return null;
        }

        @Override // kn3.InterfaceC40949h
        /* renamed from: g */
        public File mo122779g() {
            return null;
        }
    }

    public C40945d(InterfaceC30522a<InterfaceC40942a> interfaceC30522a) {
        this.f159465a = interfaceC30522a;
        interfaceC30522a.mo91078a(new InterfaceC30522a.a() { // from class: kn3.b
            @Override // go3.InterfaceC30522a.a
            /* renamed from: a */
            public final void mo91079a(InterfaceC30523b interfaceC30523b) {
                C40945d.m122772f(this.f159459a, interfaceC30523b);
            }
        });
    }

    /* renamed from: f */
    public static /* synthetic */ void m122772f(C40945d c40945d, InterfaceC30523b interfaceC30523b) {
        c40945d.getClass();
        C40948g.m122788f().m122790b("Crashlytics native component now available.");
        c40945d.f159466b.set((InterfaceC40942a) interfaceC30523b.get());
    }

    @Override // kn3.InterfaceC40942a
    @NonNull
    /* renamed from: a */
    public InterfaceC40949h mo122767a(@NonNull String str) {
        InterfaceC40942a interfaceC40942a = this.f159466b.get();
        return interfaceC40942a == null ? f159464c : interfaceC40942a.mo122767a(str);
    }

    @Override // kn3.InterfaceC40942a
    /* renamed from: b */
    public boolean mo122768b() {
        InterfaceC40942a interfaceC40942a = this.f159466b.get();
        return interfaceC40942a != null && interfaceC40942a.mo122768b();
    }

    @Override // kn3.InterfaceC40942a
    /* renamed from: c */
    public boolean mo122769c(@NonNull String str) {
        InterfaceC40942a interfaceC40942a = this.f159466b.get();
        return interfaceC40942a != null && interfaceC40942a.mo122769c(str);
    }

    @Override // kn3.InterfaceC40942a
    /* renamed from: d */
    public void mo122770d(@NonNull final String str, @NonNull final String str2, final long j14, @NonNull final AbstractC62698g0 abstractC62698g0) {
        C40948g.m122788f().m122796i("Deferring native open session: " + str);
        this.f159465a.mo91078a(new InterfaceC30522a.a() { // from class: kn3.c
            @Override // go3.InterfaceC30522a.a
            /* renamed from: a */
            public final void mo91079a(InterfaceC30523b interfaceC30523b) {
                ((InterfaceC40942a) interfaceC30523b.get()).mo122770d(str, str2, j14, abstractC62698g0);
            }
        });
    }
}
