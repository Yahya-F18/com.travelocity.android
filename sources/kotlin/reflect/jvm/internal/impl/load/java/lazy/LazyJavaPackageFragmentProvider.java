package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import au3.C5429d;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder$$Util;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import yu3.C86128d;

/* compiled from: LazyJavaPackageFragmentProvider.kt */
/* loaded from: classes11.dex */
public final class LazyJavaPackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* renamed from: a */
    @NotNull
    public final LazyJavaResolverContext f161746a;

    /* renamed from: b */
    @NotNull
    public final CacheWithNotNullValues<FqName, LazyJavaPackageFragment> f161747b;

    public LazyJavaPackageFragmentProvider(@NotNull JavaResolverComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        LazyJavaResolverContext lazyJavaResolverContext = new LazyJavaResolverContext(components, TypeParameterResolver.EMPTY.f161759a, C5429d.m25160c(null));
        this.f161746a = lazyJavaResolverContext;
        this.f161747b = lazyJavaResolverContext.m125791e().mo129358d();
    }

    /* renamed from: f */
    public static final LazyJavaPackageFragment m125784f(LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, JavaPackage javaPackage) {
        return new LazyJavaPackageFragment(lazyJavaPackageFragmentProvider.f161746a, javaPackage);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    @Deprecated
    @NotNull
    /* renamed from: a */
    public List<LazyJavaPackageFragment> mo124933a(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return C41063f.m123531r(m125785e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* renamed from: b */
    public void mo124939b(@NotNull FqName fqName, @NotNull Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        CollectionsKt.m130023a(packageFragments, m125785e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* renamed from: c */
    public boolean mo124940c(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return JavaClassFinder$$Util.m125541a(this.f161746a.m125787a().m125755d(), fqName, false, 2, null) == null;
    }

    /* renamed from: e */
    public final LazyJavaPackageFragment m125785e(FqName fqName) {
        JavaPackage javaPackageM125541a = JavaClassFinder$$Util.m125541a(this.f161746a.m125787a().m125755d(), fqName, false, 2, null);
        if (javaPackageM125541a == null) {
            return null;
        }
        return this.f161747b.mo129348a(fqName, new C86128d(this, javaPackageM125541a));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public List<FqName> mo124934r(@NotNull FqName fqName, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragmentM125785e = m125785e(fqName);
        List<FqName> listM125936Q0 = lazyJavaPackageFragmentM125785e != null ? lazyJavaPackageFragmentM125785e.m125936Q0() : null;
        return listM125936Q0 == null ? C41063f.m123527n() : listM125936Q0;
    }

    @NotNull
    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f161746a.m125787a().m125764m();
    }
}
