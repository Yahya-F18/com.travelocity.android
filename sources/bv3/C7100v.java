package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;

/* renamed from: bv3.v */
/* loaded from: classes11.dex */
public class C7100v implements Function1 {

    /* renamed from: d */
    public final String f36967d;

    /* renamed from: e */
    public final String f36968e;

    public C7100v(String str, String str2) {
        this.f36967d = str;
        this.f36968e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m126201v(this.f36967d, this.f36968e, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
