package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaToKotlinClassMap.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaToKotlinClassMap {

    /* renamed from: a */
    @NotNull
    public static final JavaToKotlinClassMap f160894a;

    /* renamed from: b */
    @NotNull
    public static final String f160895b;

    /* renamed from: c */
    @NotNull
    public static final String f160896c;

    /* renamed from: d */
    @NotNull
    public static final String f160897d;

    /* renamed from: e */
    @NotNull
    public static final String f160898e;

    /* renamed from: f */
    @NotNull
    public static final ClassId f160899f;

    /* renamed from: g */
    @NotNull
    public static final FqName f160900g;

    /* renamed from: h */
    @NotNull
    public static final ClassId f160901h;

    /* renamed from: i */
    @NotNull
    public static final ClassId f160902i;

    /* renamed from: j */
    @NotNull
    public static final ClassId f160903j;

    /* renamed from: k */
    @NotNull
    public static final HashMap<FqNameUnsafe, ClassId> f160904k;

    /* renamed from: l */
    @NotNull
    public static final HashMap<FqNameUnsafe, ClassId> f160905l;

    /* renamed from: m */
    @NotNull
    public static final HashMap<FqNameUnsafe, FqName> f160906m;

    /* renamed from: n */
    @NotNull
    public static final HashMap<FqNameUnsafe, FqName> f160907n;

    /* renamed from: o */
    @NotNull
    public static final HashMap<ClassId, ClassId> f160908o;

    /* renamed from: p */
    @NotNull
    public static final HashMap<ClassId, ClassId> f160909p;

    /* renamed from: q */
    @NotNull
    public static final List<PlatformMutabilityMapping> f160910q;

    /* compiled from: JavaToKotlinClassMap.kt */
    public static final class PlatformMutabilityMapping {

        /* renamed from: a */
        @NotNull
        public final ClassId f160911a;

        /* renamed from: b */
        @NotNull
        public final ClassId f160912b;

        /* renamed from: c */
        @NotNull
        public final ClassId f160913c;

        public PlatformMutabilityMapping(@NotNull ClassId javaClass, @NotNull ClassId kotlinReadOnly, @NotNull ClassId kotlinMutable) {
            Intrinsics.checkNotNullParameter(javaClass, "javaClass");
            Intrinsics.checkNotNullParameter(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.checkNotNullParameter(kotlinMutable, "kotlinMutable");
            this.f160911a = javaClass;
            this.f160912b = kotlinReadOnly;
            this.f160913c = kotlinMutable;
        }

        @NotNull
        /* renamed from: a */
        public final ClassId m124721a() {
            return this.f160911a;
        }

        @NotNull
        /* renamed from: b */
        public final ClassId m124722b() {
            return this.f160912b;
        }

        @NotNull
        /* renamed from: c */
        public final ClassId m124723c() {
            return this.f160913c;
        }

        @NotNull
        /* renamed from: d */
        public final ClassId m124724d() {
            return this.f160911a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlatformMutabilityMapping)) {
                return false;
            }
            PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping) obj;
            return Intrinsics.m123810e(this.f160911a, platformMutabilityMapping.f160911a) && Intrinsics.m123810e(this.f160912b, platformMutabilityMapping.f160912b) && Intrinsics.m123810e(this.f160913c, platformMutabilityMapping.f160913c);
        }

        public int hashCode() {
            return (((this.f160911a.hashCode() * 31) + this.f160912b.hashCode()) * 31) + this.f160913c.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f160911a + ", kotlinReadOnly=" + this.f160912b + ", kotlinMutable=" + this.f160913c + ')';
        }
    }

    static {
        JavaToKotlinClassMap javaToKotlinClassMap = new JavaToKotlinClassMap();
        f160894a = javaToKotlinClassMap;
        StringBuilder sb4 = new StringBuilder();
        FunctionTypeKind.Function function = FunctionTypeKind.Function.f160880e;
        sb4.append(function.m124690b());
        sb4.append('.');
        sb4.append(function.m124689a());
        f160895b = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        FunctionTypeKind.KFunction kFunction = FunctionTypeKind.KFunction.f160881e;
        sb5.append(kFunction.m124690b());
        sb5.append('.');
        sb5.append(kFunction.m124689a());
        f160896c = sb5.toString();
        StringBuilder sb6 = new StringBuilder();
        FunctionTypeKind.SuspendFunction suspendFunction = FunctionTypeKind.SuspendFunction.f160883e;
        sb6.append(suspendFunction.m124690b());
        sb6.append('.');
        sb6.append(suspendFunction.m124689a());
        f160897d = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        FunctionTypeKind.KSuspendFunction kSuspendFunction = FunctionTypeKind.KSuspendFunction.f160882e;
        sb7.append(kSuspendFunction.m124690b());
        sb7.append('.');
        sb7.append(kSuspendFunction.m124689a());
        f160898e = sb7.toString();
        ClassId.Companion companion = ClassId.f162852d;
        ClassId classIdM127850c = companion.m127850c(new FqName("kotlin.jvm.functions.FunctionN"));
        f160899f = classIdM127850c;
        f160900g = classIdM127850c.m127839a();
        StandardClassIds standardClassIds = StandardClassIds.f162928a;
        f160901h = standardClassIds.m127906k();
        f160902i = standardClassIds.m127905j();
        f160903j = javaToKotlinClassMap.m124711g(Class.class);
        f160904k = new HashMap<>();
        f160905l = new HashMap<>();
        f160906m = new HashMap<>();
        f160907n = new HashMap<>();
        f160908o = new HashMap<>();
        f160909p = new HashMap<>();
        ClassId classIdM127850c2 = companion.m127850c(StandardNames.FqNames.f160772W);
        PlatformMutabilityMapping platformMutabilityMapping = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(Iterable.class), classIdM127850c2, new ClassId(classIdM127850c2.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160785e0, classIdM127850c2.m127843f()), false));
        ClassId classIdM127850c3 = companion.m127850c(StandardNames.FqNames.f160771V);
        PlatformMutabilityMapping platformMutabilityMapping2 = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(Iterator.class), classIdM127850c3, new ClassId(classIdM127850c3.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160783d0, classIdM127850c3.m127843f()), false));
        ClassId classIdM127850c4 = companion.m127850c(StandardNames.FqNames.f160773X);
        PlatformMutabilityMapping platformMutabilityMapping3 = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(Collection.class), classIdM127850c4, new ClassId(classIdM127850c4.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160787f0, classIdM127850c4.m127843f()), false));
        ClassId classIdM127850c5 = companion.m127850c(StandardNames.FqNames.f160774Y);
        PlatformMutabilityMapping platformMutabilityMapping4 = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(List.class), classIdM127850c5, new ClassId(classIdM127850c5.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160789g0, classIdM127850c5.m127843f()), false));
        ClassId classIdM127850c6 = companion.m127850c(StandardNames.FqNames.f160777a0);
        PlatformMutabilityMapping platformMutabilityMapping5 = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(Set.class), classIdM127850c6, new ClassId(classIdM127850c6.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160793i0, classIdM127850c6.m127843f()), false));
        ClassId classIdM127850c7 = companion.m127850c(StandardNames.FqNames.f160775Z);
        PlatformMutabilityMapping platformMutabilityMapping6 = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(ListIterator.class), classIdM127850c7, new ClassId(classIdM127850c7.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160791h0, classIdM127850c7.m127843f()), false));
        FqName fqName = StandardNames.FqNames.f160779b0;
        ClassId classIdM127850c8 = companion.m127850c(fqName);
        PlatformMutabilityMapping platformMutabilityMapping7 = new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(Map.class), classIdM127850c8, new ClassId(classIdM127850c8.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160795j0, classIdM127850c8.m127843f()), false));
        ClassId classIdM127850c9 = companion.m127850c(fqName);
        Name nameM127858g = StandardNames.FqNames.f160781c0.m127858g();
        Intrinsics.checkNotNullExpressionValue(nameM127858g, "shortName(...)");
        ClassId classIdM127841d = classIdM127850c9.m127841d(nameM127858g);
        List<PlatformMutabilityMapping> listM123530q = C41063f.m123530q(platformMutabilityMapping, platformMutabilityMapping2, platformMutabilityMapping3, platformMutabilityMapping4, platformMutabilityMapping5, platformMutabilityMapping6, platformMutabilityMapping7, new PlatformMutabilityMapping(javaToKotlinClassMap.m124711g(Map.Entry.class), classIdM127841d, new ClassId(classIdM127841d.m127843f(), FqNamesUtilKt.m127882g(StandardNames.FqNames.f160797k0, classIdM127841d.m127843f()), false)));
        f160910q = listM123530q;
        javaToKotlinClassMap.m124710f(Object.class, StandardNames.FqNames.f160778b);
        javaToKotlinClassMap.m124710f(String.class, StandardNames.FqNames.f160790h);
        javaToKotlinClassMap.m124710f(CharSequence.class, StandardNames.FqNames.f160788g);
        javaToKotlinClassMap.m124709e(Throwable.class, StandardNames.FqNames.f160816u);
        javaToKotlinClassMap.m124710f(Cloneable.class, StandardNames.FqNames.f160782d);
        javaToKotlinClassMap.m124710f(Number.class, StandardNames.FqNames.f160810r);
        javaToKotlinClassMap.m124709e(Comparable.class, StandardNames.FqNames.f160818v);
        javaToKotlinClassMap.m124710f(Enum.class, StandardNames.FqNames.f160812s);
        javaToKotlinClassMap.m124709e(Annotation.class, StandardNames.FqNames.f160747G);
        Iterator<PlatformMutabilityMapping> it = listM123530q.iterator();
        while (it.hasNext()) {
            f160894a.m124708d(it.next());
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            JavaToKotlinClassMap javaToKotlinClassMap2 = f160894a;
            ClassId.Companion companion2 = ClassId.f162852d;
            FqName fqNameM128932q = jvmPrimitiveType.m128932q();
            Intrinsics.checkNotNullExpressionValue(fqNameM128932q, "getWrapperFqName(...)");
            ClassId classIdM127850c10 = companion2.m127850c(fqNameM128932q);
            PrimitiveType primitiveTypeM128931p = jvmPrimitiveType.m128931p();
            Intrinsics.checkNotNullExpressionValue(primitiveTypeM128931p, "getPrimitiveType(...)");
            javaToKotlinClassMap2.m124705a(classIdM127850c10, companion2.m127850c(StandardNames.m124616c(primitiveTypeM128931p)));
        }
        for (ClassId classId : CompanionObjectMapping.f160653a.m124481a()) {
            f160894a.m124705a(ClassId.f162852d.m127850c(new FqName("kotlin.jvm.internal." + classId.m127845h().m127888b() + "CompanionObject")), classId.m127841d(SpecialNames.f162875d));
        }
        for (int i14 = 0; i14 < 23; i14++) {
            JavaToKotlinClassMap javaToKotlinClassMap3 = f160894a;
            javaToKotlinClassMap3.m124705a(ClassId.f162852d.m127850c(new FqName("kotlin.jvm.functions.Function" + i14)), StandardNames.m124614a(i14));
            javaToKotlinClassMap3.m124707c(new FqName(f160896c + i14), f160901h);
        }
        for (int i15 = 0; i15 < 22; i15++) {
            FunctionTypeKind.KSuspendFunction kSuspendFunction2 = FunctionTypeKind.KSuspendFunction.f160882e;
            f160894a.m124707c(new FqName((kSuspendFunction2.m124690b() + '.' + kSuspendFunction2.m124689a()) + i15), f160901h);
        }
        JavaToKotlinClassMap javaToKotlinClassMap4 = f160894a;
        FqName fqNameM127874l = StandardNames.FqNames.f160780c.m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        javaToKotlinClassMap4.m124707c(fqNameM127874l, javaToKotlinClassMap4.m124711g(Void.class));
    }

    private JavaToKotlinClassMap() {
    }

    /* renamed from: a */
    public final void m124705a(ClassId classId, ClassId classId2) {
        m124706b(classId, classId2);
        m124707c(classId2.m127839a(), classId);
    }

    /* renamed from: b */
    public final void m124706b(ClassId classId, ClassId classId2) {
        f160904k.put(classId.m127839a().m127861j(), classId2);
    }

    /* renamed from: c */
    public final void m124707c(FqName fqName, ClassId classId) {
        f160905l.put(fqName.m127861j(), classId);
    }

    /* renamed from: d */
    public final void m124708d(PlatformMutabilityMapping platformMutabilityMapping) {
        ClassId classIdM124721a = platformMutabilityMapping.m124721a();
        ClassId classIdM124722b = platformMutabilityMapping.m124722b();
        ClassId classIdM124723c = platformMutabilityMapping.m124723c();
        m124705a(classIdM124721a, classIdM124722b);
        m124707c(classIdM124723c.m127839a(), classIdM124721a);
        f160908o.put(classIdM124723c, classIdM124722b);
        f160909p.put(classIdM124722b, classIdM124723c);
        FqName fqNameM127839a = classIdM124722b.m127839a();
        FqName fqNameM127839a2 = classIdM124723c.m127839a();
        f160906m.put(classIdM124723c.m127839a().m127861j(), fqNameM127839a);
        f160907n.put(fqNameM127839a.m127861j(), fqNameM127839a2);
    }

    /* renamed from: e */
    public final void m124709e(Class<?> cls, FqName fqName) {
        m124705a(m124711g(cls), ClassId.f162852d.m127850c(fqName));
    }

    /* renamed from: f */
    public final void m124710f(Class<?> cls, FqNameUnsafe fqNameUnsafe) {
        FqName fqNameM127874l = fqNameUnsafe.m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        m124709e(cls, fqNameM127874l);
    }

    /* renamed from: g */
    public final ClassId m124711g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            return ClassId.f162852d.m127850c(new FqName(cls.getCanonicalName()));
        }
        ClassId classIdM124711g = m124711g(declaringClass);
        Name nameM127885m = Name.m127885m(cls.getSimpleName());
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return classIdM124711g.m127841d(nameM127885m);
    }

    @NotNull
    /* renamed from: h */
    public final FqName m124712h() {
        return f160900g;
    }

    @NotNull
    /* renamed from: i */
    public final List<PlatformMutabilityMapping> m124713i() {
        return f160910q;
    }

    /* renamed from: j */
    public final boolean m124714j(FqNameUnsafe fqNameUnsafe, String str) {
        Integer intOrNull;
        String strM127864b = fqNameUnsafe.m127864b();
        Intrinsics.checkNotNullExpressionValue(strM127864b, "asString(...)");
        if (!C41405k.m130413P(strM127864b, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strM127864b.substring(str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return (StringsKt.m130308X0(strSubstring, '0', false, 2, null) || (intOrNull = StringsKt.toIntOrNull(strSubstring)) == null || intOrNull.intValue() < 23) ? false : true;
    }

    /* renamed from: k */
    public final boolean m124715k(FqNameUnsafe fqNameUnsafe) {
        return f160906m.containsKey(fqNameUnsafe);
    }

    /* renamed from: l */
    public final boolean m124716l(FqNameUnsafe fqNameUnsafe) {
        return f160907n.containsKey(fqNameUnsafe);
    }

    /* renamed from: m */
    public final ClassId m124717m(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return f160904k.get(fqName.m127861j());
    }

    /* renamed from: n */
    public final ClassId m124718n(@NotNull FqNameUnsafe kotlinFqName) {
        Intrinsics.checkNotNullParameter(kotlinFqName, "kotlinFqName");
        return m124714j(kotlinFqName, f160895b) ? f160899f : m124714j(kotlinFqName, f160897d) ? f160899f : m124714j(kotlinFqName, f160896c) ? f160901h : m124714j(kotlinFqName, f160898e) ? f160901h : f160905l.get(kotlinFqName);
    }

    /* renamed from: o */
    public final FqName m124719o(FqNameUnsafe fqNameUnsafe) {
        return f160906m.get(fqNameUnsafe);
    }

    /* renamed from: p */
    public final FqName m124720p(FqNameUnsafe fqNameUnsafe) {
        return f160907n.get(fqNameUnsafe);
    }
}
