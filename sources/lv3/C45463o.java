package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* renamed from: lv3.o */
/* loaded from: classes11.dex */
public class C45463o implements Function0 {

    /* renamed from: d */
    public final TypeDeserializer f182631d;

    /* renamed from: e */
    public final ProtoBuf.Type f182632e;

    public C45463o(TypeDeserializer typeDeserializer, ProtoBuf.Type type) {
        this.f182631d = typeDeserializer;
        this.f182632e = type;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return TypeDeserializer.m129167r(this.f182631d, this.f182632e);
    }
}
