package nu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;

/* renamed from: nu3.p */
/* loaded from: classes11.dex */
public class C56233p implements Function0 {

    /* renamed from: d */
    public final ReceiverParameterDescriptor f223106d;

    public C56233p(ReceiverParameterDescriptor receiverParameterDescriptor) {
        this.f223106d = receiverParameterDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.m124106F(this.f223106d);
    }
}
