package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import av3.C5467b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: RawSubstitution.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class RawSubstitution extends TypeSubstitution {

    /* renamed from: e */
    @NotNull
    public static final Companion f161872e = new Companion(null);

    /* renamed from: f */
    @NotNull
    public static final JavaTypeAttributes f161873f;

    /* renamed from: g */
    @NotNull
    public static final JavaTypeAttributes f161874g;

    /* renamed from: c */
    @NotNull
    public final RawProjectionComputer f161875c;

    /* renamed from: d */
    @NotNull
    public final TypeParameterUpperBoundEraser f161876d;

    /* compiled from: RawSubstitution.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        TypeUsage typeUsage = TypeUsage.f163851e;
        f161873f = JavaTypeAttributesKt.m126030b(typeUsage, false, true, null, 5, null).m126027l(JavaTypeFlexibility.f161863f);
        f161874g = JavaTypeAttributesKt.m126030b(typeUsage, false, true, null, 5, null).m126027l(JavaTypeFlexibility.f161862e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: k */
    public static final SimpleType m126052k(ClassDescriptor classDescriptor, RawSubstitution rawSubstitution, SimpleType simpleType, JavaTypeAttributes javaTypeAttributes, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassDescriptor classDescriptorMo129812b;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        ClassId classIdM128884n = DescriptorUtilsKt.m128884n(classDescriptor);
        if (classIdM128884n == null || (classDescriptorMo129812b = kotlinTypeRefiner.mo129812b(classIdM128884n)) == null || Intrinsics.m123810e(classDescriptorMo129812b, classDescriptor)) {
            return null;
        }
        return rawSubstitution.m126056j(simpleType, classDescriptorMo129812b, javaTypeAttributes).m122970e();
    }

    /* renamed from: m */
    public static /* synthetic */ KotlinType m126053m(RawSubstitution rawSubstitution, KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            javaTypeAttributes = new JavaTypeAttributes(TypeUsage.f163851e, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.m126057l(kotlinType, javaTypeAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    /* renamed from: f */
    public boolean mo126055f() {
        return false;
    }

    /* renamed from: j */
    public final Pair<SimpleType, Boolean> m126056j(SimpleType simpleType, ClassDescriptor classDescriptor, JavaTypeAttributes javaTypeAttributes) {
        if (simpleType.mo128792M0().getParameters().isEmpty()) {
            return TuplesKt.m122991a(simpleType, Boolean.FALSE);
        }
        if (KotlinBuiltIns.m124522c0(simpleType)) {
            TypeProjection typeProjection = simpleType.mo128790K0().get(0);
            Variance varianceMo129576c = typeProjection.mo129576c();
            KotlinType type = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return TuplesKt.m122991a(KotlinTypeFactory.m129543m(simpleType.mo128791L0(), simpleType.mo128792M0(), C41062e.m123518e(new TypeProjectionImpl(varianceMo129576c, m126057l(type, javaTypeAttributes))), simpleType.mo126119N0(), null, 16, null), Boolean.FALSE);
        }
        if (KotlinTypeKt.m129553a(simpleType)) {
            return TuplesKt.m122991a(ErrorUtils.m129899d(ErrorTypeKind.f163978N, simpleType.mo128792M0().toString()), Boolean.FALSE);
        }
        MemberScope memberScopeMo124826y0 = classDescriptor.mo124826y0(this);
        Intrinsics.checkNotNullExpressionValue(memberScopeMo124826y0, "getMemberScope(...)");
        TypeAttributes typeAttributesMo128791L0 = simpleType.mo128791L0();
        TypeConstructor typeConstructorMo124665o = classDescriptor.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = classDescriptor.mo124665o().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        List<TypeParameterDescriptor> list = parameters;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            RawProjectionComputer rawProjectionComputer = this.f161875c;
            Intrinsics.m123812g(typeParameterDescriptor);
            arrayList.add(ErasureProjectionComputer.m129502b(rawProjectionComputer, typeParameterDescriptor, javaTypeAttributes, this.f161876d, null, 8, null));
        }
        return TuplesKt.m122991a(KotlinTypeFactory.m129546p(typeAttributesMo128791L0, typeConstructorMo124665o, arrayList, simpleType.mo126119N0(), memberScopeMo124826y0, new C5467b(classDescriptor, this, simpleType, javaTypeAttributes)), Boolean.TRUE);
    }

    /* renamed from: l */
    public final KotlinType m126057l(KotlinType kotlinType, JavaTypeAttributes javaTypeAttributes) {
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c instanceof TypeParameterDescriptor) {
            return m126057l(this.f161876d.m129658e((TypeParameterDescriptor) classifierDescriptorMo124677c, javaTypeAttributes.m126025j(true)), javaTypeAttributes);
        }
        if (!(classifierDescriptorMo124677c instanceof ClassDescriptor)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + classifierDescriptorMo124677c).toString());
        }
        ClassifierDescriptor classifierDescriptorMo124677c2 = FlexibleTypesKt.m129515d(kotlinType).mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c2 instanceof ClassDescriptor) {
            Pair<SimpleType, Boolean> pairM126056j = m126056j(FlexibleTypesKt.m129514c(kotlinType), (ClassDescriptor) classifierDescriptorMo124677c, f161873f);
            SimpleType simpleTypeM122967a = pairM126056j.m122967a();
            boolean zBooleanValue = pairM126056j.m122968b().booleanValue();
            Pair<SimpleType, Boolean> pairM126056j2 = m126056j(FlexibleTypesKt.m129515d(kotlinType), (ClassDescriptor) classifierDescriptorMo124677c2, f161874g);
            SimpleType simpleTypeM122967a2 = pairM126056j2.m122967a();
            return (zBooleanValue || pairM126056j2.m122968b().booleanValue()) ? new RawTypeImpl(simpleTypeM122967a, simpleTypeM122967a2) : KotlinTypeFactory.m129536e(simpleTypeM122967a, simpleTypeM122967a2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + classifierDescriptorMo124677c2 + "\" while for lower it's \"" + classifierDescriptorMo124677c + '\"').toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
    @NotNull
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public TypeProjectionImpl mo126054e(@NotNull KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new TypeProjectionImpl(m126053m(this, key, null, 2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f161875c = rawProjectionComputer;
        if (typeParameterUpperBoundEraser == null) {
            typeParameterUpperBoundEraser = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
        }
        this.f161876d = typeParameterUpperBoundEraser;
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }
}
