package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.C18818R;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p423m3.C46023c1;
import yl3.C85710h;

/* loaded from: classes10.dex */
class RadialViewGroup extends ConstraintLayout {

    /* renamed from: d */
    public final Runnable f63165d;

    /* renamed from: e */
    public int f63166e;

    /* renamed from: f */
    public MaterialShapeDrawable f63167f;

    public RadialViewGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: g */
    public static boolean m52072g(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i14, layoutParams);
        if (view.getId() == -1) {
            view.setId(C46023c1.m145014k());
        }
        m52077i();
    }

    /* renamed from: b */
    public final void m52073b(List<View> list, C3714c c3714c, int i14) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            c3714c.m16095s(it.next().getId(), C18818R.id.circle_center, i14, size);
            size += 360.0f / list.size();
        }
    }

    /* renamed from: c */
    public final Drawable m52074c() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.f63167f = materialShapeDrawable;
        materialShapeDrawable.m51283Z(new C85710h(0.5f));
        this.f63167f.m51285b0(ColorStateList.valueOf(-1));
        return this.f63167f;
    }

    /* renamed from: d */
    public int m52075d(int i14) {
        int i15 = this.f63166e;
        return i14 == 2 ? Math.round(i15 * 0.66f) : i15;
    }

    /* renamed from: e */
    public int m52076e() {
        return this.f63166e;
    }

    /* renamed from: f */
    public void mo52049f(int i14) {
        this.f63166e = i14;
        mo52050h();
    }

    /* renamed from: h */
    public void mo52050h() {
        C3714c c3714c = new C3714c();
        c3714c.m16090n(this);
        HashMap map = new HashMap();
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getId() != C18818R.id.circle_center && !m52072g(childAt)) {
                int i15 = (Integer) childAt.getTag(C18818R.id.material_clock_level);
                if (i15 == null) {
                    i15 = 1;
                }
                if (!map.containsKey(i15)) {
                    map.put(i15, new ArrayList());
                }
                ((List) map.get(i15)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m52073b((List) entry.getValue(), c3714c, m52075d(((Integer) entry.getKey()).intValue()));
        }
        c3714c.m16086i(this);
    }

    /* renamed from: i */
    public final void m52077i() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f63165d);
            handler.post(this.f63165d);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        mo52050h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m52077i();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i14) {
        this.f63167f.m51285b0(ColorStateList.valueOf(i14));
    }

    public RadialViewGroup(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        LayoutInflater.from(context).inflate(C18818R.layout.material_radial_view_group, this);
        C46023c1.m145029r0(this, m52074c());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.RadialViewGroup, i14, 0);
        this.f63166e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C18818R.styleable.RadialViewGroup_materialCircleRadius, 0);
        this.f63165d = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f63187d.mo52050h();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
