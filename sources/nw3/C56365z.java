package nw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import rw3.C66196b2;
import rw3.C66266p2;
import uw3.AbstractC76757e;

/* compiled from: SerializersJvm.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0006\u001a-\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aI\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\b\b\u0000\u0010\u000f*\u00020\u0004*\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Luw3/e;", "Ljava/lang/reflect/Type;", "type", "Lnw3/d;", "", "d", "(Luw3/e;Ljava/lang/reflect/Type;)Lnw3/d;", "g", "", "failOnMissingTypeArgSerializer", "e", "(Luw3/e;Ljava/lang/reflect/Type;Z)Lnw3/d;", "Ljava/lang/Class;", "h", "(Luw3/e;Ljava/lang/Class;Z)Lnw3/d;", "T", "jClass", "", "typeArgumentsSerializers", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luw3/e;Ljava/lang/Class;Ljava/util/List;)Lnw3/d;", "Ljava/lang/reflect/GenericArrayType;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luw3/e;Ljava/lang/reflect/GenericArrayType;Z)Lnw3/d;", "b", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "kotlinx-serialization-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension
/* renamed from: nw3.z */
/* loaded from: classes11.dex */
public final /* synthetic */ class C56365z {
    /* renamed from: a */
    public static final InterfaceC56343d<Object> m175587a(AbstractC76757e abstractC76757e, GenericArrayType genericArrayType, boolean z14) {
        InterfaceC56343d<Object> interfaceC56343dM175584e;
        KClass kClassM123765e;
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) genericComponentType).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            genericComponentType = (Type) ArraysKt___ArraysKt.m123235V(upperBounds);
        }
        Intrinsics.m123812g(genericComponentType);
        if (z14) {
            interfaceC56343dM175584e = C56364y.m175581b(abstractC76757e, genericComponentType);
        } else {
            interfaceC56343dM175584e = C56364y.m175584e(abstractC76757e, genericComponentType);
            if (interfaceC56343dM175584e == null) {
                return null;
            }
        }
        if (genericComponentType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) genericComponentType).getRawType();
            Intrinsics.m123813h(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            kClassM123765e = JvmClassMappingKt.m123765e((Class) rawType);
        } else {
            if (!(genericComponentType instanceof KClass)) {
                throw new IllegalStateException("unsupported type in GenericArray: " + Reflection.m123839c(genericComponentType.getClass()));
            }
            kClassM123765e = (KClass) genericComponentType;
        }
        Intrinsics.m123813h(kClassM123765e, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        InterfaceC56343d<Object> interfaceC56343dM182788a = C58471a.m182788a(kClassM123765e, interfaceC56343dM175584e);
        Intrinsics.m123813h(interfaceC56343dM182788a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return interfaceC56343dM182788a;
    }

    /* renamed from: b */
    public static final Class<?> m175588b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
            return m175588b(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            Object objM123235V = ArraysKt___ArraysKt.m123235V(upperBounds);
            Intrinsics.checkNotNullExpressionValue(objM123235V, "first(...)");
            return m175588b((Type) objM123235V);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.checkNotNullExpressionValue(genericComponentType, "getGenericComponentType(...)");
            return m175588b(genericComponentType);
        }
        throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + Reflection.m123839c(type.getClass()));
    }

    /* renamed from: c */
    public static final <T> InterfaceC56343d<T> m175589c(AbstractC76757e abstractC76757e, Class<T> cls, List<? extends InterfaceC56343d<Object>> list) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        InterfaceC56343d[] interfaceC56343dArr = (InterfaceC56343d[]) list.toArray(new InterfaceC56343d[0]);
        InterfaceC56343d<T> interfaceC56343dM207609c = C66196b2.m207609c(cls, (InterfaceC56343d[]) Arrays.copyOf(interfaceC56343dArr, interfaceC56343dArr.length));
        if (interfaceC56343dM207609c != null) {
            return interfaceC56343dM207609c;
        }
        KClass<T> kClassM123765e = JvmClassMappingKt.m123765e(cls);
        InterfaceC56343d<T> interfaceC56343dM207818b = C66266p2.m207818b(kClassM123765e);
        if (interfaceC56343dM207818b != null) {
            return interfaceC56343dM207818b;
        }
        InterfaceC56343d<T> interfaceC56343dMo240486b = abstractC76757e.mo240486b(kClassM123765e, list);
        if (interfaceC56343dMo240486b != null) {
            return interfaceC56343dMo240486b;
        }
        if (cls.isInterface()) {
            return new C56347h(JvmClassMappingKt.m123765e(cls));
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC56343d<Object> m175590d(@NotNull AbstractC76757e abstractC76757e, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(abstractC76757e, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC56343d<Object> interfaceC56343dM175591e = m175591e(abstractC76757e, type, true);
        if (interfaceC56343dM175591e != null) {
            return interfaceC56343dM175591e;
        }
        C66196b2.m207623q(m175588b(type));
        throw new KotlinNothingValueException();
    }

    /* renamed from: e */
    public static final InterfaceC56343d<Object> m175591e(AbstractC76757e abstractC76757e, Type type, boolean z14) {
        ArrayList<InterfaceC56343d> arrayList;
        if (type instanceof GenericArrayType) {
            return m175587a(abstractC76757e, (GenericArrayType) type, z14);
        }
        if (type instanceof Class) {
            return m175594h(abstractC76757e, (Class) type, z14);
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                Object objM123235V = ArraysKt___ArraysKt.m123235V(upperBounds);
                Intrinsics.checkNotNullExpressionValue(objM123235V, "first(...)");
                return m175592f(abstractC76757e, (Type) objM123235V, false, 2, null);
            }
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + Reflection.m123839c(type.getClass()));
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Intrinsics.m123813h(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
        Class cls = (Class) rawType;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m123812g(actualTypeArguments);
        if (z14) {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type2 : actualTypeArguments) {
                Intrinsics.m123812g(type2);
                arrayList.add(C56364y.m175581b(abstractC76757e, type2));
            }
        } else {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type3 : actualTypeArguments) {
                Intrinsics.m123812g(type3);
                InterfaceC56343d<Object> interfaceC56343dM175584e = C56364y.m175584e(abstractC76757e, type3);
                if (interfaceC56343dM175584e == null) {
                    return null;
                }
                arrayList.add(interfaceC56343dM175584e);
            }
        }
        if (Set.class.isAssignableFrom(cls)) {
            InterfaceC56343d<Object> interfaceC56343dM182801n = C58471a.m182801n((InterfaceC56343d) arrayList.get(0));
            Intrinsics.m123813h(interfaceC56343dM182801n, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return interfaceC56343dM182801n;
        }
        if (List.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            InterfaceC56343d<Object> interfaceC56343dM182795h = C58471a.m182795h((InterfaceC56343d) arrayList.get(0));
            Intrinsics.m123813h(interfaceC56343dM182795h, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return interfaceC56343dM182795h;
        }
        if (Map.class.isAssignableFrom(cls)) {
            InterfaceC56343d<Object> interfaceC56343dM182798k = C58471a.m182798k((InterfaceC56343d) arrayList.get(0), (InterfaceC56343d) arrayList.get(1));
            Intrinsics.m123813h(interfaceC56343dM182798k, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return interfaceC56343dM182798k;
        }
        if (Map.Entry.class.isAssignableFrom(cls)) {
            InterfaceC56343d<Object> interfaceC56343dM182797j = C58471a.m182797j((InterfaceC56343d) arrayList.get(0), (InterfaceC56343d) arrayList.get(1));
            Intrinsics.m123813h(interfaceC56343dM182797j, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return interfaceC56343dM182797j;
        }
        if (Pair.class.isAssignableFrom(cls)) {
            InterfaceC56343d<Object> interfaceC56343dM182800m = C58471a.m182800m((InterfaceC56343d) arrayList.get(0), (InterfaceC56343d) arrayList.get(1));
            Intrinsics.m123813h(interfaceC56343dM182800m, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return interfaceC56343dM182800m;
        }
        if (Triple.class.isAssignableFrom(cls)) {
            InterfaceC56343d<Object> interfaceC56343dM182803p = C58471a.m182803p((InterfaceC56343d) arrayList.get(0), (InterfaceC56343d) arrayList.get(1), (InterfaceC56343d) arrayList.get(2));
            Intrinsics.m123813h(interfaceC56343dM182803p, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
            return interfaceC56343dM182803p;
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (InterfaceC56343d interfaceC56343d : arrayList) {
            Intrinsics.m123813h(interfaceC56343d, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            arrayList2.add(interfaceC56343d);
        }
        return m175589c(abstractC76757e, cls, arrayList2);
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC56343d m175592f(AbstractC76757e abstractC76757e, Type type, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return m175591e(abstractC76757e, type, z14);
    }

    /* renamed from: g */
    public static final InterfaceC56343d<Object> m175593g(@NotNull AbstractC76757e abstractC76757e, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(abstractC76757e, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return m175591e(abstractC76757e, type, false);
    }

    /* renamed from: h */
    public static final InterfaceC56343d<Object> m175594h(AbstractC76757e abstractC76757e, Class<?> cls, boolean z14) {
        InterfaceC56343d<Object> interfaceC56343dM175584e;
        if (!cls.isArray() || cls.getComponentType().isPrimitive()) {
            Intrinsics.m123813h(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>");
            return m175589c(abstractC76757e, cls, C41063f.m123527n());
        }
        Class<?> componentType = cls.getComponentType();
        Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
        if (z14) {
            interfaceC56343dM175584e = C56364y.m175581b(abstractC76757e, componentType);
        } else {
            interfaceC56343dM175584e = C56364y.m175584e(abstractC76757e, componentType);
            if (interfaceC56343dM175584e == null) {
                return null;
            }
        }
        KClass kClassM123765e = JvmClassMappingKt.m123765e(componentType);
        Intrinsics.m123813h(kClassM123765e, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        InterfaceC56343d<Object> interfaceC56343dM182788a = C58471a.m182788a(kClassM123765e, interfaceC56343dM175584e);
        Intrinsics.m123813h(interfaceC56343dM182788a, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return interfaceC56343dM182788a;
    }
}
