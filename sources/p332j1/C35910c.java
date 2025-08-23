package p332j1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3158c0;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.C3203n1;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p034b3.C5935d;
import p034b3.C5942k;
import p306i1.AbstractC33474e;
import p306i1.C33471b;
import p306i1.C33476g;
import p306i1.C33479j;
import p396l2.C42759h;

/* compiled from: XmlVectorParser.android.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a$\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0016\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\b*\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a9\u0010$\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b$\u0010\u001e\u001a9\u0010%\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b%\u0010\u001e\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m122960d2 = {"", "id", "Landroidx/compose/ui/graphics/h2;", "defValue", "b", "(II)I", "Landroidx/compose/ui/graphics/i2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lorg/xmlpull/v1/XmlPullParser;", "", "d", "(Lorg/xmlpull/v1/XmlPullParser;)Z", "Lj1/a;", "Landroid/content/res/Resources;", "res", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/res/Resources$Theme;", "theme", "Li1/b$a;", "builder", "nestedGroups", "g", "(Lj1/a;Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Li1/b$a;I)I", "j", "(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj1/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;)Li1/b$a;", "", "i", "(Lj1/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Li1/b$a;)V", "Lb3/d;", "complexColor", "Landroidx/compose/ui/graphics/b0;", "e", "(Lb3/d;)Landroidx/compose/ui/graphics/b0;", PhoneLaunchActivity.TAG, "h", "I", "FILL_TYPE_WINDING", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j1.c */
/* loaded from: classes.dex */
public final class C35910c {

    /* renamed from: a */
    public static final int f137579a = 0;

    @NotNull
    /* renamed from: a */
    public static final C33471b.a m107393a(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, Resources.Theme theme, @NotNull AttributeSet attributeSet) throws XmlPullParserException {
        long jM13138h;
        int iM13751z;
        ColorStateList colorStateListM107350e;
        C35909b c35909b = C35909b.f137553a;
        TypedArray typedArrayM107356k = androidVectorParser.m107356k(resources, theme, attributeSet, c35909b.m107363F());
        boolean zM107349d = androidVectorParser.m107349d(typedArrayM107356k, "autoMirrored", c35909b.m107367a(), false);
        float fM107352g = androidVectorParser.m107352g(typedArrayM107356k, "viewportWidth", c35909b.m107365H(), 0.0f);
        float fM107352g2 = androidVectorParser.m107352g(typedArrayM107356k, "viewportHeight", c35909b.m107364G(), 0.0f);
        if (fM107352g <= 0.0f) {
            throw new XmlPullParserException(typedArrayM107356k.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fM107352g2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM107356k.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float fM107346a = androidVectorParser.m107346a(typedArrayM107356k, c35909b.m107366I(), 0.0f);
        float fM107346a2 = androidVectorParser.m107346a(typedArrayM107356k, c35909b.m107380n(), 0.0f);
        if (typedArrayM107356k.hasValue(c35909b.m107361D())) {
            TypedValue typedValue = new TypedValue();
            typedArrayM107356k.getValue(c35909b.m107361D(), typedValue);
            jM13138h = (typedValue.type == 2 || (colorStateListM107350e = androidVectorParser.m107350e(typedArrayM107356k, theme, "tint", c35909b.m107361D())) == null) ? Color.INSTANCE.m13138h() : ColorKt.Color(colorStateListM107350e.getDefaultColor());
        } else {
            jM13138h = Color.INSTANCE.m13138h();
        }
        long j14 = jM13138h;
        int iM107348c = androidVectorParser.m107348c(typedArrayM107356k, c35909b.m107362E(), -1);
        if (iM107348c == -1) {
            iM13751z = C3237w.INSTANCE.m13751z();
        } else if (iM107348c == 3) {
            iM13751z = C3237w.INSTANCE.m13724B();
        } else if (iM107348c == 5) {
            iM13751z = C3237w.INSTANCE.m13751z();
        } else if (iM107348c != 9) {
            switch (iM107348c) {
                case 14:
                    iM13751z = C3237w.INSTANCE.m13742q();
                    break;
                case 15:
                    iM13751z = C3237w.INSTANCE.m13747v();
                    break;
                case 16:
                    iM13751z = C3237w.INSTANCE.m13745t();
                    break;
                default:
                    iM13751z = C3237w.INSTANCE.m13751z();
                    break;
            }
        } else {
            iM13751z = C3237w.INSTANCE.m13750y();
        }
        int i14 = iM13751z;
        float fM134762p = C42759h.m134762p(fM107346a / resources.getDisplayMetrics().density);
        float fM134762p2 = C42759h.m134762p(fM107346a2 / resources.getDisplayMetrics().density);
        typedArrayM107356k.recycle();
        return new C33471b.a(null, fM134762p, fM134762p2, fM107352g, fM107352g2, j14, i14, zM107349d, 1, null);
    }

    /* renamed from: b */
    public static final int m107394b(int i14, int i15) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? i15 : C3180h2.INSTANCE.m13361c() : C3180h2.INSTANCE.m13360b() : C3180h2.INSTANCE.m13359a();
    }

    /* renamed from: c */
    public static final int m107395c(int i14, int i15) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? i15 : C3184i2.INSTANCE.m13387a() : C3184i2.INSTANCE.m13389c() : C3184i2.INSTANCE.m13388b();
    }

