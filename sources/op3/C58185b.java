package op3;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;
import okhttp3.HttpUrl;

/* compiled from: $Gson$Types.java */
/* renamed from: op3.b */
/* loaded from: classes10.dex */
public final class C58185b {

    /* renamed from: a */
    public static final Type[] f231425a = new Type[0];

    /* compiled from: $Gson$Types.java */
    /* renamed from: op3.b$a */
    public static final class a implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Type f231426d;

        public a(Type type) {
            Objects.requireNonNull(type);
            this.f231426d = C58185b.m182007b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && C58185b.m182011f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f231426d;
        }

        public int hashCode() {
            return this.f231426d.hashCode();
        }

        public String toString() {
            return C58185b.m182025t(this.f231426d) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: op3.b$b */
    public static final class b implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Type f231427d;

        /* renamed from: e */
        public final Type f231428e;

        /* renamed from: f */
        public final Type[] f231429f;

        public b(Type type, Type type2, Type... typeArr) {
            Objects.requireNonNull(type2);
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z14 = true;
                boolean z15 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z15) {
                    z14 = false;
                }
                C58184a.m182005a(z14);
            }
            this.f231427d = type == null ? null : C58185b.m182007b(type);
            this.f231428e = C58185b.m182007b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f231429f = typeArr2;
            int length = typeArr2.length;
            for (int i14 = 0; i14 < length; i14++) {
                Objects.requireNonNull(this.f231429f[i14]);
                C58185b.m182008c(this.f231429f[i14]);
                Type[] typeArr3 = this.f231429f;
                typeArr3[i14] = C58185b.m182007b(typeArr3[i14]);
            }
        }

        /* renamed from: a */
        public static int m182026a(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && C58185b.m182011f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f231429f.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f231427d;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f231428e;
        }

        public int hashCode() {
            return m182026a(this.f231427d) ^ (Arrays.hashCode(this.f231429f) ^ this.f231428e.hashCode());
        }

        public String toString() {
            int length = this.f231429f.length;
            if (length == 0) {
                return C58185b.m182025t(this.f231428e);
            }
            StringBuilder sb4 = new StringBuilder((length + 1) * 30);
            sb4.append(C58185b.m182025t(this.f231428e));
            sb4.append("<");
            sb4.append(C58185b.m182025t(this.f231429f[0]));
            for (int i14 = 1; i14 < length; i14++) {
                sb4.append(", ");
                sb4.append(C58185b.m182025t(this.f231429f[i14]));
            }
            sb4.append(">");
            return sb4.toString();
        }
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: op3.b$c */
    public static final class c implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final Type f231430d;

        /* renamed from: e */
        public final Type f231431e;

        public c(Type[] typeArr, Type[] typeArr2) {
            C58184a.m182005a(typeArr2.length <= 1);
            C58184a.m182005a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                Objects.requireNonNull(typeArr[0]);
                C58185b.m182008c(typeArr[0]);
                this.f231431e = null;
                this.f231430d = C58185b.m182007b(typeArr[0]);
                return;
            }
            Objects.requireNonNull(typeArr2[0]);
            C58185b.m182008c(typeArr2[0]);
            C58184a.m182005a(typeArr[0] == Object.class);
            this.f231431e = C58185b.m182007b(typeArr2[0]);
            this.f231430d = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && C58185b.m182011f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f231431e;
            return type != null ? new Type[]{type} : C58185b.f231425a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f231430d};
        }

        public int hashCode() {
            Type type = this.f231431e;
            return (this.f231430d.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
        }

        public String toString() {
            if (this.f231431e != null) {
                return "? super " + C58185b.m182025t(this.f231431e);
            }
            if (this.f231430d == Object.class) {
                return "?";
            }
            return "? extends " + C58185b.m182025t(this.f231430d);
        }
    }

    /* renamed from: a */
    public static GenericArrayType m182006a(Type type) {
        return new a(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [op3.b$a] */
    /* renamed from: b */
    public static Type m182007b(Type type) {
        if (type instanceof Class) {
            Class aVar = (Class) type;
            if (aVar.isArray()) {
                aVar = new a(m182007b(aVar.getComponentType()));
            }
            return aVar;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* renamed from: c */
    public static void m182008c(Type type) {
        C58184a.m182005a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* renamed from: d */
    public static Class<?> m182009d(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m182010e(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* renamed from: f */
    public static boolean m182011f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return m182010e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m182011f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* renamed from: g */
    public static Type m182012g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* renamed from: h */
    public static Type m182013h(Type type, Class<?> cls) {
        Type typeM182017l = m182017l(type, cls, Collection.class);
        return typeM182017l instanceof ParameterizedType ? ((ParameterizedType) typeM182017l).getActualTypeArguments()[0] : Object.class;
    }

    /* renamed from: i */
    public static Type m182014i(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i14 = 0; i14 < length; i14++) {
                Class<?> cls3 = interfaces[i14];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i14];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m182014i(cls.getGenericInterfaces()[i14], interfaces[i14], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m182014i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: j */
    public static Type[] m182015j(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM182017l = m182017l(type, cls, Map.class);
        return typeM182017l instanceof ParameterizedType ? ((ParameterizedType) typeM182017l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* renamed from: k */
    public static Class<?> m182016k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            C58184a.m182005a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m182016k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m182016k(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: l */
    public static Type m182017l(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        C58184a.m182005a(cls2.isAssignableFrom(cls));
        return m182020o(type, cls, m182014i(type, cls, cls2));
    }

    /* renamed from: m */
    public static int m182018m(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (obj.equals(objArr[i14])) {
                return i14;
            }
        }
        throw new NoSuchElementException();
    }

    /* renamed from: n */
    public static ParameterizedType m182019n(Type type, Type type2, Type... typeArr) {
        return new b(type, type2, typeArr);
    }

    /* renamed from: o */
    public static Type m182020o(Type type, Class<?> cls, Type type2) {
        return m182021p(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Type m182021p(java.lang.reflect.Type r9, java.lang.Class<?> r10, java.lang.reflect.Type r11, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type> r12) {
        /*
            r0 = 0
        L1:
            boolean r1 = r11 instanceof java.lang.reflect.TypeVariable
            if (r1 == 0) goto L24
            r1 = r11
            java.lang.reflect.TypeVariable r1 = (java.lang.reflect.TypeVariable) r1
            java.lang.Object r2 = r12.get(r1)
            java.lang.reflect.Type r2 = (java.lang.reflect.Type) r2
            java.lang.Class r3 = java.lang.Void.TYPE
            if (r2 == 0) goto L16
            if (r2 != r3) goto L15
            return r11
        L15:
            return r2
        L16:
            r12.put(r1, r3)
            if (r0 != 0) goto L1c
            r0 = r1
        L1c:
            java.lang.reflect.Type r11 = m182022q(r9, r10, r1)
            if (r11 != r1) goto L1
            goto Ld9
        L24:
            boolean r1 = r11 instanceof java.lang.Class
            if (r1 == 0) goto L49
            r1 = r11
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isArray()
            if (r2 == 0) goto L49
            java.lang.Class r11 = r1.getComponentType()
            java.lang.reflect.Type r9 = m182021p(r9, r10, r11, r12)
            boolean r10 = m182010e(r11, r9)
            if (r10 == 0) goto L42
            r11 = r1
            goto Ld9
        L42:
            java.lang.reflect.GenericArrayType r9 = m182006a(r9)
        L46:
            r11 = r9
            goto Ld9
        L49:
            boolean r1 = r11 instanceof java.lang.reflect.GenericArrayType
            if (r1 == 0) goto L64
            java.lang.reflect.GenericArrayType r11 = (java.lang.reflect.GenericArrayType) r11
            java.lang.reflect.Type r1 = r11.getGenericComponentType()
            java.lang.reflect.Type r9 = m182021p(r9, r10, r1, r12)
            boolean r10 = m182010e(r1, r9)
            if (r10 == 0) goto L5f
            goto Ld9
        L5f:
            java.lang.reflect.GenericArrayType r9 = m182006a(r9)
            goto L46
        L64:
            boolean r1 = r11 instanceof java.lang.reflect.ParameterizedType
            r2 = 0
            r3 = 1
            if (r1 == 0) goto La8
            java.lang.reflect.ParameterizedType r11 = (java.lang.reflect.ParameterizedType) r11
            java.lang.reflect.Type r1 = r11.getOwnerType()
            java.lang.reflect.Type r4 = m182021p(r9, r10, r1, r12)
            boolean r1 = m182010e(r4, r1)
            r1 = r1 ^ r3
            java.lang.reflect.Type[] r5 = r11.getActualTypeArguments()
            int r6 = r5.length
        L7e:
            if (r2 >= r6) goto L9d
            r7 = r5[r2]
            java.lang.reflect.Type r7 = m182021p(r9, r10, r7, r12)
            r8 = r5[r2]
            boolean r8 = m182010e(r7, r8)
            if (r8 != 0) goto L9a
            if (r1 != 0) goto L98
            java.lang.Object r1 = r5.clone()
            r5 = r1
            java.lang.reflect.Type[] r5 = (java.lang.reflect.Type[]) r5
            r1 = r3
        L98:
            r5[r2] = r7
        L9a:
            int r2 = r2 + 1
            goto L7e
        L9d:
            if (r1 == 0) goto Ld9
            java.lang.reflect.Type r9 = r11.getRawType()
            java.lang.reflect.ParameterizedType r9 = m182019n(r4, r9, r5)
            goto L46
        La8:
            boolean r1 = r11 instanceof java.lang.reflect.WildcardType
            if (r1 == 0) goto Ld9
            java.lang.reflect.WildcardType r11 = (java.lang.reflect.WildcardType) r11
            java.lang.reflect.Type[] r1 = r11.getLowerBounds()
            java.lang.reflect.Type[] r4 = r11.getUpperBounds()
            int r5 = r1.length
            if (r5 != r3) goto Lc8
            r3 = r1[r2]
            java.lang.reflect.Type r9 = m182021p(r9, r10, r3, r12)
            r10 = r1[r2]
            if (r9 == r10) goto Ld9
            java.lang.reflect.WildcardType r11 = m182024s(r9)
            goto Ld9
        Lc8:
            int r1 = r4.length
            if (r1 != r3) goto Ld9
            r1 = r4[r2]
            java.lang.reflect.Type r9 = m182021p(r9, r10, r1, r12)
            r10 = r4[r2]
            if (r9 == r10) goto Ld9
            java.lang.reflect.WildcardType r11 = m182023r(r9)
        Ld9:
            if (r0 == 0) goto Lde
            r12.put(r0, r11)
        Lde:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: op3.C58185b.m182021p(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.Map):java.lang.reflect.Type");
    }

    /* renamed from: q */
    public static Type m182022q(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsM182009d = m182009d(typeVariable);
        if (clsM182009d != null) {
            Type typeM182014i = m182014i(type, cls, clsM182009d);
            if (typeM182014i instanceof ParameterizedType) {
                return ((ParameterizedType) typeM182014i).getActualTypeArguments()[m182018m(clsM182009d.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* renamed from: r */
    public static WildcardType m182023r(Type type) {
        return new c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f231425a);
    }

    /* renamed from: s */
    public static WildcardType m182024s(Type type) {
        return new c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* renamed from: t */
    public static String m182025t(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
