package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* loaded from: classes11.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements KMutableProperty1 {
    public MutablePropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m123844h(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    @SinceKotlin
    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i14) {
        super(obj, cls, str, str2, i14);
    }

    @Override // kotlin.reflect.KMutableProperty
    /* renamed from: d */
    public KMutableProperty1.Setter mo123833d() {
        return ((KMutableProperty1) getReflected()).mo123833d();
    }

    @Override // kotlin.reflect.KProperty
    /* renamed from: f */
    public KProperty1.Getter mo124293p0() {
        return ((KMutableProperty1) getReflected()).mo124293p0();
    }
}
