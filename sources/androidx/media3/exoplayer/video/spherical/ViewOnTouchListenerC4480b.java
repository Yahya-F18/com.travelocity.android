package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.exoplayer.video.spherical.C4479a;

/* compiled from: TouchTracker.java */
/* renamed from: androidx.media3.exoplayer.video.spherical.b */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC4480b extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C4479a.a {

    /* renamed from: f */
    public final a f25008f;

    /* renamed from: g */
    public final float f25009g;

    /* renamed from: h */
    public final GestureDetector f25010h;

    /* renamed from: d */
    public final PointF f25006d = new PointF();

    /* renamed from: e */
    public final PointF f25007e = new PointF();

    /* renamed from: i */
    public volatile float f25011i = 3.1415927f;

    /* compiled from: TouchTracker.java */
    /* renamed from: androidx.media3.exoplayer.video.spherical.b$a */
    public interface a {
        /* renamed from: b */
        void mo21582b(PointF pointF);

        default boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public ViewOnTouchListenerC4480b(Context context, a aVar, float f14) {
        this.f25008f = aVar;
        this.f25009g = f14;
        this.f25010h = new GestureDetector(context, this);
    }

    @Override // androidx.media3.exoplayer.video.spherical.C4479a.a
    /* renamed from: a */
    public void mo21581a(float[] fArr, float f14) {
        this.f25011i = -f14;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f25006d.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f14, float f15) {
        float x14 = (motionEvent2.getX() - this.f25006d.x) / this.f25009g;
        float y14 = motionEvent2.getY();
        PointF pointF = this.f25006d;
        float f16 = (y14 - pointF.y) / this.f25009g;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d14 = this.f25011i;
        float fCos = (float) Math.cos(d14);
        float fSin = (float) Math.sin(d14);
        PointF pointF2 = this.f25007e;
        pointF2.x -= (fCos * x14) - (fSin * f16);
        float f17 = pointF2.y + (fSin * x14) + (fCos * f16);
        pointF2.y = f17;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f17));
        this.f25008f.mo21582b(this.f25007e);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f25008f.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f25010h.onTouchEvent(motionEvent);
    }
}
