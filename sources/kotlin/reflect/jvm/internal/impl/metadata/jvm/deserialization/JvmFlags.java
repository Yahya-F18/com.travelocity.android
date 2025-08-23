package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmFlags.kt */
/* loaded from: classes11.dex */
public final class JvmFlags {

    /* renamed from: a */
    @NotNull
    public static final JvmFlags f162820a = new JvmFlags();

    /* renamed from: b */
    public static final Flags.BooleanFlagField f162821b = Flags.FlagField.m127603c();

    /* renamed from: c */
    public static final Flags.BooleanFlagField f162822c;

    /* renamed from: d */
    public static final Flags.BooleanFlagField f162823d;

    static {
        Flags.BooleanFlagField booleanFlagFieldM127603c = Flags.FlagField.m127603c();
        f162822c = booleanFlagFieldM127603c;
        f162823d = Flags.FlagField.m127602b(booleanFlagFieldM127603c);
    }

    private JvmFlags() {
    }

    /* renamed from: a */
    public final Flags.BooleanFlagField m127806a() {
        return f162821b;
    }
}
