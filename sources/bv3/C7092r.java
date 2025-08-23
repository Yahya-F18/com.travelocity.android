package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;

/* renamed from: bv3.r */
/* loaded from: classes11.dex */
public class C7092r implements Function1 {

    /* renamed from: d */
    public final String f36952d;

    /* renamed from: e */
    public final String f36953e;

    public C7092r(String str, String str2) {
        this.f36952d = str;
        this.f36953e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m126191q(this.f36952d, this.f36953e, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
