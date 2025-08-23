package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* renamed from: lv3.k */
/* loaded from: classes11.dex */
public class C45459k implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182623d;

    /* renamed from: e */
    public final ProtoBuf.Property f182624e;

    /* renamed from: f */
    public final DeserializedPropertyDescriptor f182625f;

    public C45459k(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f182623d = memberDeserializer;
        this.f182624e = property;
        this.f182625f = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129124w(this.f182623d, this.f182624e, this.f182625f);
    }
}
