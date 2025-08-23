package su3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;

/* renamed from: su3.a */
/* loaded from: classes11.dex */
public class C69836a implements Function1 {

    /* renamed from: d */
    public final KotlinBuiltIns f279706d;

    public C69836a(KotlinBuiltIns kotlinBuiltIns) {
        this.f279706d = kotlinBuiltIns;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AnnotationUtilKt.m125010d(this.f279706d, (ModuleDescriptor) obj);
    }
}
