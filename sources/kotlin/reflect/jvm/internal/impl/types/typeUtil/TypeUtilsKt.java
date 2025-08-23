package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import org.jetbrains.annotations.NotNull;
import rv3.C66085a;
import rv3.C66086b;
import rv3.C66087c;

/* compiled from: TypeUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeUtilsKt {
    @NotNull
    /* renamed from: A */
    public static final KotlinType m129922A(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        KotlinType kotlinTypeM129712n = TypeUtils.m129712n(kotlinType);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129712n, "makeNotNullable(...)");
        return kotlinTypeM129712n;
    }

    @NotNull
    /* renamed from: B */
    public static final KotlinType m129923B(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        KotlinType kotlinTypeM129713o = TypeUtils.m129713o(kotlinType);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129713o, "makeNullable(...)");
        return kotlinTypeM129713o;
    }

    @NotNull
    /* renamed from: C */
    public static final KotlinType m129924C(@NotNull KotlinType kotlinType, @NotNull Annotations newAnnotations) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return (kotlinType.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? kotlinType : kotlinType.mo129532P0().mo126067S0(TypeAttributesKt.m129619a(kotlinType.mo128791L0(), newAnnotations));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [kotlin.reflect.jvm.internal.impl.types.UnwrappedType] */
    @NotNull
    /* renamed from: D */
    public static final KotlinType m129925D(@NotNull KotlinType kotlinType) {
        SimpleType simpleTypeM129674f;
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo129532P0;
            SimpleType simpleTypeM129505U0 = flexibleType.m129505U0();
            if (!simpleTypeM129505U0.mo128792M0().getParameters().isEmpty() && simpleTypeM129505U0.mo128792M0().mo124677c() != null) {
                List<TypeParameterDescriptor> parameters = simpleTypeM129505U0.mo128792M0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                List<TypeParameterDescriptor> list = parameters;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new StarProjectionImpl((TypeParameterDescriptor) it.next()));
                }
                simpleTypeM129505U0 = TypeSubstitutionKt.m129674f(simpleTypeM129505U0, arrayList, null, 2, null);
            }
            SimpleType simpleTypeM129506V0 = flexibleType.m129506V0();
            if (!simpleTypeM129506V0.mo128792M0().getParameters().isEmpty() && simpleTypeM129506V0.mo128792M0().mo124677c() != null) {
                List<TypeParameterDescriptor> parameters2 = simpleTypeM129506V0.mo128792M0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                List<TypeParameterDescriptor> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(new StarProjectionImpl((TypeParameterDescriptor) it4.next()));
                }
                simpleTypeM129506V0 = TypeSubstitutionKt.m129674f(simpleTypeM129506V0, arrayList2, null, 2, null);
            }
            simpleTypeM129674f = KotlinTypeFactory.m129536e(simpleTypeM129505U0, simpleTypeM129506V0);
        } else {
            if (!(unwrappedTypeMo129532P0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType simpleType = (SimpleType) unwrappedTypeMo129532P0;
            boolean zIsEmpty = simpleType.mo128792M0().getParameters().isEmpty();
            simpleTypeM129674f = simpleType;
            if (!zIsEmpty) {
                ClassifierDescriptor classifierDescriptorMo124677c = simpleType.mo128792M0().mo124677c();
                simpleTypeM129674f = simpleType;
                if (classifierDescriptorMo124677c != null) {
                    List<TypeParameterDescriptor> parameters3 = simpleType.mo128792M0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                    List<TypeParameterDescriptor> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(new StarProjectionImpl((TypeParameterDescriptor) it5.next()));
                    }
                    simpleTypeM129674f = TypeSubstitutionKt.m129674f(simpleType, arrayList3, null, 2, null);
                }
            }
        }
        return TypeWithEnhancementKt.m129725b(simpleTypeM129674f, unwrappedTypeMo129532P0);
    }

    /* renamed from: E */
    public static final boolean m129926E(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return m129932e(kotlinType, C66087c.f265400d);
    }

    /* renamed from: F */
    public static final boolean m129927F(UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ClassifierDescriptor classifierDescriptorMo124677c = it.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c != null) {
            return (classifierDescriptorMo124677c instanceof TypeAliasDescriptor) || (classifierDescriptorMo124677c instanceof TypeParameterDescriptor);
        }
        return false;
    }

    @NotNull
    /* renamed from: d */
    public static final TypeProjection m129931d(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return new TypeProjectionImpl(kotlinType);
    }

    /* renamed from: e */
    public static final boolean m129932e(@NotNull KotlinType kotlinType, @NotNull Function1<? super UnwrappedType, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return TypeUtils.m129701c(kotlinType, predicate);
    }

    /* renamed from: f */
    public static final boolean m129933f(KotlinType kotlinType, TypeConstructor typeConstructor, Set<? extends TypeParameterDescriptor> set) {
        boolean zM129933f;
        if (Intrinsics.m123810e(kotlinType.mo128792M0(), typeConstructor)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo124677c instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo124677c : null;
        List<TypeParameterDescriptor> listMo124670u = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo124670u() : null;
        Iterable<IndexedValue> iterableA1 = CollectionsKt.m123297A1(kotlinType.mo128790K0());
        if ((iterableA1 instanceof Collection) && ((Collection) iterableA1).isEmpty()) {
            return false;
        }
        for (IndexedValue indexedValue : iterableA1) {
            int index = indexedValue.getIndex();
            TypeProjection typeProjection = (TypeProjection) indexedValue.m123383b();
            TypeParameterDescriptor typeParameterDescriptor = listMo124670u != null ? (TypeParameterDescriptor) CollectionsKt.m123365x0(listMo124670u, index) : null;
            if ((typeParameterDescriptor == null || set == null || !set.contains(typeParameterDescriptor)) && !typeProjection.mo129575b()) {
                KotlinType type = typeProjection.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                zM129933f = m129933f(type, typeConstructor, set);
            } else {
                zM129933f = false;
            }
            if (zM129933f) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final boolean m129934g(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return m129932e(kotlinType, C66086b.f265399d);
    }

    /* renamed from: h */
    public static final boolean m129935h(UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ClassifierDescriptor classifierDescriptorMo124677c = it.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c != null) {
            return m129951x(classifierDescriptorMo124677c);
        }
        return false;
    }

    /* renamed from: i */
    public static final boolean m129936i(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return TypeUtils.m129701c(kotlinType, C66085a.f265398d);
    }

    /* renamed from: j */
    public static final Boolean m129937j(UnwrappedType unwrappedType) {
        return Boolean.valueOf(TypeUtils.m129711m(unwrappedType));
    }

    @NotNull
    /* renamed from: k */
    public static final TypeProjection m129938k(@NotNull KotlinType type, @NotNull Variance projectionKind, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectionKind, "projectionKind");
        if ((typeParameterDescriptor != null ? typeParameterDescriptor.mo124973k() : null) == projectionKind) {
            projectionKind = Variance.f163859h;
        }
        return new TypeProjectionImpl(projectionKind, type);
    }

    @NotNull
    /* renamed from: l */
    public static final Set<TypeParameterDescriptor> m129939l(@NotNull KotlinType kotlinType, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m129940m(kotlinType, kotlinType, linkedHashSet, set);
        return linkedHashSet;
    }

    /* renamed from: m */
    public static final void m129940m(KotlinType kotlinType, KotlinType kotlinType2, Set<TypeParameterDescriptor> set, Set<? extends TypeParameterDescriptor> set2) {
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c instanceof TypeParameterDescriptor) {
            if (!Intrinsics.m123810e(kotlinType.mo128792M0(), kotlinType2.mo128792M0())) {
                set.add(classifierDescriptorMo124677c);
                return;
            }
            for (KotlinType kotlinType3 : ((TypeParameterDescriptor) classifierDescriptorMo124677c).getUpperBounds()) {
                Intrinsics.m123812g(kotlinType3);
                m129940m(kotlinType3, kotlinType2, set, set2);
            }
            return;
        }
        ClassifierDescriptor classifierDescriptorMo124677c2 = kotlinType.mo128792M0().mo124677c();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo124677c2 instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo124677c2 : null;
        List<TypeParameterDescriptor> listMo124670u = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo124670u() : null;
        int i14 = 0;
        for (TypeProjection typeProjection : kotlinType.mo128790K0()) {
            int i15 = i14 + 1;
            TypeParameterDescriptor typeParameterDescriptor = listMo124670u != null ? (TypeParameterDescriptor) CollectionsKt.m123365x0(listMo124670u, i14) : null;
            if ((typeParameterDescriptor == null || set2 == null || !set2.contains(typeParameterDescriptor)) && !typeProjection.mo129575b() && !CollectionsKt.m123339k0(set, typeProjection.getType().mo128792M0().mo124677c()) && !Intrinsics.m123810e(typeProjection.getType().mo128792M0(), kotlinType2.mo128792M0())) {
                KotlinType type = typeProjection.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                m129940m(type, kotlinType2, set, set2);
            }
            i14 = i15;
        }
    }

    @NotNull
    /* renamed from: n */
    public static final KotlinBuiltIns m129941n(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        KotlinBuiltIns kotlinBuiltInsMo125054q = kotlinType.mo128792M0().mo125054q();
        Intrinsics.checkNotNullExpressionValue(kotlinBuiltInsMo125054q, "getBuiltIns(...)");
        return kotlinBuiltInsMo125054q;
    }

    @NotNull
    /* renamed from: o */
    public static final KotlinType m129942o(@NotNull TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics.checkNotNullParameter(typeParameterDescriptor, "<this>");
        List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<KotlinType> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ClassifierDescriptor classifierDescriptorMo124677c = ((KotlinType) next).mo128792M0().mo124677c();
            ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
            if (classDescriptor != null && classDescriptor.mo124659h() != ClassKind.f160971f && classDescriptor.mo124659h() != ClassKind.f160974i) {
                obj = next;
                break;
            }
        }
        KotlinType kotlinType = (KotlinType) obj;
        if (kotlinType != null) {
            return kotlinType;
        }
        List<KotlinType> upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds3, "getUpperBounds(...)");
        Object objV0 = CollectionsKt.m123361v0(upperBounds3);
        Intrinsics.checkNotNullExpressionValue(objV0, "first(...)");
        return (KotlinType) objV0;
    }

    @JvmOverloads
    /* renamed from: p */
    public static final boolean m129943p(@NotNull TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return m129945r(typeParameter, null, null, 6, null);
    }

    @JvmOverloads
    /* renamed from: q */
    public static final boolean m129944q(@NotNull TypeParameterDescriptor typeParameter, TypeConstructor typeConstructor, Set<? extends TypeParameterDescriptor> set) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        List<KotlinType> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<KotlinType> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (KotlinType kotlinType : list) {
            Intrinsics.m123812g(kotlinType);
            if (m129933f(kotlinType, typeParameter.mo124825t().mo128792M0(), set) && (typeConstructor == null || Intrinsics.m123810e(kotlinType.mo128792M0(), typeConstructor))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public static /* synthetic */ boolean m129945r(TypeParameterDescriptor typeParameterDescriptor, TypeConstructor typeConstructor, Set set, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            typeConstructor = null;
        }
        if ((i14 & 4) != 0) {
            set = null;
        }
        return m129944q(typeParameterDescriptor, typeConstructor, set);
    }

    /* renamed from: s */
    public static final boolean m129946s(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return KotlinBuiltIns.m124527f0(kotlinType);
    }

    /* renamed from: t */
    public static final boolean m129947t(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return KotlinBuiltIns.m124535n0(kotlinType);
    }

    /* renamed from: u */
    public static final boolean m129948u(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        if (kotlinType instanceof AbstractStubType) {
            return true;
        }
        return (kotlinType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) kotlinType).m129484Y0() instanceof AbstractStubType);
    }

    /* renamed from: v */
    public static final boolean m129949v(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        if (kotlinType instanceof StubTypeForBuilderInference) {
            return true;
        }
        return (kotlinType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) kotlinType).m129484Y0() instanceof StubTypeForBuilderInference);
    }

    /* renamed from: w */
    public static final boolean m129950w(@NotNull KotlinType kotlinType, @NotNull KotlinType superType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return KotlinTypeChecker.f163875a.mo129808d(kotlinType, superType);
    }

    /* renamed from: x */
    public static final boolean m129951x(@NotNull ClassifierDescriptor classifierDescriptor) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "<this>");
        return (classifierDescriptor instanceof TypeParameterDescriptor) && (((TypeParameterDescriptor) classifierDescriptor).mo124658b() instanceof TypeAliasDescriptor);
    }

    /* renamed from: y */
    public static final boolean m129952y(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return TypeUtils.m129711m(kotlinType);
    }

    /* renamed from: z */
    public static final boolean m129953z(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (type instanceof ErrorType) && ((ErrorType) type).m129889W0().m129896i();
    }
}
