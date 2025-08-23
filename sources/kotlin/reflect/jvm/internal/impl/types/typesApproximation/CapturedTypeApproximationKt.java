package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import sv3.C70031a;
import sv3.C70032b;

/* compiled from: CapturedTypeApproximation.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CapturedTypeApproximationKt {

    /* compiled from: CapturedTypeApproximation.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f164062a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.f163859h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.f163860i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.f163861j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f164062a = iArr;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final ApproximationBounds<KotlinType> m129959b(@NotNull KotlinType type) {
        Object objM129964g;
        Intrinsics.checkNotNullParameter(type, "type");
        if (FlexibleTypesKt.m129513b(type)) {
            ApproximationBounds<KotlinType> approximationBoundsM129959b = m129959b(FlexibleTypesKt.m129514c(type));
            ApproximationBounds<KotlinType> approximationBoundsM129959b2 = m129959b(FlexibleTypesKt.m129515d(type));
            return new ApproximationBounds<>(TypeWithEnhancementKt.m129725b(KotlinTypeFactory.m129536e(FlexibleTypesKt.m129514c(approximationBoundsM129959b.m129956c()), FlexibleTypesKt.m129515d(approximationBoundsM129959b2.m129956c())), type), TypeWithEnhancementKt.m129725b(KotlinTypeFactory.m129536e(FlexibleTypesKt.m129514c(approximationBoundsM129959b.m129957d()), FlexibleTypesKt.m129515d(approximationBoundsM129959b2.m129957d())), type));
        }
        TypeConstructor typeConstructorMo128792M0 = type.mo128792M0();
        if (CapturedTypeConstructorKt.m128805f(type)) {
            Intrinsics.m123813h(typeConstructorMo128792M0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            TypeProjection projection = ((CapturedTypeConstructor) typeConstructorMo128792M0).getProjection();
            KotlinType type2 = projection.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            KotlinType kotlinTypeM129960c = m129960c(type2, type);
            int i14 = WhenMappings.f164062a[projection.mo129576c().ordinal()];
            if (i14 == 2) {
                return new ApproximationBounds<>(kotlinTypeM129960c, TypeUtilsKt.m129941n(type).m124556I());
            }
            if (i14 == 3) {
                SimpleType simpleTypeM124555H = TypeUtilsKt.m129941n(type).m124555H();
                Intrinsics.checkNotNullExpressionValue(simpleTypeM124555H, "getNothingType(...)");
                return new ApproximationBounds<>(m129960c(simpleTypeM124555H, type), kotlinTypeM129960c);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
        }
        if (type.mo128790K0().isEmpty() || type.mo128790K0().size() != typeConstructorMo128792M0.getParameters().size()) {
            return new ApproximationBounds<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<TypeProjection> listMo128790K0 = type.mo128790K0();
        List<TypeParameterDescriptor> parameters = typeConstructorMo128792M0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        for (Pair pair : CollectionsKt.m123299B1(listMo128790K0, parameters)) {
            TypeProjection typeProjection = (TypeProjection) pair.m122967a();
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) pair.m122968b();
            Intrinsics.m123812g(typeParameterDescriptor);
            C70032b c70032bM129966i = m129966i(typeProjection, typeParameterDescriptor);
            if (typeProjection.mo129575b()) {
                arrayList.add(c70032bM129966i);
                arrayList2.add(c70032bM129966i);
            } else {
                ApproximationBounds<C70032b> approximationBoundsM129963f = m129963f(c70032bM129966i);
                C70032b c70032bM129954a = approximationBoundsM129963f.m129954a();
                C70032b c70032bM129955b = approximationBoundsM129963f.m129955b();
                arrayList.add(c70032bM129954a);
                arrayList2.add(c70032bM129955b);
            }
        }
        boolean z14 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((C70032b) it.next()).m218530d()) {
                    z14 = true;
                    break;
                }
            }
        }
        if (z14) {
            objM129964g = TypeUtilsKt.m129941n(type).m124555H();
            Intrinsics.checkNotNullExpressionValue(objM129964g, "getNothingType(...)");
        } else {
            objM129964g = m129964g(type, arrayList);
        }
        return new ApproximationBounds<>(objM129964g, m129964g(type, arrayList2));
    }

    /* renamed from: c */
    public static final KotlinType m129960c(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinType kotlinTypeM129715q = TypeUtils.m129715q(kotlinType, kotlinType2.mo126119N0());
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129715q, "makeNullableIfNeeded(...)");
        return kotlinTypeM129715q;
    }

    /* renamed from: d */
    public static final TypeProjection m129961d(TypeProjection typeProjection, boolean z14) {
        if (typeProjection == null) {
            return null;
        }
        if (!typeProjection.mo129575b()) {
            KotlinType type = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (TypeUtils.m129701c(type, C70031a.f280354d)) {
                Variance varianceMo129576c = typeProjection.mo129576c();
                Intrinsics.checkNotNullExpressionValue(varianceMo129576c, "getProjectionKind(...)");
                return varianceMo129576c == Variance.f163861j ? new TypeProjectionImpl(varianceMo129576c, m129959b(type).m129957d()) : z14 ? new TypeProjectionImpl(varianceMo129576c, m129959b(type).m129956c()) : m129965h(typeProjection);
            }
        }
        return typeProjection;
    }

    /* renamed from: e */
    public static final Boolean m129962e(UnwrappedType unwrappedType) {
        Intrinsics.m123812g(unwrappedType);
        return Boolean.valueOf(CapturedTypeConstructorKt.m128805f(unwrappedType));
    }

    /* renamed from: f */
    public static final ApproximationBounds<C70032b> m129963f(C70032b c70032b) {
        ApproximationBounds<KotlinType> approximationBoundsM129959b = m129959b(c70032b.m218527a());
        KotlinType kotlinTypeM129954a = approximationBoundsM129959b.m129954a();
        KotlinType kotlinTypeM129955b = approximationBoundsM129959b.m129955b();
        ApproximationBounds<KotlinType> approximationBoundsM129959b2 = m129959b(c70032b.m218528b());
        return new ApproximationBounds<>(new C70032b(c70032b.m218529c(), kotlinTypeM129955b, approximationBoundsM129959b2.m129954a()), new C70032b(c70032b.m218529c(), kotlinTypeM129954a, approximationBoundsM129959b2.m129955b()));
    }

    /* renamed from: g */
    public static final KotlinType m129964g(KotlinType kotlinType, List<C70032b> list) {
        kotlinType.mo128790K0().size();
        list.size();
        List<C70032b> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m129967j((C70032b) it.next()));
        }
        return TypeSubstitutionKt.m129673e(kotlinType, arrayList, null, null, 6, null);
    }

    /* renamed from: h */
    public static final TypeProjection m129965h(TypeProjection typeProjection) {
        TypeSubstitutor typeSubstitutorM129681g = TypeSubstitutor.m129681g(new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
            /* renamed from: k */
            public TypeProjection mo129582k(TypeConstructor key) {
                Intrinsics.checkNotNullParameter(key, "key");
                CapturedTypeConstructor capturedTypeConstructor = key instanceof CapturedTypeConstructor ? (CapturedTypeConstructor) key : null;
                if (capturedTypeConstructor == null) {
                    return null;
                }
                return capturedTypeConstructor.getProjection().mo129575b() ? new TypeProjectionImpl(Variance.f163861j, capturedTypeConstructor.getProjection().getType()) : capturedTypeConstructor.getProjection();
            }
        });
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorM129681g, "create(...)");
        return typeSubstitutorM129681g.m129694t(typeProjection);
    }

    /* renamed from: i */
    public static final C70032b m129966i(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        int i14 = WhenMappings.f164062a[TypeSubstitutor.m129677c(typeParameterDescriptor.mo124973k(), typeProjection).ordinal()];
        if (i14 == 1) {
            KotlinType type = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            KotlinType type2 = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            return new C70032b(typeParameterDescriptor, type, type2);
        }
        if (i14 == 2) {
            KotlinType type3 = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
            SimpleType simpleTypeM124556I = DescriptorUtilsKt.m128883m(typeParameterDescriptor).m124556I();
            Intrinsics.checkNotNullExpressionValue(simpleTypeM124556I, "getNullableAnyType(...)");
            return new C70032b(typeParameterDescriptor, type3, simpleTypeM124556I);
        }
        if (i14 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        SimpleType simpleTypeM124555H = DescriptorUtilsKt.m128883m(typeParameterDescriptor).m124555H();
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124555H, "getNothingType(...)");
        KotlinType type4 = typeProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
        return new C70032b(typeParameterDescriptor, simpleTypeM124555H, type4);
    }

    /* renamed from: j */
    public static final TypeProjection m129967j(C70032b c70032b) {
        c70032b.m218530d();
        if (!Intrinsics.m123810e(c70032b.m218527a(), c70032b.m218528b())) {
            Variance varianceMo124973k = c70032b.m218529c().mo124973k();
            Variance variance = Variance.f163860i;
            if (varianceMo124973k != variance) {
                return (!KotlinBuiltIns.m124535n0(c70032b.m218527a()) || c70032b.m218529c().mo124973k() == variance) ? KotlinBuiltIns.m124537p0(c70032b.m218528b()) ? new TypeProjectionImpl(m129968k(c70032b, variance), c70032b.m218527a()) : new TypeProjectionImpl(m129968k(c70032b, Variance.f163861j), c70032b.m218528b()) : new TypeProjectionImpl(m129968k(c70032b, Variance.f163861j), c70032b.m218528b());
            }
        }
        return new TypeProjectionImpl(c70032b.m218527a());
    }

    /* renamed from: k */
    public static final Variance m129968k(C70032b c70032b, Variance variance) {
        return variance == c70032b.m218529c().mo124973k() ? Variance.f163859h : variance;
    }
}
