package pj3;

import ak3.C1263h;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pj3.AbstractC60363u;
import pj3.InterfaceC60348h0;
import zj3.C87928o;

/* compiled from: AnnotatedFieldCollector.java */
/* renamed from: pj3.i */
/* loaded from: classes10.dex */
public class C60349i extends C60364v {

    /* renamed from: d */
    public final C87928o f240004d;

    /* renamed from: e */
    public final AbstractC60363u.a f240005e;

    /* renamed from: f */
    public final boolean f240006f;

    /* compiled from: AnnotatedFieldCollector.java */
    /* renamed from: pj3.i$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC60348h0 f240007a;

        /* renamed from: b */
        public final Field f240008b;

        /* renamed from: c */
        public AbstractC60358p f240009c = AbstractC60358p.m188529e();

        public a(InterfaceC60348h0 interfaceC60348h0, Field field) {
            this.f240007a = interfaceC60348h0;
            this.f240008b = field;
        }

        /* renamed from: a */
        public C60347h m188476a() {
            return new C60347h(this.f240007a, this.f240008b, this.f240009c.mo188531b());
        }
    }

    public C60349i(AbstractC34813b abstractC34813b, C87928o c87928o, AbstractC60363u.a aVar, boolean z14) {
        super(abstractC34813b);
        this.f240004d = c87928o;
        this.f240005e = abstractC34813b == null ? null : aVar;
        this.f240006f = z14;
    }

    /* renamed from: m */
    public static List<C60347h> m188471m(AbstractC34813b abstractC34813b, InterfaceC60348h0 interfaceC60348h0, AbstractC60363u.a aVar, C87928o c87928o, AbstractC34821j abstractC34821j, boolean z14) {
        return new C60349i(abstractC34813b, c87928o, aVar, z14).m188475l(interfaceC60348h0, abstractC34821j);
    }

    /* renamed from: i */
    public final void m188472i(Class<?> cls, Class<?> cls2, Map<String, a> map) {
        a aVar;
        Iterator<Class<?>> it = C1263h.m3918x(cls, cls2, true).iterator();
        while (it.hasNext()) {
            for (Field field : it.next().getDeclaredFields()) {
                if (m188474k(field) && (aVar = map.get(field.getName())) != null) {
                    aVar.f240009c = m188573d(aVar.f240009c, field.getDeclaredAnnotations());
                }
            }
        }
    }

    /* renamed from: j */
    public final Map<String, a> m188473j(InterfaceC60348h0 interfaceC60348h0, AbstractC34821j abstractC34821j, Map<String, a> map) {
        AbstractC60363u.a aVar;
        Class<?> clsMo122030a;
        AbstractC34821j abstractC34821jMo104056t = abstractC34821j.mo104056t();
        if (abstractC34821jMo104056t == null) {
            return map;
        }
        Class<?> clsM104054r = abstractC34821j.m104054r();
        Map<String, a> mapM188473j = m188473j(new InterfaceC60348h0.a(this.f240004d, abstractC34821jMo104056t.mo104047h()), abstractC34821jMo104056t, map);
        for (Field field : clsM104054r.getDeclaredFields()) {
            if (m188474k(field)) {
                if (mapM188473j == null) {
                    mapM188473j = new LinkedHashMap<>();
                }
                a aVar2 = new a(interfaceC60348h0, field);
                if (this.f240006f) {
                    aVar2.f240009c = m188573d(aVar2.f240009c, field.getDeclaredAnnotations());
                }
                mapM188473j.put(field.getName(), aVar2);
            }
        }
        if (mapM188473j != null && (aVar = this.f240005e) != null && (clsMo122030a = aVar.mo122030a(clsM104054r)) != null) {
            m188472i(clsMo122030a, clsM104054r, mapM188473j);
        }
        return mapM188473j;
    }

    /* renamed from: k */
    public final boolean m188474k(Field field) {
        return (field.isSynthetic() || Modifier.isStatic(field.getModifiers())) ? false : true;
    }

    /* renamed from: l */
    public List<C60347h> m188475l(InterfaceC60348h0 interfaceC60348h0, AbstractC34821j abstractC34821j) {
        Map<String, a> mapM188473j = m188473j(interfaceC60348h0, abstractC34821j, null);
        if (mapM188473j == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(mapM188473j.size());
        Iterator<a> it = mapM188473j.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m188476a());
        }
        return arrayList;
    }
}
