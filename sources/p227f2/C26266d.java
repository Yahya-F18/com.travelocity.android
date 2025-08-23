package p227f2;

import android.graphics.Typeface;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC7421w0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p258g2.C28729d;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.InterfaceC81430s;
import p724x1.Placeholder;
import p724x1.SpanStyle;
import p724x1.TextStyle;
import p761y1.C84540c0;

/* compiled from: AndroidParagraphIntrinsics.android.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010)\u001a\u0004\b*\u0010+R\u001a\u00101\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u00100R\u001a\u00105\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b.\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010;R\u001a\u0010A\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b7\u0010@R\u0014\u0010D\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010CR\u0014\u0010E\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010CR\u0014\u0010G\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010F¨\u0006H"}, m122960d2 = {"Lf2/d;", "Lx1/s;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "", "Lx1/d$c;", "Lx1/e0;", "spanStyles", "Lx1/x;", "placeholders", "Lc2/n$b;", "fontFamilyResolver", "Ll2/d;", "density", "<init>", "(Ljava/lang/String;Lx1/v0;Ljava/util/List;Ljava/util/List;Lc2/n$b;Ll2/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "b", "Lx1/v0;", "i", "()Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "getSpanStyles", "()Ljava/util/List;", "d", "getPlaceholders", "e", "Lc2/n$b;", "g", "()Lc2/n$b;", PhoneLaunchActivity.TAG, "Ll2/d;", "getDensity", "()Ll2/d;", "Lf2/i;", "Lf2/i;", "k", "()Lf2/i;", "textPaint", "", "h", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "charSequence", "Ly1/c0;", "Ly1/c0;", "()Ly1/c0;", "layoutIntrinsics", "Lf2/v;", "j", "Lf2/v;", "resolvedTypefaces", "", "Z", "emojiCompatProcessed", "", "l", "I", "()I", "textDirectionHeuristic", "", "()F", "maxIntrinsicWidth", "minIntrinsicWidth", "()Z", "hasStaleResolvedFonts", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f2.d */
/* loaded from: classes.dex */
public final class C26266d implements InterfaceC81430s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextStyle style;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<C81400d.Range<SpanStyle>> spanStyles;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<C81400d.Range<Placeholder>> placeholders;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC7402n.b fontFamilyResolver;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C26271i textPaint;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CharSequence charSequence;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C84540c0 layoutIntrinsics;

    /* renamed from: j, reason: from kotlin metadata */
    public C26284v resolvedTypefaces;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean emojiCompatProcessed;

    /* renamed from: l, reason: from kotlin metadata */
    public final int textDirectionHeuristic;

    /* compiled from: AndroidParagraphIntrinsics.android.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"Lc2/n;", "fontFamily", "Lc2/d0;", "fontWeight", "Lc2/y;", "fontStyle", "Lc2/z;", "fontSynthesis", "Landroid/graphics/Typeface;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/n;Lc2/d0;II)Landroid/graphics/Typeface;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: f2.d$a */
    public static final class a extends Lambda implements Function4<AbstractC7402n, FontWeight, C7423y, C7424z, Typeface> {
        public a() {
            super(4);
        }

        @NotNull
        /* renamed from: a */
        public final Typeface m77993a(AbstractC7402n abstractC7402n, @NotNull FontWeight fontWeight, int i14, int i15) {
            InterfaceC53426d3<Object> interfaceC53426d3Mo31129a = C26266d.this.getFontFamilyResolver().mo31129a(abstractC7402n, fontWeight, i14, i15);
            if (interfaceC53426d3Mo31129a instanceof InterfaceC7421w0.b) {
                Object value = interfaceC53426d3Mo31129a.getValue();
                Intrinsics.m123813h(value, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) value;
            }
            C26284v c26284v = new C26284v(interfaceC53426d3Mo31129a, C26266d.this.resolvedTypefaces);
            C26266d.this.resolvedTypefaces = c26284v;
            return c26284v.m78023a();
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Typeface invoke(AbstractC7402n abstractC7402n, FontWeight fontWeight, C7423y c7423y, C7424z c7424z) {
            return m77993a(abstractC7402n, fontWeight, c7423y.getValue(), c7424z.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List, java.util.List<x1.d$c<x1.e0>>] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    public C26266d(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<SpanStyle>> list, @NotNull List<C81400d.Range<Placeholder>> list2, @NotNull AbstractC7402n.b bVar, @NotNull InterfaceC42755d interfaceC42755d) {
        this.text = str;
        this.style = textStyle;
        this.spanStyles = list;
        this.placeholders = list2;
        this.fontFamilyResolver = bVar;
        this.density = interfaceC42755d;
        C26271i c26271i = new C26271i(1, interfaceC42755d.getDensity());
        this.textPaint = c26271i;
        this.emojiCompatProcessed = !C26267e.m77996c(textStyle) ? false : C26278p.f95300a.mo78017a().getValue().booleanValue();
        this.textDirectionHeuristic = C26267e.m77997d(textStyle.m257799C(), textStyle.m257829u());
        a aVar = new a();
        C28729d.m85666e(c26271i, textStyle.m257802F());
        SpanStyle spanStyleM85662a = C28729d.m85662a(c26271i, textStyle.getSpanStyle(), aVar, interfaceC42755d, !((Collection) list).isEmpty());
        if (spanStyleM85662a != null) {
            int size = list.size() + 1;
            list = new ArrayList<>(size);
            int i14 = 0;
            while (i14 < size) {
                list.add(i14 == 0 ? new C81400d.Range<>(spanStyleM85662a, 0, this.text.length()) : this.spanStyles.get(i14 - 1));
                i14++;
            }
        }
        CharSequence charSequenceM77980a = C26265c.m77980a(this.text, this.textPaint.getTextSize(), this.style, list, this.placeholders, this.density, aVar, this.emojiCompatProcessed);
        this.charSequence = charSequenceM77980a;
        this.layoutIntrinsics = new C84540c0(charSequenceM77980a, this.textPaint, this.textDirectionHeuristic);
    }

    @Override // p724x1.InterfaceC81430s
    /* renamed from: a */
    public boolean mo77984a() {
        C26284v c26284v = this.resolvedTypefaces;
        if (c26284v != null ? c26284v.m78024b() : false) {
            return true;
        }
        return !this.emojiCompatProcessed && C26267e.m77996c(this.style) && C26278p.f95300a.mo78017a().getValue().booleanValue();
    }

    @Override // p724x1.InterfaceC81430s
    /* renamed from: b */
    public float mo77985b() {
        return this.layoutIntrinsics.m266081c();
    }

    @Override // p724x1.InterfaceC81430s
    /* renamed from: d */
    public float mo77986d() {
        return this.layoutIntrinsics.m266080b();
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final CharSequence getCharSequence() {
        return this.charSequence;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final AbstractC7402n.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final C84540c0 getLayoutIntrinsics() {
        return this.layoutIntrinsics;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* renamed from: j, reason: from getter */
    public final int getTextDirectionHeuristic() {
        return this.textDirectionHeuristic;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final C26271i getTextPaint() {
        return this.textPaint;
    }
}
