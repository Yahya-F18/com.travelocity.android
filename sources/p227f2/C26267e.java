package p227f2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import java.util.Locale;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p307i2.C33521l;
import p369k3.C38638g;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81408h;
import p724x1.InterfaceC81430s;
import p724x1.Placeholder;
import p724x1.PlatformParagraphStyle;
import p724x1.PlatformTextStyle;
import p724x1.SpanStyle;
import p724x1.TextStyle;

/* compiled from: AndroidParagraphIntrinsics.android.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a&\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aW\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m122960d2 = {"Li2/l;", "textDirection", "Le2/e;", "localeList", "", "d", "(ILe2/e;)I", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "", "Lx1/d$c;", "Lx1/e0;", "spanStyles", "Lx1/x;", "placeholders", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "Lx1/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lx1/v0;Ljava/util/List;Ljava/util/List;Ll2/d;Lc2/n$b;)Lx1/s;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/v0;)Z", "hasEmojiCompat", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f2.e */
/* loaded from: classes.dex */
public final class C26267e {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC81430s m77994a(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<SpanStyle>> list, @NotNull List<C81400d.Range<Placeholder>> list2, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar) {
        return new C26266d(str, textStyle, list, list2, bVar, interfaceC42755d);
    }

    /* renamed from: c */
    public static final boolean m77996c(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        return !(((platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : C81408h.m257595d(paragraphSyle.getEmojiSupportMatch())) == null ? false : C81408h.m257598g(r1.getValue(), C81408h.INSTANCE.m257604c()));
    }

    /* renamed from: d */
    public static final int m77997d(int i14, LocaleList localeList) {
        Locale platformLocale;
        C33521l.Companion companion = C33521l.INSTANCE;
        if (C33521l.m99551j(i14, companion.m99556b())) {
            return 2;
        }
        if (C33521l.m99551j(i14, companion.m99557c())) {
            return 3;
        }
        if (C33521l.m99551j(i14, companion.m99558d())) {
            return 0;
        }
        if (C33521l.m99551j(i14, companion.m99559e())) {
            return 1;
        }
        if (!(C33521l.m99551j(i14, companion.m99555a()) ? true : C33521l.m99551j(i14, companion.m99560f()))) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (localeList == null || (platformLocale = localeList.m70122k(0).getPlatformLocale()) == null) {
            platformLocale = Locale.getDefault();
        }
        int iM115556a = C38638g.m115556a(platformLocale);
        return (iM115556a == 0 || iM115556a != 1) ? 2 : 3;
    }
}
