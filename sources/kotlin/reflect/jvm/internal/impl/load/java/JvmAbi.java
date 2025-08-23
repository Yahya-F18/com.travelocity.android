package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmAbi.kt */
/* loaded from: classes11.dex */
public final class JvmAbi {

    /* renamed from: a */
    @NotNull
    public static final JvmAbi f161565a = new JvmAbi();

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final FqName f161566b;

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final ClassId f161567c;

    /* renamed from: d */
    @NotNull
    public static final ClassId f161568d;

    /* renamed from: e */
    @NotNull
    public static final ClassId f161569e;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmField");
        f161566b = fqName;
        ClassId.Companion companion = ClassId.f162852d;
        f161567c = companion.m127850c(fqName);
        f161568d = companion.m127850c(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f161569e = ClassId.Companion.m127848b(companion, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private JvmAbi() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final String m125593b(@NotNull String propertyName) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        if (m125597f(propertyName)) {
            return propertyName;
        }
        return "get" + CapitalizeDecapitalizeKt.m130015a(propertyName);
    }

    @JvmStatic
    /* renamed from: c */
    public static final boolean m125594c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return C41405k.m130413P(name, "get", false, 2, null) || C41405k.m130413P(name, "is", false, 2, null);
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m125595d(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return C41405k.m130413P(name, "set", false, 2, null);
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final String m125596e(@NotNull String propertyName) {
        String strM130015a;
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("set");
        if (m125597f(propertyName)) {
            strM130015a = propertyName.substring(2);
            Intrinsics.checkNotNullExpressionValue(strM130015a, "substring(...)");
        } else {
            strM130015a = CapitalizeDecapitalizeKt.m130015a(propertyName);
        }
        sb4.append(strM130015a);
        return sb4.toString();
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m125597f(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!C41405k.m130413P(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.m123814i(97, cCharAt) > 0 || Intrinsics.m123814i(cCharAt, 122) > 0;
    }

    @NotNull
    /* renamed from: a */
    public final ClassId m125598a() {
        return f161569e;
    }
}
