package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAliasExpander.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeAliasExpander {

    /* renamed from: c */
    @NotNull
    public static final Companion f163794c = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final TypeAliasExpander f163795d = new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.f163803a, false);

    /* renamed from: a */
    @NotNull
    public final TypeAliasExpansionReportStrategy f163796a;

    /* renamed from: b */
    public final boolean f163797b;

    /* compiled from: TypeAliasExpander.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final void m129597b(int i14, TypeAliasDescriptor typeAliasDescriptor) {
            if (i14 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAliasDescriptor.getName());
        }

        private Companion() {
        }
    }

    public TypeAliasExpander(@NotNull TypeAliasExpansionReportStrategy reportStrategy, boolean z14) {
        Intrinsics.checkNotNullParameter(reportStrategy, "reportStrategy");
        this.f163796a = reportStrategy;
        this.f163797b = z14;
    }

    /* renamed from: a */
    public final void m129583a(Annotations annotations, Annotations annotations2) {
        HashSet hashSet = new HashSet();
        Iterator<AnnotationDescriptor> it = annotations.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().mo30115e());
        }
        for (AnnotationDescriptor annotationDescriptor : annotations2) {
            if (hashSet.contains(annotationDescriptor.mo30115e())) {
                this.f163796a.mo129605c(annotationDescriptor);
            }
        }
    }

    /* renamed from: b */
    public final void m129584b(KotlinType kotlinType, KotlinType kotlinType2) {
        TypeSubstitutor typeSubstitutorM129680f = TypeSubstitutor.m129680f(kotlinType2);
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorM129680f, "create(...)");
        int i14 = 0;
        for (Object obj : kotlinType2.mo128790K0()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            if (!typeProjection.mo129575b()) {
                KotlinType type = typeProjection.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (!TypeUtilsKt.m129934g(type)) {
                    TypeProjection typeProjection2 = kotlinType.mo128790K0().get(i14);
                    TypeParameterDescriptor typeParameterDescriptor = kotlinType.mo128792M0().getParameters().get(i14);
                    if (this.f163797b) {
                        TypeAliasExpansionReportStrategy typeAliasExpansionReportStrategy = this.f163796a;
                        KotlinType type2 = typeProjection2.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                        KotlinType type3 = typeProjection.getType();
                        Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                        Intrinsics.m123812g(typeParameterDescriptor);
                        typeAliasExpansionReportStrategy.mo129603a(typeSubstitutorM129680f, type2, type3, typeParameterDescriptor);
                    }
                }
            }
            i14 = i15;
        }
    }

    /* renamed from: c */
    public final DynamicType m129585c(DynamicType dynamicType, TypeAttributes typeAttributes) {
        return dynamicType.mo126067S0(m129590h(dynamicType, typeAttributes));
    }

    /* renamed from: d */
    public final SimpleType m129586d(SimpleType simpleType, TypeAttributes typeAttributes) {
        return KotlinTypeKt.m129553a(simpleType) ? simpleType : TypeSubstitutionKt.m129674f(simpleType, null, m129590h(simpleType, typeAttributes), 1, null);
    }

    /* renamed from: e */
    public final SimpleType m129587e(SimpleType simpleType, KotlinType kotlinType) {
        SimpleType simpleTypeM129716r = TypeUtils.m129716r(simpleType, kotlinType.mo126119N0());
        Intrinsics.checkNotNullExpressionValue(simpleTypeM129716r, "makeNullableIfNeeded(...)");
        return simpleTypeM129716r;
    }

    /* renamed from: f */
    public final SimpleType m129588f(SimpleType simpleType, KotlinType kotlinType) {
        return m129586d(m129587e(simpleType, kotlinType), kotlinType.mo128791L0());
    }

    /* renamed from: g */
    public final SimpleType m129589g(TypeAliasExpansion typeAliasExpansion, TypeAttributes typeAttributes, boolean z14) {
        TypeConstructor typeConstructorMo124665o = typeAliasExpansion.m129599b().mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        return KotlinTypeFactory.m129545o(typeAttributes, typeConstructorMo124665o, typeAliasExpansion.m129598a(), z14, MemberScope.Empty.f163428b);
    }

    /* renamed from: h */
    public final TypeAttributes m129590h(KotlinType kotlinType, TypeAttributes typeAttributes) {
        return KotlinTypeKt.m129553a(kotlinType) ? kotlinType.mo128791L0() : typeAttributes.m129610p(kotlinType.mo128791L0());
    }

    @NotNull
    /* renamed from: i */
    public final SimpleType m129591i(@NotNull TypeAliasExpansion typeAliasExpansion, @NotNull TypeAttributes attributes) {
        Intrinsics.checkNotNullParameter(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return m129593k(typeAliasExpansion, attributes, false, 0, true);
    }

    /* renamed from: j */
    public final TypeProjection m129592j(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, int i14) {
        UnwrappedType unwrappedTypeMo129532P0 = typeProjection.getType().mo129532P0();
        if (!DynamicTypesKt.m129501a(unwrappedTypeMo129532P0)) {
            SimpleType simpleTypeM129669a = TypeSubstitutionKt.m129669a(unwrappedTypeMo129532P0);
            if (!KotlinTypeKt.m129553a(simpleTypeM129669a) && TypeUtilsKt.m129926E(simpleTypeM129669a)) {
                TypeConstructor typeConstructorMo128792M0 = simpleTypeM129669a.mo128792M0();
                ClassifierDescriptor classifierDescriptorMo124677c = typeConstructorMo128792M0.mo124677c();
                typeConstructorMo128792M0.getParameters().size();
                simpleTypeM129669a.mo128790K0().size();
                if (!(classifierDescriptorMo124677c instanceof TypeParameterDescriptor)) {
                    if (!(classifierDescriptorMo124677c instanceof TypeAliasDescriptor)) {
                        SimpleType simpleTypeM129595m = m129595m(simpleTypeM129669a, typeAliasExpansion, i14);
                        m129584b(simpleTypeM129669a, simpleTypeM129595m);
                        return new TypeProjectionImpl(typeProjection.mo129576c(), simpleTypeM129595m);
                    }
                    TypeAliasDescriptor typeAliasDescriptor = (TypeAliasDescriptor) classifierDescriptorMo124677c;
                    if (typeAliasExpansion.m129601d(typeAliasDescriptor)) {
                        this.f163796a.mo129604b(typeAliasDescriptor);
                        return new TypeProjectionImpl(Variance.f163859h, ErrorUtils.m129899d(ErrorTypeKind.f164028v, typeAliasDescriptor.getName().toString()));
                    }
                    List<TypeProjection> listMo128790K0 = simpleTypeM129669a.mo128790K0();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo128790K0, 10));
                    int i15 = 0;
                    for (Object obj : listMo128790K0) {
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            C41063f.m123537x();
                        }
                        arrayList.add(m129594l((TypeProjection) obj, typeAliasExpansion, typeConstructorMo128792M0.getParameters().get(i15), i14 + 1));
                        i15 = i16;
                    }
                    SimpleType simpleTypeM129593k = m129593k(TypeAliasExpansion.f163798e.m129602a(typeAliasExpansion, typeAliasDescriptor, arrayList), simpleTypeM129669a.mo128791L0(), simpleTypeM129669a.mo126119N0(), i14 + 1, false);
                    SimpleType simpleTypeM129595m2 = m129595m(simpleTypeM129669a, typeAliasExpansion, i14);
                    if (!DynamicTypesKt.m129501a(simpleTypeM129593k)) {
                        simpleTypeM129593k = SpecialTypesKt.m129572j(simpleTypeM129593k, simpleTypeM129595m2);
                    }
                    return new TypeProjectionImpl(typeProjection.mo129576c(), simpleTypeM129593k);
                }
            }
        }
        return typeProjection;
    }

    /* renamed from: k */
    public final SimpleType m129593k(TypeAliasExpansion typeAliasExpansion, TypeAttributes typeAttributes, boolean z14, int i14, boolean z15) {
        TypeProjection typeProjectionM129594l = m129594l(new TypeProjectionImpl(Variance.f163859h, typeAliasExpansion.m129599b().mo124968B0()), typeAliasExpansion, null, i14);
        KotlinType type = typeProjectionM129594l.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        SimpleType simpleTypeM129669a = TypeSubstitutionKt.m129669a(type);
        if (KotlinTypeKt.m129553a(simpleTypeM129669a)) {
            return simpleTypeM129669a;
        }
        typeProjectionM129594l.mo129576c();
        m129583a(simpleTypeM129669a.getAnnotations(), AnnotationsTypeAttributeKt.m129478a(typeAttributes));
        SimpleType simpleTypeM129716r = TypeUtils.m129716r(m129586d(simpleTypeM129669a, typeAttributes), z14);
        Intrinsics.checkNotNullExpressionValue(simpleTypeM129716r, "let(...)");
        return z15 ? SpecialTypesKt.m129572j(simpleTypeM129716r, m129589g(typeAliasExpansion, typeAttributes, z14)) : simpleTypeM129716r;
    }

    /* renamed from: l */
    public final TypeProjection m129594l(TypeProjection typeProjection, TypeAliasExpansion typeAliasExpansion, TypeParameterDescriptor typeParameterDescriptor, int i14) {
        Variance varianceMo124973k;
        Variance variance;
        Variance variance2;
        f163794c.m129597b(i14, typeAliasExpansion.m129599b());
        if (typeProjection.mo129575b()) {
            Intrinsics.m123812g(typeParameterDescriptor);
            TypeProjection typeProjectionM129717s = TypeUtils.m129717s(typeParameterDescriptor);
            Intrinsics.checkNotNullExpressionValue(typeProjectionM129717s, "makeStarProjection(...)");
            return typeProjectionM129717s;
        }
        KotlinType type = typeProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        TypeProjection typeProjectionM129600c = typeAliasExpansion.m129600c(type.mo128792M0());
        if (typeProjectionM129600c == null) {
            return m129592j(typeProjection, typeAliasExpansion, i14);
        }
        if (typeProjectionM129600c.mo129575b()) {
            Intrinsics.m123812g(typeParameterDescriptor);
            TypeProjection typeProjectionM129717s2 = TypeUtils.m129717s(typeParameterDescriptor);
            Intrinsics.checkNotNullExpressionValue(typeProjectionM129717s2, "makeStarProjection(...)");
            return typeProjectionM129717s2;
        }
        UnwrappedType unwrappedTypeMo129532P0 = typeProjectionM129600c.getType().mo129532P0();
        Variance varianceMo129576c = typeProjectionM129600c.mo129576c();
        Intrinsics.checkNotNullExpressionValue(varianceMo129576c, "getProjectionKind(...)");
        Variance varianceMo129576c2 = typeProjection.mo129576c();
        Intrinsics.checkNotNullExpressionValue(varianceMo129576c2, "getProjectionKind(...)");
        if (varianceMo129576c2 != varianceMo129576c && varianceMo129576c2 != (variance2 = Variance.f163859h)) {
            if (varianceMo129576c == variance2) {
                varianceMo129576c = varianceMo129576c2;
            } else {
                this.f163796a.mo129606d(typeAliasExpansion.m129599b(), typeParameterDescriptor, unwrappedTypeMo129532P0);
            }
        }
        if (typeParameterDescriptor == null || (varianceMo124973k = typeParameterDescriptor.mo124973k()) == null) {
            varianceMo124973k = Variance.f163859h;
        }
        if (varianceMo124973k != varianceMo129576c && varianceMo124973k != (variance = Variance.f163859h)) {
            if (varianceMo129576c == variance) {
                varianceMo129576c = variance;
            } else {
                this.f163796a.mo129606d(typeAliasExpansion.m129599b(), typeParameterDescriptor, unwrappedTypeMo129532P0);
            }
        }
        m129583a(type.getAnnotations(), unwrappedTypeMo129532P0.getAnnotations());
        return new TypeProjectionImpl(varianceMo129576c, unwrappedTypeMo129532P0 instanceof DynamicType ? m129585c((DynamicType) unwrappedTypeMo129532P0, type.mo128791L0()) : m129588f(TypeSubstitutionKt.m129669a(unwrappedTypeMo129532P0), type));
    }

    /* renamed from: m */
    public final SimpleType m129595m(SimpleType simpleType, TypeAliasExpansion typeAliasExpansion, int i14) {
        TypeConstructor typeConstructorMo128792M0 = simpleType.mo128792M0();
        List<TypeProjection> listMo128790K0 = simpleType.mo128790K0();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo128790K0, 10));
        int i15 = 0;
        for (Object obj : listMo128790K0) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            TypeProjection typeProjection = (TypeProjection) obj;
            TypeProjection typeProjectionM129594l = m129594l(typeProjection, typeAliasExpansion, typeConstructorMo128792M0.getParameters().get(i15), i14 + 1);
            if (!typeProjectionM129594l.mo129575b()) {
                typeProjectionM129594l = new TypeProjectionImpl(typeProjectionM129594l.mo129576c(), TypeUtils.m129715q(typeProjectionM129594l.getType(), typeProjection.getType().mo126119N0()));
            }
            arrayList.add(typeProjectionM129594l);
            i15 = i16;
        }
        return TypeSubstitutionKt.m129674f(simpleType, arrayList, null, 2, null);
    }
}
