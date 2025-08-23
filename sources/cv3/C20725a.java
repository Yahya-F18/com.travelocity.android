package cv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;

/* renamed from: cv3.a */
/* loaded from: classes11.dex */
public class C20725a implements Function1 {

    /* renamed from: d */
    public final AbstractBinaryClassAnnotationAndConstantLoader f71485d;

    public C20725a(AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader) {
        this.f71485d = abstractBinaryClassAnnotationAndConstantLoader;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractBinaryClassAnnotationAndConstantLoader.m126263L(this.f71485d, (KotlinJvmBinaryClass) obj);
    }
}
