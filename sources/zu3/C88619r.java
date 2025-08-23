package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* renamed from: zu3.r */
/* loaded from: classes11.dex */
public class C88619r implements Function1 {

    /* renamed from: d */
    public final LazyJavaClassMemberScope f366629d;

    public C88619r(LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        this.f366629d = lazyJavaClassMemberScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaClassMemberScope.m125850B0(this.f366629d, (Name) obj);
    }
}
