package p034b3;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.core.C3728R;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p334j3.C36086e;

/* compiled from: FontResourcesParserCompat.java */
/* renamed from: b3.e */
/* loaded from: classes.dex */
public class C5936e {

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: b3.e$a */
    public static class a {
        /* renamed from: a */
        public static int m26601a(TypedArray typedArray, int i14) {
            return typedArray.getType(i14);
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: b3.e$b */
    public interface b {
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: b3.e$c */
    public static final class c implements b {

        /* renamed from: a */
        @NonNull
        public final d[] f31100a;

        public c(@NonNull d[] dVarArr) {
            this.f31100a = dVarArr;
        }

        @NonNull
        /* renamed from: a */
        public d[] m26602a() {
            return this.f31100a;
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: b3.e$d */
    public static final class d {

        /* renamed from: a */
        @NonNull
        public final String f31101a;

        /* renamed from: b */
        public final int f31102b;

        /* renamed from: c */
        public final boolean f31103c;

        /* renamed from: d */
        public final String f31104d;

        /* renamed from: e */
        public final int f31105e;

        /* renamed from: f */
        public final int f31106f;

        public d(@NonNull String str, int i14, boolean z14, String str2, int i15, int i16) {
            this.f31101a = str;
            this.f31102b = i14;
            this.f31103c = z14;
            this.f31104d = str2;
            this.f31105e = i15;
            this.f31106f = i16;
        }

        /* renamed from: a */
        public int m26603a() {
            return this.f31106f;
        }

        /* renamed from: b */
        public int m26604b() {
            return this.f31105e;
        }

        /* renamed from: c */
        public String m26605c() {
            return this.f31104d;
        }

        /* renamed from: d */
        public int m26606d() {
            return this.f31102b;
        }

        /* renamed from: e */
        public boolean m26607e() {
            return this.f31103c;
        }
    }

    /* compiled from: FontResourcesParserCompat.java */
    /* renamed from: b3.e$e */
    public static final class e implements b {

        /* renamed from: a */
        @NonNull
        public final C36086e f31107a;

        /* renamed from: b */
        public final int f31108b;

        /* renamed from: c */
        public final int f31109c;

        /* renamed from: d */
        public final String f31110d;

        public e(@NonNull C36086e c36086e, int i14, int i15, String str) {
            this.f31107a = c36086e;
            this.f31109c = i14;
            this.f31108b = i15;
            this.f31110d = str;
        }

        /* renamed from: a */
        public int m26608a() {
            return this.f31109c;
        }

        @NonNull
        /* renamed from: b */
        public C36086e m26609b() {
            return this.f31107a;
        }

        /* renamed from: c */
        public String m26610c() {
            return this.f31110d;
        }

        /* renamed from: d */
        public int m26611d() {
            return this.f31108b;
        }
    }

    /* renamed from: a */
    public static int m26593a(TypedArray typedArray, int i14) {
        return a.m26601a(typedArray, i14);
    }

    /* renamed from: b */
    public static b m26594b(@NonNull XmlPullParser xmlPullParser, @NonNull Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m26596d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @NonNull
    /* renamed from: c */
    public static List<List<byte[]>> m26595c(@NonNull Resources resources, int i14) throws Resources.NotFoundException {
        if (i14 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i14);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (m26593a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i15 = 0; i15 < typedArrayObtainTypedArray.length(); i15++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i15, 0);
                    if (resourceId != 0) {
                        arrayList.add(m26600h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m26600h(resources.getStringArray(i14)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* renamed from: d */
    public static b m26596d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m26597e(xmlPullParser, resources);
        }
        m26599g(xmlPullParser);
        return null;
    }

    /* renamed from: e */
    public static b m26597e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C3728R.styleable.FontFamily);
        String string = typedArrayObtainAttributes.getString(C3728R.styleable.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(C3728R.styleable.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(C3728R.styleable.FontFamily_fontProviderQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(C3728R.styleable.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(C3728R.styleable.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(C3728R.styleable.FontFamily_fontProviderFetchTimeout, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
        String string4 = typedArrayObtainAttributes.getString(C3728R.styleable.FontFamily_fontProviderSystemFontFamily);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                m26599g(xmlPullParser);
            }
            return new e(new C36086e(string, string2, string3, m26595c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(m26598f(xmlPullParser, resources));
                } else {
                    m26599g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    /* renamed from: f */
    public static d m26598f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C3728R.styleable.FontFamilyFont);
        int i14 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(C3728R.styleable.FontFamilyFont_fontWeight) ? C3728R.styleable.FontFamilyFont_fontWeight : C3728R.styleable.FontFamilyFont_android_fontWeight, 400);
        boolean z14 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(C3728R.styleable.FontFamilyFont_fontStyle) ? C3728R.styleable.FontFamilyFont_fontStyle : C3728R.styleable.FontFamilyFont_android_fontStyle, 0);
        int i15 = typedArrayObtainAttributes.hasValue(C3728R.styleable.FontFamilyFont_ttcIndex) ? C3728R.styleable.FontFamilyFont_ttcIndex : C3728R.styleable.FontFamilyFont_android_ttcIndex;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(C3728R.styleable.FontFamilyFont_fontVariationSettings) ? C3728R.styleable.FontFamilyFont_fontVariationSettings : C3728R.styleable.FontFamilyFont_android_fontVariationSettings);
        int i16 = typedArrayObtainAttributes.getInt(i15, 0);
        int i17 = typedArrayObtainAttributes.hasValue(C3728R.styleable.FontFamilyFont_font) ? C3728R.styleable.FontFamilyFont_font : C3728R.styleable.FontFamilyFont_android_font;
        int resourceId = typedArrayObtainAttributes.getResourceId(i17, 0);
        String string2 = typedArrayObtainAttributes.getString(i17);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m26599g(xmlPullParser);
        }
        return new d(string2, i14, z14, string, i16, resourceId);
    }

    /* renamed from: g */
    public static void m26599g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i14 = 1;
        while (i14 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i14++;
            } else if (next == 3) {
                i14--;
            }
        }
    }

    /* renamed from: h */
    public static List<byte[]> m26600h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
