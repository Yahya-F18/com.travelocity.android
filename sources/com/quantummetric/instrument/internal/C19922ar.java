package com.quantummetric.instrument.internal;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;

/* renamed from: com.quantummetric.instrument.internal.ar */
/* loaded from: classes11.dex */
public final class C19922ar extends C19919ao {
    public C19922ar(View view) {
        super(view);
    }

    @Override // com.quantummetric.instrument.internal.C19919ao
    /* renamed from: a */
    public final void mo56310a(View view) {
        Drawable trackDrawable;
        Drawable thumbDrawable;
        Drawable drawableM57191a;
        if (C20029j.m57353i(view)) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            trackDrawable = switchCompat.getTrackDrawable();
            thumbDrawable = switchCompat.getThumbDrawable();
        } else if (view instanceof Switch) {
            Switch r04 = (Switch) view;
            trackDrawable = r04.getTrackDrawable();
            thumbDrawable = r04.getThumbDrawable();
        } else {
            trackDrawable = null;
            thumbDrawable = null;
        }
        if ((thumbDrawable instanceof LayerDrawable) && (drawableM57191a = C20020ed.m57191a((LayerDrawable) thumbDrawable)) != null) {
            thumbDrawable = drawableM57191a;
        }
        if (trackDrawable == null || thumbDrawable == null) {
            return;
        }
        Rect bounds = trackDrawable.getBounds();
        Rect bounds2 = thumbDrawable.getBounds();
        setBounds(Math.min(bounds2.left, bounds.left), Math.min(bounds2.top, bounds.top), Math.max(bounds2.right, bounds.right), Math.max(bounds2.bottom, bounds.bottom));
        Drawable.ConstantState constantState = thumbDrawable.getConstantState();
        if (constantState != null) {
            this.f66768a = constantState.hashCode();
            if (((CompoundButton) view).isChecked()) {
                this.f66768a++;
            }
        }
    }
}
