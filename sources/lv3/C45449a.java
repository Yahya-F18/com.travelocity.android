package lv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider;

/* renamed from: lv3.a */
/* loaded from: classes11.dex */
public class C45449a implements Function1 {

    /* renamed from: d */
    public final AbstractDeserializedPackageFragmentProvider f182598d;

    public C45449a(AbstractDeserializedPackageFragmentProvider abstractDeserializedPackageFragmentProvider) {
        this.f182598d = abstractDeserializedPackageFragmentProvider;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return AbstractDeserializedPackageFragmentProvider.m129029f(this.f182598d, (FqName) obj);
    }
}
