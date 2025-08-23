package kotlin.jvm.internal;

import kotlin.SinceKotlin;

/* loaded from: classes11.dex */
public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    @SinceKotlin
    public MutablePropertyReference2Impl(Class cls, String str, String str2, int i14) {
        super(cls, str, str2, i14);
    }

    @Override // kotlin.reflect.KProperty2
    /* renamed from: A */
    public Object mo123835A(Object obj, Object obj2) {
        return mo124293p0().call(obj, obj2);
    }
}
