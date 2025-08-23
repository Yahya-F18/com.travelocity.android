package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class TypeSubstitutor {

    /* renamed from: b */
    public static final TypeSubstitutor f163843b = m129681g(TypeSubstitution.f163841b);

    /* renamed from: a */
    @NotNull
    public final TypeSubstitution f163844a;

    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$a */
    public static class C41323a implements Function1<FqName, Boolean> {
        /* renamed from: a */
        private static /* synthetic */ void m129696a(int i14) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(@NotNull FqName fqName) {
            if (fqName == null) {
                m129696a(0);
            }
            return Boolean.valueOf(!fqName.equals(StandardNames.FqNames.f160766Q));
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$b */
    public static /* synthetic */ class C41324b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163845a;

        static {
            int[] iArr = new int[EnumC41326d.values().length];
            f163845a = iArr;
            try {
                iArr[EnumC41326d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f163845a[EnumC41326d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f163845a[EnumC41326d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$c */
    public static final class C41325c extends Exception {
        public C41325c(String str) {
            super(str);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$d */
    public enum EnumC41326d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public TypeSubstitutor(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m129675a(7);
        }
        this.f163844a = typeSubstitution;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m129675a(int r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.m129675a(int):void");
    }

    /* renamed from: b */
    public static void m129676b(int i14, TypeProjection typeProjection, TypeSubstitution typeSubstitution) {
        if (i14 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m129685o(typeProjection) + "; substitution: " + m129685o(typeSubstitution));
    }

    @NotNull
    /* renamed from: c */
    public static Variance m129677c(@NotNull Variance variance, @NotNull TypeProjection typeProjection) {
        if (variance == null) {
            m129675a(35);
        }
        if (typeProjection == null) {
            m129675a(36);
        }
        if (!typeProjection.mo129575b()) {
            return m129678d(variance, typeProjection.mo129576c());
        }
        Variance variance2 = Variance.f163861j;
        if (variance2 == null) {
            m129675a(37);
        }
        return variance2;
    }

    @NotNull
    /* renamed from: d */
    public static Variance m129678d(@NotNull Variance variance, @NotNull Variance variance2) {
        if (variance == null) {
            m129675a(38);
        }
        if (variance2 == null) {
            m129675a(39);
        }
        Variance variance3 = Variance.f163859h;
        if (variance == variance3) {
            if (variance2 == null) {
                m129675a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                m129675a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                m129675a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    /* renamed from: e */
    public static EnumC41326d m129679e(Variance variance, Variance variance2) {
        Variance variance3 = Variance.f163860i;
        return (variance == variance3 && variance2 == Variance.f163861j) ? EnumC41326d.OUT_IN_IN_POSITION : (variance == Variance.f163861j && variance2 == variance3) ? EnumC41326d.IN_IN_OUT_POSITION : EnumC41326d.NO_CONFLICT;
    }

    @NotNull
    /* renamed from: f */
    public static TypeSubstitutor m129680f(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m129675a(6);
        }
        return m129681g(TypeConstructorSubstitution.m129644i(kotlinType.mo128792M0(), kotlinType.mo128790K0()));
    }

    @NotNull
    /* renamed from: g */
    public static TypeSubstitutor m129681g(@NotNull TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m129675a(0);
        }
        return new TypeSubstitutor(typeSubstitution);
    }

    @NotNull
    /* renamed from: h */
    public static TypeSubstitutor m129682h(@NotNull TypeSubstitution typeSubstitution, @NotNull TypeSubstitution typeSubstitution2) {
        if (typeSubstitution == null) {
            m129675a(3);
        }
        if (typeSubstitution2 == null) {
            m129675a(4);
        }
        return m129681g(DisjointKeysUnionTypeSubstitution.m129496i(typeSubstitution, typeSubstitution2));
    }

    @NotNull
    /* renamed from: i */
    public static Annotations m129683i(@NotNull Annotations annotations) {
        if (annotations == null) {
            m129675a(33);
        }
        return !annotations.mo30117V0(StandardNames.FqNames.f160766Q) ? annotations : new FilteredAnnotations(annotations, new C41323a());
    }

    @NotNull
    /* renamed from: l */
    public static TypeProjection m129684l(@NotNull KotlinType kotlinType, @NotNull TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeProjection typeProjection2) {
        if (kotlinType == null) {
            m129675a(26);
        }
        if (typeProjection == null) {
            m129675a(27);
        }
        if (typeProjection2 == null) {
            m129675a(28);
        }
        if (!kotlinType.getAnnotations().mo30117V0(StandardNames.FqNames.f160766Q)) {
            if (typeProjection == null) {
                m129675a(29);
            }
            return typeProjection;
        }
        TypeConstructor typeConstructorMo128792M0 = typeProjection.getType().mo128792M0();
        if (!(typeConstructorMo128792M0 instanceof NewCapturedTypeConstructor)) {
            return typeProjection;
        }
        TypeProjection projection = ((NewCapturedTypeConstructor) typeConstructorMo128792M0).getProjection();
        Variance varianceMo129576c = projection.mo129576c();
        EnumC41326d enumC41326dM129679e = m129679e(typeProjection2.mo129576c(), varianceMo129576c);
        EnumC41326d enumC41326d = EnumC41326d.OUT_IN_IN_POSITION;
        return enumC41326dM129679e == enumC41326d ? new TypeProjectionImpl(projection.getType()) : (typeParameterDescriptor != null && m129679e(typeParameterDescriptor.mo124973k(), varianceMo129576c) == enumC41326d) ? new TypeProjectionImpl(projection.getType()) : typeProjection;
    }

    /* renamed from: o */
    public static String m129685o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th4) {
            if (ExceptionUtilsKt.m130041a(th4)) {
                throw th4;
            }
            return "[Exception while computing toString(): " + th4 + "]";
        }
    }

    @NotNull
    /* renamed from: j */
    public TypeSubstitution m129686j() {
        TypeSubstitution typeSubstitution = this.f163844a;
        if (typeSubstitution == null) {
            m129675a(8);
        }
        return typeSubstitution;
    }

    /* renamed from: k */
    public boolean m129687k() {
        return this.f163844a.mo126055f();
    }

    @NotNull
    /* renamed from: m */
    public TypeSubstitutor m129688m() {
        TypeSubstitution typeSubstitution = this.f163844a;
        return ((typeSubstitution instanceof IndexedParametersSubstitution) && typeSubstitution.mo128808b()) ? new TypeSubstitutor(new IndexedParametersSubstitution(((IndexedParametersSubstitution) this.f163844a).m129517j(), ((IndexedParametersSubstitution) this.f163844a).m129516i(), false)) : this;
    }

    @NotNull
    /* renamed from: n */
    public KotlinType m129689n(@NotNull KotlinType kotlinType, @NotNull Variance variance) {
        if (kotlinType == null) {
            m129675a(9);
        }
        if (variance == null) {
            m129675a(10);
        }
        if (m129687k()) {
            if (kotlinType == null) {
                m129675a(11);
            }
            return kotlinType;
        }
        try {
            KotlinType type = m129695u(new TypeProjectionImpl(variance, kotlinType), null, 0).getType();
            if (type == null) {
                m129675a(12);
            }
            return type;
        } catch (C41325c e14) {
            ErrorType errorTypeM129899d = ErrorUtils.m129899d(ErrorTypeKind.f163964G, e14.getMessage());
            if (errorTypeM129899d == null) {
                m129675a(13);
            }
            return errorTypeM129899d;
        }
    }

    /* renamed from: p */
    public KotlinType m129690p(@NotNull KotlinType kotlinType, @NotNull Variance variance) {
        if (kotlinType == null) {
            m129675a(14);
        }
        if (variance == null) {
            m129675a(15);
        }
        TypeProjection typeProjectionM129691q = m129691q(new TypeProjectionImpl(variance, m129686j().mo129492g(kotlinType, variance)));
        if (typeProjectionM129691q == null) {
            return null;
        }
        return typeProjectionM129691q.getType();
    }

    /* renamed from: q */
    public TypeProjection m129691q(@NotNull TypeProjection typeProjection) {
        if (typeProjection == null) {
            m129675a(16);
        }
        TypeProjection typeProjectionM129694t = m129694t(typeProjection);
        return (this.f163844a.mo129490a() || this.f163844a.mo128808b()) ? CapturedTypeApproximationKt.m129961d(typeProjectionM129694t, this.f163844a.mo128808b()) : typeProjectionM129694t;
    }

    /* renamed from: r */
    public final TypeProjection m129692r(TypeProjection typeProjection, int i14) throws C41325c {
        KotlinType type = typeProjection.getType();
        Variance varianceMo129576c = typeProjection.mo129576c();
        if (type.mo128792M0().mo124677c() instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        SimpleType simpleTypeM129564b = SpecialTypesKt.m129564b(type);
        KotlinType kotlinTypeM129690p = simpleTypeM129564b != null ? m129688m().m129690p(simpleTypeM129564b, Variance.f163859h) : null;
        KotlinType kotlinTypeM129670b = TypeSubstitutionKt.m129670b(type, m129693s(type.mo128792M0().getParameters(), type.mo128790K0(), i14), this.f163844a.mo129491d(type.getAnnotations()));
        if ((kotlinTypeM129670b instanceof SimpleType) && (kotlinTypeM129690p instanceof SimpleType)) {
            kotlinTypeM129670b = SpecialTypesKt.m129572j((SimpleType) kotlinTypeM129670b, (SimpleType) kotlinTypeM129690p);
        }
        return new TypeProjectionImpl(varianceMo129576c, kotlinTypeM129670b);
    }

    /* renamed from: s */
    public final List<TypeProjection> m129693s(List<TypeParameterDescriptor> list, List<TypeProjection> list2, int i14) throws C41325c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z14 = false;
        for (int i15 = 0; i15 < list.size(); i15++) {
            TypeParameterDescriptor typeParameterDescriptor = list.get(i15);
            TypeProjection typeProjection = list2.get(i15);
            TypeProjection typeProjectionM129695u = m129695u(typeProjection, typeParameterDescriptor, i14 + 1);
            int i16 = C41324b.f163845a[m129679e(typeParameterDescriptor.mo124973k(), typeProjectionM129695u.mo129576c()).ordinal()];
            if (i16 == 1 || i16 == 2) {
                typeProjectionM129695u = TypeUtils.m129717s(typeParameterDescriptor);
            } else if (i16 == 3) {
                Variance varianceMo124973k = typeParameterDescriptor.mo124973k();
                Variance variance = Variance.f163859h;
                if (varianceMo124973k != variance && !typeProjectionM129695u.mo129575b()) {
                    typeProjectionM129695u = new TypeProjectionImpl(variance, typeProjectionM129695u.getType());
                }
            }
            if (typeProjectionM129695u != typeProjection) {
                z14 = true;
            }
            arrayList.add(typeProjectionM129695u);
        }
        return !z14 ? list2 : arrayList;
    }

    /* renamed from: t */
    public TypeProjection m129694t(@NotNull TypeProjection typeProjection) {
        if (typeProjection == null) {
            m129675a(17);
        }
        if (m129687k()) {
            return typeProjection;
        }
        try {
            return m129695u(typeProjection, null, 0);
        } catch (C41325c unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: u */
    public final TypeProjection m129695u(@NotNull TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, int i14) throws C41325c {
        if (typeProjection == null) {
            m129675a(18);
        }
        m129676b(i14, typeProjection, this.f163844a);
        if (!typeProjection.mo129575b()) {
            KotlinType type = typeProjection.getType();
            if (type instanceof TypeWithEnhancement) {
                TypeWithEnhancement typeWithEnhancement = (TypeWithEnhancement) type;
                UnwrappedType origin = typeWithEnhancement.getOrigin();
                KotlinType kotlinTypeMo129511r0 = typeWithEnhancement.mo129511r0();
                TypeProjection typeProjectionM129695u = m129695u(new TypeProjectionImpl(typeProjection.mo129576c(), origin), typeParameterDescriptor, i14 + 1);
                return typeProjectionM129695u.mo129575b() ? typeProjectionM129695u : new TypeProjectionImpl(typeProjectionM129695u.mo129576c(), TypeWithEnhancementKt.m129727d(typeProjectionM129695u.getType().mo129532P0(), m129690p(kotlinTypeMo129511r0, typeProjection.mo129576c())));
            }
            if (!DynamicTypesKt.m129501a(type) && !(type.mo129532P0() instanceof RawType)) {
                TypeProjection typeProjectionMo126054e = this.f163844a.mo126054e(type);
                TypeProjection typeProjectionM129684l = typeProjectionMo126054e != null ? m129684l(type, typeProjectionMo126054e, typeParameterDescriptor, typeProjection) : null;
                Variance varianceMo129576c = typeProjection.mo129576c();
                if (typeProjectionM129684l == null && FlexibleTypesKt.m129513b(type) && !TypeCapabilitiesKt.m129622b(type)) {
                    FlexibleType flexibleTypeM129512a = FlexibleTypesKt.m129512a(type);
                    int i15 = i14 + 1;
                    TypeProjection typeProjectionM129695u2 = m129695u(new TypeProjectionImpl(varianceMo129576c, flexibleTypeM129512a.m129505U0()), typeParameterDescriptor, i15);
                    TypeProjection typeProjectionM129695u3 = m129695u(new TypeProjectionImpl(varianceMo129576c, flexibleTypeM129512a.m129506V0()), typeParameterDescriptor, i15);
                    Variance varianceMo129576c2 = typeProjectionM129695u2.mo129576c();
                    if (typeProjectionM129695u2.getType() != flexibleTypeM129512a.m129505U0() || typeProjectionM129695u3.getType() != flexibleTypeM129512a.m129506V0()) {
                        return new TypeProjectionImpl(varianceMo129576c2, KotlinTypeFactory.m129536e(TypeSubstitutionKt.m129669a(typeProjectionM129695u2.getType()), TypeSubstitutionKt.m129669a(typeProjectionM129695u3.getType())));
                    }
                } else if (!KotlinBuiltIns.m124535n0(type) && !KotlinTypeKt.m129553a(type)) {
                    if (typeProjectionM129684l == null) {
                        TypeProjection typeProjectionM129692r = m129692r(typeProjection, i14);
                        if (typeProjectionM129692r == null) {
                            m129675a(25);
                        }
                        return typeProjectionM129692r;
                    }
                    EnumC41326d enumC41326dM129679e = m129679e(varianceMo129576c, typeProjectionM129684l.mo129576c());
                    if (!CapturedTypeConstructorKt.m128805f(type)) {
                        int i16 = C41324b.f163845a[enumC41326dM129679e.ordinal()];
                        if (i16 == 1) {
                            throw new C41325c("Out-projection in in-position");
                        }
                        if (i16 == 2) {
                            return new TypeProjectionImpl(Variance.f163861j, type.mo128792M0().mo125054q().m124556I());
                        }
                    }
                    CustomTypeParameter customTypeParameterM129621a = TypeCapabilitiesKt.m129621a(type);
                    if (typeProjectionM129684l.mo129575b()) {
                        return typeProjectionM129684l;
                    }
                    KotlinType kotlinTypeMo126127s0 = customTypeParameterM129621a != null ? customTypeParameterM129621a.mo126127s0(typeProjectionM129684l.getType()) : TypeUtils.m129715q(typeProjectionM129684l.getType(), type.mo126119N0());
                    if (!type.getAnnotations().isEmpty()) {
                        kotlinTypeMo126127s0 = TypeUtilsKt.m129924C(kotlinTypeMo126127s0, new CompositeAnnotations(kotlinTypeMo126127s0.getAnnotations(), m129683i(this.f163844a.mo129491d(type.getAnnotations()))));
                    }
                    if (enumC41326dM129679e == EnumC41326d.NO_CONFLICT) {
                        varianceMo129576c = m129678d(varianceMo129576c, typeProjectionM129684l.mo129576c());
                    }
                    return new TypeProjectionImpl(varianceMo129576c, kotlinTypeMo126127s0);
                }
            }
        }
        return typeProjection;
    }
}
