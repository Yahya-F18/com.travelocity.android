package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.InterfaceC3701i {

    /* renamed from: m */
    public boolean f20423m;

    /* renamed from: n */
    public boolean f20424n;

    /* renamed from: o */
    public float f20425o;

    /* renamed from: p */
    public View[] f20426p;

    public float getProgress() {
        return this.f20425o;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo15805n(AttributeSet attributeSet) {
        super.mo15805n(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3711R.styleable.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.MotionHelper_onShow) {
                    this.f20423m = typedArrayObtainStyledAttributes.getBoolean(index, this.f20423m);
                } else if (index == C3711R.styleable.MotionHelper_onHide) {
                    this.f20424n = typedArrayObtainStyledAttributes.getBoolean(index, this.f20424n);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f14) {
        this.f20425o = f14;
        int i14 = 0;
        if (this.f20668e > 0) {
            this.f20426p = m16028m((ConstraintLayout) getParent());
            while (i14 < this.f20668e) {
                m15808A(this.f20426p[i14], f14);
                i14++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i14 < childCount) {
            View childAt = viewGroup.getChildAt(i14);
            if (!(childAt instanceof MotionHelper)) {
                m15808A(childAt, f14);
            }
            i14++;
        }
    }

    /* renamed from: u */
    public boolean m15813u() {
        return false;
    }

    /* renamed from: v */
    public boolean m15814v() {
        return this.f20424n;
    }

    /* renamed from: w */
    public boolean m15815w() {
        return this.f20423m;
    }

    /* renamed from: x */
    public void m15816x(MotionLayout motionLayout) {
    }

    /* renamed from: y */
    public void m15817y(Canvas canvas) {
    }

    /* renamed from: z */
    public void m15818z(Canvas canvas) {
    }

    /* renamed from: A */
    public void m15808A(View view, float f14) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3701i
    /* renamed from: b */
    public void mo15810b(MotionLayout motionLayout, int i14) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3701i
    /* renamed from: c */
    public void mo15811c(MotionLayout motionLayout, int i14, int i15) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3701i
    /* renamed from: a */
    public void mo15809a(MotionLayout motionLayout, int i14, int i15, float f14) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC3701i
    /* renamed from: d */
    public void mo15812d(MotionLayout motionLayout, int i14, boolean z14, float f14) {
    }
}
