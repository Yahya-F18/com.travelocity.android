package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import yl3.C85706d;
import yl3.C85708f;
import yl3.InterfaceC85705c;

/* compiled from: ShapeAppearancePathProvider.java */
/* renamed from: com.google.android.material.shape.b */
/* loaded from: classes10.dex */
public class C19007b {

    /* renamed from: a */
    public final C19008c[] f62629a = new C19008c[4];

    /* renamed from: b */
    public final Matrix[] f62630b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f62631c = new Matrix[4];

    /* renamed from: d */
    public final PointF f62632d = new PointF();

    /* renamed from: e */
    public final Path f62633e = new Path();

    /* renamed from: f */
    public final Path f62634f = new Path();

    /* renamed from: g */
    public final C19008c f62635g = new C19008c();

    /* renamed from: h */
    public final float[] f62636h = new float[2];

    /* renamed from: i */
    public final float[] f62637i = new float[2];

    /* renamed from: j */
    public final Path f62638j = new Path();

    /* renamed from: k */
    public final Path f62639k = new Path();

    /* renamed from: l */
    public boolean f62640l = true;

    /* compiled from: ShapeAppearancePathProvider.java */
    /* renamed from: com.google.android.material.shape.b$a */
    public static class a {

        /* renamed from: a */
        public static final C19007b f62641a = new C19007b();
    }

    /* compiled from: ShapeAppearancePathProvider.java */
    /* renamed from: com.google.android.material.shape.b$b */
    public interface b {
        /* renamed from: a */
        void mo51318a(C19008c c19008c, Matrix matrix, int i14);

        /* renamed from: b */
        void mo51319b(C19008c c19008c, Matrix matrix, int i14);
    }

    /* compiled from: ShapeAppearancePathProvider.java */
    /* renamed from: com.google.android.material.shape.b$c */
    public static final class c {

        /* renamed from: a */
        @NonNull
        public final C19006a f62642a;

        /* renamed from: b */
        @NonNull
        public final Path f62643b;

        /* renamed from: c */
        @NonNull
        public final RectF f62644c;

        /* renamed from: d */
        public final b f62645d;

        /* renamed from: e */
        public final float f62646e;

        public c(@NonNull C19006a c19006a, float f14, RectF rectF, b bVar, Path path) {
            this.f62645d = bVar;
            this.f62642a = c19006a;
            this.f62646e = f14;
            this.f62644c = rectF;
            this.f62643b = path;
        }
    }

    public C19007b() {
        for (int i14 = 0; i14 < 4; i14++) {
            this.f62629a[i14] = new C19008c();
            this.f62630b[i14] = new Matrix();
            this.f62631c[i14] = new Matrix();
        }
    }

    @NonNull
    /* renamed from: k */
    public static C19007b m51378k() {
        return a.f62641a;
    }

    /* renamed from: a */
    public final float m51379a(int i14) {
        return ((i14 + 1) % 4) * 90;
    }

