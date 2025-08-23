package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialNames.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SpecialNames {

    /* renamed from: a */
    @NotNull
    public static final SpecialNames f162872a = new SpecialNames();

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final Name f162873b;

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final Name f162874c;

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final Name f162875d;

    /* renamed from: e */
    @JvmField
    @NotNull
    public static final Name f162876e;

    /* renamed from: f */
    @JvmField
    @NotNull
    public static final Name f162877f;

    /* renamed from: g */
    @JvmField
    @NotNull
    public static final FqName f162878g;

    /* renamed from: h */
    @JvmField
    @NotNull
    public static final Name f162879h;

    /* renamed from: i */
    @JvmField
    @NotNull
    public static final Name f162880i;

    /* renamed from: j */
    @JvmField
    @NotNull
    public static final Name f162881j;

    /* renamed from: k */
    @JvmField
    @NotNull
    public static final Name f162882k;

    /* renamed from: l */
    @JvmField
    @NotNull
    public static final Name f162883l;

    /* renamed from: m */
    @JvmField
    @NotNull
    public static final Name f162884m;

    /* renamed from: n */
    @JvmField
    @NotNull
    public static final Name f162885n;

    /* renamed from: o */
    @JvmField
    @NotNull
    public static final Name f162886o;

    /* renamed from: p */
    @JvmField
    @NotNull
    public static final Name f162887p;

    /* renamed from: q */
    @JvmField
    @NotNull
    public static final Name f162888q;

    /* renamed from: r */
    @JvmField
    @NotNull
    public static final Name f162889r;

    static {
        Name nameM127887r = Name.m127887r("<no name provided>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r, "special(...)");
        f162873b = nameM127887r;
        Name nameM127887r2 = Name.m127887r("<root package>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r2, "special(...)");
        f162874c = nameM127887r2;
        Name nameM127885m = Name.m127885m("Companion");
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        f162875d = nameM127885m;
        Name nameM127885m2 = Name.m127885m("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        f162876e = nameM127885m2;
        Name nameM127887r3 = Name.m127887r("<anonymous>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r3, "special(...)");
        f162877f = nameM127887r3;
        FqName fqNameM127852k = FqName.m127852k(Name.m127887r("<anonymous>"));
        Intrinsics.checkNotNullExpressionValue(fqNameM127852k, "topLevel(...)");
        f162878g = fqNameM127852k;
        Name nameM127887r4 = Name.m127887r("<unary>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r4, "special(...)");
        f162879h = nameM127887r4;
        Name nameM127887r5 = Name.m127887r("<this>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r5, "special(...)");
        f162880i = nameM127887r5;
        Name nameM127887r6 = Name.m127887r("<init>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r6, "special(...)");
        f162881j = nameM127887r6;
        Name nameM127887r7 = Name.m127887r("<iterator>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r7, "special(...)");
        f162882k = nameM127887r7;
        Name nameM127887r8 = Name.m127887r("<destruct>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r8, "special(...)");
        f162883l = nameM127887r8;
        Name nameM127887r9 = Name.m127887r("<local>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r9, "special(...)");
        f162884m = nameM127887r9;
        Name nameM127887r10 = Name.m127887r("<unused var>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r10, "special(...)");
        f162885n = nameM127887r10;
        Name nameM127887r11 = Name.m127887r("<set-?>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r11, "special(...)");
        f162886o = nameM127887r11;
        Name nameM127887r12 = Name.m127887r("<array>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r12, "special(...)");
        f162887p = nameM127887r12;
        Name nameM127887r13 = Name.m127887r("<receiver>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r13, "special(...)");
        f162888q = nameM127887r13;
        Name nameM127887r14 = Name.m127887r("<get-entries>");
        Intrinsics.checkNotNullExpressionValue(nameM127887r14, "special(...)");
        f162889r = nameM127887r14;
    }

    private SpecialNames() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final Name m127894b(Name name) {
        return (name == null || name.m127891p()) ? f162876e : name;
    }

    /* renamed from: a */
    public final boolean m127895a(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM127888b = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return strM127888b.length() > 0 && !name.m127891p();
    }
}
