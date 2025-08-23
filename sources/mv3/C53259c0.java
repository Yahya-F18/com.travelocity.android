package mv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* renamed from: mv3.c0 */
/* loaded from: classes11.dex */
public class C53259c0 implements Function0 {

    /* renamed from: d */
    public final DeserializedMemberScope.OptimizedImplementation f213540d;

    /* renamed from: e */
    public final DeserializedMemberScope f213541e;

    public C53259c0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation, DeserializedMemberScope deserializedMemberScope) {
        this.f213540d = optimizedImplementation;
        this.f213541e = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.OptimizedImplementation.m129282p(this.f213540d, this.f213541e);
    }
}
