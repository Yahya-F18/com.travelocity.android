package kotlin.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.collections.SlidingWindowKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Strings.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0019\u0010\f\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\r\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\r\u001a\u0019\u0010\u0010\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\r\u001a\u0011\u0010\u0011\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0014*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aO\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u001c*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"", "", "C1", "(Ljava/lang/CharSequence;)C", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "D1", "(Ljava/lang/CharSequence;I)Ljava/lang/Character;", "E1", "G1", "", "n", "A1", "(Ljava/lang/String;I)Ljava/lang/String;", "B1", "H1", "I1", "F1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "size", "", "z1", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "step", "", "partialWindows", "J1", "(Ljava/lang/CharSequence;IIZ)Ljava/util/List;", "R", "Lkotlin/Function1;", "transform", "K1", "(Ljava/lang/CharSequence;IIZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/StringsKt")
@SourceDebugExtension
/* renamed from: kotlin.text.m */
/* loaded from: classes11.dex */
public class C41407m extends C41406l {

    /* compiled from: _Strings.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: kotlin.text.m$a */
    public static final class a extends Lambda implements Function1<CharSequence, String> {

        /* renamed from: d */
        public static final a f164517d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(CharSequence it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.toString();
        }
    }

    @NotNull
    /* renamed from: A1 */
    public static String m130422A1(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i14 >= 0) {
            String strSubstring = str.substring(C41123b.m123974l(i14, str.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i14 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: B1 */
    public static String m130423B1(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i14 >= 0) {
            return m130429H1(str, C41123b.m123969g(str.length() - i14, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i14 + " is less than zero.").toString());
    }

    /* renamed from: C1 */
    public static char m130424C1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* renamed from: D1 */
    public static Character m130425D1(@NotNull CharSequence charSequence, int i14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i14 < 0 || i14 >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i14));
    }

    /* renamed from: E1 */
    public static char m130426E1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(StringsKt__StringsKt.m130323f0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @NotNull
    /* renamed from: F1 */
    public static CharSequence m130427F1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        StringBuilder sbReverse = new StringBuilder(charSequence).reverse();
        Intrinsics.checkNotNullExpressionValue(sbReverse, "reverse(...)");
        return sbReverse;
    }

    /* renamed from: G1 */
    public static char m130428G1(@NotNull CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    @NotNull
    /* renamed from: H1 */
    public static String m130429H1(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i14 >= 0) {
            String strSubstring = str.substring(0, C41123b.m123974l(i14, str.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i14 + " is less than zero.").toString());
    }

    @NotNull
    /* renamed from: I1 */
    public static String m130430I1(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i14 >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - C41123b.m123974l(i14, length));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i14 + " is less than zero.").toString());
    }

    @SinceKotlin
    @NotNull
    /* renamed from: J1 */
    public static final List<String> m130431J1(@NotNull CharSequence charSequence, int i14, int i15, boolean z14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return m130432K1(charSequence, i14, i15, z14, a.f164517d);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: K1 */
    public static final <R> List<R> m130432K1(@NotNull CharSequence charSequence, int i14, int i15, boolean z14, @NotNull Function1<? super CharSequence, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        SlidingWindowKt.m123398a(i14, i15);
        int length = charSequence.length();
        int i16 = 0;
        ArrayList arrayList = new ArrayList((length / i15) + (length % i15 == 0 ? 0 : 1));
        while (i16 >= 0 && i16 < length) {
            int i17 = i16 + i14;
            if (i17 < 0 || i17 > length) {
                if (!z14) {
                    break;
                }
                i17 = length;
            }
            arrayList.add(transform.invoke(charSequence.subSequence(i16, i17)));
            i16 += i15;
        }
        return arrayList;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: z1 */
    public static List<String> m130433z1(@NotNull CharSequence charSequence, int i14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return m130431J1(charSequence, i14, i14, true);
    }
}
