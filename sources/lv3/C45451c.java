package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;

/* renamed from: lv3.c */
/* loaded from: classes11.dex */
public class C45451c implements Function1 {

    /* renamed from: d */
    public final DeserializedPackageFragmentImpl f182600d;

    public C45451c(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl) {
        this.f182600d = deserializedPackageFragmentImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return DeserializedPackageFragmentImpl.m129105O0(this.f182600d, (ClassId) obj);
    }
}
