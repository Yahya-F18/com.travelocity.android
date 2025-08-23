package zu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageScope;

/* renamed from: zu3.w */
/* loaded from: classes11.dex */
public class C88624w implements Function0 {

    /* renamed from: d */
    public final LazyJavaResolverContext f366634d;

    /* renamed from: e */
    public final LazyJavaPackageScope f366635e;

    public C88624w(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaPackageScope lazyJavaPackageScope) {
        this.f366634d = lazyJavaResolverContext;
        this.f366635e = lazyJavaPackageScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaPackageScope.m125940o0(this.f366634d, this.f366635e);
    }
}
