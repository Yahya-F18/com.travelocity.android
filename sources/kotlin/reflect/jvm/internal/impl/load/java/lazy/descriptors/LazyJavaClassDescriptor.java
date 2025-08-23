package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import cu3.C20691b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.MappingUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.FakePureImplementationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import zu3.C88597f;
import zu3.C88599g;
import zu3.C88601h;
import zu3.C88603i;

/* compiled from: LazyJavaClassDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {

    /* renamed from: B */
    @NotNull
    public static final Companion f161781B = new Companion(null);

    /* renamed from: C */
    @NotNull
    public static final Set<String> f161782C = C41081x.m123634j("equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString");

    /* renamed from: A */
    @NotNull
    public final NotNullLazyValue<List<TypeParameterDescriptor>> f161783A;

    /* renamed from: l */
    @NotNull
    public final LazyJavaResolverContext f161784l;

    /* renamed from: m */
    @NotNull
    public final JavaClass f161785m;

    /* renamed from: n */
    public final ClassDescriptor f161786n;

    /* renamed from: o */
    @NotNull
    public final LazyJavaResolverContext f161787o;

    /* renamed from: p */
    @NotNull
    public final Lazy f161788p;

    /* renamed from: q */
    @NotNull
    public final ClassKind f161789q;

    /* renamed from: r */
    @NotNull
    public final Modality f161790r;

    /* renamed from: s */
    @NotNull
    public final Visibility f161791s;

    /* renamed from: t */
    public final boolean f161792t;

    /* renamed from: u */
    @NotNull
    public final C41188a f161793u;

    /* renamed from: v */
    @NotNull
    public final LazyJavaClassMemberScope f161794v;

    /* renamed from: w */
    @NotNull
    public final ScopesHolderForClass<LazyJavaClassMemberScope> f161795w;

    /* renamed from: x */
    @NotNull
    public final InnerClassesScopeWrapper f161796x;

    /* renamed from: y */
    @NotNull
    public final LazyJavaStaticClassScope f161797y;

    /* renamed from: z */
    @NotNull
    public final Annotations f161798z;

    /* compiled from: LazyJavaClassDescriptor.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: LazyJavaClassDescriptor.kt */
    @SourceDebugExtension
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$a */
    public final class C41188a extends AbstractClassTypeConstructor {

        /* renamed from: d */
        @NotNull
        public final NotNullLazyValue<List<TypeParameterDescriptor>> f161799d;

        public C41188a() {
            super(LazyJavaClassDescriptor.this.f161787o.m125791e());
            this.f161799d = LazyJavaClassDescriptor.this.f161787o.m125791e().mo129359e(new C88603i(LazyJavaClassDescriptor.this));
        }

        /* renamed from: M */
        public static final List m125846M(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
            return TypeParameterUtilsKt.m124981g(lazyJavaClassDescriptor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: I */
        public ClassDescriptor mo124677c() {
            return LazyJavaClassDescriptor.this;
        }

        /* renamed from: K */
        public final KotlinType m125847K() {
            FqName fqNameM125539b;
            ArrayList arrayList;
            FqName fqNameM125848L = m125848L();
            if (fqNameM125848L == null || fqNameM125848L.m127855d() || !fqNameM125848L.m127860i(StandardNames.f160734z)) {
                fqNameM125848L = null;
            }
            if (fqNameM125848L == null) {
                fqNameM125539b = FakePureImplementationsProvider.f161520a.m125539b(DescriptorUtilsKt.m128885o(LazyJavaClassDescriptor.this));
                if (fqNameM125539b == null) {
                    return null;
                }
            } else {
                fqNameM125539b = fqNameM125848L;
            }
            ClassDescriptor classDescriptorM128870B = DescriptorUtilsKt.m128870B(LazyJavaClassDescriptor.this.f161787o.m125790d(), fqNameM125539b, NoLookupLocation.f161483v);
            if (classDescriptorM128870B == null) {
                return null;
            }
            int size = classDescriptorM128870B.mo124665o().getParameters().size();
            List<TypeParameterDescriptor> parameters = LazyJavaClassDescriptor.this.mo124665o().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            int size2 = parameters.size();
            if (size2 == size) {
                List<TypeParameterDescriptor> list = parameters;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TypeProjectionImpl(Variance.f163859h, ((TypeParameterDescriptor) it.next()).mo124825t()));
                }
            } else {
                if (size2 != 1 || size <= 1 || fqNameM125848L != null) {
                    return null;
                }
                TypeProjectionImpl typeProjectionImpl = new TypeProjectionImpl(Variance.f163859h, ((TypeParameterDescriptor) CollectionsKt.m123324a1(parameters)).mo124825t());
                IntRange intRange = new IntRange(1, size);
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(intRange, 10));
                Iterator<Integer> it4 = intRange.iterator();
                while (it4.hasNext()) {
                    ((IntIterator) it4).nextInt();
                    arrayList2.add(typeProjectionImpl);
                }
                arrayList = arrayList2;
            }
            return KotlinTypeFactory.m129538h(TypeAttributes.f163804e.m129618j(), classDescriptorM128870B, arrayList);
        }

        /* renamed from: L */
        public final FqName m125848L() {
            String strMo128819b;
            Annotations annotations = LazyJavaClassDescriptor.this.getAnnotations();
            FqName PURELY_IMPLEMENTS_ANNOTATION = JvmAnnotationNames.f161587r;
            Intrinsics.checkNotNullExpressionValue(PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
            AnnotationDescriptor annotationDescriptorMo30119c = annotations.mo30119c(PURELY_IMPLEMENTS_ANNOTATION);
            if (annotationDescriptorMo30119c == null) {
                return null;
            }
            Object objB1 = CollectionsKt.m123325b1(annotationDescriptorMo30119c.mo30113a().values());
            StringValue stringValue = objB1 instanceof StringValue ? (StringValue) objB1 : null;
            if (stringValue == null || (strMo128819b = stringValue.mo128819b()) == null || !FqNamesUtilKt.m127880e(strMo128819b)) {
                return null;
            }
            return new FqName(strMo128819b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* renamed from: d */
        public boolean mo124678d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        public List<TypeParameterDescriptor> getParameters() {
            return this.f161799d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: r */
        public Collection<KotlinType> mo124679r() {
            Collection<JavaClassifierType> collectionMo125411f = LazyJavaClassDescriptor.this.m125841S0().mo125411f();
            ArrayList arrayList = new ArrayList(collectionMo125411f.size());
            ArrayList<JavaType> arrayList2 = new ArrayList(0);
            KotlinType kotlinTypeM125847K = m125847K();
            Iterator<JavaClassifierType> it = collectionMo125411f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JavaClassifierType next = it.next();
                KotlinType kotlinTypeM126227q = LazyJavaClassDescriptor.this.f161787o.m125787a().m125769r().m126227q(LazyJavaClassDescriptor.this.f161787o.m125793g().m126047p(next, JavaTypeAttributesKt.m126030b(TypeUsage.f163850d, false, false, null, 7, null)), LazyJavaClassDescriptor.this.f161787o);
                if (kotlinTypeM126227q.mo128792M0().mo124677c() instanceof NotFoundClasses.MockClassDescriptor) {
                    arrayList2.add(next);
                }
                if (!Intrinsics.m123810e(kotlinTypeM126227q.mo128792M0(), kotlinTypeM125847K != null ? kotlinTypeM125847K.mo128792M0() : null) && !KotlinBuiltIns.m124520b0(kotlinTypeM126227q)) {
                    arrayList.add(kotlinTypeM126227q);
                }
            }
            ClassDescriptor classDescriptor = LazyJavaClassDescriptor.this.f161786n;
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(arrayList, classDescriptor != null ? MappingUtilKt.m124807a(classDescriptor, LazyJavaClassDescriptor.this).m129666c().m129690p(classDescriptor.mo124825t(), Variance.f163859h) : null);
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(arrayList, kotlinTypeM125847K);
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM125754c = LazyJavaClassDescriptor.this.f161787o.m125787a().m125754c();
                ClassDescriptor classDescriptorMo124677c = mo124677c();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
                for (JavaType javaType : arrayList2) {
                    Intrinsics.m123813h(javaType, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                    arrayList3.add(((JavaClassifierType) javaType).mo125429w());
                }
                errorReporterM125754c.mo125334b(classDescriptorMo124677c, arrayList3);
            }
            return !arrayList.isEmpty() ? CollectionsKt.m123352q1(arrayList) : C41062e.m123518e(LazyJavaClassDescriptor.this.f161787o.m125790d().mo124917q().m124574i());
        }

        @NotNull
        public String toString() {
            String strM127888b = LazyJavaClassDescriptor.this.getName().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            return strM127888b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: v */
        public SupertypeLoopChecker mo124680v() {
            return LazyJavaClassDescriptor.this.f161787o.m125787a().m125773v();
        }
    }

    public /* synthetic */ LazyJavaClassDescriptor(LazyJavaResolverContext lazyJavaResolverContext, DeclarationDescriptor declarationDescriptor, JavaClass javaClass, ClassDescriptor classDescriptor, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, declarationDescriptor, javaClass, (i14 & 8) != 0 ? null : classDescriptor);
    }

    /* renamed from: Q0 */
    public static final List m125836Q0(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
        List<JavaTypeParameter> typeParameters = lazyJavaClassDescriptor.f161785m.getTypeParameters();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(typeParameters, 10));
        for (JavaTypeParameter javaTypeParameter : typeParameters) {
            TypeParameterDescriptor typeParameterDescriptorMo125796a = lazyJavaClassDescriptor.f161787o.m125792f().mo125796a(javaTypeParameter);
            if (typeParameterDescriptorMo125796a == null) {
                throw new AssertionError("Parameter " + javaTypeParameter + " surely belongs to class " + lazyJavaClassDescriptor.f161785m + ", so it must be resolved");
            }
            arrayList.add(typeParameterDescriptorMo125796a);
        }
        return arrayList;
    }

    /* renamed from: W0 */
    public static final List m125837W0(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
        ClassId classIdM128884n = DescriptorUtilsKt.m128884n(lazyJavaClassDescriptor);
        if (classIdM128884n != null) {
            return lazyJavaClassDescriptor.f161784l.m125787a().m125757f().mo125565a(classIdM128884n);
        }
        return null;
    }

    /* renamed from: X0 */
    public static final LazyJavaClassMemberScope m125838X0(LazyJavaClassDescriptor lazyJavaClassDescriptor, KotlinTypeRefiner it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new LazyJavaClassMemberScope(lazyJavaClassDescriptor.f161787o, lazyJavaClassDescriptor, lazyJavaClassDescriptor.f161785m, lazyJavaClassDescriptor.f161786n != null, lazyJavaClassDescriptor.f161794v);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: A */
    public ClassConstructorDescriptor mo124646A() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: H */
    public MemberScope mo124821H() {
        return this.f161796x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: I0 */
    public boolean mo124647I0() {
        return false;
    }

    @NotNull
    /* renamed from: P0 */
    public final LazyJavaClassDescriptor m125839P0(@NotNull JavaResolverCache javaResolverCache, ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        LazyJavaResolverContext lazyJavaResolverContext = this.f161787o;
        LazyJavaResolverContext lazyJavaResolverContextM125751m = ContextKt.m125751m(lazyJavaResolverContext, lazyJavaResolverContext.m125787a().m125775x(javaResolverCache));
        DeclarationDescriptor declarationDescriptorMo124658b = mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        return new LazyJavaClassDescriptor(lazyJavaResolverContextM125751m, declarationDescriptorMo124658b, this.f161785m, classDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public List<ClassConstructorDescriptor> mo124666p() {
        return this.f161794v.m125899a1().invoke();
    }

    @NotNull
    /* renamed from: S0 */
    public final JavaClass m125841S0() {
        return this.f161785m;
    }

    /* renamed from: T0 */
    public final List<JavaAnnotation> m125842T0() {
        return (List) this.f161788p.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo124822I() {
        MemberScope memberScopeMo124822I = super.mo124822I();
        Intrinsics.m123813h(memberScopeMo124822I, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.lazy.descriptors.LazyJavaClassMemberScope");
        return (LazyJavaClassMemberScope) memberScopeMo124822I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public LazyJavaClassMemberScope mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return (LazyJavaClassMemberScope) this.f161795w.m124962c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: X */
    public Collection<ClassDescriptor> mo124655X() {
        if (this.f161790r != Modality.f161005f) {
            return C41063f.m123527n();
        }
        JavaTypeAttributes javaTypeAttributesM126030b = JavaTypeAttributesKt.m126030b(TypeUsage.f163851e, false, false, null, 7, null);
        Sequence<JavaClassifierType> sequenceMo125418u = this.f161785m.mo125418u();
        ArrayList arrayList = new ArrayList();
        Iterator<JavaClassifierType> it = sequenceMo125418u.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo124677c = this.f161787o.m125793g().m126047p(it.next(), javaTypeAttributesM126030b).mo128792M0().mo124677c();
            ClassDescriptor classDescriptor = classifierDescriptorMo124677c instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo124677c : null;
            if (classDescriptor != null) {
                arrayList.add(classDescriptor);
            }
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor$getSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(DescriptorUtilsKt.m128885o((ClassDescriptor) t14).m127853b(), DescriptorUtilsKt.m128885o((ClassDescriptor) t15).m127853b());
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return this.f161798z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        if (!Intrinsics.m123810e(this.f161791s, DescriptorVisibilities.f160981a) || this.f161785m.mo125413k() != null) {
            return UtilsKt.m125673d(this.f161791s);
        }
        DescriptorVisibility descriptorVisibility = JavaDescriptorVisibilities.f161535a;
        Intrinsics.m123812g(descriptorVisibility);
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: h */
    public ClassKind mo124659h() {
        return this.f161789q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: i0 */
    public ValueClassRepresentation<SimpleType> mo124661i0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        return this.f161790r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: n0 */
    public boolean mo124664n0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        return this.f161793u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: p0 */
    public boolean mo124667p0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return false;
    }

    @NotNull
    public String toString() {
        return "Lazy Java class " + DescriptorUtilsKt.m128886p(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    @NotNull
    /* renamed from: u */
    public List<TypeParameterDescriptor> mo124670u() {
        return this.f161783A.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: u0 */
    public MemberScope mo124671u0() {
        return this.f161797y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v */
    public boolean mo124672v() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v0 */
    public ClassDescriptor mo124673v0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* renamed from: y */
    public boolean mo124674y() {
        return this.f161792t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassDescriptor(@NotNull LazyJavaResolverContext outerContext, @NotNull DeclarationDescriptor containingDeclaration, @NotNull JavaClass jClass, ClassDescriptor classDescriptor) {
        Modality modalityM124911a;
        super(outerContext.m125791e(), containingDeclaration, jClass.getName(), outerContext.m125787a().m125771t().mo125339a(jClass), false);
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f161784l = outerContext;
        this.f161785m = jClass;
        this.f161786n = classDescriptor;
        LazyJavaResolverContext lazyJavaResolverContextM125744f = ContextKt.m125744f(outerContext, this, jClass, 0, 4, null);
        this.f161787o = lazyJavaResolverContextM125744f;
        lazyJavaResolverContextM125744f.m125787a().m125759h().mo125704c(jClass, this);
        jClass.mo125419z();
        this.f161788p = LazyKt__LazyJVMKt.m122956b(new C88597f(this));
        this.f161789q = jClass.mo125414m() ? ClassKind.f160974i : jClass.mo125401L() ? ClassKind.f160971f : jClass.mo125399H() ? ClassKind.f160972g : ClassKind.f160970e;
        if (jClass.mo125414m() || jClass.mo125399H()) {
            modalityM124911a = Modality.f161004e;
        } else {
            modalityM124911a = Modality.f161003d.m124911a(jClass.mo125400I(), jClass.mo125400I() || jClass.isAbstract() || jClass.mo125401L(), !jClass.isFinal());
        }
        this.f161790r = modalityM124911a;
        this.f161791s = jClass.getVisibility();
        this.f161792t = (jClass.mo125413k() == null || jClass.mo125412h()) ? false : true;
        this.f161793u = new C41188a();
        LazyJavaClassMemberScope lazyJavaClassMemberScope = new LazyJavaClassMemberScope(lazyJavaResolverContextM125744f, this, jClass, classDescriptor != null, null, 16, null);
        this.f161794v = lazyJavaClassMemberScope;
        this.f161795w = ScopesHolderForClass.f161026e.m124964a(this, lazyJavaResolverContextM125744f.m125791e(), lazyJavaResolverContextM125744f.m125787a().m125762k().mo129844c(), new C88599g(this));
        this.f161796x = new InnerClassesScopeWrapper(lazyJavaClassMemberScope);
        this.f161797y = new LazyJavaStaticClassScope(lazyJavaResolverContextM125744f, jClass, this);
        this.f161798z = LazyJavaAnnotationsKt.m125782a(lazyJavaResolverContextM125744f, jClass);
        this.f161783A = lazyJavaResolverContextM125744f.m125791e().mo129359e(new C88601h(this));
    }
}
