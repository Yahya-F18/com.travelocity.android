package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: StateSet.java */
/* renamed from: androidx.constraintlayout.widget.f */
/* loaded from: classes.dex */
public class C3717f {

    /* renamed from: a */
    public int f20956a = -1;

    /* renamed from: b */
    public int f20957b = -1;

    /* renamed from: c */
    public int f20958c = -1;

    /* renamed from: d */
    public SparseArray<a> f20959d = new SparseArray<>();

    /* renamed from: e */
    public SparseArray<C3714c> f20960e = new SparseArray<>();

    /* compiled from: StateSet.java */
    /* renamed from: androidx.constraintlayout.widget.f$a */
    public static class a {

        /* renamed from: a */
        public int f20961a;

        /* renamed from: b */
        public ArrayList<b> f20962b = new ArrayList<>();

        /* renamed from: c */
        public int f20963c;

        /* renamed from: d */
        public boolean f20964d;

        public a(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f20963c = -1;
            this.f20964d = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.State_android_id) {
                    this.f20961a = typedArrayObtainStyledAttributes.getResourceId(index, this.f20961a);
                } else if (index == C3711R.styleable.State_constraints) {
                    this.f20963c = typedArrayObtainStyledAttributes.getResourceId(index, this.f20963c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f20963c);
                    context.getResources().getResourceName(this.f20963c);
                    if ("layout".equals(resourceTypeName)) {
                        this.f20964d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m16130a(b bVar) {
            this.f20962b.add(bVar);
        }

        /* renamed from: b */
        public int m16131b(float f14, float f15) {
            for (int i14 = 0; i14 < this.f20962b.size(); i14++) {
                if (this.f20962b.get(i14).m16132a(f14, f15)) {
                    return i14;
                }
            }
            return -1;
        }
    }

    /* compiled from: StateSet.java */
    /* renamed from: androidx.constraintlayout.widget.f$b */
    public static class b {

        /* renamed from: a */
        public float f20965a;

        /* renamed from: b */
        public float f20966b;

        /* renamed from: c */
        public float f20967c;

        /* renamed from: d */
        public float f20968d;

        /* renamed from: e */
        public int f20969e;

        /* renamed from: f */
        public boolean f20970f;

        public b(Context context, XmlPullParser xmlPullParser) throws Resources.NotFoundException {
            this.f20965a = Float.NaN;
            this.f20966b = Float.NaN;
            this.f20967c = Float.NaN;
            this.f20968d = Float.NaN;
            this.f20969e = -1;
            this.f20970f = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.Variant_constraints) {
                    this.f20969e = typedArrayObtainStyledAttributes.getResourceId(index, this.f20969e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f20969e);
                    context.getResources().getResourceName(this.f20969e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f20970f = true;
                    }
                } else if (index == C3711R.styleable.Variant_region_heightLessThan) {
                    this.f20968d = typedArrayObtainStyledAttributes.getDimension(index, this.f20968d);
                } else if (index == C3711R.styleable.Variant_region_heightMoreThan) {
                    this.f20966b = typedArrayObtainStyledAttributes.getDimension(index, this.f20966b);
                } else if (index == C3711R.styleable.Variant_region_widthLessThan) {
                    this.f20967c = typedArrayObtainStyledAttributes.getDimension(index, this.f20967c);
                } else if (index == C3711R.styleable.Variant_region_widthMoreThan) {
                    this.f20965a = typedArrayObtainStyledAttributes.getDimension(index, this.f20965a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public boolean m16132a(float f14, float f15) {
            if (!Float.isNaN(this.f20965a) && f14 < this.f20965a) {
                return false;
            }
            if (!Float.isNaN(this.f20966b) && f15 < this.f20966b) {
                return false;
            }
            if (Float.isNaN(this.f20967c) || f14 <= this.f20967c) {
                return Float.isNaN(this.f20968d) || f15 <= this.f20968d;
            }
            return false;
        }
    }

    public C3717f(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        m16127b(context, xmlPullParser);
    }

    /* renamed from: a */
    public int m16126a(int i14, int i15, float f14, float f15) {
        a aVar = this.f20959d.get(i15);
        if (aVar == null) {
            return i15;
        }
        if (f14 != -1.0f && f15 != -1.0f) {
            Iterator<b> it = aVar.f20962b.iterator();
            b bVar = null;
            while (it.hasNext()) {
                b next = it.next();
                if (next.m16132a(f14, f15)) {
                    if (i14 != next.f20969e) {
                        bVar = next;
                    }
                }
            }
            return bVar != null ? bVar.f20969e : aVar.f20963c;
        }
        if (aVar.f20963c != i14) {
            Iterator<b> it4 = aVar.f20962b.iterator();
            while (it4.hasNext()) {
                if (i14 == it4.next().f20969e) {
                }
            }
            return aVar.f20963c;
        }
        return i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16127b(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r8 = this;
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r10)
            int[] r1 = androidx.constraintlayout.widget.C3711R.styleable.StateSet
            android.content.res.TypedArray r0 = r9.obtainStyledAttributes(r0, r1)
            int r1 = r0.getIndexCount()
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r1) goto L25
            int r4 = r0.getIndex(r3)
            int r5 = androidx.constraintlayout.widget.C3711R.styleable.StateSet_defaultState
            if (r4 != r5) goto L22
            int r5 = r8.f20956a
            int r4 = r0.getResourceId(r4, r5)
            r8.f20956a = r4
        L22:
            int r3 = r3 + 1
            goto L10
        L25:
            r0.recycle()
            int r0 = r10.getEventType()     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            r1 = 0
        L2d:
            r3 = 1
            if (r0 == r3) goto La8
            if (r0 == 0) goto L97
            java.lang.String r4 = "StateSet"
            r5 = 3
            r6 = 2
            if (r0 == r6) goto L48
            if (r0 == r5) goto L3c
            goto L9a
        L3c:
            java.lang.String r0 = r10.getName()     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            boolean r0 = r4.equals(r0)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            if (r0 == 0) goto L9a
            goto La8
        L48:
            java.lang.String r0 = r10.getName()     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            int r7 = r0.hashCode()     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            switch(r7) {
                case 80204913: goto L6f;
                case 1301459538: goto L65;
                case 1382829617: goto L5e;
                case 1901439077: goto L54;
                default: goto L53;
            }     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
        L53:
            goto L79
        L54:
            java.lang.String r3 = "Variant"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            if (r0 == 0) goto L79
            r3 = r5
            goto L7a
        L5e:
            boolean r0 = r0.equals(r4)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            if (r0 == 0) goto L79
            goto L7a
        L65:
            java.lang.String r3 = "LayoutDescription"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            if (r0 == 0) goto L79
            r3 = r2
            goto L7a
        L6f:
            java.lang.String r3 = "State"
            boolean r0 = r0.equals(r3)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            if (r0 == 0) goto L79
            r3 = r6
            goto L7a
        L79:
            r3 = -1
        L7a:
            if (r3 == r6) goto L8a
            if (r3 == r5) goto L7f
            goto L9a
        L7f:
            androidx.constraintlayout.widget.f$b r0 = new androidx.constraintlayout.widget.f$b     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            r0.<init>(r9, r10)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            if (r1 == 0) goto L9a
            r1.m16130a(r0)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            goto L9a
        L8a:
            androidx.constraintlayout.widget.f$a r1 = new androidx.constraintlayout.widget.f$a     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            r1.<init>(r9, r10)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            android.util.SparseArray<androidx.constraintlayout.widget.f$a> r0 = r8.f20959d     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            int r3 = r1.f20961a     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            r0.put(r3, r1)     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            goto L9a
        L97:
            r10.getName()     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
        L9a:
            int r0 = r10.next()     // Catch: java.io.IOException -> L9f org.xmlpull.v1.XmlPullParserException -> La4
            goto L2d
        L9f:
            r8 = move-exception
            r8.printStackTrace()
            goto La8
        La4:
            r8 = move-exception
            r8.printStackTrace()
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.C3717f.m16127b(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    /* renamed from: c */
    public int m16128c(int i14, int i15, int i16) {
        return m16129d(-1, i14, i15, i16);
    }

    /* renamed from: d */
    public int m16129d(int i14, int i15, float f14, float f15) {
        int iM16131b;
        if (i14 == i15) {
            a aVarValueAt = i15 == -1 ? this.f20959d.valueAt(0) : this.f20959d.get(this.f20957b);
            if (aVarValueAt == null) {
                return -1;
            }
            return ((this.f20958c == -1 || !aVarValueAt.f20962b.get(i14).m16132a(f14, f15)) && i14 != (iM16131b = aVarValueAt.m16131b(f14, f15))) ? iM16131b == -1 ? aVarValueAt.f20963c : aVarValueAt.f20962b.get(iM16131b).f20969e : i14;
        }
        a aVar = this.f20959d.get(i15);
        if (aVar == null) {
            return -1;
        }
        int iM16131b2 = aVar.m16131b(f14, f15);
        return iM16131b2 == -1 ? aVar.f20963c : aVar.f20962b.get(iM16131b2).f20969e;
    }
}
