package mv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* renamed from: mv3.d0 */
/* loaded from: classes11.dex */
public class C53261d0 implements Function0 {

    /* renamed from: d */
    public final DeserializedMemberScope.OptimizedImplementation f213543d;

    /* renamed from: e */
    public final DeserializedMemberScope f213544e;

    public C53261d0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation, DeserializedMemberScope deserializedMemberScope) {
        this.f213543d = optimizedImplementation;
        this.f213544e = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedMemberScope.OptimizedImplementation.m129286u(this.f213543d, this.f213544e);
    }
}
