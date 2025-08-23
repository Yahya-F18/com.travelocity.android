package yr3;

import xt3.InterfaceC83974a;

/* compiled from: Providers.java */
/* renamed from: yr3.h */
/* loaded from: classes11.dex */
public final class C86012h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Providers.java */
    /* renamed from: yr3.h$a */
    public class a<T> implements InterfaceC86011g<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC83974a f354821a;

        public a(InterfaceC83974a interfaceC83974a) {
            this.f354821a = interfaceC83974a;
        }

        @Override // xt3.InterfaceC83974a
        public T get() {
            return (T) this.f354821a.get();
        }
    }

    /* renamed from: a */
    public static <T> InterfaceC86011g<T> m270123a(InterfaceC83974a<T> interfaceC83974a) {
        C86010f.m270119b(interfaceC83974a);
        return new a(interfaceC83974a);
    }
}
