package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* renamed from: zu3.c0 */
/* loaded from: classes11.dex */
public class C88592c0 implements Function1 {

    /* renamed from: d */
    public final LazyJavaScope f366598d;

    public C88592c0(LazyJavaScope lazyJavaScope) {
        this.f366598d = lazyJavaScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaScope.m125951G(this.f366598d, (Name) obj);
    }
}
