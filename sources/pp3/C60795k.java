package pp3;

import com.expedia.p125lx.common.MapConstants;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19426d;
import com.google.gson.InterfaceC19441s;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import np3.InterfaceC55850b;
import np3.InterfaceC55851c;
import op3.C58186c;
import op3.C58187d;
import op3.C58194k;
import op3.C58195l;
import op3.InterfaceC58192i;
import rp3.C65861a;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: ReflectiveTypeAdapterFactory.java */
/* renamed from: pp3.k */
/* loaded from: classes10.dex */
public final class C60795k implements InterfaceC19445w {

    /* renamed from: d */
    public final C58186c f241920d;

    /* renamed from: e */
    public final InterfaceC19426d f241921e;

    /* renamed from: f */
    public final C58187d f241922f;

    /* renamed from: g */
    public final C60789e f241923g;

    /* renamed from: h */
    public final List<InterfaceC19441s> f241924h;

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: pp3.k$a */
    public class a extends c {

        /* renamed from: f */
        public final /* synthetic */ boolean f241925f;

        /* renamed from: g */
        public final /* synthetic */ Method f241926g;

        /* renamed from: h */
        public final /* synthetic */ boolean f241927h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC19444v f241928i;

        /* renamed from: j */
        public final /* synthetic */ C19427e f241929j;

        /* renamed from: k */
        public final /* synthetic */ C73923a f241930k;

        /* renamed from: l */
        public final /* synthetic */ boolean f241931l;

        /* renamed from: m */
        public final /* synthetic */ boolean f241932m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Field field, boolean z14, boolean z15, boolean z16, Method method, boolean z17, AbstractC19444v abstractC19444v, C19427e c19427e, C73923a c73923a, boolean z18, boolean z19) {
            super(str, field, z14, z15);
            this.f241925f = z16;
            this.f241926g = method;
            this.f241927h = z17;
            this.f241928i = abstractC19444v;
            this.f241929j = c19427e;
            this.f241930k = c73923a;
            this.f241931l = z18;
            this.f241932m = z19;
        }

        @Override // pp3.C60795k.c
        /* renamed from: a */
        public void mo189903a(C76131a c76131a, int i14, Object[] objArr) throws JsonParseException, IOException {
            Object obj = this.f241928i.read(c76131a);
            if (obj != null || !this.f241931l) {
                objArr[i14] = obj;
                return;
            }
            throw new JsonParseException("null is not allowed as value for record component '" + this.f241937c + "' of primitive type; at path " + c76131a.getPath());
        }

        @Override // pp3.C60795k.c
        /* renamed from: b */
        public void mo189904b(C76131a c76131a, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
            Object obj2 = this.f241928i.read(c76131a);
            if (obj2 == null && this.f241931l) {
                return;
            }
            if (this.f241925f) {
                C60795k.m189898b(obj, this.f241936b);
            } else if (this.f241932m) {
                throw new JsonIOException("Cannot set value of 'static final' " + C65861a.m206744g(this.f241936b, false));
            }
            this.f241936b.set(obj, obj2);
        }

