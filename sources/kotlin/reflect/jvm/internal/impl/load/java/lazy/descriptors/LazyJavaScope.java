package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.NotNull;
import zu3.C88588a0;
import zu3.C88590b0;
import zu3.C88592c0;
import zu3.C88594d0;
import zu3.C88596e0;
import zu3.C88598f0;
import zu3.C88600g0;
import zu3.C88602h0;
import zu3.C88604i0;
import zu3.C88606j0;
import zu3.C88626y;
import zu3.C88627z;

/* compiled from: LazyJavaScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class LazyJavaScope extends MemberScopeImpl {

    /* renamed from: m */
    public static final /* synthetic */ KProperty<Object>[] f161828m = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* renamed from: b */
    @NotNull
    public final LazyJavaResolverContext f161829b;

    /* renamed from: c */
    public final LazyJavaScope f161830c;

    /* renamed from: d */
    @NotNull
    public final NotNullLazyValue<Collection<DeclarationDescriptor>> f161831d;

    /* renamed from: e */
    @NotNull
    public final NotNullLazyValue<DeclaredMemberIndex> f161832e;

    /* renamed from: f */
    @NotNull
    public final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> f161833f;

    /* renamed from: g */
    @NotNull
    public final MemoizedFunctionToNullable<Name, PropertyDescriptor> f161834g;

    /* renamed from: h */
    @NotNull
    public final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> f161835h;

    /* renamed from: i */
    @NotNull
    public final NotNullLazyValue f161836i;

    /* renamed from: j */
    @NotNull
    public final NotNullLazyValue f161837j;

    /* renamed from: k */
    @NotNull
    public final NotNullLazyValue f161838k;

    /* renamed from: l */
    @NotNull
    public final MemoizedFunctionToNotNull<Name, List<PropertyDescriptor>> f161839l;

    /* compiled from: LazyJavaScope.kt */
    public static final class MethodSignatureData {

        /* renamed from: a */
        @NotNull
        public final KotlinType f161840a;

        /* renamed from: b */
        public final KotlinType f161841b;

        /* renamed from: c */
        @NotNull
        public final List<ValueParameterDescriptor> f161842c;

        /* renamed from: d */
        @NotNull
        public final List<TypeParameterDescriptor> f161843d;

        /* renamed from: e */
        public final boolean f161844e;

        /* renamed from: f */
        @NotNull
        public final List<String> f161845f;

        /* JADX WARN: Multi-variable type inference failed */
        public MethodSignatureData(@NotNull KotlinType returnType, KotlinType kotlinType, @NotNull List<? extends ValueParameterDescriptor> valueParameters, @NotNull List<? extends TypeParameterDescriptor> typeParameters, boolean z14, @NotNull List<String> errors) {
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
            Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.f161840a = returnType;
            this.f161841b = kotlinType;
            this.f161842c = valueParameters;
            this.f161843d = typeParameters;
            this.f161844e = z14;
            this.f161845f = errors;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m125990a() {
            return this.f161845f;
        }

        /* renamed from: b */
        public final boolean m125991b() {
            return this.f161844e;
        }

        /* renamed from: c */
        public final KotlinType m125992c() {
            return this.f161841b;
        }

        @NotNull
        /* renamed from: d */
        public final KotlinType m125993d() {
            return this.f161840a;
        }

        @NotNull
        /* renamed from: e */
        public final List<TypeParameterDescriptor> m125994e() {
            return this.f161843d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MethodSignatureData)) {
                return false;
            }
            MethodSignatureData methodSignatureData = (MethodSignatureData) obj;
            return Intrinsics.m123810e(this.f161840a, methodSignatureData.f161840a) && Intrinsics.m123810e(this.f161841b, methodSignatureData.f161841b) && Intrinsics.m123810e(this.f161842c, methodSignatureData.f161842c) && Intrinsics.m123810e(this.f161843d, methodSignatureData.f161843d) && this.f161844e == methodSignatureData.f161844e && Intrinsics.m123810e(this.f161845f, methodSignatureData.f161845f);
        }

        @NotNull
        /* renamed from: f */
        public final List<ValueParameterDescriptor> m125995f() {
            return this.f161842c;
        }

        public int hashCode() {
            int iHashCode = this.f161840a.hashCode() * 31;
            KotlinType kotlinType = this.f161841b;
            return ((((((((iHashCode + (kotlinType == null ? 0 : kotlinType.hashCode())) * 31) + this.f161842c.hashCode()) * 31) + this.f161843d.hashCode()) * 31) + Boolean.hashCode(this.f161844e)) * 31) + this.f161845f.hashCode();
        }

        @NotNull
        public String toString() {
            return "MethodSignatureData(returnType=" + this.f161840a + ", receiverType=" + this.f161841b + ", valueParameters=" + this.f161842c + ", typeParameters=" + this.f161843d + ", hasStableParameterNames=" + this.f161844e + ", errors=" + this.f161845f + ')';
        }
    }

    /* compiled from: LazyJavaScope.kt */
    public static final class ResolvedValueParameters {

        /* renamed from: a */
        @NotNull
        public final List<ValueParameterDescriptor> f161846a;

        /* renamed from: b */
        public final boolean f161847b;

        /* JADX WARN: Multi-variable type inference failed */
        public ResolvedValueParameters(@NotNull List<? extends ValueParameterDescriptor> descriptors, boolean z14) {
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            this.f161846a = descriptors;
            this.f161847b = z14;
        }

        @NotNull
        /* renamed from: a */
        public final List<ValueParameterDescriptor> m125996a() {
            return this.f161846a;
        }

        /* renamed from: b */
        public final boolean m125997b() {
            return this.f161847b;
        }
    }

    public /* synthetic */ LazyJavaScope(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaScope lazyJavaScope, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, (i14 & 2) != 0 ? null : lazyJavaScope);
    }

    /* renamed from: F */
    public static final PropertyDescriptor m125950F(LazyJavaScope lazyJavaScope, Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LazyJavaScope lazyJavaScope2 = lazyJavaScope.f161830c;
        if (lazyJavaScope2 != null) {
            return lazyJavaScope2.f161834g.invoke(name);
        }
        JavaField javaFieldMo125804c = lazyJavaScope.f161832e.invoke().mo125804c(name);
        if (javaFieldMo125804c == null || javaFieldMo125804c.mo125437K()) {
            return null;
        }
        return lazyJavaScope.m125986a0(javaFieldMo125804c);
    }

    /* renamed from: G */
    public static final Collection m125951G(LazyJavaScope lazyJavaScope, Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LazyJavaScope lazyJavaScope2 = lazyJavaScope.f161830c;
        if (lazyJavaScope2 != null) {
            return lazyJavaScope2.f161833f.invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        for (JavaMethod javaMethod : lazyJavaScope.f161832e.invoke().mo125806e(name)) {
            JavaMethodDescriptor javaMethodDescriptorM125985Z = lazyJavaScope.m125985Z(javaMethod);
            if (lazyJavaScope.mo125893V(javaMethodDescriptorM125985Z)) {
                lazyJavaScope.f161829b.m125787a().m125759h().mo125703b(javaMethod, javaMethodDescriptorM125985Z);
                arrayList.add(javaMethodDescriptorM125985Z);
            }
        }
        lazyJavaScope.mo125922y(arrayList, name);
        return arrayList;
    }

    /* renamed from: H */
    public static final DeclaredMemberIndex m125952H(LazyJavaScope lazyJavaScope) {
        return lazyJavaScope.mo125924z();
    }

    /* renamed from: I */
    public static final Set m125953I(LazyJavaScope lazyJavaScope) {
        return lazyJavaScope.mo125920x(DescriptorKindFilter.f163409v, null);
    }

    /* renamed from: J */
    public static final Collection m125954J(LazyJavaScope lazyJavaScope, Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet(lazyJavaScope.f161833f.invoke(name));
        lazyJavaScope.m125988e0(linkedHashSet);
        lazyJavaScope.mo125872B(linkedHashSet, name);
        return CollectionsKt.m123352q1(lazyJavaScope.f161829b.m125787a().m125769r().m126226p(lazyJavaScope.f161829b, linkedHashSet));
    }

    /* renamed from: W */
    public static final List m125955W(LazyJavaScope lazyJavaScope, Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = new ArrayList();
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(arrayList, lazyJavaScope.f161834g.invoke(name));
        lazyJavaScope.mo125873C(name, arrayList);
        return DescriptorUtils.m128616t(lazyJavaScope.mo125889R()) ? CollectionsKt.m123352q1(arrayList) : CollectionsKt.m123352q1(lazyJavaScope.f161829b.m125787a().m125769r().m126226p(lazyJavaScope.f161829b, arrayList));
    }

    /* renamed from: X */
    public static final Set m125956X(LazyJavaScope lazyJavaScope) {
        return lazyJavaScope.mo125875D(DescriptorKindFilter.f163410w, null);
    }

    /* renamed from: b0 */
    public static final NullableLazyValue m125957b0(LazyJavaScope lazyJavaScope, JavaField javaField, Ref.ObjectRef objectRef) {
        return lazyJavaScope.f161829b.m125791e().mo129361g(new C88588a0(lazyJavaScope, javaField, objectRef));
    }

    /* renamed from: c0 */
    public static final ConstantValue m125958c0(LazyJavaScope lazyJavaScope, JavaField javaField, Ref.ObjectRef objectRef) {
        return lazyJavaScope.f161829b.m125787a().m125758g().mo125701a(javaField, (PropertyDescriptor) objectRef.f160328d);
    }

    /* renamed from: f0 */
    public static final CallableDescriptor m125959f0(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* renamed from: t */
    public static final Collection m125972t(LazyJavaScope lazyJavaScope) {
        return lazyJavaScope.m125989w(DescriptorKindFilter.f163402o, MemberScope.f163425a.m128976c());
    }

    /* renamed from: u */
    public static final Set m125973u(LazyJavaScope lazyJavaScope) {
        return lazyJavaScope.mo125917v(DescriptorKindFilter.f163407t, null);
    }

    @NotNull
    /* renamed from: A */
    public final KotlinType m125974A(@NotNull JavaMethod method, @NotNull LazyJavaResolverContext c14) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(c14, "c");
        return c14.m125793g().m126047p(method.getReturnType(), JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, method.mo125440B().mo125414m(), false, null, 6, null));
    }

    /* renamed from: B */
    public abstract void mo125872B(@NotNull Collection<SimpleFunctionDescriptor> collection, @NotNull Name name);

    /* renamed from: C */
    public abstract void mo125873C(@NotNull Name name, @NotNull Collection<PropertyDescriptor> collection);

    @NotNull
    /* renamed from: D */
    public abstract Set<Name> mo125875D(@NotNull DescriptorKindFilter descriptorKindFilter, Function1<? super Name, Boolean> function1);

    /* renamed from: E */
    public final PropertyDescriptorImpl m125975E(JavaField javaField) {
        JavaPropertyDescriptor javaPropertyDescriptorM125735g1 = JavaPropertyDescriptor.m125735g1(mo125889R(), LazyJavaAnnotationsKt.m125782a(this.f161829b, javaField), Modality.f161004e, UtilsKt.m125673d(javaField.getVisibility()), !javaField.isFinal(), javaField.getName(), this.f161829b.m125787a().m125771t().mo125339a(javaField), m125984U(javaField));
        Intrinsics.checkNotNullExpressionValue(javaPropertyDescriptorM125735g1, "create(...)");
        return javaPropertyDescriptorM125735g1;
    }

    @NotNull
    /* renamed from: K */
    public final NotNullLazyValue<Collection<DeclarationDescriptor>> m125976K() {
        return this.f161831d;
    }

    @NotNull
    /* renamed from: L */
    public final LazyJavaResolverContext m125977L() {
        return this.f161829b;
    }

    /* renamed from: M */
    public final Set<Name> m125978M() {
        return (Set) StorageKt.m129397a(this.f161838k, this, f161828m[2]);
    }

    @NotNull
    /* renamed from: N */
    public final NotNullLazyValue<DeclaredMemberIndex> m125979N() {
        return this.f161832e;
    }

    /* renamed from: O */
    public abstract ReceiverParameterDescriptor mo125885O();

    /* renamed from: P */
    public final Set<Name> m125980P() {
        return (Set) StorageKt.m129397a(this.f161836i, this, f161828m[0]);
    }

    /* renamed from: Q */
    public final LazyJavaScope m125981Q() {
        return this.f161830c;
    }

    @NotNull
    /* renamed from: R */
    public abstract DeclarationDescriptor mo125889R();

    /* renamed from: S */
    public final Set<Name> m125982S() {
        return (Set) StorageKt.m129397a(this.f161837j, this, f161828m[1]);
    }

    /* renamed from: T */
    public final KotlinType m125983T(JavaField javaField) {
        KotlinType kotlinTypeM126047p = this.f161829b.m125793g().m126047p(javaField.getType(), JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 7, null));
        if ((!KotlinBuiltIns.m124540s0(kotlinTypeM126047p) && !KotlinBuiltIns.m124543v0(kotlinTypeM126047p)) || !m125984U(javaField) || !javaField.mo125436A()) {
            return kotlinTypeM126047p;
        }
        KotlinType kotlinTypeM129712n = TypeUtils.m129712n(kotlinTypeM126047p);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129712n, "makeNotNullable(...)");
        return kotlinTypeM129712n;
    }

    /* renamed from: U */
    public final boolean m125984U(JavaField javaField) {
        return javaField.isFinal() && javaField.mo125412h();
    }

    /* renamed from: V */
    public boolean mo125893V(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.checkNotNullParameter(javaMethodDescriptor, "<this>");
        return true;
    }

    @NotNull
    /* renamed from: Y */
    public abstract MethodSignatureData mo125897Y(@NotNull JavaMethod javaMethod, @NotNull List<? extends TypeParameterDescriptor> list, @NotNull KotlinType kotlinType, @NotNull List<? extends ValueParameterDescriptor> list2);

    @NotNull
    /* renamed from: Z */
    public final JavaMethodDescriptor m125985Z(@NotNull JavaMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        JavaMethodDescriptor javaMethodDescriptorM125728p1 = JavaMethodDescriptor.m125728p1(mo125889R(), LazyJavaAnnotationsKt.m125782a(this.f161829b, method), method.getName(), this.f161829b.m125787a().m125771t().mo125339a(method), this.f161832e.invoke().mo125807f(method.getName()) != null && method.mo125446j().isEmpty());
        Intrinsics.checkNotNullExpressionValue(javaMethodDescriptorM125728p1, "createJavaMethod(...)");
        LazyJavaResolverContext lazyJavaResolverContextM125747i = ContextKt.m125747i(this.f161829b, javaMethodDescriptorM125728p1, method, 0, 4, null);
        List<JavaTypeParameter> typeParameters = method.getTypeParameters();
        List<? extends TypeParameterDescriptor> arrayList = new ArrayList<>(C41064g.m123540y(typeParameters, 10));
        Iterator<T> it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo125796a = lazyJavaResolverContextM125747i.m125792f().mo125796a((JavaTypeParameter) it.next());
            Intrinsics.m123812g(typeParameterDescriptorMo125796a);
            arrayList.add(typeParameterDescriptorMo125796a);
        }
        ResolvedValueParameters resolvedValueParametersM125987d0 = m125987d0(lazyJavaResolverContextM125747i, javaMethodDescriptorM125728p1, method.mo125446j());
        MethodSignatureData methodSignatureDataMo125897Y = mo125897Y(method, arrayList, m125974A(method, lazyJavaResolverContextM125747i), resolvedValueParametersM125987d0.m125996a());
        KotlinType kotlinTypeM125992c = methodSignatureDataMo125897Y.m125992c();
        javaMethodDescriptorM125728p1.mo125276o1(kotlinTypeM125992c != null ? DescriptorFactory.m128574i(javaMethodDescriptorM125728p1, kotlinTypeM125992c, Annotations.f161070o0.m125012b()) : null, mo125885O(), C41063f.m123527n(), methodSignatureDataMo125897Y.m125994e(), methodSignatureDataMo125897Y.m125995f(), methodSignatureDataMo125897Y.m125993d(), Modality.f161003d.m124911a(false, method.isAbstract(), true ^ method.isFinal()), UtilsKt.m125673d(method.getVisibility()), methodSignatureDataMo125897Y.m125992c() != null ? C41076s.m123584f(TuplesKt.m122991a(JavaMethodDescriptor.f161702J, CollectionsKt.m123361v0(resolvedValueParametersM125987d0.m125996a()))) : C41077t.m123590j());
        javaMethodDescriptorM125728p1.m125732s1(methodSignatureDataMo125897Y.m125991b(), resolvedValueParametersM125987d0.m125997b());
        if (!methodSignatureDataMo125897Y.m125990a().isEmpty()) {
            lazyJavaResolverContextM125747i.m125787a().m125770s().mo125713b(javaMethodDescriptorM125728p1, methodSignatureDataMo125897Y.m125990a());
        }
        return javaMethodDescriptorM125728p1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: a */
    public Set<Name> mo125093a() {
        return m125980P();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl] */
    /* renamed from: a0 */
    public final PropertyDescriptor m125986a0(JavaField javaField) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? M125975E = m125975E(javaField);
        objectRef.f160328d = M125975E;
        M125975E.m125233W0(null, null, null, null);
        ((PropertyDescriptorImpl) objectRef.f160328d).m125238c1(m125983T(javaField), C41063f.m123527n(), mo125885O(), null, C41063f.m123527n());
        DeclarationDescriptor declarationDescriptorMo125889R = mo125889R();
        ClassDescriptor classDescriptor = declarationDescriptorMo125889R instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo125889R : null;
        if (classDescriptor != null) {
            objectRef.f160328d = this.f161829b.m125787a().m125774w().mo128903b(classDescriptor, (PropertyDescriptorImpl) objectRef.f160328d, this.f161829b);
        }
        T t14 = objectRef.f160328d;
        if (DescriptorUtils.m128594K((VariableDescriptor) t14, ((PropertyDescriptorImpl) t14).getType())) {
            ((PropertyDescriptorImpl) objectRef.f160328d).m125312M0(new C88627z(this, javaField, objectRef));
        }
        this.f161829b.m125787a().m125759h().mo125705d(javaField, (PropertyDescriptor) objectRef.f160328d);
        return (PropertyDescriptor) objectRef.f160328d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !mo125093a().contains(name) ? C41063f.m123527n() : this.f161835h.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !mo125096d().contains(name) ? C41063f.m123527n() : this.f161839l.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<Name> mo125096d() {
        return m125982S();
    }

    @NotNull
    /* renamed from: d0 */
    public final ResolvedValueParameters m125987d0(@NotNull LazyJavaResolverContext c14, @NotNull FunctionDescriptor functionDescriptor, @NotNull List<? extends JavaValueParameter> jValueParameters) {
        Pair pairM122991a;
        Name name;
        Intrinsics.checkNotNullParameter(c14, "c");
        FunctionDescriptor function = functionDescriptor;
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableA1 = CollectionsKt.m123297A1(jValueParameters);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(iterableA1, 10));
        boolean z14 = false;
        for (IndexedValue indexedValue : iterableA1) {
            int index = indexedValue.getIndex();
            JavaValueParameter javaValueParameter = (JavaValueParameter) indexedValue.m123383b();
            Annotations annotationsM125782a = LazyJavaAnnotationsKt.m125782a(c14, javaValueParameter);
            JavaTypeAttributes javaTypeAttributesM126030b = JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 7, null);
            if (javaValueParameter.mo125456i()) {
                JavaType type = javaValueParameter.getType();
                JavaArrayType javaArrayType = type instanceof JavaArrayType ? (JavaArrayType) type : null;
                if (javaArrayType == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + javaValueParameter);
                }
                KotlinType kotlinTypeM126045l = c14.m125793g().m126045l(javaArrayType, javaTypeAttributesM126030b, true);
                pairM122991a = TuplesKt.m122991a(kotlinTypeM126045l, c14.m125790d().mo124917q().m124576k(kotlinTypeM126045l));
            } else {
                pairM122991a = TuplesKt.m122991a(c14.m125793g().m126047p(javaValueParameter.getType(), javaTypeAttributesM126030b), null);
            }
            KotlinType kotlinType = (KotlinType) pairM122991a.m122967a();
            KotlinType kotlinType2 = (KotlinType) pairM122991a.m122968b();
            if (Intrinsics.m123810e(function.getName().m127888b(), "equals") && jValueParameters.size() == 1 && Intrinsics.m123810e(c14.m125790d().mo124917q().m124556I(), kotlinType)) {
                name = Name.m127885m("other");
            } else {
                name = javaValueParameter.getName();
                if (name == null) {
                    z14 = true;
                }
                if (name == null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append('p');
                    sb4.append(index);
                    name = Name.m127885m(sb4.toString());
                    Intrinsics.checkNotNullExpressionValue(name, "identifier(...)");
                }
            }
            boolean z15 = z14;
            Intrinsics.m123812g(name);
            arrayList.add(new ValueParameterDescriptorImpl(function, null, index, annotationsM125782a, name, kotlinType, false, false, false, kotlinType2, c14.m125787a().m125771t().mo125339a(javaValueParameter)));
            function = functionDescriptor;
            z14 = z15;
        }
        return new ResolvedValueParameters(CollectionsKt.m123352q1(arrayList), z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: e */
    public Set<Name> mo125097e() {
        return m125978M();
    }

    /* renamed from: e0 */
    public final void m125988e0(Set<SimpleFunctionDescriptor> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strM126418c = MethodSignatureMappingKt.m126418c((SimpleFunctionDescriptor) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strM126418c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM126418c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                List list2 = list;
                Collection<? extends SimpleFunctionDescriptor> collectionM128784b = OverridingUtilsKt.m128784b(list2, C88606j0.f366613d);
                set.removeAll(list2);
                set.addAll(collectionM128784b);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return this.f161831d.invoke();
    }

    @NotNull
    public String toString() {
        return "Lazy scope for " + mo125889R();
    }

    @NotNull
    /* renamed from: v */
    public abstract Set<Name> mo125917v(@NotNull DescriptorKindFilter descriptorKindFilter, Function1<? super Name, Boolean> function1);

    @NotNull
    /* renamed from: w */
    public final List<DeclarationDescriptor> m125989w(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        NoLookupLocation noLookupLocation = NoLookupLocation.f161477p;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128956c())) {
            for (Name name : mo125917v(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(linkedHashSet, mo125812f(name, noLookupLocation));
                }
            }
        }
        if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128957d()) && !kindFilter.m128951l().contains(DescriptorKindExclude.NonExtensions.f163387a)) {
            for (Name name2 : mo125920x(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name2).booleanValue()) {
                    linkedHashSet.addAll(mo125094b(name2, noLookupLocation));
                }
            }
        }
        if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128962i()) && !kindFilter.m128951l().contains(DescriptorKindExclude.NonExtensions.f163387a)) {
            for (Name name3 : mo125875D(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name3).booleanValue()) {
                    linkedHashSet.addAll(mo125095c(name3, noLookupLocation));
                }
            }
        }
        return CollectionsKt.m123352q1(linkedHashSet);
    }

    @NotNull
    /* renamed from: x */
    public abstract Set<Name> mo125920x(@NotNull DescriptorKindFilter descriptorKindFilter, Function1<? super Name, Boolean> function1);

    /* renamed from: y */
    public void mo125922y(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @NotNull
    /* renamed from: z */
    public abstract DeclaredMemberIndex mo125924z();

    public LazyJavaScope(@NotNull LazyJavaResolverContext c14, LazyJavaScope lazyJavaScope) {
        Intrinsics.checkNotNullParameter(c14, "c");
        this.f161829b = c14;
        this.f161830c = lazyJavaScope;
        this.f161831d = c14.m125791e().mo129355a(new C88626y(this), C41063f.m123527n());
        this.f161832e = c14.m125791e().mo129359e(new C88590b0(this));
        this.f161833f = c14.m125791e().mo129363i(new C88592c0(this));
        this.f161834g = c14.m125791e().mo129357c(new C88594d0(this));
        this.f161835h = c14.m125791e().mo129363i(new C88596e0(this));
        this.f161836i = c14.m125791e().mo129359e(new C88598f0(this));
        this.f161837j = c14.m125791e().mo129359e(new C88600g0(this));
        this.f161838k = c14.m125791e().mo129359e(new C88602h0(this));
        this.f161839l = c14.m125791e().mo129363i(new C88604i0(this));
    }
}
