package p334j3;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import p334j3.C36087f;
import p334j3.C36088g;

/* compiled from: CallbackWithHandler.java */
/* renamed from: j3.a */
/* loaded from: classes.dex */
public class C36082a {

    /* renamed from: a */
    @NonNull
    public final C36088g.c f138363a;

    /* renamed from: b */
    @NonNull
    public final Handler f138364b;

    /* compiled from: CallbackWithHandler.java */
    /* renamed from: j3.a$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C36088g.c f138365d;

        /* renamed from: e */
        public final /* synthetic */ Typeface f138366e;

        public a(C36088g.c cVar, Typeface typeface) {
            this.f138365d = cVar;
            this.f138366e = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f138365d.mo31315b(this.f138366e);
        }
    }

    /* compiled from: CallbackWithHandler.java */
    /* renamed from: j3.a$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C36088g.c f138368d;

        /* renamed from: e */
        public final /* synthetic */ int f138369e;

        public b(C36088g.c cVar, int i14) {
            this.f138368d = cVar;
            this.f138369e = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f138368d.mo31314a(this.f138369e);
        }
    }

    public C36082a(@NonNull C36088g.c cVar, @NonNull Handler handler) {
        this.f138363a = cVar;
        this.f138364b = handler;
    }

    /* renamed from: a */
    public final void m107957a(int i14) {
        this.f138364b.post(new b(this.f138363a, i14));
    }

    /* renamed from: b */
    public void m107958b(@NonNull C36087f.e eVar) {
        if (eVar.m107986a()) {
            m107959c(eVar.f138393a);
        } else {
            m107957a(eVar.f138394b);
        }
    }

    /* renamed from: c */
    public final void m107959c(@NonNull Typeface typeface) {
        this.f138364b.post(new a(this.f138363a, typeface));
    }
}
