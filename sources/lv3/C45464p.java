package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* renamed from: lv3.p */
/* loaded from: classes11.dex */
public class C45464p implements Function1 {

    /* renamed from: d */
    public final TypeDeserializer f182633d;

    public C45464p(TypeDeserializer typeDeserializer) {
        this.f182633d = typeDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeDeserializer.m129170z(this.f182633d, (ProtoBuf.Type) obj);
    }
}
