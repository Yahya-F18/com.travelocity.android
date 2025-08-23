package ir3;

import java.util.Map;
import java.util.Set;

/* compiled from: HandlerFinder.java */
/* renamed from: ir3.f */
/* loaded from: classes11.dex */
public interface InterfaceC35455f {

    /* renamed from: a */
    public static final InterfaceC35455f f135473a = new a();

    /* compiled from: HandlerFinder.java */
    /* renamed from: ir3.f$a */
    public static class a implements InterfaceC35455f {
        @Override // ir3.InterfaceC35455f
        /* renamed from: a */
        public Map<Class<?>, Set<C35453d>> mo105888a(Object obj) {
            return C35450a.m105876b(obj);
        }

        @Override // ir3.InterfaceC35455f
        /* renamed from: b */
        public Map<Class<?>, C35454e> mo105889b(Object obj) {
            return C35450a.m105875a(obj);
        }
    }

    /* renamed from: a */
    Map<Class<?>, Set<C35453d>> mo105888a(Object obj);

    /* renamed from: b */
    Map<Class<?>, C35454e> mo105889b(Object obj);
}
