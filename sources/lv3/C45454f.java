package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

/* renamed from: lv3.f */
/* loaded from: classes11.dex */
public class C45454f implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182605d;

    /* renamed from: e */
    public final ProtoBuf.Property f182606e;

    /* renamed from: f */
    public final DeserializedPropertyDescriptor f182607f;

    public C45454f(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        this.f182605d = memberDeserializer;
        this.f182606e = property;
        this.f182607f = deserializedPropertyDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129125x(this.f182605d, this.f182606e, this.f182607f);
    }
}
