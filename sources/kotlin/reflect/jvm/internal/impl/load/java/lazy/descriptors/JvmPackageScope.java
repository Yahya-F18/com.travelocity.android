package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41068k;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import org.jetbrains.annotations.NotNull;
import zu3.C88589b;

/* compiled from: JvmPackageScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmPackageScope implements MemberScope {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f161767f = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* renamed from: b */
    @NotNull
    public final LazyJavaResolverContext f161768b;

    /* renamed from: c */
    @NotNull
    public final LazyJavaPackageFragment f161769c;

    /* renamed from: d */
    @NotNull
    public final LazyJavaPackageScope f161770d;

    /* renamed from: e */
    @NotNull
    public final NotNullLazyValue f161771e;

    public JvmPackageScope(@NotNull LazyJavaResolverContext c14, @NotNull JavaPackage jPackage, @NotNull LazyJavaPackageFragment packageFragment) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f161768b = c14;
        this.f161769c = packageFragment;
        this.f161770d = new LazyJavaPackageScope(c14, jPackage, packageFragment);
        this.f161771e = c14.m125791e().mo129359e(new C88589b(this));
    }

    /* renamed from: k */
    public static final MemberScope[] m125811k(JvmPackageScope jvmPackageScope) {
        Collection<KotlinJvmBinaryClass> collectionValues = jvmPackageScope.f161769c.m125934O0().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            MemberScope memberScopeM126345c = jvmPackageScope.f161768b.m125787a().m125753b().m126345c(jvmPackageScope.f161769c, (KotlinJvmBinaryClass) it.next());
            if (memberScopeM126345c != null) {
                arrayList.add(memberScopeM126345c);
            }
        }
        return (MemberScope[]) ScopeUtilsKt.m130022b(arrayList).toArray(new MemberScope[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: a */
    public Set<Name> mo125093a() {
        MemberScope[] memberScopeArrM125814j = m125814j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrM125814j) {
            C41068k.m123544E(linkedHashSet, memberScope.mo125093a());
        }
        linkedHashSet.addAll(this.f161770d.mo125093a());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m125815l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f161770d;
        MemberScope[] memberScopeArrM125814j = m125814j();
        Collection<? extends SimpleFunctionDescriptor> collectionMo125094b = lazyJavaPackageScope.mo125094b(name, location);
        int length = memberScopeArrM125814j.length;
        int i14 = 0;
        Collection collection = collectionMo125094b;
        while (i14 < length) {
            Collection collectionM130021a = ScopeUtilsKt.m130021a(collection, memberScopeArrM125814j[i14].mo125094b(name, location));
            i14++;
            collection = collectionM130021a;
        }
        return collection == null ? C41081x.m123629e() : collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m125815l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f161770d;
        MemberScope[] memberScopeArrM125814j = m125814j();
        Collection<? extends PropertyDescriptor> collectionMo125095c = lazyJavaPackageScope.mo125095c(name, location);
        int length = memberScopeArrM125814j.length;
        int i14 = 0;
        Collection collection = collectionMo125095c;
        while (i14 < length) {
            Collection collectionM130021a = ScopeUtilsKt.m130021a(collection, memberScopeArrM125814j[i14].mo125095c(name, location));
            i14++;
            collection = collectionM130021a;
        }
        return collection == null ? C41081x.m123629e() : collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<Name> mo125096d() {
        MemberScope[] memberScopeArrM125814j = m125814j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrM125814j) {
            C41068k.m123544E(linkedHashSet, memberScope.mo125096d());
        }
        linkedHashSet.addAll(this.f161770d.mo125096d());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* renamed from: e */
    public Set<Name> mo125097e() {
        Set<Name> setM128977a = MemberScopeKt.m128977a(ArraysKt___ArraysKt.m123209I(m125814j()));
        if (setM128977a == null) {
            return null;
        }
        setM128977a.addAll(this.f161770d.mo125097e());
        return setM128977a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m125815l(name, location);
        ClassDescriptor classDescriptorM125943l0 = this.f161770d.mo125812f(name, location);
        if (classDescriptorM125943l0 != null) {
            return classDescriptorM125943l0;
        }
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope memberScope : m125814j()) {
            ClassifierDescriptor classifierDescriptorMo125812f = memberScope.mo125812f(name, location);
            if (classifierDescriptorMo125812f != null) {
                if (!(classifierDescriptorMo125812f instanceof ClassifierDescriptorWithTypeParameters) || !((MemberDescriptor) classifierDescriptorMo125812f).mo124669t0()) {
                    return classifierDescriptorMo125812f;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo125812f;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        LazyJavaPackageScope lazyJavaPackageScope = this.f161770d;
        MemberScope[] memberScopeArrM125814j = m125814j();
        Collection<DeclarationDescriptor> collectionMo125098g = lazyJavaPackageScope.mo125098g(kindFilter, nameFilter);
        for (MemberScope memberScope : memberScopeArrM125814j) {
            collectionMo125098g = ScopeUtilsKt.m130021a(collectionMo125098g, memberScope.mo125098g(kindFilter, nameFilter));
        }
        return collectionMo125098g == null ? C41081x.m123629e() : collectionMo125098g;
    }

    @NotNull
    /* renamed from: i */
    public final LazyJavaPackageScope m125813i() {
        return this.f161770d;
    }

    /* renamed from: j */
    public final MemberScope[] m125814j() {
        return (MemberScope[]) StorageKt.m129397a(this.f161771e, this, f161767f[0]);
    }

    /* renamed from: l */
    public void m125815l(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        UtilsKt.m125462b(this.f161768b.m125787a().m125763l(), location, this.f161769c, name);
    }

    @NotNull
    public String toString() {
        return "scope for " + this.f161769c;
    }
}
