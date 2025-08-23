package kotlin.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CharCategoryJVM.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b\tj\u0002\b.¨\u0006/"}, m122960d2 = {"Lkotlin/text/CharCategory;", "", "", "value", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "d", "I", "getValue", "()I", "e", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "Companion", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "J", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class CharCategory {

    /* renamed from: K */
    public static final /* synthetic */ CharCategory[] f164352K;

    /* renamed from: L */
    public static final /* synthetic */ EnumEntries f164353L;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String code;

    /* renamed from: g */
    public static final CharCategory f164355g = new CharCategory("UNASSIGNED", 0, 0, "Cn");

    /* renamed from: h */
    public static final CharCategory f164356h = new CharCategory("UPPERCASE_LETTER", 1, 1, "Lu");

    /* renamed from: i */
    public static final CharCategory f164357i = new CharCategory("LOWERCASE_LETTER", 2, 2, "Ll");

    /* renamed from: j */
    public static final CharCategory f164358j = new CharCategory("TITLECASE_LETTER", 3, 3, "Lt");

    /* renamed from: k */
    public static final CharCategory f164359k = new CharCategory("MODIFIER_LETTER", 4, 4, "Lm");

    /* renamed from: l */
    public static final CharCategory f164360l = new CharCategory("OTHER_LETTER", 5, 5, "Lo");

    /* renamed from: m */
    public static final CharCategory f164361m = new CharCategory("NON_SPACING_MARK", 6, 6, "Mn");

    /* renamed from: n */
    public static final CharCategory f164362n = new CharCategory("ENCLOSING_MARK", 7, 7, "Me");

    /* renamed from: o */
    public static final CharCategory f164363o = new CharCategory("COMBINING_SPACING_MARK", 8, 8, "Mc");

    /* renamed from: p */
    public static final CharCategory f164364p = new CharCategory("DECIMAL_DIGIT_NUMBER", 9, 9, "Nd");

    /* renamed from: q */
    public static final CharCategory f164365q = new CharCategory("LETTER_NUMBER", 10, 10, "Nl");

    /* renamed from: r */
    public static final CharCategory f164366r = new CharCategory("OTHER_NUMBER", 11, 11, "No");

    /* renamed from: s */
    public static final CharCategory f164367s = new CharCategory("SPACE_SEPARATOR", 12, 12, "Zs");

    /* renamed from: t */
    public static final CharCategory f164368t = new CharCategory("LINE_SEPARATOR", 13, 13, "Zl");

    /* renamed from: u */
    public static final CharCategory f164369u = new CharCategory("PARAGRAPH_SEPARATOR", 14, 14, "Zp");

    /* renamed from: v */
    public static final CharCategory f164370v = new CharCategory("CONTROL", 15, 15, "Cc");

    /* renamed from: w */
    public static final CharCategory f164371w = new CharCategory("FORMAT", 16, 16, "Cf");

    /* renamed from: x */
    public static final CharCategory f164372x = new CharCategory("PRIVATE_USE", 17, 18, "Co");

    /* renamed from: y */
    public static final CharCategory f164373y = new CharCategory("SURROGATE", 18, 19, "Cs");

    /* renamed from: z */
    public static final CharCategory f164374z = new CharCategory("DASH_PUNCTUATION", 19, 20, "Pd");

    /* renamed from: A */
    public static final CharCategory f164342A = new CharCategory("START_PUNCTUATION", 20, 21, "Ps");

    /* renamed from: B */
    public static final CharCategory f164343B = new CharCategory("END_PUNCTUATION", 21, 22, "Pe");

    /* renamed from: C */
    public static final CharCategory f164344C = new CharCategory("CONNECTOR_PUNCTUATION", 22, 23, "Pc");

    /* renamed from: D */
    public static final CharCategory f164345D = new CharCategory("OTHER_PUNCTUATION", 23, 24, "Po");

    /* renamed from: E */
    public static final CharCategory f164346E = new CharCategory("MATH_SYMBOL", 24, 25, "Sm");

    /* renamed from: F */
    public static final CharCategory f164347F = new CharCategory("CURRENCY_SYMBOL", 25, 26, "Sc");

    /* renamed from: G */
    public static final CharCategory f164348G = new CharCategory("MODIFIER_SYMBOL", 26, 27, "Sk");

    /* renamed from: H */
    public static final CharCategory f164349H = new CharCategory("OTHER_SYMBOL", 27, 28, "So");

    /* renamed from: I */
    public static final CharCategory f164350I = new CharCategory("INITIAL_QUOTE_PUNCTUATION", 28, 29, "Pi");

    /* renamed from: J */
    public static final CharCategory f164351J = new CharCategory("FINAL_QUOTE_PUNCTUATION", 29, 30, "Pf");

    static {
        CharCategory[] charCategoryArrM130177a = m130177a();
        f164352K = charCategoryArrM130177a;
        f164353L = EnumEntriesKt.m123683a(charCategoryArrM130177a);
        INSTANCE = new Companion(null);
    }

    public CharCategory(String str, int i14, int i15, String str2) {
        this.value = i15;
        this.code = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ CharCategory[] m130177a() {
        return new CharCategory[]{f164355g, f164356h, f164357i, f164358j, f164359k, f164360l, f164361m, f164362n, f164363o, f164364p, f164365q, f164366r, f164367s, f164368t, f164369u, f164370v, f164371w, f164372x, f164373y, f164374z, f164342A, f164343B, f164344C, f164345D, f164346E, f164347F, f164348G, f164349H, f164350I, f164351J};
    }

    public static CharCategory valueOf(String str) {
        return (CharCategory) Enum.valueOf(CharCategory.class, str);
    }

    public static CharCategory[] values() {
        return (CharCategory[]) f164352K.clone();
    }
}
