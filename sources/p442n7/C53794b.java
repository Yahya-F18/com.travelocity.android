package p442n7;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p052c3.C7441b;

/* compiled from: Palette.java */
/* renamed from: n7.b */
/* loaded from: classes12.dex */
public final class C53794b {

    /* renamed from: f */
    public static final c f215609f = new a();

    /* renamed from: a */
    public final List<d> f215610a;

    /* renamed from: b */
    public final List<C53795c> f215611b;

    /* renamed from: d */
    public final SparseBooleanArray f215613d = new SparseBooleanArray();

    /* renamed from: c */
    public final Map<C53795c, d> f215612c = new C1737a();

    /* renamed from: e */
    public final d f215614e = m168614a();

    /* compiled from: Palette.java */
    /* renamed from: n7.b$a */
    public static class a implements c {
        @Override // p442n7.C53794b.c
        /* renamed from: a */
        public boolean mo168623a(int i14, float[] fArr) {
            return (m168626d(fArr) || m168624b(fArr) || m168625c(fArr)) ? false : true;
        }

        /* renamed from: b */
        public final boolean m168624b(float[] fArr) {
            return fArr[2] <= 0.05f;
        }

        /* renamed from: c */
        public final boolean m168625c(float[] fArr) {
            float f14 = fArr[0];
            return f14 >= 10.0f && f14 <= 37.0f && fArr[1] <= 0.82f;
        }

        /* renamed from: d */
        public final boolean m168626d(float[] fArr) {
            return fArr[2] >= 0.95f;
        }
    }

    /* compiled from: Palette.java */
    /* renamed from: n7.b$b */
    public static final class b {

        /* renamed from: a */
        public final List<d> f215615a;

        /* renamed from: b */
        public final Bitmap f215616b;

        /* renamed from: c */
        public final List<C53795c> f215617c;

        /* renamed from: d */
        public int f215618d;

        /* renamed from: e */
        public int f215619e;

        /* renamed from: f */
        public int f215620f;

        /* renamed from: g */
        public final List<c> f215621g;

        /* renamed from: h */
        public Rect f215622h;

        public b(@NonNull Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.f215617c = arrayList;
            this.f215618d = 16;
            this.f215619e = 12544;
            this.f215620f = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f215621g = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(C53794b.f215609f);
            this.f215616b = bitmap;
            this.f215615a = null;
            arrayList.add(C53795c.f215632e);
            arrayList.add(C53795c.f215633f);
            arrayList.add(C53795c.f215634g);
            arrayList.add(C53795c.f215635h);
            arrayList.add(C53795c.f215636i);
            arrayList.add(C53795c.f215637j);
        }

        @NonNull
        /* renamed from: a */
        public C53794b m168627a() {
            List<d> listM168597d;
            c[] cVarArr;
            Bitmap bitmap = this.f215616b;
            if (bitmap != null) {
                Bitmap bitmapM168629c = m168629c(bitmap);
                Rect rect = this.f215622h;
                if (bitmapM168629c != this.f215616b && rect != null) {
                    double width = bitmapM168629c.getWidth() / this.f215616b.getWidth();
                    rect.left = (int) Math.floor(rect.left * width);
                    rect.top = (int) Math.floor(rect.top * width);
                    rect.right = Math.min((int) Math.ceil(rect.right * width), bitmapM168629c.getWidth());
                    rect.bottom = Math.min((int) Math.ceil(rect.bottom * width), bitmapM168629c.getHeight());
                }
                int[] iArrM168628b = m168628b(bitmapM168629c);
                int i14 = this.f215618d;
                if (this.f215621g.isEmpty()) {
                    cVarArr = null;
                } else {
                    List<c> list = this.f215621g;
                    cVarArr = (c[]) list.toArray(new c[list.size()]);
                }
                C53793a c53793a = new C53793a(iArrM168628b, i14, cVarArr);
                if (bitmapM168629c != this.f215616b) {
                    bitmapM168629c.recycle();
                }
                listM168597d = c53793a.m168597d();
            } else {
                listM168597d = this.f215615a;
                if (listM168597d == null) {
                    throw new AssertionError();
                }
            }
            C53794b c53794b = new C53794b(listM168597d, this.f215617c);
            c53794b.m168615d();
            return c53794b;
        }

