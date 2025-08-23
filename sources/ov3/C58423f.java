package ov3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* renamed from: ov3.f */
/* loaded from: classes11.dex */
public class C58423f implements Function1 {

    /* renamed from: d */
    public final AbstractTypeConstructor f232423d;

    public C58423f(AbstractTypeConstructor abstractTypeConstructor) {
        this.f232423d = abstractTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractTypeConstructor.m129448D(this.f232423d, (TypeConstructor) obj);
    }
}
