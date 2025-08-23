package yu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;

/* renamed from: yu3.c */
/* loaded from: classes11.dex */
public class C86127c implements Function1 {

    /* renamed from: d */
    public final LazyJavaAnnotations f355322d;

    public C86127c(LazyJavaAnnotations lazyJavaAnnotations) {
        this.f355322d = lazyJavaAnnotations;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaAnnotations.m125781j(this.f355322d, (JavaAnnotation) obj);
    }
}
