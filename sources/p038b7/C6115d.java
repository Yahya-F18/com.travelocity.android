package p038b7;

import android.text.Layout;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4199l0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4190h;
import androidx.media3.extractor.text.SubtitleDecoderException;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mm3.C52594c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p664v6.C77296e;
import p664v6.C77300i;
import p664v6.InterfaceC77302k;
import p664v6.InterfaceC77309r;

/* compiled from: TtmlParser.java */
/* renamed from: b7.d */
/* loaded from: classes12.dex */
public final class C6115d implements InterfaceC77309r {

    /* renamed from: b */
    public static final Pattern f31994b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: c */
    public static final Pattern f31995c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: d */
    public static final Pattern f31996d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: e */
    public static final Pattern f31997e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: f */
    public static final Pattern f31998f = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");

    /* renamed from: g */
    public static final Pattern f31999g = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");

    /* renamed from: h */
    public static final Pattern f32000h = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: i */
    public static final a f32001i = new a(30.0f, 1, 1);

    /* renamed from: a */
    public final XmlPullParserFactory f32002a;

    /* compiled from: TtmlParser.java */
    /* renamed from: b7.d$a */
    public static final class a {

        /* renamed from: a */
        public final float f32003a;

        /* renamed from: b */
        public final int f32004b;

        /* renamed from: c */
        public final int f32005c;

        public a(float f14, int i14, int i15) {
            this.f32003a = f14;
            this.f32004b = i14;
            this.f32005c = i15;
        }
    }

    /* compiled from: TtmlParser.java */
    /* renamed from: b7.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f32006a;

        /* renamed from: b */
        public final int f32007b;

