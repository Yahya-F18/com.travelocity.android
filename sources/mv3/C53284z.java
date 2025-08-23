package mv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* renamed from: mv3.z */
/* loaded from: classes11.dex */
public class C53284z implements Function1 {

    /* renamed from: d */
    public final DeserializedMemberScope.OptimizedImplementation f213571d;

    public C53284z(DeserializedMemberScope.OptimizedImplementation optimizedImplementation) {
        this.f213571d = optimizedImplementation;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedMemberScope.OptimizedImplementation.m129283q(this.f213571d, (Name) obj);
    }
}
