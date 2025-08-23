package ov3;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: ov3.o */
/* loaded from: classes11.dex */
public class C58432o implements Function1 {

    /* renamed from: d */
    public final TypeConstructor f232436d;

    /* renamed from: e */
    public final List f232437e;

    /* renamed from: f */
    public final TypeAttributes f232438f;

    /* renamed from: g */
    public final boolean f232439g;

    /* renamed from: h */
    public final MemberScope f232440h;

    public C58432o(TypeConstructor typeConstructor, List list, TypeAttributes typeAttributes, boolean z14, MemberScope memberScope) {
        this.f232436d = typeConstructor;
        this.f232437e = list;
        this.f232438f = typeAttributes;
        this.f232439g = z14;
        this.f232440h = memberScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return KotlinTypeFactory.m129547q(this.f232436d, this.f232437e, this.f232438f, this.f232439g, this.f232440h, (KotlinTypeRefiner) obj);
    }
}
