package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* renamed from: d */
    public C3714c f20761d;

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3710a generateDefaultLayoutParams() {
        return new C3710a(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3710a generateLayoutParams(AttributeSet attributeSet) {
        return new C3710a(getContext(), attributeSet);
    }

    public C3714c getConstraintSet() {
        if (this.f20761d == null) {
            this.f20761d = new C3714c();
        }
        this.f20761d.m16092p(this);
        return this.f20761d;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.C3708b(layoutParams);
    }

    /* renamed from: androidx.constraintlayout.widget.Constraints$a */
    public static class C3710a extends ConstraintLayout.C3708b {

        /* renamed from: A0 */
        public float f20762A0;

        /* renamed from: B0 */
        public float f20763B0;

        /* renamed from: C0 */
        public float f20764C0;

        /* renamed from: D0 */
        public float f20765D0;

        /* renamed from: E0 */
        public float f20766E0;

        /* renamed from: F0 */
        public float f20767F0;

        /* renamed from: G0 */
        public float f20768G0;

        /* renamed from: H0 */
        public float f20769H0;

        /* renamed from: I0 */
        public float f20770I0;

        /* renamed from: J0 */
        public float f20771J0;

        /* renamed from: x0 */
        public float f20772x0;

        /* renamed from: y0 */
        public boolean f20773y0;

        /* renamed from: z0 */
        public float f20774z0;

        public C3710a(int i14, int i15) {
            super(i14, i15);
            this.f20772x0 = 1.0f;
            this.f20773y0 = false;
            this.f20774z0 = 0.0f;
            this.f20762A0 = 0.0f;
            this.f20763B0 = 0.0f;
            this.f20764C0 = 0.0f;
            this.f20765D0 = 1.0f;
            this.f20766E0 = 1.0f;
            this.f20767F0 = 0.0f;
            this.f20768G0 = 0.0f;
            this.f20769H0 = 0.0f;
            this.f20770I0 = 0.0f;
            this.f20771J0 = 0.0f;
        }

        public C3710a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f20772x0 = 1.0f;
            this.f20773y0 = false;
            this.f20774z0 = 0.0f;
            this.f20762A0 = 0.0f;
            this.f20763B0 = 0.0f;
            this.f20764C0 = 0.0f;
            this.f20765D0 = 1.0f;
            this.f20766E0 = 1.0f;
            this.f20767F0 = 0.0f;
            this.f20768G0 = 0.0f;
            this.f20769H0 = 0.0f;
            this.f20770I0 = 0.0f;
            this.f20771J0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.ConstraintSet_android_alpha) {
                    this.f20772x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20772x0);
                } else if (index == C3711R.styleable.ConstraintSet_android_elevation) {
                    this.f20774z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20774z0);
                    this.f20773y0 = true;
                } else if (index == C3711R.styleable.ConstraintSet_android_rotationX) {
                    this.f20763B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20763B0);
                } else if (index == C3711R.styleable.ConstraintSet_android_rotationY) {
                    this.f20764C0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20764C0);
                } else if (index == C3711R.styleable.ConstraintSet_android_rotation) {
                    this.f20762A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20762A0);
                } else if (index == C3711R.styleable.ConstraintSet_android_scaleX) {
                    this.f20765D0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20765D0);
                } else if (index == C3711R.styleable.ConstraintSet_android_scaleY) {
                    this.f20766E0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20766E0);
                } else if (index == C3711R.styleable.ConstraintSet_android_transformPivotX) {
                    this.f20767F0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20767F0);
                } else if (index == C3711R.styleable.ConstraintSet_android_transformPivotY) {
                    this.f20768G0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20768G0);
                } else if (index == C3711R.styleable.ConstraintSet_android_translationX) {
                    this.f20769H0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20769H0);
                } else if (index == C3711R.styleable.ConstraintSet_android_translationY) {
                    this.f20770I0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20770I0);
                } else if (index == C3711R.styleable.ConstraintSet_android_translationZ) {
                    this.f20771J0 = typedArrayObtainStyledAttributes.getFloat(index, this.f20771J0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
    }
}