        /* renamed from: b */
        public final int[] m168628b(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            Rect rect = this.f215622h;
            if (rect == null) {
                return iArr;
            }
            int iWidth = rect.width();
            int iHeight = this.f215622h.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i14 = 0; i14 < iHeight; i14++) {
                Rect rect2 = this.f215622h;
                System.arraycopy(iArr, ((rect2.top + i14) * width) + rect2.left, iArr2, i14 * iWidth, iWidth);
            }
            return iArr2;
        }

        /* renamed from: c */
        public final Bitmap m168629c(Bitmap bitmap) {
            int iMax;
            int i14;
            double dSqrt = -1.0d;
            if (this.f215619e > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i15 = this.f215619e;
                if (width > i15) {
                    dSqrt = Math.sqrt(i15 / width);
                }
            } else if (this.f215620f > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i14 = this.f215620f)) {
                dSqrt = i14 / iMax;
            }
            return dSqrt <= MapConstants.DEFAULT_COORDINATE ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dSqrt), (int) Math.ceil(bitmap.getHeight() * dSqrt), false);
        }
    }

    /* compiled from: Palette.java */
    /* renamed from: n7.b$c */
    public interface c {
        /* renamed from: a */
        boolean mo168623a(int i14, @NonNull float[] fArr);
    }

    /* compiled from: Palette.java */
    /* renamed from: n7.b$d */
    public static final class d {

        /* renamed from: a */
        public final int f215623a;

        /* renamed from: b */
        public final int f215624b;

        /* renamed from: c */
        public final int f215625c;

        /* renamed from: d */
        public final int f215626d;

        /* renamed from: e */
        public final int f215627e;

        /* renamed from: f */
        public boolean f215628f;

        /* renamed from: g */
        public int f215629g;

        /* renamed from: h */
        public int f215630h;

        /* renamed from: i */
        public float[] f215631i;

        public d(int i14, int i15) {
            this.f215623a = Color.red(i14);
            this.f215624b = Color.green(i14);
            this.f215625c = Color.blue(i14);
            this.f215626d = i14;
            this.f215627e = i15;
        }

        /* renamed from: a */
        public final void m168630a() {
            if (this.f215628f) {
                return;
            }
            int iM31270h = C7441b.m31270h(-1, this.f215626d, 4.5f);
            int iM31270h2 = C7441b.m31270h(-1, this.f215626d, 3.0f);
            if (iM31270h != -1 && iM31270h2 != -1) {
                this.f215630h = C7441b.m31279q(-1, iM31270h);
                this.f215629g = C7441b.m31279q(-1, iM31270h2);
                this.f215628f = true;
                return;
            }
            int iM31270h3 = C7441b.m31270h(DefaultPolylineConfiguration.color, this.f215626d, 4.5f);
            int iM31270h4 = C7441b.m31270h(DefaultPolylineConfiguration.color, this.f215626d, 3.0f);
            if (iM31270h3 == -1 || iM31270h4 == -1) {
                this.f215630h = iM31270h != -1 ? C7441b.m31279q(-1, iM31270h) : C7441b.m31279q(DefaultPolylineConfiguration.color, iM31270h3);
                this.f215629g = iM31270h2 != -1 ? C7441b.m31279q(-1, iM31270h2) : C7441b.m31279q(DefaultPolylineConfiguration.color, iM31270h4);
                this.f215628f = true;
            } else {
                this.f215630h = C7441b.m31279q(DefaultPolylineConfiguration.color, iM31270h3);
                this.f215629g = C7441b.m31279q(DefaultPolylineConfiguration.color, iM31270h4);
                this.f215628f = true;
            }
        }

        /* renamed from: b */
        public int m168631b() {
            m168630a();
            return this.f215630h;
        }

        @NonNull
        /* renamed from: c */
        public float[] m168632c() {
            if (this.f215631i == null) {
                this.f215631i = new float[3];
            }
            C7441b.m31264b(this.f215623a, this.f215624b, this.f215625c, this.f215631i);
            return this.f215631i;
        }

        /* renamed from: d */
        public int m168633d() {
            return this.f215627e;
        }

        /* renamed from: e */
        public int m168634e() {
            return this.f215626d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f215627e == dVar.f215627e && this.f215626d == dVar.f215626d) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public int m168635f() {
            m168630a();
            return this.f215629g;
        }

        public int hashCode() {
            return (this.f215626d * 31) + this.f215627e;
        }

        public String toString() {
            return d.class.getSimpleName() + " [RGB: #" + Integer.toHexString(m168634e()) + "] [HSL: " + Arrays.toString(m168632c()) + "] [Population: " + this.f215627e + "] [Title Text: #" + Integer.toHexString(m168635f()) + "] [Body Text: #" + Integer.toHexString(m168631b()) + ']';
        }
    }

    public C53794b(List<d> list, List<C53795c> list2) {
        this.f215610a = list;
        this.f215611b = list2;
    }

    @NonNull
    /* renamed from: b */
    public static b m168612b(@NonNull Bitmap bitmap) {
        return new b(bitmap);
    }

    @Deprecated
    /* renamed from: c */
    public static C53794b m168613c(Bitmap bitmap) {
        return m168612b(bitmap).m168627a();
    }

    /* renamed from: a */
    public final d m168614a() {
        int size = this.f215610a.size();
        int iM168633d = Integer.MIN_VALUE;
        d dVar = null;
        for (int i14 = 0; i14 < size; i14++) {
            d dVar2 = this.f215610a.get(i14);
            if (dVar2.m168633d() > iM168633d) {
                iM168633d = dVar2.m168633d();
                dVar = dVar2;
            }
        }
        return dVar;
    }

    /* renamed from: d */
    public void m168615d() {
        int size = this.f215611b.size();
        for (int i14 = 0; i14 < size; i14++) {
            C53795c c53795c = this.f215611b.get(i14);
            c53795c.m168652k();
            this.f215612c.put(c53795c, m168617f(c53795c));
        }
        this.f215613d.clear();
    }

    /* renamed from: e */
    public final float m168616e(d dVar, C53795c c53795c) {
        float[] fArrM168632c = dVar.m168632c();
        d dVar2 = this.f215614e;
        return (c53795c.m168648g() > 0.0f ? c53795c.m168648g() * (1.0f - Math.abs(fArrM168632c[1] - c53795c.m168650i())) : 0.0f) + (c53795c.m168642a() > 0.0f ? c53795c.m168642a() * (1.0f - Math.abs(fArrM168632c[2] - c53795c.m168649h())) : 0.0f) + (c53795c.m168647f() > 0.0f ? c53795c.m168647f() * (dVar.m168633d() / (dVar2 != null ? dVar2.m168633d() : 1)) : 0.0f);
    }

    /* renamed from: f */
    public final d m168617f(C53795c c53795c) {
        d dVarM168619h = m168619h(c53795c);
        if (dVarM168619h != null && c53795c.m168651j()) {
            this.f215613d.append(dVarM168619h.m168634e(), true);
        }
        return dVarM168619h;
    }

    /* renamed from: g */
    public int m168618g(@NonNull C53795c c53795c, int i14) {
        d dVarM168621j = m168621j(c53795c);
        return dVarM168621j != null ? dVarM168621j.m168634e() : i14;
    }

    /* renamed from: h */
    public final d m168619h(C53795c c53795c) {
        int size = this.f215610a.size();
        float f14 = 0.0f;
        d dVar = null;
        for (int i14 = 0; i14 < size; i14++) {
            d dVar2 = this.f215610a.get(i14);
            if (m168622k(dVar2, c53795c)) {
                float fM168616e = m168616e(dVar2, c53795c);
                if (dVar == null || fM168616e > f14) {
                    dVar = dVar2;
                    f14 = fM168616e;
                }
            }
        }
        return dVar;
    }

    /* renamed from: i */
    public int m168620i(int i14) {
        return m168618g(C53795c.f215636i, i14);
    }

    /* renamed from: j */
    public d m168621j(@NonNull C53795c c53795c) {
        return this.f215612c.get(c53795c);
    }

    /* renamed from: k */
    public final boolean m168622k(d dVar, C53795c c53795c) {
        float[] fArrM168632c = dVar.m168632c();
        return fArrM168632c[1] >= c53795c.m168646e() && fArrM168632c[1] <= c53795c.m168644c() && fArrM168632c[2] >= c53795c.m168645d() && fArrM168632c[2] <= c53795c.m168643b() && !this.f215613d.get(dVar.m168634e());
    }
}
