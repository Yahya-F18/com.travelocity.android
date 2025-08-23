package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.widget.C1689f0;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC1599j.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: d */
    public C1596g f7672d;

    /* renamed from: e */
    public ImageView f7673e;

    /* renamed from: f */
    public RadioButton f7674f;

    /* renamed from: g */
    public TextView f7675g;

    /* renamed from: h */
    public CheckBox f7676h;

    /* renamed from: i */
    public TextView f7677i;

    /* renamed from: j */
    public ImageView f7678j;

    /* renamed from: k */
    public ImageView f7679k;

    /* renamed from: l */
    public LinearLayout f7680l;

    /* renamed from: m */
    public Drawable f7681m;

    /* renamed from: n */
    public int f7682n;

    /* renamed from: o */
    public Context f7683o;

    /* renamed from: p */
    public boolean f7684p;

    /* renamed from: q */
    public Drawable f7685q;

    /* renamed from: r */
    public boolean f7686r;

    /* renamed from: s */
    public LayoutInflater f7687s;

    /* renamed from: t */
    public boolean f7688t;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f7687s == null) {
            this.f7687s = LayoutInflater.from(getContext());
        }
        return this.f7687s;
    }

    private void setSubMenuArrowVisible(boolean z14) {
        ImageView imageView = this.f7678j;
        if (imageView != null) {
            imageView.setVisibility(z14 ? 0 : 8);
        }
    }

    /* renamed from: a */
    public final void m5160a(View view) {
        m5161b(view, -1);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f7679k;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7679k.getLayoutParams();
        rect.top += this.f7679k.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* renamed from: b */
    public final void m5161b(View view, int i14) {
        LinearLayout linearLayout = this.f7680l;
        if (linearLayout != null) {
            linearLayout.addView(view, i14);
        } else {
            addView(view, i14);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: c */
    public boolean mo5150c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: d */
    public void mo5151d(C1596g c1596g, int i14) {
        this.f7672d = c1596g;
        setVisibility(c1596g.isVisible() ? 0 : 8);
        setTitle(c1596g.m5293i(this));
        setCheckable(c1596g.isCheckable());
        m5165h(c1596g.m5284A(), c1596g.m5291g());
        setIcon(c1596g.getIcon());
        setEnabled(c1596g.isEnabled());
        setSubMenuArrowVisible(c1596g.hasSubMenu());
        setContentDescription(c1596g.getContentDescription());
    }

    /* renamed from: e */
    public final void m5162e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C1533R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f7676h = checkBox;
        m5160a(checkBox);
    }

    /* renamed from: f */
    public final void m5163f() {
        ImageView imageView = (ImageView) getInflater().inflate(C1533R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f7673e = imageView;
        m5161b(imageView, 0);
    }

    /* renamed from: g */
    public final void m5164g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C1533R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f7674f = radioButton;
        m5160a(radioButton);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    public C1596g getItemData() {
        return this.f7672d;
    }

    /* renamed from: h */
    public void m5165h(boolean z14, char c14) {
        int i14 = (z14 && this.f7672d.m5284A()) ? 0 : 8;
        if (i14 == 0) {
            this.f7677i.setText(this.f7672d.m5292h());
        }
        if (this.f7677i.getVisibility() != i14) {
            this.f7677i.setVisibility(i14);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f7681m);
        TextView textView = (TextView) findViewById(C1533R.id.title);
        this.f7675g = textView;
        int i14 = this.f7682n;
        if (i14 != -1) {
            textView.setTextAppearance(this.f7683o, i14);
        }
        this.f7677i = (TextView) findViewById(C1533R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(C1533R.id.submenuarrow);
        this.f7678j = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f7685q);
        }
        this.f7679k = (ImageView) findViewById(C1533R.id.group_divider);
        this.f7680l = (LinearLayout) findViewById(C1533R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        if (this.f7673e != null && this.f7684p) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f7673e.getLayoutParams();
            int i16 = layoutParams.height;
            if (i16 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i16;
            }
        }
        super.onMeasure(i14, i15);
    }

    public void setCheckable(boolean z14) {
        CompoundButton compoundButton;
        View view;
        if (!z14 && this.f7674f == null && this.f7676h == null) {
            return;
        }
        if (this.f7672d.m5297m()) {
            if (this.f7674f == null) {
                m5164g();
            }
            compoundButton = this.f7674f;
            view = this.f7676h;
        } else {
            if (this.f7676h == null) {
                m5162e();
            }
            compoundButton = this.f7676h;
            view = this.f7674f;
        }
        if (z14) {
            compoundButton.setChecked(this.f7672d.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f7676h;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f7674f;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z14) {
        CompoundButton compoundButton;
        if (this.f7672d.m5297m()) {
            if (this.f7674f == null) {
                m5164g();
            }
            compoundButton = this.f7674f;
        } else {
            if (this.f7676h == null) {
                m5162e();
            }
            compoundButton = this.f7676h;
        }
        compoundButton.setChecked(z14);
    }

    public void setForceShowIcon(boolean z14) {
        this.f7688t = z14;
        this.f7684p = z14;
    }

    public void setGroupDividerEnabled(boolean z14) {
        ImageView imageView = this.f7679k;
        if (imageView != null) {
            imageView.setVisibility((this.f7686r || !z14) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z14 = this.f7672d.m5310z() || this.f7688t;
        if (z14 || this.f7684p) {
            ImageView imageView = this.f7673e;
            if (imageView == null && drawable == null && !this.f7684p) {
                return;
            }
            if (imageView == null) {
                m5163f();
            }
            if (drawable == null && !this.f7684p) {
                this.f7673e.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f7673e;
            if (!z14) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f7673e.getVisibility() != 0) {
                this.f7673e.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f7675g.getVisibility() != 8) {
                this.f7675g.setVisibility(8);
            }
        } else {
            this.f7675g.setText(charSequence);
            if (this.f7675g.getVisibility() != 0) {
                this.f7675g.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet);
        C1689f0 c1689f0M5657v = C1689f0.m5657v(getContext(), attributeSet, C1533R.styleable.MenuView, i14, 0);
        this.f7681m = c1689f0M5657v.m5664g(C1533R.styleable.MenuView_android_itemBackground);
        this.f7682n = c1689f0M5657v.m5671n(C1533R.styleable.MenuView_android_itemTextAppearance, -1);
        this.f7684p = c1689f0M5657v.m5658a(C1533R.styleable.MenuView_preserveIconSpacing, false);
        this.f7683o = context;
        this.f7685q = c1689f0M5657v.m5664g(C1533R.styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, C1533R.attr.dropDownListViewStyle, 0);
        this.f7686r = typedArrayObtainStyledAttributes.hasValue(0);
        c1689f0M5657v.m5678x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
