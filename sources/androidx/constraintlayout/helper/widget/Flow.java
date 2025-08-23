package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.VirtualLayout;
import p660v2.C77131e;
import p660v2.C77133g;
import p660v2.C77138l;

/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: o */
    public C77133g f20422o;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: n */
    public void mo15805n(AttributeSet attributeSet) {
        super.mo15805n(attributeSet);
        this.f20422o = new C77133g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3711R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f20422o.m242119F2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_padding) {
                    this.f20422o.m242176K1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.f20422o.m242181P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f20422o.m242178M1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f20422o.m242179N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f20422o.m242182Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f20422o.m242180O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f20422o.m242177L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f20422o.m242124K2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f20422o.m242139z2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f20422o.m242123J2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f20422o.m242133t2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f20422o.m242114B2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f20422o.m242135v2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f20422o.m242116D2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f20422o.m242137x2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f20422o.m242132s2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f20422o.m242113A2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f20422o.m242134u2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f20422o.m242115C2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f20422o.m242121H2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f20422o.m242136w2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f20422o.m242120G2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f20422o.m242138y2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f20422o.m242122I2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f20422o.m242118E2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f20670g = this.f20422o;
        m16033t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* renamed from: o */
    public void mo15806o(C77131e c77131e, boolean z14) {
        this.f20422o.m242183v1(z14);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i14, int i15) {
        mo15807u(this.f20422o, i14, i15);
    }

    public void setFirstHorizontalBias(float f14) {
        this.f20422o.m242132s2(f14);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i14) {
        this.f20422o.m242133t2(i14);
        requestLayout();
    }

    public void setFirstVerticalBias(float f14) {
        this.f20422o.m242134u2(f14);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i14) {
        this.f20422o.m242135v2(i14);
        requestLayout();
    }

    public void setHorizontalAlign(int i14) {
        this.f20422o.m242136w2(i14);
        requestLayout();
    }

    public void setHorizontalBias(float f14) {
        this.f20422o.m242137x2(f14);
        requestLayout();
    }

    public void setHorizontalGap(int i14) {
        this.f20422o.m242138y2(i14);
        requestLayout();
    }

    public void setHorizontalStyle(int i14) {
        this.f20422o.m242139z2(i14);
        requestLayout();
    }

    public void setLastHorizontalBias(float f14) {
        this.f20422o.m242113A2(f14);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i14) {
        this.f20422o.m242114B2(i14);
        requestLayout();
    }

    public void setLastVerticalBias(float f14) {
        this.f20422o.m242115C2(f14);
        requestLayout();
    }

    public void setLastVerticalStyle(int i14) {
        this.f20422o.m242116D2(i14);
        requestLayout();
    }

    public void setMaxElementsWrap(int i14) {
        this.f20422o.m242118E2(i14);
        requestLayout();
    }

    public void setOrientation(int i14) {
        this.f20422o.m242119F2(i14);
        requestLayout();
    }

    public void setPadding(int i14) {
        this.f20422o.m242176K1(i14);
        requestLayout();
    }

    public void setPaddingBottom(int i14) {
        this.f20422o.m242177L1(i14);
        requestLayout();
    }

    public void setPaddingLeft(int i14) {
        this.f20422o.m242179N1(i14);
        requestLayout();
    }

    public void setPaddingRight(int i14) {
        this.f20422o.m242180O1(i14);
        requestLayout();
    }

    public void setPaddingTop(int i14) {
        this.f20422o.m242182Q1(i14);
        requestLayout();
    }

    public void setVerticalAlign(int i14) {
        this.f20422o.m242120G2(i14);
        requestLayout();
    }

    public void setVerticalBias(float f14) {
        this.f20422o.m242121H2(f14);
        requestLayout();
    }

    public void setVerticalGap(int i14) {
        this.f20422o.m242122I2(i14);
        requestLayout();
    }

    public void setVerticalStyle(int i14) {
        this.f20422o.m242123J2(i14);
        requestLayout();
    }

    public void setWrapMode(int i14) {
        this.f20422o.m242124K2(i14);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* renamed from: u */
    public void mo15807u(C77138l c77138l, int i14, int i15) {
        int mode = View.MeasureSpec.getMode(i14);
        int size = View.MeasureSpec.getSize(i14);
        int mode2 = View.MeasureSpec.getMode(i15);
        int size2 = View.MeasureSpec.getSize(i15);
        if (c77138l == null) {
            setMeasuredDimension(0, 0);
        } else {
            c77138l.mo242117E1(mode, size, mode2, size2);
            setMeasuredDimension(c77138l.m242187z1(), c77138l.m242186y1());
        }
    }
}
