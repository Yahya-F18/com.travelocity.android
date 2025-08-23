package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* renamed from: lv3.m */
/* loaded from: classes11.dex */
public class C45461m implements Function1 {

    /* renamed from: d */
    public final TypeDeserializer f182629d;

    public C45461m(TypeDeserializer typeDeserializer) {
        this.f182629d = typeDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeDeserializer.m129164f(this.f182629d, ((Number) obj).intValue());
    }
}
