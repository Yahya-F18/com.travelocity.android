package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;

/* renamed from: lv3.q */
/* loaded from: classes11.dex */
public class C45465q implements Function1 {

    /* renamed from: d */
    public static final C45465q f182634d = new C45465q();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Integer.valueOf(TypeDeserializer.m129158A((ProtoBuf.Type) obj));
    }
}
