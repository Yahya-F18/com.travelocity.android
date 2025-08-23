package ze0;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import com.caverock.androidsvg.SVGParseException;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.p482ws.RealWebSocket;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import ze0.C87144b;
import ze0.C87147e;
import ze0.C87149g;

/* compiled from: SVGParser.java */
/* renamed from: ze0.j */
/* loaded from: classes17.dex */
public class C87152j {

    /* renamed from: d */
    public int f360629d;

    /* renamed from: a */
    public C87149g f360626a = null;

    /* renamed from: b */
    public C87149g.j0 f360627b = null;

    /* renamed from: c */
    public boolean f360628c = false;

    /* renamed from: e */
    public boolean f360630e = false;

    /* renamed from: f */
    public h f360631f = null;

    /* renamed from: g */
    public StringBuilder f360632g = null;

    /* renamed from: h */
    public boolean f360633h = false;

    /* renamed from: i */
    public StringBuilder f360634i = null;

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f360635a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f360636b;

        static {
            int[] iArr = new int[g.values().length];
            f360636b = iArr;
            try {
                iArr[g.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f360636b[g.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f360636b[g.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f360636b[g.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f360636b[g.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f360636b[g.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f360636b[g.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f360636b[g.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f360636b[g.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f360636b[g.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f360636b[g.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f360636b[g.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f360636b[g.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f360636b[g.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f360636b[g.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f360636b[g.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f360636b[g.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f360636b[g.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f360636b[g.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f360636b[g.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f360636b[g.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f360636b[g.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f360636b[g.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f360636b[g.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f360636b[g.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f360636b[g.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f360636b[g.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f360636b[g.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f360636b[g.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f360636b[g.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f360636b[g.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f360636b[g.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f360636b[g.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f360636b[g.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f360636b[g.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f360636b[g.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f360636b[g.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f360636b[g.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f360636b[g.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f360636b[g.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f360636b[g.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f360636b[g.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f360636b[g.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f360636b[g.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f360636b[g.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f360636b[g.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f360636b[g.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f360636b[g.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f360636b[g.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f360636b[g.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f360636b[g.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f360636b[g.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f360636b[g.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f360636b[g.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f360636b[g.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f360636b[g.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f360636b[g.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f360636b[g.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f360636b[g.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f360636b[g.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f360636b[g.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f360636b[g.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f360636b[g.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f360636b[g.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f360636b[g.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f360636b[g.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f360636b[g.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f360636b[g.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f360636b[g.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f360636b[g.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f360636b[g.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f360636b[g.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f360636b[g.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f360636b[g.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f360636b[g.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f360636b[g.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f360636b[g.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f360636b[g.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f360636b[g.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f360636b[g.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f360636b[g.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f360636b[g.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f360636b[g.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f360636b[g.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f360636b[g.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f360636b[g.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f360636b[g.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f360636b[g.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f360636b[g.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[h.values().length];
            f360635a = iArr2;
            try {
                iArr2[h.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f360635a[h.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f360635a[h.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f360635a[h.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f360635a[h.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f360635a[h.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f360635a[h.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f360635a[h.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f360635a[h.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f360635a[h.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f360635a[h.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f360635a[h.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f360635a[h.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f360635a[h.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f360635a[h.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f360635a[h.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f360635a[h.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f360635a[h.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f360635a[h.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f360635a[h.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f360635a[h.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f360635a[h.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f360635a[h.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f360635a[h.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f360635a[h.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f360635a[h.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f360635a[h.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f360635a[h.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f360635a[h.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f360635a[h.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f360635a[h.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$b */
    public static class b {

        /* renamed from: a */
        public static final Map<String, C87147e.a> f360637a;

        static {
            HashMap map = new HashMap(10);
            f360637a = map;
            map.put(DevicePublicKeyStringDef.NONE, C87147e.a.none);
            map.put("xMinYMin", C87147e.a.xMinYMin);
            map.put("xMidYMin", C87147e.a.xMidYMin);
            map.put("xMaxYMin", C87147e.a.xMaxYMin);
            map.put("xMinYMid", C87147e.a.xMinYMid);
            map.put("xMidYMid", C87147e.a.xMidYMid);
            map.put("xMaxYMid", C87147e.a.xMaxYMid);
            map.put("xMinYMax", C87147e.a.xMinYMax);
            map.put("xMidYMax", C87147e.a.xMidYMax);
            map.put("xMaxYMax", C87147e.a.xMaxYMax);
        }

        /* renamed from: a */
        public static C87147e.a m273818a(String str) {
            return f360637a.get(str);
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$c */
    public static class c {

        /* renamed from: a */
        public static final Map<String, Integer> f360638a;

        static {
            HashMap map = new HashMap(47);
            f360638a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", Integer.valueOf(DefaultPolylineConfiguration.color));
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        /* renamed from: a */
        public static Integer m273819a(String str) {
            return f360638a.get(str);
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$d */
    public static class d {

        /* renamed from: a */
        public static final Map<String, C87149g.p> f360639a;

        static {
            HashMap map = new HashMap(9);
            f360639a = map;
            C87149g.d1 d1Var = C87149g.d1.pt;
            map.put("xx-small", new C87149g.p(0.694f, d1Var));
            map.put("x-small", new C87149g.p(0.833f, d1Var));
            map.put("small", new C87149g.p(10.0f, d1Var));
            map.put("medium", new C87149g.p(12.0f, d1Var));
            map.put("large", new C87149g.p(14.4f, d1Var));
            map.put("x-large", new C87149g.p(17.3f, d1Var));
            map.put("xx-large", new C87149g.p(20.7f, d1Var));
            C87149g.d1 d1Var2 = C87149g.d1.percent;
            map.put("smaller", new C87149g.p(83.33f, d1Var2));
            map.put("larger", new C87149g.p(120.0f, d1Var2));
        }

        /* renamed from: a */
        public static C87149g.p m273820a(String str) {
            return f360639a.get(str);
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$e */
    public static class e {

        /* renamed from: a */
        public static final Map<String, Integer> f360640a;

        static {
            HashMap map = new HashMap(13);
            f360640a = map;
            map.put("normal", 400);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put("100", 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", 400);
            map.put("500", Integer.valueOf(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY));
            map.put("600", 600);
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", 900);
        }

        /* renamed from: a */
        public static Integer m273821a(String str) {
            return f360640a.get(str);
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$f */
    public class f extends DefaultHandler2 {
        public f() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i14, int i15) throws SAXException {
            C87152j.this.m273791c1(new String(cArr, i14, i15));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
            C87152j.this.m273807o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException {
            C87152j.this.m273808p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) throws SAXException {
            C87152j.this.m273810r(str, C87152j.this.m273815x0(new i(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() throws SAXException {
            C87152j.this.m273782W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            C87152j.this.m273784X0(str, str2, str3, attributes);
        }

        public /* synthetic */ f(C87152j c87152j, a aVar) {
            this();
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$g */
    public enum g {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;


        /* renamed from: l1 */
        public static final Map<String, g> f360714l1 = new HashMap();

        static {
            for (g gVar : values()) {
                if (gVar == CLASS) {
                    f360714l1.put("class", gVar);
                } else if (gVar != UNSUPPORTED) {
                    f360714l1.put(gVar.name().replace('_', '-'), gVar);
                }
            }
        }

        /* renamed from: a */
        public static g m273822a(String str) {
            g gVar = f360714l1.get(str);
            return gVar != null ? gVar : UNSUPPORTED;
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$h */
    public enum h {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;


        /* renamed from: J */
        public static final Map<String, h> f360745J = new HashMap();

        static {
            for (h hVar : values()) {
                if (hVar == SWITCH) {
                    f360745J.put("switch", hVar);
                } else if (hVar != UNSUPPORTED) {
                    f360745J.put(hVar.name(), hVar);
                }
            }
        }

        /* renamed from: a */
        public static h m273823a(String str) {
            h hVar = f360745J.get(str);
            return hVar != null ? hVar : UNSUPPORTED;
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$i */
    public static class i {

        /* renamed from: a */
        public String f360770a;

        /* renamed from: c */
        public int f360772c;

        /* renamed from: b */
        public int f360771b = 0;

        /* renamed from: d */
        public C87146d f360773d = new C87146d();

        public i(String str) {
            this.f360772c = 0;
            String strTrim = str.trim();
            this.f360770a = strTrim;
            this.f360772c = strTrim.length();
        }

        /* renamed from: A */
        public void m273824A() {
            while (true) {
                int i14 = this.f360771b;
                if (i14 >= this.f360772c || !m273835k(this.f360770a.charAt(i14))) {
                    return;
                } else {
                    this.f360771b++;
                }
            }
        }

        /* renamed from: a */
        public int m273825a() {
            int i14 = this.f360771b;
            int i15 = this.f360772c;
            if (i14 == i15) {
                return -1;
            }
            int i16 = i14 + 1;
            this.f360771b = i16;
            if (i16 < i15) {
                return this.f360770a.charAt(i16);
            }
            return -1;
        }

        /* renamed from: b */
        public String m273826b() {
            int i14 = this.f360771b;
            while (!m273832h() && !m273835k(this.f360770a.charAt(this.f360771b))) {
                this.f360771b++;
            }
            String strSubstring = this.f360770a.substring(i14, this.f360771b);
            this.f360771b = i14;
            return strSubstring;
        }

        /* renamed from: c */
        public Boolean m273827c(Object obj) {
            if (obj == null) {
                return null;
            }
            m273850z();
            return m273837m();
        }

        /* renamed from: d */
        public float m273828d(float f14) {
            if (Float.isNaN(f14)) {
                return Float.NaN;
            }
            m273850z();
            return m273838n();
        }

        /* renamed from: e */
        public float m273829e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            m273850z();
            return m273838n();
        }

        /* renamed from: f */
        public boolean m273830f(char c14) {
            int i14 = this.f360771b;
            boolean z14 = i14 < this.f360772c && this.f360770a.charAt(i14) == c14;
            if (z14) {
                this.f360771b++;
            }
            return z14;
        }

        /* renamed from: g */
        public boolean m273831g(String str) {
            int length = str.length();
            int i14 = this.f360771b;
            boolean z14 = i14 <= this.f360772c - length && this.f360770a.substring(i14, i14 + length).equals(str);
            if (z14) {
                this.f360771b += length;
            }
            return z14;
        }

        /* renamed from: h */
        public boolean m273832h() {
            return this.f360771b == this.f360772c;
        }

        /* renamed from: i */
        public boolean m273833i() {
            int i14 = this.f360771b;
            if (i14 == this.f360772c) {
                return false;
            }
            char cCharAt = this.f360770a.charAt(i14);
            if (cCharAt < 'a' || cCharAt > 'z') {
                return cCharAt >= 'A' && cCharAt <= 'Z';
            }
            return true;
        }

        /* renamed from: j */
        public boolean m273834j(int i14) {
            return i14 == 10 || i14 == 13;
        }

        /* renamed from: k */
        public boolean m273835k(int i14) {
            return i14 == 32 || i14 == 10 || i14 == 13 || i14 == 9;
        }

        /* renamed from: l */
        public Integer m273836l() {
            int i14 = this.f360771b;
            if (i14 == this.f360772c) {
                return null;
            }
            String str = this.f360770a;
            this.f360771b = i14 + 1;
            return Integer.valueOf(str.charAt(i14));
        }

        /* renamed from: m */
        public Boolean m273837m() {
            int i14 = this.f360771b;
            if (i14 == this.f360772c) {
                return null;
            }
            char cCharAt = this.f360770a.charAt(i14);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f360771b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        /* renamed from: n */
        public float m273838n() {
            float fM273513b = this.f360773d.m273513b(this.f360770a, this.f360771b, this.f360772c);
            if (!Float.isNaN(fM273513b)) {
                this.f360771b = this.f360773d.m273512a();
            }
            return fM273513b;
        }

        /* renamed from: o */
        public String m273839o() {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            int iCharAt = this.f360770a.charAt(i14);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = m273825a();
            }
            int i15 = this.f360771b;
            while (m273835k(iCharAt)) {
                iCharAt = m273825a();
            }
            if (iCharAt == 40) {
                this.f360771b++;
                return this.f360770a.substring(i14, i15);
            }
            this.f360771b = i14;
            return null;
        }

        /* renamed from: p */
        public C87149g.p m273840p() {
            float fM273838n = m273838n();
            if (Float.isNaN(fM273838n)) {
                return null;
            }
            C87149g.d1 d1VarM273846v = m273846v();
            return d1VarM273846v == null ? new C87149g.p(fM273838n, C87149g.d1.px) : new C87149g.p(fM273838n, d1VarM273846v);
        }

        /* renamed from: q */
        public String m273841q() {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            char cCharAt = this.f360770a.charAt(i14);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iM273825a = m273825a();
            while (iM273825a != -1 && iM273825a != cCharAt) {
                iM273825a = m273825a();
            }
            if (iM273825a == -1) {
                this.f360771b = i14;
                return null;
            }
            int i15 = this.f360771b;
            this.f360771b = i15 + 1;
            return this.f360770a.substring(i14 + 1, i15);
        }

        /* renamed from: r */
        public String m273842r() {
            return m273844t(' ', false);
        }

        /* renamed from: s */
        public String m273843s(char c14) {
            return m273844t(c14, false);
        }

        /* renamed from: t */
        public String m273844t(char c14, boolean z14) {
            if (m273832h()) {
                return null;
            }
            char cCharAt = this.f360770a.charAt(this.f360771b);
            if ((!z14 && m273835k(cCharAt)) || cCharAt == c14) {
                return null;
            }
            int i14 = this.f360771b;
            int iM273825a = m273825a();
            while (iM273825a != -1 && iM273825a != c14 && (z14 || !m273835k(iM273825a))) {
                iM273825a = m273825a();
            }
            return this.f360770a.substring(i14, this.f360771b);
        }

        /* renamed from: u */
        public String m273845u(char c14) {
            return m273844t(c14, true);
        }

        /* renamed from: v */
        public C87149g.d1 m273846v() {
            if (m273832h()) {
                return null;
            }
            if (this.f360770a.charAt(this.f360771b) == '%') {
                this.f360771b++;
                return C87149g.d1.percent;
            }
            int i14 = this.f360771b;
            if (i14 > this.f360772c - 2) {
                return null;
            }
            try {
                C87149g.d1 d1VarValueOf = C87149g.d1.valueOf(this.f360770a.substring(i14, i14 + 2).toLowerCase(Locale.US));
                this.f360771b += 2;
                return d1VarValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: w */
        public String m273847w() {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            char cCharAt = this.f360770a.charAt(i14);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f360771b = i14;
                return null;
            }
            int iM273825a = m273825a();
            while (true) {
                if ((iM273825a < 65 || iM273825a > 90) && (iM273825a < 97 || iM273825a > 122)) {
                    break;
                }
                iM273825a = m273825a();
            }
            return this.f360770a.substring(i14, this.f360771b);
        }

        /* renamed from: x */
        public float m273848x() {
            m273850z();
            float fM273513b = this.f360773d.m273513b(this.f360770a, this.f360771b, this.f360772c);
            if (!Float.isNaN(fM273513b)) {
                this.f360771b = this.f360773d.m273512a();
            }
            return fM273513b;
        }

        /* renamed from: y */
        public String m273849y() {
            if (m273832h()) {
                return null;
            }
            int i14 = this.f360771b;
            this.f360771b = this.f360772c;
            return this.f360770a.substring(i14);
        }

        /* renamed from: z */
        public boolean m273850z() {
            m273824A();
            int i14 = this.f360771b;
            if (i14 == this.f360772c || this.f360770a.charAt(i14) != ',') {
                return false;
            }
            this.f360771b++;
            m273824A();
            return true;
        }
    }

    /* compiled from: SVGParser.java */
    /* renamed from: ze0.j$j */
    public class j implements Attributes {

        /* renamed from: a */
        public XmlPullParser f360774a;

        public j(XmlPullParser xmlPullParser) {
            this.f360774a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f360774a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i14) {
            return this.f360774a.getAttributeName(i14);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i14) {
            String attributeName = this.f360774a.getAttributeName(i14);
            if (this.f360774a.getAttributePrefix(i14) == null) {
                return attributeName;
            }
            return this.f360774a.getAttributePrefix(i14) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i14) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i14) {
            return this.f360774a.getAttributeNamespace(i14);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i14) {
            return this.f360774a.getAttributeValue(i14);
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }
    }

    /* renamed from: A0 */
    public static Set<String> m273703A0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.m273832h()) {
            hashSet.add(iVar.m273842r());
            iVar.m273824A();
        }
        return hashSet;
    }

    /* renamed from: B0 */
    public static C87149g.p[] m273704B0(String str) {
        C87149g.p pVarM273840p;
        i iVar = new i(str);
        iVar.m273824A();
        if (iVar.m273832h() || (pVarM273840p = iVar.m273840p()) == null || pVarM273840p.m273579h()) {
            return null;
        }
        float fM273573a = pVarM273840p.m273573a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVarM273840p);
        while (!iVar.m273832h()) {
            iVar.m273850z();
            C87149g.p pVarM273840p2 = iVar.m273840p();
            if (pVarM273840p2 == null || pVarM273840p2.m273579h()) {
                return null;
            }
            arrayList.add(pVarM273840p2);
            fM273573a += pVarM273840p2.m273573a();
        }
        if (fM273573a == 0.0f) {
            return null;
        }
        return (C87149g.p[]) arrayList.toArray(new C87149g.p[arrayList.size()]);
    }

    /* renamed from: C0 */
    public static C87149g.e0.c m273705C0(String str) {
        if ("butt".equals(str)) {
            return C87149g.e0.c.Butt;
        }
        if ("round".equals(str)) {
            return C87149g.e0.c.Round;
        }
        if ("square".equals(str)) {
            return C87149g.e0.c.Square;
        }
        return null;
    }

    /* renamed from: D0 */
    public static C87149g.e0.d m273706D0(String str) {
        if ("miter".equals(str)) {
            return C87149g.e0.d.Miter;
        }
        if ("round".equals(str)) {
            return C87149g.e0.d.Round;
        }
        if ("bevel".equals(str)) {
            return C87149g.e0.d.Bevel;
        }
        return null;
    }

    /* renamed from: E0 */
    public static void m273707E0(C87149g.l0 l0Var, String str) {
        i iVar = new i(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strM273843s = iVar.m273843s(':');
            iVar.m273824A();
            if (!iVar.m273830f(':')) {
                return;
            }
            iVar.m273824A();
            String strM273845u = iVar.m273845u(';');
            if (strM273845u == null) {
                return;
            }
            iVar.m273824A();
            if (iVar.m273832h() || iVar.m273830f(';')) {
                if (l0Var.f360506f == null) {
                    l0Var.f360506f = new C87149g.e0();
                }
                m273714S0(l0Var.f360506f, strM273843s, strM273845u);
                iVar.m273824A();
            }
        }
    }

    /* renamed from: F0 */
    public static Set<String> m273708F0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.m273832h()) {
            String strM273842r = iVar.m273842r();
            int iIndexOf = strM273842r.indexOf(45);
            if (iIndexOf != -1) {
                strM273842r = strM273842r.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strM273842r, "", "").getLanguage());
            iVar.m273824A();
        }
        return hashSet;
    }

    /* renamed from: G0 */
    public static C87149g.e0.f m273709G0(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return C87149g.e0.f.Middle;
            case "end":
                return C87149g.e0.f.End;
            case "start":
                return C87149g.e0.f.Start;
            default:
                return null;
        }
    }

    /* renamed from: H0 */
    public static C87149g.e0.g m273710H0(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return C87149g.e0.g.LineThrough;
            case "underline":
                return C87149g.e0.g.Underline;
            case "none":
                return C87149g.e0.g.None;
            case "blink":
                return C87149g.e0.g.Blink;
            case "overline":
                return C87149g.e0.g.Overline;
            default:
                return null;
        }
    }

    /* renamed from: I0 */
    public static C87149g.e0.h m273711I0(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return C87149g.e0.h.LTR;
        }
        if (str.equals("rtl")) {
            return C87149g.e0.h.RTL;
        }
        return null;
    }

    /* renamed from: M0 */
    public static C87149g.e0.i m273712M0(String str) {
        str.getClass();
        if (str.equals(DevicePublicKeyStringDef.NONE)) {
            return C87149g.e0.i.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return C87149g.e0.i.NonScalingStroke;
        }
        return null;
    }

    /* renamed from: N0 */
    public static C87149g.b m273713N0(String str) throws SVGParseException {
        i iVar = new i(str);
        iVar.m273824A();
        float fM273838n = iVar.m273838n();
        iVar.m273850z();
        float fM273838n2 = iVar.m273838n();
        iVar.m273850z();
        float fM273838n3 = iVar.m273838n();
        iVar.m273850z();
        float fM273838n4 = iVar.m273838n();
        if (Float.isNaN(fM273838n) || Float.isNaN(fM273838n2) || Float.isNaN(fM273838n3) || Float.isNaN(fM273838n4)) {
            throw new SVGParseException("Invalid viewBox definition - should have four numbers");
        }
        if (fM273838n3 < 0.0f) {
            throw new SVGParseException("Invalid viewBox. width cannot be negative");
        }
        if (fM273838n4 >= 0.0f) {
            return new C87149g.b(fM273838n, fM273838n2, fM273838n3, fM273838n4);
        }
        throw new SVGParseException("Invalid viewBox. height cannot be negative");
    }

    /* renamed from: S0 */
    public static void m273714S0(C87149g.e0 e0Var, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (a.f360636b[g.m273822a(str).ordinal()]) {
                case 47:
                    C87149g.o0 o0VarM273743t0 = m273743t0(str2);
                    e0Var.f360406e = o0VarM273743t0;
                    if (o0VarM273743t0 != null) {
                        e0Var.f360405d |= 1;
                        break;
                    }
                    break;
                case 48:
                    C87149g.e0.a aVarM273724e0 = m273724e0(str2);
                    e0Var.f360407f = aVarM273724e0;
                    if (aVarM273724e0 != null) {
                        e0Var.f360405d |= 2;
                        break;
                    }
                    break;
                case 49:
                    Float fM273739r0 = m273739r0(str2);
                    e0Var.f360408g = fM273739r0;
                    if (fM273739r0 != null) {
                        e0Var.f360405d |= 4;
                        break;
                    }
                    break;
                case 50:
                    C87149g.o0 o0VarM273743t02 = m273743t0(str2);
                    e0Var.f360409h = o0VarM273743t02;
                    if (o0VarM273743t02 != null) {
                        e0Var.f360405d |= 8;
                        break;
                    }
                    break;
                case 51:
                    Float fM273739r02 = m273739r0(str2);
                    e0Var.f360410i = fM273739r02;
                    if (fM273739r02 != null) {
                        e0Var.f360405d |= 16;
                        break;
                    }
                    break;
                case 52:
                    e0Var.f360411j = m273736o0(str2);
                    e0Var.f360405d |= 32;
                    break;
                case 53:
                    C87149g.e0.c cVarM273705C0 = m273705C0(str2);
                    e0Var.f360412k = cVarM273705C0;
                    if (cVarM273705C0 != null) {
                        e0Var.f360405d |= 64;
                        break;
                    }
                    break;
                case 54:
                    C87149g.e0.d dVarM273706D0 = m273706D0(str2);
                    e0Var.f360413l = dVarM273706D0;
                    if (dVarM273706D0 != null) {
                        e0Var.f360405d |= 128;
                        break;
                    }
                    break;
                case 55:
                    e0Var.f360414m = Float.valueOf(m273726f0(str2));
                    e0Var.f360405d |= 256;
                    break;
                case 56:
                    if (!DevicePublicKeyStringDef.NONE.equals(str2)) {
                        C87149g.p[] pVarArrM273704B0 = m273704B0(str2);
                        e0Var.f360415n = pVarArrM273704B0;
                        if (pVarArrM273704B0 != null) {
                            e0Var.f360405d |= 512;
                            break;
                        }
                    } else {
                        e0Var.f360415n = null;
                        e0Var.f360405d |= 512;
                        break;
                    }
                    break;
                case 57:
                    e0Var.f360416o = m273736o0(str2);
                    e0Var.f360405d |= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
                    break;
                case 58:
                    e0Var.f360417p = m273739r0(str2);
                    e0Var.f360405d |= 2048;
                    break;
                case 59:
                    e0Var.f360418q = m273718b0(str2);
                    e0Var.f360405d |= 4096;
                    break;
                case 60:
                    m273729h0(e0Var, str2);
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    List<String> listM273730i0 = m273730i0(str2);
                    e0Var.f360419r = listM273730i0;
                    if (listM273730i0 != null) {
                        e0Var.f360405d |= 8192;
                        break;
                    }
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    C87149g.p pVarM273732j0 = m273732j0(str2);
                    e0Var.f360420s = pVarM273732j0;
                    if (pVarM273732j0 != null) {
                        e0Var.f360405d |= Http2Stream.EMIT_BUFFER_SIZE;
                        break;
                    }
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    Integer numM273734l0 = m273734l0(str2);
                    e0Var.f360421t = numM273734l0;
                    if (numM273734l0 != null) {
                        e0Var.f360405d |= 32768;
                        break;
                    }
                    break;
                case 64:
                    C87149g.e0.b bVarM273733k0 = m273733k0(str2);
                    e0Var.f360422u = bVarM273733k0;
                    if (bVarM273733k0 != null) {
                        e0Var.f360405d |= 65536;
                        break;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    C87149g.e0.g gVarM273710H0 = m273710H0(str2);
                    e0Var.f360423v = gVarM273710H0;
                    if (gVarM273710H0 != null) {
                        e0Var.f360405d |= 131072;
                        break;
                    }
                    break;
                case 66:
                    C87149g.e0.h hVarM273711I0 = m273711I0(str2);
                    e0Var.f360424w = hVarM273711I0;
                    if (hVarM273711I0 != null) {
                        e0Var.f360405d |= 68719476736L;
                        break;
                    }
                    break;
                case 67:
                    C87149g.e0.f fVarM273709G0 = m273709G0(str2);
                    e0Var.f360425x = fVarM273709G0;
                    if (fVarM273709G0 != null) {
                        e0Var.f360405d |= 262144;
                        break;
                    }
                    break;
                case 68:
                    Boolean boolM273741s0 = m273741s0(str2);
                    e0Var.f360426y = boolM273741s0;
                    if (boolM273741s0 != null) {
                        e0Var.f360405d |= 524288;
                        break;
                    }
                    break;
                case 69:
                    String strM273735m0 = m273735m0(str2, str);
                    e0Var.f360389A = strM273735m0;
                    e0Var.f360390B = strM273735m0;
                    e0Var.f360391C = strM273735m0;
                    e0Var.f360405d |= 14680064;
                    break;
                case TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT /* 70 */:
                    e0Var.f360389A = m273735m0(str2, str);
                    e0Var.f360405d |= 2097152;
                    break;
                case 71:
                    e0Var.f360390B = m273735m0(str2, str);
                    e0Var.f360405d |= 4194304;
                    break;
                case 72:
                    e0Var.f360391C = m273735m0(str2, str);
                    e0Var.f360405d |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            e0Var.f360392D = Boolean.valueOf(!str2.equals(DevicePublicKeyStringDef.NONE));
                            e0Var.f360405d |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            e0Var.f360393E = Boolean.valueOf(str2.equals("visible"));
                            e0Var.f360405d |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals("currentColor")) {
                        e0Var.f360394F = C87149g.g.m273562a();
                    } else {
                        try {
                            e0Var.f360394F = m273718b0(str2);
                        } catch (SVGParseException e14) {
                            Log.w("SVGParser", e14.getMessage());
                            return;
                        }
                    }
                    e0Var.f360405d |= 67108864;
                    break;
                case 76:
                    e0Var.f360395G = m273739r0(str2);
                    e0Var.f360405d |= 134217728;
                    break;
                case 77:
                    C87149g.c cVarM273716a0 = m273716a0(str2);
                    e0Var.f360427z = cVarM273716a0;
                    if (cVarM273716a0 != null) {
                        e0Var.f360405d |= 1048576;
                        break;
                    }
                    break;
                case 78:
                    e0Var.f360396H = m273735m0(str2, str);
                    e0Var.f360405d |= 268435456;
                    break;
                case 79:
                    e0Var.f360397I = m273724e0(str2);
                    e0Var.f360405d |= 536870912;
                    break;
                case 80:
                    e0Var.f360398J = m273735m0(str2, str);
                    e0Var.f360405d |= 1073741824;
                    break;
                case 81:
                    if (str2.equals("currentColor")) {
                        e0Var.f360399K = C87149g.g.m273562a();
                    } else {
                        try {
                            e0Var.f360399K = m273718b0(str2);
                        } catch (SVGParseException e15) {
                            Log.w("SVGParser", e15.getMessage());
                            return;
                        }
                    }
                    e0Var.f360405d |= 2147483648L;
                    break;
                case 82:
                    e0Var.f360400L = m273739r0(str2);
                    e0Var.f360405d |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        e0Var.f360401M = C87149g.g.m273562a();
                    } else {
                        try {
                            e0Var.f360401M = m273718b0(str2);
                        } catch (SVGParseException e16) {
                            Log.w("SVGParser", e16.getMessage());
                            return;
                        }
                    }
                    e0Var.f360405d |= 8589934592L;
                    break;
                case 84:
                    e0Var.f360402N = m273739r0(str2);
                    e0Var.f360405d |= 17179869184L;
                    break;
                case 85:
                    C87149g.e0.i iVarM273712M0 = m273712M0(str2);
                    e0Var.f360403O = iVarM273712M0;
                    if (iVarM273712M0 != null) {
                        e0Var.f360405d |= 34359738368L;
                        break;
                    }
                    break;
                case 86:
                    C87149g.e0.e eVarM273747y0 = m273747y0(str2);
                    e0Var.f360404P = eVarM273747y0;
                    if (eVarM273747y0 != null) {
                        e0Var.f360405d |= 137438953472L;
                        break;
                    }
                    break;
            }
        } catch (SVGParseException unused) {
        }
    }

    /* renamed from: a0 */
    public static C87149g.c m273716a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        i iVar = new i(str.substring(5));
        iVar.m273824A();
        C87149g.p pVarM273738q0 = m273738q0(iVar);
        iVar.m273850z();
        C87149g.p pVarM273738q02 = m273738q0(iVar);
        iVar.m273850z();
        C87149g.p pVarM273738q03 = m273738q0(iVar);
        iVar.m273850z();
        C87149g.p pVarM273738q04 = m273738q0(iVar);
        iVar.m273824A();
        if (iVar.m273830f(')') || iVar.m273832h()) {
            return new C87149g.c(pVarM273738q0, pVarM273738q02, pVarM273738q03, pVarM273738q04);
        }
        return null;
    }

    /* renamed from: b0 */
    public static C87149g.f m273718b0(String str) throws SVGParseException {
        if (str.charAt(0) == '#') {
            C87145c c87145cM273508b = C87145c.m273508b(str, 1, str.length());
            if (c87145cM273508b == null) {
                throw new SVGParseException("Bad hex colour value: " + str);
            }
            int iM273510a = c87145cM273508b.m273510a();
            if (iM273510a == 4) {
                int iM273511d = c87145cM273508b.m273511d();
                int i14 = iM273511d & 3840;
                int i15 = iM273511d & 240;
                int i16 = iM273511d & 15;
                return new C87149g.f(i16 | (i14 << 8) | (-16777216) | (i14 << 12) | (i15 << 8) | (i15 << 4) | (i16 << 4));
            }
            if (iM273510a == 5) {
                int iM273511d2 = c87145cM273508b.m273511d();
                int i17 = 61440 & iM273511d2;
                int i18 = iM273511d2 & 3840;
                int i19 = iM273511d2 & 240;
                int i24 = iM273511d2 & 15;
                return new C87149g.f((i24 << 24) | (i24 << 28) | (i17 << 8) | (i17 << 4) | (i18 << 4) | i18 | i19 | (i19 >> 4));
            }
            if (iM273510a == 7) {
                return new C87149g.f(c87145cM273508b.m273511d() | DefaultPolylineConfiguration.color);
            }
            if (iM273510a == 9) {
                return new C87149g.f((c87145cM273508b.m273511d() >>> 8) | (c87145cM273508b.m273511d() << 24));
            }
            throw new SVGParseException("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return m273720c0(lowerCase);
            }
            i iVar = new i(str.substring(zStartsWith2 ? 5 : 4));
            iVar.m273824A();
            float fM273838n = iVar.m273838n();
            float fM273828d = iVar.m273828d(fM273838n);
            if (!Float.isNaN(fM273828d)) {
                iVar.m273830f('%');
            }
            float fM273828d2 = iVar.m273828d(fM273828d);
            if (!Float.isNaN(fM273828d2)) {
                iVar.m273830f('%');
            }
            if (!zStartsWith2) {
                iVar.m273824A();
                if (!Float.isNaN(fM273828d2) && iVar.m273830f(')')) {
                    return new C87149g.f(m273740s(fM273838n, fM273828d, fM273828d2) | DefaultPolylineConfiguration.color);
                }
                throw new SVGParseException("Bad hsl() colour value: " + str);
            }
            float fM273828d3 = iVar.m273828d(fM273828d2);
            iVar.m273824A();
            if (!Float.isNaN(fM273828d3) && iVar.m273830f(')')) {
                return new C87149g.f((m273731j(fM273828d3 * 256.0f) << 24) | m273740s(fM273838n, fM273828d, fM273828d2));
            }
            throw new SVGParseException("Bad hsla() colour value: " + str);
        }
        i iVar2 = new i(str.substring(zStartsWith ? 5 : 4));
        iVar2.m273824A();
        float fM273838n2 = iVar2.m273838n();
        if (!Float.isNaN(fM273838n2) && iVar2.m273830f('%')) {
            fM273838n2 = (fM273838n2 * 256.0f) / 100.0f;
        }
        float fM273828d4 = iVar2.m273828d(fM273838n2);
        if (!Float.isNaN(fM273828d4) && iVar2.m273830f('%')) {
            fM273828d4 = (fM273828d4 * 256.0f) / 100.0f;
        }
        float fM273828d5 = iVar2.m273828d(fM273828d4);
        if (!Float.isNaN(fM273828d5) && iVar2.m273830f('%')) {
            fM273828d5 = (fM273828d5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            iVar2.m273824A();
            if (!Float.isNaN(fM273828d5) && iVar2.m273830f(')')) {
                return new C87149g.f((m273731j(fM273838n2) << 16) | DefaultPolylineConfiguration.color | (m273731j(fM273828d4) << 8) | m273731j(fM273828d5));
            }
            throw new SVGParseException("Bad rgb() colour value: " + str);
        }
        float fM273828d6 = iVar2.m273828d(fM273828d5);
        iVar2.m273824A();
        if (!Float.isNaN(fM273828d6) && iVar2.m273830f(')')) {
            return new C87149g.f((m273731j(fM273828d6 * 256.0f) << 24) | (m273731j(fM273838n2) << 16) | (m273731j(fM273828d4) << 8) | m273731j(fM273828d5));
        }
        throw new SVGParseException("Bad rgba() colour value: " + str);
    }

    /* renamed from: c0 */
    public static C87149g.f m273720c0(String str) throws SVGParseException {
        Integer numM273819a = c.m273819a(str);
        if (numM273819a != null) {
            return new C87149g.f(numM273819a.intValue());
        }
        throw new SVGParseException("Invalid colour keyword: " + str);
    }

    /* renamed from: d0 */
    public static C87149g.o0 m273722d0(String str) {
        str.getClass();
        if (str.equals(DevicePublicKeyStringDef.NONE)) {
            return C87149g.f.f360469f;
        }
        if (str.equals("currentColor")) {
            return C87149g.g.m273562a();
        }
        try {
            return m273718b0(str);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* renamed from: e0 */
    public static C87149g.e0.a m273724e0(String str) {
        if ("nonzero".equals(str)) {
            return C87149g.e0.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return C87149g.e0.a.EvenOdd;
        }
        return null;
    }

    /* renamed from: f0 */
    public static float m273726f0(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return m273728g0(str, 0, length);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    /* renamed from: g0 */
    public static float m273728g0(String str, int i14, int i15) throws SVGParseException {
        float fM273513b = new C87146d().m273513b(str, i14, i15);
        if (!Float.isNaN(fM273513b)) {
            return fM273513b;
        }
        throw new SVGParseException("Invalid float value: " + str);
    }

    /* renamed from: h0 */
    public static void m273729h0(C87149g.e0 e0Var, String str) {
        String strM273843s;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            i iVar = new i(str);
            Integer numM273821a = null;
            C87149g.e0.b bVarM273733k0 = null;
            String str2 = null;
            while (true) {
                strM273843s = iVar.m273843s('/');
                iVar.m273824A();
                if (strM273843s != null) {
                    if (numM273821a != null && bVarM273733k0 != null) {
                        break;
                    }
                    if (!strM273843s.equals("normal") && (numM273821a != null || (numM273821a = e.m273821a(strM273843s)) == null)) {
                        if (bVarM273733k0 != null || (bVarM273733k0 = m273733k0(strM273843s)) == null) {
                            if (str2 != null || !strM273843s.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strM273843s;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            C87149g.p pVarM273732j0 = m273732j0(strM273843s);
            if (iVar.m273830f('/')) {
                iVar.m273824A();
                String strM273842r = iVar.m273842r();
                if (strM273842r != null) {
                    try {
                        m273736o0(strM273842r);
                    } catch (SVGParseException unused) {
                        return;
                    }
                }
                iVar.m273824A();
            }
            e0Var.f360419r = m273730i0(iVar.m273849y());
            e0Var.f360420s = pVarM273732j0;
            e0Var.f360421t = Integer.valueOf(numM273821a == null ? 400 : numM273821a.intValue());
            if (bVarM273733k0 == null) {
                bVarM273733k0 = C87149g.e0.b.Normal;
            }
            e0Var.f360422u = bVarM273733k0;
            e0Var.f360405d |= 122880;
        }
    }

    /* renamed from: i0 */
    public static List<String> m273730i0(String str) {
        i iVar = new i(str);
        ArrayList arrayList = null;
        do {
            String strM273841q = iVar.m273841q();
            if (strM273841q == null) {
                strM273841q = iVar.m273845u(',');
            }
            if (strM273841q == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strM273841q);
            iVar.m273850z();
        } while (!iVar.m273832h());
        return arrayList;
    }

    /* renamed from: j */
    public static int m273731j(float f14) {
        if (f14 < 0.0f) {
            return 0;
        }
        return f14 > 255.0f ? SuggestionResultType.REGION : Math.round(f14);
    }

    /* renamed from: j0 */
    public static C87149g.p m273732j0(String str) {
        try {
            C87149g.p pVarM273820a = d.m273820a(str);
            return pVarM273820a == null ? m273736o0(str) : pVarM273820a;
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* renamed from: k0 */
    public static C87149g.e0.b m273733k0(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return C87149g.e0.b.Oblique;
            case "italic":
                return C87149g.e0.b.Italic;
            case "normal":
                return C87149g.e0.b.Normal;
            default:
                return null;
        }
    }

    /* renamed from: l0 */
    public static Integer m273734l0(String str) {
        return e.m273821a(str);
    }

    /* renamed from: m0 */
    public static String m273735m0(String str, String str2) {
        if (!str.equals(DevicePublicKeyStringDef.NONE) && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    /* renamed from: o0 */
    public static C87149g.p m273736o0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length value (empty string)");
        }
        int length = str.length();
        C87149g.d1 d1VarValueOf = C87149g.d1.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            d1VarValueOf = C87149g.d1.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                d1VarValueOf = C87149g.d1.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new C87149g.p(m273728g0(str, 0, length), d1VarValueOf);
        } catch (NumberFormatException e14) {
            throw new SVGParseException("Invalid length value: " + str, e14);
        }
    }

    /* renamed from: p0 */
    public static List<C87149g.p> m273737p0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        i iVar = new i(str);
        iVar.m273824A();
        while (!iVar.m273832h()) {
            float fM273838n = iVar.m273838n();
            if (Float.isNaN(fM273838n)) {
                throw new SVGParseException("Invalid length list value: " + iVar.m273826b());
            }
            C87149g.d1 d1VarM273846v = iVar.m273846v();
            if (d1VarM273846v == null) {
                d1VarM273846v = C87149g.d1.px;
            }
            arrayList.add(new C87149g.p(fM273838n, d1VarM273846v));
            iVar.m273850z();
        }
        return arrayList;
    }

    /* renamed from: q0 */
    public static C87149g.p m273738q0(i iVar) {
        return iVar.m273831g("auto") ? new C87149g.p(0.0f) : iVar.m273840p();
    }

    /* renamed from: r0 */
    public static Float m273739r0(String str) {
        try {
            float fM273726f0 = m273726f0(str);
            float f14 = 0.0f;
            if (fM273726f0 < 0.0f) {
                fM273726f0 = f14;
            } else {
                f14 = 1.0f;
                if (fM273726f0 > 1.0f) {
                    fM273726f0 = f14;
                }
            }
            return Float.valueOf(fM273726f0);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    /* renamed from: s */
    public static int m273740s(float f14, float f15, float f16) {
        float f17 = f14 % 360.0f;
        if (f14 < 0.0f) {
            f17 += 360.0f;
        }
        float f18 = f17 / 60.0f;
        float f19 = f15 / 100.0f;
        float f24 = f16 / 100.0f;
        if (f19 < 0.0f) {
            f19 = 0.0f;
        } else if (f19 > 1.0f) {
            f19 = 1.0f;
        }
        float f25 = f24 >= 0.0f ? f24 > 1.0f ? 1.0f : f24 : 0.0f;
        float f26 = f25 <= 0.5f ? (f19 + 1.0f) * f25 : (f25 + f19) - (f19 * f25);
        float f27 = (f25 * 2.0f) - f26;
        return m273731j(m273742t(f27, f26, f18 - 2.0f) * 256.0f) | (m273731j(m273742t(f27, f26, f18 + 2.0f) * 256.0f) << 16) | (m273731j(m273742t(f27, f26, f18) * 256.0f) << 8);
    }

    /* renamed from: s0 */
    public static Boolean m273741s0(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    /* renamed from: t */
    public static float m273742t(float f14, float f15, float f16) {
        float f17;
        if (f16 < 0.0f) {
            f16 += 6.0f;
        }
        if (f16 >= 6.0f) {
            f16 -= 6.0f;
        }
        if (f16 < 1.0f) {
            f17 = (f15 - f14) * f16;
        } else {
            if (f16 < 3.0f) {
                return f15;
            }
            if (f16 >= 4.0f) {
                return f14;
            }
            f17 = (f15 - f14) * (4.0f - f16);
        }
        return f17 + f14;
    }

    /* renamed from: t0 */
    public static C87149g.o0 m273743t0(String str) {
        if (!str.startsWith("url(")) {
            return m273722d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new C87149g.u(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new C87149g.u(strTrim, strTrim2.length() > 0 ? m273722d0(strTrim2) : null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0293, code lost:
    
        android.util.Log.e("SVGParser", "Bad path coords for " + ((char) r11) + " path segment");
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0280 A[SYNTHETIC] */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ze0.C87149g.w m273744u0(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87152j.m273744u0(java.lang.String):ze0.g$w");
    }

    /* renamed from: v0 */
    public static C87147e m273745v0(String str) throws SVGParseException {
        C87147e.b bVar;
        i iVar = new i(str);
        iVar.m273824A();
        String strM273842r = iVar.m273842r();
        if ("defer".equals(strM273842r)) {
            iVar.m273824A();
            strM273842r = iVar.m273842r();
        }
        C87147e.a aVarM273818a = b.m273818a(strM273842r);
        iVar.m273824A();
        if (iVar.m273832h()) {
            bVar = null;
        } else {
            String strM273842r2 = iVar.m273842r();
            strM273842r2.getClass();
            if (strM273842r2.equals("meet")) {
                bVar = C87147e.b.meet;
            } else {
                if (!strM273842r2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: " + str);
                }
                bVar = C87147e.b.slice;
            }
        }
        return new C87147e(aVarM273818a, bVar);
    }

    /* renamed from: w0 */
    public static void m273746w0(C87149g.p0 p0Var, String str) throws SVGParseException {
        p0Var.f360523o = m273745v0(str);
    }

    /* renamed from: y0 */
    public static C87149g.e0.e m273747y0(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return C87149g.e0.e.optimizeQuality;
            case "auto":
                return C87149g.e0.e.auto;
            case "optimizeSpeed":
                return C87149g.e0.e.optimizeSpeed;
            default:
                return null;
        }
    }

    /* renamed from: z0 */
    public static Set<String> m273748z0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.m273832h()) {
            String strM273842r = iVar.m273842r();
            if (strM273842r.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strM273842r.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            iVar.m273824A();
        }
        return hashSet;
    }

    /* renamed from: A */
    public final void m273749A(C87149g.d dVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            switch (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()]) {
                case 12:
                    dVar.f360374o = m273736o0(strTrim);
                    break;
                case 13:
                    dVar.f360375p = m273736o0(strTrim);
                    break;
                case 14:
                    C87149g.p pVarM273736o0 = m273736o0(strTrim);
                    dVar.f360376q = pVarM273736o0;
                    if (pVarM273736o0.m273579h()) {
                        throw new SVGParseException("Invalid <circle> element. r cannot be negative");
                    }
                    break;
            }
        }
    }

    /* renamed from: B */
    public final void m273750B(C87149g.e eVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            if (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    eVar.f360388p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute clipPathUnits");
                    }
                    eVar.f360388p = Boolean.TRUE;
                }
            }
        }
    }

    /* renamed from: C */
    public final void m273751C(C87149g.g0 g0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            switch (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()]) {
                case 21:
                    g0Var.mo273568i(m273748z0(strTrim));
                    break;
                case 22:
                    g0Var.mo273570k(strTrim);
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    g0Var.mo273565e(m273708F0(strTrim));
                    break;
                case 24:
                    g0Var.mo273569j(m273703A0(strTrim));
                    break;
                case 25:
                    List<String> listM273730i0 = m273730i0(strTrim);
                    g0Var.mo273564b(listM273730i0 != null ? new HashSet(listM273730i0) : new HashSet(0));
                    break;
            }
        }
    }

    /* renamed from: D */
    public final void m273752D(C87149g.l0 l0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String qName = attributes.getQName(i14);
            if (qName.equals("id") || qName.equals("xml:id")) {
                l0Var.f360503c = attributes.getValue(i14).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i14).trim();
                if ("default".equals(strTrim)) {
                    l0Var.f360504d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        l0Var.f360504d = Boolean.TRUE;
                        return;
                    }
                    throw new SVGParseException("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    /* renamed from: E */
    public final void m273753E(C87149g.i iVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            switch (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()]) {
                case 10:
                    C87149g.p pVarM273736o0 = m273736o0(strTrim);
                    iVar.f360485q = pVarM273736o0;
                    if (pVarM273736o0.m273579h()) {
                        throw new SVGParseException("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                case 11:
                    C87149g.p pVarM273736o02 = m273736o0(strTrim);
                    iVar.f360486r = pVarM273736o02;
                    if (pVarM273736o02.m273579h()) {
                        throw new SVGParseException("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                case 12:
                    iVar.f360483o = m273736o0(strTrim);
                    break;
                case 13:
                    iVar.f360484p = m273736o0(strTrim);
                    break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        continue;
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m273754F(ze0.C87149g.j r5, org.xml.sax.Attributes r6) throws com.caverock.androidsvg.SVGParseException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L91
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = ze0.C87152j.a.f360636b
            java.lang.String r3 = r6.getLocalName(r0)
            ze0.j$g r3 = ze0.C87152j.g.m273822a(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 6
            if (r2 == r3) goto L73
            switch(r2) {
                case 32: goto L50;
                case 33: goto L49;
                case 34: goto L26;
                default: goto L25;
            }
        L25:
            goto L8d
        L26:
            ze0.g$k r2 = ze0.C87149g.k.valueOf(r1)     // Catch: java.lang.IllegalArgumentException -> L2d
            r5.f360495k = r2     // Catch: java.lang.IllegalArgumentException -> L2d
            goto L8d
        L2d:
            com.caverock.androidsvg.SVGParseException r4 = new com.caverock.androidsvg.SVGParseException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Invalid spreadMethod attribute. \""
            r5.append(r6)
            r5.append(r1)
            java.lang.String r6 = "\" is not a valid value."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L49:
            android.graphics.Matrix r1 = r4.m273759J0(r1)
            r5.f360494j = r1
            goto L8d
        L50:
            java.lang.String r2 = "objectBoundingBox"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L5d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.f360493i = r1
            goto L8d
        L5d:
            java.lang.String r2 = "userSpaceOnUse"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6b
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.f360493i = r1
            goto L8d
        L6b:
            com.caverock.androidsvg.SVGParseException r4 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r5 = "Invalid value for attribute gradientUnits"
            r4.<init>(r5)
            throw r4
        L73:
            java.lang.String r2 = ""
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L8b
            java.lang.String r2 = "http://www.w3.org/1999/xlink"
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L8d
        L8b:
            r5.f360496l = r1
        L8d:
            int r0 = r0 + 1
            goto L1
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87152j.m273754F(ze0.g$j, org.xml.sax.Attributes):void");
    }

    /* renamed from: G */
    public final void m273755G(C87149g.o oVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 1) {
                oVar.f360516q = m273736o0(strTrim);
            } else if (i15 == 2) {
                oVar.f360517r = m273736o0(strTrim);
            } else if (i15 == 3) {
                C87149g.p pVarM273736o0 = m273736o0(strTrim);
                oVar.f360518s = pVarM273736o0;
                if (pVarM273736o0.m273579h()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i15 == 4) {
                C87149g.p pVarM273736o02 = m273736o0(strTrim);
                oVar.f360519t = pVarM273736o02;
                if (pVarM273736o02.m273579h()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i15 != 6) {
                if (i15 == 7) {
                    m273746w0(oVar, strTrim);
                }
            } else if ("".equals(attributes.getURI(i14)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i14))) {
                oVar.f360515p = strTrim;
            }
        }
    }

    /* renamed from: H */
    public final void m273756H(C87149g.q qVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            switch (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()]) {
                case 15:
                    qVar.f360524o = m273736o0(strTrim);
                    break;
                case 16:
                    qVar.f360525p = m273736o0(strTrim);
                    break;
                case 17:
                    qVar.f360526q = m273736o0(strTrim);
                    break;
                case 18:
                    qVar.f360527r = m273736o0(strTrim);
                    break;
            }
        }
    }

    /* renamed from: I */
    public final void m273757I(C87149g.m0 m0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            switch (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()]) {
                case 15:
                    m0Var.f360509m = m273736o0(strTrim);
                    break;
                case 16:
                    m0Var.f360510n = m273736o0(strTrim);
                    break;
                case 17:
                    m0Var.f360511o = m273736o0(strTrim);
                    break;
                case 18:
                    m0Var.f360512p = m273736o0(strTrim);
                    break;
            }
        }
    }

    /* renamed from: J */
    public final void m273758J(C87149g.r rVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            switch (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()]) {
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    rVar.f360534r = m273736o0(strTrim);
                    break;
                case 27:
                    rVar.f360535s = m273736o0(strTrim);
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    C87149g.p pVarM273736o0 = m273736o0(strTrim);
                    rVar.f360536t = pVarM273736o0;
                    if (pVarM273736o0.m273579h()) {
                        throw new SVGParseException("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                case 29:
                    C87149g.p pVarM273736o02 = m273736o0(strTrim);
                    rVar.f360537u = pVarM273736o02;
                    if (pVarM273736o02.m273579h()) {
                        throw new SVGParseException("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new SVGParseException("Invalid value for attribute markerUnits");
                        }
                        rVar.f360533q = true;
                        break;
                    } else {
                        rVar.f360533q = false;
                        break;
                    }
                case 31:
                    if ("auto".equals(strTrim)) {
                        rVar.f360538v = Float.valueOf(Float.NaN);
                        break;
                    } else {
                        rVar.f360538v = Float.valueOf(m273726f0(strTrim));
                        break;
                    }
            }
        }
    }

    /* renamed from: J0 */
    public final Matrix m273759J0(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        i iVar = new i(str);
        iVar.m273824A();
        while (!iVar.m273832h()) {
            String strM273839o = iVar.m273839o();
            if (strM273839o == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: " + str);
            }
            switch (strM273839o) {
                case "matrix":
                    iVar.m273824A();
                    float fM273838n = iVar.m273838n();
                    iVar.m273850z();
                    float fM273838n2 = iVar.m273838n();
                    iVar.m273850z();
                    float fM273838n3 = iVar.m273838n();
                    iVar.m273850z();
                    float fM273838n4 = iVar.m273838n();
                    iVar.m273850z();
                    float fM273838n5 = iVar.m273838n();
                    iVar.m273850z();
                    float fM273838n6 = iVar.m273838n();
                    iVar.m273824A();
                    if (!Float.isNaN(fM273838n6) && iVar.m273830f(')')) {
                        Matrix matrix2 = new Matrix();
                        matrix2.setValues(new float[]{fM273838n, fM273838n3, fM273838n5, fM273838n2, fM273838n4, fM273838n6, 0.0f, 0.0f, 1.0f});
                        matrix.preConcat(matrix2);
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "rotate":
                    iVar.m273824A();
                    float fM273838n7 = iVar.m273838n();
                    float fM273848x = iVar.m273848x();
                    float fM273848x2 = iVar.m273848x();
                    iVar.m273824A();
                    if (Float.isNaN(fM273838n7) || !iVar.m273830f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fM273848x)) {
                        matrix.preRotate(fM273838n7);
                        break;
                    } else if (!Float.isNaN(fM273848x2)) {
                        matrix.preRotate(fM273838n7, fM273848x, fM273848x2);
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "scale":
                    iVar.m273824A();
                    float fM273838n8 = iVar.m273838n();
                    float fM273848x3 = iVar.m273848x();
                    iVar.m273824A();
                    if (!Float.isNaN(fM273838n8) && iVar.m273830f(')')) {
                        if (!Float.isNaN(fM273848x3)) {
                            matrix.preScale(fM273838n8, fM273848x3);
                            break;
                        } else {
                            matrix.preScale(fM273838n8, fM273838n8);
                            break;
                        }
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                case "skewX":
                    iVar.m273824A();
                    float fM273838n9 = iVar.m273838n();
                    iVar.m273824A();
                    if (!Float.isNaN(fM273838n9) && iVar.m273830f(')')) {
                        matrix.preSkew((float) Math.tan(Math.toRadians(fM273838n9)), 0.0f);
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "skewY":
                    iVar.m273824A();
                    float fM273838n10 = iVar.m273838n();
                    iVar.m273824A();
                    if (!Float.isNaN(fM273838n10) && iVar.m273830f(')')) {
                        matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fM273838n10)));
                        break;
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                case "translate":
                    iVar.m273824A();
                    float fM273838n11 = iVar.m273838n();
                    float fM273848x4 = iVar.m273848x();
                    iVar.m273824A();
                    if (!Float.isNaN(fM273838n11) && iVar.m273830f(')')) {
                        if (!Float.isNaN(fM273848x4)) {
                            matrix.preTranslate(fM273838n11, fM273848x4);
                            break;
                        } else {
                            matrix.preTranslate(fM273838n11, 0.0f);
                            break;
                        }
                    } else {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    break;
                default:
                    throw new SVGParseException("Invalid transform list fn: " + strM273839o + ")");
            }
            if (iVar.m273832h()) {
                return matrix;
            }
            iVar.m273850z();
        }
        return matrix;
    }

    /* renamed from: K */
    public final void m273760K(C87149g.s sVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 1) {
                sVar.f360542q = m273736o0(strTrim);
            } else if (i15 == 2) {
                sVar.f360543r = m273736o0(strTrim);
            } else if (i15 == 3) {
                C87149g.p pVarM273736o0 = m273736o0(strTrim);
                sVar.f360544s = pVarM273736o0;
                if (pVarM273736o0.m273579h()) {
                    throw new SVGParseException("Invalid <mask> element. width cannot be negative");
                }
            } else if (i15 == 4) {
                C87149g.p pVarM273736o02 = m273736o0(strTrim);
                sVar.f360545t = pVarM273736o02;
                if (pVarM273736o02.m273579h()) {
                    throw new SVGParseException("Invalid <mask> element. height cannot be negative");
                }
            } else if (i15 != 43) {
                if (i15 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    sVar.f360541p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute maskContentUnits");
                    }
                    sVar.f360541p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                sVar.f360540o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new SVGParseException("Invalid value for attribute maskUnits");
                }
                sVar.f360540o = Boolean.TRUE;
            }
        }
    }

    /* renamed from: K0 */
    public final void m273761K0(InputStream inputStream) throws ParserConfigurationException, SAXException, IOException {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            f fVar = new f(this, null);
            xMLReader.setContentHandler(fVar);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", fVar);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e14) {
            throw new SVGParseException("Stream error", e14);
        } catch (ParserConfigurationException e15) {
            throw new SVGParseException("XML parser problem", e15);
        } catch (SAXException e16) {
            throw new SVGParseException("SVG parse error", e16);
        }
    }

    /* renamed from: L */
    public final void m273762L(C87149g.v vVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 8) {
                vVar.f360550o = m273744u0(strTrim);
            } else if (i15 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(m273726f0(strTrim));
                vVar.f360551p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new SVGParseException("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    /* renamed from: L0 */
    public final void m273763L0(InputStream inputStream, boolean z14) throws XmlPullParserException, ParserConfigurationException, SAXException, IOException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                j jVar = new j(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        m273782W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        i iVar = new i(xmlPullParserNewPullParser.getText());
                        m273810r(iVar.m273842r(), m273815x0(iVar));
                    } else if (eventType == 10) {
                        if (z14 && this.f360626a.m273537m() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                m273761K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        m273784X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, jVar);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        m273808p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        m273793e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        m273791c1(xmlPullParserNewPullParser.getText());
                    }
                }
                m273807o();
            } catch (IOException e14) {
                throw new SVGParseException("Stream error", e14);
            }
        } catch (XmlPullParserException e15) {
            throw new SVGParseException("XML parser problem", e15);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d0, code lost:
    
        continue;
     */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m273764M(ze0.C87149g.y r6, org.xml.sax.Attributes r7) throws com.caverock.androidsvg.SVGParseException {
        /*
            r5 = this;
            r0 = 0
        L1:
            int r1 = r7.getLength()
            if (r0 >= r1) goto Ld4
            java.lang.String r1 = r7.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = ze0.C87152j.a.f360636b
            java.lang.String r3 = r7.getLocalName(r0)
            ze0.j$g r3 = ze0.C87152j.g.m273822a(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto Lca
            r3 = 2
            if (r2 == r3) goto Lc3
            r3 = 3
            if (r2 == r3) goto Lae
            r3 = 4
            if (r2 == r3) goto L99
            r3 = 6
            if (r2 == r3) goto L7e
            java.lang.String r3 = "userSpaceOnUse"
            java.lang.String r4 = "objectBoundingBox"
            switch(r2) {
                case 40: goto L60;
                case 41: goto L40;
                case 42: goto L38;
                default: goto L36;
            }
        L36:
            goto Ld0
        L38:
            android.graphics.Matrix r1 = r5.m273759J0(r1)
            r6.f360560s = r1
            goto Ld0
        L40:
            boolean r2 = r4.equals(r1)
            if (r2 == 0) goto L4c
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.f360559r = r1
            goto Ld0
        L4c:
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L58
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r6.f360559r = r1
            goto Ld0
        L58:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid value for attribute patternContentUnits"
            r5.<init>(r6)
            throw r5
        L60:
            boolean r2 = r4.equals(r1)
            if (r2 == 0) goto L6b
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r6.f360558q = r1
            goto Ld0
        L6b:
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L76
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r6.f360558q = r1
            goto Ld0
        L76:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid value for attribute patternUnits"
            r5.<init>(r6)
            throw r5
        L7e:
            java.lang.String r2 = ""
            java.lang.String r3 = r7.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L96
            java.lang.String r2 = "http://www.w3.org/1999/xlink"
            java.lang.String r3 = r7.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Ld0
        L96:
            r6.f360565x = r1
            goto Ld0
        L99:
            ze0.g$p r1 = m273736o0(r1)
            r6.f360564w = r1
            boolean r1 = r1.m273579h()
            if (r1 != 0) goto La6
            goto Ld0
        La6:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid <pattern> element. height cannot be negative"
            r5.<init>(r6)
            throw r5
        Lae:
            ze0.g$p r1 = m273736o0(r1)
            r6.f360563v = r1
            boolean r1 = r1.m273579h()
            if (r1 != 0) goto Lbb
            goto Ld0
        Lbb:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid <pattern> element. width cannot be negative"
            r5.<init>(r6)
            throw r5
        Lc3:
            ze0.g$p r1 = m273736o0(r1)
            r6.f360562u = r1
            goto Ld0
        Lca:
            ze0.g$p r1 = m273736o0(r1)
            r6.f360561t = r1
        Ld0:
            int r0 = r0 + 1
            goto L1
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87152j.m273764M(ze0.g$y, org.xml.sax.Attributes):void");
    }

    /* renamed from: N */
    public final void m273765N(C87149g.z zVar, Attributes attributes, String str) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            if (g.m273822a(attributes.getLocalName(i14)) == g.points) {
                i iVar = new i(attributes.getValue(i14));
                ArrayList arrayList = new ArrayList();
                iVar.m273824A();
                while (!iVar.m273832h()) {
                    float fM273838n = iVar.m273838n();
                    if (Float.isNaN(fM273838n)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    iVar.m273850z();
                    float fM273838n2 = iVar.m273838n();
                    if (Float.isNaN(fM273838n2)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    iVar.m273850z();
                    arrayList.add(Float.valueOf(fM273838n));
                    arrayList.add(Float.valueOf(fM273838n2));
                }
                zVar.f360566o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i15 = 0;
                while (it.hasNext()) {
                    zVar.f360566o[i15] = ((Float) it.next()).floatValue();
                    i15++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        continue;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m273766O(ze0.C87149g.q0 r4, org.xml.sax.Attributes r5) throws com.caverock.androidsvg.SVGParseException {
        /*
            r3 = this;
            r3 = 0
        L1:
            int r0 = r5.getLength()
            if (r3 >= r0) goto L5e
            java.lang.String r0 = r5.getValue(r3)
            java.lang.String r0 = r0.trim()
            int[] r1 = ze0.C87152j.a.f360636b
            java.lang.String r2 = r5.getLocalName(r3)
            ze0.j$g r2 = ze0.C87152j.g.m273822a(r2)
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 35
            if (r1 == r2) goto L55
            r2 = 36
            if (r1 == r2) goto L4e
            switch(r1) {
                case 12: goto L47;
                case 13: goto L40;
                case 14: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L5b
        L2b:
            ze0.g$p r0 = m273736o0(r0)
            r4.f360530o = r0
            boolean r0 = r0.m273579h()
            if (r0 != 0) goto L38
            goto L5b
        L38:
            com.caverock.androidsvg.SVGParseException r3 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r4 = "Invalid <radialGradient> element. r cannot be negative"
            r3.<init>(r4)
            throw r3
        L40:
            ze0.g$p r0 = m273736o0(r0)
            r4.f360529n = r0
            goto L5b
        L47:
            ze0.g$p r0 = m273736o0(r0)
            r4.f360528m = r0
            goto L5b
        L4e:
            ze0.g$p r0 = m273736o0(r0)
            r4.f360532q = r0
            goto L5b
        L55:
            ze0.g$p r0 = m273736o0(r0)
            r4.f360531p = r0
        L5b:
            int r3 = r3 + 1
            goto L1
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87152j.m273766O(ze0.g$q0, org.xml.sax.Attributes):void");
    }

    /* renamed from: O0 */
    public final void m273767O0(Attributes attributes) throws SVGParseException {
        m273803l("<path>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.v vVar = new C87149g.v();
        vVar.f360513a = this.f360626a;
        vVar.f360514b = this.f360627b;
        m273752D(vVar, attributes);
        m273774S(vVar, attributes);
        m273781W(vVar, attributes);
        m273751C(vVar, attributes);
        m273762L(vVar, attributes);
        this.f360627b.mo273558g(vVar);
    }

    /* renamed from: P */
    public final void m273768P(C87149g.b0 b0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 1) {
                b0Var.f360362o = m273736o0(strTrim);
            } else if (i15 == 2) {
                b0Var.f360363p = m273736o0(strTrim);
            } else if (i15 == 3) {
                C87149g.p pVarM273736o0 = m273736o0(strTrim);
                b0Var.f360364q = pVarM273736o0;
                if (pVarM273736o0.m273579h()) {
                    throw new SVGParseException("Invalid <rect> element. width cannot be negative");
                }
            } else if (i15 == 4) {
                C87149g.p pVarM273736o02 = m273736o0(strTrim);
                b0Var.f360365r = pVarM273736o02;
                if (pVarM273736o02.m273579h()) {
                    throw new SVGParseException("Invalid <rect> element. height cannot be negative");
                }
            } else if (i15 == 10) {
                C87149g.p pVarM273736o03 = m273736o0(strTrim);
                b0Var.f360366s = pVarM273736o03;
                if (pVarM273736o03.m273579h()) {
                    throw new SVGParseException("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i15 != 11) {
                continue;
            } else {
                C87149g.p pVarM273736o04 = m273736o0(strTrim);
                b0Var.f360367t = pVarM273736o04;
                if (pVarM273736o04.m273579h()) {
                    throw new SVGParseException("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    /* renamed from: P0 */
    public final void m273769P0(Attributes attributes) throws SVGParseException {
        m273803l("<pattern>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.y yVar = new C87149g.y();
        yVar.f360513a = this.f360626a;
        yVar.f360514b = this.f360627b;
        m273752D(yVar, attributes);
        m273774S(yVar, attributes);
        m273751C(yVar, attributes);
        m273785Y(yVar, attributes);
        m273764M(yVar, attributes);
        this.f360627b.mo273558g(yVar);
        this.f360627b = yVar;
    }

    /* renamed from: Q */
    public final void m273770Q(C87149g.f0 f0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 1) {
                f0Var.f360471q = m273736o0(strTrim);
            } else if (i15 == 2) {
                f0Var.f360472r = m273736o0(strTrim);
            } else if (i15 == 3) {
                C87149g.p pVarM273736o0 = m273736o0(strTrim);
                f0Var.f360473s = pVarM273736o0;
                if (pVarM273736o0.m273579h()) {
                    throw new SVGParseException("Invalid <svg> element. width cannot be negative");
                }
            } else if (i15 == 4) {
                C87149g.p pVarM273736o02 = m273736o0(strTrim);
                f0Var.f360474t = pVarM273736o02;
                if (pVarM273736o02.m273579h()) {
                    throw new SVGParseException("Invalid <svg> element. height cannot be negative");
                }
            } else if (i15 == 5) {
                f0Var.f360475u = strTrim;
            }
        }
    }

    /* renamed from: Q0 */
    public final void m273771Q0(Attributes attributes) throws SVGParseException {
        m273803l("<polygon>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.z a0Var = new C87149g.a0();
        a0Var.f360513a = this.f360626a;
        a0Var.f360514b = this.f360627b;
        m273752D(a0Var, attributes);
        m273774S(a0Var, attributes);
        m273781W(a0Var, attributes);
        m273751C(a0Var, attributes);
        m273765N(a0Var, attributes, "polygon");
        this.f360627b.mo273558g(a0Var);
    }

    /* renamed from: R */
    public final void m273772R(C87149g.d0 d0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            if (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()] == 37) {
                d0Var.f360377h = m273806n0(strTrim);
            }
        }
    }

    /* renamed from: R0 */
    public final void m273773R0(Attributes attributes) throws SVGParseException {
        m273803l("<polyline>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.z zVar = new C87149g.z();
        zVar.f360513a = this.f360626a;
        zVar.f360514b = this.f360627b;
        m273752D(zVar, attributes);
        m273774S(zVar, attributes);
        m273781W(zVar, attributes);
        m273751C(zVar, attributes);
        m273765N(zVar, attributes, "polyline");
        this.f360627b.mo273558g(zVar);
    }

    /* renamed from: S */
    public final void m273774S(C87149g.l0 l0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            if (strTrim.length() != 0) {
                int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
                if (i15 == 45) {
                    m273707E0(l0Var, strTrim);
                } else if (i15 != 46) {
                    if (l0Var.f360505e == null) {
                        l0Var.f360505e = new C87149g.e0();
                    }
                    m273714S0(l0Var.f360505e, attributes.getLocalName(i14), attributes.getValue(i14).trim());
                } else {
                    l0Var.f360507g = C87144b.m273462f(strTrim);
                }
            }
        }
    }

    /* renamed from: T */
    public final void m273775T(C87149g.u0 u0Var, Attributes attributes) {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            if (a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()] == 6 && ("".equals(attributes.getURI(i14)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i14)))) {
                u0Var.f360548o = strTrim;
            }
        }
    }

    /* renamed from: T0 */
    public final void m273776T0(Attributes attributes) throws SVGParseException {
        m273803l("<radialGradient>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.q0 q0Var = new C87149g.q0();
        q0Var.f360513a = this.f360626a;
        q0Var.f360514b = this.f360627b;
        m273752D(q0Var, attributes);
        m273774S(q0Var, attributes);
        m273754F(q0Var, attributes);
        m273766O(q0Var, attributes);
        this.f360627b.mo273558g(q0Var);
        this.f360627b = q0Var;
    }

    /* renamed from: U */
    public final void m273777U(C87149g.z0 z0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 != 6) {
                if (i15 == 39) {
                    z0Var.f360568p = m273736o0(strTrim);
                }
            } else if ("".equals(attributes.getURI(i14)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i14))) {
                z0Var.f360567o = strTrim;
            }
        }
    }

    /* renamed from: U0 */
    public final void m273778U0(Attributes attributes) throws SVGParseException {
        m273803l("<rect>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.b0 b0Var = new C87149g.b0();
        b0Var.f360513a = this.f360626a;
        b0Var.f360514b = this.f360627b;
        m273752D(b0Var, attributes);
        m273774S(b0Var, attributes);
        m273781W(b0Var, attributes);
        m273751C(b0Var, attributes);
        m273768P(b0Var, attributes);
        this.f360627b.mo273558g(b0Var);
    }

    /* renamed from: V */
    public final void m273779V(C87149g.a1 a1Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 1) {
                a1Var.f360354o = m273737p0(strTrim);
            } else if (i15 == 2) {
                a1Var.f360355p = m273737p0(strTrim);
            } else if (i15 == 19) {
                a1Var.f360356q = m273737p0(strTrim);
            } else if (i15 == 20) {
                a1Var.f360357r = m273737p0(strTrim);
            }
        }
    }

    /* renamed from: V0 */
    public final void m273780V0(Attributes attributes) throws SVGParseException {
        m273803l("<solidColor>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.c0 c0Var = new C87149g.c0();
        c0Var.f360513a = this.f360626a;
        c0Var.f360514b = this.f360627b;
        m273752D(c0Var, attributes);
        m273774S(c0Var, attributes);
        this.f360627b.mo273558g(c0Var);
        this.f360627b = c0Var;
    }

    /* renamed from: W */
    public final void m273781W(C87149g.n nVar, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            if (g.m273822a(attributes.getLocalName(i14)) == g.transform) {
                nVar.mo273572l(m273759J0(attributes.getValue(i14)));
            }
        }
    }

    /* renamed from: W0 */
    public final void m273782W0() {
        this.f360626a = new C87149g();
    }

    /* renamed from: X */
    public final void m273783X(C87149g.e1 e1Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 1) {
                e1Var.f360464q = m273736o0(strTrim);
            } else if (i15 == 2) {
                e1Var.f360465r = m273736o0(strTrim);
            } else if (i15 == 3) {
                C87149g.p pVarM273736o0 = m273736o0(strTrim);
                e1Var.f360466s = pVarM273736o0;
                if (pVarM273736o0.m273579h()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i15 == 4) {
                C87149g.p pVarM273736o02 = m273736o0(strTrim);
                e1Var.f360467t = pVarM273736o02;
                if (pVarM273736o02.m273579h()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i15 == 6 && ("".equals(attributes.getURI(i14)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i14)))) {
                e1Var.f360463p = strTrim;
            }
        }
    }

    /* renamed from: X0 */
    public final void m273784X0(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        if (this.f360628c) {
            this.f360629d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            h hVarM273823a = h.m273823a(str2);
            switch (a.f360635a[hVarM273823a.ordinal()]) {
                case 1:
                    m273789a1(attributes);
                    break;
                case 2:
                case 3:
                    m273809q(attributes);
                    break;
                case 4:
                    m273804m(attributes);
                    break;
                case 5:
                    m273799i1(attributes);
                    break;
                case 6:
                    m273767O0(attributes);
                    break;
                case 7:
                    m273778U0(attributes);
                    break;
                case 8:
                    m273798i(attributes);
                    break;
                case 9:
                    m273805n(attributes);
                    break;
                case 10:
                    m273812v(attributes);
                    break;
                case 11:
                    m273773R0(attributes);
                    break;
                case 12:
                    m273771Q0(attributes);
                    break;
                case 13:
                    m273792d1(attributes);
                    break;
                case 14:
                    m273797h1(attributes);
                    break;
                case 15:
                    m273795g1(attributes);
                    break;
                case 16:
                    m273802k1(attributes);
                    break;
                case 17:
                    m273790b1(attributes);
                    break;
                case 18:
                    m273814x(attributes);
                    break;
                case 19:
                    m273813w(attributes);
                    break;
                case 20:
                    m273776T0(attributes);
                    break;
                case 21:
                    m273786Y0(attributes);
                    break;
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                    this.f360630e = true;
                    this.f360631f = hVarM273823a;
                    break;
                case 24:
                    m273801k(attributes);
                    break;
                case 25:
                    m273794f1(attributes);
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    m273769P0(attributes);
                    break;
                case 27:
                    m273811u(attributes);
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    m273800j1(attributes);
                    break;
                case 29:
                    m273816y(attributes);
                    break;
                case 30:
                    m273788Z0(attributes);
                    break;
                case 31:
                    m273780V0(attributes);
                    break;
                default:
                    this.f360628c = true;
                    this.f360629d = 1;
                    break;
            }
        }
    }

    /* renamed from: Y */
    public final void m273785Y(C87149g.r0 r0Var, Attributes attributes) throws SVGParseException {
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 7) {
                m273746w0(r0Var, strTrim);
            } else if (i15 == 87) {
                r0Var.f360539p = m273713N0(strTrim);
            }
        }
    }

    /* renamed from: Y0 */
    public final void m273786Y0(Attributes attributes) throws SVGParseException {
        m273803l("<stop>", new Object[0]);
        C87149g.j0 j0Var = this.f360627b;
        if (j0Var == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof C87149g.j)) {
            throw new SVGParseException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        C87149g.d0 d0Var = new C87149g.d0();
        d0Var.f360513a = this.f360626a;
        d0Var.f360514b = this.f360627b;
        m273752D(d0Var, attributes);
        m273774S(d0Var, attributes);
        m273772R(d0Var, attributes);
        this.f360627b.mo273558g(d0Var);
        this.f360627b = d0Var;
    }

    /* renamed from: Z */
    public final void m273787Z(String str) {
        this.f360626a.m273527a(new C87144b(C87144b.f.screen, C87144b.u.Document).m273469d(str));
    }

    /* renamed from: Z0 */
    public final void m273788Z0(Attributes attributes) throws SVGParseException {
        m273803l("<style>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        String str = OTCCPAGeolocationConstants.ALL;
        boolean zEquals = true;
        for (int i14 = 0; i14 < attributes.getLength(); i14++) {
            String strTrim = attributes.getValue(i14).trim();
            int i15 = a.f360636b[g.m273822a(attributes.getLocalName(i14)).ordinal()];
            if (i15 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i15 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && C87144b.m273460b(str, C87144b.f.screen)) {
            this.f360633h = true;
        } else {
            this.f360628c = true;
            this.f360629d = 1;
        }
    }

    /* renamed from: a1 */
    public final void m273789a1(Attributes attributes) throws SVGParseException {
        m273803l("<svg>", new Object[0]);
        C87149g.f0 f0Var = new C87149g.f0();
        f0Var.f360513a = this.f360626a;
        f0Var.f360514b = this.f360627b;
        m273752D(f0Var, attributes);
        m273774S(f0Var, attributes);
        m273751C(f0Var, attributes);
        m273785Y(f0Var, attributes);
        m273770Q(f0Var, attributes);
        C87149g.j0 j0Var = this.f360627b;
        if (j0Var == null) {
            this.f360626a.m273550z(f0Var);
        } else {
            j0Var.mo273558g(f0Var);
        }
        this.f360627b = f0Var;
    }

    /* renamed from: b1 */
    public final void m273790b1(Attributes attributes) throws SVGParseException {
        m273803l("<symbol>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.r0 t0Var = new C87149g.t0();
        t0Var.f360513a = this.f360626a;
        t0Var.f360514b = this.f360627b;
        m273752D(t0Var, attributes);
        m273774S(t0Var, attributes);
        m273751C(t0Var, attributes);
        m273785Y(t0Var, attributes);
        this.f360627b.mo273558g(t0Var);
        this.f360627b = t0Var;
    }

    /* renamed from: c1 */
    public final void m273791c1(String str) throws SVGParseException {
        if (this.f360628c) {
            return;
        }
        if (this.f360630e) {
            if (this.f360632g == null) {
                this.f360632g = new StringBuilder(str.length());
            }
            this.f360632g.append(str);
        } else if (this.f360633h) {
            if (this.f360634i == null) {
                this.f360634i = new StringBuilder(str.length());
            }
            this.f360634i.append(str);
        } else if (this.f360627b instanceof C87149g.y0) {
            m273796h(str);
        }
    }

    /* renamed from: d1 */
    public final void m273792d1(Attributes attributes) throws SVGParseException {
        m273803l("<text>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.w0 w0Var = new C87149g.w0();
        w0Var.f360513a = this.f360626a;
        w0Var.f360514b = this.f360627b;
        m273752D(w0Var, attributes);
        m273774S(w0Var, attributes);
        m273781W(w0Var, attributes);
        m273751C(w0Var, attributes);
        m273779V(w0Var, attributes);
        this.f360627b.mo273558g(w0Var);
        this.f360627b = w0Var;
    }

    /* renamed from: e1 */
    public final void m273793e1(char[] cArr, int i14, int i15) throws SVGParseException {
        if (this.f360628c) {
            return;
        }
        if (this.f360630e) {
            if (this.f360632g == null) {
                this.f360632g = new StringBuilder(i15);
            }
            this.f360632g.append(cArr, i14, i15);
        } else if (this.f360633h) {
            if (this.f360634i == null) {
                this.f360634i = new StringBuilder(i15);
            }
            this.f360634i.append(cArr, i14, i15);
        } else if (this.f360627b instanceof C87149g.y0) {
            m273796h(new String(cArr, i14, i15));
        }
    }

    /* renamed from: f1 */
    public final void m273794f1(Attributes attributes) throws SVGParseException {
        m273803l("<textPath>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.z0 z0Var = new C87149g.z0();
        z0Var.f360513a = this.f360626a;
        z0Var.f360514b = this.f360627b;
        m273752D(z0Var, attributes);
        m273774S(z0Var, attributes);
        m273751C(z0Var, attributes);
        m273777U(z0Var, attributes);
        this.f360627b.mo273558g(z0Var);
        this.f360627b = z0Var;
        C87149g.j0 j0Var = z0Var.f360514b;
        if (j0Var instanceof C87149g.b1) {
            z0Var.m273592o((C87149g.b1) j0Var);
        } else {
            z0Var.m273592o(((C87149g.x0) j0Var).mo273559d());
        }
    }

    /* renamed from: g1 */
    public final void m273795g1(Attributes attributes) throws SVGParseException {
        m273803l("<tref>", new Object[0]);
        C87149g.j0 j0Var = this.f360627b;
        if (j0Var == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof C87149g.y0)) {
            throw new SVGParseException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        C87149g.u0 u0Var = new C87149g.u0();
        u0Var.f360513a = this.f360626a;
        u0Var.f360514b = this.f360627b;
        m273752D(u0Var, attributes);
        m273774S(u0Var, attributes);
        m273751C(u0Var, attributes);
        m273775T(u0Var, attributes);
        this.f360627b.mo273558g(u0Var);
        C87149g.j0 j0Var2 = u0Var.f360514b;
        if (j0Var2 instanceof C87149g.b1) {
            u0Var.m273581o((C87149g.b1) j0Var2);
        } else {
            u0Var.m273581o(((C87149g.x0) j0Var2).mo273559d());
        }
    }

    /* renamed from: h */
    public final void m273796h(String str) throws SVGParseException {
        C87149g.h0 h0Var = (C87149g.h0) this.f360627b;
        int size = h0Var.f360477i.size();
        C87149g.n0 n0Var = size == 0 ? null : h0Var.f360477i.get(size - 1);
        if (!(n0Var instanceof C87149g.c1)) {
            this.f360627b.mo273558g(new C87149g.c1(str));
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        C87149g.c1 c1Var = (C87149g.c1) n0Var;
        sb4.append(c1Var.f360372c);
        sb4.append(str);
        c1Var.f360372c = sb4.toString();
    }

    /* renamed from: h1 */
    public final void m273797h1(Attributes attributes) throws SVGParseException {
        m273803l("<tspan>", new Object[0]);
        C87149g.j0 j0Var = this.f360627b;
        if (j0Var == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof C87149g.y0)) {
            throw new SVGParseException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        C87149g.v0 v0Var = new C87149g.v0();
        v0Var.f360513a = this.f360626a;
        v0Var.f360514b = this.f360627b;
        m273752D(v0Var, attributes);
        m273774S(v0Var, attributes);
        m273751C(v0Var, attributes);
        m273779V(v0Var, attributes);
        this.f360627b.mo273558g(v0Var);
        this.f360627b = v0Var;
        C87149g.j0 j0Var2 = v0Var.f360514b;
        if (j0Var2 instanceof C87149g.b1) {
            v0Var.m273582o((C87149g.b1) j0Var2);
        } else {
            v0Var.m273582o(((C87149g.x0) j0Var2).mo273559d());
        }
    }

    /* renamed from: i */
    public final void m273798i(Attributes attributes) throws SVGParseException {
        m273803l("<circle>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.d dVar = new C87149g.d();
        dVar.f360513a = this.f360626a;
        dVar.f360514b = this.f360627b;
        m273752D(dVar, attributes);
        m273774S(dVar, attributes);
        m273781W(dVar, attributes);
        m273751C(dVar, attributes);
        m273749A(dVar, attributes);
        this.f360627b.mo273558g(dVar);
    }

    /* renamed from: i1 */
    public final void m273799i1(Attributes attributes) throws SVGParseException {
        m273803l("<use>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.e1 e1Var = new C87149g.e1();
        e1Var.f360513a = this.f360626a;
        e1Var.f360514b = this.f360627b;
        m273752D(e1Var, attributes);
        m273774S(e1Var, attributes);
        m273781W(e1Var, attributes);
        m273751C(e1Var, attributes);
        m273783X(e1Var, attributes);
        this.f360627b.mo273558g(e1Var);
        this.f360627b = e1Var;
    }

    /* renamed from: j1 */
    public final void m273800j1(Attributes attributes) throws SVGParseException {
        m273803l("<view>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.r0 f1Var = new C87149g.f1();
        f1Var.f360513a = this.f360626a;
        f1Var.f360514b = this.f360627b;
        m273752D(f1Var, attributes);
        m273751C(f1Var, attributes);
        m273785Y(f1Var, attributes);
        this.f360627b.mo273558g(f1Var);
        this.f360627b = f1Var;
    }

    /* renamed from: k */
    public final void m273801k(Attributes attributes) throws SVGParseException {
        m273803l("<clipPath>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.e eVar = new C87149g.e();
        eVar.f360513a = this.f360626a;
        eVar.f360514b = this.f360627b;
        m273752D(eVar, attributes);
        m273774S(eVar, attributes);
        m273781W(eVar, attributes);
        m273751C(eVar, attributes);
        m273750B(eVar, attributes);
        this.f360627b.mo273558g(eVar);
        this.f360627b = eVar;
    }

    /* renamed from: k1 */
    public final void m273802k1(Attributes attributes) throws SVGParseException {
        m273803l("<switch>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.s0 s0Var = new C87149g.s0();
        s0Var.f360513a = this.f360626a;
        s0Var.f360514b = this.f360627b;
        m273752D(s0Var, attributes);
        m273774S(s0Var, attributes);
        m273781W(s0Var, attributes);
        m273751C(s0Var, attributes);
        this.f360627b.mo273558g(s0Var);
        this.f360627b = s0Var;
    }

    /* renamed from: m */
    public final void m273804m(Attributes attributes) throws SVGParseException {
        m273803l("<defs>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.h hVar = new C87149g.h();
        hVar.f360513a = this.f360626a;
        hVar.f360514b = this.f360627b;
        m273752D(hVar, attributes);
        m273774S(hVar, attributes);
        m273781W(hVar, attributes);
        this.f360627b.mo273558g(hVar);
        this.f360627b = hVar;
    }

    /* renamed from: n */
    public final void m273805n(Attributes attributes) throws SVGParseException {
        m273803l("<ellipse>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.i iVar = new C87149g.i();
        iVar.f360513a = this.f360626a;
        iVar.f360514b = this.f360627b;
        m273752D(iVar, attributes);
        m273774S(iVar, attributes);
        m273781W(iVar, attributes);
        m273751C(iVar, attributes);
        m273753E(iVar, attributes);
        this.f360627b.mo273558g(iVar);
    }

    /* renamed from: n0 */
    public final Float m273806n0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z14 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z14 = false;
        }
        try {
            float fM273728g0 = m273728g0(str, 0, length);
            float f14 = 100.0f;
            if (z14) {
                fM273728g0 /= 100.0f;
            }
            if (fM273728g0 < 0.0f) {
                f14 = 0.0f;
            } else if (fM273728g0 <= 100.0f) {
                f14 = fM273728g0;
            }
            return Float.valueOf(f14);
        } catch (NumberFormatException e14) {
            throw new SVGParseException("Invalid offset value in <stop>: " + str, e14);
        }
    }

    /* renamed from: p */
    public final void m273808p(String str, String str2, String str3) throws SVGParseException {
        if (this.f360628c) {
            int i14 = this.f360629d - 1;
            this.f360629d = i14;
            if (i14 == 0) {
                this.f360628c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i15 = a.f360635a[h.m273823a(str2).ordinal()];
            if (i15 != 1 && i15 != 2 && i15 != 4 && i15 != 5 && i15 != 13 && i15 != 14) {
                switch (i15) {
                    case 22:
                    case ConnectionResult.API_DISABLED /* 23 */:
                        this.f360630e = false;
                        StringBuilder sb4 = this.f360632g;
                        if (sb4 != null) {
                            h hVar = this.f360631f;
                            if (hVar == h.title) {
                                this.f360626a.m273526A(sb4.toString());
                            } else if (hVar == h.desc) {
                                this.f360626a.m273544t(sb4.toString());
                            }
                            this.f360632g.setLength(0);
                            break;
                        }
                        break;
                    case 30:
                        StringBuilder sb5 = this.f360634i;
                        if (sb5 != null) {
                            this.f360633h = false;
                            m273787Z(sb5.toString());
                            this.f360634i.setLength(0);
                            break;
                        }
                        break;
                }
                return;
            }
            this.f360627b = ((C87149g.n0) this.f360627b).f360514b;
        }
    }

    /* renamed from: q */
    public final void m273809q(Attributes attributes) throws SVGParseException {
        m273803l("<g>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.m mVar = new C87149g.m();
        mVar.f360513a = this.f360626a;
        mVar.f360514b = this.f360627b;
        m273752D(mVar, attributes);
        m273774S(mVar, attributes);
        m273781W(mVar, attributes);
        m273751C(mVar, attributes);
        this.f360627b.mo273558g(mVar);
        this.f360627b = mVar;
    }

    /* renamed from: r */
    public final void m273810r(String str, Map<String, String> map) {
        if (str.equals("xml-stylesheet")) {
            C87149g.m273524k();
        }
    }

    /* renamed from: u */
    public final void m273811u(Attributes attributes) throws SVGParseException {
        m273803l("<image>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.o oVar = new C87149g.o();
        oVar.f360513a = this.f360626a;
        oVar.f360514b = this.f360627b;
        m273752D(oVar, attributes);
        m273774S(oVar, attributes);
        m273781W(oVar, attributes);
        m273751C(oVar, attributes);
        m273755G(oVar, attributes);
        this.f360627b.mo273558g(oVar);
        this.f360627b = oVar;
    }

    /* renamed from: v */
    public final void m273812v(Attributes attributes) throws SVGParseException {
        m273803l("<line>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.q qVar = new C87149g.q();
        qVar.f360513a = this.f360626a;
        qVar.f360514b = this.f360627b;
        m273752D(qVar, attributes);
        m273774S(qVar, attributes);
        m273781W(qVar, attributes);
        m273751C(qVar, attributes);
        m273756H(qVar, attributes);
        this.f360627b.mo273558g(qVar);
    }

    /* renamed from: w */
    public final void m273813w(Attributes attributes) throws SVGParseException {
        m273803l("<linearGradient>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.m0 m0Var = new C87149g.m0();
        m0Var.f360513a = this.f360626a;
        m0Var.f360514b = this.f360627b;
        m273752D(m0Var, attributes);
        m273774S(m0Var, attributes);
        m273754F(m0Var, attributes);
        m273757I(m0Var, attributes);
        this.f360627b.mo273558g(m0Var);
        this.f360627b = m0Var;
    }

    /* renamed from: x */
    public final void m273814x(Attributes attributes) throws SVGParseException {
        m273803l("<marker>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.r rVar = new C87149g.r();
        rVar.f360513a = this.f360626a;
        rVar.f360514b = this.f360627b;
        m273752D(rVar, attributes);
        m273774S(rVar, attributes);
        m273751C(rVar, attributes);
        m273785Y(rVar, attributes);
        m273758J(rVar, attributes);
        this.f360627b.mo273558g(rVar);
        this.f360627b = rVar;
    }

    /* renamed from: x0 */
    public final Map<String, String> m273815x0(i iVar) {
        HashMap map = new HashMap();
        iVar.m273824A();
        String strM273843s = iVar.m273843s('=');
        while (strM273843s != null) {
            iVar.m273830f('=');
            map.put(strM273843s, iVar.m273841q());
            iVar.m273824A();
            strM273843s = iVar.m273843s('=');
        }
        return map;
    }

    /* renamed from: y */
    public final void m273816y(Attributes attributes) throws SVGParseException {
        m273803l("<mask>", new Object[0]);
        if (this.f360627b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        C87149g.s sVar = new C87149g.s();
        sVar.f360513a = this.f360626a;
        sVar.f360514b = this.f360627b;
        m273752D(sVar, attributes);
        m273774S(sVar, attributes);
        m273751C(sVar, attributes);
        m273760K(sVar, attributes);
        this.f360627b.mo273558g(sVar);
        this.f360627b = sVar;
    }

    /* renamed from: z */
    public C87149g m273817z(InputStream inputStream, boolean z14) throws IOException, SVGParseException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i14 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i14 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            m273763L0(inputStream, z14);
            return this.f360626a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* renamed from: o */
    public final void m273807o() {
    }

    /* renamed from: l */
    public final void m273803l(String str, Object... objArr) {
    }
}
