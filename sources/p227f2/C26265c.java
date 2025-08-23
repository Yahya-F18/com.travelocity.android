package p227f2;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.emoji2.text.C3948c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p258g2.C28727b;
import p258g2.C28728c;
import p307i2.C33520k;
import p307i2.LineHeightStyle;
import p307i2.TextIndent;
import p396l2.C42774w;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81408h;
import p724x1.Placeholder;
import p724x1.PlatformParagraphStyle;
import p724x1.PlatformTextStyle;
import p724x1.SpanStyle;
import p724x1.TextStyle;

/* compiled from: AndroidParagraphHelper.android.kt */
@Metadata(m122959d1 = {"\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u001c\u001a\u0087\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "", "contextFontSize", "Lx1/v0;", "contextTextStyle", "", "Lx1/d$c;", "Lx1/e0;", "spanStyles", "Lx1/x;", "placeholders", "Ll2/d;", "density", "Lkotlin/Function4;", "Lc2/n;", "Lc2/d0;", "Lc2/y;", "Lc2/z;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "useEmojiCompat", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;FLx1/v0;Ljava/util/List;Ljava/util/List;Ll2/d;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;", "b", "(Lx1/v0;)Z", "f2/c$a", "Lf2/c$a;", "NoopSpan", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f2.c */
/* loaded from: classes.dex */
public final class C26265c {

    /* renamed from: a */
    @NotNull
    public static final a f95270a = new a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.c] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r7v13, types: [android.text.Spannable] */
    @NotNull
    /* renamed from: a */
    public static final CharSequence m77980a(@NotNull String str, float f14, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<SpanStyle>> list, @NotNull List<C81400d.Range<Placeholder>> list2, @NotNull InterfaceC42755d interfaceC42755d, @NotNull Function4<? super AbstractC7402n, ? super FontWeight, ? super C7423y, ? super C7424z, ? extends Typeface> function4, boolean z14) {
        String str2;
        CharSequence charSequenceM17972u;
        float f15;
        InterfaceC42755d interfaceC42755d2;
        PlatformParagraphStyle paragraphSyle;
        if (z14 && C3948c.m17958k()) {
            PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
            C81408h c81408hM257595d = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : C81408h.m257595d(paragraphSyle.getEmojiSupportMatch());
            str2 = str;
            charSequenceM17972u = C3948c.m17954c().m17972u(str2, 0, str.length(), Integer.MAX_VALUE, c81408hM257595d == null ? 0 : C81408h.m257598g(c81408hM257595d.getValue(), C81408h.INSTANCE.m257602a()));
            Intrinsics.m123812g(charSequenceM17972u);
        } else {
            str2 = str;
            charSequenceM17972u = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && Intrinsics.m123810e(textStyle.m257801E(), TextIndent.INSTANCE.m99578a()) && C42774w.m134877g(textStyle.m257827s())) {
            return charSequenceM17972u;
        }
        SpannableString spannableString = charSequenceM17972u instanceof Spannable ? (Spannable) charSequenceM17972u : new SpannableString(charSequenceM17972u);
        if (Intrinsics.m123810e(textStyle.m257798B(), C33520k.INSTANCE.m99541d())) {
            C28728c.m85656u(spannableString, f95270a, 0, str2.length());
        }
        if (m77981b(textStyle) && textStyle.m257828t() == null) {
            C28728c.m85653r(spannableString, textStyle.m257827s(), f14, interfaceC42755d);
            f15 = f14;
            interfaceC42755d2 = interfaceC42755d;
        } else {
            LineHeightStyle lineHeightStyleM257828t = textStyle.m257828t();
            if (lineHeightStyleM257828t == null) {
                lineHeightStyleM257828t = LineHeightStyle.INSTANCE.m99499a();
            }
            f15 = f14;
            interfaceC42755d2 = interfaceC42755d;
            C28728c.m85652q(spannableString, textStyle.m257827s(), f15, interfaceC42755d2, lineHeightStyleM257828t);
        }
        C28728c.m85660y(spannableString, textStyle.m257801E(), f15, interfaceC42755d2);
        C28728c.m85658w(spannableString, textStyle, list, interfaceC42755d2, function4);
        C28727b.m85635d(spannableString, list2, interfaceC42755d2);
        return spannableString;
    }

    /* renamed from: b */
    public static final boolean m77981b(@NotNull TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        if (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) {
            return false;
        }
        return paragraphSyle.getIncludeFontPadding();
    }

    /* compiled from: AndroidParagraphHelper.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"f2/c$a", "Landroid/text/style/CharacterStyle;", "Landroid/text/TextPaint;", "p0", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f2.c$a */
    public static final class a extends CharacterStyle {
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint p04) {
        }
    }
}
