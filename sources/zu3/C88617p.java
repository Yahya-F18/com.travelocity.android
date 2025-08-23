package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* renamed from: zu3.p */
/* loaded from: classes11.dex */
public class C88617p implements Function1 {

    /* renamed from: d */
    public final SimpleFunctionDescriptor f366626d;

    /* renamed from: e */
    public final LazyJavaClassMemberScope f366627e;

    public C88617p(SimpleFunctionDescriptor simpleFunctionDescriptor, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        this.f366626d = simpleFunctionDescriptor;
        this.f366627e = lazyJavaClassMemberScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaClassMemberScope.m125856g1(this.f366626d, this.f366627e, (Name) obj);
    }
}
