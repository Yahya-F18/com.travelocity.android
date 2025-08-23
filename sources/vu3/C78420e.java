package vu3;

import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;

/* renamed from: vu3.e */
/* loaded from: classes11.dex */
public class C78420e implements Function1 {

    /* renamed from: d */
    public final ReflectJavaClass f321208d;

    public C78420e(ReflectJavaClass reflectJavaClass) {
        this.f321208d = reflectJavaClass;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(ReflectJavaClass.m125392Q(this.f321208d, (Method) obj));
    }
}
