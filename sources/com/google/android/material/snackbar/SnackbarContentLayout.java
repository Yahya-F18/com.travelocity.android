package com.google.android.material.snackbar;

import am3.InterfaceC1372a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import hl3.C32369a;
import nl3.C55414a;
import p423m3.C46023c1;
import tl3.C73236a;

/* loaded from: classes10.dex */
public class SnackbarContentLayout extends LinearLayout implements InterfaceC1372a {

    /* renamed from: d */
    public TextView f62786d;

    /* renamed from: e */
    public Button f62787e;

    /* renamed from: f */
    public final TimeInterpolator f62788f;

    /* renamed from: g */
    public int f62789g;

    public SnackbarContentLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f62788f = C73236a.m230852g(context, C18818R.attr.motionEasingEmphasizedInterpolator, C32369a.f121741b);
    }

    /* renamed from: d */
    public static void m51582d(@NonNull View view, int i14, int i15) {
        if (C46023c1.m144988U(view)) {
            C46023c1.m144962D0(view, C46023c1.m144963E(view), i14, C46023c1.m144961D(view), i15);
        } else {
            view.setPadding(view.getPaddingLeft(), i14, view.getPaddingRight(), i15);
        }
    }

    @Override // am3.InterfaceC1372a
    /* renamed from: a */
    public void mo4368a(int i14, int i15) {
        this.f62786d.setAlpha(0.0f);
        long j14 = i15;
        long j15 = i14;
        this.f62786d.animate().alpha(1.0f).setDuration(j14).setInterpolator(this.f62788f).setStartDelay(j15).start();
        if (this.f62787e.getVisibility() == 0) {
            this.f62787e.setAlpha(0.0f);
            this.f62787e.animate().alpha(1.0f).setDuration(j14).setInterpolator(this.f62788f).setStartDelay(j15).start();
        }
    }

    @Override // am3.InterfaceC1372a
    /* renamed from: b */
    public void mo4369b(int i14, int i15) {
        this.f62786d.setAlpha(1.0f);
        long j14 = i15;
        long j15 = i14;
        this.f62786d.animate().alpha(0.0f).setDuration(j14).setInterpolator(this.f62788f).setStartDelay(j15).start();
        if (this.f62787e.getVisibility() == 0) {
            this.f62787e.setAlpha(1.0f);
            this.f62787e.animate().alpha(0.0f).setDuration(j14).setInterpolator(this.f62788f).setStartDelay(j15).start();
        }
    }

    /* renamed from: c */
    public void m51583c(float f14) {
        if (f14 != 1.0f) {
            this.f62787e.setTextColor(C55414a.m172606i(C55414a.m172601d(this, C18818R.attr.colorSurface), this.f62787e.getCurrentTextColor(), f14));
        }
    }

    /* renamed from: e */
    public final boolean m51584e(int i14, int i15, int i16) {
        boolean z14;
        if (i14 != getOrientation()) {
            setOrientation(i14);
            z14 = true;
        } else {
            z14 = false;
        }
        if (this.f62786d.getPaddingTop() == i15 && this.f62786d.getPaddingBottom() == i16) {
            return z14;
        }
        m51582d(this.f62786d, i15, i16);
        return true;
    }

    public Button getActionView() {
        return this.f62787e;
    }

    public TextView getMessageView() {
        return this.f62786d;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f62786d = (TextView) findViewById(C18818R.id.snackbar_text);
        this.f62787e = (Button) findViewById(C18818R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) throws Resources.NotFoundException {
        super.onMeasure(i14, i15);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18818R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C18818R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f62786d.getLayout();
        boolean z14 = layout != null && layout.getLineCount() > 1;
        if (!z14 || this.f62789g <= 0 || this.f62787e.getMeasuredWidth() <= this.f62789g) {
            if (!z14) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m51584e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m51584e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i14, i15);
    }

    public void setMaxInlineActionWidth(int i14) {
        this.f62789g = i14;
    }
}
