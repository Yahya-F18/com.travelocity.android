package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;

/* renamed from: lv3.i */
/* loaded from: classes11.dex */
public class C45457i implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182614d;

    /* renamed from: e */
    public final MessageLite f182615e;

    /* renamed from: f */
    public final AnnotatedCallableKind f182616f;

    public C45457i(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        this.f182614d = memberDeserializer;
        this.f182615e = messageLite;
        this.f182616f = annotatedCallableKind;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129122p(this.f182614d, this.f182615e, this.f182616f);
    }
}
