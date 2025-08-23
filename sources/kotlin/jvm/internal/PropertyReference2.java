package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty2;

/* loaded from: classes11.dex */
public abstract class PropertyReference2 extends PropertyReference implements KProperty2 {
    public PropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m123849m(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return mo123835A(obj, obj2);
    }

    @SinceKotlin
    public PropertyReference2(Class cls, String str, String str2, int i14) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i14);
    }

    @Override // kotlin.reflect.KProperty
    /* renamed from: f */
    public KProperty2.Getter mo124293p0() {
        return ((KProperty2) getReflected()).mo124293p0();
    }
}
