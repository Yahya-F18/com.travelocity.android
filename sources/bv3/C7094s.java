package bv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancementBuilder;

/* renamed from: bv3.s */
/* loaded from: classes11.dex */
public class C7094s implements Function1 {

    /* renamed from: d */
    public final String f36955d;

    /* renamed from: e */
    public final String f36956e;

    public C7094s(String str, String str2) {
        this.f36955d = str;
        this.f36956e = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return PredefinedEnhancementInfoKt.m126193r(this.f36955d, this.f36956e, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
    }
}
