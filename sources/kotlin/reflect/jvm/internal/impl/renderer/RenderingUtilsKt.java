package kotlin.reflect.jvm.internal.impl.renderer;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: RenderingUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class RenderingUtilsKt {
    @NotNull
    /* renamed from: a */
    public static final String m128540a(@NotNull FqNameUnsafe fqNameUnsafe) {
        Intrinsics.checkNotNullParameter(fqNameUnsafe, "<this>");
        List<Name> listM127870h = fqNameUnsafe.m127870h();
        Intrinsics.checkNotNullExpressionValue(listM127870h, "pathSegments(...)");
        return m128542c(listM127870h);
    }

    @NotNull
    /* renamed from: b */
    public static final String m128541b(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "<this>");
        if (!m128544e(name)) {
            String strM127888b = name.m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            return strM127888b;
        }
        StringBuilder sb4 = new StringBuilder();
        String strM127888b2 = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b2, "asString(...)");
        sb4.append('`' + strM127888b2);
        sb4.append('`');
        return sb4.toString();
    }

    @NotNull
    /* renamed from: c */
    public static final String m128542c(@NotNull List<Name> pathSegments) {
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        StringBuilder sb4 = new StringBuilder();
        for (Name name : pathSegments) {
            if (sb4.length() > 0) {
                sb4.append(TypeaheadConstants.DOT_VALUE);
            }
            sb4.append(m128541b(name));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: d */
    public static final String m128543d(@NotNull String lowerRendered, @NotNull String lowerPrefix, @NotNull String upperRendered, @NotNull String upperPrefix, @NotNull String foldedPrefix) {
        Intrinsics.checkNotNullParameter(lowerRendered, "lowerRendered");
        Intrinsics.checkNotNullParameter(lowerPrefix, "lowerPrefix");
        Intrinsics.checkNotNullParameter(upperRendered, "upperRendered");
        Intrinsics.checkNotNullParameter(upperPrefix, "upperPrefix");
        Intrinsics.checkNotNullParameter(foldedPrefix, "foldedPrefix");
        if (C41405k.m130413P(lowerRendered, lowerPrefix, false, 2, null) && C41405k.m130413P(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (Intrinsics.m123810e(strSubstring, strSubstring2)) {
                return str;
            }
            if (m128545f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final boolean m128544e(Name name) {
        String strM127888b = name.m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        if (KeywordStringsGenerated.f163247a.contains(strM127888b)) {
            return true;
        }
        for (int i14 = 0; i14 < strM127888b.length(); i14++) {
            char cCharAt = strM127888b.charAt(i14);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strM127888b.length() == 0 || !Character.isJavaIdentifierStart(strM127888b.codePointAt(0));
    }

    /* renamed from: f */
    public static final boolean m128545f(@NotNull String lower, @NotNull String upper) {
        Intrinsics.checkNotNullParameter(lower, "lower");
        Intrinsics.checkNotNullParameter(upper, "upper");
        if (Intrinsics.m123810e(lower, C41405k.m130407J(upper, "?", "", false, 4, null))) {
            return true;
        }
        if (C41405k.m130421z(upper, "?", false, 2, null)) {
            if (Intrinsics.m123810e(lower + '?', upper)) {
                return true;
            }
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append('(');
        sb4.append(lower);
        sb4.append(")?");
        return Intrinsics.m123810e(sb4.toString(), upper);
    }
}
