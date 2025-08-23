package gv3;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;

/* renamed from: gv3.e */
/* loaded from: classes11.dex */
public class C30782e implements Function2 {

    /* renamed from: d */
    public final CallableDescriptor f115065d;

    /* renamed from: e */
    public final CallableDescriptor f115066e;

    public C30782e(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        this.f115065d = callableDescriptor;
        this.f115066e = callableDescriptor2;
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(DescriptorEquivalenceForOverrides.m128555i(this.f115065d, this.f115066e, (DeclarationDescriptor) obj, (DeclarationDescriptor) obj2));
    }
}