    /* renamed from: b */
    public final void m51380b(@NonNull c cVar, int i14) {
        this.f62636h[0] = this.f62629a[i14].m51402k();
        this.f62636h[1] = this.f62629a[i14].m51403l();
        this.f62630b[i14].mapPoints(this.f62636h);
        if (i14 == 0) {
            Path path = cVar.f62643b;
            float[] fArr = this.f62636h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f62643b;
            float[] fArr2 = this.f62636h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f62629a[i14].m51395d(this.f62630b[i14], cVar.f62643b);
        b bVar = cVar.f62645d;
        if (bVar != null) {
            bVar.mo51318a(this.f62629a[i14], this.f62630b[i14], i14);
        }
    }

    /* renamed from: c */
    public final void m51381c(@NonNull c cVar, int i14) {
        int i15 = (i14 + 1) % 4;
        this.f62636h[0] = this.f62629a[i14].m51400i();
        this.f62636h[1] = this.f62629a[i14].m51401j();
        this.f62630b[i14].mapPoints(this.f62636h);
        this.f62637i[0] = this.f62629a[i15].m51402k();
        this.f62637i[1] = this.f62629a[i15].m51403l();
        this.f62630b[i15].mapPoints(this.f62637i);
        float f14 = this.f62636h[0];
        float[] fArr = this.f62637i;
        float fMax = Math.max(((float) Math.hypot(f14 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fM51387i = m51387i(cVar.f62644c, i14);
        this.f62635g.m51405n(0.0f, 0.0f);
        C85708f c85708fM51388j = m51388j(i14, cVar.f62642a);
        c85708fM51388j.mo50077c(fMax, fM51387i, cVar.f62646e, this.f62635g);
        this.f62638j.reset();
        this.f62635g.m51395d(this.f62631c[i14], this.f62638j);
        if (this.f62640l && (c85708fM51388j.m269162a() || m51389l(this.f62638j, i14) || m51389l(this.f62638j, i15))) {
            Path path = this.f62638j;
            path.op(path, this.f62634f, Path.Op.DIFFERENCE);
            this.f62636h[0] = this.f62635g.m51402k();
            this.f62636h[1] = this.f62635g.m51403l();
            this.f62631c[i14].mapPoints(this.f62636h);
            Path path2 = this.f62633e;
            float[] fArr2 = this.f62636h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.f62635g.m51395d(this.f62631c[i14], this.f62633e);
        } else {
            this.f62635g.m51395d(this.f62631c[i14], cVar.f62643b);
        }
        b bVar = cVar.f62645d;
        if (bVar != null) {
            bVar.mo51319b(this.f62635g, this.f62631c[i14], i14);
        }
    }

    /* renamed from: d */
    public void m51382d(C19006a c19006a, float f14, RectF rectF, @NonNull Path path) {
        m51383e(c19006a, f14, rectF, null, path);
    }

    /* renamed from: e */
    public void m51383e(C19006a c19006a, float f14, RectF rectF, b bVar, @NonNull Path path) {
        path.rewind();
        this.f62633e.rewind();
        this.f62634f.rewind();
        this.f62634f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c19006a, f14, rectF, bVar, path);
        for (int i14 = 0; i14 < 4; i14++) {
            m51390m(cVar, i14);
            m51391n(i14);
        }
        for (int i15 = 0; i15 < 4; i15++) {
            m51380b(cVar, i15);
            m51381c(cVar, i15);
        }
        path.close();
        this.f62633e.close();
        if (this.f62633e.isEmpty()) {
            return;
        }
        path.op(this.f62633e, Path.Op.UNION);
    }

    /* renamed from: f */
    public final void m51384f(int i14, @NonNull RectF rectF, @NonNull PointF pointF) {
        if (i14 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i14 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i14 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* renamed from: g */
    public final InterfaceC85705c m51385g(int i14, @NonNull C19006a c19006a) {
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? c19006a.m51340t() : c19006a.m51338r() : c19006a.m51331j() : c19006a.m51333l();
    }

    /* renamed from: h */
    public final C85706d m51386h(int i14, @NonNull C19006a c19006a) {
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? c19006a.m51339s() : c19006a.m51337q() : c19006a.m51330i() : c19006a.m51332k();
    }

    /* renamed from: i */
    public final float m51387i(@NonNull RectF rectF, int i14) {
        float[] fArr = this.f62636h;
        C19008c c19008c = this.f62629a[i14];
        fArr[0] = c19008c.f62649c;
        fArr[1] = c19008c.f62650d;
        this.f62630b[i14].mapPoints(fArr);
        return (i14 == 1 || i14 == 3) ? Math.abs(rectF.centerX() - this.f62636h[0]) : Math.abs(rectF.centerY() - this.f62636h[1]);
    }

    /* renamed from: j */
    public final C85708f m51388j(int i14, @NonNull C19006a c19006a) {
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? c19006a.m51335o() : c19006a.m51336p() : c19006a.m51334n() : c19006a.m51329h();
    }

    /* renamed from: l */
    public final boolean m51389l(Path path, int i14) {
        this.f62639k.reset();
        this.f62629a[i14].m51395d(this.f62630b[i14], this.f62639k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f62639k.computeBounds(rectF, true);
        path.op(this.f62639k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* renamed from: m */
    public final void m51390m(@NonNull c cVar, int i14) {
        m51386h(i14, cVar.f62642a).m269161b(this.f62629a[i14], 90.0f, cVar.f62646e, cVar.f62644c, m51385g(i14, cVar.f62642a));
        float fM51379a = m51379a(i14);
        this.f62630b[i14].reset();
        m51384f(i14, cVar.f62644c, this.f62632d);
        Matrix matrix = this.f62630b[i14];
        PointF pointF = this.f62632d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f62630b[i14].preRotate(fM51379a);
    }

    /* renamed from: n */
    public final void m51391n(int i14) {
        this.f62636h[0] = this.f62629a[i14].m51400i();
        this.f62636h[1] = this.f62629a[i14].m51401j();
        this.f62630b[i14].mapPoints(this.f62636h);
        float fM51379a = m51379a(i14);
        this.f62631c[i14].reset();
        Matrix matrix = this.f62631c[i14];
        float[] fArr = this.f62636h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f62631c[i14].preRotate(fM51379a);
    }
}
