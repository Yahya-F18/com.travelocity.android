package pv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;

/* renamed from: pv3.d */
/* loaded from: classes11.dex */
public class C61198d implements Function0 {

    /* renamed from: d */
    public final NewCapturedTypeConstructor f243399d;

    /* renamed from: e */
    public final KotlinTypeRefiner f243400e;

    public C61198d(NewCapturedTypeConstructor newCapturedTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
        this.f243399d = newCapturedTypeConstructor;
        this.f243400e = kotlinTypeRefiner;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return NewCapturedTypeConstructor.m129835r(this.f243399d, this.f243400e);
    }
}
