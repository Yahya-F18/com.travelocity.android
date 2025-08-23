package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty2;

/* loaded from: classes11.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements KMutableProperty2 {
    public MutablePropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m123845i(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return mo123835A(obj, obj2);
    }

    @SinceKotlin
    public MutablePropertyReference2(Class cls, String str, String str2, int i14) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i14);
    }

    @Override // kotlin.reflect.KMutableProperty
    /* renamed from: d */
    public KMutableProperty2.Setter mo123833d() {
        return ((KMutableProperty2) getReflected()).mo123833d();
    }

    @Override // kotlin.reflect.KProperty
    /* renamed from: f */
    public KProperty2.Getter mo124293p0() {
        return ((KMutableProperty2) getReflected()).mo124293p0();
    }
}
