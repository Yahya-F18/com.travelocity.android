package kotlin.reflect.jvm.internal.impl.renderer;

import fv3.C28110r;
import fv3.C28111s;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: DescriptorRendererOptionsImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorRendererOptionsImpl implements DescriptorRendererOptions {

    /* renamed from: Z */
    public static final /* synthetic */ KProperty<Object>[] f163192Z = {Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.m123844h(new MutablePropertyReference1Impl(Reflection.m123839c(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* renamed from: A */
    @NotNull
    public final ReadWriteProperty f163193A;

    /* renamed from: B */
    @NotNull
    public final ReadWriteProperty f163194B;

    /* renamed from: C */
    @NotNull
    public final ReadWriteProperty f163195C;

    /* renamed from: D */
    @NotNull
    public final ReadWriteProperty f163196D;

    /* renamed from: E */
    @NotNull
    public final ReadWriteProperty f163197E;

    /* renamed from: F */
    @NotNull
    public final ReadWriteProperty f163198F;

    /* renamed from: G */
    @NotNull
    public final ReadWriteProperty f163199G;

    /* renamed from: H */
    @NotNull
    public final ReadWriteProperty f163200H;

    /* renamed from: I */
    @NotNull
    public final ReadWriteProperty f163201I;

    /* renamed from: J */
    @NotNull
    public final ReadWriteProperty f163202J;

    /* renamed from: K */
    @NotNull
    public final ReadWriteProperty f163203K;

    /* renamed from: L */
    @NotNull
    public final ReadWriteProperty f163204L;

    /* renamed from: M */
    @NotNull
    public final ReadWriteProperty f163205M;

    /* renamed from: N */
    @NotNull
    public final ReadWriteProperty f163206N;

    /* renamed from: O */
    @NotNull
    public final ReadWriteProperty f163207O;

    /* renamed from: P */
    @NotNull
    public final ReadWriteProperty f163208P;

    /* renamed from: Q */
    @NotNull
    public final ReadWriteProperty f163209Q;

    /* renamed from: R */
    @NotNull
    public final ReadWriteProperty f163210R;

    /* renamed from: S */
    @NotNull
    public final ReadWriteProperty f163211S;

    /* renamed from: T */
    @NotNull
    public final ReadWriteProperty f163212T;

    /* renamed from: U */
    @NotNull
    public final ReadWriteProperty f163213U;

    /* renamed from: V */
    @NotNull
    public final ReadWriteProperty f163214V;

    /* renamed from: W */
    @NotNull
    public final ReadWriteProperty f163215W;

    /* renamed from: X */
    @NotNull
    public final ReadWriteProperty f163216X;

    /* renamed from: Y */
    @NotNull
    public final ReadWriteProperty f163217Y;

    /* renamed from: a */
    public boolean f163218a;

    /* renamed from: b */
    @NotNull
    public final ReadWriteProperty f163219b = m128530t0(ClassifierNamePolicy.SOURCE_CODE_QUALIFIED.f163151a);

    /* renamed from: c */
    @NotNull
    public final ReadWriteProperty f163220c;

    /* renamed from: d */
    @NotNull
    public final ReadWriteProperty f163221d;

    /* renamed from: e */
    @NotNull
    public final ReadWriteProperty f163222e;

    /* renamed from: f */
    @NotNull
    public final ReadWriteProperty f163223f;

    /* renamed from: g */
    @NotNull
    public final ReadWriteProperty f163224g;

    /* renamed from: h */
    @NotNull
    public final ReadWriteProperty f163225h;

    /* renamed from: i */
    @NotNull
    public final ReadWriteProperty f163226i;

    /* renamed from: j */
    @NotNull
    public final ReadWriteProperty f163227j;

    /* renamed from: k */
    @NotNull
    public final ReadWriteProperty f163228k;

    /* renamed from: l */
    @NotNull
    public final ReadWriteProperty f163229l;

    /* renamed from: m */
    @NotNull
    public final ReadWriteProperty f163230m;

    /* renamed from: n */
    @NotNull
    public final ReadWriteProperty f163231n;

    /* renamed from: o */
    @NotNull
    public final ReadWriteProperty f163232o;

    /* renamed from: p */
    @NotNull
    public final ReadWriteProperty f163233p;

    /* renamed from: q */
    @NotNull
    public final ReadWriteProperty f163234q;

    /* renamed from: r */
    @NotNull
    public final ReadWriteProperty f163235r;

    /* renamed from: s */
    @NotNull
    public final ReadWriteProperty f163236s;

    /* renamed from: t */
    @NotNull
    public final ReadWriteProperty f163237t;

    /* renamed from: u */
    @NotNull
    public final ReadWriteProperty f163238u;

    /* renamed from: v */
    @NotNull
    public final ReadWriteProperty f163239v;

    /* renamed from: w */
    @NotNull
    public final ReadWriteProperty f163240w;

    /* renamed from: x */
    @NotNull
    public final ReadWriteProperty f163241x;

    /* renamed from: y */
    @NotNull
    public final ReadWriteProperty f163242y;

    /* renamed from: z */
    @NotNull
    public final ReadWriteProperty f163243z;

    public DescriptorRendererOptionsImpl() {
        Boolean bool = Boolean.TRUE;
        this.f163220c = m128530t0(bool);
        this.f163221d = m128530t0(bool);
        this.f163222e = m128530t0(DescriptorRendererModifier.f163173f);
        Boolean bool2 = Boolean.FALSE;
        this.f163223f = m128530t0(bool2);
        this.f163224g = m128530t0(bool2);
        this.f163225h = m128530t0(bool2);
        this.f163226i = m128530t0(bool2);
        this.f163227j = m128530t0(bool2);
        this.f163228k = m128530t0(bool);
        this.f163229l = m128530t0(bool2);
        this.f163230m = m128530t0(bool2);
        this.f163231n = m128530t0(bool2);
        this.f163232o = m128530t0(bool);
        this.f163233p = m128530t0(bool);
        this.f163234q = m128530t0(bool2);
        this.f163235r = m128530t0(bool2);
        this.f163236s = m128530t0(bool2);
        this.f163237t = m128530t0(bool2);
        this.f163238u = m128530t0(bool2);
        this.f163239v = m128530t0(null);
        this.f163240w = m128530t0(bool2);
        this.f163241x = m128530t0(bool2);
        this.f163242y = m128530t0(C28110r.f104199d);
        this.f163243z = m128530t0(C28111s.f104200d);
        this.f163193A = m128530t0(bool);
        this.f163194B = m128530t0(OverrideRenderingPolicy.f163249e);
        this.f163195C = m128530t0(DescriptorRenderer.ValueParametersHandler.DEFAULT.f163165a);
        this.f163196D = m128530t0(RenderingFormat.f163263d);
        this.f163197E = m128530t0(ParameterNameRenderingPolicy.f163253d);
        this.f163198F = m128530t0(bool2);
        this.f163199G = m128530t0(bool2);
        this.f163200H = m128530t0(PropertyAccessorRenderingPolicy.f163259e);
        this.f163201I = m128530t0(bool2);
        this.f163202J = m128530t0(bool2);
        this.f163203K = m128530t0(C41081x.m123629e());
        this.f163204L = m128530t0(ExcludedTypeAnnotations.f163245a.m128534a());
        this.f163205M = m128530t0(null);
        this.f163206N = m128530t0(AnnotationArgumentsRenderingPolicy.f163142f);
        this.f163207O = m128530t0(bool2);
        this.f163208P = m128530t0(bool);
        this.f163209Q = m128530t0(bool);
        this.f163210R = m128530t0(bool2);
        this.f163211S = m128530t0(bool2);
        this.f163212T = m128530t0(bool);
        this.f163213U = m128530t0(bool);
        this.f163214V = m128530t0(bool2);
        this.f163215W = m128530t0(bool2);
        this.f163216X = m128530t0(bool2);
        this.f163217Y = m128530t0(bool);
    }

    /* renamed from: u0 */
    public static final KotlinType m128482u0(KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* renamed from: x */
    public static final String m128484x(ValueParameterDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "...";
    }

    /* renamed from: A */
    public Function1<AnnotationDescriptor, Boolean> m128485A() {
        return (Function1) this.f163205M.getValue(this, f163192Z[37]);
    }

    /* renamed from: B */
    public boolean m128486B() {
        return ((Boolean) this.f163216X.getValue(this, f163192Z[48])).booleanValue();
    }

    /* renamed from: C */
    public boolean m128487C() {
        return ((Boolean) this.f163226i.getValue(this, f163192Z[7])).booleanValue();
    }

    @NotNull
    /* renamed from: D */
    public ClassifierNamePolicy m128488D() {
        return (ClassifierNamePolicy) this.f163219b.getValue(this, f163192Z[0]);
    }

    /* renamed from: E */
    public Function1<ValueParameterDescriptor, String> m128489E() {
        return (Function1) this.f163243z.getValue(this, f163192Z[24]);
    }

    /* renamed from: F */
    public boolean m128490F() {
        return ((Boolean) this.f163202J.getValue(this, f163192Z[34])).booleanValue();
    }

    @NotNull
    /* renamed from: G */
    public Set<FqName> m128491G() {
        return (Set) this.f163203K.getValue(this, f163192Z[35]);
    }

    /* renamed from: H */
    public boolean m128492H() {
        return ((Boolean) this.f163212T.getValue(this, f163192Z[44])).booleanValue();
    }

    /* renamed from: I */
    public boolean m128493I() {
        return ((Boolean) this.f163238u.getValue(this, f163192Z[19])).booleanValue();
    }

    /* renamed from: J */
    public boolean m128494J() {
        return ((Boolean) this.f163217Y.getValue(this, f163192Z[49])).booleanValue();
    }

    @NotNull
    /* renamed from: K */
    public Set<DescriptorRendererModifier> m128495K() {
        return (Set) this.f163222e.getValue(this, f163192Z[3]);
    }

    /* renamed from: L */
    public boolean m128496L() {
        return ((Boolean) this.f163231n.getValue(this, f163192Z[12])).booleanValue();
    }

    @NotNull
    /* renamed from: M */
    public OverrideRenderingPolicy m128497M() {
        return (OverrideRenderingPolicy) this.f163194B.getValue(this, f163192Z[26]);
    }

    @NotNull
    /* renamed from: N */
    public ParameterNameRenderingPolicy m128498N() {
        return (ParameterNameRenderingPolicy) this.f163197E.getValue(this, f163192Z[29]);
    }

    /* renamed from: O */
    public boolean m128499O() {
        return ((Boolean) this.f163213U.getValue(this, f163192Z[45])).booleanValue();
    }

    /* renamed from: P */
    public boolean m128500P() {
        return ((Boolean) this.f163215W.getValue(this, f163192Z[47])).booleanValue();
    }

    @NotNull
    /* renamed from: Q */
    public PropertyAccessorRenderingPolicy m128501Q() {
        return (PropertyAccessorRenderingPolicy) this.f163200H.getValue(this, f163192Z[32]);
    }

    /* renamed from: R */
    public Function1<ConstantValue<?>, String> m128502R() {
        return (Function1) this.f163239v.getValue(this, f163192Z[20]);
    }

    /* renamed from: S */
    public boolean m128503S() {
        return ((Boolean) this.f163198F.getValue(this, f163192Z[30])).booleanValue();
    }

    /* renamed from: T */
    public boolean m128504T() {
        return ((Boolean) this.f163211S.getValue(this, f163192Z[43])).booleanValue();
    }

    /* renamed from: U */
    public boolean m128505U() {
        return ((Boolean) this.f163199G.getValue(this, f163192Z[31])).booleanValue();
    }

    /* renamed from: V */
    public boolean m128506V() {
        return ((Boolean) this.f163234q.getValue(this, f163192Z[15])).booleanValue();
    }

    /* renamed from: W */
    public boolean m128507W() {
        return ((Boolean) this.f163208P.getValue(this, f163192Z[40])).booleanValue();
    }

    /* renamed from: X */
    public boolean m128508X() {
        return ((Boolean) this.f163201I.getValue(this, f163192Z[33])).booleanValue();
    }

    /* renamed from: Y */
    public boolean m128509Y() {
        return ((Boolean) this.f163233p.getValue(this, f163192Z[14])).booleanValue();
    }

    /* renamed from: Z */
    public boolean m128510Z() {
        return ((Boolean) this.f163232o.getValue(this, f163192Z[13])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: a */
    public void mo128388a(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.checkNotNullParameter(parameterNameRenderingPolicy, "<set-?>");
        this.f163197E.setValue(this, f163192Z[29], parameterNameRenderingPolicy);
    }

    /* renamed from: a0 */
    public boolean m128511a0() {
        return ((Boolean) this.f163235r.getValue(this, f163192Z[16])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: b */
    public boolean mo128391b() {
        return ((Boolean) this.f163230m.getValue(this, f163192Z[11])).booleanValue();
    }

    /* renamed from: b0 */
    public boolean m128512b0() {
        return ((Boolean) this.f163210R.getValue(this, f163192Z[42])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    @NotNull
    /* renamed from: c */
    public Set<FqName> mo128394c() {
        return (Set) this.f163204L.getValue(this, f163192Z[36]);
    }

    /* renamed from: c0 */
    public boolean m128513c0() {
        return ((Boolean) this.f163209Q.getValue(this, f163192Z[41])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: d */
    public boolean mo128397d() {
        return ((Boolean) this.f163225h.getValue(this, f163192Z[6])).booleanValue();
    }

    /* renamed from: d0 */
    public boolean m128514d0() {
        return ((Boolean) this.f163193A.getValue(this, f163192Z[25])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    @NotNull
    /* renamed from: e */
    public AnnotationArgumentsRenderingPolicy mo128400e() {
        return (AnnotationArgumentsRenderingPolicy) this.f163206N.getValue(this, f163192Z[38]);
    }

    /* renamed from: e0 */
    public boolean m128515e0() {
        return ((Boolean) this.f163224g.getValue(this, f163192Z[5])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: f */
    public void mo128403f(@NotNull Set<FqName> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f163204L.setValue(this, f163192Z[36], set);
    }

    /* renamed from: f0 */
    public boolean m128516f0() {
        return ((Boolean) this.f163223f.getValue(this, f163192Z[4])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: g */
    public void mo128406g(@NotNull Set<? extends DescriptorRendererModifier> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.f163222e.setValue(this, f163192Z[3], set);
    }

    @NotNull
    /* renamed from: g0 */
    public RenderingFormat m128517g0() {
        return (RenderingFormat) this.f163196D.getValue(this, f163192Z[28]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: h */
    public void mo128409h(boolean z14) {
        this.f163227j.setValue(this, f163192Z[8], Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: h0 */
    public Function1<KotlinType, KotlinType> m128518h0() {
        return (Function1) this.f163242y.getValue(this, f163192Z[23]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: i */
    public void mo128412i(boolean z14) {
        this.f163225h.setValue(this, f163192Z[6], Boolean.valueOf(z14));
    }

    /* renamed from: i0 */
    public boolean m128519i0() {
        return ((Boolean) this.f163237t.getValue(this, f163192Z[18])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: j */
    public boolean mo128415j() {
        return DescriptorRendererOptions.DefaultImpls.m128479a(this);
    }

    /* renamed from: j0 */
    public boolean m128520j0() {
        return ((Boolean) this.f163228k.getValue(this, f163192Z[9])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: k */
    public void mo128418k(boolean z14) {
        this.f163240w.setValue(this, f163192Z[21], Boolean.valueOf(z14));
    }

    @NotNull
    /* renamed from: k0 */
    public DescriptorRenderer.ValueParametersHandler m128521k0() {
        return (DescriptorRenderer.ValueParametersHandler) this.f163195C.getValue(this, f163192Z[27]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: l */
    public boolean mo128421l() {
        return DescriptorRendererOptions.DefaultImpls.m128480b(this);
    }

    /* renamed from: l0 */
    public boolean m128522l0() {
        return ((Boolean) this.f163227j.getValue(this, f163192Z[8])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: m */
    public void mo128424m(boolean z14) {
        this.f163223f.setValue(this, f163192Z[4], Boolean.valueOf(z14));
    }

    /* renamed from: m0 */
    public boolean m128523m0() {
        return ((Boolean) this.f163220c.getValue(this, f163192Z[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: n */
    public void mo128427n(boolean z14) {
        this.f163220c.setValue(this, f163192Z[1], Boolean.valueOf(z14));
    }

    /* renamed from: n0 */
    public boolean m128524n0() {
        return ((Boolean) this.f163221d.getValue(this, f163192Z[2])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: o */
    public void mo128430o(boolean z14) {
        this.f163241x.setValue(this, f163192Z[22], Boolean.valueOf(z14));
    }

    /* renamed from: o0 */
    public boolean m128525o0() {
        return ((Boolean) this.f163229l.getValue(this, f163192Z[10])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: p */
    public void mo128433p(boolean z14) {
        this.f163198F.setValue(this, f163192Z[30], Boolean.valueOf(z14));
    }

    /* renamed from: p0 */
    public boolean m128526p0() {
        return ((Boolean) this.f163241x.getValue(this, f163192Z[22])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: q */
    public void mo128436q(@NotNull RenderingFormat renderingFormat) {
        Intrinsics.checkNotNullParameter(renderingFormat, "<set-?>");
        this.f163196D.setValue(this, f163192Z[28], renderingFormat);
    }

    /* renamed from: q0 */
    public boolean m128527q0() {
        return ((Boolean) this.f163240w.getValue(this, f163192Z[21])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: r */
    public void mo128439r(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.checkNotNullParameter(annotationArgumentsRenderingPolicy, "<set-?>");
        this.f163206N.setValue(this, f163192Z[38], annotationArgumentsRenderingPolicy);
    }

    /* renamed from: r0 */
    public final boolean m128528r0() {
        return this.f163218a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: s */
    public void mo128443s(@NotNull ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.checkNotNullParameter(classifierNamePolicy, "<set-?>");
        this.f163219b.setValue(this, f163192Z[0], classifierNamePolicy);
    }

    /* renamed from: s0 */
    public final void m128529s0() {
        this.f163218a = true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions
    /* renamed from: t */
    public void mo128446t(boolean z14) {
        this.f163199G.setValue(this, f163192Z[31], Boolean.valueOf(z14));
    }

    /* renamed from: t0 */
    public final <T> ReadWriteProperty<DescriptorRendererOptionsImpl, T> m128530t0(final T t14) {
        Delegates delegates = Delegates.f160366a;
        return new ObservableProperty<T>(t14) { // from class: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptionsImpl$property$$inlined$vetoable$1
            @Override // kotlin.properties.ObservableProperty
            public boolean beforeChange(KProperty<?> property, T t15, T t16) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (this.m128528r0()) {
                    throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
                }
                return true;
            }
        };
    }

    @NotNull
    /* renamed from: w */
    public final DescriptorRendererOptionsImpl m128531w() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
        Iterator itM123776a = ArrayIteratorKt.m123776a(DescriptorRendererOptionsImpl.class.getDeclaredFields());
        while (itM123776a.hasNext()) {
            Field field = (Field) itM123776a.next();
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    C41405k.m130413P(name, "is", false, 2, null);
                    KClass kClassM123839c = Reflection.m123839c(DescriptorRendererOptionsImpl.class);
                    String name2 = field.getName();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("get");
                    String name3 = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb4.append(name3);
                    field.set(descriptorRendererOptionsImpl, descriptorRendererOptionsImpl.m128530t0(observableProperty.getValue(this, new PropertyReference1Impl(kClassM123839c, name2, sb4.toString()))));
                }
            }
        }
        return descriptorRendererOptionsImpl;
    }

    /* renamed from: y */
    public boolean m128532y() {
        return ((Boolean) this.f163236s.getValue(this, f163192Z[17])).booleanValue();
    }

    /* renamed from: z */
    public boolean m128533z() {
        return ((Boolean) this.f163207O.getValue(this, f163192Z[39])).booleanValue();
    }
}
