package kotlin.reflect.jvm.internal.impl.renderer;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import fv3.C28104l;
import fv3.C28105m;
import fv3.C28106n;
import fv3.C28108p;
import fv3.C28109q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorRendererImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions {

    /* renamed from: m */
    @NotNull
    public final DescriptorRendererOptionsImpl f163166m;

    /* renamed from: n */
    @NotNull
    public final Lazy f163167n;

    /* compiled from: DescriptorRendererImpl.kt */
    public final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder> {

        /* compiled from: DescriptorRendererImpl.kt */
        public /* synthetic */ class WhenMappings {

            /* renamed from: a */
            public static final /* synthetic */ int[] f163169a;

            static {
                int[] iArr = new int[PropertyAccessorRenderingPolicy.values().length];
                try {
                    iArr[PropertyAccessorRenderingPolicy.f163258d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.f163259e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PropertyAccessorRenderingPolicy.f163260f.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f163169a = iArr;
            }
        }

        public RenderDeclarationDescriptorVisitor() {
        }

        /* renamed from: A */
        public void m128464A(@NotNull ValueParameterDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128338D2(descriptor, true, builder, true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Unit mo124834a(ClassDescriptor classDescriptor, StringBuilder sb4) throws IOException {
            m128465n(classDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Unit mo124835b(PackageViewDescriptor packageViewDescriptor, StringBuilder sb4) {
            m128470s(packageViewDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: c */
        public /* bridge */ /* synthetic */ Unit mo124051c(PropertyDescriptor propertyDescriptor, StringBuilder sb4) throws IOException {
            m128472u(propertyDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: d */
        public /* bridge */ /* synthetic */ Unit mo124836d(PropertySetterDescriptor propertySetterDescriptor, StringBuilder sb4) throws IOException {
            m128474w(propertySetterDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: e */
        public /* bridge */ /* synthetic */ Unit mo124837e(ValueParameterDescriptor valueParameterDescriptor, StringBuilder sb4) {
            m128464A(valueParameterDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: f */
        public /* bridge */ /* synthetic */ Unit mo124229f(ConstructorDescriptor constructorDescriptor, StringBuilder sb4) throws IOException {
            m128466o(constructorDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: g */
        public /* bridge */ /* synthetic */ Unit mo124838g(ReceiverParameterDescriptor receiverParameterDescriptor, StringBuilder sb4) {
            m128475x(receiverParameterDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Unit mo124839h(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb4) {
            m128477z(typeParameterDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: i */
        public /* bridge */ /* synthetic */ Unit mo124840i(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb4) {
            m128476y(typeAliasDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Unit mo124841j(PropertyGetterDescriptor propertyGetterDescriptor, StringBuilder sb4) throws IOException {
            m128473v(propertyGetterDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: k */
        public /* bridge */ /* synthetic */ Unit mo124842k(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb4) {
            m128469r(packageFragmentDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: l */
        public /* bridge */ /* synthetic */ Unit mo124052l(FunctionDescriptor functionDescriptor, StringBuilder sb4) throws IOException {
            m128467p(functionDescriptor, sb4);
            return Unit.f159932a;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor
        /* renamed from: m */
        public /* bridge */ /* synthetic */ Unit mo124843m(ModuleDescriptor moduleDescriptor, StringBuilder sb4) {
            m128468q(moduleDescriptor, sb4);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public void m128465n(@NotNull ClassDescriptor descriptor, @NotNull StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128340E1(descriptor, builder);
        }

        /* renamed from: o */
        public void m128466o(@NotNull ConstructorDescriptor constructorDescriptor, @NotNull StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(constructorDescriptor, "constructorDescriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128355J1(constructorDescriptor, builder);
        }

        /* renamed from: p */
        public void m128467p(@NotNull FunctionDescriptor descriptor, @NotNull StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128371R1(descriptor, builder);
        }

        /* renamed from: q */
        public void m128468q(@NotNull ModuleDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128393b2(descriptor, builder, true);
        }

        /* renamed from: r */
        public void m128469r(@NotNull PackageFragmentDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128405f2(descriptor, builder);
        }

        /* renamed from: s */
        public void m128470s(@NotNull PackageViewDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128411h2(descriptor, builder);
        }

        /* renamed from: t */
        public final void m128471t(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb4, String str) throws IOException {
            int i14 = WhenMappings.f163169a[DescriptorRendererImpl.this.m128370R0().ordinal()];
            if (i14 != 1) {
                if (i14 == 2) {
                    m128467p(propertyAccessorDescriptor, sb4);
                    return;
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
            }
            DescriptorRendererImpl.this.m128459y1(propertyAccessorDescriptor, sb4);
            sb4.append(str + " for ");
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            PropertyDescriptor propertyDescriptorMo124952j0 = propertyAccessorDescriptor.mo124952j0();
            Intrinsics.checkNotNullExpressionValue(propertyDescriptorMo124952j0, "getCorrespondingProperty(...)");
            descriptorRendererImpl.m128417j2(propertyDescriptorMo124952j0, sb4);
        }

        /* renamed from: u */
        public void m128472u(@NotNull PropertyDescriptor descriptor, @NotNull StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128417j2(descriptor, builder);
        }

        /* renamed from: v */
        public void m128473v(@NotNull PropertyGetterDescriptor descriptor, @NotNull StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            m128471t(descriptor, builder, "getter");
        }

        /* renamed from: w */
        public void m128474w(@NotNull PropertySetterDescriptor descriptor, @NotNull StringBuilder builder) throws IOException {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            m128471t(descriptor, builder, "setter");
        }

        /* renamed from: x */
        public void m128475x(@NotNull ReceiverParameterDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.append(descriptor.getName());
        }

        /* renamed from: y */
        public void m128476y(@NotNull TypeAliasDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128445s2(descriptor, builder);
        }

        /* renamed from: z */
        public void m128477z(@NotNull TypeParameterDescriptor descriptor, @NotNull StringBuilder builder) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(builder, "builder");
            DescriptorRendererImpl.this.m128460y2(descriptor, builder, true);
        }
    }

    /* compiled from: DescriptorRendererImpl.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163170a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f163171b;

        static {
            int[] iArr = new int[RenderingFormat.values().length];
            try {
                iArr[RenderingFormat.f163263d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RenderingFormat.f163264e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f163170a = iArr;
            int[] iArr2 = new int[ParameterNameRenderingPolicy.values().length];
            try {
                iArr2[ParameterNameRenderingPolicy.f163253d.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.f163254e.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ParameterNameRenderingPolicy.f163255f.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f163171b = iArr2;
        }
    }

    public DescriptorRendererImpl(@NotNull DescriptorRendererOptionsImpl options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.f163166m = options;
        options.m128528r0();
        this.f163167n = LazyKt__LazyJVMKt.m122956b(new C28104l(this));
    }

    /* renamed from: C1 */
    public static /* synthetic */ void m128303C1(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb4, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.m128333B1(sb4, annotated, annotationUseSiteTarget);
    }

    /* renamed from: C2 */
    public static /* synthetic */ void m128304C2(DescriptorRendererImpl descriptorRendererImpl, VariableDescriptor variableDescriptor, StringBuilder sb4, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        descriptorRendererImpl.m128334B2(variableDescriptor, sb4, z14);
    }

    /* renamed from: K1 */
    public static final CharSequence m128305K1(ValueParameterDescriptor valueParameterDescriptor) {
        return "";
    }

    /* renamed from: q2 */
    public static final CharSequence m128323q2(DescriptorRendererImpl descriptorRendererImpl, KotlinType kotlinType) {
        Intrinsics.m123812g(kotlinType);
        return descriptorRendererImpl.mo128294W(kotlinType);
    }

    /* renamed from: s0 */
    public static final CharSequence m128324s0(DescriptorRendererImpl descriptorRendererImpl, TypeProjection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo129575b()) {
            return "*";
        }
        KotlinType type = it.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String strMo128294W = descriptorRendererImpl.mo128294W(type);
        if (it.mo129576c() == Variance.f163859h) {
            return strMo128294W;
        }
        return it.mo129576c() + ' ' + strMo128294W;
    }

    /* renamed from: v0 */
    public static final DescriptorRendererImpl m128325v0(DescriptorRendererImpl descriptorRendererImpl) {
        DescriptorRenderer descriptorRendererM128296Y = descriptorRendererImpl.m128296Y(C28109q.f104198d);
        Intrinsics.m123813h(descriptorRendererM128296Y, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (DescriptorRendererImpl) descriptorRendererM128296Y;
    }

    /* renamed from: v2 */
    public static final Object m128326v2(KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof StubTypeForBuilderInference ? ((StubTypeForBuilderInference) it).m129415V0() : it;
    }

    /* renamed from: w0 */
    public static final Unit m128327w0(DescriptorRendererOptions withOptions) {
        Intrinsics.checkNotNullParameter(withOptions, "$this$withOptions");
        withOptions.mo128403f(C41082y.m123637m(withOptions.mo128394c(), C41063f.m123530q(StandardNames.FqNames.f160739C, StandardNames.FqNames.f160741D)));
        return Unit.f159932a;
    }

    /* renamed from: x2 */
    public static /* synthetic */ void m128328x2(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb4, KotlinType kotlinType, TypeConstructor typeConstructor, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            typeConstructor = kotlinType.mo128792M0();
        }
        descriptorRendererImpl.m128455w2(sb4, kotlinType, typeConstructor);
    }

    /* renamed from: A0 */
    public boolean m128329A0() {
        return this.f163166m.m128486B();
    }

    /* renamed from: A1 */
    public final List<String> m128330A1(AnnotationDescriptor annotationDescriptor) {
        ClassConstructorDescriptor classConstructorDescriptorMo124646A;
        List<ValueParameterDescriptor> listMo124814j;
        Map<Name, ConstantValue<?>> mapMo30113a = annotationDescriptor.mo30113a();
        List listM123527n = null;
        ClassDescriptor classDescriptorM128882l = m128382X0() ? DescriptorUtilsKt.m128882l(annotationDescriptor) : null;
        if (classDescriptorM128882l != null && (classConstructorDescriptorMo124646A = classDescriptorM128882l.mo124646A()) != null && (listMo124814j = classConstructorDescriptorMo124646A.mo124814j()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo124814j) {
                if (((ValueParameterDescriptor) obj).mo124988S()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ValueParameterDescriptor) it.next()).getName());
            }
            listM123527n = arrayList2;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM123527n) {
            if (!mapMo30113a.containsKey((Name) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(C41064g.m123540y(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((Name) it4.next()).m127888b() + " = ...");
        }
        Set<Map.Entry<Name, ConstantValue<?>>> setEntrySet = mapMo30113a.entrySet();
        ArrayList arrayList5 = new ArrayList(C41064g.m123540y(setEntrySet, 10));
        Iterator<T> it5 = setEntrySet.iterator();
        while (it5.hasNext()) {
            Map.Entry entry = (Map.Entry) it5.next();
            Name name = (Name) entry.getKey();
            ConstantValue<?> constantValue = (ConstantValue) entry.getValue();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(name.m127888b());
            sb4.append(" = ");
            sb4.append(!listM123527n.contains(name) ? m128352I1(constantValue) : "...");
            arrayList5.add(sb4.toString());
        }
        return CollectionsKt.m123328e1(CollectionsKt.m123319V0(arrayList4, arrayList5));
    }

    /* renamed from: A2 */
    public final void m128331A2(List<? extends TypeParameterDescriptor> list, StringBuilder sb4, boolean z14) {
        if (m128438q1() || list.isEmpty()) {
            return;
        }
        sb4.append(m128453v1());
        m128463z2(sb4, list);
        sb4.append(m128441r1());
        if (z14) {
            sb4.append(" ");
        }
    }

    /* renamed from: B0 */
    public boolean m128332B0() {
        return this.f163166m.m128487C();
    }

    /* renamed from: B1 */
    public final void m128333B1(StringBuilder sb4, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (m128357K0().contains(DescriptorRendererModifier.f163178k)) {
            Set<FqName> setMo128394c = annotated instanceof KotlinType ? mo128394c() : m128342F0();
            Function1<AnnotationDescriptor, Boolean> function1M128461z0 = m128461z0();
            for (AnnotationDescriptor annotationDescriptor : annotated.getAnnotations()) {
                if (!CollectionsKt.m123339k0(setMo128394c, annotationDescriptor.mo30115e()) && !m128451u1(annotationDescriptor) && (function1M128461z0 == null || function1M128461z0.invoke(annotationDescriptor).booleanValue())) {
                    sb4.append(mo128290R(annotationDescriptor, annotationUseSiteTarget));
                    if (m128339E0()) {
                        sb4.append('\n');
                        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
                    } else {
                        sb4.append(" ");
                    }
                }
            }
        }
    }

    /* renamed from: B2 */
    public final void m128334B2(VariableDescriptor variableDescriptor, StringBuilder sb4, boolean z14) {
        if (z14 || !(variableDescriptor instanceof ValueParameterDescriptor)) {
            sb4.append(m128377U1(variableDescriptor.mo124991D() ? "var" : "val"));
            sb4.append(" ");
        }
    }

    @NotNull
    /* renamed from: C0 */
    public ClassifierNamePolicy m128335C0() {
        return this.f163166m.m128488D();
    }

    /* renamed from: D0 */
    public Function1<ValueParameterDescriptor, String> m128336D0() {
        return this.f163166m.m128489E();
    }

    /* renamed from: D1 */
    public final void m128337D1(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, StringBuilder sb4) {
        List<TypeParameterDescriptor> listMo124670u = classifierDescriptorWithTypeParameters.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
        List<TypeParameterDescriptor> parameters = classifierDescriptorWithTypeParameters.mo124665o().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (m128422l1() && classifierDescriptorWithTypeParameters.mo124674y() && parameters.size() > listMo124670u.size()) {
            sb4.append(" /*captured type parameters: ");
            m128463z2(sb4, parameters.subList(listMo124670u.size(), parameters.size()));
            sb4.append("*/");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* renamed from: D2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m128338D2(kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor r9, boolean r10, java.lang.StringBuilder r11, boolean r12) {
        /*
            r8 = this;
            if (r12 == 0) goto L10
            java.lang.String r2 = "value-parameter"
            java.lang.String r2 = r8.m128377U1(r2)
            r11.append(r2)
            java.lang.String r2 = " "
            r11.append(r2)
        L10:
            boolean r2 = r8.m128422l1()
            if (r2 == 0) goto L27
            java.lang.String r2 = "/*"
            r11.append(r2)
            int r2 = r9.getIndex()
            r11.append(r2)
        */
        //  java.lang.String r2 = "*/ "
        /*
            r11.append(r2)
        L27:
            r4 = 2
            r5 = 0
            r3 = 0
            r0 = r8
            r2 = r9
            r1 = r11
            m128303C1(r0, r1, r2, r3, r4, r5)
            boolean r2 = r9.mo124990z0()
            java.lang.String r3 = "crossinline"
            r8.m128390a2(r11, r2, r3)
            boolean r2 = r9.mo124989x0()
            java.lang.String r3 = "noinline"
            r8.m128390a2(r11, r2, r3)
            boolean r2 = r8.m128389a1()
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L60
            kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor r2 = r9.mo124658b()
            boolean r3 = r2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor
            if (r3 == 0) goto L55
            kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor r2 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor) r2
            goto L56
        L55:
            r2 = 0
        L56:
            if (r2 == 0) goto L60
            boolean r2 = r2.mo124832o0()
            if (r2 != r7) goto L60
            r5 = r7
            goto L61
        L60:
            r5 = r6
        L61:
            if (r5 == 0) goto L6c
            boolean r2 = r8.m128456x0()
            java.lang.String r3 = "actual"
            r8.m128390a2(r11, r2, r3)
        L6c:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r0.m128344F2(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function1 r0 = r8.m128336D0()
            if (r0 == 0) goto L8c
            boolean r0 = r8.mo128397d()
            if (r0 == 0) goto L85
            boolean r0 = r9.mo124988S()
            goto L89
        L85:
            boolean r0 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.m128876f(r9)
        L89:
            if (r0 == 0) goto L8c
            r6 = r7
        L8c:
            if (r6 == 0) goto Laf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = " = "
            r0.append(r2)
            kotlin.jvm.functions.Function1 r2 = r8.m128336D0()
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            java.lang.Object r2 = r2.invoke(r9)
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r11.append(r0)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.m128338D2(kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor, boolean, java.lang.StringBuilder, boolean):void");
    }

    /* renamed from: E0 */
    public boolean m128339E0() {
        return this.f163166m.m128490F();
    }

    /* renamed from: E1 */
    public final void m128340E1(ClassDescriptor classDescriptor, StringBuilder sb4) throws IOException {
        ClassConstructorDescriptor classConstructorDescriptorMo124646A;
        boolean z14 = classDescriptor.mo124659h() == ClassKind.f160973h;
        if (!m128404f1()) {
            List<ReceiverParameterDescriptor> listMo124824l0 = classDescriptor.mo124824l0();
            Intrinsics.checkNotNullExpressionValue(listMo124824l0, "getContextReceivers(...)");
            m128359L1(listMo124824l0, sb4);
            m128303C1(this, sb4, classDescriptor, null, 2, null);
            if (!z14) {
                DescriptorVisibility visibility = classDescriptor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                m128347G2(visibility, sb4);
            }
            if ((classDescriptor.mo124659h() != ClassKind.f160971f || classDescriptor.mo124663l() != Modality.f161007h) && (!classDescriptor.mo124659h().m124828b() || classDescriptor.mo124663l() != Modality.f161004e)) {
                Modality modalityMo124663l = classDescriptor.mo124663l();
                Intrinsics.checkNotNullExpressionValue(modalityMo124663l, "getModality(...)");
                m128385Y1(modalityMo124663l, sb4, m128448t1(classDescriptor));
            }
            m128381W1(classDescriptor, sb4);
            m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163179l) && classDescriptor.mo124674y(), "inner");
            m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163181n) && classDescriptor.mo124647I0(), "data");
            m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163182o) && classDescriptor.isInline(), "inline");
            m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163188u) && classDescriptor.mo124672v(), "value");
            m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163187t) && classDescriptor.mo124667p0(), "fun");
            m128343F1(classDescriptor, sb4);
        }
        if (DescriptorUtils.m128620x(classDescriptor)) {
            m128349H1(classDescriptor, sb4);
        } else {
            if (!m128404f1()) {
                m128432o2(sb4);
            }
            m128393b2(classDescriptor, sb4, true);
        }
        if (z14) {
            return;
        }
        List<TypeParameterDescriptor> listMo124670u = classDescriptor.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
        m128331A2(listMo124670u, sb4, false);
        m128337D1(classDescriptor, sb4);
        if (!classDescriptor.mo124659h().m124828b() && m128332B0() && (classConstructorDescriptorMo124646A = classDescriptor.mo124646A()) != null) {
            sb4.append(" ");
            m128303C1(this, sb4, classConstructorDescriptorMo124646A, null, 2, null);
            DescriptorVisibility visibility2 = classConstructorDescriptorMo124646A.getVisibility();
            Intrinsics.checkNotNullExpressionValue(visibility2, "getVisibility(...)");
            m128347G2(visibility2, sb4);
            sb4.append(m128377U1("constructor"));
            List<ValueParameterDescriptor> listMo124814j = classConstructorDescriptorMo124646A.mo124814j();
            Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
            m128341E2(listMo124814j, classConstructorDescriptorMo124646A.mo124815q0(), sb4);
        }
        m128435p2(classDescriptor, sb4);
        m128350H2(listMo124670u, sb4);
    }

    /* renamed from: E2 */
    public final void m128341E2(Collection<? extends ValueParameterDescriptor> collection, boolean z14, StringBuilder sb4) {
        boolean zM128356J2 = m128356J2(z14);
        int size = collection.size();
        m128419k1().mo128299a(size, sb4);
        int i14 = 0;
        for (ValueParameterDescriptor valueParameterDescriptor : collection) {
            m128419k1().mo128301c(valueParameterDescriptor, i14, size, sb4);
            m128338D2(valueParameterDescriptor, zM128356J2, sb4, false);
            m128419k1().mo128302d(valueParameterDescriptor, i14, size, sb4);
            i14++;
        }
        m128419k1().mo128300b(size, sb4);
    }

    @NotNull
    /* renamed from: F0 */
    public Set<FqName> m128342F0() {
        return this.f163166m.m128491G();
    }

    /* renamed from: F1 */
    public final void m128343F1(ClassDescriptor classDescriptor, StringBuilder sb4) {
        sb4.append(m128377U1(DescriptorRenderer.f163152a.m128297a(classDescriptor)));
    }

    /* renamed from: F2 */
    public final void m128344F2(VariableDescriptor variableDescriptor, boolean z14, StringBuilder sb4, boolean z15, boolean z16) {
        KotlinType type = variableDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        ValueParameterDescriptor valueParameterDescriptor = variableDescriptor instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) variableDescriptor : null;
        KotlinType kotlinTypeMo124986C0 = valueParameterDescriptor != null ? valueParameterDescriptor.mo124986C0() : null;
        KotlinType kotlinType = kotlinTypeMo124986C0 == null ? type : kotlinTypeMo124986C0;
        m128390a2(sb4, kotlinTypeMo124986C0 != null, "vararg");
        if (z16 || (z15 && !m128404f1())) {
            m128334B2(variableDescriptor, sb4, z16);
        }
        if (z14) {
            m128393b2(variableDescriptor, sb4, z15);
            sb4.append(": ");
        }
        sb4.append(mo128294W(kotlinType));
        m128375T1(variableDescriptor, sb4);
        if (!m128422l1() || kotlinTypeMo124986C0 == null) {
            return;
        }
        sb4.append(" /*");
        sb4.append(mo128294W(type));
        sb4.append("*/");
    }

    /* renamed from: G0 */
    public final DescriptorRendererImpl m128345G0() {
        return (DescriptorRendererImpl) this.f163167n.getValue();
    }

    @NotNull
    /* renamed from: G1 */
    public String m128346G1(@NotNull ClassifierDescriptor klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        return ErrorUtils.m129900m(klass) ? klass.mo124665o().toString() : m128335C0().mo128263a(klass, this);
    }

    /* renamed from: G2 */
    public final boolean m128347G2(DescriptorVisibility descriptorVisibility, StringBuilder sb4) {
        if (!m128357K0().contains(DescriptorRendererModifier.f163175h)) {
            return false;
        }
        if (m128358L0()) {
            descriptorVisibility = descriptorVisibility.mo124846f();
        }
        if (!m128386Z0() && Intrinsics.m123810e(descriptorVisibility, DescriptorVisibilities.f160992l)) {
            return false;
        }
        sb4.append(m128377U1(descriptorVisibility.mo124845c()));
        sb4.append(" ");
        return true;
    }

    /* renamed from: H0 */
    public boolean m128348H0() {
        return this.f163166m.m128492H();
    }

    /* renamed from: H1 */
    public final void m128349H1(DeclarationDescriptor declarationDescriptor, StringBuilder sb4) {
        if (m128376U0()) {
            if (m128404f1()) {
                sb4.append("companion object");
            }
            m128432o2(sb4);
            DeclarationDescriptor declarationDescriptorMo124658b = declarationDescriptor.mo124658b();
            if (declarationDescriptorMo124658b != null) {
                sb4.append("of ");
                Name name = declarationDescriptorMo124658b.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sb4.append(mo128293V(name, false));
            }
        }
        if (m128422l1() || !Intrinsics.m123810e(declarationDescriptor.getName(), SpecialNames.f162875d)) {
            if (!m128404f1()) {
                m128432o2(sb4);
            }
            Name name2 = declarationDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            sb4.append(mo128293V(name2, true));
        }
    }

    /* renamed from: H2 */
    public final void m128350H2(List<? extends TypeParameterDescriptor> list, StringBuilder sb4) throws IOException {
        if (m128438q1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            for (KotlinType kotlinType : CollectionsKt.m123343m0(upperBounds, 1)) {
                StringBuilder sb5 = new StringBuilder();
                Name name = typeParameterDescriptor.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sb5.append(mo128293V(name, false));
                sb5.append(" : ");
                Intrinsics.m123812g(kotlinType);
                sb5.append(mo128294W(kotlinType));
                arrayList.add(sb5.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb4.append(" ");
        sb4.append(m128377U1("where"));
        sb4.append(" ");
        CollectionsKt___CollectionsKt.m123298B0(arrayList, sb4, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
    }

    /* renamed from: I0 */
    public boolean m128351I0() {
        return this.f163166m.m128493I();
    }

    /* renamed from: I1 */
    public final String m128352I1(ConstantValue<?> constantValue) {
        Function1<ConstantValue<?>, String> function1M128502R = this.f163166m.m128502R();
        if (function1M128502R != null) {
            return function1M128502R.invoke(constantValue);
        }
        if (constantValue instanceof ArrayValue) {
            List<? extends ConstantValue<?>> listMo128819b = ((ArrayValue) constantValue).mo128819b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo128819b.iterator();
            while (it.hasNext()) {
                String strM128352I1 = m128352I1((ConstantValue) it.next());
                if (strM128352I1 != null) {
                    arrayList.add(strM128352I1);
                }
            }
            return CollectionsKt.m123302E0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (constantValue instanceof AnnotationValue) {
            return StringsKt.m130280D0(DescriptorRenderer.m128282S(this, ((AnnotationValue) constantValue).mo128819b(), null, 2, null), "@");
        }
        if (!(constantValue instanceof KClassValue)) {
            return constantValue.toString();
        }
        KClassValue.Value valueMo128819b = ((KClassValue) constantValue).mo128819b();
        if (valueMo128819b instanceof KClassValue.Value.LocalClass) {
            return ((KClassValue.Value.LocalClass) valueMo128819b).m128852a() + "::class";
        }
        if (!(valueMo128819b instanceof KClassValue.Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        KClassValue.Value.NormalClass normalClass = (KClassValue.Value.NormalClass) valueMo128819b;
        String strM127853b = normalClass.m128854b().m127839a().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        for (int i14 = 0; i14 < normalClass.m128853a(); i14++) {
            strM127853b = "kotlin.Array<" + strM127853b + '>';
        }
        return strM127853b + "::class";
    }

    /* renamed from: I2 */
    public final boolean m128353I2(KotlinType kotlinType) {
        if (!FunctionTypesKt.m124503p(kotlinType)) {
            return false;
        }
        List<TypeProjection> listMo128790K0 = kotlinType.mo128790K0();
        if ((listMo128790K0 instanceof Collection) && listMo128790K0.isEmpty()) {
            return true;
        }
        Iterator<T> it = listMo128790K0.iterator();
        while (it.hasNext()) {
            if (((TypeProjection) it.next()).mo129575b()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: J0 */
    public boolean m128354J0() {
        return this.f163166m.m128494J();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /* renamed from: J1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m128355J1(kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor r18, java.lang.StringBuilder r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.m128355J1(kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor, java.lang.StringBuilder):void");
    }

    /* renamed from: J2 */
    public final boolean m128356J2(boolean z14) {
        int i14 = WhenMappings.f163171b[m128364O0().ordinal()];
        if (i14 == 1) {
            return true;
        }
        if (i14 == 2) {
            return !z14;
        }
        if (i14 == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: K0 */
    public Set<DescriptorRendererModifier> m128357K0() {
        return this.f163166m.m128495K();
    }

    /* renamed from: L0 */
    public boolean m128358L0() {
        return this.f163166m.m128496L();
    }

    /* renamed from: L1 */
    public final void m128359L1(List<? extends ReceiverParameterDescriptor> list, StringBuilder sb4) {
        if (list.isEmpty()) {
            return;
        }
        sb4.append("context(");
        int i14 = 0;
        for (ReceiverParameterDescriptor receiverParameterDescriptor : list) {
            int i15 = i14 + 1;
            m128333B1(sb4, receiverParameterDescriptor, AnnotationUseSiteTarget.f161058j);
            KotlinType type = receiverParameterDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb4.append(m128367P1(type));
            if (i14 == C41063f.m123529p(list)) {
                sb4.append(") ");
            } else {
                sb4.append(", ");
            }
            i14 = i15;
        }
    }

    @NotNull
    /* renamed from: M0 */
    public final DescriptorRendererOptionsImpl m128360M0() {
        return this.f163166m;
    }

    /* renamed from: M1 */
    public final void m128361M1(StringBuilder sb4, KotlinType kotlinType) {
        m128303C1(this, sb4, kotlinType, null, 2, null);
        DefinitelyNotNullType definitelyNotNullType = kotlinType instanceof DefinitelyNotNullType ? (DefinitelyNotNullType) kotlinType : null;
        SimpleType simpleTypeM129484Y0 = definitelyNotNullType != null ? definitelyNotNullType.m129484Y0() : null;
        if (KotlinTypeKt.m129553a(kotlinType)) {
            if (TypeUtilsKt.m129953z(kotlinType) && m128368Q0()) {
                sb4.append(m128363N1(ErrorUtils.f164040a.m129912p(kotlinType)));
            } else {
                if (!(kotlinType instanceof ErrorType) || m128354J0()) {
                    sb4.append(kotlinType.mo128792M0().toString());
                } else {
                    sb4.append(((ErrorType) kotlinType).m129888V0());
                }
                sb4.append(m128449t2(kotlinType.mo128790K0()));
            }
        } else if (kotlinType instanceof StubTypeForBuilderInference) {
            sb4.append(((StubTypeForBuilderInference) kotlinType).m129415V0().toString());
        } else if (simpleTypeM129484Y0 instanceof StubTypeForBuilderInference) {
            sb4.append(((StubTypeForBuilderInference) simpleTypeM129484Y0).m129415V0().toString());
        } else {
            m128328x2(this, sb4, kotlinType, null, 2, null);
            Unit unit = Unit.f159932a;
        }
        if (kotlinType.mo126119N0()) {
            sb4.append("?");
        }
        if (SpecialTypesKt.m129565c(kotlinType)) {
            sb4.append(" & Any");
        }
    }

    @NotNull
    /* renamed from: N0 */
    public OverrideRenderingPolicy m128362N0() {
        return this.f163166m.m128497M();
    }

    /* renamed from: N1 */
    public final String m128363N1(String str) {
        int i14 = WhenMappings.f163170a[m128407g1().ordinal()];
        if (i14 == 1) {
            return str;
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    @NotNull
    /* renamed from: O0 */
    public ParameterNameRenderingPolicy m128364O0() {
        return this.f163166m.m128498N();
    }

    /* renamed from: O1 */
    public final void m128365O1(StringBuilder sb4, AbbreviatedType abbreviatedType) {
        RenderingFormat renderingFormatM128407g1 = m128407g1();
        RenderingFormat renderingFormat = RenderingFormat.f163264e;
        if (renderingFormatM128407g1 == renderingFormat) {
            sb4.append("<font color=\"808080\"><i>");
        }
        sb4.append(" /* ");
        sb4.append("= ");
        m128399d2(sb4, abbreviatedType.m129403b0());
        sb4.append(" */");
        if (m128407g1() == renderingFormat) {
            sb4.append("</i></font>");
        }
    }

    /* renamed from: P0 */
    public boolean m128366P0() {
        return this.f163166m.m128499O();
    }

    /* renamed from: P1 */
    public final String m128367P1(KotlinType kotlinType) {
        String strMo128294W = mo128294W(kotlinType);
        if ((!m128353I2(kotlinType) || TypeUtils.m129710l(kotlinType)) && !(kotlinType instanceof DefinitelyNotNullType)) {
            return strMo128294W;
        }
        return '(' + strMo128294W + ')';
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: Q */
    public String mo128289Q(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb4 = new StringBuilder();
        declarationDescriptor.mo124833Y(new RenderDeclarationDescriptorVisitor(), sb4);
        if (m128425m1()) {
            m128437q0(sb4, declarationDescriptor);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: Q0 */
    public boolean m128368Q0() {
        return this.f163166m.m128500P();
    }

    /* renamed from: Q1 */
    public final String m128369Q1(List<Name> list) {
        return m128450u0(RenderingUtilsKt.m128542c(list));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: R */
    public String mo128290R(@NotNull AnnotationDescriptor annotation, AnnotationUseSiteTarget annotationUseSiteTarget) throws IOException {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        StringBuilder sb4 = new StringBuilder();
        sb4.append('@');
        if (annotationUseSiteTarget != null) {
            sb4.append(annotationUseSiteTarget.m125006b() + ':');
        }
        KotlinType type = annotation.getType();
        sb4.append(mo128294W(type));
        if (mo128415j()) {
            List<String> listM128330A1 = m128330A1(annotation);
            if (mo128421l() || !listM128330A1.isEmpty()) {
                CollectionsKt___CollectionsKt.m123298B0(listM128330A1, sb4, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            }
        }
        if (m128422l1() && (KotlinTypeKt.m129553a(type) || (type.mo128792M0().mo124677c() instanceof NotFoundClasses.MockClassDescriptor))) {
            sb4.append(" /* annotation class not found */");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: R0 */
    public PropertyAccessorRenderingPolicy m128370R0() {
        return this.f163166m.m128501Q();
    }

    /* renamed from: R1 */
    public final void m128371R1(FunctionDescriptor functionDescriptor, StringBuilder sb4) throws IOException {
        DescriptorRendererImpl descriptorRendererImpl;
        FunctionDescriptor functionDescriptor2;
        StringBuilder sb5;
        if (m128404f1()) {
            descriptorRendererImpl = this;
            functionDescriptor2 = functionDescriptor;
            sb5 = sb4;
        } else {
            if (m128401e1()) {
                descriptorRendererImpl = this;
                functionDescriptor2 = functionDescriptor;
                sb5 = sb4;
            } else {
                List<ReceiverParameterDescriptor> listMo124808D0 = functionDescriptor.mo124808D0();
                Intrinsics.checkNotNullExpressionValue(listMo124808D0, "getContextReceiverParameters(...)");
                m128359L1(listMo124808D0, sb4);
                descriptorRendererImpl = this;
                functionDescriptor2 = functionDescriptor;
                sb5 = sb4;
                m128303C1(descriptorRendererImpl, sb5, functionDescriptor2, null, 2, null);
                DescriptorVisibility visibility = functionDescriptor2.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                descriptorRendererImpl.m128347G2(visibility, sb5);
                descriptorRendererImpl.m128387Z1(functionDescriptor2, sb5);
                if (descriptorRendererImpl.m128348H0()) {
                    descriptorRendererImpl.m128381W1(functionDescriptor2, sb5);
                }
                descriptorRendererImpl.m128402e2(functionDescriptor2, sb5);
                if (descriptorRendererImpl.m128348H0()) {
                    descriptorRendererImpl.m128462z1(functionDescriptor2, sb5);
                } else {
                    descriptorRendererImpl.m128442r2(functionDescriptor2, sb5);
                }
                descriptorRendererImpl.m128379V1(functionDescriptor2, sb5);
                if (descriptorRendererImpl.m128422l1()) {
                    if (functionDescriptor2.mo124882G0()) {
                        sb5.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (functionDescriptor2.mo124883U()) {
                        sb5.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb5.append(descriptorRendererImpl.m128377U1("fun"));
            sb5.append(" ");
            List<TypeParameterDescriptor> typeParameters = functionDescriptor2.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            descriptorRendererImpl.m128331A2(typeParameters, sb5, true);
            descriptorRendererImpl.m128423l2(functionDescriptor2, sb5);
        }
        descriptorRendererImpl.m128393b2(functionDescriptor2, sb5, true);
        List<ValueParameterDescriptor> listMo124814j = functionDescriptor2.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        descriptorRendererImpl.m128341E2(listMo124814j, functionDescriptor2.mo124815q0(), sb5);
        descriptorRendererImpl.m128426m2(functionDescriptor2, sb5);
        KotlinType returnType = functionDescriptor2.getReturnType();
        if (!descriptorRendererImpl.m128431o1() && (descriptorRendererImpl.m128416j1() || returnType == null || !KotlinBuiltIns.m124512C0(returnType))) {
            sb5.append(": ");
            sb5.append(returnType == null ? "[NULL]" : descriptorRendererImpl.mo128294W(returnType));
        }
        List<TypeParameterDescriptor> typeParameters2 = functionDescriptor2.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        descriptorRendererImpl.m128350H2(typeParameters2, sb5);
    }

    /* renamed from: S0 */
    public boolean m128372S0() {
        return this.f163166m.m128503S();
    }

    /* renamed from: S1 */
    public final void m128373S1(StringBuilder sb4, KotlinType kotlinType) {
        Name nameM124491d;
        int length = sb4.length();
        m128303C1(m128345G0(), sb4, kotlinType, null, 2, null);
        boolean z14 = sb4.length() != length;
        KotlinType kotlinTypeM124498k = FunctionTypesKt.m124498k(kotlinType);
        List<KotlinType> listM124492e = FunctionTypesKt.m124492e(kotlinType);
        boolean zM124505r = FunctionTypesKt.m124505r(kotlinType);
        boolean zMo126119N0 = kotlinType.mo126119N0();
        boolean z15 = zMo126119N0 || (z14 && kotlinTypeM124498k != null);
        if (z15) {
            if (zM124505r) {
                sb4.insert(length, '(');
            } else {
                if (z14) {
                    CharsKt.m130183b(C41407m.m130426E1(sb4));
                    if (sb4.charAt(StringsKt.m130323f0(sb4) - 1) != ')') {
                        sb4.insert(StringsKt.m130323f0(sb4), "()");
                    }
                }
                sb4.append("(");
            }
        }
        if (!listM124492e.isEmpty()) {
            sb4.append("context(");
            Iterator<KotlinType> it = listM124492e.subList(0, C41063f.m123529p(listM124492e)).iterator();
            while (it.hasNext()) {
                m128396c2(sb4, it.next());
                sb4.append(", ");
            }
            m128396c2(sb4, (KotlinType) CollectionsKt.m123304G0(listM124492e));
            sb4.append(") ");
        }
        m128390a2(sb4, zM124505r, "suspend");
        if (kotlinTypeM124498k != null) {
            boolean z16 = (m128353I2(kotlinTypeM124498k) && !kotlinTypeM124498k.mo126119N0()) || m128444s1(kotlinTypeM124498k) || (kotlinTypeM124498k instanceof DefinitelyNotNullType);
            if (z16) {
                sb4.append("(");
            }
            m128396c2(sb4, kotlinTypeM124498k);
            if (z16) {
                sb4.append(")");
            }
            sb4.append(TypeaheadConstants.DOT_VALUE);
        }
        sb4.append("(");
        if (!FunctionTypesKt.m124501n(kotlinType) || kotlinType.mo128790K0().size() > 1) {
            int i14 = 0;
            for (TypeProjection typeProjection : FunctionTypesKt.m124500m(kotlinType)) {
                int i15 = i14 + 1;
                if (i14 > 0) {
                    sb4.append(", ");
                }
                if (m128366P0()) {
                    KotlinType type = typeProjection.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    nameM124491d = FunctionTypesKt.m124491d(type);
                } else {
                    nameM124491d = null;
                }
                if (nameM124491d != null) {
                    sb4.append(mo128293V(nameM124491d, false));
                    sb4.append(": ");
                }
                sb4.append(mo128295X(typeProjection));
                i14 = i15;
            }
        } else {
            sb4.append("???");
        }
        sb4.append(") ");
        sb4.append(m128447t0());
        sb4.append(" ");
        m128396c2(sb4, FunctionTypesKt.m124499l(kotlinType));
        if (z15) {
            sb4.append(")");
        }
        if (zMo126119N0) {
            sb4.append("?");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: T */
    public String mo128291T(@NotNull String lowerRendered, @NotNull String upperRendered, @NotNull KotlinBuiltIns builtIns) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        if (RenderingUtilsKt.m128545f(lowerRendered, upperRendered)) {
            if (!C41405k.m130413P(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        ClassifierNamePolicy classifierNamePolicyM128335C0 = m128335C0();
        ClassDescriptor classDescriptorM124588w = builtIns.m124588w();
        Intrinsics.checkNotNullExpressionValue(classDescriptorM124588w, "getCollection(...)");
        String strM1 = StringsKt.m130338m1(classifierNamePolicyM128335C0.mo128263a(classDescriptorM124588w, this), "Collection", null, 2, null);
        String strM128543d = RenderingUtilsKt.m128543d(lowerRendered, strM1 + "Mutable", upperRendered, strM1, strM1 + "(Mutable)");
        if (strM128543d != null) {
            return strM128543d;
        }
        String strM128543d2 = RenderingUtilsKt.m128543d(lowerRendered, strM1 + "MutableMap.MutableEntry", upperRendered, strM1 + "Map.Entry", strM1 + "(Mutable)Map.(Mutable)Entry");
        if (strM128543d2 != null) {
            return strM128543d2;
        }
        ClassifierNamePolicy classifierNamePolicyM128335C02 = m128335C0();
        ClassDescriptor classDescriptorM124575j = builtIns.m124575j();
        Intrinsics.checkNotNullExpressionValue(classDescriptorM124575j, "getArray(...)");
        String strM12 = StringsKt.m130338m1(classifierNamePolicyM128335C02.mo128263a(classDescriptorM124575j, this), "Array", null, 2, null);
        String strM128543d3 = RenderingUtilsKt.m128543d(lowerRendered, strM12 + m128450u0("Array<"), upperRendered, strM12 + m128450u0("Array<out "), strM12 + m128450u0("Array<(out) "));
        if (strM128543d3 != null) {
            return strM128543d3;
        }
        return '(' + lowerRendered + TypeaheadConstants.TWO_DOT_VALUE + upperRendered + ')';
    }

    /* renamed from: T0 */
    public boolean m128374T0() {
        return this.f163166m.m128504T();
    }

    /* renamed from: T1 */
    public final void m128375T1(VariableDescriptor variableDescriptor, StringBuilder sb4) {
        ConstantValue<?> constantValueMo124994w0;
        String strM128352I1;
        if (!m128351I0() || (constantValueMo124994w0 = variableDescriptor.mo124994w0()) == null || (strM128352I1 = m128352I1(constantValueMo124994w0)) == null) {
            return;
        }
        sb4.append(" = ");
        sb4.append(m128450u0(strM128352I1));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: U */
    public String mo128292U(@NotNull FqNameUnsafe fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        List<Name> listM127870h = fqName.m127870h();
        Intrinsics.checkNotNullExpressionValue(listM127870h, "pathSegments(...)");
        return m128369Q1(listM127870h);
    }

    /* renamed from: U0 */
    public boolean m128376U0() {
        return this.f163166m.m128505U();
    }

    /* renamed from: U1 */
    public final String m128377U1(String str) {
        int i14 = WhenMappings.f163170a[m128407g1().ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!m128329A0()) {
                return "<b>" + str + "</b>";
            }
        }
        return str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: V */
    public String mo128293V(@NotNull Name name, boolean z14) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM128450u0 = m128450u0(RenderingUtilsKt.m128541b(name));
        if (!m128329A0() || m128407g1() != RenderingFormat.f163264e || !z14) {
            return strM128450u0;
        }
        return "<b>" + strM128450u0 + "</b>";
    }

    /* renamed from: V0 */
    public boolean m128378V0() {
        return this.f163166m.m128506V();
    }

    /* renamed from: V1 */
    public final void m128379V1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb4) {
        if (m128357K0().contains(DescriptorRendererModifier.f163180m) && m128422l1() && callableMemberDescriptor.mo124818h() != CallableMemberDescriptor.Kind.DECLARATION) {
            sb4.append("/*");
            sb4.append(CapitalizeDecapitalizeKt.m130020f(callableMemberDescriptor.mo124818h().name()));
            sb4.append("*/ ");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: W */
    public String mo128294W(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb4 = new StringBuilder();
        m128396c2(sb4, m128410h1().invoke(type));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: W0 */
    public boolean m128380W0() {
        return this.f163166m.m128507W();
    }

    /* renamed from: W1 */
    public final void m128381W1(MemberDescriptor memberDescriptor, StringBuilder sb4) {
        m128390a2(sb4, memberDescriptor.isExternal(), "external");
        boolean z14 = false;
        m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163183p) && memberDescriptor.mo124669t0(), "expect");
        if (m128357K0().contains(DescriptorRendererModifier.f163184q) && memberDescriptor.mo124662k0()) {
            z14 = true;
        }
        m128390a2(sb4, z14, "actual");
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer
    @NotNull
    /* renamed from: X */
    public String mo128295X(@NotNull TypeProjection typeProjection) throws IOException {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        StringBuilder sb4 = new StringBuilder();
        m128440r0(sb4, C41062e.m123518e(typeProjection));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: X0 */
    public boolean m128382X0() {
        return this.f163166m.m128508X();
    }

    @NotNull
    /* renamed from: X1 */
    public String m128383X1(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int i14 = WhenMappings.f163170a[m128407g1().ordinal()];
        if (i14 == 1) {
            return message;
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    /* renamed from: Y0 */
    public boolean m128384Y0() {
        return this.f163166m.m128509Y();
    }

    /* renamed from: Y1 */
    public final void m128385Y1(Modality modality, StringBuilder sb4, Modality modality2) {
        if (m128384Y0() || modality != modality2) {
            m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163176i), CapitalizeDecapitalizeKt.m130020f(modality.name()));
        }
    }

    /* renamed from: Z0 */
    public boolean m128386Z0() {
        return this.f163166m.m128510Z();
    }

    /* renamed from: Z1 */
    public final void m128387Z1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb4) {
        if (DescriptorUtils.m128593J(callableMemberDescriptor) && callableMemberDescriptor.mo124663l() == Modality.f161004e) {
            return;
        }
        if (m128362N0() == OverrideRenderingPolicy.f163248d && callableMemberDescriptor.mo124663l() == Modality.f161006g && m128454w1(callableMemberDescriptor)) {
            return;
        }
        Modality modalityMo124663l = callableMemberDescriptor.mo124663l();
        Intrinsics.checkNotNullExpressionValue(modalityMo124663l, "getModality(...)");
        m128385Y1(modalityMo124663l, sb4, m128448t1(callableMemberDescriptor));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: a */
    public void mo128388a(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.checkNotNullParameter(parameterNameRenderingPolicy, "<set-?>");
        this.f163166m.mo128388a(parameterNameRenderingPolicy);
    }

    /* renamed from: a1 */
    public boolean m128389a1() {
        return this.f163166m.m128511a0();
    }

    /* renamed from: a2 */
    public final void m128390a2(StringBuilder sb4, boolean z14, String str) {
        if (z14) {
            sb4.append(m128377U1(str));
            sb4.append(" ");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: b */
    public boolean mo128391b() {
        return this.f163166m.mo128391b();
    }

    /* renamed from: b1 */
    public boolean m128392b1() {
        return this.f163166m.m128512b0();
    }

    /* renamed from: b2 */
    public final void m128393b2(DeclarationDescriptor declarationDescriptor, StringBuilder sb4, boolean z14) {
        Name name = declarationDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb4.append(mo128293V(name, z14));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    @NotNull
    /* renamed from: c */
    public Set<FqName> mo128394c() {
        return this.f163166m.mo128394c();
    }

    /* renamed from: c1 */
    public boolean m128395c1() {
        return this.f163166m.m128513c0();
    }

    /* renamed from: c2 */
    public final void m128396c2(StringBuilder sb4, KotlinType kotlinType) {
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        AbbreviatedType abbreviatedType = unwrappedTypeMo129532P0 instanceof AbbreviatedType ? (AbbreviatedType) unwrappedTypeMo129532P0 : null;
        if (abbreviatedType == null) {
            m128399d2(sb4, kotlinType);
            return;
        }
        if (m128392b1()) {
            m128399d2(sb4, abbreviatedType.m129403b0());
            if (m128374T0()) {
                m128457x1(sb4, abbreviatedType);
                return;
            }
            return;
        }
        m128399d2(sb4, abbreviatedType.m129400Y0());
        if (m128395c1()) {
            m128365O1(sb4, abbreviatedType);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: d */
    public boolean mo128397d() {
        return this.f163166m.mo128397d();
    }

    /* renamed from: d1 */
    public boolean m128398d1() {
        return this.f163166m.m128514d0();
    }

    /* renamed from: d2 */
    public final void m128399d2(StringBuilder sb4, KotlinType kotlinType) {
        if ((kotlinType instanceof WrappedType) && mo128397d() && !((WrappedType) kotlinType).mo129558R0()) {
            sb4.append("<Not computed yet>");
            return;
        }
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof FlexibleType) {
            sb4.append(((FlexibleType) unwrappedTypeMo129532P0).mo126069W0(this, this));
        } else {
            if (!(unwrappedTypeMo129532P0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            m128429n2(sb4, (SimpleType) unwrappedTypeMo129532P0);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    @NotNull
    /* renamed from: e */
    public AnnotationArgumentsRenderingPolicy mo128400e() {
        return this.f163166m.mo128400e();
    }

    /* renamed from: e1 */
    public boolean m128401e1() {
        return this.f163166m.m128515e0();
    }

    /* renamed from: e2 */
    public final void m128402e2(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb4) {
        if (m128357K0().contains(DescriptorRendererModifier.f163177j) && m128454w1(callableMemberDescriptor) && m128362N0() != OverrideRenderingPolicy.f163249e) {
            m128390a2(sb4, true, "override");
            if (m128422l1()) {
                sb4.append("/*");
                sb4.append(callableMemberDescriptor.mo124812g().size());
                sb4.append("*/ ");
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: f */
    public void mo128403f(@NotNull Set<FqName> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f163166m.mo128403f(set);
    }

    /* renamed from: f1 */
    public boolean m128404f1() {
        return this.f163166m.m128516f0();
    }

    /* renamed from: f2 */
    public final void m128405f2(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb4) {
        m128408g2(packageFragmentDescriptor.mo124932e(), "package-fragment", sb4);
        if (mo128397d()) {
            sb4.append(" in ");
            m128393b2(packageFragmentDescriptor.mo124658b(), sb4, false);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: g */
    public void mo128406g(@NotNull Set<? extends DescriptorRendererModifier> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f163166m.mo128406g(set);
    }

    @NotNull
    /* renamed from: g1 */
    public RenderingFormat m128407g1() {
        return this.f163166m.m128517g0();
    }

    /* renamed from: g2 */
    public final void m128408g2(FqName fqName, String str, StringBuilder sb4) {
        sb4.append(m128377U1(str));
        FqNameUnsafe fqNameUnsafeM127861j = fqName.m127861j();
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafeM127861j, "toUnsafe(...)");
        String strMo128292U = mo128292U(fqNameUnsafeM127861j);
        if (strMo128292U.length() > 0) {
            sb4.append(" ");
            sb4.append(strMo128292U);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: h */
    public void mo128409h(boolean z14) {
        this.f163166m.mo128409h(z14);
    }

    @NotNull
    /* renamed from: h1 */
    public Function1<KotlinType, KotlinType> m128410h1() {
        return this.f163166m.m128518h0();
    }

    /* renamed from: h2 */
    public final void m128411h2(PackageViewDescriptor packageViewDescriptor, StringBuilder sb4) {
        m128408g2(packageViewDescriptor.mo124946e(), "package", sb4);
        if (mo128397d()) {
            sb4.append(" in context of ");
            m128393b2(packageViewDescriptor.mo124944F0(), sb4, false);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: i */
    public void mo128412i(boolean z14) {
        this.f163166m.mo128412i(z14);
    }

    /* renamed from: i1 */
    public boolean m128413i1() {
        return this.f163166m.m128519i0();
    }

    /* renamed from: i2 */
    public final void m128414i2(StringBuilder sb4, PossiblyInnerType possiblyInnerType) {
        PossiblyInnerType possiblyInnerTypeM124950c = possiblyInnerType.m124950c();
        if (possiblyInnerTypeM124950c != null) {
            m128414i2(sb4, possiblyInnerTypeM124950c);
            sb4.append('.');
            Name name = possiblyInnerType.m124949b().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            sb4.append(mo128293V(name, false));
        } else {
            TypeConstructor typeConstructorMo124665o = possiblyInnerType.m124949b().mo124665o();
            Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
            sb4.append(m128452u2(typeConstructorMo124665o));
        }
        sb4.append(m128449t2(possiblyInnerType.m124948a()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: j */
    public boolean mo128415j() {
        return this.f163166m.mo128415j();
    }

    /* renamed from: j1 */
    public boolean m128416j1() {
        return this.f163166m.m128520j0();
    }

    /* renamed from: j2 */
    public final void m128417j2(PropertyDescriptor propertyDescriptor, StringBuilder sb4) throws IOException {
        DescriptorRendererImpl descriptorRendererImpl;
        PropertyDescriptor propertyDescriptor2;
        StringBuilder sb5;
        if (m128404f1()) {
            descriptorRendererImpl = this;
            propertyDescriptor2 = propertyDescriptor;
            sb5 = sb4;
        } else {
            if (!m128401e1()) {
                List<ReceiverParameterDescriptor> listMo124808D0 = propertyDescriptor.mo124808D0();
                Intrinsics.checkNotNullExpressionValue(listMo124808D0, "getContextReceiverParameters(...)");
                m128359L1(listMo124808D0, sb4);
                m128420k2(propertyDescriptor, sb4);
                DescriptorVisibility visibility = propertyDescriptor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
                m128347G2(visibility, sb4);
                boolean z14 = false;
                m128390a2(sb4, m128357K0().contains(DescriptorRendererModifier.f163185r) && propertyDescriptor.mo124993K(), "const");
                m128381W1(propertyDescriptor, sb4);
                m128387Z1(propertyDescriptor, sb4);
                m128402e2(propertyDescriptor, sb4);
                if (m128357K0().contains(DescriptorRendererModifier.f163186s) && propertyDescriptor.mo124992E0()) {
                    z14 = true;
                }
                m128390a2(sb4, z14, "lateinit");
                m128379V1(propertyDescriptor, sb4);
            }
            descriptorRendererImpl = this;
            propertyDescriptor2 = propertyDescriptor;
            sb5 = sb4;
            m128304C2(descriptorRendererImpl, propertyDescriptor2, sb5, false, 4, null);
            List<TypeParameterDescriptor> typeParameters = propertyDescriptor2.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            descriptorRendererImpl.m128331A2(typeParameters, sb5, true);
            descriptorRendererImpl.m128423l2(propertyDescriptor2, sb5);
        }
        descriptorRendererImpl.m128393b2(propertyDescriptor2, sb5, true);
        sb5.append(": ");
        KotlinType type = propertyDescriptor2.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb5.append(descriptorRendererImpl.mo128294W(type));
        descriptorRendererImpl.m128426m2(propertyDescriptor2, sb5);
        descriptorRendererImpl.m128375T1(propertyDescriptor2, sb5);
        List<TypeParameterDescriptor> typeParameters2 = propertyDescriptor2.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
        descriptorRendererImpl.m128350H2(typeParameters2, sb5);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: k */
    public void mo128418k(boolean z14) {
        this.f163166m.mo128418k(z14);
    }

    @NotNull
    /* renamed from: k1 */
    public DescriptorRenderer.ValueParametersHandler m128419k1() {
        return this.f163166m.m128521k0();
    }

    /* renamed from: k2 */
    public final void m128420k2(PropertyDescriptor propertyDescriptor, StringBuilder sb4) {
        if (m128357K0().contains(DescriptorRendererModifier.f163178k)) {
            m128303C1(this, sb4, propertyDescriptor, null, 2, null);
            FieldDescriptor fieldDescriptorMo124954Q = propertyDescriptor.mo124954Q();
            if (fieldDescriptorMo124954Q != null) {
                m128333B1(sb4, fieldDescriptorMo124954Q, AnnotationUseSiteTarget.f161053e);
            }
            FieldDescriptor fieldDescriptorMo124953E = propertyDescriptor.mo124953E();
            if (fieldDescriptorMo124953E != null) {
                m128333B1(sb4, fieldDescriptorMo124953E, AnnotationUseSiteTarget.f161061m);
            }
            if (m128370R0() == PropertyAccessorRenderingPolicy.f163260f) {
                PropertyGetterDescriptor propertyGetterDescriptorMo124956f = propertyDescriptor.mo124956f();
                if (propertyGetterDescriptorMo124956f != null) {
                    m128333B1(sb4, propertyGetterDescriptorMo124956f, AnnotationUseSiteTarget.f161056h);
                }
                PropertySetterDescriptor propertySetterDescriptorMo124955d = propertyDescriptor.mo124955d();
                if (propertySetterDescriptorMo124955d != null) {
                    m128333B1(sb4, propertySetterDescriptorMo124955d, AnnotationUseSiteTarget.f161057i);
                    List<ValueParameterDescriptor> listMo124814j = propertySetterDescriptorMo124955d.mo124814j();
                    Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt.m123324a1(listMo124814j);
                    Intrinsics.m123812g(valueParameterDescriptor);
                    m128333B1(sb4, valueParameterDescriptor, AnnotationUseSiteTarget.f161060l);
                }
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: l */
    public boolean mo128421l() {
        return this.f163166m.mo128421l();
    }

    /* renamed from: l1 */
    public boolean m128422l1() {
        return this.f163166m.m128522l0();
    }

    /* renamed from: l2 */
    public final void m128423l2(CallableDescriptor callableDescriptor, StringBuilder sb4) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0 = callableDescriptor.mo124813h0();
        if (receiverParameterDescriptorMo124813h0 != null) {
            m128333B1(sb4, receiverParameterDescriptorMo124813h0, AnnotationUseSiteTarget.f161058j);
            KotlinType type = receiverParameterDescriptorMo124813h0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb4.append(m128367P1(type));
            sb4.append(TypeaheadConstants.DOT_VALUE);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: m */
    public void mo128424m(boolean z14) {
        this.f163166m.mo128424m(z14);
    }

    /* renamed from: m1 */
    public boolean m128425m1() {
        return this.f163166m.m128523m0();
    }

    /* renamed from: m2 */
    public final void m128426m2(CallableDescriptor callableDescriptor, StringBuilder sb4) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo124813h0;
        if (m128372S0() && (receiverParameterDescriptorMo124813h0 = callableDescriptor.mo124813h0()) != null) {
            sb4.append(" on ");
            KotlinType type = receiverParameterDescriptorMo124813h0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb4.append(mo128294W(type));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: n */
    public void mo128427n(boolean z14) {
        this.f163166m.mo128427n(z14);
    }

    /* renamed from: n1 */
    public boolean m128428n1() {
        return this.f163166m.m128524n0();
    }

    /* renamed from: n2 */
    public final void m128429n2(StringBuilder sb4, SimpleType simpleType) {
        if (Intrinsics.m123810e(simpleType, TypeUtils.f163855b) || TypeUtils.m129709k(simpleType)) {
            sb4.append("???");
            return;
        }
        if (ErrorUtils.m129901o(simpleType)) {
            if (!m128413i1()) {
                sb4.append("???");
                return;
            }
            TypeConstructor typeConstructorMo128792M0 = simpleType.mo128792M0();
            Intrinsics.m123813h(typeConstructorMo128792M0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb4.append(m128363N1(((ErrorTypeConstructor) typeConstructorMo128792M0).m129893g(0)));
            return;
        }
        if (KotlinTypeKt.m129553a(simpleType)) {
            m128361M1(sb4, simpleType);
        } else if (m128353I2(simpleType)) {
            m128373S1(sb4, simpleType);
        } else {
            m128361M1(sb4, simpleType);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: o */
    public void mo128430o(boolean z14) {
        this.f163166m.mo128430o(z14);
    }

    /* renamed from: o1 */
    public boolean m128431o1() {
        return this.f163166m.m128525o0();
    }

    /* renamed from: o2 */
    public final void m128432o2(StringBuilder sb4) {
        int length = sb4.length();
        if (length == 0 || sb4.charAt(length - 1) != ' ') {
            sb4.append(' ');
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: p */
    public void mo128433p(boolean z14) {
        this.f163166m.mo128433p(z14);
    }

    /* renamed from: p1 */
    public boolean m128434p1() {
        return this.f163166m.m128526p0();
    }

    /* renamed from: p2 */
    public final void m128435p2(ClassDescriptor classDescriptor, StringBuilder sb4) throws IOException {
        if (m128434p1() || KotlinBuiltIns.m124535n0(classDescriptor.mo124825t())) {
            return;
        }
        Collection<KotlinType> collectionMo125053f = classDescriptor.mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        if (collectionMo125053f.isEmpty()) {
            return;
        }
        if (collectionMo125053f.size() == 1 && KotlinBuiltIns.m124520b0(collectionMo125053f.iterator().next())) {
            return;
        }
        m128432o2(sb4);
        sb4.append(": ");
        CollectionsKt___CollectionsKt.m123298B0(collectionMo125053f, sb4, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new C28108p(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: q */
    public void mo128436q(@NotNull RenderingFormat renderingFormat) {
        Intrinsics.checkNotNullParameter(renderingFormat, "<set-?>");
        this.f163166m.mo128436q(renderingFormat);
    }

    /* renamed from: q0 */
    public final void m128437q0(StringBuilder sb4, DeclarationDescriptor declarationDescriptor) {
        DeclarationDescriptor declarationDescriptorMo124658b;
        String name;
        if ((declarationDescriptor instanceof PackageFragmentDescriptor) || (declarationDescriptor instanceof PackageViewDescriptor) || (declarationDescriptorMo124658b = declarationDescriptor.mo124658b()) == null || (declarationDescriptorMo124658b instanceof ModuleDescriptor)) {
            return;
        }
        sb4.append(" ");
        sb4.append(m128383X1("defined in"));
        sb4.append(" ");
        FqNameUnsafe fqNameUnsafeM128609m = DescriptorUtils.m128609m(declarationDescriptorMo124658b);
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafeM128609m, "getFqName(...)");
        sb4.append(fqNameUnsafeM128609m.m127867e() ? "root package" : mo128292U(fqNameUnsafeM128609m));
        if (m128428n1() && (declarationDescriptorMo124658b instanceof PackageFragmentDescriptor) && (declarationDescriptor instanceof DeclarationDescriptorWithSource) && (name = ((DeclarationDescriptorWithSource) declarationDescriptor).mo124660i().mo124965b().getName()) != null) {
            sb4.append(" ");
            sb4.append(m128383X1("in file"));
            sb4.append(" ");
            sb4.append(name);
        }
    }

    /* renamed from: q1 */
    public boolean m128438q1() {
        return this.f163166m.m128527q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: r */
    public void mo128439r(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.checkNotNullParameter(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f163166m.mo128439r(annotationArgumentsRenderingPolicy);
    }

    /* renamed from: r0 */
    public final void m128440r0(StringBuilder sb4, List<? extends TypeProjection> list) throws IOException {
        CollectionsKt___CollectionsKt.m123298B0(list, sb4, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new C28106n(this));
    }

    /* renamed from: r1 */
    public final String m128441r1() {
        return m128450u0(">");
    }

    /* renamed from: r2 */
    public final void m128442r2(FunctionDescriptor functionDescriptor, StringBuilder sb4) {
        m128390a2(sb4, functionDescriptor.isSuspend(), "suspend");
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: s */
    public void mo128443s(@NotNull ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.checkNotNullParameter(classifierNamePolicy, "<set-?>");
        this.f163166m.mo128443s(classifierNamePolicy);
    }

    /* renamed from: s1 */
    public final boolean m128444s1(KotlinType kotlinType) {
        return FunctionTypesKt.m124505r(kotlinType) || !kotlinType.getAnnotations().isEmpty();
    }

    /* renamed from: s2 */
    public final void m128445s2(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb4) {
        m128303C1(this, sb4, typeAliasDescriptor, null, 2, null);
        DescriptorVisibility visibility = typeAliasDescriptor.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        m128347G2(visibility, sb4);
        m128381W1(typeAliasDescriptor, sb4);
        sb4.append(m128377U1("typealias"));
        sb4.append(" ");
        m128393b2(typeAliasDescriptor, sb4, true);
        List<TypeParameterDescriptor> listMo124670u = typeAliasDescriptor.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
        m128331A2(listMo124670u, sb4, false);
        m128337D1(typeAliasDescriptor, sb4);
        sb4.append(" = ");
        sb4.append(mo128294W(typeAliasDescriptor.mo124968B0()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: t */
    public void mo128446t(boolean z14) {
        this.f163166m.mo128446t(z14);
    }

    /* renamed from: t0 */
    public final String m128447t0() {
        int i14 = WhenMappings.f163170a[m128407g1().ordinal()];
        if (i14 == 1) {
            return m128450u0("->");
        }
        if (i14 == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: t1 */
    public final Modality m128448t1(MemberDescriptor memberDescriptor) {
        if (memberDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) memberDescriptor).mo124659h() == ClassKind.f160971f ? Modality.f161007h : Modality.f161004e;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = memberDescriptor.mo124658b();
        ClassDescriptor classDescriptor = declarationDescriptorMo124658b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo124658b : null;
        if (classDescriptor == null) {
            return Modality.f161004e;
        }
        if (!(memberDescriptor instanceof CallableMemberDescriptor)) {
            return Modality.f161004e;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) memberDescriptor;
        Collection<? extends CallableMemberDescriptor> collectionMo124812g = callableMemberDescriptor.mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        if (!collectionMo124812g.isEmpty() && classDescriptor.mo124663l() != Modality.f161004e) {
            return Modality.f161006g;
        }
        if (classDescriptor.mo124659h() != ClassKind.f160971f || Intrinsics.m123810e(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f160981a)) {
            return Modality.f161004e;
        }
        Modality modalityMo124663l = callableMemberDescriptor.mo124663l();
        Modality modality = Modality.f161007h;
        return modalityMo124663l == modality ? modality : Modality.f161006g;
    }

    @NotNull
    /* renamed from: t2 */
    public String m128449t2(@NotNull List<? extends TypeProjection> typeArguments) throws IOException {
        Intrinsics.checkNotNullParameter(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(m128453v1());
        m128440r0(sb4, typeArguments);
        sb4.append(m128441r1());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: u0 */
    public final String m128450u0(String str) {
        return m128407g1().mo128539b(str);
    }

    /* renamed from: u1 */
    public final boolean m128451u1(AnnotationDescriptor annotationDescriptor) {
        return Intrinsics.m123810e(annotationDescriptor.mo30115e(), StandardNames.FqNames.f160743E);
    }

    @NotNull
    /* renamed from: u2 */
    public String m128452u2(@NotNull TypeConstructor typeConstructor) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructor.mo124677c();
        if ((classifierDescriptorMo124677c instanceof TypeParameterDescriptor) || (classifierDescriptorMo124677c instanceof ClassDescriptor) || (classifierDescriptorMo124677c instanceof TypeAliasDescriptor)) {
            return m128346G1(classifierDescriptorMo124677c);
        }
        if (classifierDescriptorMo124677c == null) {
            return typeConstructor instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor) typeConstructor).m129528m(C28105m.f104194d) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + classifierDescriptorMo124677c.getClass()).toString());
    }

    /* renamed from: v1 */
    public final String m128453v1() {
        return m128450u0("<");
    }

    /* renamed from: w1 */
    public final boolean m128454w1(CallableMemberDescriptor callableMemberDescriptor) {
        return !callableMemberDescriptor.mo124812g().isEmpty();
    }

    /* renamed from: w2 */
    public final void m128455w2(StringBuilder sb4, KotlinType kotlinType, TypeConstructor typeConstructor) {
        PossiblyInnerType possiblyInnerTypeM124978d = TypeParameterUtilsKt.m124978d(kotlinType);
        if (possiblyInnerTypeM124978d != null) {
            m128414i2(sb4, possiblyInnerTypeM124978d);
        } else {
            sb4.append(m128452u2(typeConstructor));
            sb4.append(m128449t2(kotlinType.mo128790K0()));
        }
    }

    /* renamed from: x0 */
    public boolean m128456x0() {
        return this.f163166m.m128532y();
    }

    /* renamed from: x1 */
    public final void m128457x1(StringBuilder sb4, AbbreviatedType abbreviatedType) {
        RenderingFormat renderingFormatM128407g1 = m128407g1();
        RenderingFormat renderingFormat = RenderingFormat.f163264e;
        if (renderingFormatM128407g1 == renderingFormat) {
            sb4.append("<font color=\"808080\"><i>");
        }
        sb4.append(" /* ");
        sb4.append("from: ");
        m128399d2(sb4, abbreviatedType.m129400Y0());
        sb4.append(" */");
        if (m128407g1() == renderingFormat) {
            sb4.append("</i></font>");
        }
    }

    /* renamed from: y0 */
    public boolean m128458y0() {
        return this.f163166m.m128533z();
    }

    /* renamed from: y1 */
    public final void m128459y1(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb4) {
        m128381W1(propertyAccessorDescriptor, sb4);
    }

    /* renamed from: y2 */
    public final void m128460y2(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb4, boolean z14) {
        if (z14) {
            sb4.append(m128453v1());
        }
        if (m128422l1()) {
            sb4.append("/*");
            sb4.append(typeParameterDescriptor.getIndex());
            sb4.append("*/ ");
        }
        m128390a2(sb4, typeParameterDescriptor.mo124974x(), "reified");
        String strM129730i = typeParameterDescriptor.mo124973k().m129730i();
        boolean z15 = true;
        m128390a2(sb4, strM129730i.length() > 0, strM129730i);
        m128303C1(this, sb4, typeParameterDescriptor, null, 2, null);
        m128393b2(typeParameterDescriptor, sb4, z14);
        int size = typeParameterDescriptor.getUpperBounds().size();
        if ((size > 1 && !z14) || size == 1) {
            KotlinType next = typeParameterDescriptor.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.m124531j0(next)) {
                sb4.append(" : ");
                Intrinsics.m123812g(next);
                sb4.append(mo128294W(next));
            }
        } else if (z14) {
            for (KotlinType kotlinType : typeParameterDescriptor.getUpperBounds()) {
                if (!KotlinBuiltIns.m124531j0(kotlinType)) {
                    if (z15) {
                        sb4.append(" : ");
                    } else {
                        sb4.append(" & ");
                    }
                    Intrinsics.m123812g(kotlinType);
                    sb4.append(mo128294W(kotlinType));
                    z15 = false;
                }
            }
        }
        if (z14) {
            sb4.append(m128441r1());
        }
    }

    /* renamed from: z0 */
    public Function1<AnnotationDescriptor, Boolean> m128461z0() {
        return this.f163166m.m128485A();
    }

    /* renamed from: z1 */
    public final void m128462z1(FunctionDescriptor functionDescriptor, StringBuilder sb4) {
        boolean z14;
        boolean z15 = false;
        if (functionDescriptor.isOperator()) {
            Collection<? extends FunctionDescriptor> collectionMo124812g = functionDescriptor.mo124812g();
            Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
            Collection<? extends FunctionDescriptor> collection = collectionMo124812g;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((FunctionDescriptor) it.next()).isOperator()) {
                        if (m128458y0()) {
                            break;
                        }
                    }
                }
                z14 = false;
            }
            z14 = true;
        } else {
            z14 = false;
        }
        if (functionDescriptor.isInfix()) {
            Collection<? extends FunctionDescriptor> collectionMo124812g2 = functionDescriptor.mo124812g();
            Intrinsics.checkNotNullExpressionValue(collectionMo124812g2, "getOverriddenDescriptors(...)");
            Collection<? extends FunctionDescriptor> collection2 = collectionMo124812g2;
            if (collection2.isEmpty()) {
                z15 = true;
            } else {
                Iterator<T> it4 = collection2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    } else if (((FunctionDescriptor) it4.next()).isInfix()) {
                        if (m128458y0()) {
                            break;
                        }
                    }
                }
            }
        }
        m128390a2(sb4, functionDescriptor.mo124686z(), "tailrec");
        m128442r2(functionDescriptor, sb4);
        m128390a2(sb4, functionDescriptor.isInline(), "inline");
        m128390a2(sb4, z15, "infix");
        m128390a2(sb4, z14, "operator");
    }

    /* renamed from: z2 */
    public final void m128463z2(StringBuilder sb4, List<? extends TypeParameterDescriptor> list) {
        Iterator<? extends TypeParameterDescriptor> it = list.iterator();
        while (it.hasNext()) {
            m128460y2(it.next(), sb4, false);
            if (it.hasNext()) {
                sb4.append(", ");
            }
        }
    }
}
