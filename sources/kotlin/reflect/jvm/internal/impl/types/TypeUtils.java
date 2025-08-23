package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class TypeUtils {

    /* renamed from: a */
    public static final SimpleType f163854a = ErrorUtils.m129899d(ErrorTypeKind.f163966H, new String[0]);

    /* renamed from: b */
    public static final SimpleType f163855b = ErrorUtils.m129899d(ErrorTypeKind.f163952A, new String[0]);

    /* renamed from: c */
    @NotNull
    public static final SimpleType f163856c = new SpecialType("NO_EXPECTED_TYPE");

    /* renamed from: d */
    public static final SimpleType f163857d = new SpecialType("UNIT_EXPECTED_TYPE");

    public static class SpecialType extends DelegatingSimpleType {

        /* renamed from: e */
        public final String f163858e;

        public SpecialType(String str) {
            this.f163858e = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
        /* renamed from: Y0 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static /* synthetic */ void m129722Y0(int r9) {
            /*
                r0 = 4
                r1 = 1
                if (r9 == r1) goto L9
                if (r9 == r0) goto L9
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                goto Lb
            L9:
                java.lang.String r2 = "@NotNull method %s.%s must not return null"
            Lb:
                r3 = 3
                r4 = 2
                if (r9 == r1) goto L13
                if (r9 == r0) goto L13
                r5 = r3
                goto L14
            L13:
                r5 = r4
            L14:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
                r7 = 0
                if (r9 == r1) goto L30
                if (r9 == r4) goto L2b
                if (r9 == r3) goto L26
                if (r9 == r0) goto L30
                java.lang.String r8 = "newAttributes"
                r5[r7] = r8
                goto L32
            L26:
                java.lang.String r8 = "kotlinTypeRefiner"
                r5[r7] = r8
                goto L32
            L2b:
                java.lang.String r8 = "delegate"
                r5[r7] = r8
                goto L32
            L30:
                r5[r7] = r6
            L32:
                java.lang.String r7 = "refine"
                if (r9 == r1) goto L3e
                if (r9 == r0) goto L3b
                r5[r1] = r6
                goto L42
            L3b:
                r5[r1] = r7
                goto L42
            L3e:
                java.lang.String r6 = "toString"
                r5[r1] = r6
            L42:
                if (r9 == r1) goto L56
                if (r9 == r4) goto L52
                if (r9 == r3) goto L4f
                if (r9 == r0) goto L56
                java.lang.String r3 = "replaceAttributes"
                r5[r4] = r3
                goto L56
            L4f:
                r5[r4] = r7
                goto L56
            L52:
                java.lang.String r3 = "replaceDelegate"
                r5[r4] = r3
            L56:
                java.lang.String r2 = java.lang.String.format(r2, r5)
                if (r9 == r1) goto L64
                if (r9 == r0) goto L64
                java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
                r9.<init>(r2)
                goto L69
            L64:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>(r2)
            L69:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeUtils.SpecialType.m129722Y0(int):void");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
        @NotNull
        /* renamed from: T0 */
        public SimpleType mo126120T0(boolean z14) {
            throw new IllegalStateException(this.f163858e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
        @NotNull
        /* renamed from: U0 */
        public SimpleType mo126067S0(@NotNull TypeAttributes typeAttributes) {
            if (typeAttributes == null) {
                m129722Y0(0);
            }
            throw new IllegalStateException(this.f163858e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
        @NotNull
        /* renamed from: V0 */
        public SimpleType mo126122V0() {
            throw new IllegalStateException(this.f163858e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
        @NotNull
        /* renamed from: X0 */
        public DelegatingSimpleType mo126123X0(@NotNull SimpleType simpleType) {
            if (simpleType == null) {
                m129722Y0(2);
            }
            throw new IllegalStateException(this.f163858e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
        @NotNull
        /* renamed from: Z0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SpecialType mo129399W0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
            if (kotlinTypeRefiner == null) {
                m129722Y0(3);
            }
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
        @NotNull
        public String toString() {
            String str = this.f163858e;
            if (str == null) {
                m129722Y0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m129699a(int r24) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeUtils.m129699a(int):void");
    }

    /* renamed from: b */
    public static boolean m129700b(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(28);
        }
        if (kotlinType.mo126119N0()) {
            return true;
        }
        return FlexibleTypesKt.m129513b(kotlinType) && m129700b(FlexibleTypesKt.m129512a(kotlinType).m129506V0());
    }

    /* renamed from: c */
    public static boolean m129701c(KotlinType kotlinType, @NotNull Function1<UnwrappedType, Boolean> function1) {
        if (function1 == null) {
            m129699a(43);
        }
        return m129702d(kotlinType, function1, null);
    }

    /* renamed from: d */
    public static boolean m129702d(KotlinType kotlinType, @NotNull Function1<UnwrappedType, Boolean> function1, SmartSet<KotlinType> smartSet) {
        if (function1 == null) {
            m129699a(44);
        }
        if (kotlinType == null) {
            return false;
        }
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (m129721w(kotlinType)) {
            return function1.invoke(unwrappedTypeMo129532P0).booleanValue();
        }
        if (smartSet != null && smartSet.contains(kotlinType)) {
            return false;
        }
        if (function1.invoke(unwrappedTypeMo129532P0).booleanValue()) {
            return true;
        }
        if (smartSet == null) {
            smartSet = SmartSet.m130064j();
        }
        smartSet.add(kotlinType);
        FlexibleType flexibleType = unwrappedTypeMo129532P0 instanceof FlexibleType ? (FlexibleType) unwrappedTypeMo129532P0 : null;
        if (flexibleType != null && (m129702d(flexibleType.m129505U0(), function1, smartSet) || m129702d(flexibleType.m129506V0(), function1, smartSet))) {
            return true;
        }
        if ((unwrappedTypeMo129532P0 instanceof DefinitelyNotNullType) && m129702d(((DefinitelyNotNullType) unwrappedTypeMo129532P0).m129484Y0(), function1, smartSet)) {
            return true;
        }
        TypeConstructor typeConstructorMo128792M0 = kotlinType.mo128792M0();
        if (typeConstructorMo128792M0 instanceof IntersectionTypeConstructor) {
            Iterator<KotlinType> it = ((IntersectionTypeConstructor) typeConstructorMo128792M0).mo125053f().iterator();
            while (it.hasNext()) {
                if (m129702d(it.next(), function1, smartSet)) {
                    return true;
                }
            }
            return false;
        }
        for (TypeProjection typeProjection : kotlinType.mo128790K0()) {
            if (!typeProjection.mo129575b() && m129702d(typeProjection.getType(), function1, smartSet)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static KotlinType m129703e(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2, @NotNull TypeSubstitutor typeSubstitutor) {
        if (kotlinType == null) {
            m129699a(20);
        }
        if (kotlinType2 == null) {
            m129699a(21);
        }
        if (typeSubstitutor == null) {
            m129699a(22);
        }
        KotlinType kotlinTypeM129690p = typeSubstitutor.m129690p(kotlinType2, Variance.f163859h);
        if (kotlinTypeM129690p != null) {
            return m129715q(kotlinTypeM129690p, kotlinType.mo126119N0());
        }
        return null;
    }

    /* renamed from: f */
    public static ClassDescriptor m129704f(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(30);
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo124677c;
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public static List<TypeProjection> m129705g(@NotNull List<TypeParameterDescriptor> list) {
        if (list == null) {
            m129699a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<TypeParameterDescriptor> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TypeProjectionImpl(it.next().mo124825t()));
        }
        List<TypeProjection> listQ1 = CollectionsKt.m123352q1(arrayList);
        if (listQ1 == null) {
            m129699a(17);
        }
        return listQ1;
    }

    @NotNull
    /* renamed from: h */
    public static List<KotlinType> m129706h(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(18);
        }
        TypeSubstitutor typeSubstitutorM129680f = TypeSubstitutor.m129680f(kotlinType);
        Collection<KotlinType> collectionMo125053f = kotlinType.mo128792M0().mo125053f();
        ArrayList arrayList = new ArrayList(collectionMo125053f.size());
        Iterator<KotlinType> it = collectionMo125053f.iterator();
        while (it.hasNext()) {
            KotlinType kotlinTypeM129703e = m129703e(kotlinType, it.next(), typeSubstitutorM129680f);
            if (kotlinTypeM129703e != null) {
                arrayList.add(kotlinTypeM129703e);
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static TypeParameterDescriptor m129707i(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(63);
        }
        if (kotlinType.mo128792M0().mo124677c() instanceof TypeParameterDescriptor) {
            return (TypeParameterDescriptor) kotlinType.mo128792M0().mo124677c();
        }
        return null;
    }

    /* renamed from: j */
    public static boolean m129708j(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(29);
        }
        if (kotlinType.mo128792M0().mo124677c() instanceof ClassDescriptor) {
            return false;
        }
        Iterator<KotlinType> it = m129706h(kotlinType).iterator();
        while (it.hasNext()) {
            if (m129710l(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m129709k(KotlinType kotlinType) {
        return kotlinType != null && kotlinType.mo128792M0() == f163854a.mo128792M0();
    }

    /* renamed from: l */
    public static boolean m129710l(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(27);
        }
        if (kotlinType.mo126119N0()) {
            return true;
        }
        if (FlexibleTypesKt.m129513b(kotlinType) && m129710l(FlexibleTypesKt.m129512a(kotlinType).m129506V0())) {
            return true;
        }
        if (SpecialTypesKt.m129565c(kotlinType)) {
            return false;
        }
        if (m129711m(kotlinType)) {
            return m129708j(kotlinType);
        }
        if (kotlinType instanceof AbstractStubType) {
            TypeParameterDescriptor typeParameterDescriptorM129849b = ((AbstractStubType) kotlinType).m129415V0().m129849b();
            return typeParameterDescriptorM129849b == null || m129708j(typeParameterDescriptorM129849b.mo124825t());
        }
        TypeConstructor typeConstructorMo128792M0 = kotlinType.mo128792M0();
        if (typeConstructorMo128792M0 instanceof IntersectionTypeConstructor) {
            Iterator<KotlinType> it = typeConstructorMo128792M0.mo125053f().iterator();
            while (it.hasNext()) {
                if (m129710l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m129711m(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(60);
        }
        return m129707i(kotlinType) != null || (kotlinType.mo128792M0() instanceof NewTypeVariableConstructor);
    }

    @NotNull
    /* renamed from: n */
    public static KotlinType m129712n(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(2);
        }
        return m129714p(kotlinType, false);
    }

    @NotNull
    /* renamed from: o */
    public static KotlinType m129713o(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(1);
        }
        return m129714p(kotlinType, true);
    }

    @NotNull
    /* renamed from: p */
    public static KotlinType m129714p(@NotNull KotlinType kotlinType, boolean z14) {
        if (kotlinType == null) {
            m129699a(3);
        }
        UnwrappedType unwrappedTypeMo126120T0 = kotlinType.mo129532P0().mo126120T0(z14);
        if (unwrappedTypeMo126120T0 == null) {
            m129699a(4);
        }
        return unwrappedTypeMo126120T0;
    }

    @NotNull
    /* renamed from: q */
    public static KotlinType m129715q(@NotNull KotlinType kotlinType, boolean z14) {
        if (kotlinType == null) {
            m129699a(8);
        }
        if (z14) {
            return m129713o(kotlinType);
        }
        if (kotlinType == null) {
            m129699a(9);
        }
        return kotlinType;
    }

    @NotNull
    /* renamed from: r */
    public static SimpleType m129716r(@NotNull SimpleType simpleType, boolean z14) {
        if (simpleType == null) {
            m129699a(5);
        }
        if (!z14) {
            if (simpleType == null) {
                m129699a(7);
            }
            return simpleType;
        }
        SimpleType simpleTypeMo126120T0 = simpleType.mo126120T0(true);
        if (simpleTypeMo126120T0 == null) {
            m129699a(6);
        }
        return simpleTypeMo126120T0;
    }

    @NotNull
    /* renamed from: s */
    public static TypeProjection m129717s(@NotNull TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null) {
            m129699a(45);
        }
        return new StarProjectionImpl(typeParameterDescriptor);
    }

    @NotNull
    /* renamed from: t */
    public static TypeProjection m129718t(@NotNull TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        if (typeParameterDescriptor == null) {
            m129699a(46);
        }
        return erasureTypeAttributes.mo126018b() == TypeUsage.f163850d ? new TypeProjectionImpl(StarProjectionImplKt.m129581b(typeParameterDescriptor)) : new StarProjectionImpl(typeParameterDescriptor);
    }

    @NotNull
    /* renamed from: u */
    public static SimpleType m129719u(ClassifierDescriptor classifierDescriptor, MemberScope memberScope, Function1<KotlinTypeRefiner, SimpleType> function1) {
        if (!ErrorUtils.m129900m(classifierDescriptor)) {
            return m129720v(classifierDescriptor.mo124665o(), memberScope, function1);
        }
        ErrorType errorTypeM129899d = ErrorUtils.m129899d(ErrorTypeKind.f163964G, classifierDescriptor.toString());
        if (errorTypeM129899d == null) {
            m129699a(11);
        }
        return errorTypeM129899d;
    }

    @NotNull
    /* renamed from: v */
    public static SimpleType m129720v(@NotNull TypeConstructor typeConstructor, @NotNull MemberScope memberScope, @NotNull Function1<KotlinTypeRefiner, SimpleType> function1) {
        if (typeConstructor == null) {
            m129699a(12);
        }
        if (memberScope == null) {
            m129699a(13);
        }
        if (function1 == null) {
            m129699a(14);
        }
        SimpleType simpleTypeM129546p = KotlinTypeFactory.m129546p(TypeAttributes.f163804e.m129618j(), typeConstructor, m129705g(typeConstructor.getParameters()), false, memberScope, function1);
        if (simpleTypeM129546p == null) {
            m129699a(15);
        }
        return simpleTypeM129546p;
    }

    /* renamed from: w */
    public static boolean m129721w(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129699a(0);
        }
        return kotlinType == f163856c || kotlinType == f163857d;
    }
}
