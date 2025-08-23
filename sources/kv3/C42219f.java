package kv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* renamed from: kv3.f */
/* loaded from: classes11.dex */
public class C42219f implements Function0 {

    /* renamed from: d */
    public final TypeSubstitutor f167465d;

    public C42219f(TypeSubstitutor typeSubstitutor) {
        this.f167465d = typeSubstitutor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return SubstitutingScope.m128991n(this.f167465d);
    }
}
