package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaDescriptorResolver.kt */
/* loaded from: classes11.dex */
public final class JavaDescriptorResolver {

    /* renamed from: a */
    @NotNull
    public final LazyJavaPackageFragmentProvider f163357a;

    /* renamed from: b */
    @NotNull
    public final JavaResolverCache f163358b;

    public JavaDescriptorResolver(@NotNull LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull JavaResolverCache javaResolverCache) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        this.f163357a = packageFragmentProvider;
        this.f163358b = javaResolverCache;
    }

    @NotNull
    /* renamed from: a */
    public final LazyJavaPackageFragmentProvider m128916a() {
        return this.f163357a;
    }

    /* renamed from: b */
    public final ClassDescriptor m128917b(@NotNull JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        FqName fqNameMo125410e = javaClass.mo125410e();
        if (fqNameMo125410e != null && javaClass.mo125419z() == LightClassOriginKind.f161877d) {
            return this.f163358b.mo125706e(fqNameMo125410e);
        }
        JavaClass javaClassMo125413k = javaClass.mo125413k();
        if (javaClassMo125413k != null) {
            ClassDescriptor classDescriptorM128917b = m128917b(javaClassMo125413k);
            MemberScope memberScopeMo124821H = classDescriptorM128917b != null ? classDescriptorM128917b.mo124821H() : null;
            ClassifierDescriptor classifierDescriptorMo125812f = memberScopeMo124821H != null ? memberScopeMo124821H.mo125812f(javaClass.getName(), NoLookupLocation.f161483v) : null;
            if (classifierDescriptorMo125812f instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo125812f;
            }
            return null;
        }
        if (fqNameMo125410e == null) {
            return null;
        }
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = this.f163357a;
        FqName fqNameM127856e = fqNameMo125410e.m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        LazyJavaPackageFragment lazyJavaPackageFragment = (LazyJavaPackageFragment) CollectionsKt.firstOrNull(lazyJavaPackageFragmentProvider.mo124933a(fqNameM127856e));
        if (lazyJavaPackageFragment != null) {
            return lazyJavaPackageFragment.m125933N0(javaClass);
        }
        return null;
    }
}
