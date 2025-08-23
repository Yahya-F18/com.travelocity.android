package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import org.jetbrains.annotations.NotNull;
import zu3.C88624w;
import zu3.C88625x;

/* compiled from: LazyJavaPackageScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaPackageScope extends LazyJavaStaticScope {

    /* renamed from: n */
    @NotNull
    public final JavaPackage f161819n;

    /* renamed from: o */
    @NotNull
    public final LazyJavaPackageFragment f161820o;

    /* renamed from: p */
    @NotNull
    public final NullableLazyValue<Set<String>> f161821p;

    /* renamed from: q */
    @NotNull
    public final MemoizedFunctionToNullable<C41191a, ClassDescriptor> f161822q;

    /* compiled from: LazyJavaPackageScope.kt */
    public static abstract class KotlinClassLookupResult {

        /* compiled from: LazyJavaPackageScope.kt */
        public static final class Found extends KotlinClassLookupResult {

            /* renamed from: a */
            @NotNull
            public final ClassDescriptor f161823a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Found(@NotNull ClassDescriptor descriptor) {
                super(null);
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                this.f161823a = descriptor;
            }

            @NotNull
            /* renamed from: a */
            public final ClassDescriptor m125947a() {
                return this.f161823a;
            }
        }

        /* compiled from: LazyJavaPackageScope.kt */
        public static final class NotFound extends KotlinClassLookupResult {

            /* renamed from: a */
            @NotNull
            public static final NotFound f161824a = new NotFound();

            private NotFound() {
                super(null);
            }
        }

        /* compiled from: LazyJavaPackageScope.kt */
        public static final class SyntheticClass extends KotlinClassLookupResult {

            /* renamed from: a */
            @NotNull
            public static final SyntheticClass f161825a = new SyntheticClass();

            private SyntheticClass() {
                super(null);
            }
        }

        public /* synthetic */ KotlinClassLookupResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private KotlinClassLookupResult() {
        }
    }

    /* compiled from: LazyJavaPackageScope.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope$a */
    public static final class C41191a {

        /* renamed from: a */
        @NotNull
        public final Name f161826a;

        /* renamed from: b */
        public final JavaClass f161827b;

        public C41191a(@NotNull Name name, JavaClass javaClass) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f161826a = name;
            this.f161827b = javaClass;
        }

        /* renamed from: a */
        public final JavaClass m125948a() {
            return this.f161827b;
        }

        @NotNull
        /* renamed from: b */
        public final Name m125949b() {
            return this.f161826a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C41191a) && Intrinsics.m123810e(this.f161826a, ((C41191a) obj).f161826a);
        }

        public int hashCode() {
            return this.f161826a.hashCode();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaPackageScope(@NotNull LazyJavaResolverContext c14, @NotNull JavaPackage jPackage, @NotNull LazyJavaPackageFragment ownerDescriptor) {
        super(c14);
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f161819n = jPackage;
        this.f161820o = ownerDescriptor;
        this.f161821p = c14.m125791e().mo129361g(new C88624w(c14, this));
        this.f161822q = c14.m125791e().mo129357c(new C88625x(this, c14));
    }

    /* renamed from: i0 */
    public static final ClassDescriptor m125939i0(LazyJavaPackageScope lazyJavaPackageScope, LazyJavaResolverContext lazyJavaResolverContext, C41191a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ClassId classId = new ClassId(lazyJavaPackageScope.mo125889R().mo124932e(), request.m125949b());
        KotlinClassFinder.Result resultMo125327b = request.m125948a() != null ? lazyJavaResolverContext.m125787a().m125761j().mo125327b(request.m125948a(), lazyJavaPackageScope.m125944m0()) : lazyJavaResolverContext.m125787a().m125761j().mo125326a(classId, lazyJavaPackageScope.m125944m0());
        KotlinJvmBinaryClass kotlinJvmBinaryClassM126403a = resultMo125327b != null ? resultMo125327b.m126403a() : null;
        ClassId classIdMo125319a = kotlinJvmBinaryClassM126403a != null ? kotlinJvmBinaryClassM126403a.mo125319a() : null;
        if (classIdMo125319a != null && (classIdMo125319a.m127847j() || classIdMo125319a.m127846i())) {
            return null;
        }
        KotlinClassLookupResult kotlinClassLookupResultM125946p0 = lazyJavaPackageScope.m125946p0(kotlinJvmBinaryClassM126403a);
        if (kotlinClassLookupResultM125946p0 instanceof KotlinClassLookupResult.Found) {
            return ((KotlinClassLookupResult.Found) kotlinClassLookupResultM125946p0).m125947a();
        }
        if (kotlinClassLookupResultM125946p0 instanceof KotlinClassLookupResult.SyntheticClass) {
            return null;
        }
        if (!(kotlinClassLookupResultM125946p0 instanceof KotlinClassLookupResult.NotFound)) {
            throw new NoWhenBranchMatchedException();
        }
        JavaClass javaClassM125948a = request.m125948a();
        if (javaClassM125948a == null) {
            JavaClassFinder javaClassFinderM125755d = lazyJavaResolverContext.m125787a().m125755d();
            KotlinClassFinder.Result.ClassFileContent classFileContent = resultMo125327b instanceof KotlinClassFinder.Result.ClassFileContent ? (KotlinClassFinder.Result.ClassFileContent) resultMo125327b : null;
            javaClassM125948a = javaClassFinderM125755d.mo125316b(new JavaClassFinder.Request(classId, classFileContent != null ? classFileContent.m126404b() : null, null, 4, null));
        }
        JavaClass javaClass = javaClassM125948a;
        if ((javaClass != null ? javaClass.mo125419z() : null) != LightClassOriginKind.f161878e) {
            FqName fqNameMo125410e = javaClass != null ? javaClass.mo125410e() : null;
            if (fqNameMo125410e == null || fqNameMo125410e.m127855d() || !Intrinsics.m123810e(fqNameMo125410e.m127856e(), lazyJavaPackageScope.mo125889R().mo124932e())) {
                return null;
            }
            LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(lazyJavaResolverContext, lazyJavaPackageScope.mo125889R(), javaClass, null, 8, null);
            lazyJavaResolverContext.m125787a().m125756e().mo125543a(lazyJavaClassDescriptor);
            return lazyJavaClassDescriptor;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + javaClass + "\nClassId: " + classId + "\nfindKotlinClass(JavaClass) = " + KotlinClassFinderKt.m126406a(lazyJavaResolverContext.m125787a().m125761j(), javaClass, lazyJavaPackageScope.m125944m0()) + "\nfindKotlinClass(ClassId) = " + KotlinClassFinderKt.m126407b(lazyJavaResolverContext.m125787a().m125761j(), classId, lazyJavaPackageScope.m125944m0()) + '\n');
    }

    /* renamed from: o0 */
    public static final Set m125940o0(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaPackageScope lazyJavaPackageScope) {
        return lazyJavaResolverContext.m125787a().m125755d().mo125315a(lazyJavaPackageScope.mo125889R().mo124932e());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: B */
    public void mo125872B(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: D */
    public Set<Name> mo125875D(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        DescriptorKindFilter.Companion companion = DescriptorKindFilter.f163390c;
        if (!kindFilter.m128950a(companion.m128958e() | companion.m128956c())) {
            return C41063f.m123527n();
        }
        Collection<DeclarationDescriptor> collectionInvoke = m125976K().invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            DeclarationDescriptor declarationDescriptor = (DeclarationDescriptor) obj;
            if (declarationDescriptor instanceof ClassDescriptor) {
                Name name = ((ClassDescriptor) declarationDescriptor).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (nameFilter.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: j0 */
    public final ClassDescriptor m125941j0(Name name, JavaClass javaClass) {
        if (!SpecialNames.f162872a.m127895a(name)) {
            return null;
        }
        Set<String> setInvoke = this.f161821p.invoke();
        if (javaClass != null || setInvoke == null || setInvoke.contains(name.m127888b())) {
            return this.f161822q.invoke(new C41191a(name, javaClass));
        }
        return null;
    }

    /* renamed from: k0 */
    public final ClassDescriptor m125942k0(@NotNull JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return m125941j0(javaClass.getName(), javaClass);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return m125941j0(name, null);
    }

    /* renamed from: m0 */
    public final JvmMetadataVersion m125944m0() {
        return DeserializationHelpersKt.m130040a(m125977L().m125787a().m125753b().m126347f().m129066g());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public LazyJavaPackageFragment mo125889R() {
        return this.f161820o;
    }

    /* renamed from: p0 */
    public final KotlinClassLookupResult m125946p0(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (kotlinJvmBinaryClass == null) {
            return KotlinClassLookupResult.NotFound.f161824a;
        }
        if (kotlinJvmBinaryClass.mo125322d().m126454c() != KotlinClassHeader.Kind.f162065h) {
            return KotlinClassLookupResult.SyntheticClass.f161825a;
        }
        ClassDescriptor classDescriptorM126355n = m125977L().m125787a().m125753b().m126355n(kotlinJvmBinaryClass);
        return classDescriptorM126355n != null ? new KotlinClassLookupResult.Found(classDescriptorM126355n) : KotlinClassLookupResult.NotFound.f161824a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: v */
    public Set<Name> mo125917v(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (!kindFilter.m128950a(DescriptorKindFilter.f163390c.m128958e())) {
            return C41081x.m123629e();
        }
        Set<String> setInvoke = this.f161821p.invoke();
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(Name.m127885m((String) it.next()));
            }
            return hashSet;
        }
        JavaPackage javaPackage = this.f161819n;
        if (function1 == null) {
            function1 = FunctionsKt.m130053k();
        }
        Collection<JavaClass> collectionMo125448J = javaPackage.mo125448J(function1);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JavaClass javaClass : collectionMo125448J) {
            Name name = javaClass.mo125419z() == LightClassOriginKind.f161877d ? null : javaClass.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: x */
    public Set<Name> mo125920x(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: z */
    public DeclaredMemberIndex mo125924z() {
        return DeclaredMemberIndex.Empty.f161766a;
    }
}
