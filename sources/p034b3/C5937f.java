package p034b3;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.C3728R;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: GradientColorInflaterCompat.java */
/* renamed from: b3.f */
/* loaded from: classes.dex */
public final class C5937f {
    /* renamed from: a */
    public static a m26612a(a aVar, int i14, int i15, boolean z14, int i16) {
        return aVar != null ? aVar : z14 ? new a(i14, i16, i15) : new a(i14, i15);
    }

    /* renamed from: b */
    public static Shader m26613b(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM26660q = C5942k.m26660q(resources, theme, attributeSet, C3728R.styleable.GradientColor);
        float fM26653j = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "startX", C3728R.styleable.GradientColor_android_startX, 0.0f);
        float fM26653j2 = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "startY", C3728R.styleable.GradientColor_android_startY, 0.0f);
        float fM26653j3 = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "endX", C3728R.styleable.GradientColor_android_endX, 0.0f);
        float fM26653j4 = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "endY", C3728R.styleable.GradientColor_android_endY, 0.0f);
        float fM26653j5 = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "centerX", C3728R.styleable.GradientColor_android_centerX, 0.0f);
        float fM26653j6 = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "centerY", C3728R.styleable.GradientColor_android_centerY, 0.0f);
        int iM26654k = C5942k.m26654k(typedArrayM26660q, xmlPullParser, "type", C3728R.styleable.GradientColor_android_type, 0);
        int iM26649f = C5942k.m26649f(typedArrayM26660q, xmlPullParser, "startColor", C3728R.styleable.GradientColor_android_startColor, 0);
        boolean zM26659p = C5942k.m26659p(xmlPullParser, "centerColor");
        int iM26649f2 = C5942k.m26649f(typedArrayM26660q, xmlPullParser, "centerColor", C3728R.styleable.GradientColor_android_centerColor, 0);
        int iM26649f3 = C5942k.m26649f(typedArrayM26660q, xmlPullParser, "endColor", C3728R.styleable.GradientColor_android_endColor, 0);
        int iM26654k2 = C5942k.m26654k(typedArrayM26660q, xmlPullParser, "tileMode", C3728R.styleable.GradientColor_android_tileMode, 0);
        float fM26653j7 = C5942k.m26653j(typedArrayM26660q, xmlPullParser, "gradientRadius", C3728R.styleable.GradientColor_android_gradientRadius, 0.0f);
        typedArrayM26660q.recycle();
        a aVarM26612a = m26612a(m26614c(resources, xmlPullParser, attributeSet, theme), iM26649f, iM26649f3, zM26659p, iM26649f2);
        if (iM26654k != 1) {
            return iM26654k != 2 ? new LinearGradient(fM26653j, fM26653j2, fM26653j3, fM26653j4, aVarM26612a.f31111a, aVarM26612a.f31112b, m26615d(iM26654k2)) : new SweepGradient(fM26653j5, fM26653j6, aVarM26612a.f31111a, aVarM26612a.f31112b);
        }
        if (fM26653j7 > 0.0f) {
            return new RadialGradient(fM26653j5, fM26653j6, fM26653j7, aVarM26612a.f31111a, aVarM26612a.f31112b, m26615d(iM26654k2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (r4.size() <= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        return new p034b3.C5937f.a(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        return null;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p034b3.C5937f.a m26614c(@androidx.annotation.NonNull android.content.res.Resources r8, @androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r9, @androidx.annotation.NonNull android.util.AttributeSet r10, android.content.res.Resources.Theme r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            int r0 = r9.getDepth()
            r1 = 1
            int r0 = r0 + r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 20
            r2.<init>(r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
        L12:
            int r3 = r9.next()
            if (r3 == r1) goto L85
            int r5 = r9.getDepth()
            if (r5 >= r0) goto L21
            r6 = 3
            if (r3 == r6) goto L85
        L21:
            r6 = 2
            if (r3 == r6) goto L25
            goto L12
        L25:
            if (r5 > r0) goto L12
            java.lang.String r3 = r9.getName()
            java.lang.String r5 = "item"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L12
        L34:
            int[] r3 = androidx.core.C3728R.styleable.GradientColorItem
            android.content.res.TypedArray r3 = p034b3.C5942k.m26660q(r8, r11, r10, r3)
            int r5 = androidx.core.C3728R.styleable.GradientColorItem_android_color
            boolean r5 = r3.hasValue(r5)
            int r6 = androidx.core.C3728R.styleable.GradientColorItem_android_offset
            boolean r6 = r3.hasValue(r6)
            if (r5 == 0) goto L6a
            if (r6 == 0) goto L6a
            int r5 = androidx.core.C3728R.styleable.GradientColorItem_android_color
            r6 = 0
            int r5 = r3.getColor(r5, r6)
            int r6 = androidx.core.C3728R.styleable.GradientColorItem_android_offset
            r7 = 0
            float r6 = r3.getFloat(r6, r7)
            r3.recycle()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r4.add(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r6)
            r2.add(r3)
            goto L12
        L6a:
            org.xmlpull.v1.XmlPullParserException r8 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.getPositionDescription()
            r10.append(r9)
            java.lang.String r9 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L85:
            int r8 = r4.size()
            if (r8 <= 0) goto L91
            b3.f$a r8 = new b3.f$a
            r8.<init>(r4, r2)
            return r8
        L91:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p034b3.C5937f.m26614c(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):b3.f$a");
    }

    /* renamed from: d */
    public static Shader.TileMode m26615d(int i14) {
        return i14 != 1 ? i14 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT;
    }

    /* compiled from: GradientColorInflaterCompat.java */
    /* renamed from: b3.f$a */
    public static final class a {

        /* renamed from: a */
        public final int[] f31111a;

        /* renamed from: b */
        public final float[] f31112b;

        public a(@NonNull List<Integer> list, @NonNull List<Float> list2) {
            int size = list.size();
            this.f31111a = new int[size];
            this.f31112b = new float[size];
            for (int i14 = 0; i14 < size; i14++) {
                this.f31111a[i14] = list.get(i14).intValue();
                this.f31112b[i14] = list2.get(i14).floatValue();
            }
        }

        public a(int i14, int i15) {
            this.f31111a = new int[]{i14, i15};
            this.f31112b = new float[]{0.0f, 1.0f};
        }

        public a(int i14, int i15, int i16) {
            this.f31111a = new int[]{i14, i15, i16};
            this.f31112b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
