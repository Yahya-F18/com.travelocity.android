package hn3;

import androidx.annotation.NonNull;
import go3.InterfaceC30522a;
import go3.InterfaceC30523b;

/* compiled from: OptionalProvider.java */
/* renamed from: hn3.y */
/* loaded from: classes10.dex */
public class C32524y<T> implements InterfaceC30523b<T>, InterfaceC30522a<T> {

    /* renamed from: c */
    public static final InterfaceC30522a.a<Object> f122251c = new InterfaceC30522a.a() { // from class: hn3.v
        @Override // go3.InterfaceC30522a.a
        /* renamed from: a */
        public final void mo91079a(InterfaceC30523b interfaceC30523b) {
            C32524y.m96296d(interfaceC30523b);
        }
    };

    /* renamed from: d */
    public static final InterfaceC30523b<Object> f122252d = new InterfaceC30523b() { // from class: hn3.w
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return C32524y.m96294b();
        }
    };

    /* renamed from: a */
    public InterfaceC30522a.a<T> f122253a;

    /* renamed from: b */
    public volatile InterfaceC30523b<T> f122254b;

    public C32524y(InterfaceC30522a.a<T> aVar, InterfaceC30523b<T> interfaceC30523b) {
        this.f122253a = aVar;
        this.f122254b = interfaceC30523b;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m96294b() {
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ void m96295c(InterfaceC30522a.a aVar, InterfaceC30522a.a aVar2, InterfaceC30523b interfaceC30523b) {
        aVar.mo91079a(interfaceC30523b);
        aVar2.mo91079a(interfaceC30523b);
    }

    /* renamed from: e */
    public static <T> C32524y<T> m96297e() {
        return new C32524y<>(f122251c, f122252d);
    }

    /* renamed from: f */
    public static <T> C32524y<T> m96298f(InterfaceC30523b<T> interfaceC30523b) {
        return new C32524y<>(null, interfaceC30523b);
    }

    @Override // go3.InterfaceC30522a
    /* renamed from: a */
    public void mo91078a(@NonNull final InterfaceC30522a.a<T> aVar) {
        InterfaceC30523b<T> interfaceC30523b;
        InterfaceC30523b<T> interfaceC30523b2;
        InterfaceC30523b<T> interfaceC30523b3 = this.f122254b;
        InterfaceC30523b<Object> interfaceC30523b4 = f122252d;
        if (interfaceC30523b3 != interfaceC30523b4) {
            aVar.mo91079a(interfaceC30523b3);
            return;
        }
        synchronized (this) {
            interfaceC30523b = this.f122254b;
            if (interfaceC30523b != interfaceC30523b4) {
                interfaceC30523b2 = interfaceC30523b;
            } else {
                final InterfaceC30522a.a<T> aVar2 = this.f122253a;
                this.f122253a = new InterfaceC30522a.a() { // from class: hn3.x
                    @Override // go3.InterfaceC30522a.a
                    /* renamed from: a */
                    public final void mo91079a(InterfaceC30523b interfaceC30523b5) {
                        C32524y.m96295c(aVar2, aVar, interfaceC30523b5);
                    }
                };
                interfaceC30523b2 = null;
            }
        }
        if (interfaceC30523b2 != null) {
            aVar.mo91079a(interfaceC30523b);
        }
    }

    /* renamed from: g */
    public void m96299g(InterfaceC30523b<T> interfaceC30523b) {
        InterfaceC30522a.a<T> aVar;
        if (this.f122254b != f122252d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f122253a;
            this.f122253a = null;
            this.f122254b = interfaceC30523b;
        }
        aVar.mo91079a(interfaceC30523b);
    }

    @Override // go3.InterfaceC30523b
    public T get() {
        return this.f122254b.get();
    }

    /* renamed from: d */
    public static /* synthetic */ void m96296d(InterfaceC30523b interfaceC30523b) {
    }
}
