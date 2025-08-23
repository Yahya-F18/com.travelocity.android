package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;

/* renamed from: bv3.w */
/* loaded from: classes11.dex */
public class C7101w implements Function1 {

    /* renamed from: d */
    public final String f36969d;

    /* renamed from: e */
    public final String f36970e;

    public C7101w(String str, String str2) {
        this.f36969d = str;
        this.f36970e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m126202w(this.f36969d, this.f36970e, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
