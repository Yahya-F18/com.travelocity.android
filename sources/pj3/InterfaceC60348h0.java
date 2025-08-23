package pj3;

import ij3.AbstractC34821j;
import java.lang.reflect.Type;
import zj3.C87927n;
import zj3.C87928o;

/* compiled from: TypeResolutionContext.java */
/* renamed from: pj3.h0 */
/* loaded from: classes10.dex */
public interface InterfaceC60348h0 {

    /* compiled from: TypeResolutionContext.java */
    /* renamed from: pj3.h0$a */
    public static class a implements InterfaceC60348h0 {

        /* renamed from: d */
        public final C87928o f240002d;

        /* renamed from: e */
        public final C87927n f240003e;

        public a(C87928o c87928o, C87927n c87927n) {
            this.f240002d = c87928o;
            this.f240003e = c87927n;
        }

        @Override // pj3.InterfaceC60348h0
        /* renamed from: a */
        public AbstractC34821j mo188308a(Type type) {
            return this.f240002d.m276597O(type, this.f240003e);
        }
    }

    /* renamed from: a */
    AbstractC34821j mo188308a(Type type);
}
