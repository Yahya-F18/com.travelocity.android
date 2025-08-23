package pj3;

import ij3.AbstractC34821j;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Objects;
import pj3.InterfaceC60348h0;
import zj3.C87927n;
import zj3.C87928o;

/* compiled from: MethodGenericTypeResolver.java */
/* renamed from: pj3.a0 */
/* loaded from: classes10.dex */
public final class C60334a0 {
    /* renamed from: a */
    public static C87927n m188286a(Method method, AbstractC34821j abstractC34821j, InterfaceC60348h0 interfaceC60348h0) {
        AbstractC34821j abstractC34821jM276573l;
        TypeVariable<?> typeVariableM188287b;
        TypeVariable<Method>[] typeParameters = method.getTypeParameters();
        if (typeParameters.length == 0 || abstractC34821j.mo104047h().m276576o()) {
            return null;
        }
        Type genericReturnType = method.getGenericReturnType();
        if (!(genericReturnType instanceof ParameterizedType)) {
            return null;
        }
        ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
        if (!Objects.equals(abstractC34821j.m104054r(), parameterizedType.getRawType())) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        ArrayList arrayList2 = new ArrayList(typeParameters.length);
        for (int i14 = 0; i14 < actualTypeArguments.length; i14++) {
            TypeVariable<?> typeVariableM188289d = m188289d(actualTypeArguments[i14]);
            if (typeVariableM188289d != null) {
                String name = typeVariableM188289d.getName();
                if (name == null || (abstractC34821jM276573l = abstractC34821j.mo104047h().m276573l(i14)) == null || (typeVariableM188287b = m188287b(typeParameters, name)) == null) {
                    return null;
                }
                if (m188292g(interfaceC60348h0, abstractC34821jM276573l, typeVariableM188287b.getBounds())) {
                    int iIndexOf = arrayList.indexOf(name);
                    if (iIndexOf != -1) {
                        AbstractC34821j abstractC34821j2 = (AbstractC34821j) arrayList2.get(iIndexOf);
                        if (abstractC34821jM276573l.equals(abstractC34821j2)) {
                            continue;
                        } else {
                            boolean zM104032O = abstractC34821j2.m104032O(abstractC34821jM276573l.m104054r());
                            boolean zM104032O2 = abstractC34821jM276573l.m104032O(abstractC34821j2.m104054r());
                            if (!zM104032O && !zM104032O2) {
                                return null;
                            }
                            if ((zM104032O ^ zM104032O2) && zM104032O2) {
                                arrayList2.set(iIndexOf, abstractC34821jM276573l);
                            }
                        }
                    } else {
                        arrayList.add(name);
                        arrayList2.add(abstractC34821jM276573l);
                    }
                } else {
                    continue;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return C87927n.m276567f(arrayList, arrayList2);
    }

    /* renamed from: b */
    public static TypeVariable<?> m188287b(TypeVariable<?>[] typeVariableArr, String str) {
        if (typeVariableArr != null && str != null) {
            for (TypeVariable<?> typeVariable : typeVariableArr) {
                if (str.equals(typeVariable.getName())) {
                    return typeVariable;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static ParameterizedType m188288c(Type type) {
        if (type instanceof ParameterizedType) {
            return (ParameterizedType) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return m188288c(upperBounds[0]);
            }
        }
        return null;
    }

    /* renamed from: d */
    public static TypeVariable<?> m188289d(Type type) {
        if (type instanceof TypeVariable) {
            return (TypeVariable) type;
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            if (wildcardType.getLowerBounds().length != 0) {
                return null;
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                return m188289d(upperBounds[0]);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static InterfaceC60348h0 m188290e(Method method, AbstractC34821j abstractC34821j, C87928o c87928o, InterfaceC60348h0 interfaceC60348h0) {
        C87927n c87927nM188286a = m188286a(method, abstractC34821j, interfaceC60348h0);
        return c87927nM188286a == null ? interfaceC60348h0 : new InterfaceC60348h0.a(c87928o, c87927nM188286a);
    }

    /* renamed from: f */
    public static boolean m188291f(InterfaceC60348h0 interfaceC60348h0, AbstractC34821j abstractC34821j, Type type) {
        if (!abstractC34821j.m104032O(interfaceC60348h0.mo188308a(type).m104054r())) {
            return false;
        }
        ParameterizedType parameterizedTypeM188288c = m188288c(type);
        if (parameterizedTypeM188288c == null || !Objects.equals(abstractC34821j.m104054r(), parameterizedTypeM188288c.getRawType())) {
            return true;
        }
        Type[] actualTypeArguments = parameterizedTypeM188288c.getActualTypeArguments();
        C87927n c87927nMo104047h = abstractC34821j.mo104047h();
        if (c87927nMo104047h.m276577p() != actualTypeArguments.length) {
            return false;
        }
        for (int i14 = 0; i14 < c87927nMo104047h.m276577p(); i14++) {
            if (!m188291f(interfaceC60348h0, c87927nMo104047h.m276573l(i14), actualTypeArguments[i14])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m188292g(InterfaceC60348h0 interfaceC60348h0, AbstractC34821j abstractC34821j, Type[] typeArr) {
        for (Type type : typeArr) {
            if (!m188291f(interfaceC60348h0, abstractC34821j, type)) {
                return false;
            }
        }
        return true;
    }
}
