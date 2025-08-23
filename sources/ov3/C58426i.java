package ov3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* renamed from: ov3.i */
/* loaded from: classes11.dex */
public class C58426i implements Function1 {

    /* renamed from: d */
    public final AbstractTypeConstructor f232426d;

    public C58426i(AbstractTypeConstructor abstractTypeConstructor) {
        this.f232426d = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.m129451G(this.f232426d, (KotlinType) obj);
    }
}
