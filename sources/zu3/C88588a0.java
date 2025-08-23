package zu3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

/* renamed from: zu3.a0 */
/* loaded from: classes11.dex */
public class C88588a0 implements Function0 {

    /* renamed from: d */
    public final LazyJavaScope f366592d;

    /* renamed from: e */
    public final JavaField f366593e;

    /* renamed from: f */
    public final Ref.ObjectRef f366594f;

    public C88588a0(LazyJavaScope lazyJavaScope, JavaField javaField, Ref.ObjectRef objectRef) {
        this.f366592d = lazyJavaScope;
        this.f366593e = javaField;
        this.f366594f = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaScope.m125958c0(this.f366592d, this.f366593e, this.f366594f);
    }
}
