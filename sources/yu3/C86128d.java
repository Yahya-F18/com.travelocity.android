package yu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;

/* renamed from: yu3.d */
/* loaded from: classes11.dex */
public class C86128d implements Function0 {

    /* renamed from: d */
    public final LazyJavaPackageFragmentProvider f355323d;

    /* renamed from: e */
    public final JavaPackage f355324e;

    public C86128d(LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, JavaPackage javaPackage) {
        this.f355323d = lazyJavaPackageFragmentProvider;
        this.f355324e = javaPackage;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaPackageFragmentProvider.m125784f(this.f355323d, this.f355324e);
    }
}
