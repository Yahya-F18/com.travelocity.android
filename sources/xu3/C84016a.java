package xu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;

/* renamed from: xu3.a */
/* loaded from: classes11.dex */
public class C84016a implements Function0 {

    /* renamed from: d */
    public final LazyJavaResolverContext f346622d;

    /* renamed from: e */
    public final JavaAnnotationDescriptor f346623e;

    public C84016a(LazyJavaResolverContext lazyJavaResolverContext, JavaAnnotationDescriptor javaAnnotationDescriptor) {
        this.f346622d = lazyJavaResolverContext;
        this.f346623e = javaAnnotationDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JavaAnnotationDescriptor.m125684g(this.f346622d, this.f346623e);
    }
}
