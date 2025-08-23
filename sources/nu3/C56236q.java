package nu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* renamed from: nu3.q */
/* loaded from: classes11.dex */
public class C56236q implements Function0 {

    /* renamed from: d */
    public final CallableMemberDescriptor f223109d;

    /* renamed from: e */
    public final int f223110e;

    public C56236q(CallableMemberDescriptor callableMemberDescriptor, int i14) {
        this.f223109d = callableMemberDescriptor;
        this.f223110e = i14;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KCallableImpl.m124107G(this.f223109d, this.f223110e);
    }
}
