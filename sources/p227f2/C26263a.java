package p227f2;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.C7388g;
import kotlin.C7391h0;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p258g2.C28728c;
import p258g2.C28730e;
import p307i2.C33520k;
import p396l2.InterfaceC42755d;
import p724x1.AbstractC81410i;
import p724x1.AbstractC81441x0;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p724x1.UrlAnnotation;

/* compiled from: AndroidAccessibilitySpannableString.android.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lx1/d;", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "Lf2/w;", "urlSpanCache", "Landroid/text/SpannableString;", "b", "(Lx1/d;Ll2/d;Lc2/n$b;Lf2/w;)Landroid/text/SpannableString;", "Lx1/e0;", "spanStyle", "", "start", "end", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/text/SpannableString;Lx1/e0;IILl2/d;Lc2/n$b;)V", "Lx1/d$c;", "Lx1/i;", "Lx1/i$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/d$c;)Lx1/d$c;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f2.a */
/* loaded from: classes.dex */
public final class C26263a {
    /* renamed from: a */
    public static final void m77975a(SpannableString spannableString, SpanStyle spanStyle, int i14, int i15, InterfaceC42755d interfaceC42755d, AbstractC7402n.b bVar) {
        C28728c.m85646k(spannableString, spanStyle.m257561g(), i14, i15);
        C28728c.m85650o(spannableString, spanStyle.getFontSize(), interfaceC42755d, i14, i15);
        if (spanStyle.getFontWeight() != null || spanStyle.getFontStyle() != null) {
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.m31078d();
            }
            C7423y fontStyle = spanStyle.getFontStyle();
            spannableString.setSpan(new StyleSpan(C7388g.m31089c(fontWeight, fontStyle != null ? fontStyle.getValue() : C7423y.INSTANCE.m31194b())), i14, i15, 33);
        }
        if (spanStyle.getFontFamily() != null) {
            if (spanStyle.getFontFamily() instanceof C7391h0) {
                spannableString.setSpan(new TypefaceSpan(((C7391h0) spanStyle.getFontFamily()).getName()), i14, i15, 33);
            } else {
                AbstractC7402n fontFamily = spanStyle.getFontFamily();
                C7424z fontSynthesis = spanStyle.getFontSynthesis();
                Object value = AbstractC7402n.b.m31128b(bVar, fontFamily, null, 0, fontSynthesis != null ? fontSynthesis.getValue() : C7424z.INSTANCE.m31208a(), 6, null).getValue();
                Intrinsics.m123813h(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(C26274l.f95294a.m78015a((Typeface) value), i14, i15, 33);
            }
        }
        if (spanStyle.getTextDecoration() != null) {
            C33520k textDecoration = spanStyle.getTextDecoration();
            C33520k.Companion companion = C33520k.INSTANCE;
            if (textDecoration.m99535d(companion.m99541d())) {
                spannableString.setSpan(new UnderlineSpan(), i14, i15, 33);
            }
            if (spanStyle.getTextDecoration().m99535d(companion.m99539b())) {
                spannableString.setSpan(new StrikethroughSpan(), i14, i15, 33);
            }
        }
        if (spanStyle.getTextGeometricTransform() != null) {
            spannableString.setSpan(new ScaleXSpan(spanStyle.getTextGeometricTransform().getScaleX()), i14, i15, 33);
        }
        C28728c.m85654s(spannableString, spanStyle.getLocaleList(), i14, i15);
        C28728c.m85643h(spannableString, spanStyle.getBackground(), i14, i15);
    }

    @NotNull
    /* renamed from: b */
    public static final SpannableString m77976b(@NotNull C81400d c81400d, @NotNull InterfaceC42755d interfaceC42755d, @NotNull AbstractC7402n.b bVar, @NotNull C26285w c26285w) {
        SpannableString spannableString = new SpannableString(c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String());
        List<C81400d.Range<SpanStyle>> listM257430h = c81400d.m257430h();
        if (listM257430h != null) {
            int size = listM257430h.size();
            for (int i14 = 0; i14 < size; i14++) {
                C81400d.Range<SpanStyle> range = listM257430h.get(i14);
                m77975a(spannableString, SpanStyle.m257555b(range.m257462a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), range.getStart(), range.getEnd(), interfaceC42755d, bVar);
            }
        }
        List<C81400d.Range<AbstractC81441x0>> listM257434l = c81400d.m257434l(0, c81400d.length());
        int size2 = listM257434l.size();
        for (int i15 = 0; i15 < size2; i15++) {
            C81400d.Range<AbstractC81441x0> range2 = listM257434l.get(i15);
            spannableString.setSpan(C28730e.m85667a(range2.m257462a()), range2.getStart(), range2.getEnd(), 33);
        }
        List<C81400d.Range<UrlAnnotation>> listM257435m = c81400d.m257435m(0, c81400d.length());
        int size3 = listM257435m.size();
        for (int i16 = 0; i16 < size3; i16++) {
            C81400d.Range<UrlAnnotation> range3 = listM257435m.get(i16);
            spannableString.setSpan(c26285w.m78027c(range3.m257462a()), range3.getStart(), range3.getEnd(), 33);
        }
        List<C81400d.Range<AbstractC81410i>> listM257426d = c81400d.m257426d(0, c81400d.length());
        int size4 = listM257426d.size();
        for (int i17 = 0; i17 < size4; i17++) {
            C81400d.Range<AbstractC81410i> range4 = listM257426d.get(i17);
            if (range4.m257468h() != range4.m257466f()) {
                AbstractC81410i abstractC81410iM257467g = range4.m257467g();
                if ((abstractC81410iM257467g instanceof AbstractC81410i.b) && abstractC81410iM257467g.getLinkInteractionListener() == null) {
                    spannableString.setSpan(c26285w.m78026b(m77977c(range4)), range4.m257468h(), range4.m257466f(), 33);
                } else {
                    spannableString.setSpan(c26285w.m78025a(range4), range4.m257468h(), range4.m257466f(), 33);
                }
            }
        }
        return spannableString;
    }

    /* renamed from: c */
    public static final C81400d.Range<AbstractC81410i.b> m77977c(C81400d.Range<AbstractC81410i> range) {
        AbstractC81410i abstractC81410iM257467g = range.m257467g();
        Intrinsics.m123813h(abstractC81410iM257467g, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new C81400d.Range<>((AbstractC81410i.b) abstractC81410iM257467g, range.m257468h(), range.m257466f());
    }
}
