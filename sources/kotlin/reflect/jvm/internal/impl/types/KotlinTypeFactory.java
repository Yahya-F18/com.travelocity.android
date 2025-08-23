package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptorKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;
import ov3.C58431n;
import ov3.C58432o;
import ov3.C58436s;

/* compiled from: KotlinTypeFactory.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KotlinTypeFactory {

    /* renamed from: a */
    @NotNull
    public static final KotlinTypeFactory f163778a = new KotlinTypeFactory();

    /* renamed from: b */
    @NotNull
    public static final Function1<KotlinTypeRefiner, SimpleType> f163779b = C41320a.f163780d;

    /* compiled from: KotlinTypeFactory.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$a */
    public static final class C41320a implements Function1 {

        /* renamed from: d */
        public static final C41320a f163780d = new C41320a();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "<unused var>");
            return null;
        }
    }

    /* compiled from: KotlinTypeFactory.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory$b */
    public static final class C41321b {

        /* renamed from: a */
        public final SimpleType f163781a;

        /* renamed from: b */
        public final TypeConstructor f163782b;

        public C41321b(SimpleType simpleType, TypeConstructor typeConstructor) {
            this.f163781a = simpleType;
            this.f163782b = typeConstructor;
        }

        /* renamed from: a */
        public final SimpleType m129551a() {
            return this.f163781a;
        }

        /* renamed from: b */
        public final TypeConstructor m129552b() {
            return this.f163782b;
        }
    }

    private KotlinTypeFactory() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final SimpleType m129535c(@NotNull TypeAliasDescriptor typeAliasDescriptor, @NotNull List<? extends TypeProjection> arguments) {
        Intrinsics.checkNotNullParameter(typeAliasDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.f163803a, false).m129591i(TypeAliasExpansion.f163798e.m129602a(null, typeAliasDescriptor, arguments), TypeAttributes.f163804e.m129618j());
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final UnwrappedType m129536e(@NotNull SimpleType lowerBound, @NotNull SimpleType upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        return Intrinsics.m123810e(lowerBound, upperBound) ? lowerBound : new FlexibleTypeImpl(lowerBound, upperBound);
    }

    @JvmStatic
    @NotNull
    /* renamed from: f */
    public static final SimpleType m129537f(@NotNull TypeAttributes attributes, @NotNull IntegerLiteralTypeConstructor constructor, boolean z14) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        return m129545o(attributes, constructor, C41063f.m123527n(), z14, ErrorUtils.m129897a(ErrorScopeKind.f163930f, true, "unknown integer literal type"));
    }

    @JvmStatic
    @NotNull
    /* renamed from: h */
    public static final SimpleType m129538h(@NotNull TypeAttributes attributes, @NotNull ClassDescriptor descriptor, @NotNull List<? extends TypeProjection> arguments) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        TypeConstructor typeConstructorMo124665o = descriptor.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        return m129543m(attributes, typeConstructorMo124665o, arguments, false, null, 16, null);
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final SimpleType m129539i(@NotNull SimpleType baseType, @NotNull TypeAttributes annotations, @NotNull TypeConstructor constructor, @NotNull List<? extends TypeProjection> arguments, boolean z14) {
        Intrinsics.checkNotNullParameter(baseType, "baseType");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return m129543m(annotations, constructor, arguments, z14, null, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: j */
    public static final SimpleType m129540j(@NotNull TypeAttributes attributes, @NotNull TypeConstructor constructor, @NotNull List<? extends TypeProjection> arguments, boolean z14) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return m129543m(attributes, constructor, arguments, z14, null, 16, null);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: k */
    public static final SimpleType m129541k(@NotNull TypeAttributes attributes, @NotNull TypeConstructor constructor, @NotNull List<? extends TypeProjection> arguments, boolean z14, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z14 || constructor.mo124677c() == null) {
            return m129546p(attributes, constructor, arguments, z14, f163778a.m129548d(constructor, arguments, kotlinTypeRefiner), new C58431n(constructor, arguments, attributes, z14));
        }
        ClassifierDescriptor classifierDescriptorMo124677c = constructor.mo124677c();
        Intrinsics.m123812g(classifierDescriptorMo124677c);
        SimpleType simpleTypeMo124825t = classifierDescriptorMo124677c.mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        return simpleTypeMo124825t;
    }

    /* renamed from: l */
    public static /* synthetic */ SimpleType m129542l(SimpleType simpleType, TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            typeAttributes = simpleType.mo128791L0();
        }
        if ((i14 & 4) != 0) {
            typeConstructor = simpleType.mo128792M0();
        }
        if ((i14 & 8) != 0) {
            list = simpleType.mo128790K0();
        }
        if ((i14 & 16) != 0) {
            z14 = simpleType.mo126119N0();
        }
        return m129539i(simpleType, typeAttributes, typeConstructor, list, z14);
    }

    /* renamed from: m */
    public static /* synthetic */ SimpleType m129543m(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List list, boolean z14, KotlinTypeRefiner kotlinTypeRefiner, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            kotlinTypeRefiner = null;
        }
        return m129541k(typeAttributes, typeConstructor, list, z14, kotlinTypeRefiner);
    }

    /* renamed from: n */
    public static final SimpleType m129544n(TypeConstructor typeConstructor, List list, TypeAttributes typeAttributes, boolean z14, KotlinTypeRefiner refiner) {
        Intrinsics.checkNotNullParameter(refiner, "refiner");
        C41321b c41321bM129549g = f163778a.m129549g(typeConstructor, refiner, list);
        if (c41321bM129549g == null) {
            return null;
        }
        SimpleType simpleTypeM129551a = c41321bM129549g.m129551a();
        if (simpleTypeM129551a != null) {
            return simpleTypeM129551a;
        }
        TypeConstructor typeConstructorM129552b = c41321bM129549g.m129552b();
        Intrinsics.m123812g(typeConstructorM129552b);
        return m129541k(typeAttributes, typeConstructorM129552b, list, z14, refiner);
    }

    @JvmStatic
    @NotNull
    /* renamed from: o */
    public static final SimpleType m129545o(@NotNull TypeAttributes attributes, @NotNull TypeConstructor constructor, @NotNull List<? extends TypeProjection> arguments, boolean z14, @NotNull MemberScope memberScope) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        C41327a c41327a = new C41327a(constructor, arguments, z14, memberScope, new C58432o(constructor, arguments, attributes, z14, memberScope));
        return attributes.isEmpty() ? c41327a : new C58436s(c41327a, attributes);
    }

    @JvmStatic
    @NotNull
    /* renamed from: p */
    public static final SimpleType m129546p(@NotNull TypeAttributes attributes, @NotNull TypeConstructor constructor, @NotNull List<? extends TypeProjection> arguments, boolean z14, @NotNull MemberScope memberScope, @NotNull Function1<? super KotlinTypeRefiner, ? extends SimpleType> refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        C41327a c41327a = new C41327a(constructor, arguments, z14, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? c41327a : new C58436s(c41327a, attributes);
    }

    /* renamed from: q */
    public static final SimpleType m129547q(TypeConstructor typeConstructor, List list, TypeAttributes typeAttributes, boolean z14, MemberScope memberScope, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        C41321b c41321bM129549g = f163778a.m129549g(typeConstructor, kotlinTypeRefiner, list);
        if (c41321bM129549g == null) {
            return null;
        }
        SimpleType simpleTypeM129551a = c41321bM129549g.m129551a();
        if (simpleTypeM129551a != null) {
            return simpleTypeM129551a;
        }
        TypeConstructor typeConstructorM129552b = c41321bM129549g.m129552b();
        Intrinsics.m123812g(typeConstructorM129552b);
        return m129545o(typeAttributes, typeConstructorM129552b, list, z14, memberScope);
    }

    /* renamed from: d */
    public final MemberScope m129548d(TypeConstructor typeConstructor, List<? extends TypeProjection> list, KotlinTypeRefiner kotlinTypeRefiner) {
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructor.mo124677c();
        if (classifierDescriptorMo124677c instanceof TypeParameterDescriptor) {
            return ((TypeParameterDescriptor) classifierDescriptorMo124677c).mo124825t().mo126073s();
        }
        if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = DescriptorUtilsKt.m128888r(DescriptorUtilsKt.m128889s(classifierDescriptorMo124677c));
            }
            return list.isEmpty() ? ModuleAwareClassDescriptorKt.m125185b((ClassDescriptor) classifierDescriptorMo124677c, kotlinTypeRefiner) : ModuleAwareClassDescriptorKt.m125184a((ClassDescriptor) classifierDescriptorMo124677c, TypeConstructorSubstitution.f163825c.m129648b(typeConstructor, list), kotlinTypeRefiner);
        }
        if (classifierDescriptorMo124677c instanceof TypeAliasDescriptor) {
            return ErrorUtils.m129897a(ErrorScopeKind.f163932h, true, ((TypeAliasDescriptor) classifierDescriptorMo124677c).getName().toString());
        }
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            return ((IntersectionTypeConstructor) typeConstructor).m129525i();
        }
        throw new IllegalStateException("Unsupported classifier: " + classifierDescriptorMo124677c + " for constructor: " + typeConstructor);
    }

    /* renamed from: g */
    public final C41321b m129549g(TypeConstructor typeConstructor, KotlinTypeRefiner kotlinTypeRefiner, List<? extends TypeProjection> list) {
        ClassifierDescriptor classifierDescriptorMo129816f;
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructor.mo124677c();
        if (classifierDescriptorMo124677c == null || (classifierDescriptorMo129816f = kotlinTypeRefiner.mo129816f(classifierDescriptorMo124677c)) == null) {
            return null;
        }
        if (classifierDescriptorMo129816f instanceof TypeAliasDescriptor) {
            return new C41321b(m129535c((TypeAliasDescriptor) classifierDescriptorMo129816f, list), null);
        }
        TypeConstructor typeConstructorMo125051a = classifierDescriptorMo129816f.mo124665o().mo125051a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo125051a, "refine(...)");
        return new C41321b(null, typeConstructorMo125051a);
    }
}
