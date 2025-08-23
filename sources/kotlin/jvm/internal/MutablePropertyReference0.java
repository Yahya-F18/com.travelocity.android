package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KProperty0;

/* loaded from: classes11.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements KMutableProperty0 {
    public MutablePropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m123843g(this);
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return get();
    }

    @SinceKotlin
    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i14) {
        super(obj, cls, str, str2, i14);
    }

    @Override // kotlin.reflect.KMutableProperty
    /* renamed from: d */
    public KMutableProperty0.Setter mo123833d() {
        return ((KMutableProperty0) getReflected()).mo123833d();
    }

    @Override // kotlin.reflect.KProperty
    /* renamed from: f */
    public KProperty0.Getter mo124293p0() {
        return ((KMutableProperty0) getReflected()).mo124293p0();
    }
}
