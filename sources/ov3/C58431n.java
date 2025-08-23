package ov3;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: ov3.n */
/* loaded from: classes11.dex */
public class C58431n implements Function1 {

    /* renamed from: d */
    public final TypeConstructor f232432d;

    /* renamed from: e */
    public final List f232433e;

    /* renamed from: f */
    public final TypeAttributes f232434f;

    /* renamed from: g */
    public final boolean f232435g;

    public C58431n(TypeConstructor typeConstructor, List list, TypeAttributes typeAttributes, boolean z14) {
        this.f232432d = typeConstructor;
        this.f232433e = list;
        this.f232434f = typeAttributes;
        this.f232435g = z14;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return KotlinTypeFactory.m129544n(this.f232432d, this.f232433e, this.f232434f, this.f232435g, (KotlinTypeRefiner) obj);
    }
}
