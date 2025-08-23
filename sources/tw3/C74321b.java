package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractJsonLexer.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "token", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(B)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(C)B", "", "b", "(I)C", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.b */
/* loaded from: classes11.dex */
public final class C74321b {
    /* renamed from: a */
    public static final byte m234161a(char c14) {
        if (c14 < '~') {
            return C74335i.CHAR_TO_TOKEN[c14];
        }
        return (byte) 0;
    }

    /* renamed from: b */
    public static final char m234162b(int i14) {
        if (i14 < 117) {
            return C74335i.ESCAPE_2_CHAR[i14];
        }
        return (char) 0;
    }

    @NotNull
    /* renamed from: c */
    public static final String m234163c(byte b14) {
        return b14 == 1 ? "quotation mark '\"'" : b14 == 2 ? "string escape sequence '\\'" : b14 == 4 ? "comma ','" : b14 == 5 ? "colon ':'" : b14 == 6 ? "start of the object '{'" : b14 == 7 ? "end of the object '}'" : b14 == 8 ? "start of the array '['" : b14 == 9 ? "end of the array ']'" : b14 == 10 ? "end of the input" : b14 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }
}
