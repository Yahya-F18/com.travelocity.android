package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* renamed from: lv3.l */
/* loaded from: classes11.dex */
public class C45460l implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182626d;

    /* renamed from: e */
    public final ProtoBuf.Property f182627e;

    /* renamed from: f */
    public final DeserializedPropertyDescriptor f182628f;

    public C45460l(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f182626d = memberDeserializer;
        this.f182627e = property;
        this.f182628f = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129126y(this.f182626d, this.f182627e, this.f182628f);
    }
}
