package ov3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: ov3.m */
/* loaded from: classes11.dex */
public class C58430m implements Function1 {

    /* renamed from: d */
    public final IntersectionTypeConstructor f232431d;

    public C58430m(IntersectionTypeConstructor intersectionTypeConstructor) {
        this.f232431d = intersectionTypeConstructor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return IntersectionTypeConstructor.m129521k(this.f232431d, (KotlinTypeRefiner) obj);
    }
}
