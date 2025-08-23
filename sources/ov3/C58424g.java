package ov3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* renamed from: ov3.g */
/* loaded from: classes11.dex */
public class C58424g implements Function1 {

    /* renamed from: d */
    public final AbstractTypeConstructor f232424d;

    public C58424g(AbstractTypeConstructor abstractTypeConstructor) {
        this.f232424d = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.m129449E(this.f232424d, (KotlinType) obj);
    }
}
