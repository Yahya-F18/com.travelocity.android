package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* renamed from: zu3.n */
/* loaded from: classes11.dex */
public class C88613n implements Function1 {

    /* renamed from: d */
    public final LazyJavaClassMemberScope f366621d;

    /* renamed from: e */
    public final LazyJavaResolverContext f366622e;

    public C88613n(LazyJavaClassMemberScope lazyJavaClassMemberScope, LazyJavaResolverContext lazyJavaResolverContext) {
        this.f366621d = lazyJavaClassMemberScope;
        this.f366622e = lazyJavaResolverContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaClassMemberScope.m125860i1(this.f366621d, this.f366622e, (Name) obj);
    }
}
