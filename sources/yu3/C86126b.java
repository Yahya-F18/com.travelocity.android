package yu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

/* renamed from: yu3.b */
/* loaded from: classes11.dex */
public class C86126b implements Function0 {

    /* renamed from: d */
    public final LazyJavaResolverContext f355320d;

    /* renamed from: e */
    public final Annotations f355321e;

    public C86126b(LazyJavaResolverContext lazyJavaResolverContext, Annotations annotations) {
        this.f355320d = lazyJavaResolverContext;
        this.f355321e = annotations;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return ContextKt.m125750l(this.f355320d, this.f355321e);
    }
}
