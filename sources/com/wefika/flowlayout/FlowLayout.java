package com.wefika.flowlayout;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

@TargetApi(14)
/* loaded from: classes11.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: d */
    public int f70102d;

    /* renamed from: e */
    public final List<List<View>> f70103e;

    /* renamed from: f */
    public final List<Integer> f70104f;

    /* renamed from: g */
    public final List<Integer> f70105g;

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public static boolean m59314d() {
        return true;
    }

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20406a generateDefaultLayoutParams() {
        return new C20406a(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C20406a generateLayoutParams(AttributeSet attributeSet) {
        return new C20406a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C20406a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C20406a(layoutParams);
    }

    public int getGravity() {
        return this.f70102d;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0173  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wefika.flowlayout.FlowLayout.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3 A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r19, int r20) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wefika.flowlayout.FlowLayout.onMeasure(int, int):void");
    }

    @TargetApi(14)
    public void setGravity(int i14) {
        if (this.f70102d != i14) {
            if ((8388615 & i14) == 0) {
                i14 |= m59314d() ? 8388611 : 3;
            }
            if ((i14 & 112) == 0) {
                i14 |= 48;
            }
            this.f70102d = i14;
            requestLayout();
        }
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f70102d = (m59314d() ? 8388611 : 3) | 48;
        this.f70103e = new ArrayList();
        this.f70104f = new ArrayList();
        this.f70105g = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C20407R.styleable.FlowLayout, i14, 0);
        try {
            int i15 = typedArrayObtainStyledAttributes.getInt(C20407R.styleable.FlowLayout_android_gravity, -1);
            if (i15 > 0) {
                setGravity(i15);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.wefika.flowlayout.FlowLayout$a */
    public static class C20406a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f70106a;

        public C20406a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f70106a = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C20407R.styleable.FlowLayout_Layout);
            try {
                this.f70106a = typedArrayObtainStyledAttributes.getInt(C20407R.styleable.FlowLayout_Layout_android_layout_gravity, -1);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        public C20406a(int i14, int i15) {
            super(i14, i15);
            this.f70106a = -1;
        }

        public C20406a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f70106a = -1;
        }
    }
}
