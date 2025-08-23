package mv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* renamed from: mv3.a0 */
/* loaded from: classes11.dex */
public class C53255a0 implements Function1 {

    /* renamed from: d */
    public final DeserializedMemberScope.OptimizedImplementation f213536d;

    public C53255a0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation) {
        this.f213536d = optimizedImplementation;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedMemberScope.OptimizedImplementation.m129284s(this.f213536d, (Name) obj);
    }
}
