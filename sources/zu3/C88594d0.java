package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* renamed from: zu3.d0 */
/* loaded from: classes11.dex */
public class C88594d0 implements Function1 {

    /* renamed from: d */
    public final LazyJavaScope f366600d;

    public C88594d0(LazyJavaScope lazyJavaScope) {
        this.f366600d = lazyJavaScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaScope.m125950F(this.f366600d, (Name) obj);
    }
}
