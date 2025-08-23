package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;

/* renamed from: bv3.p */
/* loaded from: classes11.dex */
public class C7088p implements Function1 {

    /* renamed from: d */
    public final String f36947d;

    /* renamed from: e */
    public final String f36948e;

    public C7088p(String str, String str2) {
        this.f36947d = str;
        this.f36948e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m126189p(this.f36947d, this.f36948e, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
