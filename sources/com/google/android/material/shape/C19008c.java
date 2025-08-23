package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xl3.C83222a;

/* compiled from: ShapePath.java */
/* renamed from: com.google.android.material.shape.c */
/* loaded from: classes10.dex */
public class C19008c {

    /* renamed from: a */
    @Deprecated
    public float f62647a;

    /* renamed from: b */
    @Deprecated
    public float f62648b;

    /* renamed from: c */
    @Deprecated
    public float f62649c;

    /* renamed from: d */
    @Deprecated
    public float f62650d;

    /* renamed from: e */
    @Deprecated
    public float f62651e;

    /* renamed from: f */
    @Deprecated
    public float f62652f;

    /* renamed from: g */
    public final List<f> f62653g = new ArrayList();

    /* renamed from: h */
    public final List<g> f62654h = new ArrayList();

    /* renamed from: i */
    public boolean f62655i;

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$a */
    public class a extends g {

        /* renamed from: c */
        public final /* synthetic */ List f62656c;

        /* renamed from: d */
        public final /* synthetic */ Matrix f62657d;

        public a(List list, Matrix matrix) {
            this.f62656c = list;
            this.f62657d = matrix;
        }

        @Override // com.google.android.material.shape.C19008c.g
        /* renamed from: a */
        public void mo51413a(Matrix matrix, C83222a c83222a, int i14, Canvas canvas) {
            Iterator it = this.f62656c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo51413a(this.f62657d, c83222a, i14, canvas);
            }
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$b */
    public static class b extends g {

        /* renamed from: c */
        public final d f62659c;

        public b(d dVar) {
            this.f62659c = dVar;
        }

        @Override // com.google.android.material.shape.C19008c.g
        /* renamed from: a */
        public void mo51413a(Matrix matrix, @NonNull C83222a c83222a, int i14, @NonNull Canvas canvas) {
            c83222a.m262575a(canvas, matrix, new RectF(this.f62659c.m51425k(), this.f62659c.m51429o(), this.f62659c.m51426l(), this.f62659c.m51424j()), i14, this.f62659c.m51427m(), this.f62659c.m51428n());
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$c */
    public static class c extends g {

        /* renamed from: c */
        public final e f62660c;

        /* renamed from: d */
        public final float f62661d;

        /* renamed from: e */
        public final float f62662e;

        public c(e eVar, float f14, float f15) {
            this.f62660c = eVar;
            this.f62661d = f14;
            this.f62662e = f15;
        }

        @Override // com.google.android.material.shape.C19008c.g
        /* renamed from: a */
        public void mo51413a(Matrix matrix, @NonNull C83222a c83222a, int i14, @NonNull Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f62660c.f62671c - this.f62662e, this.f62660c.f62670b - this.f62661d), 0.0f);
            this.f62674a.set(matrix);
            this.f62674a.preTranslate(this.f62661d, this.f62662e);
            this.f62674a.preRotate(m51414c());
            c83222a.m262576b(canvas, this.f62674a, rectF, i14);
        }

