package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;

/* renamed from: bv3.q0 */
/* loaded from: classes11.dex */
public class C7091q0 implements Function1 {

    /* renamed from: d */
    public final ValueParameterDescriptor f36951d;

    public C7091q0(ValueParameterDescriptor valueParameterDescriptor) {
        this.f36951d = valueParameterDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return SignatureEnhancement.m126220o(this.f36951d, (CallableMemberDescriptor) obj);
    }
}
