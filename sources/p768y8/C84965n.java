package p768y8;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4088e0;
import androidx.view.C4097h0;
import androidx.view.InterfaceC4106k0;
import p011a9.InterfaceC0345b;
import p434n.InterfaceC53405a;

/* compiled from: LiveDataUtils.java */
/* renamed from: y8.n */
/* loaded from: classes12.dex */
public class C84965n {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* compiled from: LiveDataUtils.java */
    /* renamed from: y8.n$a */
    public class a<In> implements InterfaceC4106k0<In> {

        /* renamed from: d */
        public Out f349910d = null;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0345b f349911e;

        /* renamed from: f */
        public final /* synthetic */ Object f349912f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53405a f349913g;

        /* renamed from: h */
        public final /* synthetic */ C4097h0 f349914h;

        /* compiled from: LiveDataUtils.java */
        /* renamed from: y8.n$a$a, reason: collision with other inner class name */
        public class RunnableC90329a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Object f349915d;

            public RunnableC90329a(Object obj) {
                this.f349915d = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [Out, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.f349912f) {
                    try {
                        ?? Apply = a.this.f349913g.apply(this.f349915d);
                        a aVar = a.this;
                        Out out = aVar.f349910d;
                        if (out == 0 && Apply != 0) {
                            aVar.f349910d = Apply;
                            aVar.f349914h.mo18673n(Apply);
                        } else if (out != 0 && !out.equals(Apply)) {
                            a aVar2 = a.this;
                            aVar2.f349910d = Apply;
                            aVar2.f349914h.mo18673n(Apply);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }

        public a(InterfaceC0345b interfaceC0345b, Object obj, InterfaceC53405a interfaceC53405a, C4097h0 c4097h0) {
            this.f349911e = interfaceC0345b;
            this.f349912f = obj;
            this.f349913g = interfaceC53405a;
            this.f349914h = c4097h0;
        }

        @Override // androidx.view.InterfaceC4106k0
        public void onChanged(In in4) {
            this.f349911e.m953b(new RunnableC90329a(in4));
        }
    }

    @NonNull
    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public static <In, Out> AbstractC4088e0<Out> m267228a(@NonNull AbstractC4088e0<In> abstractC4088e0, @NonNull InterfaceC53405a<In, Out> interfaceC53405a, @NonNull InterfaceC0345b interfaceC0345b) {
        Object obj = new Object();
        C4097h0 c4097h0 = new C4097h0();
        c4097h0.m18699q(abstractC4088e0, new a(interfaceC0345b, obj, interfaceC53405a, c4097h0));
        return c4097h0;
    }
}