        /* renamed from: c */
        public float m51414c() {
            return (float) Math.toDegrees(Math.atan((this.f62660c.f62671c - this.f62662e) / (this.f62660c.f62670b - this.f62661d)));
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$d */
    public static class d extends f {

        /* renamed from: h */
        public static final RectF f62663h = new RectF();

        /* renamed from: b */
        @Deprecated
        public float f62664b;

        /* renamed from: c */
        @Deprecated
        public float f62665c;

        /* renamed from: d */
        @Deprecated
        public float f62666d;

        /* renamed from: e */
        @Deprecated
        public float f62667e;

        /* renamed from: f */
        @Deprecated
        public float f62668f;

        /* renamed from: g */
        @Deprecated
        public float f62669g;

        public d(float f14, float f15, float f16, float f17) {
            m51431q(f14);
            m51435u(f15);
            m51432r(f16);
            m51430p(f17);
        }

        @Override // com.google.android.material.shape.C19008c.f
        /* renamed from: a */
        public void mo51423a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f62672a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f62663h;
            rectF.set(m51425k(), m51429o(), m51426l(), m51424j());
            path.arcTo(rectF, m51427m(), m51428n(), false);
            path.transform(matrix);
        }

        /* renamed from: j */
        public final float m51424j() {
            return this.f62667e;
        }

        /* renamed from: k */
        public final float m51425k() {
            return this.f62664b;
        }

        /* renamed from: l */
        public final float m51426l() {
            return this.f62666d;
        }

        /* renamed from: m */
        public final float m51427m() {
            return this.f62668f;
        }

        /* renamed from: n */
        public final float m51428n() {
            return this.f62669g;
        }

        /* renamed from: o */
        public final float m51429o() {
            return this.f62665c;
        }

        /* renamed from: p */
        public final void m51430p(float f14) {
            this.f62667e = f14;
        }

        /* renamed from: q */
        public final void m51431q(float f14) {
            this.f62664b = f14;
        }

        /* renamed from: r */
        public final void m51432r(float f14) {
            this.f62666d = f14;
        }

        /* renamed from: s */
        public final void m51433s(float f14) {
            this.f62668f = f14;
        }

        /* renamed from: t */
        public final void m51434t(float f14) {
            this.f62669g = f14;
        }

        /* renamed from: u */
        public final void m51435u(float f14) {
            this.f62665c = f14;
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$e */
    public static class e extends f {

        /* renamed from: b */
        public float f62670b;

        /* renamed from: c */
        public float f62671c;

        @Override // com.google.android.material.shape.C19008c.f
        /* renamed from: a */
        public void mo51423a(@NonNull Matrix matrix, @NonNull Path path) {
            Matrix matrix2 = this.f62672a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f62670b, this.f62671c);
            path.transform(matrix);
        }
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$f */
    public static abstract class f {

        /* renamed from: a */
        public final Matrix f62672a = new Matrix();

        /* renamed from: a */
        public abstract void mo51423a(Matrix matrix, Path path);
    }

    /* compiled from: ShapePath.java */
    /* renamed from: com.google.android.material.shape.c$g */
    public static abstract class g {

        /* renamed from: b */
        public static final Matrix f62673b = new Matrix();

        /* renamed from: a */
        public final Matrix f62674a = new Matrix();

        /* renamed from: a */
        public abstract void mo51413a(Matrix matrix, C83222a c83222a, int i14, Canvas canvas);

        /* renamed from: b */
        public final void m51440b(C83222a c83222a, int i14, Canvas canvas) {
            mo51413a(f62673b, c83222a, i14, canvas);
        }
    }

    public C19008c() {
        m51405n(0.0f, 0.0f);
    }

    /* renamed from: a */
    public void m51392a(float f14, float f15, float f16, float f17, float f18, float f19) {
        d dVar = new d(f14, f15, f16, f17);
        dVar.m51433s(f18);
        dVar.m51434t(f19);
        this.f62653g.add(dVar);
        b bVar = new b(dVar);
        float f24 = f18 + f19;
        boolean z14 = f19 < 0.0f;
        if (z14) {
            f18 = (f18 + 180.0f) % 360.0f;
        }
        m51394c(bVar, f18, z14 ? (180.0f + f24) % 360.0f : f24);
        double d14 = f24;
        m51409r(((f14 + f16) * 0.5f) + (((f16 - f14) / 2.0f) * ((float) Math.cos(Math.toRadians(d14)))));
        m51410s(((f15 + f17) * 0.5f) + (((f17 - f15) / 2.0f) * ((float) Math.sin(Math.toRadians(d14)))));
    }

    /* renamed from: b */
    public final void m51393b(float f14) {
        if (m51398g() == f14) {
            return;
        }
        float fM51398g = ((f14 - m51398g()) + 360.0f) % 360.0f;
        if (fM51398g > 180.0f) {
            return;
        }
        d dVar = new d(m51400i(), m51401j(), m51400i(), m51401j());
        dVar.m51433s(m51398g());
        dVar.m51434t(fM51398g);
        this.f62654h.add(new b(dVar));
        m51407p(f14);
    }

    /* renamed from: c */
    public final void m51394c(g gVar, float f14, float f15) {
        m51393b(f14);
        this.f62654h.add(gVar);
        m51407p(f15);
    }

    /* renamed from: d */
    public void m51395d(Matrix matrix, Path path) {
        int size = this.f62653g.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f62653g.get(i14).mo51423a(matrix, path);
        }
    }

    /* renamed from: e */
    public boolean m51396e() {
        return this.f62655i;
    }

    @NonNull
    /* renamed from: f */
    public g m51397f(Matrix matrix) {
        m51393b(m51399h());
        return new a(new ArrayList(this.f62654h), new Matrix(matrix));
    }

    /* renamed from: g */
    public final float m51398g() {
        return this.f62651e;
    }

    /* renamed from: h */
    public final float m51399h() {
        return this.f62652f;
    }

    /* renamed from: i */
    public float m51400i() {
        return this.f62649c;
    }

    /* renamed from: j */
    public float m51401j() {
        return this.f62650d;
    }

    /* renamed from: k */
    public float m51402k() {
        return this.f62647a;
    }

    /* renamed from: l */
    public float m51403l() {
        return this.f62648b;
    }

    /* renamed from: m */
    public void m51404m(float f14, float f15) {
        e eVar = new e();
        eVar.f62670b = f14;
        eVar.f62671c = f15;
        this.f62653g.add(eVar);
        c cVar = new c(eVar, m51400i(), m51401j());
        m51394c(cVar, cVar.m51414c() + 270.0f, cVar.m51414c() + 270.0f);
        m51409r(f14);
        m51410s(f15);
    }

    /* renamed from: n */
    public void m51405n(float f14, float f15) {
        m51406o(f14, f15, 270.0f, 0.0f);
    }

    /* renamed from: o */
    public void m51406o(float f14, float f15, float f16, float f17) {
        m51411t(f14);
        m51412u(f15);
        m51409r(f14);
        m51410s(f15);
        m51407p(f16);
        m51408q((f16 + f17) % 360.0f);
        this.f62653g.clear();
        this.f62654h.clear();
        this.f62655i = false;
    }

    /* renamed from: p */
    public final void m51407p(float f14) {
        this.f62651e = f14;
    }

    /* renamed from: q */
    public final void m51408q(float f14) {
        this.f62652f = f14;
    }

    /* renamed from: r */
    public final void m51409r(float f14) {
        this.f62649c = f14;
    }

    /* renamed from: s */
    public final void m51410s(float f14) {
        this.f62650d = f14;
    }

    /* renamed from: t */
    public final void m51411t(float f14) {
        this.f62647a = f14;
    }

    /* renamed from: u */
    public final void m51412u(float f14) {
        this.f62648b = f14;
    }
}