    /* renamed from: d */
    public static final boolean m107396d(@NotNull XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 1 || (xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3);
    }

    /* renamed from: e */
    public static final AbstractC3154b0 m107397e(C5935d c5935d) {
        if (!c5935d.m26592l()) {
            return null;
        }
        Shader shaderM26587f = c5935d.m26587f();
        return shaderM26587f != null ? C3158c0.m13234a(shaderM26587f) : new SolidColor(ColorKt.Color(c5935d.m26586e()), null);
    }

    /* renamed from: f */
    public static final void m107398f(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, Resources.Theme theme, @NotNull AttributeSet attributeSet, @NotNull C33471b.a aVar) {
        C35909b c35909b = C35909b.f137553a;
        TypedArray typedArrayM107356k = androidVectorParser.m107356k(resources, theme, attributeSet, c35909b.m107368b());
        String strM107354i = androidVectorParser.m107354i(typedArrayM107356k, c35909b.m107369c());
        if (strM107354i == null) {
            strM107354i = "";
        }
        String str = strM107354i;
        String strM107354i2 = androidVectorParser.m107354i(typedArrayM107356k, c35909b.m107370d());
        List listM99343d = strM107354i2 == null ? C33479j.m99343d() : C33476g.m99322b(androidVectorParser.pathParser, strM107354i2, null, 2, null);
        typedArrayM107356k.recycle();
        C33471b.a.m99223b(aVar, str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, listM99343d, 254, null);
    }

