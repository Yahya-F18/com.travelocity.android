package yu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

/* renamed from: yu3.a */
/* loaded from: classes11.dex */
public class C86125a implements Function0 {

    /* renamed from: d */
    public final LazyJavaResolverContext f355318d;

    /* renamed from: e */
    public final ClassOrPackageFragmentDescriptor f355319e;

    public C86125a(LazyJavaResolverContext lazyJavaResolverContext, ClassOrPackageFragmentDescriptor classOrPackageFragmentDescriptor) {
        this.f355318d = lazyJavaResolverContext;
        this.f355319e = classOrPackageFragmentDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ContextKt.m125745g(this.f355318d, this.f355319e);
    }
}
