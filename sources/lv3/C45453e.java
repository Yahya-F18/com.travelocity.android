package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* renamed from: lv3.e */
/* loaded from: classes11.dex */
public class C45453e implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182602d;

    /* renamed from: e */
    public final ProtoBuf.Property f182603e;

    /* renamed from: f */
    public final DeserializedPropertyDescriptor f182604f;

    public C45453e(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f182602d = memberDeserializer;
        this.f182603e = property;
        this.f182604f = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129123v(this.f182602d, this.f182603e, this.f182604f);
    }
}
