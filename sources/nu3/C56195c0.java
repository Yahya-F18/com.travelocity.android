package nu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* renamed from: nu3.c0 */
/* loaded from: classes11.dex */
public class C56195c0 implements Function0 {

    /* renamed from: d */
    public final KotlinType f223060d;

    /* renamed from: e */
    public final KClassImpl.Data f223061e;

    /* renamed from: f */
    public final KClassImpl f223062f;

    public C56195c0(KotlinType kotlinType, KClassImpl.Data data, KClassImpl kClassImpl) {
        this.f223060d = kotlinType;
        this.f223061e = data;
        this.f223062f = kClassImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.m124160Y(this.f223060d, this.f223061e, this.f223062f);
    }
}
