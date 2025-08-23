package mv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;

/* renamed from: mv3.b0 */
/* loaded from: classes11.dex */
public class C53257b0 implements Function1 {

    /* renamed from: d */
    public final DeserializedMemberScope.OptimizedImplementation f213538d;

    public C53257b0(DeserializedMemberScope.OptimizedImplementation optimizedImplementation) {
        this.f213538d = optimizedImplementation;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedMemberScope.OptimizedImplementation.m129285t(this.f213538d, (Name) obj);
    }
}
