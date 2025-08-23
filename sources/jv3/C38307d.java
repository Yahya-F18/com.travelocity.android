package jv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* renamed from: jv3.d */
/* loaded from: classes11.dex */
public class C38307d implements Function1 {

    /* renamed from: d */
    public final boolean f148000d;

    public C38307d(boolean z14) {
        this.f148000d = z14;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DescriptorUtilsKt.m128869A(this.f148000d, (CallableMemberDescriptor) obj);
    }
}
