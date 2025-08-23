package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C1699k0;
import p365k.InterfaceC38512e;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC1599j.a, View.OnClickListener, ActionMenuView.InterfaceC1618a {

    /* renamed from: d */
    public C1596g f7657d;

    /* renamed from: e */
    public CharSequence f7658e;

    /* renamed from: f */
    public Drawable f7659f;

    /* renamed from: g */
    public C1594e.b f7660g;

    /* renamed from: h */
    public AbstractViewOnTouchListenerC1711t f7661h;

    /* renamed from: i */
    public AbstractC1586b f7662i;

    /* renamed from: j */
    public boolean f7663j;

    /* renamed from: k */
    public boolean f7664k;

    /* renamed from: l */
    public int f7665l;

    /* renamed from: m */
    public int f7666m;

    /* renamed from: n */
    public int f7667n;

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    public class C1585a extends AbstractViewOnTouchListenerC1711t {
        public C1585a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
        /* renamed from: b */
        public InterfaceC38512e mo5155b() {
            AbstractC1586b abstractC1586b = ActionMenuItemView.this.f7662i;
            if (abstractC1586b != null) {
                return abstractC1586b.mo5157a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
        /* renamed from: c */
        public boolean mo5156c() {
            InterfaceC38512e interfaceC38512eMo5155b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C1594e.b bVar = actionMenuItemView.f7660g;
            return bVar != null && bVar.mo5159b(actionMenuItemView.f7657d) && (interfaceC38512eMo5155b = mo5155b()) != null && interfaceC38512eMo5155b.mo5200c();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    public static abstract class AbstractC1586b {
        /* renamed from: a */
        public abstract InterfaceC38512e mo5157a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC1618a
    /* renamed from: a */
    public boolean mo5148a() {
        return m5152e();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC1618a
    /* renamed from: b */
    public boolean mo5149b() {
        return m5152e() && this.f7657d.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: c */
    public boolean mo5150c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    /* renamed from: d */
    public void mo5151d(C1596g c1596g, int i14) {
        this.f7657d = c1596g;
        setIcon(c1596g.getIcon());
        setTitle(c1596g.m5293i(this));
        setId(c1596g.getItemId());
        setVisibility(c1596g.isVisible() ? 0 : 8);
        setEnabled(c1596g.isEnabled());
        if (c1596g.hasSubMenu() && this.f7661h == null) {
            this.f7661h = new C1585a();
        }
    }

    /* renamed from: e */
    public boolean m5152e() {
        return !TextUtils.isEmpty(getText());
    }

    /* renamed from: f */
    public final boolean m5153f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i14 = configuration.screenWidthDp;
        int i15 = configuration.screenHeightDp;
        if (i14 < 480) {
            return (i14 >= 640 && i15 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* renamed from: g */
    public final void m5154g() {
        boolean z14 = true;
        boolean z15 = !TextUtils.isEmpty(this.f7658e);
        if (this.f7659f != null && (!this.f7657d.m5285B() || (!this.f7663j && !this.f7664k))) {
            z14 = false;
        }
        boolean z16 = z15 & z14;
        setText(z16 ? this.f7658e : null);
        CharSequence contentDescription = this.f7657d.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z16 ? null : this.f7657d.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f7657d.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            C1699k0.m5742a(this, z16 ? null : this.f7657d.getTitle());
        } else {
            C1699k0.m5742a(this, tooltipText);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1599j.a
    public C1596g getItemData() {
        return this.f7657d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1594e.b bVar = this.f7660g;
        if (bVar != null) {
            bVar.mo5159b(this.f7657d);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f7663j = m5153f();
        m5154g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i14, int i15) {
        int i16;
        boolean zM5152e = m5152e();
        if (zM5152e && (i16 = this.f7666m) >= 0) {
            super.setPadding(i16, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i14, i15);
        int mode = View.MeasureSpec.getMode(i14);
        int size = View.MeasureSpec.getSize(i14);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f7665l) : this.f7665l;
        if (mode != 1073741824 && this.f7665l > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i15);
        }
        if (zM5152e || this.f7659f == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f7659f.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC1711t abstractViewOnTouchListenerC1711t;
        if (this.f7657d.hasSubMenu() && (abstractViewOnTouchListenerC1711t = this.f7661h) != null && abstractViewOnTouchListenerC1711t.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z14) {
        if (this.f7664k != z14) {
            this.f7664k = z14;
            C1596g c1596g = this.f7657d;
            if (c1596g != null) {
                c1596g.m5288c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f7659f = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i14 = this.f7667n;
            if (intrinsicWidth > i14) {
                intrinsicHeight = (int) (intrinsicHeight * (i14 / intrinsicWidth));
                intrinsicWidth = i14;
            }
            if (intrinsicHeight > i14) {
                intrinsicWidth = (int) (intrinsicWidth * (i14 / intrinsicHeight));
            } else {
                i14 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i14);
        }
        setCompoundDrawables(drawable, null, null, null);
        m5154g();
    }

    public void setItemInvoker(C1594e.b bVar) {
        this.f7660g = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i14, int i15, int i16, int i17) {
        this.f7666m = i14;
        super.setPadding(i14, i15, i16, i17);
    }

    public void setPopupCallback(AbstractC1586b abstractC1586b) {
        this.f7662i = abstractC1586b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f7658e = charSequence;
        m5154g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Resources resources = context.getResources();
        this.f7663j = m5153f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.ActionMenuItemView, i14, 0);
        this.f7665l = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1533R.styleable.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f7667n = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f7666m = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z14) {
    }

    public void setChecked(boolean z14) {
    }
}
