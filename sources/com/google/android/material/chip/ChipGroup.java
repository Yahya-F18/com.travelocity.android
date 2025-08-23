package com.google.android.material.chip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.FlowLayout;
import java.util.List;
import p438n3.C53645j;

/* loaded from: classes10.dex */
public class ChipGroup extends FlowLayout {

    /* renamed from: l */
    public static final int f61915l = C18818R.style.Widget_MaterialComponents_ChipGroup;

    /* renamed from: h */
    public int f61916h;

    /* renamed from: i */
    public int f61917i;

    /* renamed from: j */
    public InterfaceC18904d f61918j;

    /* renamed from: k */
    public final int f61919k;

    /* renamed from: com.google.android.material.chip.ChipGroup$a */
    public class C18901a implements InterfaceC18904d {
        public C18901a(InterfaceC18903c interfaceC18903c) {
        }
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$b */
    public static class C18902b extends ViewGroup.MarginLayoutParams {
        public C18902b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C18902b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C18902b(int i14, int i15) {
            super(i14, i15);
        }
    }

    @Deprecated
    /* renamed from: com.google.android.material.chip.ChipGroup$c */
    public interface InterfaceC18903c {
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$d */
    public interface InterfaceC18904d {
    }

    /* renamed from: com.google.android.material.chip.ChipGroup$e */
    public class ViewGroupOnHierarchyChangeListenerC18905e implements ViewGroup.OnHierarchyChangeListener {
        /* renamed from: a */
        public static /* synthetic */ ViewGroup.OnHierarchyChangeListener m50602a(ViewGroupOnHierarchyChangeListenerC18905e viewGroupOnHierarchyChangeListenerC18905e, ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
            throw null;
        }
    }

    private int getVisibleChipCount() {
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            if ((getChildAt(i15) instanceof Chip) && m50600e(i15)) {
                i14++;
            }
        }
        return i14;
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* renamed from: c */
    public boolean mo50598c() {
        return super.mo50598c();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C18902b);
    }

    /* renamed from: d */
    public int m50599d(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            if ((childAt instanceof Chip) && m50600e(i15)) {
                if (((Chip) childAt) == view) {
                    return i14;
                }
                i14++;
            }
        }
        return -1;
    }

    /* renamed from: e */
    public final boolean m50600e(int i14) {
        return getChildAt(i14).getVisibility() == 0;
    }

    /* renamed from: f */
    public boolean m50601f() {
        throw null;
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C18902b(-2, -2);
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C18902b(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        throw null;
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        throw null;
    }

    public int getChipSpacingHorizontal() {
        return this.f61916h;
    }

    public int getChipSpacingVertical() {
        return this.f61917i;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (this.f61919k != -1) {
            throw null;
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C53645j.m168124W0(accessibilityNodeInfo).m168189i0(C53645j.e.m168252a(getRowCount(), mo50598c() ? getVisibleChipCount() : -1, false, m50601f() ? 1 : 2));
    }

    public void setChipSpacing(int i14) {
        setChipSpacingHorizontal(i14);
        setChipSpacingVertical(i14);
    }

    public void setChipSpacingHorizontal(int i14) {
        if (this.f61916h != i14) {
            this.f61916h = i14;
            setItemSpacing(i14);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i14) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i14));
    }

    public void setChipSpacingResource(int i14) {
        setChipSpacing(getResources().getDimensionPixelOffset(i14));
    }

    public void setChipSpacingVertical(int i14) {
        if (this.f61917i != i14) {
            this.f61917i = i14;
            setLineSpacing(i14);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i14) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i14));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i14) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(InterfaceC18903c interfaceC18903c) {
        if (interfaceC18903c == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new C18901a(interfaceC18903c));
        }
    }

    public void setOnCheckedStateChangeListener(InterfaceC18904d interfaceC18904d) {
        this.f61918j = interfaceC18904d;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        ViewGroupOnHierarchyChangeListenerC18905e.m50602a(null, onHierarchyChangeListener);
    }

    public void setSelectionRequired(boolean z14) {
        throw null;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i14) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i14) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z14) {
        super.setSingleLine(z14);
    }

    public void setSingleSelection(boolean z14) {
        throw null;
    }

    @Override // android.view.ViewGroup
    @NonNull
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C18902b(layoutParams);
    }

    public void setSingleLine(int i14) {
        setSingleLine(getResources().getBoolean(i14));
    }

    public void setSingleSelection(int i14) {
        setSingleSelection(getResources().getBoolean(i14));
    }
}
