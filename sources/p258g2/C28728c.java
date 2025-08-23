package p258g2;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3156b2;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import ju3.C38171b;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import org.jetbrains.annotations.NotNull;
import p004a2.C0115a;
import p004a2.C0116b;
import p004a2.C0119e;
import p004a2.C0120f;
import p004a2.C0121g;
import p004a2.C0122h;
import p004a2.C0126l;
import p004a2.C0127m;
import p004a2.C0128n;
import p004a2.C0129o;
import p165d1.C21061g;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p276h2.C31238a;
import p276h2.C31239b;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.C42775x;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81402e;
import p724x1.SpanStyle;
import p724x1.TextStyle;

/* compiled from: SpannableExtensions.android.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a6\u0010\u0015\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a.\u0010\u0017\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a_\u0010+\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2\u0006\u0010\u000e\u001a\u00020\r2&\u0010*\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0$H\u0000¢\u0006\u0004\b+\u0010,\u001a)\u0010.\u001a\u00020\u0006*\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/\u001aW\u00100\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2&\u0010*\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0$H\u0002¢\u0006\u0004\b0\u00101\u001aM\u00105\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\"2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000603H\u0000¢\u0006\u0004\b5\u00106\u001a$\u00109\u001a\u0004\u0018\u0001082\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a-\u0010=\u001a\u00020\u0006*\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010>\u001a-\u0010A\u001a\u00020\u0006*\u00020\u00002\b\u0010@\u001a\u0004\u0018\u00010?2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bA\u0010B\u001a.\u0010E\u001a\u00020\u0006*\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a-\u0010I\u001a\u00020\u0006*\u00020\u00002\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bI\u0010J\u001a-\u0010M\u001a\u00020\u0006*\u00020\u00002\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bM\u0010N\u001a-\u0010Q\u001a\u00020\u0006*\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bQ\u0010R\u001a6\u0010T\u001a\u00020\u0006*\u00020\u00002\u0006\u0010S\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a-\u0010X\u001a\u00020\u0006*\u00020\u00002\b\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\bX\u0010Y\u001a.\u0010Z\u001a\u00020\u0006*\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\bZ\u0010F\u001a0\u0010]\u001a\u00020\u0006*\u00020\u00002\b\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b]\u0010^\u001a5\u0010b\u001a\u00020\u0006*\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010a\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\bb\u0010c\u001a\u0013\u0010d\u001a\u00020\u001b*\u00020\u001eH\u0002¢\u0006\u0004\bd\u0010e\u001a\u001d\u0010g\u001a\u00020\"*\u0004\u0018\u00010\"2\u0006\u0010f\u001a\u00020\"H\u0002¢\u0006\u0004\bg\u0010h\"\u0018\u0010k\u001a\u00020\u001b*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006l"}, m122960d2 = {"Landroid/text/Spannable;", "", "span", "", "start", "end", "", "u", "(Landroid/text/Spannable;Ljava/lang/Object;II)V", "Li2/q;", "textIndent", "", "contextFontSize", "Ll2/d;", "density", "y", "(Landroid/text/Spannable;Li2/q;FLl2/d;)V", "Ll2/v;", "lineHeight", "Li2/h;", "lineHeightStyle", "q", "(Landroid/text/Spannable;JFLl2/d;Li2/h;)V", "r", "(Landroid/text/Spannable;JFLl2/d;)V", "g", "(JFLl2/d;)F", "", "e", "(Ll2/d;)Z", "Lx1/v0;", "contextTextStyle", "", "Lx1/d$c;", "Lx1/e0;", "spanStyles", "Lkotlin/Function4;", "Lc2/n;", "Lc2/d0;", "Lc2/y;", "Lc2/z;", "Landroid/graphics/Typeface;", "resolveTypeface", "w", "(Landroid/text/Spannable;Lx1/v0;Ljava/util/List;Ll2/d;Lkotlin/jvm/functions/Function4;)V", "spanStyleRange", Defaults.ABLY_VERSION_PARAM, "(Landroid/text/Spannable;Lx1/d$c;Ll2/d;)V", "m", "(Landroid/text/Spannable;Lx1/v0;Ljava/util/List;Lkotlin/jvm/functions/Function4;)V", "contextFontSpanStyle", "Lkotlin/Function3;", "block", "b", "(Lx1/e0;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V", "letterSpacing", "Landroid/text/style/MetricAffectingSpan;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/d;)Landroid/text/style/MetricAffectingSpan;", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "t", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/d2;II)V", "Lf1/g;", "drawStyle", "l", "(Landroid/text/Spannable;Lf1/g;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "h", "(Landroid/text/Spannable;JII)V", "Le2/e;", "localeList", "s", "(Landroid/text/Spannable;Le2/e;II)V", "Li2/o;", "textGeometricTransform", "p", "(Landroid/text/Spannable;Li2/o;II)V", "", "fontFeatureSettings", "n", "(Landroid/text/Spannable;Ljava/lang/String;II)V", OTUXParamsKeys.OT_UX_FONT_SIZE, "o", "(Landroid/text/Spannable;JLl2/d;II)V", "Li2/k;", "textDecoration", "x", "(Landroid/text/Spannable;Li2/k;II)V", "k", "Li2/a;", "baselineShift", "i", "(Landroid/text/Spannable;Li2/a;II)V", "Landroidx/compose/ui/graphics/b0;", "brush", "alpha", "j", "(Landroid/text/Spannable;Landroidx/compose/ui/graphics/b0;FII)V", "d", "(Lx1/v0;)Z", "spanStyle", PhoneLaunchActivity.TAG, "(Lx1/e0;Lx1/e0;)Lx1/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/e0;)Z", "needsLetterSpacingSpan", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g2.c */
/* loaded from: classes.dex */
public final class C28728c {

