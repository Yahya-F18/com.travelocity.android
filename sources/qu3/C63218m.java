package qu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* renamed from: qu3.m */
/* loaded from: classes11.dex */
public class C63218m implements Function1 {

    /* renamed from: d */
    public final JvmBuiltInsCustomizer f252072d;

    public C63218m(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f252072d = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmBuiltInsCustomizer.m124754G(this.f252072d, (CallableMemberDescriptor) obj);
    }
}
