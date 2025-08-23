package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: NameUtils.kt */
/* loaded from: classes11.dex */
public final class NameUtils {

    /* renamed from: a */
    @NotNull
    public static final NameUtils f162869a = new NameUtils();

    /* renamed from: b */
    @NotNull
    public static final Regex f162870b = new Regex("[^\\p{L}\\p{Digit}]");

    /* renamed from: c */
    @NotNull
    public static final String f162871c = "$context_receiver";

    private NameUtils() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final Name m127892a(int i14) {
        Name nameM127885m = Name.m127885m(f162871c + '_' + i14);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        return nameM127885m;
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m127893b(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f162870b.replace(name, "_");
    }
}
