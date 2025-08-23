package com.google.maps.android.p156ui;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.maps.android.C19446R;

/* compiled from: IconGenerator.java */
/* renamed from: com.google.maps.android.ui.a */
/* loaded from: classes10.dex */
public class C19453a {

    /* renamed from: a */
    public final Context f64321a;

    /* renamed from: b */
    public ViewGroup f64322b;

    /* renamed from: c */
    public RotationLayout f64323c;

    /* renamed from: d */
    public TextView f64324d;

    /* renamed from: e */
    public View f64325e;

    /* renamed from: f */
    public float f64326f = 0.5f;

    /* renamed from: g */
    public float f64327g = 1.0f;

    /* renamed from: h */
    public BubbleDrawable f64328h;

    public C19453a(Context context) {
        this.f64321a = context;
        this.f64328h = new BubbleDrawable(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(C19446R.layout.amu_text_bubble, (ViewGroup) null);
        this.f64322b = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        this.f64323c = rotationLayout;
        TextView textView = (TextView) rotationLayout.findViewById(C19446R.id.amu_text);
        this.f64324d = textView;
        this.f64325e = textView;
        m54011e(1);
    }

    /* renamed from: a */
    public static int m54007a(int i14) {
        if (i14 == 3) {
            return -3407872;
        }
        if (i14 == 4) {
            return -16737844;
        }
        if (i14 == 5) {
            return -10053376;
        }
        if (i14 != 6) {
            return i14 != 7 ? -1 : -30720;
        }
        return -6736948;
    }

    /* renamed from: b */
    public static int m54008b(int i14) {
        return (i14 == 3 || i14 == 4 || i14 == 5 || i14 == 6 || i14 == 7) ? C19446R.style.amu_Bubble_TextAppearance_Light : C19446R.style.amu_Bubble_TextAppearance_Dark;
    }

    /* renamed from: c */
    public void m54009c(Drawable drawable) {
        this.f64322b.setBackgroundDrawable(drawable);
        if (drawable == null) {
            this.f64322b.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        this.f64322b.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: d */
    public void m54010d(int i14) {
        this.f64328h.m54006a(i14);
        m54009c(this.f64328h);
    }

    /* renamed from: e */
    public void m54011e(int i14) {
        m54010d(m54007a(i14));
        m54012f(this.f64321a, m54008b(i14));
    }

    /* renamed from: f */
    public void m54012f(Context context, int i14) {
        TextView textView = this.f64324d;
        if (textView != null) {
            textView.setTextAppearance(context, i14);
        }
    }
}