        public b(int i14, int i15) {
            this.f32006a = i14;
            this.f32007b = i15;
        }
    }

    public C6115d() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f32002a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e14) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e14);
        }
    }

    /* renamed from: e */
    public static C6118g m27129e(C6118g c6118g) {
        return c6118g == null ? new C6118g() : c6118g;
    }

    /* renamed from: f */
    public static boolean m27130f(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals(Key.METADATA) || str.equals(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG) || str.equals("data") || str.equals("information");
    }

    /* renamed from: g */
    public static Layout.Alignment m27131g(String str) {
        String strM165221e = C52594c.m165221e(str);
        strM165221e.getClass();
        switch (strM165221e) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    /* renamed from: h */
    public static int m27132h(XmlPullParser xmlPullParser, int i14) throws NumberFormatException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i14;
        }
        Matcher matcher = f32000h.matcher(attributeValue);
        if (!matcher.matches()) {
            C4203p.m19342h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i14;
        }
        boolean z14 = true;
        try {
            int i15 = Integer.parseInt((String) C4176a.m19074e(matcher.group(1)));
            int i16 = Integer.parseInt((String) C4176a.m19074e(matcher.group(2)));
            if (i15 == 0 || i16 == 0) {
                z14 = false;
            }
            C4176a.m19071b(z14, "Invalid cell resolution " + i15 + " " + i16);
            return i16;
        } catch (NumberFormatException unused) {
            C4203p.m19342h("TtmlParser", "Ignoring malformed cell resolution: " + attributeValue);
            return i14;
        }
    }

    /* renamed from: i */
    public static void m27133i(String str, C6118g c6118g) throws SubtitleDecoderException {
        Matcher matcher;
        String str2;
        String[] strArrM19271l1 = C4197k0.m19271l1(str, "\\s+");
        if (strArrM19271l1.length == 1) {
            matcher = f31996d.matcher(str);
        } else {
            if (strArrM19271l1.length != 2) {
                throw new SubtitleDecoderException("Invalid number of entries for fontSize: " + strArrM19271l1.length + TypeaheadConstants.DOT_VALUE);
            }
            matcher = f31996d.matcher(strArrM19271l1[1]);
            C4203p.m19342h("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException("Invalid expression for fontSize: '" + str + "'.");
        }
        str2 = (String) C4176a.m19074e(matcher.group(3));
        str2.getClass();
        switch (str2) {
            case "%":
                c6118g.m27187z(3);
                break;
            case "em":
                c6118g.m27187z(2);
                break;
            case "px":
                c6118g.m27187z(1);
                break;
            default:
                throw new SubtitleDecoderException("Invalid unit for fontSize: '" + str2 + "'.");
        }
        c6118g.m27186y(Float.parseFloat((String) C4176a.m19074e(matcher.group(1))));
    }

    /* renamed from: j */
    public static a m27134j(XmlPullParser xmlPullParser) throws NumberFormatException {
        float f14;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i14 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            C4176a.m19071b(C4197k0.m19271l1(attributeValue2, " ").length == 2, "frameRateMultiplier doesn't have 2 parts");
            f14 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f14 = 1.0f;
        }
        a aVar = f32001i;
        int i15 = aVar.f32004b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i15 = Integer.parseInt(attributeValue3);
        }
        int i16 = aVar.f32005c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i16 = Integer.parseInt(attributeValue4);
        }
        return new a(i14 * f14, i15, i16);
    }

    /* renamed from: k */
    public static Map<String, C6118g> m27135k(XmlPullParser xmlPullParser, Map<String, C6118g> map, int i14, b bVar, Map<String, C6116e> map2, Map<String, String> map3) throws XmlPullParserException, IOException, NumberFormatException {
        do {
            xmlPullParser.next();
            if (C4199l0.m19318e(xmlPullParser, "style")) {
                String strM19314a = C4199l0.m19314a(xmlPullParser, "style");
                C6118g c6118gM27140p = m27140p(xmlPullParser, new C6118g());
                if (strM19314a != null) {
                    for (String str : m27141q(strM19314a)) {
                        c6118gM27140p.m27162a(map.get(str));
                    }
                }
                String strM27168g = c6118gM27140p.m27168g();
                if (strM27168g != null) {
                    map.put(strM27168g, c6118gM27140p);
                }
            } else if (C4199l0.m19318e(xmlPullParser, "region")) {
                C6116e c6116eM27138n = m27138n(xmlPullParser, i14, bVar);
                if (c6116eM27138n != null) {
                    map2.put(c6116eM27138n.f32008a, c6116eM27138n);
                }
            } else if (C4199l0.m19318e(xmlPullParser, Key.METADATA)) {
                m27136l(xmlPullParser, map3);
            }
        } while (!C4199l0.m19316c(xmlPullParser, "head"));
        return map;
    }

    /* renamed from: l */
    public static void m27136l(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strM19314a;
        do {
            xmlPullParser.next();
            if (C4199l0.m19318e(xmlPullParser, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG) && (strM19314a = C4199l0.m19314a(xmlPullParser, "id")) != null) {
                map.put(strM19314a, xmlPullParser.nextText());
            }
        } while (!C4199l0.m19316c(xmlPullParser, Key.METADATA));
    }

    /* renamed from: m */
    public static C6114c m27137m(XmlPullParser xmlPullParser, C6114c c6114c, Map<String, C6116e> map, a aVar) throws SubtitleDecoderException, NumberFormatException {
        String attributeValue;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int attributeCount = xmlPullParser2.getAttributeCount();
        String strSubstring = null;
        C6118g c6118gM27140p = m27140p(xmlPullParser2, null);
        long jM27142r = -9223372036854775807L;
        long jM27142r2 = -9223372036854775807L;
        long jM27142r3 = -9223372036854775807L;
        String[] strArr = null;
        String str = "";
        int i14 = 0;
        while (i14 < attributeCount) {
            String attributeName = xmlPullParser2.getAttributeName(i14);
            int i15 = attributeCount;
            attributeValue = xmlPullParser2.getAttributeValue(i14);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i14++;
                    xmlPullParser2 = xmlPullParser;
                    attributeCount = i15;
                case "dur":
                    jM27142r3 = m27142r(attributeValue, aVar);
                    break;
                case "end":
                    jM27142r2 = m27142r(attributeValue, aVar);
                    break;
                case "begin":
                    jM27142r = m27142r(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrM27141q = m27141q(attributeValue);
                    if (strArrM27141q.length > 0) {
                        strArr = strArrM27141q;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i14++;
            xmlPullParser2 = xmlPullParser;
            attributeCount = i15;
        }
        if (c6114c != null) {
            long j14 = c6114c.f31984d;
            if (j14 != -9223372036854775807L) {
                if (jM27142r != -9223372036854775807L) {
                    jM27142r += j14;
                }
                if (jM27142r2 != -9223372036854775807L) {
                    jM27142r2 += j14;
                }
            }
        }
        long j15 = jM27142r;
        if (jM27142r2 == -9223372036854775807L) {
            if (jM27142r3 != -9223372036854775807L) {
                jM27142r2 = j15 + jM27142r3;
            } else if (c6114c != null) {
                long j16 = c6114c.f31985e;
                if (j16 != -9223372036854775807L) {
                    jM27142r2 = j16;
                }
            }
        }
        return C6114c.m27113c(xmlPullParser.getName(), j15, jM27142r2, c6118gM27140p, strArr, str, strSubstring, c6114c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01af  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p038b7.C6116e m27138n(org.xmlpull.v1.XmlPullParser r17, int r18, p038b7.C6115d.b r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038b7.C6115d.m27138n(org.xmlpull.v1.XmlPullParser, int, b7.d$b):b7.e");
    }

    /* renamed from: o */
    public static float m27139o(String str) {
        Matcher matcher = f31997e.matcher(str);
        if (!matcher.matches()) {
            C4203p.m19342h("TtmlParser", "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) C4176a.m19074e(matcher.group(1)))));
        } catch (NumberFormatException e14) {
            C4203p.m19343i("TtmlParser", "Failed to parse shear: " + str, e14);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0020  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p038b7.C6118g m27140p(org.xmlpull.v1.XmlPullParser r12, p038b7.C6118g r13) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038b7.C6115d.m27140p(org.xmlpull.v1.XmlPullParser, b7.g):b7.g");
    }

    /* renamed from: q */
    public static String[] m27141q(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : C4197k0.m19271l1(strTrim, "\\s+");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long m27142r(java.lang.String r13, p038b7.C6115d.a r14) throws androidx.media3.extractor.text.SubtitleDecoderException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038b7.C6115d.m27142r(java.lang.String, b7.d$a):long");
    }

    /* renamed from: s */
    public static b m27143s(XmlPullParser xmlPullParser) {
        String strM19314a = C4199l0.m19314a(xmlPullParser, "extent");
        if (strM19314a == null) {
            return null;
        }
        Matcher matcher = f31999g.matcher(strM19314a);
        if (!matcher.matches()) {
            C4203p.m19342h("TtmlParser", "Ignoring non-pixel tts extent: " + strM19314a);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) C4176a.m19074e(matcher.group(1))), Integer.parseInt((String) C4176a.m19074e(matcher.group(2))));
        } catch (NumberFormatException unused) {
            C4203p.m19342h("TtmlParser", "Ignoring malformed tts extent: " + strM19314a);
            return null;
        }
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        C77300i.m242589c(mo27144c(bArr, i14, i15), bVar, interfaceC4190h);
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 1;
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: c */
    public InterfaceC77302k mo27144c(byte[] bArr, int i14, int i15) throws XmlPullParserException, NumberFormatException, IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f32002a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new C6116e(""));
            C6119h c6119h = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i14, i15), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i16 = 0;
            int iM27132h = 15;
            a aVarM27134j = f32001i;
            b bVarM27143s = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C6114c c6114c = (C6114c) arrayDeque.peek();
                if (i16 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarM27134j = m27134j(xmlPullParserNewPullParser);
                            iM27132h = m27132h(xmlPullParserNewPullParser, 15);
                            bVarM27143s = m27143s(xmlPullParserNewPullParser);
                        }
                        a aVar = aVarM27134j;
                        b bVar = bVarM27143s;
                        int i17 = iM27132h;
                        if (m27130f(name)) {
                            if ("head".equals(name)) {
                                m27135k(xmlPullParserNewPullParser, map, i17, bVar, map2, map3);
                            } else {
                                try {
                                    C6114c c6114cM27137m = m27137m(xmlPullParserNewPullParser, c6114c, map2, aVar);
                                    arrayDeque.push(c6114cM27137m);
                                    if (c6114c != null) {
                                        c6114c.m27117a(c6114cM27137m);
                                    }
                                } catch (SubtitleDecoderException e14) {
                                    C4203p.m19343i("TtmlParser", "Suppressing parser error", e14);
                                }
                            }
                            iM27132h = i17;
                            bVarM27143s = bVar;
                            aVarM27134j = aVar;
                        } else {
                            C4203p.m19340f("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i16++;
                        iM27132h = i17;
                        bVarM27143s = bVar;
                        aVarM27134j = aVar;
                    } else if (eventType == 4) {
                        ((C6114c) C4176a.m19074e(c6114c)).m27117a(C6114c.m27114d(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            c6119h = new C6119h((C6114c) C4176a.m19074e((C6114c) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i16++;
                } else if (eventType == 3) {
                    i16--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (InterfaceC77302k) C4176a.m19074e(c6119h);
        } catch (IOException e15) {
            throw new IllegalStateException("Unexpected error when reading input.", e15);
        } catch (XmlPullParserException e16) {
            throw new IllegalStateException("Unable to decode source", e16);
        }
    }
}
