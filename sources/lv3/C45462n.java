package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* renamed from: lv3.n */
/* loaded from: classes11.dex */
public class C45462n implements Function1 {

    /* renamed from: d */
    public final TypeDeserializer f182630d;

    public C45462n(TypeDeserializer typeDeserializer) {
        this.f182630d = typeDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeDeserializer.m129168v(this.f182630d, ((Number) obj).intValue());
    }
}
