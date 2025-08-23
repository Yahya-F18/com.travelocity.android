package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmBuiltInsCustomizer.kt */
/* loaded from: classes11.dex */
public final class JvmBuiltInsCustomizerKt {

    /* renamed from: a */
    @NotNull
    public static final Name f160954a;

    /* renamed from: b */
    @NotNull
    public static final Name f160955b;

    static {
        Name nameM127885m = Name.m127885m("getFirst");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f160954a = nameM127885m;
        Name nameM127885m2 = Name.m127885m("getLast");
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        f160955b = nameM127885m2;
    }
}
