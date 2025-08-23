package androidx.compose.p019ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.TextGeometricTransform;
import p396l2.C42773v;
import p396l2.C42775x;
import p724x1.SpanStyle;

/* compiled from: AndroidClipboardManager.android.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ\u0018\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u0010\u001bJ\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u0010\"J\u0018\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209ø\u0001\u0000¢\u0006\u0004\b;\u0010\u0010J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006B"}, m122960d2 = {"Landroidx/compose/ui/platform/j1;", "", "<init>", "()V", "", "q", "", "p", "()Ljava/lang/String;", "Lx1/e0;", "spanStyle", "i", "(Lx1/e0;)V", "Landroidx/compose/ui/graphics/Color;", "color", "m", "(J)V", "Ll2/v;", "textUnit", "j", "Lc2/d0;", "fontWeight", "e", "(Lc2/d0;)V", "Lc2/y;", "fontStyle", "o", "(I)V", "Lc2/z;", "fontSynthesis", "l", "Li2/a;", "baselineShift", "k", "(F)V", "Li2/o;", "textGeometricTransform", "g", "(Li2/o;)V", "Li2/k;", "textDecoration", PhoneLaunchActivity.TAG, "(Li2/k;)V", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "d", "(Landroidx/compose/ui/graphics/d2;)V", "", "byte", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(B)V", "", "int", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "float", "b", "Lkotlin/ULong;", "uLong", "n", "string", "h", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.j1 */
/* loaded from: classes.dex */
public final class C3483j1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Parcel parcel = Parcel.obtain();

    /* renamed from: a */
    public final void m15075a(byte b14) {
        this.parcel.writeByte(b14);
    }

    /* renamed from: b */
    public final void m15076b(float f14) {
        this.parcel.writeFloat(f14);
    }

    /* renamed from: c */
    public final void m15077c(int i14) {
        this.parcel.writeInt(i14);
    }

    /* renamed from: d */
    public final void m15078d(@NotNull Shadow shadow) {
        m15087m(shadow.getColor());
        m15076b(C21061g.m61896m(shadow.getOffset()));
        m15076b(C21061g.m61897n(shadow.getOffset()));
        m15076b(shadow.getBlurRadius());
    }

    /* renamed from: e */
    public final void m15079e(@NotNull FontWeight fontWeight) {
        m15077c(fontWeight.m31074s());
    }

    /* renamed from: f */
    public final void m15080f(@NotNull C33520k textDecoration) {
        m15077c(textDecoration.getMask());
    }

    /* renamed from: g */
    public final void m15081g(@NotNull TextGeometricTransform textGeometricTransform) {
        m15076b(textGeometricTransform.getScaleX());
        m15076b(textGeometricTransform.getSkewX());
    }

    /* renamed from: h */
    public final void m15082h(@NotNull String string) {
        this.parcel.writeString(string);
    }

    /* renamed from: i */
    public final void m15083i(@NotNull SpanStyle spanStyle) {
        long jM257561g = spanStyle.m257561g();
        Color.Companion companion = Color.INSTANCE;
        if (!Color.m13122p(jM257561g, companion.m13138h())) {
            m15075a((byte) 1);
            m15087m(spanStyle.m257561g());
        }
        long jM257565k = spanStyle.getFontSize();
        C42773v.Companion companion2 = C42773v.INSTANCE;
        if (!C42773v.m134863e(jM257565k, companion2.m134870a())) {
            m15075a((byte) 2);
            m15084j(spanStyle.getFontSize());
        }
        FontWeight fontWeightM257568n = spanStyle.getFontWeight();
        if (fontWeightM257568n != null) {
            m15075a((byte) 3);
            m15079e(fontWeightM257568n);
        }
        C7423y c7423yM257566l = spanStyle.getFontStyle();
        if (c7423yM257566l != null) {
            int value = c7423yM257566l.getValue();
            m15075a((byte) 4);
            m15089o(value);
        }
        C7424z c7424zM257567m = spanStyle.getFontSynthesis();
        if (c7424zM257567m != null) {
            int value2 = c7424zM257567m.getValue();
            m15075a((byte) 5);
            m15086l(value2);
        }
        String strM257564j = spanStyle.getFontFeatureSettings();
        if (strM257564j != null) {
            m15075a((byte) 6);
            m15082h(strM257564j);
        }
        if (!C42773v.m134863e(spanStyle.getLetterSpacing(), companion2.m134870a())) {
            m15075a((byte) 7);
            m15084j(spanStyle.getLetterSpacing());
        }
        C33510a c33510aM257559e = spanStyle.getBaselineShift();
        if (c33510aM257559e != null) {
            float multiplier = c33510aM257559e.getMultiplier();
            m15075a((byte) 8);
            m15085k(multiplier);
        }
        TextGeometricTransform textGeometricTransformM257575u = spanStyle.getTextGeometricTransform();
        if (textGeometricTransformM257575u != null) {
            m15075a((byte) 9);
            m15081g(textGeometricTransformM257575u);
        }
        if (!Color.m13122p(spanStyle.getBackground(), companion.m13138h())) {
            m15075a((byte) 10);
            m15087m(spanStyle.getBackground());
        }
        C33520k c33520kM257573s = spanStyle.getTextDecoration();
        if (c33520kM257573s != null) {
            m15075a((byte) 11);
            m15080f(c33520kM257573s);
        }
        Shadow c3164d2M257572r = spanStyle.getShadow();
        if (c3164d2M257572r != null) {
            m15075a((byte) 12);
            m15078d(c3164d2M257572r);
        }
    }

    /* renamed from: j */
    public final void m15084j(long textUnit) {
        long jM134865g = C42773v.m134865g(textUnit);
        C42775x.Companion companion = C42775x.INSTANCE;
        byte b14 = 0;
        if (!C42775x.m134886g(jM134865g, companion.m134892c())) {
            if (C42775x.m134886g(jM134865g, companion.m134891b())) {
                b14 = 1;
            } else if (C42775x.m134886g(jM134865g, companion.m134890a())) {
                b14 = 2;
            }
        }
        m15075a(b14);
        if (C42775x.m134886g(C42773v.m134865g(textUnit), companion.m134892c())) {
            return;
        }
        m15076b(C42773v.m134866h(textUnit));
    }

    /* renamed from: k */
    public final void m15085k(float baselineShift) {
        m15076b(baselineShift);
    }

    /* renamed from: l */
    public final void m15086l(int fontSynthesis) {
        C7424z.Companion companion = C7424z.INSTANCE;
        byte b14 = 0;
        if (!C7424z.m31202h(fontSynthesis, companion.m31209b())) {
            if (C7424z.m31202h(fontSynthesis, companion.m31208a())) {
                b14 = 1;
            } else if (C7424z.m31202h(fontSynthesis, companion.m31211d())) {
                b14 = 2;
            } else if (C7424z.m31202h(fontSynthesis, companion.m31210c())) {
                b14 = 3;
            }
        }
        m15075a(b14);
    }

    /* renamed from: m */
    public final void m15087m(long color) {
        m15088n(color);
    }

    /* renamed from: n */
    public final void m15088n(long uLong) {
        this.parcel.writeLong(uLong);
    }

    /* renamed from: o */
    public final void m15089o(int fontStyle) {
        C7423y.Companion companion = C7423y.INSTANCE;
        byte b14 = 0;
        if (!C7423y.m31189f(fontStyle, companion.m31194b()) && C7423y.m31189f(fontStyle, companion.m31193a())) {
            b14 = 1;
        }
        m15075a(b14);
    }

    @NotNull
    /* renamed from: p */
    public final String m15090p() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    /* renamed from: q */
    public final void m15091q() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }
}
