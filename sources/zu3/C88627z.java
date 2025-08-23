package zu3;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

/* renamed from: zu3.z */
/* loaded from: classes11.dex */
public class C88627z implements Function0 {

    /* renamed from: d */
    public final LazyJavaScope f366639d;

    /* renamed from: e */
    public final JavaField f366640e;

    /* renamed from: f */
    public final Ref.ObjectRef f366641f;

    public C88627z(LazyJavaScope lazyJavaScope, JavaField javaField, Ref.ObjectRef objectRef) {
        this.f366639d = lazyJavaScope;
        this.f366640e = javaField;
        this.f366641f = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyJavaScope.m125957b0(this.f366639d, this.f366640e, this.f366641f);
    }
}
