package pj3;

import ak3.C1263h;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import pj3.AbstractC60363u;
import pj3.InterfaceC60348h0;
import zj3.C87928o;

/* compiled from: AnnotatedMethodCollector.java */
/* renamed from: pj3.l */
/* loaded from: classes10.dex */
public class C60354l extends C60364v {

    /* renamed from: d */
    public final AbstractC60363u.a f240028d;

    /* renamed from: e */
    public final boolean f240029e;

    /* compiled from: AnnotatedMethodCollector.java */
    /* renamed from: pj3.l$a */
    public static final class a {

        /* renamed from: a */
        public InterfaceC60348h0 f240030a;

        /* renamed from: b */
        public Method f240031b;

        /* renamed from: c */
        public AbstractC60358p f240032c;

        public a(InterfaceC60348h0 interfaceC60348h0, Method method, AbstractC60358p abstractC60358p) {
            this.f240030a = interfaceC60348h0;
            this.f240031b = method;
            this.f240032c = abstractC60358p;
        }

        /* renamed from: a */
        public C60353k m188520a() {
            Method method = this.f240031b;
            if (method == null) {
                return null;
            }
            return new C60353k(this.f240030a, method, this.f240032c.mo188531b(), null);
        }
    }

    public C60354l(AbstractC34813b abstractC34813b, AbstractC60363u.a aVar, boolean z14) {
        super(abstractC34813b);
        this.f240028d = abstractC34813b == null ? null : aVar;
        this.f240029e = z14;
    }

    /* renamed from: k */
    public static boolean m188515k(Method method) {
        return (Modifier.isStatic(method.getModifiers()) || method.isSynthetic() || method.isBridge() || method.getParameterCount() > 2) ? false : true;
    }

    /* renamed from: m */
    public static C60355m m188516m(AbstractC34813b abstractC34813b, InterfaceC60348h0 interfaceC60348h0, AbstractC60363u.a aVar, C87928o c87928o, AbstractC34821j abstractC34821j, List<AbstractC34821j> list, Class<?> cls, boolean z14) {
        return new C60354l(abstractC34813b, aVar, z14).m188519l(c87928o, interfaceC60348h0, abstractC34821j, list, cls);
    }

    /* renamed from: i */
    public final void m188517i(InterfaceC60348h0 interfaceC60348h0, Class<?> cls, Map<C60368z, a> map, Class<?> cls2) throws SecurityException {
        if (cls2 != null) {
            m188518j(interfaceC60348h0, cls, map, cls2);
        }
        if (cls == null) {
            return;
        }
        for (Method method : C1263h.m3920z(cls)) {
            if (m188515k(method)) {
                C60368z c60368z = new C60368z(method);
                a aVar = map.get(c60368z);
                if (aVar == null) {
                    map.put(c60368z, new a(interfaceC60348h0, method, this.f240071a == null ? AbstractC60358p.m188529e() : m188574e(method.getDeclaredAnnotations())));
                } else {
                    if (this.f240029e) {
                        aVar.f240032c = m188575f(aVar.f240032c, method.getDeclaredAnnotations());
                    }
                    Method method2 = aVar.f240031b;
                    if (method2 == null) {
                        aVar.f240031b = method;
                    } else if (Modifier.isAbstract(method2.getModifiers()) && !Modifier.isAbstract(method.getModifiers())) {
                        aVar.f240031b = method;
                        aVar.f240030a = interfaceC60348h0;
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public void m188518j(InterfaceC60348h0 interfaceC60348h0, Class<?> cls, Map<C60368z, a> map, Class<?> cls2) throws SecurityException {
        if (this.f240071a == null) {
            return;
        }
        Iterator<Class<?>> it = C1263h.m3917w(cls2, cls, true).iterator();
        while (it.hasNext()) {
            for (Method method : it.next().getDeclaredMethods()) {
                if (m188515k(method)) {
                    C60368z c60368z = new C60368z(method);
                    a aVar = map.get(c60368z);
                    Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                    if (aVar == null) {
                        map.put(c60368z, new a(interfaceC60348h0, null, m188574e(declaredAnnotations)));
                    } else {
                        aVar.f240032c = m188575f(aVar.f240032c, declaredAnnotations);
                    }
                }
            }
        }
    }

    /* renamed from: l */
    public C60355m m188519l(C87928o c87928o, InterfaceC60348h0 interfaceC60348h0, AbstractC34821j abstractC34821j, List<AbstractC34821j> list, Class<?> cls) throws NoSuchMethodException, SecurityException {
        Class<?> clsMo122030a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m188517i(interfaceC60348h0, abstractC34821j.m104054r(), linkedHashMap, cls);
        Iterator<AbstractC34821j> it = list.iterator();
        while (true) {
            Class<?> clsMo122030a2 = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC34821j next = it.next();
            AbstractC60363u.a aVar = this.f240028d;
            if (aVar != null) {
                clsMo122030a2 = aVar.mo122030a(next.m104054r());
            }
            m188517i(new InterfaceC60348h0.a(c87928o, next.mo104047h()), next.m104054r(), linkedHashMap, clsMo122030a2);
        }
        AbstractC60363u.a aVar2 = this.f240028d;
        if (aVar2 != null && (clsMo122030a = aVar2.mo122030a(Object.class)) != null) {
            m188518j(interfaceC60348h0, abstractC34821j.m104054r(), linkedHashMap, clsMo122030a);
            if (this.f240071a != null && !linkedHashMap.isEmpty()) {
                for (Map.Entry<C60368z, a> entry : linkedHashMap.entrySet()) {
                    C60368z key = entry.getKey();
                    if ("hashCode".equals(key.m188601b()) && key.m188600a() == 0) {
                        try {
                            Method declaredMethod = Object.class.getDeclaredMethod(key.m188601b(), null);
                            if (declaredMethod != null) {
                                a value = entry.getValue();
                                value.f240032c = m188575f(value.f240032c, declaredMethod.getDeclaredAnnotations());
                                value.f240031b = declaredMethod;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return new C60355m();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        for (Map.Entry<C60368z, a> entry2 : linkedHashMap.entrySet()) {
            C60353k c60353kM188520a = entry2.getValue().m188520a();
            if (c60353kM188520a != null) {
                linkedHashMap2.put(entry2.getKey(), c60353kM188520a);
            }
        }
        return new C60355m(linkedHashMap2);
    }
}
