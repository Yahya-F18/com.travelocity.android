package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDeserializer;

/* renamed from: lv3.b */
/* loaded from: classes11.dex */
public class C45450b implements Function1 {

    /* renamed from: d */
    public final ClassDeserializer f182599d;

    public C45450b(ClassDeserializer classDeserializer) {
        this.f182599d = classDeserializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ClassDeserializer.m129051c(this.f182599d, (ClassDeserializer.C41289a) obj);
    }
}
