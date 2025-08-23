package mv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* renamed from: mv3.k */
/* loaded from: classes11.dex */
public class C53269k implements Function1 {

    /* renamed from: d */
    public final DeserializedClassDescriptor.C41295b f213552d;

    /* renamed from: e */
    public final DeserializedClassDescriptor f213553e;

    public C53269k(DeserializedClassDescriptor.C41295b c41295b, DeserializedClassDescriptor deserializedClassDescriptor) {
        this.f213552d = c41295b;
        this.f213553e = deserializedClassDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedClassDescriptor.C41295b.m129255f(this.f213552d, this.f213553e, (Name) obj);
    }
}
