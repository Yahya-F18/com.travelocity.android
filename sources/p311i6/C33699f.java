package p311i6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4199l0;
import androidx.media3.common.util.C4203p;
import com.expedia.cars.utils.FareFinderTestTags;
import java.io.IOException;
import java.io.StringReader;
import nm3.AbstractC55507l0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p311i6.C33696c;

/* compiled from: XmpMotionPhotoDescriptionParser.java */
/* renamed from: i6.f */
/* loaded from: classes12.dex */
public final class C33699f {

    /* renamed from: a */
    public static final String[] f127224a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    public static final String[] f127225b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    public static final String[] f127226c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* renamed from: a */
    public static C33696c m99962a(String str) throws IOException {
        try {
            return m99963b(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            C4203p.m19342h("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* renamed from: b */
    public static C33696c m99963b(String str) throws XmlPullParserException, IOException, NumberFormatException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!C4199l0.m19318e(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.m18851a("Couldn't find xmp metadata", null);
        }
        AbstractC55507l0<C33696c.a> abstractC55507l0M172888A = AbstractC55507l0.m172888A();
        long jM99966e = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (C4199l0.m19318e(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!m99965d(xmlPullParserNewPullParser)) {
                    return null;
                }
                jM99966e = m99966e(xmlPullParserNewPullParser);
                abstractC55507l0M172888A = m99964c(xmlPullParserNewPullParser);
            } else if (C4199l0.m19318e(xmlPullParserNewPullParser, "Container:Directory")) {
                abstractC55507l0M172888A = m99967f(xmlPullParserNewPullParser, FareFinderTestTags.Container, "Item");
            } else if (C4199l0.m19318e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                abstractC55507l0M172888A = m99967f(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!C4199l0.m19316c(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (abstractC55507l0M172888A.isEmpty()) {
            return null;
        }
        return new C33696c(jM99966e, abstractC55507l0M172888A);
    }

    /* renamed from: c */
    public static AbstractC55507l0<C33696c.a> m99964c(XmlPullParser xmlPullParser) throws NumberFormatException {
        for (String str : f127226c) {
            String strM19314a = C4199l0.m19314a(xmlPullParser, str);
            if (strM19314a != null) {
                return AbstractC55507l0.m172890C(new C33696c.a("image/jpeg", "Primary", 0L, 0L), new C33696c.a("video/mp4", "MotionPhoto", Long.parseLong(strM19314a), 0L));
            }
        }
        return AbstractC55507l0.m172888A();
    }

    /* renamed from: d */
    public static boolean m99965d(XmlPullParser xmlPullParser) {
        for (String str : f127224a) {
            String strM19314a = C4199l0.m19314a(xmlPullParser, str);
            if (strM19314a != null) {
                return Integer.parseInt(strM19314a) == 1;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static long m99966e(XmlPullParser xmlPullParser) throws NumberFormatException {
        for (String str : f127225b) {
            String strM19314a = C4199l0.m19314a(xmlPullParser, str);
            if (strM19314a != null) {
                long j14 = Long.parseLong(strM19314a);
                if (j14 == -1) {
                    return -9223372036854775807L;
                }
                return j14;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: f */
    public static AbstractC55507l0<C33696c.a> m99967f(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (C4199l0.m19318e(xmlPullParser, str3)) {
                String strM19314a = C4199l0.m19314a(xmlPullParser, str2 + ":Mime");
                String strM19314a2 = C4199l0.m19314a(xmlPullParser, str2 + ":Semantic");
                String strM19314a3 = C4199l0.m19314a(xmlPullParser, str2 + ":Length");
                String strM19314a4 = C4199l0.m19314a(xmlPullParser, str2 + ":Padding");
                if (strM19314a == null || strM19314a2 == null) {
                    return AbstractC55507l0.m172888A();
                }
                aVarM172898s.mo172869a(new C33696c.a(strM19314a, strM19314a2, strM19314a3 != null ? Long.parseLong(strM19314a3) : 0L, strM19314a4 != null ? Long.parseLong(strM19314a4) : 0L));
            }
        } while (!C4199l0.m19316c(xmlPullParser, str4));
        return aVarM172898s.m172910k();
    }
}
