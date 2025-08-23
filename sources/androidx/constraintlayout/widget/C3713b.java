package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ConstraintLayoutStates.java */
/* renamed from: androidx.constraintlayout.widget.b */
/* loaded from: classes.dex */
public class C3713b {

    /* renamed from: a */
    public final ConstraintLayout f20803a;

    /* renamed from: b */
    public C3714c f20804b;

    /* renamed from: c */
    public int f20805c = -1;

    /* renamed from: d */
    public int f20806d = -1;

    /* renamed from: e */
    public SparseArray<a> f20807e = new SparseArray<>();

    /* renamed from: f */
    public SparseArray<C3714c> f20808f = new SparseArray<>();

    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: androidx.constraintlayout.widget.b$a */
    public static class a {

        /* renamed from: a */
        public int f20809a;

        /* renamed from: b */
        public ArrayList<b> f20810b = new ArrayList<>();

        /* renamed from: c */
        public int f20811c;

        /* renamed from: d */
        public C3714c f20812d;

        public a(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f20811c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.State_android_id) {
                    this.f20809a = typedArrayObtainStyledAttributes.getResourceId(index, this.f20809a);
                } else if (index == C3711R.styleable.State_constraints) {
                    this.f20811c = typedArrayObtainStyledAttributes.getResourceId(index, this.f20811c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f20811c);
                    context.getResources().getResourceName(this.f20811c);
                    if ("layout".equals(resourceTypeName)) {
                        C3714c c3714c = new C3714c();
                        this.f20812d = c3714c;
                        c3714c.m16089m(context, this.f20811c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m16057a(b bVar) {
            this.f20810b.add(bVar);
        }

        /* renamed from: b */
        public int m16058b(float f14, float f15) {
            for (int i14 = 0; i14 < this.f20810b.size(); i14++) {
                if (this.f20810b.get(i14).m16059a(f14, f15)) {
                    return i14;
                }
            }
            return -1;
        }
    }

    /* compiled from: ConstraintLayoutStates.java */
    /* renamed from: androidx.constraintlayout.widget.b$b */
    public static class b {

        /* renamed from: a */
        public float f20813a;

        /* renamed from: b */
        public float f20814b;

        /* renamed from: c */
        public float f20815c;

        /* renamed from: d */
        public float f20816d;

        /* renamed from: e */
        public int f20817e;

        /* renamed from: f */
        public C3714c f20818f;

        public b(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f20813a = Float.NaN;
            this.f20814b = Float.NaN;
            this.f20815c = Float.NaN;
            this.f20816d = Float.NaN;
            this.f20817e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.Variant_constraints) {
                    this.f20817e = typedArrayObtainStyledAttributes.getResourceId(index, this.f20817e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f20817e);
                    context.getResources().getResourceName(this.f20817e);
                    if ("layout".equals(resourceTypeName)) {
                        C3714c c3714c = new C3714c();
                        this.f20818f = c3714c;
                        c3714c.m16089m(context, this.f20817e);
                    }
                } else if (index == C3711R.styleable.Variant_region_heightLessThan) {
                    this.f20816d = typedArrayObtainStyledAttributes.getDimension(index, this.f20816d);
                } else if (index == C3711R.styleable.Variant_region_heightMoreThan) {
                    this.f20814b = typedArrayObtainStyledAttributes.getDimension(index, this.f20814b);
                } else if (index == C3711R.styleable.Variant_region_widthLessThan) {
                    this.f20815c = typedArrayObtainStyledAttributes.getDimension(index, this.f20815c);
                } else if (index == C3711R.styleable.Variant_region_widthMoreThan) {
                    this.f20813a = typedArrayObtainStyledAttributes.getDimension(index, this.f20813a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m16059a(float f14, float f15) {
            if (!Float.isNaN(this.f20813a) && f14 < this.f20813a) {
                return false;
            }
            if (!Float.isNaN(this.f20814b) && f15 < this.f20814b) {
                return false;
            }
            if (Float.isNaN(this.f20815c) || f14 <= this.f20815c) {
                return Float.isNaN(this.f20816d) || f15 <= this.f20816d;
            }
            return false;
        }
    }

    public C3713b(Context context, ConstraintLayout constraintLayout, int i14) throws XmlPullParserException, Resources.NotFoundException, IOException, NumberFormatException {
        this.f20803a = constraintLayout;
        m16053a(context, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16053a(android.content.Context r8, int r9) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException, java.lang.NumberFormatException {
        /*
            r7 = this;
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.XmlResourceParser r9 = r0.getXml(r9)
            int r0 = r9.getEventType()     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            r1 = 0
        Ld:
            r2 = 1
            if (r0 == r2) goto L8b
            if (r0 == 0) goto L7a
            r3 = 2
            if (r0 == r3) goto L17
            goto L7d
        L17:
            java.lang.String r0 = r9.getName()     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            int r4 = r0.hashCode()     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            r5 = 4
            r6 = 3
            switch(r4) {
                case -1349929691: goto L4c;
                case 80204913: goto L42;
                case 1382829617: goto L39;
                case 1657696882: goto L2f;
                case 1901439077: goto L25;
                default: goto L24;
            }     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
        L24:
            goto L56
        L25:
            java.lang.String r2 = "Variant"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            if (r0 == 0) goto L56
            r2 = r6
            goto L57
        L2f:
            java.lang.String r2 = "layoutDescription"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            if (r0 == 0) goto L56
            r2 = 0
            goto L57
        L39:
            java.lang.String r4 = "StateSet"
            boolean r0 = r0.equals(r4)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            if (r0 == 0) goto L56
            goto L57
        L42:
            java.lang.String r2 = "State"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            if (r0 == 0) goto L56
            r2 = r3
            goto L57
        L4c:
            java.lang.String r2 = "ConstraintSet"
            boolean r0 = r0.equals(r2)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            if (r0 == 0) goto L56
            r2 = r5
            goto L57
        L56:
            r2 = -1
        L57:
            if (r2 == r3) goto L6d
            if (r2 == r6) goto L62
            if (r2 == r5) goto L5e
            goto L7d
        L5e:
            r7.m16054b(r8, r9)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            goto L7d
        L62:
            androidx.constraintlayout.widget.b$b r0 = new androidx.constraintlayout.widget.b$b     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            r0.<init>(r8, r9)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            if (r1 == 0) goto L7d
            r1.m16057a(r0)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            goto L7d
        L6d:
            androidx.constraintlayout.widget.b$a r1 = new androidx.constraintlayout.widget.b$a     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            r1.<init>(r8, r9)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            android.util.SparseArray<androidx.constraintlayout.widget.b$a> r0 = r7.f20807e     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            int r2 = r1.f20809a     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            r0.put(r2, r1)     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            goto L7d
        L7a:
            r9.getName()     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
        L7d:
            int r0 = r9.next()     // Catch: java.io.IOException -> L82 org.xmlpull.v1.XmlPullParserException -> L87
            goto Ld
        L82:
            r7 = move-exception
            r7.printStackTrace()
            goto L8b
        L87:
            r7 = move-exception
            r7.printStackTrace()
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C3713b.m16053a(android.content.Context, int):void");
    }

    /* renamed from: b */
    public final void m16054b(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, NumberFormatException, IOException {
        C3714c c3714c = new C3714c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i14 = 0; i14 < attributeCount; i14++) {
            String attributeName = xmlPullParser.getAttributeName(i14);
            String attributeValue = xmlPullParser.getAttributeValue(i14);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains(AgentHeaderCreator.AGENT_DIVIDER) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c3714c.m16102z(context, xmlPullParser);
                this.f20808f.put(identifier, c3714c);
                return;
            }
        }
    }

    /* renamed from: d */
    public void m16056d(int i14, float f14, float f15) {
        int iM16058b;
        int i15 = this.f20805c;
        if (i15 == i14) {
            a aVarValueAt = i14 == -1 ? this.f20807e.valueAt(0) : this.f20807e.get(i15);
            int i16 = this.f20806d;
            if ((i16 == -1 || !aVarValueAt.f20810b.get(i16).m16059a(f14, f15)) && this.f20806d != (iM16058b = aVarValueAt.m16058b(f14, f15))) {
                C3714c c3714c = iM16058b == -1 ? this.f20804b : aVarValueAt.f20810b.get(iM16058b).f20818f;
                if (iM16058b != -1) {
                    int i17 = aVarValueAt.f20810b.get(iM16058b).f20817e;
                }
                if (c3714c == null) {
                    return;
                }
                this.f20806d = iM16058b;
                c3714c.m16086i(this.f20803a);
                return;
            }
            return;
        }
        this.f20805c = i14;
        a aVar = this.f20807e.get(i14);
        int iM16058b2 = aVar.m16058b(f14, f15);
        C3714c c3714c2 = iM16058b2 == -1 ? aVar.f20812d : aVar.f20810b.get(iM16058b2).f20818f;
        if (iM16058b2 != -1) {
            int i18 = aVar.f20810b.get(iM16058b2).f20817e;
        }
        if (c3714c2 != null) {
            this.f20806d = iM16058b2;
            c3714c2.m16086i(this.f20803a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i14 + ", dim =" + f14 + ", " + f15);
    }

    /* renamed from: c */
    public void m16055c(AbstractC3715d abstractC3715d) {
    }
}
