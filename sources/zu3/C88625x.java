package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope;

/* renamed from: zu3.x */
/* loaded from: classes11.dex */
public class C88625x implements Function1 {

    /* renamed from: d */
    public final LazyJavaPackageScope f366636d;

    /* renamed from: e */
    public final LazyJavaResolverContext f366637e;

    public C88625x(LazyJavaPackageScope lazyJavaPackageScope, LazyJavaResolverContext lazyJavaResolverContext) {
        this.f366636d = lazyJavaPackageScope;
        this.f366637e = lazyJavaResolverContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaPackageScope.m125939i0(this.f366636d, this.f366637e, (LazyJavaPackageScope.C41191a) obj);
    }
}
