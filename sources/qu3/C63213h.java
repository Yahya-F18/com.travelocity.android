package qu3;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;

/* renamed from: qu3.h */
/* loaded from: classes11.dex */
public class C63213h implements Function1 {

    /* renamed from: d */
    public final JvmBuiltInsCustomizer f252066d;

    public C63213h(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f252066d = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return JvmBuiltInsCustomizer.m124767s(this.f252066d, (Pair) obj);
    }
}
