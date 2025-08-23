package nj3;

import aj3.InterfaceC1140h;
import ak3.C1263h;
import ak3.C1266k;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.C34817f;
import ij3.EnumC34827p;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Predicate;
import lj3.InterfaceC44144q;
import nj3.C55317c0;
import pj3.AbstractC60351j;
import pj3.C60337c;
import pj3.C60343f;
import pj3.C60353k;

/* compiled from: StdKeyDeserializers.java */
/* renamed from: nj3.e0 */
/* loaded from: classes10.dex */
public class C55321e0 implements InterfaceC44144q, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: b */
    public static /* synthetic */ boolean m172201b(C60337c c60337c) {
        return (((C60353k) c60337c.f239903a).mo188385w() == 1 && ((C60353k) c60337c.f239903a).mo188387y(0) == String.class && c60337c.f239904b != InterfaceC1140h.a.PROPERTIES) ? false : true;
    }

    /* renamed from: c */
    public static AbstractC34826o m172202c(C34817f c34817f, AbstractC60351j abstractC60351j) throws SecurityException {
        if (abstractC60351j instanceof C60343f) {
            Constructor<?> constructorMo188293b = ((C60343f) abstractC60351j).mo188293b();
            if (c34817f.m121993b()) {
                C1263h.m3892g(constructorMo188293b, c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            return new C55317c0.c(constructorMo188293b);
        }
        Method methodMo188293b = ((C60353k) abstractC60351j).mo188293b();
        if (c34817f.m121993b()) {
            C1263h.m3892g(methodMo188293b, c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new C55317c0.d(methodMo188293b);
    }

    /* renamed from: d */
    public static C60353k m172203d(List<C60337c<C60353k, InterfaceC1140h.a>> list) throws JsonMappingException {
        C60353k c60353k = null;
        for (C60337c<C60353k, InterfaceC1140h.a> c60337c : list) {
            if (c60337c.f239904b != null) {
                if (c60353k != null) {
                    throw new IllegalArgumentException("Multiple suitable annotated Creator factory methods to be used as the Key deserializer for type " + C1263h.m3877X(((C60353k) c60337c.f239903a).mo188377l()));
                }
                c60353k = (C60353k) c60337c.f239903a;
            }
        }
        return c60353k;
    }

    /* renamed from: e */
    public static C60337c<C60343f, InterfaceC1140h.a> m172204e(AbstractC34814c abstractC34814c) {
        for (C60337c<C60343f, InterfaceC1140h.a> c60337c : abstractC34814c.mo103887u()) {
            C60343f c60343f = (C60343f) c60337c.f239903a;
            if (c60343f.mo188385w() == 1 && String.class == c60343f.mo188387y(0)) {
                return c60337c;
            }
        }
        return null;
    }

    /* renamed from: f */
    public static AbstractC34826o m172205f(C34817f c34817f, AbstractC34821j abstractC34821j, AbstractC34822k<?> abstractC34822k) {
        return new C55317c0.a(abstractC34821j.m104054r(), abstractC34822k);
    }

    /* renamed from: g */
    public static AbstractC34826o m172206g(C1266k c1266k) {
        return new C55317c0.b(c1266k, null);
    }

    /* renamed from: h */
    public static AbstractC34826o m172207h(C1266k c1266k, C60353k c60353k) {
        return new C55317c0.b(c1266k, c60353k);
    }

    /* renamed from: i */
    public static AbstractC34826o m172208i(C34817f c34817f, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34814c abstractC34814cM103928q0 = c34817f.m103928q0(abstractC34821j);
        C60337c<C60343f, InterfaceC1140h.a> c60337cM172204e = m172204e(abstractC34814cM103928q0);
        if (c60337cM172204e != null && c60337cM172204e.f239904b != null) {
            return m172202c(c34817f, (AbstractC60351j) c60337cM172204e.f239903a);
        }
        List<C60337c<C60353k, InterfaceC1140h.a>> listMo103889w = abstractC34814cM103928q0.mo103889w();
        listMo103889w.removeIf(new Predicate() { // from class: nj3.d0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C55321e0.m172201b((C60337c) obj);
            }
        });
        C60353k c60353kM172203d = m172203d(listMo103889w);
        if (c60353kM172203d != null) {
            return m172202c(c34817f, c60353kM172203d);
        }
        if (c60337cM172204e != null) {
            return m172202c(c34817f, (AbstractC60351j) c60337cM172204e.f239903a);
        }
        if (listMo103889w.isEmpty()) {
            return null;
        }
        return m172202c(c34817f, (AbstractC60351j) listMo103889w.get(0).f239903a);
    }

    @Override // lj3.InterfaceC44144q
    /* renamed from: a */
    public AbstractC34826o mo138919a(AbstractC34821j abstractC34821j, C34817f c34817f, AbstractC34814c abstractC34814c) throws JsonMappingException {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        if (clsM104054r.isPrimitive()) {
            clsM104054r = C1263h.m3909o0(clsM104054r);
        }
        return C55317c0.m172183g(clsM104054r);
    }
}
