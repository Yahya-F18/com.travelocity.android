package gv3;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

/* renamed from: gv3.d */
/* loaded from: classes11.dex */
public class C30781d implements KotlinTypeChecker.TypeConstructorEquality {

    /* renamed from: a */
    public final boolean f115062a;

    /* renamed from: b */
    public final CallableDescriptor f115063b;

    /* renamed from: c */
    public final CallableDescriptor f115064c;

    public C30781d(boolean z14, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        this.f115062a = z14;
        this.f115063b = callableDescriptor;
        this.f115064c = callableDescriptor2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.TypeConstructorEquality
    /* renamed from: a */
    public boolean mo91874a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        return DescriptorEquivalenceForOverrides.m128554h(this.f115062a, this.f115063b, this.f115064c, typeConstructor, typeConstructor2);
    }
}