        @Override // pp3.C60795k.c
        /* renamed from: c */
        public void mo189905c(C76133c c76133c, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke;
            if (this.f241938d) {
                if (this.f241925f) {
                    Method method = this.f241926g;
                    if (method == null) {
                        C60795k.m189898b(obj, this.f241936b);
                    } else {
                        C60795k.m189898b(obj, method);
                    }
                }
                Method method2 = this.f241926g;
                if (method2 != null) {
                    try {
                        objInvoke = method2.invoke(obj, null);
                    } catch (InvocationTargetException e14) {
                        throw new JsonIOException("Accessor " + C65861a.m206744g(this.f241926g, false) + " threw exception", e14.getCause());
                    }
                } else {
                    objInvoke = this.f241936b.get(obj);
                }
                if (objInvoke == obj) {
                    return;
                }
                c76133c.mo189881s(this.f241935a);
                (this.f241927h ? this.f241928i : new C60798n(this.f241929j, this.f241928i, this.f241930k.getType())).write(c76133c, objInvoke);
            }
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: pp3.k$b */
    public static abstract class b<T, A> extends AbstractC19444v<T> {

        /* renamed from: a */
        public final Map<String, c> f241934a;

        public b(Map<String, c> map) {
            this.f241934a = map;
        }

        /* renamed from: a */
        public abstract A mo189906a();

        /* renamed from: b */
        public abstract T mo189907b(A a14);

        /* renamed from: c */
        public abstract void mo189908c(A a14, C76131a c76131a, c cVar) throws IllegalAccessException, IOException;

        @Override // com.google.gson.AbstractC19444v
        public T read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            A aMo189906a = mo189906a();
            try {
                c76131a.mo189857b();
                while (c76131a.hasNext()) {
                    c cVar = this.f241934a.get(c76131a.nextName());
                    if (cVar == null || !cVar.f241939e) {
                        c76131a.skipValue();
                    } else {
                        mo189908c(aMo189906a, c76131a, cVar);
                    }
                }
                c76131a.mo189859g();
                return mo189907b(aMo189906a);
            } catch (IllegalAccessException e14) {
                throw C65861a.m206742e(e14);
            } catch (IllegalStateException e15) {
                throw new JsonSyntaxException(e15);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        public void write(C76133c c76133c, T t14) throws IOException {
            if (t14 == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            try {
                Iterator<c> it = this.f241934a.values().iterator();
                while (it.hasNext()) {
                    it.next().mo189905c(c76133c, t14);
                }
                c76133c.mo189874g();
            } catch (IllegalAccessException e14) {
                throw C65861a.m206742e(e14);
            }
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: pp3.k$c */
    public static abstract class c {

        /* renamed from: a */
        public final String f241935a;

        /* renamed from: b */
        public final Field f241936b;

        /* renamed from: c */
        public final String f241937c;

        /* renamed from: d */
        public final boolean f241938d;

        /* renamed from: e */
        public final boolean f241939e;

        public c(String str, Field field, boolean z14, boolean z15) {
            this.f241935a = str;
            this.f241936b = field;
            this.f241937c = field.getName();
            this.f241938d = z14;
            this.f241939e = z15;
        }

        /* renamed from: a */
        public abstract void mo189903a(C76131a c76131a, int i14, Object[] objArr) throws JsonParseException, IOException;

        /* renamed from: b */
        public abstract void mo189904b(C76131a c76131a, Object obj) throws IllegalAccessException, IOException;

        /* renamed from: c */
        public abstract void mo189905c(C76133c c76133c, Object obj) throws IllegalAccessException, IOException;
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: pp3.k$e */
    public static final class e<T> extends b<T, Object[]> {

        /* renamed from: e */
        public static final Map<Class<?>, Object> f241941e = m189909f();

        /* renamed from: b */
        public final Constructor<T> f241942b;

        /* renamed from: c */
        public final Object[] f241943c;

        /* renamed from: d */
        public final Map<String, Integer> f241944d;

        public e(Class<T> cls, Map<String, c> map, boolean z14) throws JsonIOException, SecurityException {
            super(map);
            this.f241944d = new HashMap();
            Constructor<T> constructorM206746i = C65861a.m206746i(cls);
            this.f241942b = constructorM206746i;
            if (z14) {
                C60795k.m189898b(null, constructorM206746i);
            } else {
                C65861a.m206749l(constructorM206746i);
            }
            String[] strArrM206747j = C65861a.m206747j(cls);
            for (int i14 = 0; i14 < strArrM206747j.length; i14++) {
                this.f241944d.put(strArrM206747j[i14], Integer.valueOf(i14));
            }
            Class<?>[] parameterTypes = this.f241942b.getParameterTypes();
            this.f241943c = new Object[parameterTypes.length];
            for (int i15 = 0; i15 < parameterTypes.length; i15++) {
                this.f241943c[i15] = f241941e.get(parameterTypes[i15]);
            }
        }

        /* renamed from: f */
        public static Map<Class<?>, Object> m189909f() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        @Override // pp3.C60795k.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object[] mo189906a() {
            return (Object[]) this.f241943c.clone();
        }

        @Override // pp3.C60795k.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public T mo189907b(Object[] objArr) {
            try {
                return this.f241942b.newInstance(objArr);
            } catch (IllegalAccessException e14) {
                throw C65861a.m206742e(e14);
            } catch (IllegalArgumentException | InstantiationException e15) {
                throw new RuntimeException("Failed to invoke constructor '" + C65861a.m206740c(this.f241942b) + "' with args " + Arrays.toString(objArr), e15);
            } catch (InvocationTargetException e16) {
                throw new RuntimeException("Failed to invoke constructor '" + C65861a.m206740c(this.f241942b) + "' with args " + Arrays.toString(objArr), e16.getCause());
            }
        }

        @Override // pp3.C60795k.b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo189908c(Object[] objArr, C76131a c76131a, c cVar) throws JsonParseException, IOException {
            Integer num = this.f241944d.get(cVar.f241937c);
            if (num != null) {
                cVar.mo189903a(c76131a, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + C65861a.m206740c(this.f241942b) + "' for field with name '" + cVar.f241937c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public C60795k(C58186c c58186c, InterfaceC19426d interfaceC19426d, C58187d c58187d, C60789e c60789e, List<InterfaceC19441s> list) {
        this.f241920d = c58186c;
        this.f241921e = interfaceC19426d;
        this.f241922f = c58187d;
        this.f241923g = c60789e;
        this.f241924h = list;
    }

    /* renamed from: b */
    public static <M extends AccessibleObject & Member> void m189898b(Object obj, M m14) {
        if (Modifier.isStatic(m14.getModifiers())) {
            obj = null;
        }
        if (C58195l.m182073a(m14, obj)) {
            return;
        }
        throw new JsonIOException(C65861a.m206744g(m14, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    /* renamed from: c */
    public final c m189899c(C19427e c19427e, Field field, Method method, String str, C73923a<?> c73923a, boolean z14, boolean z15, boolean z16) {
        boolean zM182071a = C58194k.m182071a(c73923a.getRawType());
        int modifiers = field.getModifiers();
        boolean z17 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
        InterfaceC55850b interfaceC55850b = (InterfaceC55850b) field.getAnnotation(InterfaceC55850b.class);
        AbstractC19444v<?> abstractC19444vM189853a = interfaceC55850b != null ? this.f241923g.m189853a(this.f241920d, c19427e, c73923a, interfaceC55850b) : null;
        boolean z18 = abstractC19444vM189853a != null;
        if (abstractC19444vM189853a == null) {
            abstractC19444vM189853a = c19427e.m53912r(c73923a);
        }
        return new a(str, field, z14, z15, z16, method, z18, abstractC19444vM189853a, c19427e, c73923a, zM182071a, z17);
    }

    @Override // com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
        Class<? super T> rawType = c73923a.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        InterfaceC19441s.a aVarM182074b = C58195l.m182074b(this.f241924h, rawType);
        if (aVarM182074b != InterfaceC19441s.a.BLOCK_ALL) {
            boolean z14 = aVarM182074b == InterfaceC19441s.a.BLOCK_INACCESSIBLE;
            return C65861a.m206748k(rawType) ? new e(rawType, m189900d(c19427e, c73923a, rawType, z14, true), z14) : new d(this.f241920d.m182031b(c73923a), m189900d(c19427e, c73923a, rawType, z14, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0121 A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, pp3.C60795k.c> m189900d(com.google.gson.C19427e r22, tp3.C73923a<?> r23, java.lang.Class<?> r24, boolean r25, boolean r26) throws com.google.gson.JsonIOException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pp3.C60795k.m189900d(com.google.gson.e, tp3.a, java.lang.Class, boolean, boolean):java.util.Map");
    }

    /* renamed from: e */
    public final List<String> m189901e(Field field) {
        InterfaceC55851c interfaceC55851c = (InterfaceC55851c) field.getAnnotation(InterfaceC55851c.class);
        if (interfaceC55851c == null) {
            return Collections.singletonList(this.f241921e.mo53888a(field));
        }
        String strValue = interfaceC55851c.value();
        String[] strArrAlternate = interfaceC55851c.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    /* renamed from: f */
    public final boolean m189902f(Field field, boolean z14) {
        return (this.f241922f.m182035c(field.getType(), z14) || this.f241922f.m182038f(field, z14)) ? false : true;
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: pp3.k$d */
    public static final class d<T> extends b<T, T> {

        /* renamed from: b */
        public final InterfaceC58192i<T> f241940b;

        public d(InterfaceC58192i<T> interfaceC58192i, Map<String, c> map) {
            super(map);
            this.f241940b = interfaceC58192i;
        }

        @Override // pp3.C60795k.b
        /* renamed from: a */
        public T mo189906a() {
            return this.f241940b.mo182033a();
        }

        @Override // pp3.C60795k.b
        /* renamed from: c */
        public void mo189908c(T t14, C76131a c76131a, c cVar) throws IllegalAccessException, IOException {
            cVar.mo189904b(c76131a, t14);
        }

        @Override // pp3.C60795k.b
        /* renamed from: b */
        public T mo189907b(T t14) {
            return t14;
        }
    }
}
