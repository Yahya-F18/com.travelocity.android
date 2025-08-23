package yu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaTypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;

/* renamed from: yu3.e */
/* loaded from: classes11.dex */
public class C86129e implements Function1 {

    /* renamed from: d */
    public final LazyJavaTypeParameterResolver f355325d;

    public C86129e(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver) {
        this.f355325d = lazyJavaTypeParameterResolver;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaTypeParameterResolver.m125795c(this.f355325d, (JavaTypeParameter) obj);
    }
}
