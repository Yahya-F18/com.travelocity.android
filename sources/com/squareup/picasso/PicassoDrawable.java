package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.expedia.bookings.data.SuggestionResultType;
import com.squareup.picasso.C20383s;

/* loaded from: classes11.dex */
final class PicassoDrawable extends BitmapDrawable {

    /* renamed from: h */
    public static final Paint f69732h = new Paint();

    /* renamed from: a */
    public final boolean f69733a;

    /* renamed from: b */
    public final float f69734b;

    /* renamed from: c */
    public final C20383s.e f69735c;

    /* renamed from: d */
    public Drawable f69736d;

    /* renamed from: e */
    public long f69737e;

    /* renamed from: f */
    public boolean f69738f;

    /* renamed from: g */
    public int f69739g;

    public PicassoDrawable(Context context, Bitmap bitmap, Drawable drawable, C20383s.e eVar, boolean z14, boolean z15) {
        super(context.getResources(), bitmap);
        this.f69739g = SuggestionResultType.REGION;
        this.f69733a = z15;
        this.f69734b = context.getResources().getDisplayMetrics().density;
        this.f69735c = eVar;
        if (eVar == C20383s.e.MEMORY || z14) {
            return;
        }
        this.f69736d = drawable;
        this.f69738f = true;
        this.f69737e = SystemClock.uptimeMillis();
    }

    /* renamed from: b */
    public static Path m59122b(Point point, int i14) {
        Point point2 = new Point(point.x + i14, point.y);
        Point point3 = new Point(point.x, point.y + i14);
        Path path = new Path();
        path.moveTo(point.x, point.y);
        path.lineTo(point2.x, point2.y);
        path.lineTo(point3.x, point3.y);
        return path;
    }

    /* renamed from: c */
    public static void m59123c(ImageView imageView, Context context, Bitmap bitmap, C20383s.e eVar, boolean z14, boolean z15) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        imageView.setImageDrawable(new PicassoDrawable(context, bitmap, drawable, eVar, z14, z15));
    }

    /* renamed from: d */
    public static void m59124d(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof AnimationDrawable) {
            ((AnimationDrawable) imageView.getDrawable()).start();
        }
    }

    /* renamed from: a */
    public final void m59125a(Canvas canvas) {
        Paint paint = f69732h;
        paint.setColor(-1);
        canvas.drawPath(m59122b(new Point(0, 0), (int) (this.f69734b * 16.0f)), paint);
        paint.setColor(this.f69735c.f69858d);
        canvas.drawPath(m59122b(new Point(0, 0), (int) (this.f69734b * 15.0f)), paint);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f69738f) {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.f69737e) / 200.0f;
            if (fUptimeMillis >= 1.0f) {
                this.f69738f = false;
                this.f69736d = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.f69736d;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (this.f69739g * fUptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.f69739g);
            }
        } else {
            super.draw(canvas);
        }
        if (this.f69733a) {
            m59125a(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f69736d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f69739g = i14;
        Drawable drawable = this.f69736d;
        if (drawable != null) {
            drawable.setAlpha(i14);
        }
        super.setAlpha(i14);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f69736d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }
}
