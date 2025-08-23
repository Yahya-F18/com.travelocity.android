package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import bv3.C7066e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: typeEnhancement.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaTypeEnhancement {

    /* renamed from: a */
    @NotNull
    public final JavaResolverSettings f161884a;

    /* compiled from: typeEnhancement.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a */
    public static final class C41193a {

        /* renamed from: a */
        public final KotlinType f161885a;

        /* renamed from: b */
        public final int f161886b;

        public C41193a(KotlinType kotlinType, int i14) {
            this.f161885a = kotlinType;
            this.f161886b = i14;
        }

        /* renamed from: a */
        public final int m126104a() {
            return this.f161886b;
        }

        /* renamed from: b */
        public final KotlinType m126105b() {
            return this.f161885a;
        }
    }

    /* compiled from: typeEnhancement.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$b */
    public static final class C41194b {

        /* renamed from: a */
        public final SimpleType f161887a;

        /* renamed from: b */
        public final int f161888b;

        /* renamed from: c */
        public final boolean f161889c;

        public C41194b(SimpleType simpleType, int i14, boolean z14) {
            this.f161887a = simpleType;
            this.f161888b = i14;
            this.f161889c = z14;
        }

        /* renamed from: a */
        public final boolean m126106a() {
            return this.f161889c;
        }

        /* renamed from: b */
        public final int m126107b() {
            return this.f161888b;
        }

        /* renamed from: c */
        public final SimpleType m126108c() {
            return this.f161887a;
        }
    }

    public JavaTypeEnhancement(@NotNull JavaResolverSettings javaResolverSettings) {
        Intrinsics.checkNotNullParameter(javaResolverSettings, "javaResolverSettings");
        this.f161884a = javaResolverSettings;
    }

    /* renamed from: c */
    public static /* synthetic */ C41194b m126099c(JavaTypeEnhancement javaTypeEnhancement, SimpleType simpleType, Function1 function1, int i14, TypeComponentPosition typeComponentPosition, boolean z14, boolean z15, int i15, Object obj) {
        if ((i15 & 8) != 0) {
            z14 = false;
        }
        if ((i15 & 16) != 0) {
            z15 = false;
        }
        return javaTypeEnhancement.m126101b(simpleType, function1, i14, typeComponentPosition, z14, z15);
    }

    /* renamed from: a */
    public final KotlinType m126100a(@NotNull KotlinType kotlinType, @NotNull Function1<? super Integer, JavaTypeQualifiers> qualifiers, boolean z14) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return m126102d(kotlinType.mo129532P0(), qualifiers, 0, z14).m126105b();
    }

    /* renamed from: b */
    public final C41194b m126101b(SimpleType simpleType, Function1<? super Integer, JavaTypeQualifiers> function1, int i14, TypeComponentPosition typeComponentPosition, boolean z14, boolean z15) {
        TypeConstructor typeConstructorMo128792M0;
        Boolean bool;
        C41193a c41193a;
        TypeProjection typeProjectionM129717s;
        Function1<? super Integer, JavaTypeQualifiers> function12 = function1;
        boolean zM126241a = TypeComponentPositionKt.m126241a(typeComponentPosition);
        boolean z16 = (z15 && z14) ? false : true;
        KotlinType kotlinType = null;
        if (!zM126241a && simpleType.mo128790K0().isEmpty()) {
            return new C41194b(null, 1, false);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = simpleType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c == null) {
            return new C41194b(null, 1, false);
        }
        JavaTypeQualifiers javaTypeQualifiersInvoke = function12.invoke(Integer.valueOf(i14));
        ClassifierDescriptor classifierDescriptorM126249f = TypeEnhancementKt.m126249f(classifierDescriptorMo124677c, javaTypeQualifiersInvoke, typeComponentPosition);
        Boolean boolM126251h = TypeEnhancementKt.m126251h(javaTypeQualifiersInvoke, typeComponentPosition);
        if (classifierDescriptorM126249f == null || (typeConstructorMo128792M0 = classifierDescriptorM126249f.mo124665o()) == null) {
            typeConstructorMo128792M0 = simpleType.mo128792M0();
        }
        TypeConstructor typeConstructor = typeConstructorMo128792M0;
        int iM126104a = i14 + 1;
        List<TypeProjection> listMo128790K0 = simpleType.mo128790K0();
        List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        List<TypeParameterDescriptor> list = parameters;
        Iterator<T> it = listMo128790K0.iterator();
        Iterator<T> it4 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(listMo128790K0, 10), C41064g.m123540y(list, 10)));
        while (it.hasNext() && it4.hasNext()) {
            Object next = it.next();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it4.next();
            TypeProjection typeProjection = (TypeProjection) next;
            if (z16) {
                bool = boolM126251h;
                if (!typeProjection.mo129575b()) {
                    c41193a = m126102d(typeProjection.getType().mo129532P0(), function12, iM126104a, z15);
                } else if (function12.invoke(Integer.valueOf(iM126104a)).m126114f() == NullabilityQualifier.f161901d) {
                    UnwrappedType unwrappedTypeMo129532P0 = typeProjection.getType().mo129532P0();
                    c41193a = new C41193a(KotlinTypeFactory.m129536e(FlexibleTypesKt.m129514c(unwrappedTypeMo129532P0).mo126120T0(false), FlexibleTypesKt.m129515d(unwrappedTypeMo129532P0).mo126120T0(true)), 1);
                } else {
                    c41193a = new C41193a(null, 1);
                }
            } else {
                bool = boolM126251h;
                c41193a = new C41193a(kotlinType, 0);
            }
            iM126104a += c41193a.m126104a();
            if (c41193a.m126105b() != null) {
                KotlinType kotlinTypeM126105b = c41193a.m126105b();
                Variance varianceMo129576c = typeProjection.mo129576c();
                Intrinsics.checkNotNullExpressionValue(varianceMo129576c, "getProjectionKind(...)");
                typeProjectionM129717s = TypeUtilsKt.m129938k(kotlinTypeM126105b, varianceMo129576c, typeParameterDescriptor);
            } else if (classifierDescriptorM126249f == null || typeProjection.mo129575b()) {
                typeProjectionM129717s = classifierDescriptorM126249f != null ? TypeUtils.m129717s(typeParameterDescriptor) : null;
            } else {
                KotlinType type = typeProjection.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                Variance varianceMo129576c2 = typeProjection.mo129576c();
                Intrinsics.checkNotNullExpressionValue(varianceMo129576c2, "getProjectionKind(...)");
                typeProjectionM129717s = TypeUtilsKt.m129938k(type, varianceMo129576c2, typeParameterDescriptor);
            }
            arrayList.add(typeProjectionM129717s);
            function12 = function1;
            boolM126251h = bool;
            kotlinType = null;
        }
        Boolean bool2 = boolM126251h;
        int i15 = iM126104a - i14;
        if (classifierDescriptorM126249f == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    if (((TypeProjection) it5.next()) == null) {
                    }
                }
            }
            return new C41194b(null, i15, false);
        }
        Annotations annotations = simpleType.getAnnotations();
        C7066e c7066e = TypeEnhancementKt.f161932b;
        if (classifierDescriptorM126249f == null) {
            c7066e = null;
        }
        TypeAttributes typeAttributesM129620b = TypeAttributesKt.m129620b(TypeEnhancementKt.m126248e(C41063f.m123532s(annotations, c7066e, bool2 != null ? TypeEnhancementKt.m126250g() : null)));
        List<TypeProjection> listMo128790K02 = simpleType.mo128790K0();
        Iterator it6 = arrayList.iterator();
        Iterator<T> it7 = listMo128790K02.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(C41064g.m123540y(arrayList, 10), C41064g.m123540y(listMo128790K02, 10)));
        while (it6.hasNext() && it7.hasNext()) {
            Object next2 = it6.next();
            TypeProjection typeProjection2 = (TypeProjection) it7.next();
            TypeProjection typeProjection3 = (TypeProjection) next2;
            if (typeProjection3 != null) {
                typeProjection2 = typeProjection3;
            }
            arrayList2.add(typeProjection2);
        }
        SimpleType simpleTypeM129543m = KotlinTypeFactory.m129543m(typeAttributesM129620b, typeConstructor, arrayList2, bool2 != null ? bool2.booleanValue() : simpleType.mo126119N0(), null, 16, null);
        if (javaTypeQualifiersInvoke.m126112d()) {
            simpleTypeM129543m = m126103e(simpleTypeM129543m);
        }
        return new C41194b(simpleTypeM129543m, i15, bool2 != null && javaTypeQualifiersInvoke.m126115g());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement.C41193a m126102d(kotlin.reflect.jvm.internal.impl.types.UnwrappedType r21, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers> r22, int r23, boolean r24) {
        /*
            r20 = this;
            r0 = r21
            boolean r1 = kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt.m129553a(r0)
            r2 = 0
            if (r1 == 0) goto L10
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a r0 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a
            r1 = 1
            r0.<init>(r2, r1)
            return r0
        L10:
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.types.FlexibleType
            if (r1 == 0) goto Lb2
            boolean r8 = r0 instanceof kotlin.reflect.jvm.internal.impl.types.RawType
            r1 = r0
            kotlin.reflect.jvm.internal.impl.types.FlexibleType r1 = (kotlin.reflect.jvm.internal.impl.types.FlexibleType) r1
            kotlin.reflect.jvm.internal.impl.types.SimpleType r4 = r1.m129505U0()
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition r7 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition.f161925d
            r3 = r20
            r5 = r22
            r6 = r23
            r9 = r24
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$b r10 = r3.m126101b(r4, r5, r6, r7, r8, r9)
            kotlin.reflect.jvm.internal.impl.types.SimpleType r4 = r1.m129506V0()
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition r7 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition.f161926e
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$b r3 = r3.m126101b(r4, r5, r6, r7, r8, r9)
            r10.m126107b()
            r3.m126107b()
            kotlin.reflect.jvm.internal.impl.types.SimpleType r4 = r10.m126108c()
            if (r4 != 0) goto L48
            kotlin.reflect.jvm.internal.impl.types.SimpleType r4 = r3.m126108c()
            if (r4 != 0) goto L48
            goto La8
        L48:
            boolean r2 = r10.m126106a()
            if (r2 != 0) goto L8a
            boolean r2 = r3.m126106a()
            if (r2 == 0) goto L55
            goto L8a
        L55:
            if (r8 == 0) goto L71
            kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl r2 = new kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl
            kotlin.reflect.jvm.internal.impl.types.SimpleType r0 = r10.m126108c()
            if (r0 != 0) goto L63
            kotlin.reflect.jvm.internal.impl.types.SimpleType r0 = r1.m129505U0()
        L63:
            kotlin.reflect.jvm.internal.impl.types.SimpleType r3 = r3.m126108c()
            if (r3 != 0) goto L6d
            kotlin.reflect.jvm.internal.impl.types.SimpleType r3 = r1.m129506V0()
        L6d:
            r2.<init>(r0, r3)
            goto La8
        L71:
            kotlin.reflect.jvm.internal.impl.types.SimpleType r0 = r10.m126108c()
            if (r0 != 0) goto L7b
            kotlin.reflect.jvm.internal.impl.types.SimpleType r0 = r1.m129505U0()
        L7b:
            kotlin.reflect.jvm.internal.impl.types.SimpleType r2 = r3.m126108c()
            if (r2 != 0) goto L85
            kotlin.reflect.jvm.internal.impl.types.SimpleType r2 = r1.m129506V0()
        L85:
            kotlin.reflect.jvm.internal.impl.types.UnwrappedType r2 = kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory.m129536e(r0, r2)
            goto La8
        L8a:
            kotlin.reflect.jvm.internal.impl.types.SimpleType r1 = r3.m126108c()
            if (r1 == 0) goto L9d
            kotlin.reflect.jvm.internal.impl.types.SimpleType r2 = r10.m126108c()
            if (r2 != 0) goto L97
            r2 = r1
        L97:
            kotlin.reflect.jvm.internal.impl.types.UnwrappedType r1 = kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory.m129536e(r2, r1)
            if (r1 != 0) goto La4
        L9d:
            kotlin.reflect.jvm.internal.impl.types.SimpleType r1 = r10.m126108c()
            kotlin.jvm.internal.Intrinsics.m123812g(r1)
        La4:
            kotlin.reflect.jvm.internal.impl.types.UnwrappedType r2 = kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt.m129727d(r0, r1)
        La8:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a r0 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a
            int r1 = r10.m126107b()
            r0.<init>(r2, r1)
            return r0
        Lb2:
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.types.SimpleType
            if (r1 == 0) goto Lea
            r12 = r0
            kotlin.reflect.jvm.internal.impl.types.SimpleType r12 = (kotlin.reflect.jvm.internal.impl.types.SimpleType) r12
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition r15 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeComponentPosition.f161927f
            r18 = 8
            r19 = 0
            r16 = 0
            r11 = r20
            r13 = r22
            r14 = r23
            r17 = r24
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$b r1 = m126099c(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a r2 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a
            boolean r3 = r1.m126106a()
            if (r3 == 0) goto Lde
            kotlin.reflect.jvm.internal.impl.types.SimpleType r3 = r1.m126108c()
            kotlin.reflect.jvm.internal.impl.types.UnwrappedType r0 = kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt.m129727d(r0, r3)
            goto Le2
        Lde:
            kotlin.reflect.jvm.internal.impl.types.SimpleType r0 = r1.m126108c()
        Le2:
            int r1 = r1.m126107b()
            r2.<init>(r0, r1)
            return r2
        Lea:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement.m126102d(kotlin.reflect.jvm.internal.impl.types.UnwrappedType, kotlin.jvm.functions.Function1, int, boolean):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement$a");
    }

    /* renamed from: e */
    public final SimpleType m126103e(SimpleType simpleType) {
        return this.f161884a.mo125776a() ? SpecialTypesKt.m129570h(simpleType, true) : new NotNullTypeParameterImpl(simpleType);
    }
}
