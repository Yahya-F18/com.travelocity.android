package mv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;

/* renamed from: mv3.m */
/* loaded from: classes11.dex */
public class C53271m implements Function0 {

    /* renamed from: d */
    public final DeserializedClassDescriptor f213555d;

    /* renamed from: e */
    public final ProtoBuf.EnumEntry f213556e;

    public C53271m(DeserializedClassDescriptor deserializedClassDescriptor, ProtoBuf.EnumEntry enumEntry) {
        this.f213555d = deserializedClassDescriptor;
        this.f213556e = enumEntry;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return DeserializedClassDescriptor.C41295b.m129256g(this.f213555d, this.f213556e);
    }
}
