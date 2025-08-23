package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

/* compiled from: DeserializedMemberScope.kt */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1 */
/* loaded from: classes11.dex */
public final class C41299xb5e458c1 implements Function0 {

    /* renamed from: d */
    public final /* synthetic */ Parser f163649d;

    /* renamed from: e */
    public final /* synthetic */ ByteArrayInputStream f163650e;

    /* renamed from: f */
    public final /* synthetic */ DeserializedMemberScope f163651f;

    public C41299xb5e458c1(Parser parser, ByteArrayInputStream byteArrayInputStream, DeserializedMemberScope deserializedMemberScope) {
        this.f163649d = parser;
        this.f163650e = byteArrayInputStream;
        this.f163651f = deserializedMemberScope;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MessageLite invoke() {
        return (MessageLite) this.f163649d.mo127939a(this.f163650e, this.f163651f.m129272s().m129091c().m129070k());
    }
}
