package ze0;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.p482ws.RealWebSocket;
import ze0.C87144b;
import ze0.C87147e;
import ze0.C87149g;

/* compiled from: SVGAndroidRenderer.java */
/* renamed from: ze0.h */
/* loaded from: classes17.dex */
public class C87150h {

    /* renamed from: i */
    public static HashSet<String> f360570i;

    /* renamed from: a */
    public Canvas f360571a;

    /* renamed from: b */
    public float f360572b;

    /* renamed from: c */
    public C87149g f360573c;

    /* renamed from: d */
    public h f360574d;

    /* renamed from: e */
    public Stack<h> f360575e;

    /* renamed from: f */
    public Stack<C87149g.j0> f360576f;

    /* renamed from: g */
    public Stack<Matrix> f360577g;

    /* renamed from: h */
    public C87144b.q f360578h = null;

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f360579a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f360580b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f360581c;

        static {
            int[] iArr = new int[C87149g.e0.d.values().length];
            f360581c = iArr;
            try {
                iArr[C87149g.e0.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f360581c[C87149g.e0.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f360581c[C87149g.e0.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C87149g.e0.c.values().length];
            f360580b = iArr2;
            try {
                iArr2[C87149g.e0.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f360580b[C87149g.e0.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f360580b[C87149g.e0.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[C87147e.a.values().length];
            f360579a = iArr3;
            try {
                iArr3[C87147e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f360579a[C87147e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f360579a[C87147e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f360579a[C87147e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f360579a[C87147e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f360579a[C87147e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f360579a[C87147e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f360579a[C87147e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$b */
    public class b implements C87149g.x {

        /* renamed from: b */
        public float f360583b;

        /* renamed from: c */
        public float f360584c;

        /* renamed from: h */
        public boolean f360589h;

        /* renamed from: a */
        public List<c> f360582a = new ArrayList();

        /* renamed from: d */
        public c f360585d = null;

        /* renamed from: e */
        public boolean f360586e = false;

        /* renamed from: f */
        public boolean f360587f = true;

        /* renamed from: g */
        public int f360588g = -1;

        public b(C87149g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.m273590h(this);
            if (this.f360589h) {
                this.f360585d.m273699b(this.f360582a.get(this.f360588g));
                this.f360582a.set(this.f360588g, this.f360585d);
                this.f360589h = false;
            }
            c cVar = this.f360585d;
            if (cVar != null) {
                this.f360582a.add(cVar);
            }
        }

        @Override // ze0.C87149g.x
        /* renamed from: a */
        public void mo273583a(float f14, float f15) {
            if (this.f360589h) {
                this.f360585d.m273699b(this.f360582a.get(this.f360588g));
                this.f360582a.set(this.f360588g, this.f360585d);
                this.f360589h = false;
            }
            c cVar = this.f360585d;
            if (cVar != null) {
                this.f360582a.add(cVar);
            }
            this.f360583b = f14;
            this.f360584c = f15;
            this.f360585d = C87150h.this.new c(f14, f15, 0.0f, 0.0f);
            this.f360588g = this.f360582a.size();
        }

        @Override // ze0.C87149g.x
        /* renamed from: b */
        public void mo273584b(float f14, float f15) {
            this.f360585d.m273698a(f14, f15);
            this.f360582a.add(this.f360585d);
            C87150h c87150h = C87150h.this;
            c cVar = this.f360585d;
            this.f360585d = c87150h.new c(f14, f15, f14 - cVar.f360591a, f15 - cVar.f360592b);
            this.f360589h = false;
        }

        @Override // ze0.C87149g.x
        /* renamed from: c */
        public void mo273585c(float f14, float f15, float f16, float f17, float f18, float f19) {
            if (this.f360587f || this.f360586e) {
                this.f360585d.m273698a(f14, f15);
                this.f360582a.add(this.f360585d);
                this.f360586e = false;
            }
            this.f360585d = C87150h.this.new c(f18, f19, f18 - f16, f19 - f17);
            this.f360589h = false;
        }

        @Override // ze0.C87149g.x
        public void close() {
            this.f360582a.add(this.f360585d);
            mo273584b(this.f360583b, this.f360584c);
            this.f360589h = true;
        }

        @Override // ze0.C87149g.x
        /* renamed from: d */
        public void mo273586d(float f14, float f15, float f16, float f17) {
            this.f360585d.m273698a(f14, f15);
            this.f360582a.add(this.f360585d);
            this.f360585d = C87150h.this.new c(f16, f17, f16 - f14, f17 - f15);
            this.f360589h = false;
        }

        @Override // ze0.C87149g.x
        /* renamed from: e */
        public void mo273587e(float f14, float f15, float f16, boolean z14, boolean z15, float f17, float f18) {
            this.f360586e = true;
            this.f360587f = false;
            c cVar = this.f360585d;
            C87150h.m273603h(cVar.f360591a, cVar.f360592b, f14, f15, f16, z14, z15, f17, f18, this);
            this.f360587f = true;
            this.f360589h = false;
        }

        /* renamed from: f */
        public List<c> m273697f() {
            return this.f360582a;
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$c */
    public class c {

        /* renamed from: a */
        public float f360591a;

        /* renamed from: b */
        public float f360592b;

        /* renamed from: c */
        public float f360593c;

        /* renamed from: d */
        public float f360594d;

        /* renamed from: e */
        public boolean f360595e = false;

        public c(float f14, float f15, float f16, float f17) {
            this.f360593c = 0.0f;
            this.f360594d = 0.0f;
            this.f360591a = f14;
            this.f360592b = f15;
            double dSqrt = Math.sqrt((f16 * f16) + (f17 * f17));
            if (dSqrt != MapConstants.DEFAULT_COORDINATE) {
                this.f360593c = (float) (f16 / dSqrt);
                this.f360594d = (float) (f17 / dSqrt);
            }
        }

        /* renamed from: a */
        public void m273698a(float f14, float f15) {
            float f16 = f14 - this.f360591a;
            float f17 = f15 - this.f360592b;
            double dSqrt = Math.sqrt((f16 * f16) + (f17 * f17));
            if (dSqrt != MapConstants.DEFAULT_COORDINATE) {
                f16 = (float) (f16 / dSqrt);
                f17 = (float) (f17 / dSqrt);
            }
            float f18 = this.f360593c;
            if (f16 != (-f18) || f17 != (-this.f360594d)) {
                this.f360593c = f18 + f16;
                this.f360594d += f17;
            } else {
                this.f360595e = true;
                this.f360593c = -f17;
                this.f360594d = f16;
            }
        }

        /* renamed from: b */
        public void m273699b(c cVar) {
            float f14 = cVar.f360593c;
            float f15 = this.f360593c;
            if (f14 == (-f15)) {
                float f16 = cVar.f360594d;
                if (f16 == (-this.f360594d)) {
                    this.f360595e = true;
                    this.f360593c = -f16;
                    this.f360594d = cVar.f360593c;
                    return;
                }
            }
            this.f360593c = f15 + f14;
            this.f360594d += cVar.f360594d;
        }

        public String toString() {
            return "(" + this.f360591a + "," + this.f360592b + " " + this.f360593c + "," + this.f360594d + ")";
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$d */
    public class d implements C87149g.x {

        /* renamed from: a */
        public Path f360597a = new Path();

        /* renamed from: b */
        public float f360598b;

        /* renamed from: c */
        public float f360599c;

        public d(C87149g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.m273590h(this);
        }

        @Override // ze0.C87149g.x
        /* renamed from: a */
        public void mo273583a(float f14, float f15) {
            this.f360597a.moveTo(f14, f15);
            this.f360598b = f14;
            this.f360599c = f15;
        }

        @Override // ze0.C87149g.x
        /* renamed from: b */
        public void mo273584b(float f14, float f15) {
            this.f360597a.lineTo(f14, f15);
            this.f360598b = f14;
            this.f360599c = f15;
        }

        @Override // ze0.C87149g.x
        /* renamed from: c */
        public void mo273585c(float f14, float f15, float f16, float f17, float f18, float f19) {
            this.f360597a.cubicTo(f14, f15, f16, f17, f18, f19);
            this.f360598b = f18;
            this.f360599c = f19;
        }

        @Override // ze0.C87149g.x
        public void close() {
            this.f360597a.close();
        }

        @Override // ze0.C87149g.x
        /* renamed from: d */
        public void mo273586d(float f14, float f15, float f16, float f17) {
            this.f360597a.quadTo(f14, f15, f16, f17);
            this.f360598b = f16;
            this.f360599c = f17;
        }

        @Override // ze0.C87149g.x
        /* renamed from: e */
        public void mo273587e(float f14, float f15, float f16, boolean z14, boolean z15, float f17, float f18) {
            C87150h.m273603h(this.f360598b, this.f360599c, f14, f15, f16, z14, z15, f17, f18, this);
            this.f360598b = f17;
            this.f360599c = f18;
        }

        /* renamed from: f */
        public Path m273700f() {
            return this.f360597a;
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$e */
    public class e extends f {

        /* renamed from: e */
        public Path f360601e;

        public e(Path path, float f14, float f15) {
            super(f14, f15);
            this.f360601e = path;
        }

        @Override // ze0.C87150h.f, ze0.C87150h.j
        /* renamed from: b */
        public void mo273701b(String str) {
            String str2;
            if (C87150h.this.m273656Y0()) {
                if (C87150h.this.f360574d.f360611b) {
                    str2 = str;
                    C87150h.this.f360571a.drawTextOnPath(str2, this.f360601e, this.f360603b, this.f360604c, C87150h.this.f360574d.f360613d);
                } else {
                    str2 = str;
                }
                if (C87150h.this.f360574d.f360612c) {
                    C87150h.this.f360571a.drawTextOnPath(str2, this.f360601e, this.f360603b, this.f360604c, C87150h.this.f360574d.f360614e);
                }
            } else {
                str2 = str;
            }
            this.f360603b += C87150h.this.f360574d.f360613d.measureText(str2);
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$f */
    public class f extends j {

        /* renamed from: b */
        public float f360603b;

        /* renamed from: c */
        public float f360604c;

        public f(float f14, float f15) {
            super(C87150h.this, null);
            this.f360603b = f14;
            this.f360604c = f15;
        }

        @Override // ze0.C87150h.j
        /* renamed from: b */
        public void mo273701b(String str) {
            C87150h.m273608y("TextSequence render", new Object[0]);
            if (C87150h.this.m273656Y0()) {
                if (C87150h.this.f360574d.f360611b) {
                    C87150h.this.f360571a.drawText(str, this.f360603b, this.f360604c, C87150h.this.f360574d.f360613d);
                }
                if (C87150h.this.f360574d.f360612c) {
                    C87150h.this.f360571a.drawText(str, this.f360603b, this.f360604c, C87150h.this.f360574d.f360614e);
                }
            }
            this.f360603b += C87150h.this.f360574d.f360613d.measureText(str);
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$g */
    public class g extends j {

        /* renamed from: b */
        public float f360606b;

        /* renamed from: c */
        public float f360607c;

        /* renamed from: d */
        public Path f360608d;

        public g(float f14, float f15, Path path) {
            super(C87150h.this, null);
            this.f360606b = f14;
            this.f360607c = f15;
            this.f360608d = path;
        }

        @Override // ze0.C87150h.j
        /* renamed from: a */
        public boolean mo273702a(C87149g.y0 y0Var) {
            if (!(y0Var instanceof C87149g.z0)) {
                return true;
            }
            C87150h.m273595Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // ze0.C87150h.j
        /* renamed from: b */
        public void mo273701b(String str) {
            String str2;
            if (C87150h.this.m273656Y0()) {
                Path path = new Path();
                str2 = str;
                C87150h.this.f360574d.f360613d.getTextPath(str2, 0, str.length(), this.f360606b, this.f360607c, path);
                this.f360608d.addPath(path);
            } else {
                str2 = str;
            }
            this.f360606b += C87150h.this.f360574d.f360613d.measureText(str2);
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$i */
    public class i extends j {

        /* renamed from: b */
        public float f360619b;

        /* renamed from: c */
        public float f360620c;

        /* renamed from: d */
        public RectF f360621d;

        public i(float f14, float f15) {
            super(C87150h.this, null);
            this.f360621d = new RectF();
            this.f360619b = f14;
            this.f360620c = f15;
        }

        @Override // ze0.C87150h.j
        /* renamed from: a */
        public boolean mo273702a(C87149g.y0 y0Var) {
            if (!(y0Var instanceof C87149g.z0)) {
                return true;
            }
            C87149g.z0 z0Var = (C87149g.z0) y0Var;
            C87149g.n0 n0VarM273543s = y0Var.f360513a.m273543s(z0Var.f360567o);
            if (n0VarM273543s == null) {
                C87150h.m273593F("TextPath path reference '%s' not found", z0Var.f360567o);
                return false;
            }
            C87149g.v vVar = (C87149g.v) n0VarM273543s;
            Path pathM273700f = C87150h.this.new d(vVar.f360550o).m273700f();
            Matrix matrix = vVar.f360502n;
            if (matrix != null) {
                pathM273700f.transform(matrix);
            }
            RectF rectF = new RectF();
            pathM273700f.computeBounds(rectF, true);
            this.f360621d.union(rectF);
            return false;
        }

        @Override // ze0.C87150h.j
        /* renamed from: b */
        public void mo273701b(String str) {
            if (C87150h.this.m273656Y0()) {
                Rect rect = new Rect();
                C87150h.this.f360574d.f360613d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f360619b, this.f360620c);
                this.f360621d.union(rectF);
            }
            this.f360619b += C87150h.this.f360574d.f360613d.measureText(str);
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$j */
    public abstract class j {
        public j() {
        }

        /* renamed from: a */
        public boolean mo273702a(C87149g.y0 y0Var) {
            return true;
        }

        /* renamed from: b */
        public abstract void mo273701b(String str);

        public /* synthetic */ j(C87150h c87150h, a aVar) {
            this();
        }
    }

    public C87150h(Canvas canvas, float f14) {
        this.f360571a = canvas;
        this.f360572b = f14;
    }

    /* renamed from: F */
    public static void m273593F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* renamed from: V */
    public static synchronized void m273594V() {
        HashSet<String> hashSet = new HashSet<>();
        f360570i = hashSet;
        hashSet.add("Structure");
        f360570i.add("BasicStructure");
        f360570i.add("ConditionalProcessing");
        f360570i.add("Image");
        f360570i.add("Style");
        f360570i.add("ViewportAttribute");
        f360570i.add("Shape");
        f360570i.add("BasicText");
        f360570i.add("PaintAttribute");
        f360570i.add("BasicPaintAttribute");
        f360570i.add("OpacityAttribute");
        f360570i.add("BasicGraphicsAttribute");
        f360570i.add("Marker");
        f360570i.add("Gradient");
        f360570i.add("Pattern");
        f360570i.add("Clip");
        f360570i.add("BasicClip");
        f360570i.add("Mask");
        f360570i.add("View");
    }

    /* renamed from: Z0 */
    public static void m273595Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* renamed from: h */
    public static void m273603h(float f14, float f15, float f16, float f17, float f18, boolean z14, boolean z15, float f19, float f24, C87149g.x xVar) {
        if (f14 == f19 && f15 == f24) {
            return;
        }
        if (f16 == 0.0f || f17 == 0.0f) {
            xVar.mo273584b(f19, f24);
            return;
        }
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        double radians = Math.toRadians(f18 % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d14 = (f14 - f19) / 2.0d;
        double d15 = (f15 - f24) / 2.0d;
        double d16 = (dCos * d14) + (dSin * d15);
        double d17 = ((-dSin) * d14) + (dCos * d15);
        double d18 = fAbs * fAbs;
        double d19 = fAbs2 * fAbs2;
        double d24 = d16 * d16;
        double d25 = d17 * d17;
        double d26 = (d24 / d18) + (d25 / d19);
        if (d26 > 0.99999d) {
            double dSqrt = Math.sqrt(d26) * 1.00001d;
            fAbs = (float) (fAbs * dSqrt);
            fAbs2 = (float) (dSqrt * fAbs2);
            d18 = fAbs * fAbs;
            d19 = fAbs2 * fAbs2;
        }
        double d27 = z14 == z15 ? -1.0d : 1.0d;
        double d28 = d18 * d19;
        double d29 = d18 * d25;
        double d34 = d19 * d24;
        double d35 = ((d28 - d29) - d34) / (d29 + d34);
        if (d35 < MapConstants.DEFAULT_COORDINATE) {
            d35 = 0.0d;
        }
        double dSqrt2 = d27 * Math.sqrt(d35);
        double d36 = fAbs;
        double d37 = fAbs2;
        double d38 = ((d36 * d17) / d37) * dSqrt2;
        double d39 = (-((d37 * d16) / d36)) * dSqrt2;
        double d44 = ((f14 + f19) / 2.0d) + ((dCos * d38) - (dSin * d39));
        double d45 = ((f15 + f24) / 2.0d) + (dSin * d38) + (dCos * d39);
        double d46 = (d16 - d38) / d36;
        double d47 = (d17 - d39) / d37;
        double d48 = ((-d16) - d38) / d36;
        double d49 = ((-d17) - d39) / d37;
        double d54 = (d46 * d46) + (d47 * d47);
        double dAcos = (d47 < MapConstants.DEFAULT_COORDINATE ? -1.0d : 1.0d) * Math.acos(d46 / Math.sqrt(d54));
        double dM273605v = ((d46 * d49) - (d47 * d48) < MapConstants.DEFAULT_COORDINATE ? -1.0d : 1.0d) * m273605v(((d46 * d48) + (d47 * d49)) / Math.sqrt(d54 * ((d48 * d48) + (d49 * d49))));
        if (!z15 && dM273605v > MapConstants.DEFAULT_COORDINATE) {
            dM273605v -= 6.283185307179586d;
        } else if (z15 && dM273605v < MapConstants.DEFAULT_COORDINATE) {
            dM273605v += 6.283185307179586d;
        }
        float[] fArrM273604i = m273604i(dAcos % 6.283185307179586d, dM273605v % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f18);
        matrix.postTranslate((float) d44, (float) d45);
        matrix.mapPoints(fArrM273604i);
        fArrM273604i[fArrM273604i.length - 2] = f19;
        fArrM273604i[fArrM273604i.length - 1] = f24;
        for (int i14 = 0; i14 < fArrM273604i.length; i14 += 6) {
            xVar.mo273585c(fArrM273604i[i14], fArrM273604i[i14 + 1], fArrM273604i[i14 + 2], fArrM273604i[i14 + 3], fArrM273604i[i14 + 4], fArrM273604i[i14 + 5]);
        }
    }

    /* renamed from: i */
    public static float[] m273604i(double d14, double d15) {
        int iCeil = (int) Math.ceil((Math.abs(d15) * 2.0d) / 3.141592653589793d);
        double d16 = d15 / iCeil;
        double d17 = d16 / 2.0d;
        double dSin = (Math.sin(d17) * 1.3333333333333333d) / (Math.cos(d17) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i14 = 0;
        int i15 = 0;
        while (i14 < iCeil) {
            double d18 = d14 + (i14 * d16);
            double dCos = Math.cos(d18);
            double dSin2 = Math.sin(d18);
            float[] fArr2 = fArr;
            fArr2[i15] = (float) (dCos - (dSin * dSin2));
            fArr2[i15 + 1] = (float) (dSin2 + (dCos * dSin));
            double d19 = d18 + d16;
            double dCos2 = Math.cos(d19);
            double dSin3 = Math.sin(d19);
            fArr2[i15 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i15 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i16 = i15 + 5;
            fArr2[i15 + 4] = (float) dCos2;
            i15 += 6;
            fArr2[i16] = (float) dSin3;
            i14++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    /* renamed from: v */
    public static double m273605v(double d14) {
        if (d14 < -1.0d) {
            return 3.141592653589793d;
        }
        return d14 > 1.0d ? MapConstants.DEFAULT_COORDINATE : Math.acos(d14);
    }

    /* renamed from: w */
    public static int m273606w(float f14) {
        int i14 = (int) (f14 * 256.0f);
        if (i14 < 0) {
            return 0;
        }
        return i14 > 255 ? SuggestionResultType.REGION : i14;
    }

    /* renamed from: x */
    public static int m273607x(int i14, float f14) {
        int i15 = SuggestionResultType.REGION;
        int iRound = Math.round(((i14 >> 24) & SuggestionResultType.REGION) * f14);
        if (iRound < 0) {
            i15 = 0;
        } else if (iRound <= 255) {
            i15 = iRound;
        }
        return (i14 & 16777215) | (i15 << 24);
    }

    /* renamed from: A */
    public final boolean m273609A() {
        Boolean bool = this.f360574d.f360610a.f360392D;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: A0 */
    public final void m273610A0(C87149g.n0 n0Var) {
        if (n0Var instanceof C87149g.t) {
            return;
        }
        m273645S0();
        m273689u(n0Var);
        if (n0Var instanceof C87149g.f0) {
            m273693x0((C87149g.f0) n0Var);
        } else if (n0Var instanceof C87149g.e1) {
            m273618E0((C87149g.e1) n0Var);
        } else if (n0Var instanceof C87149g.s0) {
            m273612B0((C87149g.s0) n0Var);
        } else if (n0Var instanceof C87149g.m) {
            m273682q0((C87149g.m) n0Var);
        } else if (n0Var instanceof C87149g.o) {
            m273684r0((C87149g.o) n0Var);
        } else if (n0Var instanceof C87149g.v) {
            m273688t0((C87149g.v) n0Var);
        } else if (n0Var instanceof C87149g.b0) {
            m273692w0((C87149g.b0) n0Var);
        } else if (n0Var instanceof C87149g.d) {
            m273678o0((C87149g.d) n0Var);
        } else if (n0Var instanceof C87149g.i) {
            m273680p0((C87149g.i) n0Var);
        } else if (n0Var instanceof C87149g.q) {
            m273686s0((C87149g.q) n0Var);
        } else if (n0Var instanceof C87149g.a0) {
            m273691v0((C87149g.a0) n0Var);
        } else if (n0Var instanceof C87149g.z) {
            m273690u0((C87149g.z) n0Var);
        } else if (n0Var instanceof C87149g.w0) {
            m273616D0((C87149g.w0) n0Var);
        }
        m273643R0();
    }

    /* renamed from: B */
    public final void m273611B(C87149g.k0 k0Var, Path path) {
        C87149g.o0 o0Var = this.f360574d.f360610a.f360406e;
        if (o0Var instanceof C87149g.u) {
            C87149g.n0 n0VarM273543s = this.f360573c.m273543s(((C87149g.u) o0Var).f360546d);
            if (n0VarM273543s instanceof C87149g.y) {
                m273630L(k0Var, path, (C87149g.y) n0VarM273543s);
                return;
            }
        }
        this.f360571a.drawPath(path, this.f360574d.f360613d);
    }

    /* renamed from: B0 */
    public final void m273612B0(C87149g.s0 s0Var) {
        m273608y("Switch render", new Object[0]);
        m273652W0(this.f360574d, s0Var);
        if (m273609A()) {
            Matrix matrix = s0Var.f360508o;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            m273679p(s0Var);
            boolean zM273674m0 = m273674m0();
            m273629K0(s0Var);
            if (zM273674m0) {
                m273668j0(s0Var);
            }
            m273649U0(s0Var);
        }
    }

    /* renamed from: C */
    public final void m273613C(Path path) {
        h hVar = this.f360574d;
        if (hVar.f360610a.f360403O != C87149g.e0.i.NonScalingStroke) {
            this.f360571a.drawPath(path, hVar.f360614e);
            return;
        }
        Matrix matrix = this.f360571a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f360571a.setMatrix(new Matrix());
        Shader shader = this.f360574d.f360614e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f360571a.drawPath(path2, this.f360574d.f360614e);
        this.f360571a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    /* renamed from: C0 */
    public final void m273614C0(C87149g.t0 t0Var, C87149g.b bVar) {
        m273608y("Symbol render", new Object[0]);
        if (bVar.f360360c == 0.0f || bVar.f360361d == 0.0f) {
            return;
        }
        C87147e c87147e = t0Var.f360523o;
        if (c87147e == null) {
            c87147e = C87147e.f360317e;
        }
        m273652W0(this.f360574d, t0Var);
        h hVar = this.f360574d;
        hVar.f360615f = bVar;
        if (!hVar.f360610a.f360426y.booleanValue()) {
            C87149g.b bVar2 = this.f360574d.f360615f;
            m273637O0(bVar2.f360358a, bVar2.f360359b, bVar2.f360360c, bVar2.f360361d);
        }
        C87149g.b bVar3 = t0Var.f360539p;
        if (bVar3 != null) {
            this.f360571a.concat(m273677o(this.f360574d.f360615f, bVar3, c87147e));
            this.f360574d.f360616g = t0Var.f360539p;
        } else {
            Canvas canvas = this.f360571a;
            C87149g.b bVar4 = this.f360574d.f360615f;
            canvas.translate(bVar4.f360358a, bVar4.f360359b);
        }
        boolean zM273674m0 = m273674m0();
        m273619F0(t0Var, true);
        if (zM273674m0) {
            m273668j0(t0Var);
        }
        m273649U0(t0Var);
    }

    /* renamed from: D */
    public final float m273615D(float f14, float f15, float f16, float f17) {
        return (f14 * f16) + (f15 * f17);
    }

    /* renamed from: D0 */
    public final void m273616D0(C87149g.w0 w0Var) {
        m273608y("Text render", new Object[0]);
        m273652W0(this.f360574d, w0Var);
        if (m273609A()) {
            Matrix matrix = w0Var.f360557s;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            List<C87149g.p> list = w0Var.f360354o;
            float fM273578g = 0.0f;
            float fM273577f = (list == null || list.size() == 0) ? 0.0f : w0Var.f360354o.get(0).m273577f(this);
            List<C87149g.p> list2 = w0Var.f360355p;
            float fM273578g2 = (list2 == null || list2.size() == 0) ? 0.0f : w0Var.f360355p.get(0).m273578g(this);
            List<C87149g.p> list3 = w0Var.f360356q;
            float fM273577f2 = (list3 == null || list3.size() == 0) ? 0.0f : w0Var.f360356q.get(0).m273577f(this);
            List<C87149g.p> list4 = w0Var.f360357r;
            if (list4 != null && list4.size() != 0) {
                fM273578g = w0Var.f360357r.get(0).m273578g(this);
            }
            C87149g.e0.f fVarM273636O = m273636O();
            if (fVarM273636O != C87149g.e0.f.Start) {
                float fM273675n = m273675n(w0Var);
                if (fVarM273636O == C87149g.e0.f.Middle) {
                    fM273675n /= 2.0f;
                }
                fM273577f -= fM273675n;
            }
            if (w0Var.f360501h == null) {
                i iVar = new i(fM273577f, fM273578g2);
                m273617E(w0Var, iVar);
                RectF rectF = iVar.f360621d;
                w0Var.f360501h = new C87149g.b(rectF.left, rectF.top, rectF.width(), iVar.f360621d.height());
            }
            m273649U0(w0Var);
            m273683r(w0Var);
            m273679p(w0Var);
            boolean zM273674m0 = m273674m0();
            m273617E(w0Var, new f(fM273577f + fM273577f2, fM273578g2 + fM273578g));
            if (zM273674m0) {
                m273668j0(w0Var);
            }
        }
    }

    /* renamed from: E */
    public final void m273617E(C87149g.y0 y0Var, j jVar) {
        if (m273609A()) {
            Iterator<C87149g.n0> it = y0Var.f360477i.iterator();
            boolean z14 = true;
            while (it.hasNext()) {
                C87149g.n0 next = it.next();
                if (next instanceof C87149g.c1) {
                    jVar.mo273701b(m273647T0(((C87149g.c1) next).f360372c, z14, !it.hasNext()));
                } else {
                    m273672l0(next, jVar);
                }
                z14 = false;
            }
        }
    }

    /* renamed from: E0 */
    public final void m273618E0(C87149g.e1 e1Var) {
        m273608y("Use render", new Object[0]);
        C87149g.p pVar = e1Var.f360466s;
        if (pVar == null || !pVar.m273580i()) {
            C87149g.p pVar2 = e1Var.f360467t;
            if (pVar2 == null || !pVar2.m273580i()) {
                m273652W0(this.f360574d, e1Var);
                if (m273609A()) {
                    C87149g.n0 n0VarM273543s = e1Var.f360513a.m273543s(e1Var.f360463p);
                    if (n0VarM273543s == null) {
                        m273593F("Use reference '%s' not found", e1Var.f360463p);
                        return;
                    }
                    Matrix matrix = e1Var.f360508o;
                    if (matrix != null) {
                        this.f360571a.concat(matrix);
                    }
                    C87149g.p pVar3 = e1Var.f360464q;
                    float fM273577f = pVar3 != null ? pVar3.m273577f(this) : 0.0f;
                    C87149g.p pVar4 = e1Var.f360465r;
                    this.f360571a.translate(fM273577f, pVar4 != null ? pVar4.m273578g(this) : 0.0f);
                    m273679p(e1Var);
                    boolean zM273674m0 = m273674m0();
                    m273666i0(e1Var);
                    if (n0VarM273543s instanceof C87149g.f0) {
                        C87149g.b bVarM273663f0 = m273663f0(null, null, e1Var.f360466s, e1Var.f360467t);
                        m273645S0();
                        m273694y0((C87149g.f0) n0VarM273543s, bVarM273663f0);
                        m273643R0();
                    } else if (n0VarM273543s instanceof C87149g.t0) {
                        C87149g.p pVar5 = e1Var.f360466s;
                        if (pVar5 == null) {
                            pVar5 = new C87149g.p(100.0f, C87149g.d1.percent);
                        }
                        C87149g.p pVar6 = e1Var.f360467t;
                        if (pVar6 == null) {
                            pVar6 = new C87149g.p(100.0f, C87149g.d1.percent);
                        }
                        C87149g.b bVarM273663f02 = m273663f0(null, null, pVar5, pVar6);
                        m273645S0();
                        m273614C0((C87149g.t0) n0VarM273543s, bVarM273663f02);
                        m273643R0();
                    } else {
                        m273610A0(n0VarM273543s);
                    }
                    m273665h0();
                    if (zM273674m0) {
                        m273668j0(e1Var);
                    }
                    m273649U0(e1Var);
                }
            }
        }
    }

    /* renamed from: F0 */
    public final void m273619F0(C87149g.j0 j0Var, boolean z14) {
        if (z14) {
            m273666i0(j0Var);
        }
        Iterator<C87149g.n0> it = j0Var.mo273557c().iterator();
        while (it.hasNext()) {
            m273610A0(it.next());
        }
        if (z14) {
            m273665h0();
        }
    }

    /* renamed from: G */
    public final void m273620G(C87149g.y0 y0Var, StringBuilder sb4) {
        Iterator<C87149g.n0> it = y0Var.f360477i.iterator();
        boolean z14 = true;
        while (it.hasNext()) {
            C87149g.n0 next = it.next();
            if (next instanceof C87149g.y0) {
                m273620G((C87149g.y0) next, sb4);
            } else if (next instanceof C87149g.c1) {
                sb4.append(m273647T0(((C87149g.c1) next).f360372c, z14, !it.hasNext()));
            }
            z14 = false;
        }
    }

    /* renamed from: G0 */
    public void m273621G0(C87149g c87149g, C87148f c87148f) {
        C87149g.b bVar;
        C87147e c87147e;
        if (c87148f == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f360573c = c87149g;
        C87149g.f0 f0VarM273537m = c87149g.m273537m();
        if (f0VarM273537m == null) {
            m273595Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (c87148f.m273520e()) {
            C87149g.l0 l0VarM273535i = this.f360573c.m273535i(c87148f.f360344e);
            if (l0VarM273535i == null || !(l0VarM273535i instanceof C87149g.f1)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", c87148f.f360344e));
                return;
            }
            C87149g.f1 f1Var = (C87149g.f1) l0VarM273535i;
            bVar = f1Var.f360539p;
            if (bVar == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", c87148f.f360344e));
                return;
            }
            c87147e = f1Var.f360523o;
        } else {
            bVar = c87148f.m273521f() ? c87148f.f360343d : f0VarM273537m.f360539p;
            c87147e = c87148f.m273518c() ? c87148f.f360341b : f0VarM273537m.f360523o;
        }
        if (c87148f.m273517b()) {
            c87149g.m273527a(c87148f.f360340a);
        }
        if (c87148f.m273519d()) {
            C87144b.q qVar = new C87144b.q();
            this.f360578h = qVar;
            qVar.f360299a = c87149g.m273535i(c87148f.f360342c);
        }
        m273635N0();
        m273689u(f0VarM273537m);
        m273645S0();
        C87149g.b bVar2 = new C87149g.b(c87148f.f360345f);
        C87149g.p pVar = f0VarM273537m.f360473s;
        if (pVar != null) {
            bVar2.f360360c = pVar.m273576e(this, bVar2.f360360c);
        }
        C87149g.p pVar2 = f0VarM273537m.f360474t;
        if (pVar2 != null) {
            bVar2.f360361d = pVar2.m273576e(this, bVar2.f360361d);
        }
        m273696z0(f0VarM273537m, bVar2, bVar, c87147e);
        m273643R0();
        if (c87148f.m273517b()) {
            c87149g.m273528b();
        }
    }

    /* renamed from: H */
    public final void m273622H(C87149g.j jVar, String str) {
        C87149g.n0 n0VarM273543s = jVar.f360513a.m273543s(str);
        if (n0VarM273543s == null) {
            m273595Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(n0VarM273543s instanceof C87149g.j)) {
            m273593F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (n0VarM273543s == jVar) {
            m273593F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        C87149g.j jVar2 = (C87149g.j) n0VarM273543s;
        if (jVar.f360493i == null) {
            jVar.f360493i = jVar2.f360493i;
        }
        if (jVar.f360494j == null) {
            jVar.f360494j = jVar2.f360494j;
        }
        if (jVar.f360495k == null) {
            jVar.f360495k = jVar2.f360495k;
        }
        if (jVar.f360492h.isEmpty()) {
            jVar.f360492h = jVar2.f360492h;
        }
        try {
            if (jVar instanceof C87149g.m0) {
                m273624I((C87149g.m0) jVar, (C87149g.m0) n0VarM273543s);
            } else {
                m273626J((C87149g.q0) jVar, (C87149g.q0) n0VarM273543s);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = jVar2.f360496l;
        if (str2 != null) {
            m273622H(jVar, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0118  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m273623H0(ze0.C87149g.r r12, ze0.C87150h.c r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87150h.m273623H0(ze0.g$r, ze0.h$c):void");
    }

    /* renamed from: I */
    public final void m273624I(C87149g.m0 m0Var, C87149g.m0 m0Var2) {
        if (m0Var.f360509m == null) {
            m0Var.f360509m = m0Var2.f360509m;
        }
        if (m0Var.f360510n == null) {
            m0Var.f360510n = m0Var2.f360510n;
        }
        if (m0Var.f360511o == null) {
            m0Var.f360511o = m0Var2.f360511o;
        }
        if (m0Var.f360512p == null) {
            m0Var.f360512p = m0Var2.f360512p;
        }
    }

    /* renamed from: I0 */
    public final void m273625I0(C87149g.l lVar) {
        C87149g.r rVar;
        C87149g.r rVar2;
        C87149g.r rVar3;
        int size;
        C87149g.e0 e0Var = this.f360574d.f360610a;
        String str = e0Var.f360389A;
        if (str == null && e0Var.f360390B == null && e0Var.f360391C == null) {
            return;
        }
        if (str == null) {
            rVar = null;
        } else {
            C87149g.n0 n0VarM273543s = lVar.f360513a.m273543s(str);
            if (n0VarM273543s != null) {
                rVar = (C87149g.r) n0VarM273543s;
            } else {
                m273593F("Marker reference '%s' not found", this.f360574d.f360610a.f360389A);
                rVar = null;
            }
        }
        String str2 = this.f360574d.f360610a.f360390B;
        if (str2 == null) {
            rVar2 = null;
        } else {
            C87149g.n0 n0VarM273543s2 = lVar.f360513a.m273543s(str2);
            if (n0VarM273543s2 != null) {
                rVar2 = (C87149g.r) n0VarM273543s2;
            } else {
                m273593F("Marker reference '%s' not found", this.f360574d.f360610a.f360390B);
                rVar2 = null;
            }
        }
        String str3 = this.f360574d.f360610a.f360391C;
        if (str3 == null) {
            rVar3 = null;
        } else {
            C87149g.n0 n0VarM273543s3 = lVar.f360513a.m273543s(str3);
            if (n0VarM273543s3 != null) {
                rVar3 = (C87149g.r) n0VarM273543s3;
            } else {
                m273593F("Marker reference '%s' not found", this.f360574d.f360610a.f360391C);
                rVar3 = null;
            }
        }
        List<c> listM273697f = lVar instanceof C87149g.v ? new b(((C87149g.v) lVar).f360550o).m273697f() : lVar instanceof C87149g.q ? m273669k((C87149g.q) lVar) : m273671l((C87149g.z) lVar);
        if (listM273697f == null || (size = listM273697f.size()) == 0) {
            return;
        }
        C87149g.e0 e0Var2 = this.f360574d.f360610a;
        e0Var2.f360391C = null;
        e0Var2.f360390B = null;
        e0Var2.f360389A = null;
        if (rVar != null) {
            m273623H0(rVar, listM273697f.get(0));
        }
        if (rVar2 != null && listM273697f.size() > 2) {
            c cVarM273676n0 = listM273697f.get(0);
            c cVar = listM273697f.get(1);
            int i14 = 1;
            while (i14 < size - 1) {
                i14++;
                c cVar2 = listM273697f.get(i14);
                cVarM273676n0 = cVar.f360595e ? m273676n0(cVarM273676n0, cVar, cVar2) : cVar;
                m273623H0(rVar2, cVarM273676n0);
                cVar = cVar2;
            }
        }
        if (rVar3 != null) {
            m273623H0(rVar3, listM273697f.get(size - 1));
        }
    }

    /* renamed from: J */
    public final void m273626J(C87149g.q0 q0Var, C87149g.q0 q0Var2) {
        if (q0Var.f360528m == null) {
            q0Var.f360528m = q0Var2.f360528m;
        }
        if (q0Var.f360529n == null) {
            q0Var.f360529n = q0Var2.f360529n;
        }
        if (q0Var.f360530o == null) {
            q0Var.f360530o = q0Var2.f360530o;
        }
        if (q0Var.f360531p == null) {
            q0Var.f360531p = q0Var2.f360531p;
        }
        if (q0Var.f360532q == null) {
            q0Var.f360532q = q0Var2.f360532q;
        }
    }

    /* renamed from: J0 */
    public final void m273627J0(C87149g.s sVar, C87149g.k0 k0Var, C87149g.b bVar) {
        float fM273577f;
        float fM273578g;
        m273608y("Mask render", new Object[0]);
        Boolean bool = sVar.f360540o;
        if (bool == null || !bool.booleanValue()) {
            C87149g.p pVar = sVar.f360544s;
            float fM273576e = pVar != null ? pVar.m273576e(this, 1.0f) : 1.2f;
            C87149g.p pVar2 = sVar.f360545t;
            float fM273576e2 = pVar2 != null ? pVar2.m273576e(this, 1.0f) : 1.2f;
            fM273577f = fM273576e * bVar.f360360c;
            fM273578g = fM273576e2 * bVar.f360361d;
        } else {
            C87149g.p pVar3 = sVar.f360544s;
            fM273577f = pVar3 != null ? pVar3.m273577f(this) : bVar.f360360c;
            C87149g.p pVar4 = sVar.f360545t;
            fM273578g = pVar4 != null ? pVar4.m273578g(this) : bVar.f360361d;
        }
        if (fM273577f == 0.0f || fM273578g == 0.0f) {
            return;
        }
        m273645S0();
        h hVarM273632M = m273632M(sVar);
        this.f360574d = hVarM273632M;
        hVarM273632M.f360610a.f360417p = Float.valueOf(1.0f);
        boolean zM273674m0 = m273674m0();
        this.f360571a.save();
        Boolean bool2 = sVar.f360541p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f360571a.translate(bVar.f360358a, bVar.f360359b);
            this.f360571a.scale(bVar.f360360c, bVar.f360361d);
        }
        m273619F0(sVar, false);
        this.f360571a.restore();
        if (zM273674m0) {
            m273670k0(k0Var, bVar);
        }
        m273643R0();
    }

    /* renamed from: K */
    public final void m273628K(C87149g.y yVar, String str) {
        C87149g.n0 n0VarM273543s = yVar.f360513a.m273543s(str);
        if (n0VarM273543s == null) {
            m273595Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(n0VarM273543s instanceof C87149g.y)) {
            m273593F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (n0VarM273543s == yVar) {
            m273593F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        C87149g.y yVar2 = (C87149g.y) n0VarM273543s;
        if (yVar.f360558q == null) {
            yVar.f360558q = yVar2.f360558q;
        }
        if (yVar.f360559r == null) {
            yVar.f360559r = yVar2.f360559r;
        }
        if (yVar.f360560s == null) {
            yVar.f360560s = yVar2.f360560s;
        }
        if (yVar.f360561t == null) {
            yVar.f360561t = yVar2.f360561t;
        }
        if (yVar.f360562u == null) {
            yVar.f360562u = yVar2.f360562u;
        }
        if (yVar.f360563v == null) {
            yVar.f360563v = yVar2.f360563v;
        }
        if (yVar.f360564w == null) {
            yVar.f360564w = yVar2.f360564w;
        }
        if (yVar.f360477i.isEmpty()) {
            yVar.f360477i = yVar2.f360477i;
        }
        if (yVar.f360539p == null) {
            yVar.f360539p = yVar2.f360539p;
        }
        if (yVar.f360523o == null) {
            yVar.f360523o = yVar2.f360523o;
        }
        String str2 = yVar2.f360565x;
        if (str2 != null) {
            m273628K(yVar, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K0 */
    public final void m273629K0(C87149g.s0 s0Var) {
        Set<String> setMo273567h;
        String language = Locale.getDefault().getLanguage();
        C87149g.m273524k();
        for (C87149g.n0 n0Var : s0Var.mo273557c()) {
            if (n0Var instanceof C87149g.g0) {
                C87149g.g0 g0Var = (C87149g.g0) n0Var;
                if (g0Var.mo273563a() == null && ((setMo273567h = g0Var.mo273567h()) == null || (!setMo273567h.isEmpty() && setMo273567h.contains(language)))) {
                    Set<String> requiredFeatures = g0Var.getRequiredFeatures();
                    if (requiredFeatures != null) {
                        if (f360570i == null) {
                            m273594V();
                        }
                        if (requiredFeatures.isEmpty() || !f360570i.containsAll(requiredFeatures)) {
                        }
                    }
                    Set<String> setMo273566f = g0Var.mo273566f();
                    if (setMo273566f != null) {
                        setMo273566f.isEmpty();
                    } else {
                        Set<String> setMo273571m = g0Var.mo273571m();
                        if (setMo273571m == null) {
                            m273610A0(n0Var);
                            return;
                        }
                        setMo273571m.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x015a  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m273630L(ze0.C87149g.k0 r21, android.graphics.Path r22, ze0.C87149g.y r23) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87150h.m273630L(ze0.g$k0, android.graphics.Path, ze0.g$y):void");
    }

    /* renamed from: L0 */
    public final void m273631L0(C87149g.z0 z0Var) {
        m273608y("TextPath render", new Object[0]);
        m273652W0(this.f360574d, z0Var);
        if (m273609A() && m273656Y0()) {
            C87149g.n0 n0VarM273543s = z0Var.f360513a.m273543s(z0Var.f360567o);
            if (n0VarM273543s == null) {
                m273593F("TextPath reference '%s' not found", z0Var.f360567o);
                return;
            }
            C87149g.v vVar = (C87149g.v) n0VarM273543s;
            Path pathM273700f = new d(vVar.f360550o).m273700f();
            Matrix matrix = vVar.f360502n;
            if (matrix != null) {
                pathM273700f.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathM273700f, false);
            C87149g.p pVar = z0Var.f360568p;
            float fM273576e = pVar != null ? pVar.m273576e(this, pathMeasure.getLength()) : 0.0f;
            C87149g.e0.f fVarM273636O = m273636O();
            if (fVarM273636O != C87149g.e0.f.Start) {
                float fM273675n = m273675n(z0Var);
                if (fVarM273636O == C87149g.e0.f.Middle) {
                    fM273675n /= 2.0f;
                }
                fM273576e -= fM273675n;
            }
            m273683r((C87149g.k0) z0Var.mo273559d());
            boolean zM273674m0 = m273674m0();
            m273617E(z0Var, new e(pathM273700f, fM273576e, 0.0f));
            if (zM273674m0) {
                m273668j0(z0Var);
            }
        }
    }

    /* renamed from: M */
    public final h m273632M(C87149g.n0 n0Var) {
        h hVar = new h();
        m273650V0(hVar, C87149g.e0.m273560a());
        return m273634N(n0Var, hVar);
    }

    /* renamed from: M0 */
    public final boolean m273633M0() {
        return this.f360574d.f360610a.f360417p.floatValue() < 1.0f || this.f360574d.f360610a.f360398J != null;
    }

    /* renamed from: N */
    public final h m273634N(C87149g.n0 n0Var, h hVar) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (n0Var instanceof C87149g.l0) {
                arrayList.add(0, (C87149g.l0) n0Var);
            }
            Object obj = n0Var.f360514b;
            if (obj == null) {
                break;
            }
            n0Var = (C87149g.n0) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m273652W0(hVar, (C87149g.l0) it.next());
        }
        h hVar2 = this.f360574d;
        hVar.f360616g = hVar2.f360616g;
        hVar.f360615f = hVar2.f360615f;
        return hVar;
    }

    /* renamed from: N0 */
    public final void m273635N0() {
        this.f360574d = new h();
        this.f360575e = new Stack<>();
        m273650V0(this.f360574d, C87149g.e0.m273560a());
        h hVar = this.f360574d;
        hVar.f360615f = null;
        hVar.f360617h = false;
        this.f360575e.push(new h(hVar));
        this.f360577g = new Stack<>();
        this.f360576f = new Stack<>();
    }

    /* renamed from: O */
    public final C87149g.e0.f m273636O() {
        C87149g.e0.f fVar;
        C87149g.e0 e0Var = this.f360574d.f360610a;
        if (e0Var.f360424w == C87149g.e0.h.LTR || (fVar = e0Var.f360425x) == C87149g.e0.f.Middle) {
            return e0Var.f360425x;
        }
        C87149g.e0.f fVar2 = C87149g.e0.f.Start;
        return fVar == fVar2 ? C87149g.e0.f.End : fVar2;
    }

    /* renamed from: O0 */
    public final void m273637O0(float f14, float f15, float f16, float f17) {
        float fM273577f = f16 + f14;
        float fM273578g = f17 + f15;
        C87149g.c cVar = this.f360574d.f360610a.f360427z;
        if (cVar != null) {
            f14 += cVar.f360371d.m273577f(this);
            f15 += this.f360574d.f360610a.f360427z.f360368a.m273578g(this);
            fM273577f -= this.f360574d.f360610a.f360427z.f360369b.m273577f(this);
            fM273578g -= this.f360574d.f360610a.f360427z.f360370c.m273578g(this);
        }
        this.f360571a.clipRect(f14, f15, fM273577f, fM273578g);
    }

    /* renamed from: P */
    public final Path.FillType m273638P() {
        C87149g.e0.a aVar = this.f360574d.f360610a.f360397I;
        return (aVar == null || aVar != C87149g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* renamed from: P0 */
    public final void m273639P0(h hVar, boolean z14, C87149g.o0 o0Var) {
        int i14;
        C87149g.e0 e0Var = hVar.f360610a;
        float fFloatValue = (z14 ? e0Var.f360408g : e0Var.f360410i).floatValue();
        if (o0Var instanceof C87149g.f) {
            i14 = ((C87149g.f) o0Var).f360470d;
        } else if (!(o0Var instanceof C87149g.g)) {
            return;
        } else {
            i14 = hVar.f360610a.f360418q.f360470d;
        }
        int iM273607x = m273607x(i14, fFloatValue);
        if (z14) {
            hVar.f360613d.setColor(iM273607x);
        } else {
            hVar.f360614e.setColor(iM273607x);
        }
    }

    /* renamed from: Q */
    public float m273640Q() {
        return this.f360574d.f360613d.getTextSize();
    }

    /* renamed from: Q0 */
    public final void m273641Q0(boolean z14, C87149g.c0 c0Var) {
        if (z14) {
            if (m273651W(c0Var.f360505e, 2147483648L)) {
                h hVar = this.f360574d;
                C87149g.e0 e0Var = hVar.f360610a;
                C87149g.o0 o0Var = c0Var.f360505e.f360399K;
                e0Var.f360406e = o0Var;
                hVar.f360611b = o0Var != null;
            }
            if (m273651W(c0Var.f360505e, 4294967296L)) {
                this.f360574d.f360610a.f360408g = c0Var.f360505e.f360400L;
            }
            if (m273651W(c0Var.f360505e, 6442450944L)) {
                h hVar2 = this.f360574d;
                m273639P0(hVar2, z14, hVar2.f360610a.f360406e);
                return;
            }
            return;
        }
        if (m273651W(c0Var.f360505e, 2147483648L)) {
            h hVar3 = this.f360574d;
            C87149g.e0 e0Var2 = hVar3.f360610a;
            C87149g.o0 o0Var2 = c0Var.f360505e.f360399K;
            e0Var2.f360409h = o0Var2;
            hVar3.f360612c = o0Var2 != null;
        }
        if (m273651W(c0Var.f360505e, 4294967296L)) {
            this.f360574d.f360610a.f360410i = c0Var.f360505e.f360400L;
        }
        if (m273651W(c0Var.f360505e, 6442450944L)) {
            h hVar4 = this.f360574d;
            m273639P0(hVar4, z14, hVar4.f360610a.f360409h);
        }
    }

    /* renamed from: R */
    public float m273642R() {
        return this.f360574d.f360613d.getTextSize() / 2.0f;
    }

    /* renamed from: R0 */
    public final void m273643R0() {
        this.f360571a.restore();
        this.f360574d = this.f360575e.pop();
    }

    /* renamed from: S */
    public C87149g.b m273644S() {
        h hVar = this.f360574d;
        C87149g.b bVar = hVar.f360616g;
        return bVar != null ? bVar : hVar.f360615f;
    }

    /* renamed from: S0 */
    public final void m273645S0() {
        this.f360571a.save();
        this.f360575e.push(this.f360574d);
        this.f360574d = new h(this.f360574d);
    }

    /* renamed from: T */
    public float m273646T() {
        return this.f360572b;
    }

    /* renamed from: T0 */
    public final String m273647T0(String str, boolean z14, boolean z15) {
        if (this.f360574d.f360617h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z14) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z15) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    /* renamed from: U */
    public final Path.FillType m273648U() {
        C87149g.e0.a aVar = this.f360574d.f360610a.f360407f;
        return (aVar == null || aVar != C87149g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* renamed from: U0 */
    public final void m273649U0(C87149g.k0 k0Var) {
        if (k0Var.f360514b == null || k0Var.f360501h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.f360577g.peek().invert(matrix)) {
            C87149g.b bVar = k0Var.f360501h;
            float f14 = bVar.f360358a;
            float f15 = bVar.f360359b;
            float fM273553b = bVar.m273553b();
            C87149g.b bVar2 = k0Var.f360501h;
            float f16 = bVar2.f360359b;
            float fM273553b2 = bVar2.m273553b();
            float fM273554c = k0Var.f360501h.m273554c();
            C87149g.b bVar3 = k0Var.f360501h;
            float[] fArr = {f14, f15, fM273553b, f16, fM273553b2, fM273554c, bVar3.f360358a, bVar3.m273554c()};
            matrix.preConcat(this.f360571a.getMatrix());
            matrix.mapPoints(fArr);
            float f17 = fArr[0];
            float f18 = fArr[1];
            RectF rectF = new RectF(f17, f18, f17, f18);
            for (int i14 = 2; i14 <= 6; i14 += 2) {
                float f19 = fArr[i14];
                if (f19 < rectF.left) {
                    rectF.left = f19;
                }
                if (f19 > rectF.right) {
                    rectF.right = f19;
                }
                float f24 = fArr[i14 + 1];
                if (f24 < rectF.top) {
                    rectF.top = f24;
                }
                if (f24 > rectF.bottom) {
                    rectF.bottom = f24;
                }
            }
            C87149g.k0 k0Var2 = (C87149g.k0) this.f360576f.peek();
            C87149g.b bVar4 = k0Var2.f360501h;
            if (bVar4 == null) {
                k0Var2.f360501h = C87149g.b.m273552a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                bVar4.m273556e(C87149g.b.m273552a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    /* renamed from: V0 */
    public final void m273650V0(h hVar, C87149g.e0 e0Var) {
        if (m273651W(e0Var, 4096L)) {
            hVar.f360610a.f360418q = e0Var.f360418q;
        }
        if (m273651W(e0Var, 2048L)) {
            hVar.f360610a.f360417p = e0Var.f360417p;
        }
        if (m273651W(e0Var, 1L)) {
            hVar.f360610a.f360406e = e0Var.f360406e;
            C87149g.o0 o0Var = e0Var.f360406e;
            hVar.f360611b = (o0Var == null || o0Var == C87149g.f.f360469f) ? false : true;
        }
        if (m273651W(e0Var, 4L)) {
            hVar.f360610a.f360408g = e0Var.f360408g;
        }
        if (m273651W(e0Var, 6149L)) {
            m273639P0(hVar, true, hVar.f360610a.f360406e);
        }
        if (m273651W(e0Var, 2L)) {
            hVar.f360610a.f360407f = e0Var.f360407f;
        }
        if (m273651W(e0Var, 8L)) {
            hVar.f360610a.f360409h = e0Var.f360409h;
            C87149g.o0 o0Var2 = e0Var.f360409h;
            hVar.f360612c = (o0Var2 == null || o0Var2 == C87149g.f.f360469f) ? false : true;
        }
        if (m273651W(e0Var, 16L)) {
            hVar.f360610a.f360410i = e0Var.f360410i;
        }
        if (m273651W(e0Var, 6168L)) {
            m273639P0(hVar, false, hVar.f360610a.f360409h);
        }
        if (m273651W(e0Var, 34359738368L)) {
            hVar.f360610a.f360403O = e0Var.f360403O;
        }
        if (m273651W(e0Var, 32L)) {
            C87149g.e0 e0Var2 = hVar.f360610a;
            C87149g.p pVar = e0Var.f360411j;
            e0Var2.f360411j = pVar;
            hVar.f360614e.setStrokeWidth(pVar.m273575d(this));
        }
        if (m273651W(e0Var, 64L)) {
            hVar.f360610a.f360412k = e0Var.f360412k;
            int i14 = a.f360580b[e0Var.f360412k.ordinal()];
            if (i14 == 1) {
                hVar.f360614e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i14 == 2) {
                hVar.f360614e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i14 == 3) {
                hVar.f360614e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (m273651W(e0Var, 128L)) {
            hVar.f360610a.f360413l = e0Var.f360413l;
            int i15 = a.f360581c[e0Var.f360413l.ordinal()];
            if (i15 == 1) {
                hVar.f360614e.setStrokeJoin(Paint.Join.MITER);
            } else if (i15 == 2) {
                hVar.f360614e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i15 == 3) {
                hVar.f360614e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (m273651W(e0Var, 256L)) {
            hVar.f360610a.f360414m = e0Var.f360414m;
            hVar.f360614e.setStrokeMiter(e0Var.f360414m.floatValue());
        }
        if (m273651W(e0Var, 512L)) {
            hVar.f360610a.f360415n = e0Var.f360415n;
        }
        if (m273651W(e0Var, RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE)) {
            hVar.f360610a.f360416o = e0Var.f360416o;
        }
        Typeface typefaceM273687t = null;
        if (m273651W(e0Var, 1536L)) {
            C87149g.p[] pVarArr = hVar.f360610a.f360415n;
            if (pVarArr == null) {
                hVar.f360614e.setPathEffect(null);
            } else {
                int length = pVarArr.length;
                int i16 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i16];
                float f14 = 0.0f;
                for (int i17 = 0; i17 < i16; i17++) {
                    float fM273575d = hVar.f360610a.f360415n[i17 % length].m273575d(this);
                    fArr[i17] = fM273575d;
                    f14 += fM273575d;
                }
                if (f14 == 0.0f) {
                    hVar.f360614e.setPathEffect(null);
                } else {
                    float fM273575d2 = hVar.f360610a.f360416o.m273575d(this);
                    if (fM273575d2 < 0.0f) {
                        fM273575d2 = (fM273575d2 % f14) + f14;
                    }
                    hVar.f360614e.setPathEffect(new DashPathEffect(fArr, fM273575d2));
                }
            }
        }
        if (m273651W(e0Var, Http2Stream.EMIT_BUFFER_SIZE)) {
            float fM273640Q = m273640Q();
            hVar.f360610a.f360420s = e0Var.f360420s;
            hVar.f360613d.setTextSize(e0Var.f360420s.m273576e(this, fM273640Q));
            hVar.f360614e.setTextSize(e0Var.f360420s.m273576e(this, fM273640Q));
        }
        if (m273651W(e0Var, 8192L)) {
            hVar.f360610a.f360419r = e0Var.f360419r;
        }
        if (m273651W(e0Var, 32768L)) {
            if (e0Var.f360421t.intValue() == -1 && hVar.f360610a.f360421t.intValue() > 100) {
                C87149g.e0 e0Var3 = hVar.f360610a;
                e0Var3.f360421t = Integer.valueOf(e0Var3.f360421t.intValue() - 100);
            } else if (e0Var.f360421t.intValue() != 1 || hVar.f360610a.f360421t.intValue() >= 900) {
                hVar.f360610a.f360421t = e0Var.f360421t;
            } else {
                C87149g.e0 e0Var4 = hVar.f360610a;
                e0Var4.f360421t = Integer.valueOf(e0Var4.f360421t.intValue() + 100);
            }
        }
        if (m273651W(e0Var, 65536L)) {
            hVar.f360610a.f360422u = e0Var.f360422u;
        }
        if (m273651W(e0Var, 106496L)) {
            if (hVar.f360610a.f360419r != null && this.f360573c != null) {
                C87149g.m273524k();
                for (String str : hVar.f360610a.f360419r) {
                    C87149g.e0 e0Var5 = hVar.f360610a;
                    typefaceM273687t = m273687t(str, e0Var5.f360421t, e0Var5.f360422u);
                    if (typefaceM273687t != null) {
                        break;
                    }
                }
            }
            if (typefaceM273687t == null) {
                C87149g.e0 e0Var6 = hVar.f360610a;
                typefaceM273687t = m273687t("serif", e0Var6.f360421t, e0Var6.f360422u);
            }
            hVar.f360613d.setTypeface(typefaceM273687t);
            hVar.f360614e.setTypeface(typefaceM273687t);
        }
        if (m273651W(e0Var, 131072L)) {
            hVar.f360610a.f360423v = e0Var.f360423v;
            Paint paint = hVar.f360613d;
            C87149g.e0.g gVar = e0Var.f360423v;
            C87149g.e0.g gVar2 = C87149g.e0.g.LineThrough;
            paint.setStrikeThruText(gVar == gVar2);
            Paint paint2 = hVar.f360613d;
            C87149g.e0.g gVar3 = e0Var.f360423v;
            C87149g.e0.g gVar4 = C87149g.e0.g.Underline;
            paint2.setUnderlineText(gVar3 == gVar4);
            hVar.f360614e.setStrikeThruText(e0Var.f360423v == gVar2);
            hVar.f360614e.setUnderlineText(e0Var.f360423v == gVar4);
        }
        if (m273651W(e0Var, 68719476736L)) {
            hVar.f360610a.f360424w = e0Var.f360424w;
        }
        if (m273651W(e0Var, 262144L)) {
            hVar.f360610a.f360425x = e0Var.f360425x;
        }
        if (m273651W(e0Var, 524288L)) {
            hVar.f360610a.f360426y = e0Var.f360426y;
        }
        if (m273651W(e0Var, 2097152L)) {
            hVar.f360610a.f360389A = e0Var.f360389A;
        }
        if (m273651W(e0Var, 4194304L)) {
            hVar.f360610a.f360390B = e0Var.f360390B;
        }
        if (m273651W(e0Var, 8388608L)) {
            hVar.f360610a.f360391C = e0Var.f360391C;
        }
        if (m273651W(e0Var, 16777216L)) {
            hVar.f360610a.f360392D = e0Var.f360392D;
        }
        if (m273651W(e0Var, 33554432L)) {
            hVar.f360610a.f360393E = e0Var.f360393E;
        }
        if (m273651W(e0Var, 1048576L)) {
            hVar.f360610a.f360427z = e0Var.f360427z;
        }
        if (m273651W(e0Var, 268435456L)) {
            hVar.f360610a.f360396H = e0Var.f360396H;
        }
        if (m273651W(e0Var, 536870912L)) {
            hVar.f360610a.f360397I = e0Var.f360397I;
        }
        if (m273651W(e0Var, 1073741824L)) {
            hVar.f360610a.f360398J = e0Var.f360398J;
        }
        if (m273651W(e0Var, 67108864L)) {
            hVar.f360610a.f360394F = e0Var.f360394F;
        }
        if (m273651W(e0Var, 134217728L)) {
            hVar.f360610a.f360395G = e0Var.f360395G;
        }
        if (m273651W(e0Var, 8589934592L)) {
            hVar.f360610a.f360401M = e0Var.f360401M;
        }
        if (m273651W(e0Var, 17179869184L)) {
            hVar.f360610a.f360402N = e0Var.f360402N;
        }
        if (m273651W(e0Var, 137438953472L)) {
            hVar.f360610a.f360404P = e0Var.f360404P;
        }
    }

    /* renamed from: W */
    public final boolean m273651W(C87149g.e0 e0Var, long j14) {
        return (e0Var.f360405d & j14) != 0;
    }

    /* renamed from: W0 */
    public final void m273652W0(h hVar, C87149g.l0 l0Var) {
        hVar.f360610a.m273561c(l0Var.f360514b == null);
        C87149g.e0 e0Var = l0Var.f360505e;
        if (e0Var != null) {
            m273650V0(hVar, e0Var);
        }
        if (this.f360573c.m273538n()) {
            for (C87144b.p pVar : this.f360573c.m273530d()) {
                if (C87144b.m273465l(this.f360578h, pVar.f360296a, l0Var)) {
                    m273650V0(hVar, pVar.f360297b);
                }
            }
        }
        C87149g.e0 e0Var2 = l0Var.f360506f;
        if (e0Var2 != null) {
            m273650V0(hVar, e0Var2);
        }
    }

    /* renamed from: X */
    public final void m273653X(boolean z14, C87149g.b bVar, C87149g.m0 m0Var) {
        float fM273576e;
        float f14;
        float fM273576e2;
        float f15;
        String str = m0Var.f360496l;
        if (str != null) {
            m273622H(m0Var, str);
        }
        Boolean bool = m0Var.f360493i;
        int i14 = 0;
        boolean z15 = bool != null && bool.booleanValue();
        h hVar = this.f360574d;
        Paint paint = z14 ? hVar.f360613d : hVar.f360614e;
        if (z15) {
            C87149g.b bVarM273644S = m273644S();
            C87149g.p pVar = m0Var.f360509m;
            float fM273577f = pVar != null ? pVar.m273577f(this) : 0.0f;
            C87149g.p pVar2 = m0Var.f360510n;
            fM273576e = pVar2 != null ? pVar2.m273578g(this) : 0.0f;
            C87149g.p pVar3 = m0Var.f360511o;
            float fM273577f2 = pVar3 != null ? pVar3.m273577f(this) : bVarM273644S.f360360c;
            C87149g.p pVar4 = m0Var.f360512p;
            f15 = fM273577f2;
            f14 = fM273577f;
            fM273576e2 = pVar4 != null ? pVar4.m273578g(this) : 0.0f;
        } else {
            C87149g.p pVar5 = m0Var.f360509m;
            float fM273576e3 = pVar5 != null ? pVar5.m273576e(this, 1.0f) : 0.0f;
            C87149g.p pVar6 = m0Var.f360510n;
            fM273576e = pVar6 != null ? pVar6.m273576e(this, 1.0f) : 0.0f;
            C87149g.p pVar7 = m0Var.f360511o;
            float fM273576e4 = pVar7 != null ? pVar7.m273576e(this, 1.0f) : 1.0f;
            C87149g.p pVar8 = m0Var.f360512p;
            f14 = fM273576e3;
            fM273576e2 = pVar8 != null ? pVar8.m273576e(this, 1.0f) : 0.0f;
            f15 = fM273576e4;
        }
        float f16 = fM273576e;
        m273645S0();
        this.f360574d = m273632M(m0Var);
        Matrix matrix = new Matrix();
        if (!z15) {
            matrix.preTranslate(bVar.f360358a, bVar.f360359b);
            matrix.preScale(bVar.f360360c, bVar.f360361d);
        }
        Matrix matrix2 = m0Var.f360494j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m0Var.f360492h.size();
        if (size == 0) {
            m273643R0();
            if (z14) {
                this.f360574d.f360611b = false;
                return;
            } else {
                this.f360574d.f360612c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<C87149g.n0> it = m0Var.f360492h.iterator();
        float f17 = -1.0f;
        while (it.hasNext()) {
            C87149g.d0 d0Var = (C87149g.d0) it.next();
            Float f18 = d0Var.f360377h;
            float fFloatValue = f18 != null ? f18.floatValue() : 0.0f;
            if (i14 == 0 || fFloatValue >= f17) {
                fArr[i14] = fFloatValue;
                f17 = fFloatValue;
            } else {
                fArr[i14] = f17;
            }
            m273645S0();
            m273652W0(this.f360574d, d0Var);
            C87149g.e0 e0Var = this.f360574d.f360610a;
            C87149g.f fVar = (C87149g.f) e0Var.f360394F;
            if (fVar == null) {
                fVar = C87149g.f.f360468e;
            }
            iArr[i14] = m273607x(fVar.f360470d, e0Var.f360395G.floatValue());
            i14++;
            m273643R0();
        }
        if ((f14 == f15 && f16 == fM273576e2) || size == 1) {
            m273643R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        C87149g.k kVar = m0Var.f360495k;
        if (kVar != null) {
            if (kVar == C87149g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == C87149g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m273643R0();
        LinearGradient linearGradient = new LinearGradient(f14, f16, f15, fM273576e2, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(m273606w(this.f360574d.f360610a.f360408g.floatValue()));
    }

    /* renamed from: X0 */
    public final void m273654X0() {
        int iM273607x;
        C87149g.e0 e0Var = this.f360574d.f360610a;
        C87149g.o0 o0Var = e0Var.f360401M;
        if (o0Var instanceof C87149g.f) {
            iM273607x = ((C87149g.f) o0Var).f360470d;
        } else if (!(o0Var instanceof C87149g.g)) {
            return;
        } else {
            iM273607x = e0Var.f360418q.f360470d;
        }
        Float f14 = e0Var.f360402N;
        if (f14 != null) {
            iM273607x = m273607x(iM273607x, f14.floatValue());
        }
        this.f360571a.drawColor(iM273607x);
    }

    /* renamed from: Y */
    public final Path m273655Y(C87149g.d dVar) {
        C87149g.p pVar = dVar.f360374o;
        float fM273577f = pVar != null ? pVar.m273577f(this) : 0.0f;
        C87149g.p pVar2 = dVar.f360375p;
        float fM273578g = pVar2 != null ? pVar2.m273578g(this) : 0.0f;
        float fM273575d = dVar.f360376q.m273575d(this);
        float f14 = fM273577f - fM273575d;
        float f15 = fM273578g - fM273575d;
        float f16 = fM273577f + fM273575d;
        float f17 = fM273578g + fM273575d;
        if (dVar.f360501h == null) {
            float f18 = 2.0f * fM273575d;
            dVar.f360501h = new C87149g.b(f14, f15, f18, f18);
        }
        float f19 = fM273575d * 0.5522848f;
        Path path = new Path();
        path.moveTo(fM273577f, f15);
        float f24 = fM273577f + f19;
        float f25 = fM273578g - f19;
        path.cubicTo(f24, f15, f16, f25, f16, fM273578g);
        float f26 = fM273578g + f19;
        path.cubicTo(f16, f26, f24, f17, fM273577f, f17);
        float f27 = fM273577f - f19;
        path.cubicTo(f27, f17, f14, f26, f14, fM273578g);
        path.cubicTo(f14, f25, f27, f15, fM273577f, f15);
        path.close();
        return path;
    }

    /* renamed from: Y0 */
    public final boolean m273656Y0() {
        Boolean bool = this.f360574d.f360610a.f360393E;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* renamed from: Z */
    public final Path m273657Z(C87149g.i iVar) {
        C87149g.p pVar = iVar.f360483o;
        float fM273577f = pVar != null ? pVar.m273577f(this) : 0.0f;
        C87149g.p pVar2 = iVar.f360484p;
        float fM273578g = pVar2 != null ? pVar2.m273578g(this) : 0.0f;
        float fM273577f2 = iVar.f360485q.m273577f(this);
        float fM273578g2 = iVar.f360486r.m273578g(this);
        float f14 = fM273577f - fM273577f2;
        float f15 = fM273578g - fM273578g2;
        float f16 = fM273577f + fM273577f2;
        float f17 = fM273578g + fM273578g2;
        if (iVar.f360501h == null) {
            iVar.f360501h = new C87149g.b(f14, f15, fM273577f2 * 2.0f, 2.0f * fM273578g2);
        }
        float f18 = fM273577f2 * 0.5522848f;
        float f19 = fM273578g2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fM273577f, f15);
        float f24 = fM273577f + f18;
        float f25 = fM273578g - f19;
        path.cubicTo(f24, f15, f16, f25, f16, fM273578g);
        float f26 = fM273578g + f19;
        path.cubicTo(f16, f26, f24, f17, fM273577f, f17);
        float f27 = fM273577f - f18;
        path.cubicTo(f27, f17, f14, f26, f14, fM273578g);
        path.cubicTo(f14, f25, f27, f15, fM273577f, f15);
        path.close();
        return path;
    }

    /* renamed from: a0 */
    public final Path m273658a0(C87149g.q qVar) {
        C87149g.p pVar = qVar.f360524o;
        float fM273577f = pVar == null ? 0.0f : pVar.m273577f(this);
        C87149g.p pVar2 = qVar.f360525p;
        float fM273578g = pVar2 == null ? 0.0f : pVar2.m273578g(this);
        C87149g.p pVar3 = qVar.f360526q;
        float fM273577f2 = pVar3 == null ? 0.0f : pVar3.m273577f(this);
        C87149g.p pVar4 = qVar.f360527r;
        float fM273578g2 = pVar4 != null ? pVar4.m273578g(this) : 0.0f;
        if (qVar.f360501h == null) {
            qVar.f360501h = new C87149g.b(Math.min(fM273577f, fM273577f2), Math.min(fM273578g, fM273578g2), Math.abs(fM273577f2 - fM273577f), Math.abs(fM273578g2 - fM273578g));
        }
        Path path = new Path();
        path.moveTo(fM273577f, fM273578g);
        path.lineTo(fM273577f2, fM273578g2);
        return path;
    }

    /* renamed from: b0 */
    public final Path m273659b0(C87149g.z zVar) {
        Path path = new Path();
        float[] fArr = zVar.f360566o;
        path.moveTo(fArr[0], fArr[1]);
        int i14 = 2;
        while (true) {
            float[] fArr2 = zVar.f360566o;
            if (i14 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i14], fArr2[i14 + 1]);
            i14 += 2;
        }
        if (zVar instanceof C87149g.a0) {
            path.close();
        }
        if (zVar.f360501h == null) {
            zVar.f360501h = m273673m(path);
        }
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Path m273660c0(ze0.C87149g.b0 r20) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87150h.m273660c0(ze0.g$b0):android.graphics.Path");
    }

    /* renamed from: d0 */
    public final Path m273661d0(C87149g.w0 w0Var) {
        List<C87149g.p> list = w0Var.f360354o;
        float fM273578g = 0.0f;
        float fM273577f = (list == null || list.size() == 0) ? 0.0f : w0Var.f360354o.get(0).m273577f(this);
        List<C87149g.p> list2 = w0Var.f360355p;
        float fM273578g2 = (list2 == null || list2.size() == 0) ? 0.0f : w0Var.f360355p.get(0).m273578g(this);
        List<C87149g.p> list3 = w0Var.f360356q;
        float fM273577f2 = (list3 == null || list3.size() == 0) ? 0.0f : w0Var.f360356q.get(0).m273577f(this);
        List<C87149g.p> list4 = w0Var.f360357r;
        if (list4 != null && list4.size() != 0) {
            fM273578g = w0Var.f360357r.get(0).m273578g(this);
        }
        if (this.f360574d.f360610a.f360425x != C87149g.e0.f.Start) {
            float fM273675n = m273675n(w0Var);
            if (this.f360574d.f360610a.f360425x == C87149g.e0.f.Middle) {
                fM273675n /= 2.0f;
            }
            fM273577f -= fM273675n;
        }
        if (w0Var.f360501h == null) {
            i iVar = new i(fM273577f, fM273578g2);
            m273617E(w0Var, iVar);
            RectF rectF = iVar.f360621d;
            w0Var.f360501h = new C87149g.b(rectF.left, rectF.top, rectF.width(), iVar.f360621d.height());
        }
        Path path = new Path();
        m273617E(w0Var, new g(fM273577f + fM273577f2, fM273578g2 + fM273578g, path));
        return path;
    }

    /* renamed from: e0 */
    public final void m273662e0(boolean z14, C87149g.b bVar, C87149g.q0 q0Var) {
        float f14;
        float fM273576e;
        float f15;
        String str = q0Var.f360496l;
        if (str != null) {
            m273622H(q0Var, str);
        }
        Boolean bool = q0Var.f360493i;
        int i14 = 0;
        boolean z15 = bool != null && bool.booleanValue();
        h hVar = this.f360574d;
        Paint paint = z14 ? hVar.f360613d : hVar.f360614e;
        if (z15) {
            C87149g.p pVar = new C87149g.p(50.0f, C87149g.d1.percent);
            C87149g.p pVar2 = q0Var.f360528m;
            float fM273577f = pVar2 != null ? pVar2.m273577f(this) : pVar.m273577f(this);
            C87149g.p pVar3 = q0Var.f360529n;
            float fM273578g = pVar3 != null ? pVar3.m273578g(this) : pVar.m273578g(this);
            C87149g.p pVar4 = q0Var.f360530o;
            fM273576e = pVar4 != null ? pVar4.m273575d(this) : pVar.m273575d(this);
            f14 = fM273577f;
            f15 = fM273578g;
        } else {
            C87149g.p pVar5 = q0Var.f360528m;
            float fM273576e2 = pVar5 != null ? pVar5.m273576e(this, 1.0f) : 0.5f;
            C87149g.p pVar6 = q0Var.f360529n;
            float fM273576e3 = pVar6 != null ? pVar6.m273576e(this, 1.0f) : 0.5f;
            C87149g.p pVar7 = q0Var.f360530o;
            f14 = fM273576e2;
            fM273576e = pVar7 != null ? pVar7.m273576e(this, 1.0f) : 0.5f;
            f15 = fM273576e3;
        }
        m273645S0();
        this.f360574d = m273632M(q0Var);
        Matrix matrix = new Matrix();
        if (!z15) {
            matrix.preTranslate(bVar.f360358a, bVar.f360359b);
            matrix.preScale(bVar.f360360c, bVar.f360361d);
        }
        Matrix matrix2 = q0Var.f360494j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q0Var.f360492h.size();
        if (size == 0) {
            m273643R0();
            if (z14) {
                this.f360574d.f360611b = false;
                return;
            } else {
                this.f360574d.f360612c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<C87149g.n0> it = q0Var.f360492h.iterator();
        float f16 = -1.0f;
        while (it.hasNext()) {
            C87149g.d0 d0Var = (C87149g.d0) it.next();
            Float f17 = d0Var.f360377h;
            float fFloatValue = f17 != null ? f17.floatValue() : 0.0f;
            if (i14 == 0 || fFloatValue >= f16) {
                fArr[i14] = fFloatValue;
                f16 = fFloatValue;
            } else {
                fArr[i14] = f16;
            }
            m273645S0();
            m273652W0(this.f360574d, d0Var);
            C87149g.e0 e0Var = this.f360574d.f360610a;
            C87149g.f fVar = (C87149g.f) e0Var.f360394F;
            if (fVar == null) {
                fVar = C87149g.f.f360468e;
            }
            iArr[i14] = m273607x(fVar.f360470d, e0Var.f360395G.floatValue());
            i14++;
            m273643R0();
        }
        if (fM273576e == 0.0f || size == 1) {
            m273643R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        C87149g.k kVar = q0Var.f360495k;
        if (kVar != null) {
            if (kVar == C87149g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == C87149g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m273643R0();
        RadialGradient radialGradient = new RadialGradient(f14, f15, fM273576e, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(m273606w(this.f360574d.f360610a.f360408g.floatValue()));
    }

    /* renamed from: f0 */
    public final C87149g.b m273663f0(C87149g.p pVar, C87149g.p pVar2, C87149g.p pVar3, C87149g.p pVar4) {
        float fM273577f = pVar != null ? pVar.m273577f(this) : 0.0f;
        float fM273578g = pVar2 != null ? pVar2.m273578g(this) : 0.0f;
        C87149g.b bVarM273644S = m273644S();
        return new C87149g.b(fM273577f, fM273578g, pVar3 != null ? pVar3.m273577f(this) : bVarM273644S.f360360c, pVar4 != null ? pVar4.m273578g(this) : bVarM273644S.f360361d);
    }

    @TargetApi(19)
    /* renamed from: g0 */
    public final Path m273664g0(C87149g.k0 k0Var, boolean z14) {
        Path pathM273661d0;
        Path pathM273667j;
        this.f360575e.push(this.f360574d);
        h hVar = new h(this.f360574d);
        this.f360574d = hVar;
        m273652W0(hVar, k0Var);
        if (!m273609A() || !m273656Y0()) {
            this.f360574d = this.f360575e.pop();
            return null;
        }
        if (k0Var instanceof C87149g.e1) {
            if (!z14) {
                m273593F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            C87149g.e1 e1Var = (C87149g.e1) k0Var;
            C87149g.n0 n0VarM273543s = k0Var.f360513a.m273543s(e1Var.f360463p);
            if (n0VarM273543s == null) {
                m273593F("Use reference '%s' not found", e1Var.f360463p);
                this.f360574d = this.f360575e.pop();
                return null;
            }
            if (!(n0VarM273543s instanceof C87149g.k0)) {
                this.f360574d = this.f360575e.pop();
                return null;
            }
            pathM273661d0 = m273664g0((C87149g.k0) n0VarM273543s, false);
            if (pathM273661d0 == null) {
                return null;
            }
            if (e1Var.f360501h == null) {
                e1Var.f360501h = m273673m(pathM273661d0);
            }
            Matrix matrix = e1Var.f360508o;
            if (matrix != null) {
                pathM273661d0.transform(matrix);
            }
        } else if (k0Var instanceof C87149g.l) {
            C87149g.l lVar = (C87149g.l) k0Var;
            if (k0Var instanceof C87149g.v) {
                pathM273661d0 = new d(((C87149g.v) k0Var).f360550o).m273700f();
                if (k0Var.f360501h == null) {
                    k0Var.f360501h = m273673m(pathM273661d0);
                }
            } else {
                pathM273661d0 = k0Var instanceof C87149g.b0 ? m273660c0((C87149g.b0) k0Var) : k0Var instanceof C87149g.d ? m273655Y((C87149g.d) k0Var) : k0Var instanceof C87149g.i ? m273657Z((C87149g.i) k0Var) : k0Var instanceof C87149g.z ? m273659b0((C87149g.z) k0Var) : null;
            }
            if (pathM273661d0 == null) {
                return null;
            }
            if (lVar.f360501h == null) {
                lVar.f360501h = m273673m(pathM273661d0);
            }
            Matrix matrix2 = lVar.f360502n;
            if (matrix2 != null) {
                pathM273661d0.transform(matrix2);
            }
            pathM273661d0.setFillType(m273638P());
        } else {
            if (!(k0Var instanceof C87149g.w0)) {
                m273593F("Invalid %s element found in clipPath definition", k0Var.mo273551n());
                return null;
            }
            C87149g.w0 w0Var = (C87149g.w0) k0Var;
            pathM273661d0 = m273661d0(w0Var);
            if (pathM273661d0 == null) {
                return null;
            }
            Matrix matrix3 = w0Var.f360557s;
            if (matrix3 != null) {
                pathM273661d0.transform(matrix3);
            }
            pathM273661d0.setFillType(m273638P());
        }
        if (this.f360574d.f360610a.f360396H != null && (pathM273667j = m273667j(k0Var, k0Var.f360501h)) != null) {
            pathM273661d0.op(pathM273667j, Path.Op.INTERSECT);
        }
        this.f360574d = this.f360575e.pop();
        return pathM273661d0;
    }

    /* renamed from: h0 */
    public final void m273665h0() {
        this.f360576f.pop();
        this.f360577g.pop();
    }

    /* renamed from: i0 */
    public final void m273666i0(C87149g.j0 j0Var) {
        this.f360576f.push(j0Var);
        this.f360577g.push(this.f360571a.getMatrix());
    }

    @TargetApi(19)
    /* renamed from: j */
    public final Path m273667j(C87149g.k0 k0Var, C87149g.b bVar) {
        Path pathM273664g0;
        C87149g.n0 n0VarM273543s = k0Var.f360513a.m273543s(this.f360574d.f360610a.f360396H);
        if (n0VarM273543s == null) {
            m273593F("ClipPath reference '%s' not found", this.f360574d.f360610a.f360396H);
            return null;
        }
        C87149g.e eVar = (C87149g.e) n0VarM273543s;
        this.f360575e.push(this.f360574d);
        this.f360574d = m273632M(eVar);
        Boolean bool = eVar.f360388p;
        boolean z14 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z14) {
            matrix.preTranslate(bVar.f360358a, bVar.f360359b);
            matrix.preScale(bVar.f360360c, bVar.f360361d);
        }
        Matrix matrix2 = eVar.f360508o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (C87149g.n0 n0Var : eVar.f360477i) {
            if ((n0Var instanceof C87149g.k0) && (pathM273664g0 = m273664g0((C87149g.k0) n0Var, true)) != null) {
                path.op(pathM273664g0, Path.Op.UNION);
            }
        }
        if (this.f360574d.f360610a.f360396H != null) {
            if (eVar.f360501h == null) {
                eVar.f360501h = m273673m(path);
            }
            Path pathM273667j = m273667j(eVar, eVar.f360501h);
            if (pathM273667j != null) {
                path.op(pathM273667j, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f360574d = this.f360575e.pop();
        return path;
    }

    /* renamed from: j0 */
    public final void m273668j0(C87149g.k0 k0Var) {
        m273670k0(k0Var, k0Var.f360501h);
    }

    /* renamed from: k */
    public final List<c> m273669k(C87149g.q qVar) {
        C87149g.p pVar = qVar.f360524o;
        float fM273577f = pVar != null ? pVar.m273577f(this) : 0.0f;
        C87149g.p pVar2 = qVar.f360525p;
        float fM273578g = pVar2 != null ? pVar2.m273578g(this) : 0.0f;
        C87149g.p pVar3 = qVar.f360526q;
        float fM273577f2 = pVar3 != null ? pVar3.m273577f(this) : 0.0f;
        C87149g.p pVar4 = qVar.f360527r;
        float fM273578g2 = pVar4 != null ? pVar4.m273578g(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f14 = fM273577f2 - fM273577f;
        float f15 = fM273578g2 - fM273578g;
        arrayList.add(new c(fM273577f, fM273578g, f14, f15));
        arrayList.add(new c(fM273577f2, fM273578g2, f14, f15));
        return arrayList;
    }

    /* renamed from: k0 */
    public final void m273670k0(C87149g.k0 k0Var, C87149g.b bVar) {
        if (this.f360574d.f360610a.f360398J != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f360571a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f360571a.saveLayer(null, paint2, 31);
            C87149g.s sVar = (C87149g.s) this.f360573c.m273543s(this.f360574d.f360610a.f360398J);
            m273627J0(sVar, k0Var, bVar);
            this.f360571a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f360571a.saveLayer(null, paint3, 31);
            m273627J0(sVar, k0Var, bVar);
            this.f360571a.restore();
            this.f360571a.restore();
        }
        m273643R0();
    }

    /* renamed from: l */
    public final List<c> m273671l(C87149g.z zVar) {
        int length = zVar.f360566o.length;
        int i14 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = zVar.f360566o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (i14 < length) {
            float[] fArr2 = zVar.f360566o;
            float f16 = fArr2[i14];
            float f17 = fArr2[i14 + 1];
            cVar.m273698a(f16, f17);
            arrayList.add(cVar);
            i14 += 2;
            cVar = new c(f16, f17, f16 - cVar.f360591a, f17 - cVar.f360592b);
            f14 = f16;
            f15 = f17;
        }
        if (!(zVar instanceof C87149g.a0)) {
            arrayList.add(cVar);
            return arrayList;
        }
        float[] fArr3 = zVar.f360566o;
        float f18 = fArr3[0];
        if (f14 != f18) {
            float f19 = fArr3[1];
            if (f15 != f19) {
                cVar.m273698a(f18, f19);
                arrayList.add(cVar);
                c cVar2 = new c(f18, f19, f18 - cVar.f360591a, f19 - cVar.f360592b);
                cVar2.m273699b((c) arrayList.get(0));
                arrayList.add(cVar2);
                arrayList.set(0, cVar2);
            }
        }
        return arrayList;
    }

    /* renamed from: l0 */
    public final void m273672l0(C87149g.n0 n0Var, j jVar) {
        float f14;
        float fM273578g;
        float fM273577f;
        C87149g.e0.f fVarM273636O;
        if (jVar.mo273702a((C87149g.y0) n0Var)) {
            if (n0Var instanceof C87149g.z0) {
                m273645S0();
                m273631L0((C87149g.z0) n0Var);
                m273643R0();
                return;
            }
            if (!(n0Var instanceof C87149g.v0)) {
                if (n0Var instanceof C87149g.u0) {
                    m273645S0();
                    C87149g.u0 u0Var = (C87149g.u0) n0Var;
                    m273652W0(this.f360574d, u0Var);
                    if (m273609A()) {
                        m273683r((C87149g.k0) u0Var.mo273559d());
                        C87149g.n0 n0VarM273543s = n0Var.f360513a.m273543s(u0Var.f360548o);
                        if (n0VarM273543s == null || !(n0VarM273543s instanceof C87149g.y0)) {
                            m273593F("Tref reference '%s' not found", u0Var.f360548o);
                        } else {
                            StringBuilder sb4 = new StringBuilder();
                            m273620G((C87149g.y0) n0VarM273543s, sb4);
                            if (sb4.length() > 0) {
                                jVar.mo273701b(sb4.toString());
                            }
                        }
                    }
                    m273643R0();
                    return;
                }
                return;
            }
            m273608y("TSpan render", new Object[0]);
            m273645S0();
            C87149g.v0 v0Var = (C87149g.v0) n0Var;
            m273652W0(this.f360574d, v0Var);
            if (m273609A()) {
                List<C87149g.p> list = v0Var.f360354o;
                boolean z14 = list != null && list.size() > 0;
                boolean z15 = jVar instanceof f;
                float fM273578g2 = 0.0f;
                if (z15) {
                    float fM273577f2 = !z14 ? ((f) jVar).f360603b : v0Var.f360354o.get(0).m273577f(this);
                    List<C87149g.p> list2 = v0Var.f360355p;
                    fM273578g = (list2 == null || list2.size() == 0) ? ((f) jVar).f360604c : v0Var.f360355p.get(0).m273578g(this);
                    List<C87149g.p> list3 = v0Var.f360356q;
                    fM273577f = (list3 == null || list3.size() == 0) ? 0.0f : v0Var.f360356q.get(0).m273577f(this);
                    List<C87149g.p> list4 = v0Var.f360357r;
                    if (list4 != null && list4.size() != 0) {
                        fM273578g2 = v0Var.f360357r.get(0).m273578g(this);
                    }
                    f14 = fM273578g2;
                    fM273578g2 = fM273577f2;
                } else {
                    f14 = 0.0f;
                    fM273578g = 0.0f;
                    fM273577f = 0.0f;
                }
                if (z14 && (fVarM273636O = m273636O()) != C87149g.e0.f.Start) {
                    float fM273675n = m273675n(v0Var);
                    if (fVarM273636O == C87149g.e0.f.Middle) {
                        fM273675n /= 2.0f;
                    }
                    fM273578g2 -= fM273675n;
                }
                m273683r((C87149g.k0) v0Var.mo273559d());
                if (z15) {
                    f fVar = (f) jVar;
                    fVar.f360603b = fM273578g2 + fM273577f;
                    fVar.f360604c = fM273578g + f14;
                }
                boolean zM273674m0 = m273674m0();
                m273617E(v0Var, jVar);
                if (zM273674m0) {
                    m273668j0(v0Var);
                }
            }
            m273643R0();
        }
    }

    /* renamed from: m */
    public final C87149g.b m273673m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new C87149g.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* renamed from: m0 */
    public final boolean m273674m0() {
        C87149g.n0 n0VarM273543s;
        if (!m273633M0()) {
            return false;
        }
        this.f360571a.saveLayerAlpha(null, m273606w(this.f360574d.f360610a.f360417p.floatValue()), 31);
        this.f360575e.push(this.f360574d);
        h hVar = new h(this.f360574d);
        this.f360574d = hVar;
        String str = hVar.f360610a.f360398J;
        if (str != null && ((n0VarM273543s = this.f360573c.m273543s(str)) == null || !(n0VarM273543s instanceof C87149g.s))) {
            m273593F("Mask reference '%s' not found", this.f360574d.f360610a.f360398J);
            this.f360574d.f360610a.f360398J = null;
        }
        return true;
    }

    /* renamed from: n */
    public final float m273675n(C87149g.y0 y0Var) {
        k kVar = new k(this, null);
        m273617E(y0Var, kVar);
        return kVar.f360624b;
    }

    /* renamed from: n0 */
    public final c m273676n0(c cVar, c cVar2, c cVar3) {
        float fM273615D = m273615D(cVar2.f360593c, cVar2.f360594d, cVar2.f360591a - cVar.f360591a, cVar2.f360592b - cVar.f360592b);
        if (fM273615D == 0.0f) {
            fM273615D = m273615D(cVar2.f360593c, cVar2.f360594d, cVar3.f360591a - cVar2.f360591a, cVar3.f360592b - cVar2.f360592b);
        }
        if (fM273615D > 0.0f || (fM273615D == 0.0f && (cVar2.f360593c > 0.0f || cVar2.f360594d >= 0.0f))) {
            return cVar2;
        }
        cVar2.f360593c = -cVar2.f360593c;
        cVar2.f360594d = -cVar2.f360594d;
        return cVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r11 != 8) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Matrix m273677o(ze0.C87149g.b r9, ze0.C87149g.b r10, ze0.C87147e r11) {
        /*
            r8 = this;
            android.graphics.Matrix r8 = new android.graphics.Matrix
            r8.<init>()
            if (r11 == 0) goto L9d
            ze0.e$a r0 = r11.m273514a()
            if (r0 != 0) goto Lf
            goto L9d
        Lf:
            float r0 = r9.f360360c
            float r1 = r10.f360360c
            float r0 = r0 / r1
            float r1 = r9.f360361d
            float r2 = r10.f360361d
            float r1 = r1 / r2
            float r2 = r10.f360358a
            float r2 = -r2
            float r3 = r10.f360359b
            float r3 = -r3
            ze0.e r4 = ze0.C87147e.f360316d
            boolean r4 = r11.equals(r4)
            if (r4 == 0) goto L35
            float r10 = r9.f360358a
            float r9 = r9.f360359b
            r8.preTranslate(r10, r9)
            r8.preScale(r0, r1)
            r8.preTranslate(r2, r3)
            return r8
        L35:
            ze0.e$b r4 = r11.m273515b()
            ze0.e$b r5 = ze0.C87147e.b.slice
            if (r4 != r5) goto L42
            float r0 = java.lang.Math.max(r0, r1)
            goto L46
        L42:
            float r0 = java.lang.Math.min(r0, r1)
        L46:
            float r1 = r9.f360360c
            float r1 = r1 / r0
            float r4 = r9.f360361d
            float r4 = r4 / r0
            int[] r5 = ze0.C87150h.a.f360579a
            ze0.e$a r6 = r11.m273514a()
            int r6 = r6.ordinal()
            r6 = r5[r6]
            r7 = 1073741824(0x40000000, float:2.0)
            switch(r6) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L5e;
                case 5: goto L5e;
                case 6: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L68
        L5e:
            float r6 = r10.f360360c
            float r6 = r6 - r1
        L61:
            float r2 = r2 - r6
            goto L68
        L63:
            float r6 = r10.f360360c
            float r6 = r6 - r1
            float r6 = r6 / r7
            goto L61
        L68:
            ze0.e$a r11 = r11.m273514a()
            int r11 = r11.ordinal()
            r11 = r5[r11]
            r1 = 2
            if (r11 == r1) goto L8b
            r1 = 3
            if (r11 == r1) goto L86
            r1 = 5
            if (r11 == r1) goto L8b
            r1 = 6
            if (r11 == r1) goto L86
            r1 = 7
            if (r11 == r1) goto L8b
            r1 = 8
            if (r11 == r1) goto L86
            goto L90
        L86:
            float r10 = r10.f360361d
            float r10 = r10 - r4
        L89:
            float r3 = r3 - r10
            goto L90
        L8b:
            float r10 = r10.f360361d
            float r10 = r10 - r4
            float r10 = r10 / r7
            goto L89
        L90:
            float r10 = r9.f360358a
            float r9 = r9.f360359b
            r8.preTranslate(r10, r9)
            r8.preScale(r0, r0)
            r8.preTranslate(r2, r3)
        L9d:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87150h.m273677o(ze0.g$b, ze0.g$b, ze0.e):android.graphics.Matrix");
    }

    /* renamed from: o0 */
    public final void m273678o0(C87149g.d dVar) {
        m273608y("Circle render", new Object[0]);
        C87149g.p pVar = dVar.f360376q;
        if (pVar == null || pVar.m273580i()) {
            return;
        }
        m273652W0(this.f360574d, dVar);
        if (m273609A() && m273656Y0()) {
            Matrix matrix = dVar.f360502n;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            Path pathM273655Y = m273655Y(dVar);
            m273649U0(dVar);
            m273683r(dVar);
            m273679p(dVar);
            boolean zM273674m0 = m273674m0();
            if (this.f360574d.f360611b) {
                m273611B(dVar, pathM273655Y);
            }
            if (this.f360574d.f360612c) {
                m273613C(pathM273655Y);
            }
            if (zM273674m0) {
                m273668j0(dVar);
            }
        }
    }

    /* renamed from: p */
    public final void m273679p(C87149g.k0 k0Var) {
        m273681q(k0Var, k0Var.f360501h);
    }

    /* renamed from: p0 */
    public final void m273680p0(C87149g.i iVar) {
        m273608y("Ellipse render", new Object[0]);
        C87149g.p pVar = iVar.f360485q;
        if (pVar == null || iVar.f360486r == null || pVar.m273580i() || iVar.f360486r.m273580i()) {
            return;
        }
        m273652W0(this.f360574d, iVar);
        if (m273609A() && m273656Y0()) {
            Matrix matrix = iVar.f360502n;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            Path pathM273657Z = m273657Z(iVar);
            m273649U0(iVar);
            m273683r(iVar);
            m273679p(iVar);
            boolean zM273674m0 = m273674m0();
            if (this.f360574d.f360611b) {
                m273611B(iVar, pathM273657Z);
            }
            if (this.f360574d.f360612c) {
                m273613C(pathM273657Z);
            }
            if (zM273674m0) {
                m273668j0(iVar);
            }
        }
    }

    /* renamed from: q */
    public final void m273681q(C87149g.k0 k0Var, C87149g.b bVar) {
        Path pathM273667j;
        if (this.f360574d.f360610a.f360396H == null || (pathM273667j = m273667j(k0Var, bVar)) == null) {
            return;
        }
        this.f360571a.clipPath(pathM273667j);
    }

    /* renamed from: q0 */
    public final void m273682q0(C87149g.m mVar) {
        m273608y("Group render", new Object[0]);
        m273652W0(this.f360574d, mVar);
        if (m273609A()) {
            Matrix matrix = mVar.f360508o;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            m273679p(mVar);
            boolean zM273674m0 = m273674m0();
            m273619F0(mVar, true);
            if (zM273674m0) {
                m273668j0(mVar);
            }
            m273649U0(mVar);
        }
    }

    /* renamed from: r */
    public final void m273683r(C87149g.k0 k0Var) {
        C87149g.o0 o0Var = this.f360574d.f360610a.f360406e;
        if (o0Var instanceof C87149g.u) {
            m273695z(true, k0Var.f360501h, (C87149g.u) o0Var);
        }
        C87149g.o0 o0Var2 = this.f360574d.f360610a.f360409h;
        if (o0Var2 instanceof C87149g.u) {
            m273695z(false, k0Var.f360501h, (C87149g.u) o0Var2);
        }
    }

    /* renamed from: r0 */
    public final void m273684r0(C87149g.o oVar) {
        C87149g.p pVar;
        String str;
        m273608y("Image render", new Object[0]);
        C87149g.p pVar2 = oVar.f360518s;
        if (pVar2 == null || pVar2.m273580i() || (pVar = oVar.f360519t) == null || pVar.m273580i() || (str = oVar.f360515p) == null) {
            return;
        }
        C87147e c87147e = oVar.f360523o;
        if (c87147e == null) {
            c87147e = C87147e.f360317e;
        }
        Bitmap bitmapM273685s = m273685s(str);
        if (bitmapM273685s == null) {
            C87149g.m273524k();
            return;
        }
        C87149g.b bVar = new C87149g.b(0.0f, 0.0f, bitmapM273685s.getWidth(), bitmapM273685s.getHeight());
        m273652W0(this.f360574d, oVar);
        if (m273609A() && m273656Y0()) {
            Matrix matrix = oVar.f360520u;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            C87149g.p pVar3 = oVar.f360516q;
            float fM273577f = pVar3 != null ? pVar3.m273577f(this) : 0.0f;
            C87149g.p pVar4 = oVar.f360517r;
            this.f360574d.f360615f = new C87149g.b(fM273577f, pVar4 != null ? pVar4.m273578g(this) : 0.0f, oVar.f360518s.m273577f(this), oVar.f360519t.m273577f(this));
            if (!this.f360574d.f360610a.f360426y.booleanValue()) {
                C87149g.b bVar2 = this.f360574d.f360615f;
                m273637O0(bVar2.f360358a, bVar2.f360359b, bVar2.f360360c, bVar2.f360361d);
            }
            oVar.f360501h = this.f360574d.f360615f;
            m273649U0(oVar);
            m273679p(oVar);
            boolean zM273674m0 = m273674m0();
            m273654X0();
            this.f360571a.save();
            this.f360571a.concat(m273677o(this.f360574d.f360615f, bVar, c87147e));
            this.f360571a.drawBitmap(bitmapM273685s, 0.0f, 0.0f, new Paint(this.f360574d.f360610a.f360404P != C87149g.e0.e.optimizeSpeed ? 2 : 0));
            this.f360571a.restore();
            if (zM273674m0) {
                m273668j0(oVar);
            }
        }
    }

    /* renamed from: s */
    public final Bitmap m273685s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e14) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e14);
            return null;
        }
    }

    /* renamed from: s0 */
    public final void m273686s0(C87149g.q qVar) {
        m273608y("Line render", new Object[0]);
        m273652W0(this.f360574d, qVar);
        if (m273609A() && m273656Y0() && this.f360574d.f360612c) {
            Matrix matrix = qVar.f360502n;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            Path pathM273658a0 = m273658a0(qVar);
            m273649U0(qVar);
            m273683r(qVar);
            m273679p(qVar);
            boolean zM273674m0 = m273674m0();
            m273613C(pathM273658a0);
            m273625I0(qVar);
            if (zM273674m0) {
                m273668j0(qVar);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Typeface m273687t(java.lang.String r5, java.lang.Integer r6, ze0.C87149g.e0.b r7) {
        /*
            r4 = this;
            ze0.g$e0$b r4 = ze0.C87149g.e0.b.Italic
            r0 = 0
            r1 = 1
            if (r7 != r4) goto L8
            r4 = r1
            goto L9
        L8:
            r4 = r0
        L9:
            int r6 = r6.intValue()
            r7 = 500(0x1f4, float:7.0E-43)
            r2 = 2
            r3 = 3
            if (r6 <= r7) goto L19
            if (r4 == 0) goto L17
            r4 = r3
            goto L1e
        L17:
            r4 = r1
            goto L1e
        L19:
            if (r4 == 0) goto L1d
            r4 = r2
            goto L1e
        L1d:
            r4 = r0
        L1e:
            r5.getClass()
            int r6 = r5.hashCode()
            r7 = -1
            switch(r6) {
                case -1536685117: goto L57;
                case -1431958525: goto L4c;
                case -1081737434: goto L41;
                case 109326717: goto L36;
                case 1126973893: goto L2b;
                default: goto L29;
            }
        L29:
            r0 = r7
            goto L60
        L2b:
            java.lang.String r6 = "cursive"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L34
            goto L29
        L34:
            r0 = 4
            goto L60
        L36:
            java.lang.String r6 = "serif"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L3f
            goto L29
        L3f:
            r0 = r3
            goto L60
        L41:
            java.lang.String r6 = "fantasy"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L4a
            goto L29
        L4a:
            r0 = r2
            goto L60
        L4c:
            java.lang.String r6 = "monospace"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L55
            goto L29
        L55:
            r0 = r1
            goto L60
        L57:
            java.lang.String r6 = "sans-serif"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L60
            goto L29
        L60:
            switch(r0) {
                case 0: goto L81;
                case 1: goto L7a;
                case 2: goto L73;
                case 3: goto L6c;
                case 4: goto L65;
                default: goto L63;
            }
        L63:
            r4 = 0
            return r4
        L65:
            android.graphics.Typeface r5 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r5, r4)
            return r4
        L6c:
            android.graphics.Typeface r5 = android.graphics.Typeface.SERIF
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r5, r4)
            return r4
        L73:
            android.graphics.Typeface r5 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r5, r4)
            return r4
        L7a:
            android.graphics.Typeface r5 = android.graphics.Typeface.MONOSPACE
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r5, r4)
            return r4
        L81:
            android.graphics.Typeface r5 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r4 = android.graphics.Typeface.create(r5, r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ze0.C87150h.m273687t(java.lang.String, java.lang.Integer, ze0.g$e0$b):android.graphics.Typeface");
    }

    /* renamed from: t0 */
    public final void m273688t0(C87149g.v vVar) {
        m273608y("Path render", new Object[0]);
        if (vVar.f360550o == null) {
            return;
        }
        m273652W0(this.f360574d, vVar);
        if (m273609A() && m273656Y0()) {
            h hVar = this.f360574d;
            if (hVar.f360612c || hVar.f360611b) {
                Matrix matrix = vVar.f360502n;
                if (matrix != null) {
                    this.f360571a.concat(matrix);
                }
                Path pathM273700f = new d(vVar.f360550o).m273700f();
                if (vVar.f360501h == null) {
                    vVar.f360501h = m273673m(pathM273700f);
                }
                m273649U0(vVar);
                m273683r(vVar);
                m273679p(vVar);
                boolean zM273674m0 = m273674m0();
                if (this.f360574d.f360611b) {
                    pathM273700f.setFillType(m273648U());
                    m273611B(vVar, pathM273700f);
                }
                if (this.f360574d.f360612c) {
                    m273613C(pathM273700f);
                }
                m273625I0(vVar);
                if (zM273674m0) {
                    m273668j0(vVar);
                }
            }
        }
    }

    /* renamed from: u */
    public final void m273689u(C87149g.n0 n0Var) {
        Boolean bool;
        if ((n0Var instanceof C87149g.l0) && (bool = ((C87149g.l0) n0Var).f360504d) != null) {
            this.f360574d.f360617h = bool.booleanValue();
        }
    }

    /* renamed from: u0 */
    public final void m273690u0(C87149g.z zVar) {
        m273608y("PolyLine render", new Object[0]);
        m273652W0(this.f360574d, zVar);
        if (m273609A() && m273656Y0()) {
            h hVar = this.f360574d;
            if (hVar.f360612c || hVar.f360611b) {
                Matrix matrix = zVar.f360502n;
                if (matrix != null) {
                    this.f360571a.concat(matrix);
                }
                if (zVar.f360566o.length < 2) {
                    return;
                }
                Path pathM273659b0 = m273659b0(zVar);
                m273649U0(zVar);
                pathM273659b0.setFillType(m273648U());
                m273683r(zVar);
                m273679p(zVar);
                boolean zM273674m0 = m273674m0();
                if (this.f360574d.f360611b) {
                    m273611B(zVar, pathM273659b0);
                }
                if (this.f360574d.f360612c) {
                    m273613C(pathM273659b0);
                }
                m273625I0(zVar);
                if (zM273674m0) {
                    m273668j0(zVar);
                }
            }
        }
    }

    /* renamed from: v0 */
    public final void m273691v0(C87149g.a0 a0Var) {
        m273608y("Polygon render", new Object[0]);
        m273652W0(this.f360574d, a0Var);
        if (m273609A() && m273656Y0()) {
            h hVar = this.f360574d;
            if (hVar.f360612c || hVar.f360611b) {
                Matrix matrix = a0Var.f360502n;
                if (matrix != null) {
                    this.f360571a.concat(matrix);
                }
                if (a0Var.f360566o.length < 2) {
                    return;
                }
                Path pathM273659b0 = m273659b0(a0Var);
                m273649U0(a0Var);
                m273683r(a0Var);
                m273679p(a0Var);
                boolean zM273674m0 = m273674m0();
                if (this.f360574d.f360611b) {
                    m273611B(a0Var, pathM273659b0);
                }
                if (this.f360574d.f360612c) {
                    m273613C(pathM273659b0);
                }
                m273625I0(a0Var);
                if (zM273674m0) {
                    m273668j0(a0Var);
                }
            }
        }
    }

    /* renamed from: w0 */
    public final void m273692w0(C87149g.b0 b0Var) {
        m273608y("Rect render", new Object[0]);
        C87149g.p pVar = b0Var.f360364q;
        if (pVar == null || b0Var.f360365r == null || pVar.m273580i() || b0Var.f360365r.m273580i()) {
            return;
        }
        m273652W0(this.f360574d, b0Var);
        if (m273609A() && m273656Y0()) {
            Matrix matrix = b0Var.f360502n;
            if (matrix != null) {
                this.f360571a.concat(matrix);
            }
            Path pathM273660c0 = m273660c0(b0Var);
            m273649U0(b0Var);
            m273683r(b0Var);
            m273679p(b0Var);
            boolean zM273674m0 = m273674m0();
            if (this.f360574d.f360611b) {
                m273611B(b0Var, pathM273660c0);
            }
            if (this.f360574d.f360612c) {
                m273613C(pathM273660c0);
            }
            if (zM273674m0) {
                m273668j0(b0Var);
            }
        }
    }

    /* renamed from: x0 */
    public final void m273693x0(C87149g.f0 f0Var) {
        m273696z0(f0Var, m273663f0(f0Var.f360471q, f0Var.f360472r, f0Var.f360473s, f0Var.f360474t), f0Var.f360539p, f0Var.f360523o);
    }

    /* renamed from: y0 */
    public final void m273694y0(C87149g.f0 f0Var, C87149g.b bVar) {
        m273696z0(f0Var, bVar, f0Var.f360539p, f0Var.f360523o);
    }

    /* renamed from: z */
    public final void m273695z(boolean z14, C87149g.b bVar, C87149g.u uVar) {
        C87149g.n0 n0VarM273543s = this.f360573c.m273543s(uVar.f360546d);
        if (n0VarM273543s == null) {
            m273593F("%s reference '%s' not found", z14 ? "Fill" : "Stroke", uVar.f360546d);
            C87149g.o0 o0Var = uVar.f360547e;
            if (o0Var != null) {
                m273639P0(this.f360574d, z14, o0Var);
                return;
            } else if (z14) {
                this.f360574d.f360611b = false;
                return;
            } else {
                this.f360574d.f360612c = false;
                return;
            }
        }
        if (n0VarM273543s instanceof C87149g.m0) {
            m273653X(z14, bVar, (C87149g.m0) n0VarM273543s);
        } else if (n0VarM273543s instanceof C87149g.q0) {
            m273662e0(z14, bVar, (C87149g.q0) n0VarM273543s);
        } else if (n0VarM273543s instanceof C87149g.c0) {
            m273641Q0(z14, (C87149g.c0) n0VarM273543s);
        }
    }

    /* renamed from: z0 */
    public final void m273696z0(C87149g.f0 f0Var, C87149g.b bVar, C87149g.b bVar2, C87147e c87147e) {
        m273608y("Svg render", new Object[0]);
        if (bVar.f360360c == 0.0f || bVar.f360361d == 0.0f) {
            return;
        }
        if (c87147e == null && (c87147e = f0Var.f360523o) == null) {
            c87147e = C87147e.f360317e;
        }
        m273652W0(this.f360574d, f0Var);
        if (m273609A()) {
            h hVar = this.f360574d;
            hVar.f360615f = bVar;
            if (!hVar.f360610a.f360426y.booleanValue()) {
                C87149g.b bVar3 = this.f360574d.f360615f;
                m273637O0(bVar3.f360358a, bVar3.f360359b, bVar3.f360360c, bVar3.f360361d);
            }
            m273681q(f0Var, this.f360574d.f360615f);
            if (bVar2 != null) {
                this.f360571a.concat(m273677o(this.f360574d.f360615f, bVar2, c87147e));
                this.f360574d.f360616g = f0Var.f360539p;
            } else {
                Canvas canvas = this.f360571a;
                C87149g.b bVar4 = this.f360574d.f360615f;
                canvas.translate(bVar4.f360358a, bVar4.f360359b);
            }
            boolean zM273674m0 = m273674m0();
            m273654X0();
            m273619F0(f0Var, true);
            if (zM273674m0) {
                m273668j0(f0Var);
            }
            m273649U0(f0Var);
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$k */
    public class k extends j {

        /* renamed from: b */
        public float f360624b;

        public k() {
            super(C87150h.this, null);
            this.f360624b = 0.0f;
        }

        @Override // ze0.C87150h.j
        /* renamed from: b */
        public void mo273701b(String str) {
            this.f360624b += C87150h.this.f360574d.f360613d.measureText(str);
        }

        public /* synthetic */ k(C87150h c87150h, a aVar) {
            this();
        }
    }

    /* compiled from: SVGAndroidRenderer.java */
    /* renamed from: ze0.h$h */
    public class h {

        /* renamed from: a */
        public C87149g.e0 f360610a;

        /* renamed from: b */
        public boolean f360611b;

        /* renamed from: c */
        public boolean f360612c;

        /* renamed from: d */
        public Paint f360613d;

        /* renamed from: e */
        public Paint f360614e;

        /* renamed from: f */
        public C87149g.b f360615f;

        /* renamed from: g */
        public C87149g.b f360616g;

        /* renamed from: h */
        public boolean f360617h;

        public h() {
            Paint paint = new Paint();
            this.f360613d = paint;
            paint.setFlags(193);
            this.f360613d.setHinting(0);
            this.f360613d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f360613d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f360614e = paint3;
            paint3.setFlags(193);
            this.f360614e.setHinting(0);
            this.f360614e.setStyle(Paint.Style.STROKE);
            this.f360614e.setTypeface(typeface);
            this.f360610a = C87149g.e0.m273560a();
        }

        public h(h hVar) {
            this.f360611b = hVar.f360611b;
            this.f360612c = hVar.f360612c;
            this.f360613d = new Paint(hVar.f360613d);
            this.f360614e = new Paint(hVar.f360614e);
            C87149g.b bVar = hVar.f360615f;
            if (bVar != null) {
                this.f360615f = new C87149g.b(bVar);
            }
            C87149g.b bVar2 = hVar.f360616g;
            if (bVar2 != null) {
                this.f360616g = new C87149g.b(bVar2);
            }
            this.f360617h = hVar.f360617h;
            try {
                this.f360610a = (C87149g.e0) hVar.f360610a.clone();
            } catch (CloneNotSupportedException e14) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e14);
                this.f360610a = C87149g.e0.m273560a();
            }
        }
    }

    /* renamed from: y */
    public static void m273608y(String str, Object... objArr) {
    }
}
