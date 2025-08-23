package com.google.android.material.textfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.C1712u;
import cm3.C8393a;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18968f;
import com.google.android.material.internal.C18975m;
import nl3.C55414a;
import p167d3.C21209a;
import p423m3.C46023c1;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* renamed from: h */
    @NonNull
    public final C1712u f62939h;

    /* renamed from: i */
    public final AccessibilityManager f62940i;

    /* renamed from: j */
    @NonNull
    public final Rect f62941j;

    /* renamed from: k */
    public final int f62942k;

    /* renamed from: l */
    public final float f62943l;

    /* renamed from: m */
    public int f62944m;

    /* renamed from: n */
    public ColorStateList f62945n;

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    public class C19056a implements AdapterView.OnItemClickListener {
        public C19056a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m51813j(i14 < 0 ? materialAutoCompleteTextView.f62939h.m5865v() : materialAutoCompleteTextView.getAdapter().getItem(i14));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i14 < 0) {
                    view = MaterialAutoCompleteTextView.this.f62939h.m5868y();
                    i14 = MaterialAutoCompleteTextView.this.f62939h.m5867x();
                    j14 = MaterialAutoCompleteTextView.this.f62939h.m5866w();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f62939h.mo5202k(), view, i14, j14);
            }
            MaterialAutoCompleteTextView.this.f62939h.dismiss();
        }
    }

    /* renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$b */
    public class C19057b<T> extends ArrayAdapter<String> {

        /* renamed from: d */
        public ColorStateList f62947d;

        /* renamed from: e */
        public ColorStateList f62948e;

        public C19057b(@NonNull Context context, int i14, @NonNull String[] strArr) {
            super(context, i14, strArr);
            m51819f();
        }

        /* renamed from: a */
        public final ColorStateList m51814a() {
            if (!m51816c() || !m51817d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{C55414a.m172605h(MaterialAutoCompleteTextView.this.f62944m, MaterialAutoCompleteTextView.this.f62945n.getColorForState(iArr2, 0)), C55414a.m172605h(MaterialAutoCompleteTextView.this.f62944m, MaterialAutoCompleteTextView.this.f62945n.getColorForState(iArr, 0)), MaterialAutoCompleteTextView.this.f62944m});
        }

        /* renamed from: b */
        public final Drawable m51815b() {
            if (!m51816c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f62944m);
            if (this.f62948e == null) {
                return colorDrawable;
            }
            C21209a.m62332o(colorDrawable, this.f62947d);
            return new RippleDrawable(this.f62948e, colorDrawable, null);
        }

        /* renamed from: c */
        public final boolean m51816c() {
            return MaterialAutoCompleteTextView.this.f62944m != 0;
        }

        /* renamed from: d */
        public final boolean m51817d() {
            return MaterialAutoCompleteTextView.this.f62945n != null;
        }

        /* renamed from: e */
        public final ColorStateList m51818e() {
            if (!m51817d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f62945n.getColorForState(iArr, 0), 0});
        }

        /* renamed from: f */
        public void m51819f() {
            this.f62948e = m51818e();
            this.f62947d = m51814a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i14, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i14, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C46023c1.m145029r0(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? m51815b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.autoCompleteTextViewStyle);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m51810g()) {
            this.f62939h.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    /* renamed from: f */
    public final TextInputLayout m51809f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final boolean m51810g() {
        AccessibilityManager accessibilityManager = this.f62940i;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM51809f = m51809f();
        return (textInputLayoutM51809f == null || !textInputLayoutM51809f.m51872P()) ? super.getHint() : textInputLayoutM51809f.getHint();
    }

    public float getPopupElevation() {
        return this.f62943l;
    }

    public int getSimpleItemSelectedColor() {
        return this.f62944m;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f62945n;
    }

    /* renamed from: h */
    public final int m51811h() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM51809f = m51809f();
        int i14 = 0;
        if (adapter == null || textInputLayoutM51809f == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f62939h.m5867x()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i14) {
                view = null;
                i14 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM51809f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM5856e = this.f62939h.m5856e();
        if (drawableM5856e != null) {
            drawableM5856e.getPadding(this.f62941j);
            Rect rect = this.f62941j;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM51809f.getEndIconView().getMeasuredWidth();
    }

    /* renamed from: i */
    public final void m51812i() {
        TextInputLayout textInputLayoutM51809f = m51809f();
        if (textInputLayoutM51809f != null) {
            textInputLayoutM51809f.m51899m0();
        }
    }

    /* renamed from: j */
    public final <T extends ListAdapter & Filterable> void m51813j(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM51809f = m51809f();
        if (textInputLayoutM51809f != null && textInputLayoutM51809f.m51872P() && super.getHint() == null && C18968f.m51077c()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f62939h.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        if (View.MeasureSpec.getMode(i14) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m51811h()), View.MeasureSpec.getSize(i14)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z14) {
        if (m51810g()) {
            return;
        }
        super.onWindowFocusChanged(z14);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t14) {
        super.setAdapter(t14);
        this.f62939h.mo5431p(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C1712u c1712u = this.f62939h;
        if (c1712u != null) {
            c1712u.m5855b(drawable);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f62939h.m5849M(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i14) {
        super.setRawInputType(i14);
        m51812i();
    }

    public void setSimpleItemSelectedColor(int i14) {
        this.f62944m = i14;
        if (getAdapter() instanceof C19057b) {
            ((C19057b) getAdapter()).m51819f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f62945n = colorStateList;
        if (getAdapter() instanceof C19057b) {
            ((C19057b) getAdapter()).m51819f();
        }
    }

    public void setSimpleItems(int i14) {
        setSimpleItems(getResources().getStringArray(i14));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m51810g()) {
            this.f62939h.mo5199a();
        } else {
            super.showDropDown();
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C8393a.m34298c(context, attributeSet, i14, 0), attributeSet, i14);
        this.f62941j = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM51108i = C18975m.m51108i(context2, attributeSet, C18818R.styleable.MaterialAutoCompleteTextView, i14, C18818R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayM51108i.hasValue(C18818R.styleable.MaterialAutoCompleteTextView_android_inputType) && typedArrayM51108i.getInt(C18818R.styleable.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            setKeyListener(null);
        }
        this.f62942k = typedArrayM51108i.getResourceId(C18818R.styleable.MaterialAutoCompleteTextView_simpleItemLayout, C18818R.layout.mtrl_auto_complete_simple_item);
        this.f62943l = typedArrayM51108i.getDimensionPixelOffset(C18818R.styleable.MaterialAutoCompleteTextView_android_popupElevation, C18818R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        this.f62944m = typedArrayM51108i.getColor(C18818R.styleable.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.f62945n = C78028c.m245190a(context2, typedArrayM51108i, C18818R.styleable.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.f62940i = (AccessibilityManager) context2.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C1712u c1712u = new C1712u(context2);
        this.f62939h = c1712u;
        c1712u.m5846J(true);
        c1712u.m5840D(this);
        c1712u.m5845I(2);
        c1712u.mo5431p(getAdapter());
        c1712u.m5848L(new C19056a());
        if (typedArrayM51108i.hasValue(C18818R.styleable.MaterialAutoCompleteTextView_simpleItems)) {
            setSimpleItems(typedArrayM51108i.getResourceId(C18818R.styleable.MaterialAutoCompleteTextView_simpleItems, 0));
        }
        typedArrayM51108i.recycle();
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new C19057b(getContext(), this.f62942k, strArr));
    }
}
