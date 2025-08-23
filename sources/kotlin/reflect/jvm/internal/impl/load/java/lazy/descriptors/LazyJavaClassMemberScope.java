package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;
import zu3.C88605j;
import zu3.C88607k;
import zu3.C88609l;
import zu3.C88611m;
import zu3.C88613n;
import zu3.C88615o;
import zu3.C88617p;
import zu3.C88618q;
import zu3.C88619r;
import zu3.C88620s;

/* compiled from: LazyJavaClassMemberScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaClassMemberScope extends LazyJavaScope {

    /* renamed from: n */
    @NotNull
    public final ClassDescriptor f161801n;

    /* renamed from: o */
    @NotNull
    public final JavaClass f161802o;

    /* renamed from: p */
    public final boolean f161803p;

    /* renamed from: q */
    @NotNull
    public final NotNullLazyValue<List<ClassConstructorDescriptor>> f161804q;

    /* renamed from: r */
    @NotNull
    public final NotNullLazyValue<Set<Name>> f161805r;

    /* renamed from: s */
    @NotNull
    public final NotNullLazyValue<Set<Name>> f161806s;

    /* renamed from: t */
    @NotNull
    public final NotNullLazyValue<Map<Name, JavaField>> f161807t;

    /* renamed from: u */
    @NotNull
    public final MemoizedFunctionToNullable<Name, ClassDescriptor> f161808u;

    /* compiled from: LazyJavaClassMemberScope.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$a */
    public /* synthetic */ class C41189a extends FunctionReference implements Function1<Name, Collection<? extends SimpleFunctionDescriptor>> {
        public C41189a(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "searchMethodsByNameWithoutBuiltinMagic";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(LazyJavaClassMemberScope.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).m125911q1(p04);
        }
    }

    /* compiled from: LazyJavaClassMemberScope.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$b */
    public /* synthetic */ class C41190b extends FunctionReference implements Function1<Name, Collection<? extends SimpleFunctionDescriptor>> {
        public C41190b(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(LazyJavaClassMemberScope.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Collection<SimpleFunctionDescriptor> invoke(Name p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return ((LazyJavaClassMemberScope) this.receiver).m125912r1(p04);
        }
    }

    public /* synthetic */ LazyJavaClassMemberScope(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, JavaClass javaClass, boolean z14, LazyJavaClassMemberScope lazyJavaClassMemberScope, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, classDescriptor, javaClass, z14, (i14 & 16) != 0 ? null : lazyJavaClassMemberScope);
    }

    /* renamed from: A0 */
    public static final Collection m125849A0(LazyJavaClassMemberScope lazyJavaClassMemberScope, Name it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return lazyJavaClassMemberScope.m125911q1(it);
    }

    /* renamed from: B0 */
    public static final Collection m125850B0(LazyJavaClassMemberScope lazyJavaClassMemberScope, Name it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return lazyJavaClassMemberScope.m125912r1(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Collection] */
    /* renamed from: D0 */
    public static final List m125851D0(LazyJavaClassMemberScope lazyJavaClassMemberScope, LazyJavaResolverContext lazyJavaResolverContext) {
        Collection<JavaConstructor> collectionMo125415p = lazyJavaClassMemberScope.f161802o.mo125415p();
        ArrayList arrayList = new ArrayList(collectionMo125415p.size());
        Iterator<JavaConstructor> it = collectionMo125415p.iterator();
        while (it.hasNext()) {
            arrayList.add(lazyJavaClassMemberScope.m125909o1(it.next()));
        }
        if (lazyJavaClassMemberScope.f161802o.mo125397D()) {
            ClassConstructorDescriptor classConstructorDescriptorM125878G0 = lazyJavaClassMemberScope.m125878G0();
            String strM126418c = MethodSignatureMappingKt.m126418c(classConstructorDescriptorM125878G0, false, false, 2, null);
            if (arrayList.isEmpty()) {
                arrayList.add(classConstructorDescriptorM125878G0);
                lazyJavaResolverContext.m125787a().m125759h().mo125702a(lazyJavaClassMemberScope.f161802o, classConstructorDescriptorM125878G0);
            } else {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.m123810e(MethodSignatureMappingKt.m126418c((ClassConstructorDescriptor) it4.next(), false, false, 2, null), strM126418c)) {
                        break;
                    }
                }
                arrayList.add(classConstructorDescriptorM125878G0);
                lazyJavaResolverContext.m125787a().m125759h().mo125702a(lazyJavaClassMemberScope.f161802o, classConstructorDescriptorM125878G0);
            }
        }
        lazyJavaResolverContext.m125787a().m125774w().mo128902a(lazyJavaClassMemberScope.mo125889R(), arrayList, lazyJavaResolverContext);
        SignatureEnhancement signatureEnhancementM125769r = lazyJavaResolverContext.m125787a().m125769r();
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayListM123531r = arrayList;
        if (zIsEmpty) {
            arrayListM123531r = C41063f.m123531r(lazyJavaClassMemberScope.m125877F0());
        }
        return CollectionsKt.m123352q1(signatureEnhancementM125769r.m126226p(lazyJavaResolverContext, arrayListM123531r));
    }

    /* renamed from: L0 */
    public static /* synthetic */ JavaPropertyDescriptor m125852L0(LazyJavaClassMemberScope lazyJavaClassMemberScope, JavaMethod javaMethod, KotlinType kotlinType, Modality modality, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            kotlinType = null;
        }
        return lazyJavaClassMemberScope.m125882K0(javaMethod, kotlinType, modality);
    }

    /* renamed from: U0 */
    public static final Map m125853U0(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        Collection<JavaField> collectionMo125409d = lazyJavaClassMemberScope.f161802o.mo125409d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo125409d) {
            if (((JavaField) obj).mo125437K()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((JavaField) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    /* renamed from: Y0 */
    public static final Set m125854Y0(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        return CollectionsKt.m123362v1(lazyJavaResolverContext.m125787a().m125774w().mo128904c(lazyJavaClassMemberScope.mo125889R(), lazyJavaResolverContext));
    }

    /* renamed from: g1 */
    public static final Collection m125856g1(SimpleFunctionDescriptor simpleFunctionDescriptor, LazyJavaClassMemberScope lazyJavaClassMemberScope, Name accessorName) {
        Intrinsics.checkNotNullParameter(accessorName, "accessorName");
        return Intrinsics.m123810e(simpleFunctionDescriptor.getName(), accessorName) ? C41062e.m123518e(simpleFunctionDescriptor) : CollectionsKt.m123319V0(lazyJavaClassMemberScope.m125911q1(accessorName), lazyJavaClassMemberScope.m125912r1(accessorName));
    }

    /* renamed from: h1 */
    public static final Set m125858h1(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        return CollectionsKt.m123362v1(lazyJavaClassMemberScope.f161802o.mo125416s());
    }

    /* renamed from: i1 */
    public static final ClassDescriptor m125860i1(LazyJavaClassMemberScope lazyJavaClassMemberScope, LazyJavaResolverContext lazyJavaResolverContext, Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (lazyJavaClassMemberScope.f161805r.invoke().contains(name)) {
            JavaClassFinder javaClassFinderM125755d = lazyJavaResolverContext.m125787a().m125755d();
            ClassId classIdM128884n = DescriptorUtilsKt.m128884n(lazyJavaClassMemberScope.mo125889R());
            Intrinsics.m123812g(classIdM128884n);
            JavaClass javaClassMo125316b = javaClassFinderM125755d.mo125316b(new JavaClassFinder.Request(classIdM128884n.m127841d(name), null, lazyJavaClassMemberScope.f161802o, 2, null));
            if (javaClassMo125316b == null) {
                return null;
            }
            LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(lazyJavaResolverContext, lazyJavaClassMemberScope.mo125889R(), javaClassMo125316b, null, 8, null);
            lazyJavaResolverContext.m125787a().m125756e().mo125543a(lazyJavaClassDescriptor);
            return lazyJavaClassDescriptor;
        }
        if (!lazyJavaClassMemberScope.f161806s.invoke().contains(name)) {
            JavaField javaField = lazyJavaClassMemberScope.f161807t.invoke().get(name);
            if (javaField == null) {
                return null;
            }
            return EnumEntrySyntheticClassDescriptor.m125088L0(lazyJavaResolverContext.m125791e(), lazyJavaClassMemberScope.mo125889R(), name, lazyJavaResolverContext.m125791e().mo129359e(new C88620s(lazyJavaClassMemberScope)), LazyJavaAnnotationsKt.m125782a(lazyJavaResolverContext, javaField), lazyJavaResolverContext.m125787a().m125771t().mo125339a(javaField));
        }
        List<ClassDescriptor> listM123516c = C41062e.m123516c();
        lazyJavaResolverContext.m125787a().m125774w().mo128909h(lazyJavaClassMemberScope.mo125889R(), name, listM123516c, lazyJavaResolverContext);
        List listM123514a = C41062e.m123514a(listM123516c);
        int size = listM123514a.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (ClassDescriptor) CollectionsKt.m123324a1(listM123514a);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listM123514a).toString());
    }

    /* renamed from: j1 */
    public static final Set m125862j1(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        return C41082y.m123637m(lazyJavaClassMemberScope.mo125093a(), lazyJavaClassMemberScope.mo125096d());
    }

    /* renamed from: z0 */
    public static final boolean m125871z0(JavaMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.mo125412h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: B */
    public void mo125872B(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        Set<SimpleFunctionDescriptor> setM125900b1 = m125900b1(name);
        if (!SpecialGenericSignatures.f161631a.m125661k(name) && !BuiltinMethodsWithSpecialGenericSignature.f161510o.m125514n(name)) {
            Set<SimpleFunctionDescriptor> set = setM125900b1;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (((FunctionDescriptor) it.next()).isSuspend()) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (m125904f1((SimpleFunctionDescriptor) obj)) {
                    arrayList.add(obj);
                }
            }
            m125915t0(result, name, arrayList, false);
            return;
        }
        SmartSet smartSetM130066a = SmartSet.f164189f.m130066a();
        Collection<? extends SimpleFunctionDescriptor> collectionM125677d = DescriptorResolverUtils.m125677d(name, setM125900b1, C41063f.m123527n(), mo125889R(), ErrorReporter.f163538a, m125977L().m125787a().m125762k().mo129843b());
        Intrinsics.checkNotNullExpressionValue(collectionM125677d, "resolveOverridesForNonStaticMembers(...)");
        m125916u0(name, result, collectionM125677d, result, new C41189a(this));
        m125916u0(name, result, collectionM125677d, smartSetM130066a, new C41190b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setM125900b1) {
            if (m125904f1((SimpleFunctionDescriptor) obj2)) {
                arrayList2.add(obj2);
            }
        }
        m125915t0(result, name, CollectionsKt.m123319V0(arrayList2, smartSetM130066a), true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: C */
    public void mo125873C(@NotNull Name name, @NotNull Collection<PropertyDescriptor> result) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.f161802o.mo125414m()) {
            m125919w0(name, result);
        }
        Set<PropertyDescriptor> setM125902d1 = m125902d1(name);
        if (setM125902d1.isEmpty()) {
            return;
        }
        SmartSet.Companion companion = SmartSet.f164189f;
        SmartSet smartSetM130066a = companion.m130066a();
        SmartSet smartSetM130066a2 = companion.m130066a();
        m125918v0(setM125902d1, result, smartSetM130066a, new C88618q(this));
        m125918v0(C41082y.m123635k(setM125902d1, smartSetM130066a), smartSetM130066a2, null, new C88619r(this));
        Collection<? extends PropertyDescriptor> collectionM125677d = DescriptorResolverUtils.m125677d(name, C41082y.m123637m(setM125902d1, smartSetM130066a2), result, mo125889R(), m125977L().m125787a().m125754c(), m125977L().m125787a().m125762k().mo129843b());
        Intrinsics.checkNotNullExpressionValue(collectionM125677d, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionM125677d);
    }

    /* renamed from: C0 */
    public final Collection<KotlinType> m125874C0() {
        if (!this.f161803p) {
            return m125977L().m125787a().m125762k().mo129844c().mo129817g(mo125889R());
        }
        Collection<KotlinType> collectionMo125053f = mo125889R().mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        return collectionMo125053f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: D */
    public Set<Name> mo125875D(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (this.f161802o.mo125414m()) {
            return mo125093a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(m125979N().invoke().mo125805d());
        Collection<KotlinType> collectionMo125053f = mo125889R().mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        Iterator<T> it = collectionMo125053f.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(linkedHashSet, ((KotlinType) it.next()).mo126073s().mo125096d());
        }
        return linkedHashSet;
    }

    /* renamed from: E0 */
    public final List<ValueParameterDescriptor> m125876E0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        LazyJavaClassMemberScope lazyJavaClassMemberScope;
        ClassConstructorDescriptorImpl classConstructorDescriptorImpl2;
        Pair pair;
        Collection<JavaMethod> collectionMo125417t = this.f161802o.mo125417t();
        ArrayList arrayList = new ArrayList(collectionMo125417t.size());
        JavaTypeAttributes javaTypeAttributesM126030b = JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionMo125417t) {
            if (Intrinsics.m123810e(((JavaMethod) obj).getName(), JvmAnnotationNames.f161572c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.m122967a();
        List<JavaMethod> list2 = (List) pair2.m122968b();
        list.size();
        JavaMethod javaMethod = (JavaMethod) CollectionsKt.firstOrNull(list);
        if (javaMethod != null) {
            JavaType returnType = javaMethod.getReturnType();
            if (returnType instanceof JavaArrayType) {
                JavaArrayType javaArrayType = (JavaArrayType) returnType;
                pair = new Pair(m125977L().m125793g().m126045l(javaArrayType, javaTypeAttributesM126030b, true), m125977L().m125793g().m126047p(javaArrayType.mo125388l(), javaTypeAttributesM126030b));
            } else {
                pair = new Pair(m125977L().m125793g().m126047p(returnType, javaTypeAttributesM126030b), null);
            }
            KotlinType kotlinType = (KotlinType) pair.m122967a();
            KotlinType kotlinType2 = (KotlinType) pair.m122968b();
            lazyJavaClassMemberScope = this;
            classConstructorDescriptorImpl2 = classConstructorDescriptorImpl;
            lazyJavaClassMemberScope.m125913s0(arrayList, classConstructorDescriptorImpl2, 0, javaMethod, kotlinType, kotlinType2);
        } else {
            lazyJavaClassMemberScope = this;
            classConstructorDescriptorImpl2 = classConstructorDescriptorImpl;
        }
        int i14 = 0;
        int i15 = javaMethod == null ? 0 : 1;
        for (JavaMethod javaMethod2 : list2) {
            lazyJavaClassMemberScope.m125913s0(arrayList, classConstructorDescriptorImpl2, i14 + i15, javaMethod2, lazyJavaClassMemberScope.m125977L().m125793g().m126047p(javaMethod2.getReturnType(), javaTypeAttributesM126030b), null);
            i14++;
        }
        return arrayList;
    }

    /* renamed from: F0 */
    public final ClassConstructorDescriptor m125877F0() {
        boolean zMo125414m = this.f161802o.mo125414m();
        if ((this.f161802o.mo125401L() || !this.f161802o.mo125398E()) && !zMo125414m) {
            return null;
        }
        ClassDescriptor classDescriptorMo125889R = mo125889R();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM125724t1 = JavaClassConstructorDescriptor.m125724t1(classDescriptorMo125889R, Annotations.f161070o0.m125012b(), true, m125977L().m125787a().m125771t().mo125339a(this.f161802o));
        Intrinsics.checkNotNullExpressionValue(javaClassConstructorDescriptorM125724t1, "createJavaConstructor(...)");
        List<ValueParameterDescriptor> listM125876E0 = zMo125414m ? m125876E0(javaClassConstructorDescriptorM125724t1) : Collections.EMPTY_LIST;
        javaClassConstructorDescriptorM125724t1.mo125125Z0(false);
        javaClassConstructorDescriptorM125724t1.m125075q1(listM125876E0, m125898Z0(classDescriptorMo125889R));
        javaClassConstructorDescriptorM125724t1.mo125124Y0(true);
        javaClassConstructorDescriptorM125724t1.m125131g1(classDescriptorMo125889R.mo124825t());
        m125977L().m125787a().m125759h().mo125702a(this.f161802o, javaClassConstructorDescriptorM125724t1);
        return javaClassConstructorDescriptorM125724t1;
    }

    /* renamed from: G0 */
    public final ClassConstructorDescriptor m125878G0() {
        ClassDescriptor classDescriptorMo125889R = mo125889R();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM125724t1 = JavaClassConstructorDescriptor.m125724t1(classDescriptorMo125889R, Annotations.f161070o0.m125012b(), true, m125977L().m125787a().m125771t().mo125339a(this.f161802o));
        Intrinsics.checkNotNullExpressionValue(javaClassConstructorDescriptorM125724t1, "createJavaConstructor(...)");
        List<ValueParameterDescriptor> listM125883M0 = m125883M0(javaClassConstructorDescriptorM125724t1);
        javaClassConstructorDescriptorM125724t1.mo125125Z0(false);
        javaClassConstructorDescriptorM125724t1.m125075q1(listM125883M0, m125898Z0(classDescriptorMo125889R));
        javaClassConstructorDescriptorM125724t1.mo125124Y0(false);
        javaClassConstructorDescriptorM125724t1.m125131g1(classDescriptorMo125889R.mo124825t());
        return javaClassConstructorDescriptorM125724t1;
    }

    /* renamed from: H0 */
    public final SimpleFunctionDescriptor m125879H0(SimpleFunctionDescriptor simpleFunctionDescriptor, CallableDescriptor callableDescriptor, Collection<? extends SimpleFunctionDescriptor> collection) {
        Collection<? extends SimpleFunctionDescriptor> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return simpleFunctionDescriptor;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : collection2) {
            if (!Intrinsics.m123810e(simpleFunctionDescriptor, simpleFunctionDescriptor2) && simpleFunctionDescriptor2.mo124881A0() == null && m125888Q0(simpleFunctionDescriptor2, callableDescriptor)) {
                FunctionDescriptor functionDescriptorBuild = simpleFunctionDescriptor.mo124884n().mo124889e().build();
                Intrinsics.m123812g(functionDescriptorBuild);
                return (SimpleFunctionDescriptor) functionDescriptorBuild;
            }
        }
        return simpleFunctionDescriptor;
    }

    /* renamed from: I0 */
    public final SimpleFunctionDescriptor m125880I0(FunctionDescriptor functionDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        Object next;
        Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (m125903e1((SimpleFunctionDescriptor) next, functionDescriptor)) {
                break;
            }
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) next;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilderMo124884n = simpleFunctionDescriptor.mo124884n();
        List<ValueParameterDescriptor> listMo124814j = functionDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        List<ValueParameterDescriptor> list = listMo124814j;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it4.next()).getType());
        }
        List<ValueParameterDescriptor> listMo124814j2 = simpleFunctionDescriptor.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j2, "getValueParameters(...)");
        copyBuilderMo124884n.mo124898n(UtilKt.m125737a(arrayList, listMo124814j2, functionDescriptor));
        copyBuilderMo124884n.mo124904t();
        copyBuilderMo124884n.mo124891g();
        copyBuilderMo124884n.mo124888d(JavaMethodDescriptor.f161703K, Boolean.TRUE);
        return (SimpleFunctionDescriptor) copyBuilderMo124884n.build();
    }

    /* renamed from: J0 */
    public final JavaPropertyDescriptor m125881J0(PropertyDescriptor propertyDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM125896X0;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM128578m = null;
        if (!m125887P0(propertyDescriptor, function1)) {
            return null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM125895W0 = m125895W0(propertyDescriptor, function1);
        Intrinsics.m123812g(simpleFunctionDescriptorM125895W0);
        if (propertyDescriptor.mo124991D()) {
            simpleFunctionDescriptorM125896X0 = m125896X0(propertyDescriptor, function1);
            Intrinsics.m123812g(simpleFunctionDescriptorM125896X0);
        } else {
            simpleFunctionDescriptorM125896X0 = null;
        }
        if (simpleFunctionDescriptorM125896X0 != null) {
            simpleFunctionDescriptorM125896X0.mo124663l();
            simpleFunctionDescriptorM125895W0.mo124663l();
        }
        JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(mo125889R(), simpleFunctionDescriptorM125895W0, simpleFunctionDescriptorM125896X0, propertyDescriptor);
        KotlinType returnType = simpleFunctionDescriptorM125895W0.getReturnType();
        Intrinsics.m123812g(returnType);
        javaForKotlinOverridePropertyDescriptor.m125238c1(returnType, C41063f.m123527n(), mo125885O(), null, C41063f.m123527n());
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM128576k = DescriptorFactory.m128576k(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM125895W0.getAnnotations(), false, false, false, simpleFunctionDescriptorM125895W0.mo124660i());
        propertyGetterDescriptorImplM128576k.m125217N0(simpleFunctionDescriptorM125895W0);
        propertyGetterDescriptorImplM128576k.m125265Q0(javaForKotlinOverridePropertyDescriptor.getType());
        Intrinsics.checkNotNullExpressionValue(propertyGetterDescriptorImplM128576k, "apply(...)");
        if (simpleFunctionDescriptorM125896X0 != null) {
            List<ValueParameterDescriptor> listMo124814j = simpleFunctionDescriptorM125896X0.mo124814j();
            Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt.firstOrNull(listMo124814j);
            if (valueParameterDescriptor == null) {
                throw new AssertionError("No parameter found for " + simpleFunctionDescriptorM125896X0);
            }
            propertySetterDescriptorImplM128578m = DescriptorFactory.m128578m(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM125896X0.getAnnotations(), valueParameterDescriptor.getAnnotations(), false, false, false, simpleFunctionDescriptorM125896X0.getVisibility(), simpleFunctionDescriptorM125896X0.mo124660i());
            propertySetterDescriptorImplM128578m.m125217N0(simpleFunctionDescriptorM125896X0);
        }
        javaForKotlinOverridePropertyDescriptor.m125232V0(propertyGetterDescriptorImplM128576k, propertySetterDescriptorImplM128578m);
        return javaForKotlinOverridePropertyDescriptor;
    }

    /* renamed from: K0 */
    public final JavaPropertyDescriptor m125882K0(JavaMethod javaMethod, KotlinType kotlinType, Modality modality) {
        JavaPropertyDescriptor javaPropertyDescriptor;
        LazyJavaClassMemberScope lazyJavaClassMemberScope;
        KotlinType kotlinTypeM125974A;
        JavaPropertyDescriptor javaPropertyDescriptorM125735g1 = JavaPropertyDescriptor.m125735g1(mo125889R(), LazyJavaAnnotationsKt.m125782a(m125977L(), javaMethod), modality, UtilsKt.m125673d(javaMethod.getVisibility()), false, javaMethod.getName(), m125977L().m125787a().m125771t().mo125339a(javaMethod), false);
        Intrinsics.checkNotNullExpressionValue(javaPropertyDescriptorM125735g1, "create(...)");
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM128569d = DescriptorFactory.m128569d(javaPropertyDescriptorM125735g1, Annotations.f161070o0.m125012b());
        Intrinsics.checkNotNullExpressionValue(propertyGetterDescriptorImplM128569d, "createDefaultGetter(...)");
        javaPropertyDescriptorM125735g1.m125232V0(propertyGetterDescriptorImplM128569d, null);
        if (kotlinType == null) {
            LazyJavaResolverContext lazyJavaResolverContextM125747i = ContextKt.m125747i(m125977L(), javaPropertyDescriptorM125735g1, javaMethod, 0, 4, null);
            javaPropertyDescriptor = javaPropertyDescriptorM125735g1;
            lazyJavaClassMemberScope = this;
            kotlinTypeM125974A = lazyJavaClassMemberScope.m125974A(javaMethod, lazyJavaResolverContextM125747i);
        } else {
            javaPropertyDescriptor = javaPropertyDescriptorM125735g1;
            lazyJavaClassMemberScope = this;
            kotlinTypeM125974A = kotlinType;
        }
        javaPropertyDescriptor.m125238c1(kotlinTypeM125974A, C41063f.m123527n(), lazyJavaClassMemberScope.mo125885O(), null, C41063f.m123527n());
        propertyGetterDescriptorImplM128569d.m125265Q0(kotlinTypeM125974A);
        return javaPropertyDescriptor;
    }

    /* renamed from: M0 */
    public final List<ValueParameterDescriptor> m125883M0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Collection<JavaRecordComponent> collectionMo125396C = this.f161802o.mo125396C();
        ArrayList arrayList = new ArrayList(collectionMo125396C.size());
        JavaTypeAttributes javaTypeAttributesM126030b = JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 6, null);
        Iterator<T> it = collectionMo125396C.iterator();
        int i14 = 0;
        while (true) {
            int i15 = i14;
            if (!it.hasNext()) {
                return arrayList;
            }
            i14 = i15 + 1;
            JavaRecordComponent javaRecordComponent = (JavaRecordComponent) it.next();
            KotlinType kotlinTypeM126047p = m125977L().m125793g().m126047p(javaRecordComponent.getType(), javaTypeAttributesM126030b);
            arrayList.add(new ValueParameterDescriptorImpl(classConstructorDescriptorImpl, null, i15, Annotations.f161070o0.m125012b(), javaRecordComponent.getName(), kotlinTypeM126047p, false, false, false, javaRecordComponent.mo125452i() ? m125977L().m125787a().m125764m().mo124917q().m124576k(kotlinTypeM126047p) : null, m125977L().m125787a().m125771t().mo125339a(javaRecordComponent)));
        }
    }

    /* renamed from: N0 */
    public final SimpleFunctionDescriptor m125884N0(SimpleFunctionDescriptor simpleFunctionDescriptor, Name name) {
        FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilderMo124884n = simpleFunctionDescriptor.mo124884n();
        copyBuilderMo124884n.mo124890f(name);
        copyBuilderMo124884n.mo124904t();
        copyBuilderMo124884n.mo124891g();
        FunctionDescriptor functionDescriptorBuild = copyBuilderMo124884n.build();
        Intrinsics.m123812g(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: O */
    public ReceiverParameterDescriptor mo125885O() {
        return DescriptorUtils.m128608l(mo125889R());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor m125886O0(kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor r5) {
        /*
            r4 = this;
            java.util.List r4 = r5.mo124814j()
            java.lang.String r0 = "getValueParameters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m123306I0(r4)
            kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor r4 = (kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor) r4
            r1 = 0
            if (r4 == 0) goto L7d
            kotlin.reflect.jvm.internal.impl.types.KotlinType r2 = r4.getType()
            kotlin.reflect.jvm.internal.impl.types.TypeConstructor r2 = r2.mo128792M0()
            kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor r2 = r2.mo124677c()
            if (r2 == 0) goto L35
            kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe r2 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.m128886p(r2)
            if (r2 == 0) goto L35
            boolean r3 = r2.m127868f()
            if (r3 == 0) goto L2d
            goto L2e
        L2d:
            r2 = r1
        L2e:
            if (r2 == 0) goto L35
            kotlin.reflect.jvm.internal.impl.name.FqName r2 = r2.m127874l()
            goto L36
        L35:
            r2 = r1
        L36:
            kotlin.reflect.jvm.internal.impl.name.FqName r3 = kotlin.reflect.jvm.internal.impl.builtins.StandardNames.f160730v
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r3)
            if (r2 == 0) goto L3f
            goto L40
        L3f:
            r4 = r1
        L40:
            if (r4 != 0) goto L43
            goto L7d
        L43:
            kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor$CopyBuilder r1 = r5.mo124884n()
            java.util.List r5 = r5.mo124814j()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r0 = 1
            java.util.List r5 = kotlin.collections.CollectionsKt.m123345n0(r5, r0)
            kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor$CopyBuilder r5 = r1.mo124898n(r5)
            kotlin.reflect.jvm.internal.impl.types.KotlinType r4 = r4.getType()
            java.util.List r4 = r4.mo128790K0()
            r1 = 0
            java.lang.Object r4 = r4.get(r1)
            kotlin.reflect.jvm.internal.impl.types.TypeProjection r4 = (kotlin.reflect.jvm.internal.impl.types.TypeProjection) r4
            kotlin.reflect.jvm.internal.impl.types.KotlinType r4 = r4.getType()
            kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor$CopyBuilder r4 = r5.mo124892h(r4)
            kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor r4 = r4.build()
            kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor r4 = (kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor) r4
            r5 = r4
            kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl r5 = (kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl) r5
            if (r5 == 0) goto L7c
            r5.m125132h1(r0)
        L7c:
            return r4
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope.m125886O0(kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor):kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor");
    }

    /* renamed from: P0 */
    public final boolean m125887P0(PropertyDescriptor propertyDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        if (JavaDescriptorUtilKt.m125809a(propertyDescriptor)) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM125895W0 = m125895W0(propertyDescriptor, function1);
        SimpleFunctionDescriptor simpleFunctionDescriptorM125896X0 = m125896X0(propertyDescriptor, function1);
        if (simpleFunctionDescriptorM125895W0 == null) {
            return false;
        }
        if (propertyDescriptor.mo124991D()) {
            return simpleFunctionDescriptorM125896X0 != null && simpleFunctionDescriptorM125896X0.mo124663l() == simpleFunctionDescriptorM125895W0.mo124663l();
        }
        return true;
    }

    /* renamed from: Q0 */
    public final boolean m125888Q0(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil.OverrideCompatibilityInfo.Result resultM128684c = OverridingUtil.f163284f.m128676F(callableDescriptor2, callableDescriptor, true).m128684c();
        Intrinsics.checkNotNullExpressionValue(resultM128684c, "getResult(...)");
        return resultM128684c == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.f161539a.m125562a(callableDescriptor2, callableDescriptor);
    }

    /* renamed from: R0 */
    public final boolean m125890R0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f161631a;
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Name nameM125652b = companion.m125652b(name);
        if (nameM125652b == null) {
            return false;
        }
        Set<SimpleFunctionDescriptor> setM125900b1 = m125900b1(nameM125652b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM125900b1) {
            if (SpecialBuiltinMembers.m125632d((SimpleFunctionDescriptor) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM125884N0 = m125884N0(simpleFunctionDescriptor, nameM125652b);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m125891S0((SimpleFunctionDescriptor) it.next(), simpleFunctionDescriptorM125884N0)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: S0 */
    public final boolean m125891S0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        if (BuiltinMethodsWithDifferentJvmName.f161509o.m125506m(simpleFunctionDescriptor)) {
            functionDescriptor = functionDescriptor.mo125214K0();
        }
        Intrinsics.m123812g(functionDescriptor);
        return m125888Q0(functionDescriptor, simpleFunctionDescriptor);
    }

    /* renamed from: T0 */
    public final boolean m125892T0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM125886O0 = m125886O0(simpleFunctionDescriptor);
        if (simpleFunctionDescriptorM125886O0 == null) {
            return false;
        }
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Set<SimpleFunctionDescriptor> setM125900b1 = m125900b1(name);
        if ((setM125900b1 instanceof Collection) && setM125900b1.isEmpty()) {
            return false;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : setM125900b1) {
            if (simpleFunctionDescriptor2.isSuspend() && m125888Q0(simpleFunctionDescriptorM125886O0, simpleFunctionDescriptor2)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: V */
    public boolean mo125893V(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.checkNotNullParameter(javaMethodDescriptor, "<this>");
        if (this.f161802o.mo125414m()) {
            return false;
        }
        return m125904f1(javaMethodDescriptor);
    }

    /* renamed from: V0 */
    public final SimpleFunctionDescriptor m125894V0(PropertyDescriptor propertyDescriptor, String str, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        Name nameM127885m = Name.m127885m(str);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        Iterator<T> it = function1.invoke(nameM127885m).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo124814j().size() == 0) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f163875a;
                KotlinType returnType = simpleFunctionDescriptor2.getReturnType();
                if (returnType == null ? false : kotlinTypeChecker.mo129808d(returnType, propertyDescriptor.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    /* renamed from: W0 */
    public final SimpleFunctionDescriptor m125895W0(PropertyDescriptor propertyDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        PropertyGetterDescriptor propertyGetterDescriptorMo124956f = propertyDescriptor.mo124956f();
        PropertyGetterDescriptor propertyGetterDescriptor = propertyGetterDescriptorMo124956f != null ? (PropertyGetterDescriptor) SpecialBuiltinMembers.m125635g(propertyGetterDescriptorMo124956f) : null;
        String strM125525b = propertyGetterDescriptor != null ? ClassicBuiltinSpecialProperties.f161517a.m125525b(propertyGetterDescriptor) : null;
        if (strM125525b != null && !SpecialBuiltinMembers.m125640l(mo125889R(), propertyGetterDescriptor)) {
            return m125894V0(propertyDescriptor, strM125525b, function1);
        }
        String strM127888b = propertyDescriptor.getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return m125894V0(propertyDescriptor, JvmAbi.m125593b(strM127888b), function1);
    }

    /* renamed from: X0 */
    public final SimpleFunctionDescriptor m125896X0(PropertyDescriptor propertyDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        KotlinType returnType;
        String strM127888b = propertyDescriptor.getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        Name nameM127885m = Name.m127885m(JvmAbi.m125596e(strM127888b));
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        Iterator<T> it = function1.invoke(nameM127885m).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo124814j().size() == 1 && (returnType = simpleFunctionDescriptor2.getReturnType()) != null && KotlinBuiltIns.m124512C0(returnType)) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f163875a;
                List<ValueParameterDescriptor> listMo124814j = simpleFunctionDescriptor2.mo124814j();
                Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
                if (kotlinTypeChecker.mo129807a(((ValueParameterDescriptor) CollectionsKt.m123324a1(listMo124814j)).getType(), propertyDescriptor.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: Y */
    public LazyJavaScope.MethodSignatureData mo125897Y(@NotNull JavaMethod method, @NotNull List<? extends TypeParameterDescriptor> methodTypeParameters, @NotNull KotlinType returnType, @NotNull List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        SignaturePropagator.PropagatedSignature propagatedSignatureMo125712a = m125977L().m125787a().m125770s().mo125712a(method, mo125889R(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics.checkNotNullExpressionValue(propagatedSignatureMo125712a, "resolvePropagatedSignature(...)");
        KotlinType kotlinTypeM125717d = propagatedSignatureMo125712a.m125717d();
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM125717d, "getReturnType(...)");
        KotlinType kotlinTypeM125716c = propagatedSignatureMo125712a.m125716c();
        List<ValueParameterDescriptor> listM125719f = propagatedSignatureMo125712a.m125719f();
        Intrinsics.checkNotNullExpressionValue(listM125719f, "getValueParameters(...)");
        List<TypeParameterDescriptor> listM125718e = propagatedSignatureMo125712a.m125718e();
        Intrinsics.checkNotNullExpressionValue(listM125718e, "getTypeParameters(...)");
        boolean zM125720g = propagatedSignatureMo125712a.m125720g();
        List<String> listM125715b = propagatedSignatureMo125712a.m125715b();
        Intrinsics.checkNotNullExpressionValue(listM125715b, "getErrors(...)");
        return new LazyJavaScope.MethodSignatureData(kotlinTypeM125717d, kotlinTypeM125716c, listM125719f, listM125718e, zM125720g, listM125715b);
    }

    /* renamed from: Z0 */
    public final DescriptorVisibility m125898Z0(ClassDescriptor classDescriptor) {
        DescriptorVisibility visibility = classDescriptor.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        if (!Intrinsics.m123810e(visibility, JavaDescriptorVisibilities.f161536b)) {
            return visibility;
        }
        DescriptorVisibility PROTECTED_AND_PACKAGE = JavaDescriptorVisibilities.f161537c;
        Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    @NotNull
    /* renamed from: a1 */
    public final NotNullLazyValue<List<ClassConstructorDescriptor>> m125899a1() {
        return this.f161804q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m125908n1(name, location);
        return super.mo125094b(name, location);
    }

    /* renamed from: b1 */
    public final Set<SimpleFunctionDescriptor> m125900b1(Name name) {
        Collection<KotlinType> collectionM125874C0 = m125874C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionM125874C0.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(linkedHashSet, ((KotlinType) it.next()).mo126073s().mo125094b(name, NoLookupLocation.f161479r));
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m125908n1(name, location);
        return super.mo125095c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo125889R() {
        return this.f161801n;
    }

    /* renamed from: d1 */
    public final Set<PropertyDescriptor> m125902d1(Name name) {
        Collection<KotlinType> collectionM125874C0 = m125874C0();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM125874C0.iterator();
        while (it.hasNext()) {
            Collection<? extends PropertyDescriptor> collectionMo125095c = ((KotlinType) it.next()).mo126073s().mo125095c(name, NoLookupLocation.f161479r);
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(collectionMo125095c, 10));
            Iterator<T> it4 = collectionMo125095c.iterator();
            while (it4.hasNext()) {
                arrayList2.add((PropertyDescriptor) it4.next());
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return CollectionsKt.m123362v1(arrayList);
    }

    /* renamed from: e1 */
    public final boolean m125903e1(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        String strM126418c = MethodSignatureMappingKt.m126418c(simpleFunctionDescriptor, false, false, 2, null);
        FunctionDescriptor functionDescriptorMo124810a = functionDescriptor.mo125214K0();
        Intrinsics.checkNotNullExpressionValue(functionDescriptorMo124810a, "getOriginal(...)");
        return Intrinsics.m123810e(strM126418c, MethodSignatureMappingKt.m126418c(functionDescriptorMo124810a, false, false, 2, null)) && !m125888Q0(simpleFunctionDescriptor, functionDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        MemoizedFunctionToNullable<Name, ClassDescriptor> memoizedFunctionToNullable;
        ClassDescriptor classDescriptorInvoke;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m125908n1(name, location);
        LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope) m125981Q();
        return (lazyJavaClassMemberScope == null || (memoizedFunctionToNullable = lazyJavaClassMemberScope.f161808u) == null || (classDescriptorInvoke = memoizedFunctionToNullable.invoke(name)) == null) ? this.f161808u.invoke(name) : classDescriptorInvoke;
    }

    /* renamed from: f1 */
    public final boolean m125904f1(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        List<Name> listM125619a = PropertiesConventionUtilKt.m125619a(name);
        if (!(listM125619a instanceof Collection) || !listM125619a.isEmpty()) {
            Iterator<T> it = listM125619a.iterator();
            while (it.hasNext()) {
                Set<PropertyDescriptor> setM125902d1 = m125902d1((Name) it.next());
                if (!(setM125902d1 instanceof Collection) || !setM125902d1.isEmpty()) {
                    for (PropertyDescriptor propertyDescriptor : setM125902d1) {
                        if (m125887P0(propertyDescriptor, new C88617p(simpleFunctionDescriptor, this))) {
                            if (!propertyDescriptor.mo124991D()) {
                                String strM127888b = simpleFunctionDescriptor.getName().m127888b();
                                Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
                                if (!JvmAbi.m125595d(strM127888b)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (m125890R0(simpleFunctionDescriptor) || m125914s1(simpleFunctionDescriptor) || m125892T0(simpleFunctionDescriptor)) ? false : true;
    }

    /* renamed from: k1 */
    public final SimpleFunctionDescriptor m125905k1(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1, Collection<? extends SimpleFunctionDescriptor> collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM125880I0;
        FunctionDescriptor functionDescriptorM125509l = BuiltinMethodsWithSpecialGenericSignature.m125509l(simpleFunctionDescriptor);
        if (functionDescriptorM125509l != null && (simpleFunctionDescriptorM125880I0 = m125880I0(functionDescriptorM125509l, function1)) != null) {
            if (!m125904f1(simpleFunctionDescriptorM125880I0)) {
                simpleFunctionDescriptorM125880I0 = null;
            }
            if (simpleFunctionDescriptorM125880I0 != null) {
                return m125879H0(simpleFunctionDescriptorM125880I0, functionDescriptorM125509l, collection);
            }
        }
        return null;
    }

    /* renamed from: l1 */
    public final SimpleFunctionDescriptor m125906l1(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1, Name name, Collection<? extends SimpleFunctionDescriptor> collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) SpecialBuiltinMembers.m125635g(simpleFunctionDescriptor);
        if (simpleFunctionDescriptor2 == null) {
            return null;
        }
        String strM125633e = SpecialBuiltinMembers.m125633e(simpleFunctionDescriptor2);
        Intrinsics.m123812g(strM125633e);
        Name nameM127885m = Name.m127885m(strM125633e);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        Iterator<? extends SimpleFunctionDescriptor> it = function1.invoke(nameM127885m).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM125884N0 = m125884N0(it.next(), name);
            if (m125891S0(simpleFunctionDescriptor2, simpleFunctionDescriptorM125884N0)) {
                return m125879H0(simpleFunctionDescriptorM125884N0, simpleFunctionDescriptor2, collection);
            }
        }
        return null;
    }

    /* renamed from: m1 */
    public final SimpleFunctionDescriptor m125907m1(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        if (!simpleFunctionDescriptor.isSuspend()) {
            return null;
        }
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Iterator<T> it = function1.invoke(name).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM125886O0 = m125886O0((SimpleFunctionDescriptor) it.next());
            if (simpleFunctionDescriptorM125886O0 == null || !m125888Q0(simpleFunctionDescriptorM125886O0, simpleFunctionDescriptor)) {
                simpleFunctionDescriptorM125886O0 = null;
            }
            if (simpleFunctionDescriptorM125886O0 != null) {
                return simpleFunctionDescriptorM125886O0;
            }
        }
        return null;
    }

    /* renamed from: n1 */
    public void m125908n1(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        kotlin.reflect.jvm.internal.impl.incremental.UtilsKt.m125461a(m125977L().m125787a().m125763l(), location, mo125889R(), name);
    }

    /* renamed from: o1 */
    public final JavaClassConstructorDescriptor m125909o1(JavaConstructor javaConstructor) {
        ClassDescriptor classDescriptorMo125889R = mo125889R();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM125724t1 = JavaClassConstructorDescriptor.m125724t1(classDescriptorMo125889R, LazyJavaAnnotationsKt.m125782a(m125977L(), javaConstructor), false, m125977L().m125787a().m125771t().mo125339a(javaConstructor));
        Intrinsics.checkNotNullExpressionValue(javaClassConstructorDescriptorM125724t1, "createJavaConstructor(...)");
        LazyJavaResolverContext lazyJavaResolverContextM125746h = ContextKt.m125746h(m125977L(), javaClassConstructorDescriptorM125724t1, javaConstructor, classDescriptorMo125889R.mo124670u().size());
        LazyJavaScope.ResolvedValueParameters resolvedValueParametersM125987d0 = m125987d0(lazyJavaResolverContextM125746h, javaClassConstructorDescriptorM125724t1, javaConstructor.mo125433j());
        List<TypeParameterDescriptor> listMo124670u = classDescriptorMo125889R.mo124670u();
        Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
        List<TypeParameterDescriptor> list = listMo124670u;
        List<JavaTypeParameter> typeParameters = javaConstructor.getTypeParameters();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo125796a = lazyJavaResolverContextM125746h.m125792f().mo125796a((JavaTypeParameter) it.next());
            Intrinsics.m123812g(typeParameterDescriptorMo125796a);
            arrayList.add(typeParameterDescriptorMo125796a);
        }
        javaClassConstructorDescriptorM125724t1.m125076r1(resolvedValueParametersM125987d0.m125996a(), UtilsKt.m125673d(javaConstructor.getVisibility()), CollectionsKt.m123319V0(list, arrayList));
        javaClassConstructorDescriptorM125724t1.mo125124Y0(false);
        javaClassConstructorDescriptorM125724t1.mo125125Z0(resolvedValueParametersM125987d0.m125997b());
        javaClassConstructorDescriptorM125724t1.m125131g1(classDescriptorMo125889R.mo124825t());
        lazyJavaResolverContextM125746h.m125787a().m125759h().mo125702a(javaConstructor, javaClassConstructorDescriptorM125724t1);
        return javaClassConstructorDescriptorM125724t1;
    }

    /* renamed from: p1 */
    public final JavaMethodDescriptor m125910p1(JavaRecordComponent javaRecordComponent) {
        JavaMethodDescriptor javaMethodDescriptorM125728p1 = JavaMethodDescriptor.m125728p1(mo125889R(), LazyJavaAnnotationsKt.m125782a(m125977L(), javaRecordComponent), javaRecordComponent.getName(), m125977L().m125787a().m125771t().mo125339a(javaRecordComponent), true);
        Intrinsics.checkNotNullExpressionValue(javaMethodDescriptorM125728p1, "createJavaMethod(...)");
        javaMethodDescriptorM125728p1.mo125276o1(null, mo125885O(), C41063f.m123527n(), C41063f.m123527n(), C41063f.m123527n(), m125977L().m125793g().m126047p(javaRecordComponent.getType(), JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 6, null)), Modality.f161003d.m124911a(false, false, true), DescriptorVisibilities.f160985e, null);
        javaMethodDescriptorM125728p1.m125732s1(false, false);
        m125977L().m125787a().m125759h().mo125703b(javaRecordComponent, javaMethodDescriptorM125728p1);
        return javaMethodDescriptorM125728p1;
    }

    /* renamed from: q1 */
    public final Collection<SimpleFunctionDescriptor> m125911q1(Name name) {
        Collection<JavaMethod> collectionMo125806e = m125979N().invoke().mo125806e(name);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo125806e, 10));
        Iterator<T> it = collectionMo125806e.iterator();
        while (it.hasNext()) {
            arrayList.add(m125985Z((JavaMethod) it.next()));
        }
        return arrayList;
    }

    /* renamed from: r1 */
    public final Collection<SimpleFunctionDescriptor> m125912r1(Name name) {
        Set<SimpleFunctionDescriptor> setM125900b1 = m125900b1(name);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM125900b1) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (!SpecialBuiltinMembers.m125632d(simpleFunctionDescriptor) && BuiltinMethodsWithSpecialGenericSignature.m125509l(simpleFunctionDescriptor) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: s0 */
    public final void m125913s0(List<ValueParameterDescriptor> list, ConstructorDescriptor constructorDescriptor, int i14, JavaMethod javaMethod, KotlinType kotlinType, KotlinType kotlinType2) {
        Annotations annotationsM125012b = Annotations.f161070o0.m125012b();
        Name name = javaMethod.getName();
        KotlinType kotlinTypeM129712n = TypeUtils.m129712n(kotlinType);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129712n, "makeNotNullable(...)");
        list.add(new ValueParameterDescriptorImpl(constructorDescriptor, null, i14, annotationsM125012b, name, kotlinTypeM129712n, javaMethod.mo125443N(), false, false, kotlinType2 != null ? TypeUtils.m129712n(kotlinType2) : null, m125977L().m125787a().m125771t().mo125339a(javaMethod)));
    }

    /* renamed from: s1 */
    public final boolean m125914s1(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f161510o;
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!builtinMethodsWithSpecialGenericSignature.m125514n(name)) {
            return false;
        }
        Name name2 = simpleFunctionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        Set<SimpleFunctionDescriptor> setM125900b1 = m125900b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setM125900b1.iterator();
        while (it.hasNext()) {
            FunctionDescriptor functionDescriptorM125509l = BuiltinMethodsWithSpecialGenericSignature.m125509l((SimpleFunctionDescriptor) it.next());
            if (functionDescriptorM125509l != null) {
                arrayList.add(functionDescriptorM125509l);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            if (m125903e1(simpleFunctionDescriptor, (FunctionDescriptor) it4.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t0 */
    public final void m125915t0(Collection<SimpleFunctionDescriptor> collection, Name name, Collection<? extends SimpleFunctionDescriptor> collection2, boolean z14) {
        Collection<? extends SimpleFunctionDescriptor> collectionM125677d = DescriptorResolverUtils.m125677d(name, collection2, collection, mo125889R(), m125977L().m125787a().m125754c(), m125977L().m125787a().m125762k().mo129843b());
        Intrinsics.checkNotNullExpressionValue(collectionM125677d, "resolveOverridesForNonStaticMembers(...)");
        if (!z14) {
            collection.addAll(collectionM125677d);
            return;
        }
        Collection<? extends SimpleFunctionDescriptor> collection3 = collectionM125677d;
        List listV0 = CollectionsKt.m123319V0(collection, collection3);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection3, 10));
        for (SimpleFunctionDescriptor simpleFunctionDescriptorM125879H0 : collection3) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) SpecialBuiltinMembers.m125638j(simpleFunctionDescriptorM125879H0);
            if (simpleFunctionDescriptor == null) {
                Intrinsics.m123812g(simpleFunctionDescriptorM125879H0);
            } else {
                Intrinsics.m123812g(simpleFunctionDescriptorM125879H0);
                simpleFunctionDescriptorM125879H0 = m125879H0(simpleFunctionDescriptorM125879H0, simpleFunctionDescriptor, listV0);
            }
            arrayList.add(simpleFunctionDescriptorM125879H0);
        }
        collection.addAll(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    public String toString() {
        return "Lazy Java member scope for " + this.f161802o.mo125410e();
    }

    /* renamed from: u0 */
    public final void m125916u0(Name name, Collection<? extends SimpleFunctionDescriptor> collection, Collection<? extends SimpleFunctionDescriptor> collection2, Collection<SimpleFunctionDescriptor> collection3, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collection2) {
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(collection3, m125906l1(simpleFunctionDescriptor, function1, name, collection));
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(collection3, m125905k1(simpleFunctionDescriptor, function1, collection));
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(collection3, m125907m1(simpleFunctionDescriptor, function1));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: v */
    public Set<Name> mo125917v(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return C41082y.m123637m(this.f161805r.invoke(), this.f161807t.invoke().keySet());
    }

    /* renamed from: v0 */
    public final void m125918v0(Set<? extends PropertyDescriptor> set, Collection<PropertyDescriptor> collection, Set<PropertyDescriptor> set2, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> function1) {
        for (PropertyDescriptor propertyDescriptor : set) {
            JavaPropertyDescriptor javaPropertyDescriptorM125881J0 = m125881J0(propertyDescriptor, function1);
            if (javaPropertyDescriptorM125881J0 != null) {
                collection.add(javaPropertyDescriptorM125881J0);
                if (set2 != null) {
                    set2.add(propertyDescriptor);
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: w0 */
    public final void m125919w0(Name name, Collection<PropertyDescriptor> collection) {
        JavaMethod javaMethod = (JavaMethod) CollectionsKt.m123325b1(m125979N().invoke().mo125806e(name));
        if (javaMethod == null) {
            return;
        }
        collection.add(m125852L0(this, javaMethod, null, Modality.f161004e, 2, null));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<Name> mo125920x(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Collection<KotlinType> collectionMo125053f = mo125889R().mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        LinkedHashSet<Name> linkedHashSet = new LinkedHashSet<>();
        Iterator<T> it = collectionMo125053f.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(linkedHashSet, ((KotlinType) it.next()).mo126073s().mo125093a());
        }
        linkedHashSet.addAll(m125979N().invoke().mo125802a());
        linkedHashSet.addAll(m125979N().invoke().mo125803b());
        linkedHashSet.addAll(mo125917v(kindFilter, function1));
        linkedHashSet.addAll(m125977L().m125787a().m125774w().mo128905d(mo125889R(), m125977L()));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: y */
    public void mo125922y(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.f161802o.mo125397D() && m125979N().invoke().mo125807f(name) != null) {
            Collection<SimpleFunctionDescriptor> collection = result;
            if (collection.isEmpty()) {
                JavaRecordComponent javaRecordComponentMo125807f = m125979N().invoke().mo125807f(name);
                Intrinsics.m123812g(javaRecordComponentMo125807f);
                result.add(m125910p1(javaRecordComponentMo125807f));
            } else {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (((SimpleFunctionDescriptor) it.next()).mo124814j().isEmpty()) {
                        break;
                    }
                }
                JavaRecordComponent javaRecordComponentMo125807f2 = m125979N().invoke().mo125807f(name);
                Intrinsics.m123812g(javaRecordComponentMo125807f2);
                result.add(m125910p1(javaRecordComponentMo125807f2));
            }
        }
        m125977L().m125787a().m125774w().mo128907f(mo125889R(), name, result, m125977L());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex mo125924z() {
        return new ClassDeclaredMemberIndex(this.f161802o, C88615o.f366624d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassMemberScope(@NotNull LazyJavaResolverContext c14, @NotNull ClassDescriptor ownerDescriptor, @NotNull JavaClass jClass, boolean z14, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        super(c14, lazyJavaClassMemberScope);
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f161801n = ownerDescriptor;
        this.f161802o = jClass;
        this.f161803p = z14;
        this.f161804q = c14.m125791e().mo129359e(new C88605j(this, c14));
        this.f161805r = c14.m125791e().mo129359e(new C88607k(this));
        this.f161806s = c14.m125791e().mo129359e(new C88609l(c14, this));
        this.f161807t = c14.m125791e().mo129359e(new C88611m(this));
        this.f161808u = c14.m125791e().mo129357c(new C88613n(this, c14));
    }
}
