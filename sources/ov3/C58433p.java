package ov3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: ov3.p */
/* loaded from: classes11.dex */
public class C58433p implements Function0 {

    /* renamed from: d */
    public final KotlinTypeRefiner f232441d;

    /* renamed from: e */
    public final LazyWrappedType f232442e;

    public C58433p(KotlinTypeRefiner kotlinTypeRefiner, LazyWrappedType lazyWrappedType) {
        this.f232441d = kotlinTypeRefiner;
        this.f232442e = lazyWrappedType;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return LazyWrappedType.m129556U0(this.f232441d, this.f232442e);
    }
}
