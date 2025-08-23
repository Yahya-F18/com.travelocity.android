package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p660v2.C77127a;
import p660v2.C77131e;

/* loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* renamed from: m */
    public int f20664m;

    /* renamed from: n */
    public int f20665n;

    /* renamed from: o */
    public C77127a f20666o;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f20666o.m241913w1();
    }

    public int getMargin() {
        return this.f20666o.m241915y1();
    }

    public int getType() {
        return this.f20664m;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo15805n(AttributeSet attributeSet) {
        super.mo15805n(attributeSet);
        this.f20666o = new C77127a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3711R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f20666o.m241905B1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f20666o.m241907D1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f20670g = this.f20666o;
        m16033t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo15806o(C77131e c77131e, boolean z14) {
        m16019u(c77131e, this.f20664m, z14);
    }

    public void setAllowsGoneWidget(boolean z14) {
        this.f20666o.m241905B1(z14);
    }

    public void setDpMargin(int i14) {
        this.f20666o.m241907D1((int) ((i14 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i14) {
        this.f20666o.m241907D1(i14);
    }

    public void setType(int i14) {
        this.f20664m = i14;
    }

    /* renamed from: u */
    public final void m16019u(C77131e c77131e, int i14, boolean z14) {
        this.f20665n = i14;
        if (z14) {
            int i15 = this.f20664m;
            if (i15 == 5) {
                this.f20665n = 1;
            } else if (i15 == 6) {
                this.f20665n = 0;
            }
        } else {
            int i16 = this.f20664m;
            if (i16 == 5) {
                this.f20665n = 0;
            } else if (i16 == 6) {
                this.f20665n = 1;
            }
        }
        if (c77131e instanceof C77127a) {
            ((C77127a) c77131e).m241906C1(this.f20665n);
        }
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
