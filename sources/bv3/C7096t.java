package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;

/* renamed from: bv3.t */
/* loaded from: classes11.dex */
public class C7096t implements Function1 {

    /* renamed from: d */
    public final String f36958d;

    /* renamed from: e */
    public final String f36959e;

    public C7096t(String str, String str2) {
        this.f36958d = str;
        this.f36959e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m126195s(this.f36958d, this.f36959e, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
