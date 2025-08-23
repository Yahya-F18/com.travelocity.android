package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* renamed from: zu3.i0 */
/* loaded from: classes11.dex */
public class C88604i0 implements Function1 {

    /* renamed from: d */
    public final LazyJavaScope f366610d;

    public C88604i0(LazyJavaScope lazyJavaScope) {
        this.f366610d = lazyJavaScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaScope.m125955W(this.f366610d, (Name) obj);
    }
}
