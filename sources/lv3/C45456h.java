package lv3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;

/* renamed from: lv3.h */
/* loaded from: classes11.dex */
public class C45456h implements Function0 {

    /* renamed from: d */
    public final MemberDeserializer f182611d;

    /* renamed from: e */
    public final boolean f182612e;

    /* renamed from: f */
    public final ProtoBuf.Property f182613f;

    public C45456h(MemberDeserializer memberDeserializer, boolean z14, ProtoBuf.Property property) {
        this.f182611d = memberDeserializer;
        this.f182612e = z14;
        this.f182613f = property;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return MemberDeserializer.m129121n(this.f182611d, this.f182612e, this.f182613f);
    }
}
