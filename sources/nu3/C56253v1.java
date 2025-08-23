package nu3;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KTypeImpl;

/* renamed from: nu3.v1 */
/* loaded from: classes11.dex */
public class C56253v1 implements Function0 {

    /* renamed from: d */
    public final KTypeImpl f223129d;

    /* renamed from: e */
    public final int f223130e;

    /* renamed from: f */
    public final Lazy f223131f;

    public C56253v1(KTypeImpl kTypeImpl, int i14, Lazy lazy) {
        this.f223129d = kTypeImpl;
        this.f223130e = i14;
        this.f223131f = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return KTypeImpl.m124343p(this.f223129d, this.f223130e, this.f223131f);
    }
}
