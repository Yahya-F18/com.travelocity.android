package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;

/* renamed from: lv3.j */
/* loaded from: classes11.dex */
public class C45458j implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182617d;

    /* renamed from: e */
    public final ProtoContainer f182618e;

    /* renamed from: f */
    public final MessageLite f182619f;

    /* renamed from: g */
    public final AnnotatedCallableKind f182620g;

    /* renamed from: h */
    public final int f182621h;

    /* renamed from: i */
    public final ProtoBuf.ValueParameter f182622i;

    public C45458j(MemberDeserializer memberDeserializer, ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i14, ProtoBuf.ValueParameter valueParameter) {
        this.f182617d = memberDeserializer;
        this.f182618e = protoContainer;
        this.f182619f = messageLite;
        this.f182620g = annotatedCallableKind;
        this.f182621h = i14;
        this.f182622i = valueParameter;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129111C(this.f182617d, this.f182618e, this.f182619f, this.f182620g, this.f182621h, this.f182622i);
    }
}