    /* compiled from: SpannableExtensions.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lx1/e0;", "spanStyle", "", "start", "end", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/e0;II)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: g2.c$a */
    public static final class a extends Lambda implements Function3<SpanStyle, Integer, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Spannable f106629d;

        /* renamed from: e */
        public final /* synthetic */ Function4<AbstractC7402n, FontWeight, C7423y, C7424z, Typeface> f106630e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Spannable spannable, Function4<? super AbstractC7402n, ? super FontWeight, ? super C7423y, ? super C7424z, ? extends Typeface> function4) {
            super(3);
            this.f106629d = spannable;
            this.f106630e = function4;
        }

        /* renamed from: a */
        public final void m85661a(@NotNull SpanStyle spanStyle, int i14, int i15) {
            Spannable spannable = this.f106629d;
            Function4<AbstractC7402n, FontWeight, C7423y, C7424z, Typeface> function4 = this.f106630e;
            AbstractC7402n fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.INSTANCE.m31078d();
            }
            C7423y fontStyle = spanStyle.getFontStyle();
            C7423y c7423yM31186c = C7423y.m31186c(fontStyle != null ? fontStyle.getValue() : C7423y.INSTANCE.m31194b());
            C7424z fontSynthesis = spanStyle.getFontSynthesis();
            spannable.setSpan(new C0129o(function4.invoke(fontFamily, fontWeight, c7423yM31186c, C7424z.m31199e(fontSynthesis != null ? fontSynthesis.getValue() : C7424z.INSTANCE.m31208a()))), i14, i15, 33);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(SpanStyle spanStyle, Integer num, Integer num2) {
            m85661a(spanStyle, num.intValue(), num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final MetricAffectingSpan m85636a(long j14, InterfaceC42755d interfaceC42755d) {
        long jM134865g = C42773v.m134865g(j14);
        C42775x.Companion companion = C42775x.INSTANCE;
        if (C42775x.m134886g(jM134865g, companion.m134891b())) {
            return new C0120f(interfaceC42755d.mo6758X0(j14));
        }
        if (C42775x.m134886g(jM134865g, companion.m134890a())) {
            return new C0119e(C42773v.m134866h(j14));
        }
        return null;
    }

    /* renamed from: b */
    public static final void m85637b(SpanStyle spanStyle, @NotNull List<C81400d.Range<SpanStyle>> list, @NotNull Function3<? super SpanStyle, ? super Integer, ? super Integer, Unit> function3) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            function3.invoke(m85641f(spanStyle, list.get(0).m257467g()), Integer.valueOf(list.get(0).m257468h()), Integer.valueOf(list.get(0).m257466f()));
            return;
        }
        int size = list.size();
        int i14 = size * 2;
        Integer[] numArr = new Integer[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            numArr[i15] = 0;
        }
        int size2 = list.size();
        for (int i16 = 0; i16 < size2; i16++) {
            C81400d.Range<SpanStyle> range = list.get(i16);
            numArr[i16] = Integer.valueOf(range.m257468h());
            numArr[i16 + size] = Integer.valueOf(range.m257466f());
        }
        ArraysKt___ArraysJvmKt.m123142F(numArr);
        int iIntValue = ((Number) ArraysKt___ArraysKt.m123235V(numArr)).intValue();
        for (int i17 = 0; i17 < i14; i17++) {
            Integer num = numArr[i17];
            int iIntValue2 = num.intValue();
            if (iIntValue2 != iIntValue) {
                int size3 = list.size();
                SpanStyle spanStyleM85641f = spanStyle;
                for (int i18 = 0; i18 < size3; i18++) {
                    C81400d.Range<SpanStyle> range2 = list.get(i18);
                    if (range2.m257468h() != range2.m257466f() && C81402e.m257552n(iIntValue, iIntValue2, range2.m257468h(), range2.m257466f())) {
                        spanStyleM85641f = m85641f(spanStyleM85641f, range2.m257467g());
                    }
                }
                if (spanStyleM85641f != null) {
                    function3.invoke(spanStyleM85641f, Integer.valueOf(iIntValue), num);
                }
                iIntValue = iIntValue2;
            }
        }
    }

    /* renamed from: c */
    public static final boolean m85638c(SpanStyle spanStyle) {
        long jM134865g = C42773v.m134865g(spanStyle.getLetterSpacing());
        C42775x.Companion companion = C42775x.INSTANCE;
        return C42775x.m134886g(jM134865g, companion.m134891b()) || C42775x.m134886g(C42773v.m134865g(spanStyle.getLetterSpacing()), companion.m134890a());
    }

    /* renamed from: d */
    public static final boolean m85639d(TextStyle textStyle) {
        return C28729d.m85665d(textStyle.getSpanStyle()) || textStyle.m257822n() != null;
    }

    /* renamed from: e */
    public static final boolean m85640e(InterfaceC42755d interfaceC42755d) {
        return ((double) interfaceC42755d.getFontScale()) > 1.05d;
    }

    /* renamed from: f */
    public static final SpanStyle m85641f(SpanStyle spanStyle, SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.m257579y(spanStyle2);
    }

    /* renamed from: g */
    public static final float m85642g(long j14, float f14, InterfaceC42755d interfaceC42755d) {
        float fM134866h;
        long jM134865g = C42773v.m134865g(j14);
        C42775x.Companion companion = C42775x.INSTANCE;
        if (C42775x.m134886g(jM134865g, companion.m134891b())) {
            if (!m85640e(interfaceC42755d)) {
                return interfaceC42755d.mo6758X0(j14);
            }
            fM134866h = C42773v.m134866h(j14) / C42773v.m134866h(interfaceC42755d.mo6762q(f14));
        } else {
            if (!C42775x.m134886g(jM134865g, companion.m134890a())) {
                return Float.NaN;
            }
            fM134866h = C42773v.m134866h(j14);
        }
        return fM134866h * f14;
    }

    /* renamed from: h */
    public static final void m85643h(@NotNull Spannable spannable, long j14, int i14, int i15) {
        if (j14 != 16) {
            m85656u(spannable, new BackgroundColorSpan(ColorKt.m279789toArgb8_81llA(j14)), i14, i15);
        }
    }

    /* renamed from: i */
    public static final void m85644i(Spannable spannable, C33510a c33510a, int i14, int i15) {
        if (c33510a != null) {
            m85656u(spannable, new C0115a(c33510a.getMultiplier()), i14, i15);
        }
    }

    /* renamed from: j */
    public static final void m85645j(Spannable spannable, AbstractC3154b0 abstractC3154b0, float f14, int i14, int i15) {
        if (abstractC3154b0 != null) {
            if (abstractC3154b0 instanceof SolidColor) {
                m85646k(spannable, ((SolidColor) abstractC3154b0).getValue(), i14, i15);
            } else if (abstractC3154b0 instanceof AbstractC3156b2) {
                m85656u(spannable, new C31239b((AbstractC3156b2) abstractC3154b0, f14), i14, i15);
            }
        }
    }

    /* renamed from: k */
    public static final void m85646k(@NotNull Spannable spannable, long j14, int i14, int i15) {
        if (j14 != 16) {
            m85656u(spannable, new ForegroundColorSpan(ColorKt.m279789toArgb8_81llA(j14)), i14, i15);
        }
    }

    /* renamed from: l */
    public static final void m85647l(Spannable spannable, AbstractC26245g abstractC26245g, int i14, int i15) {
        if (abstractC26245g != null) {
            m85656u(spannable, new C31238a(abstractC26245g), i14, i15);
        }
    }

    /* renamed from: m */
    public static final void m85648m(Spannable spannable, TextStyle textStyle, List<C81400d.Range<SpanStyle>> list, Function4<? super AbstractC7402n, ? super FontWeight, ? super C7423y, ? super C7424z, ? extends Typeface> function4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<SpanStyle> range = list.get(i14);
            C81400d.Range<SpanStyle> range2 = range;
            if (C28729d.m85665d(range2.m257467g()) || range2.m257467g().getFontSynthesis() != null) {
                arrayList.add(range);
            }
        }
        m85637b(m85639d(textStyle) ? new SpanStyle(0L, 0L, textStyle.m257823o(), textStyle.m257821m(), textStyle.m257822n(), textStyle.m257818j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new a(spannable, function4));
    }

    /* renamed from: n */
    public static final void m85649n(Spannable spannable, String str, int i14, int i15) {
        if (str != null) {
            m85656u(spannable, new C0116b(str), i14, i15);
        }
    }

    /* renamed from: o */
    public static final void m85650o(@NotNull Spannable spannable, long j14, @NotNull InterfaceC42755d interfaceC42755d, int i14, int i15) {
        long jM134865g = C42773v.m134865g(j14);
        C42775x.Companion companion = C42775x.INSTANCE;
        if (C42775x.m134886g(jM134865g, companion.m134891b())) {
            m85656u(spannable, new AbsoluteSizeSpan(C38171b.m114355d(interfaceC42755d.mo6758X0(j14)), false), i14, i15);
        } else if (C42775x.m134886g(jM134865g, companion.m134890a())) {
            m85656u(spannable, new RelativeSizeSpan(C42773v.m134866h(j14)), i14, i15);
        }
    }

    /* renamed from: p */
    public static final void m85651p(Spannable spannable, TextGeometricTransform textGeometricTransform, int i14, int i15) {
        if (textGeometricTransform != null) {
            m85656u(spannable, new ScaleXSpan(textGeometricTransform.getScaleX()), i14, i15);
            m85656u(spannable, new C0127m(textGeometricTransform.getSkewX()), i14, i15);
        }
    }

    /* renamed from: q */
    public static final void m85652q(@NotNull Spannable spannable, long j14, float f14, @NotNull InterfaceC42755d interfaceC42755d, @NotNull LineHeightStyle lineHeightStyle) {
        float fM85642g = m85642g(j14, f14, interfaceC42755d);
        if (Float.isNaN(fM85642g)) {
            return;
        }
        m85656u(spannable, new C0122h(fM85642g, 0, (spannable.length() == 0 || C41407m.m130426E1(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), LineHeightStyle.c.m99505f(lineHeightStyle.getTrim()), LineHeightStyle.c.m99506g(lineHeightStyle.getTrim()), lineHeightStyle.getAlignment()), 0, spannable.length());
    }

    /* renamed from: r */
    public static final void m85653r(@NotNull Spannable spannable, long j14, float f14, @NotNull InterfaceC42755d interfaceC42755d) {
        float fM85642g = m85642g(j14, f14, interfaceC42755d);
        if (Float.isNaN(fM85642g)) {
            return;
        }
        m85656u(spannable, new C0121g(fM85642g), 0, spannable.length());
    }

    /* renamed from: s */
    public static final void m85654s(@NotNull Spannable spannable, LocaleList localeList, int i14, int i15) {
        if (localeList != null) {
            m85656u(spannable, C28726a.f106628a.m85630a(localeList), i14, i15);
        }
    }

    /* renamed from: t */
    public static final void m85655t(Spannable spannable, Shadow shadow, int i14, int i15) {
        if (shadow != null) {
            m85656u(spannable, new C0126l(ColorKt.m279789toArgb8_81llA(shadow.getColor()), C21061g.m61896m(shadow.getOffset()), C21061g.m61897n(shadow.getOffset()), C28729d.m85663b(shadow.getBlurRadius())), i14, i15);
        }
    }

    /* renamed from: u */
    public static final void m85656u(@NotNull Spannable spannable, @NotNull Object obj, int i14, int i15) {
        spannable.setSpan(obj, i14, i15, 33);
    }

    /* renamed from: v */
    public static final void m85657v(Spannable spannable, C81400d.Range<SpanStyle> range, InterfaceC42755d interfaceC42755d) {
        int iM257468h = range.m257468h();
        int iM257466f = range.m257466f();
        SpanStyle spanStyleM257467g = range.m257467g();
        m85644i(spannable, spanStyleM257467g.getBaselineShift(), iM257468h, iM257466f);
        m85646k(spannable, spanStyleM257467g.m257561g(), iM257468h, iM257466f);
        m85645j(spannable, spanStyleM257467g.m257560f(), spanStyleM257467g.m257557c(), iM257468h, iM257466f);
        m85659x(spannable, spanStyleM257467g.getTextDecoration(), iM257468h, iM257466f);
        m85650o(spannable, spanStyleM257467g.getFontSize(), interfaceC42755d, iM257468h, iM257466f);
        m85649n(spannable, spanStyleM257467g.getFontFeatureSettings(), iM257468h, iM257466f);
        m85651p(spannable, spanStyleM257467g.getTextGeometricTransform(), iM257468h, iM257466f);
        m85654s(spannable, spanStyleM257467g.getLocaleList(), iM257468h, iM257466f);
        m85643h(spannable, spanStyleM257467g.getBackground(), iM257468h, iM257466f);
        m85655t(spannable, spanStyleM257467g.getShadow(), iM257468h, iM257466f);
        m85647l(spannable, spanStyleM257467g.getDrawStyle(), iM257468h, iM257466f);
    }

    /* renamed from: w */
    public static final void m85658w(@NotNull Spannable spannable, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<SpanStyle>> list, @NotNull InterfaceC42755d interfaceC42755d, @NotNull Function4<? super AbstractC7402n, ? super FontWeight, ? super C7423y, ? super C7424z, ? extends Typeface> function4) {
        MetricAffectingSpan metricAffectingSpanM85636a;
        m85648m(spannable, textStyle, list, function4);
        int size = list.size();
        boolean z14 = false;
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<SpanStyle> range = list.get(i14);
            int iM257468h = range.m257468h();
            int iM257466f = range.m257466f();
            if (iM257468h >= 0 && iM257468h < spannable.length() && iM257466f > iM257468h && iM257466f <= spannable.length()) {
                m85657v(spannable, range, interfaceC42755d);
                if (m85638c(range.m257467g())) {
                    z14 = true;
                }
            }
        }
        if (z14) {
            int size2 = list.size();
            for (int i15 = 0; i15 < size2; i15++) {
                C81400d.Range<SpanStyle> range2 = list.get(i15);
                int iM257468h2 = range2.m257468h();
                int iM257466f2 = range2.m257466f();
                SpanStyle spanStyleM257467g = range2.m257467g();
                if (iM257468h2 >= 0 && iM257468h2 < spannable.length() && iM257466f2 > iM257468h2 && iM257466f2 <= spannable.length() && (metricAffectingSpanM85636a = m85636a(spanStyleM257467g.getLetterSpacing(), interfaceC42755d)) != null) {
                    m85656u(spannable, metricAffectingSpanM85636a, iM257468h2, iM257466f2);
                }
            }
        }
    }

    /* renamed from: x */
    public static final void m85659x(@NotNull Spannable spannable, C33520k c33520k, int i14, int i15) {
        if (c33520k != null) {
            C33520k.Companion companion = C33520k.INSTANCE;
            m85656u(spannable, new C0128n(c33520k.m99535d(companion.m99541d()), c33520k.m99535d(companion.m99539b())), i14, i15);
        }
    }

    /* renamed from: y */
    public static final void m85660y(@NotNull Spannable spannable, TextIndent textIndent, float f14, @NotNull InterfaceC42755d interfaceC42755d) {
        if (textIndent != null) {
            if ((C42773v.m134863e(textIndent.getFirstLine(), C42774w.m134876f(0)) && C42773v.m134863e(textIndent.getRestLine(), C42774w.m134876f(0))) || C42774w.m134877g(textIndent.getFirstLine()) || C42774w.m134877g(textIndent.getRestLine())) {
                return;
            }
            long jM134865g = C42773v.m134865g(textIndent.getFirstLine());
            C42775x.Companion companion = C42775x.INSTANCE;
            float fM134866h = 0.0f;
            float fMo6758X0 = C42775x.m134886g(jM134865g, companion.m134891b()) ? interfaceC42755d.mo6758X0(textIndent.getFirstLine()) : C42775x.m134886g(jM134865g, companion.m134890a()) ? C42773v.m134866h(textIndent.getFirstLine()) * f14 : 0.0f;
            long jM134865g2 = C42773v.m134865g(textIndent.getRestLine());
            if (C42775x.m134886g(jM134865g2, companion.m134891b())) {
                fM134866h = interfaceC42755d.mo6758X0(textIndent.getRestLine());
            } else if (C42775x.m134886g(jM134865g2, companion.m134890a())) {
                fM134866h = C42773v.m134866h(textIndent.getRestLine()) * f14;
            }
            m85656u(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fMo6758X0), (int) Math.ceil(fM134866h)), 0, spannable.length());
        }
    }
}
