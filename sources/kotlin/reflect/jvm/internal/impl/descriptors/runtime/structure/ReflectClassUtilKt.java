package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import vu3.C78416a;
import vu3.C78417b;

/* compiled from: reflectClassUtil.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectClassUtilKt {

    /* renamed from: a */
    @NotNull
    public static final List<KClass<? extends Object>> f161421a;

    /* renamed from: b */
    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> f161422b;

    /* renamed from: c */
    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> f161423c;

    /* renamed from: d */
    @NotNull
    public static final Map<Class<? extends Function<?>>, Integer> f161424d;

    static {
        int i14 = 0;
        List<KClass<? extends Object>> listM123530q = C41063f.m123530q(Reflection.m123839c(Boolean.TYPE), Reflection.m123839c(Byte.TYPE), Reflection.m123839c(Character.TYPE), Reflection.m123839c(Double.TYPE), Reflection.m123839c(Float.TYPE), Reflection.m123839c(Integer.TYPE), Reflection.m123839c(Long.TYPE), Reflection.m123839c(Short.TYPE));
        f161421a = listM123530q;
        List<KClass<? extends Object>> list = listM123530q;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            KClass kClass = (KClass) it.next();
            arrayList.add(TuplesKt.m122991a(JvmClassMappingKt.m123763c(kClass), JvmClassMappingKt.m123764d(kClass)));
        }
        f161422b = C41077t.m123602v(arrayList);
        List<KClass<? extends Object>> list2 = f161421a;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            KClass kClass2 = (KClass) it4.next();
            arrayList2.add(TuplesKt.m122991a(JvmClassMappingKt.m123764d(kClass2), JvmClassMappingKt.m123763c(kClass2)));
        }
        f161423c = C41077t.m123602v(arrayList2);
        List listM123530q2 = C41063f.m123530q(Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class);
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM123530q2, 10));
        for (Object obj : listM123530q2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList3.add(TuplesKt.m122991a((Class) obj, Integer.valueOf(i14)));
            i14 = i15;
        }
        f161424d = C41077t.m123602v(arrayList3);
    }

    /* renamed from: a */
    public static final ParameterizedType m125362a(ParameterizedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }

    /* renamed from: b */
    public static final Sequence m125363b(ParameterizedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return ArraysKt___ArraysKt.m123211J(actualTypeArguments);
    }

    @NotNull
    /* renamed from: e */
    public static final ClassId m125366e(@NotNull Class<?> cls) {
        ClassId classIdM125366e;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null && (classIdM125366e = m125366e(declaringClass)) != null) {
                    Name nameM127885m = Name.m127885m(cls.getSimpleName());
                    Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
                    ClassId classIdM127841d = classIdM125366e.m127841d(nameM127885m);
                    if (classIdM127841d != null) {
                        return classIdM127841d;
                    }
                }
                return ClassId.f162852d.m127850c(new FqName(cls.getName()));
            }
        }
        FqName fqName = new FqName(cls.getName());
        FqName fqNameM127856e = fqName.m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        FqName fqNameM127852k = FqName.m127852k(fqName.m127858g());
        Intrinsics.checkNotNullExpressionValue(fqNameM127852k, "topLevel(...)");
        return new ClassId(fqNameM127856e, fqNameM127852k, true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: f */
    public static final String m125367f(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return C41405k.m130406I(name, '.', '/', false, 4, null);
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append('L');
            String name2 = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            sb4.append(C41405k.m130406I(name2, '.', '/', false, 4, null));
            sb4.append(';');
            return sb4.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    /* renamed from: g */
    public static final Integer m125368g(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return f161424d.get(cls);
    }

    @NotNull
    /* renamed from: h */
    public static final List<Type> m125369h(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return C41063f.m123527n();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130142v(SequencesKt__SequencesKt.m130115i(type, C78416a.f321204d), C78417b.f321205d));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return ArraysKt___ArraysKt.m123250c1(actualTypeArguments);
    }

    /* renamed from: i */
    public static final Class<?> m125370i(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return f161422b.get(cls);
    }

    @NotNull
    /* renamed from: j */
    public static final ClassLoader m125371j(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.checkNotNullExpressionValue(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    /* renamed from: k */
    public static final Class<?> m125372k(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return f161423c.get(cls);
    }

    /* renamed from: l */
    public static final boolean m125373l(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
