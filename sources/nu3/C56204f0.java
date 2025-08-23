package nu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KClassImpl;

/* renamed from: nu3.f0 */
/* loaded from: classes11.dex */
public class C56204f0 implements Function0 {

    /* renamed from: d */
    public final KClassImpl f223073d;

    /* renamed from: e */
    public final KClassImpl.Data f223074e;

    public C56204f0(KClassImpl kClassImpl, KClassImpl.Data data) {
        this.f223073d = kClassImpl;
        this.f223074e = data;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KClassImpl.Data.m124158W(this.f223073d, this.f223074e);
    }
}
