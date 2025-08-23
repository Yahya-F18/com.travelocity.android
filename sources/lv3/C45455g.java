package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;

/* renamed from: lv3.g */
/* loaded from: classes11.dex */
public class C45455g implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182608d;

    /* renamed from: e */
    public final MessageLite f182609e;

    /* renamed from: f */
    public final AnnotatedCallableKind f182610f;

    public C45455g(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        this.f182608d = memberDeserializer;
        this.f182609e = messageLite;
        this.f182610f = annotatedCallableKind;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129120k(this.f182608d, this.f182609e, this.f182610f);
    }
}
