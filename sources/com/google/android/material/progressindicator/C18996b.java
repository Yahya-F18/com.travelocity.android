package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import nl3.C55414a;
import ul3.C75966f;

/* compiled from: LinearDrawingDelegate.java */
/* renamed from: com.google.android.material.progressindicator.b */
/* loaded from: classes10.dex */
public final class C18996b extends AbstractC18995a<C75966f> {

    /* renamed from: c */
    public float f62501c;

    /* renamed from: d */
    public float f62502d;

    /* renamed from: e */
    public float f62503e;

    /* renamed from: f */
    public Path f62504f;

    public C18996b(@NonNull C75966f c75966f) {
        super(c75966f);
        this.f62501c = 300.0f;
    }

    @Override // com.google.android.material.progressindicator.AbstractC18995a
    /* renamed from: a */
    public void mo51223a(@NonNull Canvas canvas, @NonNull Rect rect, float f14) {
        this.f62501c = rect.width();
        float f15 = ((C75966f) this.f62499a).f307824a;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - ((C75966f) this.f62499a).f307824a) / 2.0f));
        if (((C75966f) this.f62499a).f307856i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f62500b.mo51189k() && ((C75966f) this.f62499a).f307828e == 1) || (this.f62500b.mo51188j() && ((C75966f) this.f62499a).f307829f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f62500b.mo51189k() || this.f62500b.mo51188j()) {
            canvas.translate(0.0f, (((C75966f) this.f62499a).f307824a * (f14 - 1.0f)) / 2.0f);
        }
        float f16 = this.f62501c;
        canvas.clipRect((-f16) / 2.0f, (-f15) / 2.0f, f16 / 2.0f, f15 / 2.0f);
        S s14 = this.f62499a;
        this.f62502d = ((C75966f) s14).f307824a * f14;
        this.f62503e = ((C75966f) s14).f307825b * f14;
    }

    @Override // com.google.android.material.progressindicator.AbstractC18995a
    /* renamed from: b */
    public void mo51224b(@NonNull Canvas canvas, @NonNull Paint paint, float f14, float f15, int i14) {
        if (f14 == f15) {
            return;
        }
        float f16 = this.f62501c;
        float f17 = (-f16) / 2.0f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i14);
        canvas.save();
        canvas.clipPath(this.f62504f);
        float f18 = this.f62502d;
        RectF rectF = new RectF(((f14 * f16) + f17) - (this.f62503e * 2.0f), (-f18) / 2.0f, f17 + (f15 * f16), f18 / 2.0f);
        float f19 = this.f62503e;
        canvas.drawRoundRect(rectF, f19, f19, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.AbstractC18995a
    /* renamed from: c */
    public void mo51225c(@NonNull Canvas canvas, @NonNull Paint paint) {
        int iM172598a = C55414a.m172598a(((C75966f) this.f62499a).f307827d, this.f62500b.getAlpha());
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iM172598a);
        Path path = new Path();
        this.f62504f = path;
        float f14 = this.f62501c;
        float f15 = this.f62502d;
        RectF rectF = new RectF((-f14) / 2.0f, (-f15) / 2.0f, f14 / 2.0f, f15 / 2.0f);
        float f16 = this.f62503e;
        path.addRoundRect(rectF, f16, f16, Path.Direction.CCW);
        canvas.drawPath(this.f62504f, paint);
    }

    @Override // com.google.android.material.progressindicator.AbstractC18995a
    /* renamed from: d */
    public int mo51226d() {
        return ((C75966f) this.f62499a).f307824a;
    }

    @Override // com.google.android.material.progressindicator.AbstractC18995a
    /* renamed from: e */
    public int mo51227e() {
        return -1;
    }
}
