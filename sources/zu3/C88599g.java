package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: zu3.g */
/* loaded from: classes11.dex */
public class C88599g implements Function1 {

    /* renamed from: d */
    public final LazyJavaClassDescriptor f366605d;

    public C88599g(LazyJavaClassDescriptor lazyJavaClassDescriptor) {
        this.f366605d = lazyJavaClassDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaClassDescriptor.m125838X0(this.f366605d, (KotlinTypeRefiner) obj);
    }
}
