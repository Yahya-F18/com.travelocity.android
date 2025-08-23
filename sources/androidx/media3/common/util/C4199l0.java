package androidx.media3.common.util;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: XmlPullParserUtil.java */
/* renamed from: androidx.media3.common.util.l0 */
/* loaded from: classes.dex */
public final class C4199l0 {
    /* renamed from: a */
    public static String m19314a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i14 = 0; i14 < attributeCount; i14++) {
            if (xmlPullParser.getAttributeName(i14).equals(str)) {
                return xmlPullParser.getAttributeValue(i14);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m19315b(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 3;
    }

    /* renamed from: c */
    public static boolean m19316c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m19315b(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: d */
    public static boolean m19317d(XmlPullParser xmlPullParser) throws XmlPullParserException {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: e */
    public static boolean m19318e(XmlPullParser xmlPullParser, String str) throws XmlPullParserException {
        return m19317d(xmlPullParser) && xmlPullParser.getName().equals(str);
    }
}
