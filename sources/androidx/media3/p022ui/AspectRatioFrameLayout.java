package androidx.media3.p022ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes12.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: d */
    public final RunnableC4528c f25162d;

    /* renamed from: e */
    public float f25163e;

    /* renamed from: f */
    public int f25164f;

    /* renamed from: androidx.media3.ui.AspectRatioFrameLayout$b */
    public interface InterfaceC4527b {
    }

    /* renamed from: androidx.media3.ui.AspectRatioFrameLayout$c */
    public final class RunnableC4528c implements Runnable {

        /* renamed from: d */
        public float f25165d;

        /* renamed from: e */
        public float f25166e;

        /* renamed from: f */
        public boolean f25167f;

        /* renamed from: g */
        public boolean f25168g;

        public RunnableC4528c() {
        }

        /* renamed from: a */
        public void m21670a(float f14, float f15, boolean z14) {
            this.f25165d = f14;
            this.f25166e = f15;
            this.f25167f = z14;
            if (this.f25168g) {
                return;
            }
            this.f25168g = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25168g = false;
            AspectRatioFrameLayout.m21669a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25164f = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4548R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f25164f = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f25162d = new RunnableC4528c();
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC4527b m21669a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f25164f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        float f14;
        float f15;
        super.onMeasure(i14, i15);
        if (this.f25163e <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f16 = measuredWidth;
        float f17 = measuredHeight;
        float f18 = f16 / f17;
        float f19 = (this.f25163e / f18) - 1.0f;
        if (Math.abs(f19) <= 0.01f) {
            this.f25162d.m21670a(this.f25163e, f18, false);
            return;
        }
        int i16 = this.f25164f;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 == 2) {
                    f14 = this.f25163e;
                } else if (i16 == 4) {
                    if (f19 > 0.0f) {
                        f14 = this.f25163e;
                    } else {
                        f15 = this.f25163e;
                    }
                }
                measuredWidth = (int) (f17 * f14);
            } else {
                f15 = this.f25163e;
            }
            measuredHeight = (int) (f16 / f15);
        } else if (f19 > 0.0f) {
            f15 = this.f25163e;
            measuredHeight = (int) (f16 / f15);
        } else {
            f14 = this.f25163e;
            measuredWidth = (int) (f17 * f14);
        }
        this.f25162d.m21670a(this.f25163e, f18, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f14) {
        if (this.f25163e != f14) {
            this.f25163e = f14;
            requestLayout();
        }
    }

    public void setResizeMode(int i14) {
        if (this.f25164f != i14) {
            this.f25164f = i14;
            requestLayout();
        }
    }

    public void setAspectRatioListener(InterfaceC4527b interfaceC4527b) {
    }
}
