package ov3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* renamed from: ov3.k */
/* loaded from: classes11.dex */
public class C58428k implements Function1 {

    /* renamed from: d */
    public final Function1 f232429d;

    public C58428k(Function1 function1) {
        this.f232429d = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return IntersectionTypeConstructor.m129524p(this.f232429d, (KotlinType) obj);
    }
}