    /* renamed from: g */
    public static final int m107399g(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, @NotNull AttributeSet attributeSet, Resources.Theme theme, @NotNull C33471b.a aVar, int i14) throws XmlPullParserException, IllegalArgumentException {
        int eventType = androidVectorParser.getXmlParser().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !Intrinsics.m123810e("group", androidVectorParser.getXmlParser().getName())) {
                return i14;
            }
            int i15 = i14 + 1;
            for (int i16 = 0; i16 < i15; i16++) {
                aVar.m99229g();
            }
            return 0;
        }
        String name = androidVectorParser.getXmlParser().getName();
        if (name == null) {
            return i14;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i14;
            }
            m107398f(androidVectorParser, resources, theme, attributeSet, aVar);
            return i14 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i14;
            }
            m107401i(androidVectorParser, resources, theme, attributeSet, aVar);
            return i14;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i14;
        }
        m107400h(androidVectorParser, resources, theme, attributeSet, aVar);
        return i14;
    }

    /* renamed from: h */
    public static final void m107400h(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, Resources.Theme theme, @NotNull AttributeSet attributeSet, @NotNull C33471b.a aVar) {
        C35909b c35909b = C35909b.f137553a;
        TypedArray typedArrayM107356k = androidVectorParser.m107356k(resources, theme, attributeSet, c35909b.m107371e());
        float fM107352g = androidVectorParser.m107352g(typedArrayM107356k, "rotation", c35909b.m107375i(), 0.0f);
        float fM107347b = androidVectorParser.m107347b(typedArrayM107356k, c35909b.m107373g(), 0.0f);
        float fM107347b2 = androidVectorParser.m107347b(typedArrayM107356k, c35909b.m107374h(), 0.0f);
        float fM107352g2 = androidVectorParser.m107352g(typedArrayM107356k, "scaleX", c35909b.m107376j(), 1.0f);
        float fM107352g3 = androidVectorParser.m107352g(typedArrayM107356k, "scaleY", c35909b.m107377k(), 1.0f);
        float fM107352g4 = androidVectorParser.m107352g(typedArrayM107356k, "translateX", c35909b.m107378l(), 0.0f);
        float fM107352g5 = androidVectorParser.m107352g(typedArrayM107356k, "translateY", c35909b.m107379m(), 0.0f);
        String strM107354i = androidVectorParser.m107354i(typedArrayM107356k, c35909b.m107372f());
        if (strM107354i == null) {
            strM107354i = "";
        }
        typedArrayM107356k.recycle();
        aVar.m99225a(strM107354i, fM107352g, fM107347b, fM107347b2, fM107352g2, fM107352g3, fM107352g4, fM107352g5, C33479j.m99343d());
    }

    /* renamed from: i */
    public static final void m107401i(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, Resources.Theme theme, @NotNull AttributeSet attributeSet, @NotNull C33471b.a aVar) throws IllegalArgumentException {
        C35909b c35909b = C35909b.f137553a;
        TypedArray typedArrayM107356k = androidVectorParser.m107356k(resources, theme, attributeSet, c35909b.m107381o());
        if (!C5942k.m26659p(androidVectorParser.getXmlParser(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String strM107354i = androidVectorParser.m107354i(typedArrayM107356k, c35909b.m107384r());
        if (strM107354i == null) {
            strM107354i = "";
        }
        String str = strM107354i;
        String strM107354i2 = androidVectorParser.m107354i(typedArrayM107356k, c35909b.m107385s());
        List<? extends AbstractC33474e> listM99343d = strM107354i2 == null ? C33479j.m99343d() : C33476g.m99322b(androidVectorParser.pathParser, strM107354i2, null, 2, null);
        C5935d c5935dM107351f = androidVectorParser.m107351f(typedArrayM107356k, theme, "fillColor", c35909b.m107383q(), 0);
        float fM107352g = androidVectorParser.m107352g(typedArrayM107356k, "fillAlpha", c35909b.m107382p(), 1.0f);
        int iM107394b = m107394b(androidVectorParser.m107353h(typedArrayM107356k, "strokeLineCap", c35909b.m107388v(), -1), C3180h2.INSTANCE.m13359a());
        int iM107395c = m107395c(androidVectorParser.m107353h(typedArrayM107356k, "strokeLineJoin", c35909b.m107389w(), -1), C3184i2.INSTANCE.m13387a());
        float fM107352g2 = androidVectorParser.m107352g(typedArrayM107356k, "strokeMiterLimit", c35909b.m107390x(), 1.0f);
        C5935d c5935dM107351f2 = androidVectorParser.m107351f(typedArrayM107356k, theme, "strokeColor", c35909b.m107387u(), 0);
        float fM107352g3 = androidVectorParser.m107352g(typedArrayM107356k, "strokeAlpha", c35909b.m107386t(), 1.0f);
        float fM107352g4 = androidVectorParser.m107352g(typedArrayM107356k, "strokeWidth", c35909b.m107391y(), 1.0f);
        float fM107352g5 = androidVectorParser.m107352g(typedArrayM107356k, "trimPathEnd", c35909b.m107392z(), 1.0f);
        float fM107352g6 = androidVectorParser.m107352g(typedArrayM107356k, "trimPathOffset", c35909b.m107359B(), 0.0f);
        float fM107352g7 = androidVectorParser.m107352g(typedArrayM107356k, "trimPathStart", c35909b.m107360C(), 0.0f);
        int iM107353h = androidVectorParser.m107353h(typedArrayM107356k, "fillType", c35909b.m107358A(), f137579a);
        typedArrayM107356k.recycle();
        aVar.m99226c(listM99343d, iM107353h == 0 ? C3203n1.INSTANCE.m13504b() : C3203n1.INSTANCE.m13503a(), str, m107397e(c5935dM107351f), fM107352g, m107397e(c5935dM107351f2), fM107352g3, fM107352g4, iM107394b, iM107395c, fM107352g2, fM107352g7, fM107352g5, fM107352g6);
    }

    @NotNull
    /* renamed from: j */
    public static final XmlPullParser m107402j(@NotNull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}
