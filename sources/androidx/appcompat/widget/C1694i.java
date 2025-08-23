package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3777h;

/* compiled from: AppCompatPopupWindow.java */
/* renamed from: androidx.appcompat.widget.i */
/* loaded from: classes.dex */
public class C1694i extends PopupWindow {

    /* renamed from: b */
    public static final boolean f8302b = false;

    /* renamed from: a */
    public boolean f8303a;

    public C1694i(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        m5692a(context, attributeSet, i14, i15);
    }

    /* renamed from: a */
    public final void m5692a(Context context, AttributeSet attributeSet, int i14, int i15) {
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, C1533R.styleable.PopupWindow, i14, i15);
        if (c1689f0M5657v.m5676s(C1533R.styleable.PopupWindow_overlapAnchor)) {
            m5693b(c1689f0M5657v.m5658a(C1533R.styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(c1689f0M5657v.m5664g(C1533R.styleable.PopupWindow_android_popupBackground));
        c1689f0M5657v.m5678x();
    }

    /* renamed from: b */
    public final void m5693b(boolean z14) {
        if (f8302b) {
            this.f8303a = z14;
        } else {
            C3777h.m16618a(this, z14);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i14, int i15) {
        if (f8302b && this.f8303a) {
            i15 -= view.getHeight();
        }
        super.showAsDropDown(view, i14, i15);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i14, int i15, int i16, int i17) {
        if (f8302b && this.f8303a) {
            i15 -= view.getHeight();
        }
        super.update(view, i14, i15, i16, i17);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i14, int i15, int i16) {
        if (f8302b && this.f8303a) {
            i15 -= view.getHeight();
        }
        super.showAsDropDown(view, i14, i15, i16);
    }
}
