package qu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;

/* renamed from: qu3.k */
/* loaded from: classes11.dex */
public class C63216k implements Function0 {

    /* renamed from: d */
    public final LazyJavaClassDescriptor f252069d;

    /* renamed from: e */
    public final ClassDescriptor f252070e;

    public C63216k(LazyJavaClassDescriptor lazyJavaClassDescriptor, ClassDescriptor classDescriptor) {
        this.f252069d = lazyJavaClassDescriptor;
        this.f252070e = classDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JvmBuiltInsCustomizer.m124768u(this.f252069d, this.f252070e);
    }
}
