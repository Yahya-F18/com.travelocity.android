package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: FlexboxItemDecoration.java */
/* renamed from: com.google.android.flexbox.d */
/* loaded from: classes10.dex */
public class C18788d extends RecyclerView.AbstractC4677o {

    /* renamed from: c */
    public static final int[] f61262c = {android.R.attr.listDivider};

    /* renamed from: a */
    public Drawable f61263a;

    /* renamed from: b */
    public int f61264b;

    public C18788d(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f61262c);
        this.f61263a = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(3);
    }

    /* renamed from: a */
    public final void m49742a(Canvas canvas, RecyclerView recyclerView) {
        int top;
        int intrinsicHeight;
        int left;
        int right;
        int i14;
        int iMin;
        int left2;
        if (m49745d()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left3 = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right2 = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = recyclerView.getChildAt(i15);
                RecyclerView.C4679q c4679q = (RecyclerView.C4679q) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    intrinsicHeight = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin;
                    top = this.f61263a.getIntrinsicHeight() + intrinsicHeight;
                } else {
                    top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4679q).topMargin;
                    intrinsicHeight = top - this.f61263a.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.mo49555k()) {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c4679q).leftMargin;
                    right = childAt.getRight();
                    i14 = ((ViewGroup.MarginLayoutParams) c4679q).rightMargin;
                } else if (flexboxLayoutManager.m49591L()) {
                    iMin = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin + this.f61263a.getIntrinsicWidth(), right2);
                    left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c4679q).leftMargin;
                    this.f61263a.setBounds(left2, intrinsicHeight, iMin, top);
                    this.f61263a.draw(canvas);
                } else {
                    left = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c4679q).leftMargin) - this.f61263a.getIntrinsicWidth(), left3);
                    right = childAt.getRight();
                    i14 = ((ViewGroup.MarginLayoutParams) c4679q).rightMargin;
                }
                int i16 = left;
                iMin = right + i14;
                left2 = i16;
                this.f61263a.setBounds(left2, intrinsicHeight, iMin, top);
                this.f61263a.draw(canvas);
            }
        }
    }

    /* renamed from: b */
    public final void m49743b(Canvas canvas, RecyclerView recyclerView) {
        int left;
        int intrinsicWidth;
        int iMax;
        int bottom;
        int i14;
        int i15;
        if (m49746e()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = recyclerView.getChildAt(i16);
                RecyclerView.C4679q c4679q = (RecyclerView.C4679q) childAt.getLayoutParams();
                if (flexboxLayoutManager.m49591L()) {
                    intrinsicWidth = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin;
                    left = this.f61263a.getIntrinsicWidth() + intrinsicWidth;
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c4679q).leftMargin;
                    intrinsicWidth = left - this.f61263a.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo49555k()) {
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4679q).topMargin;
                    bottom = childAt.getBottom();
                    i14 = ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin;
                } else if (flexDirection == 3) {
                    int iMin = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin + this.f61263a.getIntrinsicHeight(), bottom2);
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4679q).topMargin;
                    i15 = iMin;
                    this.f61263a.setBounds(intrinsicWidth, iMax, left, i15);
                    this.f61263a.draw(canvas);
                } else {
                    iMax = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) c4679q).topMargin) - this.f61263a.getIntrinsicHeight(), top);
                    bottom = childAt.getBottom();
                    i14 = ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin;
                }
                i15 = bottom + i14;
                this.f61263a.setBounds(intrinsicWidth, iMax, left, i15);
                this.f61263a.draw(canvas);
            }
        }
    }

    /* renamed from: c */
    public final boolean m49744c(int i14, List<C18786b> list, FlexboxLayoutManager flexboxLayoutManager) {
        int iM49588I = flexboxLayoutManager.m49588I(i14);
        if ((iM49588I == -1 || iM49588I >= flexboxLayoutManager.getFlexLinesInternal().size() || flexboxLayoutManager.getFlexLinesInternal().get(iM49588I).f61249o != i14) && i14 != 0) {
            return list.size() != 0 && list.get(list.size() - 1).f61250p == i14 - 1;
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m49745d() {
        return (this.f61264b & 1) > 0;
    }

    /* renamed from: e */
    public final boolean m49746e() {
        return (this.f61264b & 2) > 0;
    }

    /* renamed from: f */
    public final void m49747f(Rect rect, int i14, FlexboxLayoutManager flexboxLayoutManager, List<C18786b> list) {
        if (list.size() == 0 || flexboxLayoutManager.m49588I(i14) == 0) {
            return;
        }
        if (flexboxLayoutManager.mo49555k()) {
            if (m49745d()) {
                rect.top = this.f61263a.getIntrinsicHeight();
                rect.bottom = 0;
                return;
            } else {
                rect.top = 0;
                rect.bottom = 0;
                return;
            }
        }
        if (m49746e()) {
            if (flexboxLayoutManager.m49591L()) {
                rect.right = this.f61263a.getIntrinsicWidth();
                rect.left = 0;
            } else {
                rect.left = this.f61263a.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    /* renamed from: g */
    public final void m49748g(Rect rect, int i14, FlexboxLayoutManager flexboxLayoutManager, List<C18786b> list, int i15) {
        if (m49744c(i14, list, flexboxLayoutManager)) {
            return;
        }
        if (flexboxLayoutManager.mo49555k()) {
            if (!m49746e()) {
                rect.left = 0;
                rect.right = 0;
                return;
            } else if (flexboxLayoutManager.m49591L()) {
                rect.right = this.f61263a.getIntrinsicWidth();
                rect.left = 0;
                return;
            } else {
                rect.left = this.f61263a.getIntrinsicWidth();
                rect.right = 0;
                return;
            }
        }
        if (!m49745d()) {
            rect.top = 0;
            rect.bottom = 0;
        } else if (i15 == 3) {
            rect.bottom = this.f61263a.getIntrinsicHeight();
            rect.top = 0;
        } else {
            rect.top = this.f61263a.getIntrinsicHeight();
            rect.bottom = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, @NonNull RecyclerView.C4659a0 c4659a0) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            return;
        }
        if (!m49745d() && !m49746e()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        List<C18786b> listM49587H = flexboxLayoutManager.m49587H();
        m49748g(rect, childAdapterPosition, flexboxLayoutManager, listM49587H, flexboxLayoutManager.getFlexDirection());
        m49747f(rect, childAdapterPosition, flexboxLayoutManager, listM49587H);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.C4659a0 c4659a0) {
        m49742a(canvas, recyclerView);
        m49743b(canvas, recyclerView);
    }

    public void setDrawable(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.f61263a = drawable;
    }

    public void setOrientation(int i14) {
        this.f61264b = i14;
    }
}
