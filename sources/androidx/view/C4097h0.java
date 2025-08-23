package androidx.view;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import p419m.C45720b;

/* compiled from: MediatorLiveData.java */
/* renamed from: androidx.lifecycle.h0 */
/* loaded from: classes.dex */
public class C4097h0<T> extends C4103j0<T> {

    /* renamed from: l */
    public C45720b<AbstractC4088e0<?>, a<?>> f22518l;

    /* compiled from: MediatorLiveData.java */
    /* renamed from: androidx.lifecycle.h0$a */
    public static class a<V> implements InterfaceC4106k0<V> {

        /* renamed from: d */
        public final AbstractC4088e0<V> f22519d;

        /* renamed from: e */
        public final InterfaceC4106k0<? super V> f22520e;

        /* renamed from: f */
        public int f22521f = -1;

        public a(AbstractC4088e0<V> abstractC4088e0, InterfaceC4106k0<? super V> interfaceC4106k0) {
            this.f22519d = abstractC4088e0;
            this.f22520e = interfaceC4106k0;
        }

        /* renamed from: a */
        public void m18701a() {
            this.f22519d.m18670k(this);
        }

        /* renamed from: b */
        public void m18702b() {
            this.f22519d.mo18674o(this);
        }

        @Override // androidx.view.InterfaceC4106k0
        public void onChanged(V v14) {
            if (this.f22521f != this.f22519d.m18666g()) {
                this.f22521f = this.f22519d.m18666g();
                this.f22520e.onChanged(v14);
            }
        }
    }

    public C4097h0() {
        this.f22518l = new C45720b<>();
    }

    @Override // androidx.view.AbstractC4088e0
    /* renamed from: l */
    public void mo18671l() {
        Iterator<Map.Entry<AbstractC4088e0<?>, a<?>>> it = this.f22518l.iterator();
        while (it.hasNext()) {
            it.next().getValue().m18701a();
        }
    }

    @Override // androidx.view.AbstractC4088e0
    /* renamed from: m */
    public void mo18672m() {
        Iterator<Map.Entry<AbstractC4088e0<?>, a<?>>> it = this.f22518l.iterator();
        while (it.hasNext()) {
            it.next().getValue().m18702b();
        }
    }

    /* renamed from: q */
    public <S> void m18699q(@NonNull AbstractC4088e0<S> abstractC4088e0, @NonNull InterfaceC4106k0<? super S> interfaceC4106k0) {
        if (abstractC4088e0 == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(abstractC4088e0, interfaceC4106k0);
        a<?> aVarMo144016m = this.f22518l.mo144016m(abstractC4088e0, aVar);
        if (aVarMo144016m != null && aVarMo144016m.f22520e != interfaceC4106k0) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarMo144016m == null && m18667h()) {
            aVar.m18701a();
        }
    }

    /* renamed from: r */
    public <S> void m18700r(@NonNull AbstractC4088e0<S> abstractC4088e0) {
        a<?> aVarMo144017n = this.f22518l.mo144017n(abstractC4088e0);
        if (aVarMo144017n != null) {
            aVarMo144017n.m18702b();
        }
    }

    public C4097h0(T t14) {
        super(t14);
        this.f22518l = new C45720b<>();
    }
}
