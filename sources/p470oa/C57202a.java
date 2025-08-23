package p470oa;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlEncode.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "b", "(I)Ljava/lang/String;", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oa.a */
/* loaded from: classes12.dex */
public final class C57202a {
    /* renamed from: a */
    public static final boolean m178365a(int i14) {
        if (97 <= i14 && i14 < 123) {
            return true;
        }
        if (65 > i14 || i14 >= 91) {
            return (48 <= i14 && i14 < 58) || i14 == 45 || i14 == 46 || i14 == 95 || i14 == 126;
        }
        return true;
    }

    /* renamed from: b */
    public static final String m178366b(int i14) {
        String string = Integer.toString(i14, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 1) {
            upperCase = '0' + upperCase;
        }
        return '%' + upperCase;
    }

    @NotNull
    /* renamed from: c */
    public static final String m178367c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb4 = new StringBuilder();
        for (byte b14 : C41405k.m130419x(str)) {
            int i14 = b14 & 255;
            if (m178365a(i14)) {
                sb4.append((char) i14);
            } else {
                sb4.append(m178366b(i14));
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
