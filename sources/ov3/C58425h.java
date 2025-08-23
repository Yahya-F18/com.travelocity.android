package ov3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* renamed from: ov3.h */
/* loaded from: classes11.dex */
public class C58425h implements Function1 {

    /* renamed from: d */
    public final AbstractTypeConstructor f232425d;

    public C58425h(AbstractTypeConstructor abstractTypeConstructor) {
        this.f232425d = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.m129450F(this.f232425d, (TypeConstructor) obj);
    }
}
