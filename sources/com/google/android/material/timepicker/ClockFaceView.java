package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import p273h.C31123a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;
import vl3.C78028c;

/* loaded from: classes10.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.InterfaceC19095b {

    /* renamed from: g */
    public final ClockHandView f63127g;

    /* renamed from: h */
    public final Rect f63128h;

    /* renamed from: i */
    public final RectF f63129i;

    /* renamed from: j */
    public final Rect f63130j;

    /* renamed from: k */
    public final SparseArray<TextView> f63131k;

    /* renamed from: l */
    public final C46013a f63132l;

    /* renamed from: m */
    public final int[] f63133m;

    /* renamed from: n */
    public final float[] f63134n;

    /* renamed from: o */
    public final int f63135o;

    /* renamed from: p */
    public final int f63136p;

    /* renamed from: q */
    public final int f63137q;

    /* renamed from: r */
    public final int f63138r;

    /* renamed from: s */
    public String[] f63139s;

    /* renamed from: t */
    public float f63140t;

    /* renamed from: u */
    public final ColorStateList f63141u;

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    public class ViewTreeObserverOnPreDrawListenerC19092a implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC19092a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo52049f(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f63127g.m52064i()) - ClockFaceView.this.f63135o);
            return true;
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    public class C19093b extends C46013a {
        public C19093b() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            int iIntValue = ((Integer) view.getTag(C18818R.id.material_value_index)).intValue();
            if (iIntValue > 0) {
                c53645j.m168159P0((View) ClockFaceView.this.f63131k.get(iIntValue - 1));
            }
            c53645j.m168191j0(C53645j.f.m168253a(0, 1, iIntValue, 1, false, view.isSelected()));
            c53645j.m168187h0(true);
            c53645j.m168175b(C53645j.a.f214885i);
        }

        @Override // p423m3.C46013a
        public boolean performAccessibilityAction(View view, int i14, Bundle bundle) {
            if (i14 != 16) {
                return super.performAccessibilityAction(view, i14, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f63128h);
            float fCenterX = ClockFaceView.this.f63128h.centerX();
            float fCenterY = ClockFaceView.this.f63128h.centerY();
            ClockFaceView.this.f63127g.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f63127g.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.materialClockStyle);
    }

    /* renamed from: q */
    public static float m52047q(float f14, float f15, float f16) {
        return Math.max(Math.max(f14, f15), f16);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC19095b
    /* renamed from: a */
    public void mo52048a(float f14, boolean z14) {
        if (Math.abs(this.f63140t - f14) > 0.001f) {
            this.f63140t = f14;
            m52051n();
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: f */
    public void mo52049f(int i14) {
        if (i14 != m52076e()) {
            super.mo52049f(i14);
            this.f63127g.m52067l(m52076e());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* renamed from: h */
    public void mo52050h() {
        super.mo52050h();
        for (int i14 = 0; i14 < this.f63131k.size(); i14++) {
            this.f63131k.get(i14).setVisibility(0);
        }
    }

    /* renamed from: n */
    public final void m52051n() {
        RectF rectFM52060e = this.f63127g.m52060e();
        TextView textViewM52053p = m52053p(rectFM52060e);
        for (int i14 = 0; i14 < this.f63131k.size(); i14++) {
            TextView textView = this.f63131k.get(i14);
            if (textView != null) {
                textView.setSelected(textView == textViewM52053p);
                textView.getPaint().setShader(m52052o(rectFM52060e, textView));
                textView.invalidate();
            }
        }
    }

    /* renamed from: o */
    public final RadialGradient m52052o(RectF rectF, TextView textView) {
        textView.getHitRect(this.f63128h);
        this.f63129i.set(this.f63128h);
        textView.getLineBounds(0, this.f63130j);
        RectF rectF2 = this.f63129i;
        Rect rect = this.f63130j;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f63129i)) {
            return new RadialGradient(rectF.centerX() - this.f63129i.left, rectF.centerY() - this.f63129i.top, rectF.width() * 0.5f, this.f63133m, this.f63134n, Shader.TileMode.CLAMP);
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C53645j.m168124W0(accessibilityNodeInfo).m168189i0(C53645j.e.m168252a(1, this.f63139s.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        m52051n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM52047q = (int) (this.f63138r / m52047q(this.f63136p / displayMetrics.heightPixels, this.f63137q / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM52047q, 1073741824);
        setMeasuredDimension(iM52047q, iM52047q);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    /* renamed from: p */
    public final TextView m52053p(RectF rectF) {
        float f14 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i14 = 0; i14 < this.f63131k.size(); i14++) {
            TextView textView2 = this.f63131k.get(i14);
            if (textView2 != null) {
                textView2.getHitRect(this.f63128h);
                this.f63129i.set(this.f63128h);
                this.f63129i.union(rectF);
                float fWidth = this.f63129i.width() * this.f63129i.height();
                if (fWidth < f14) {
                    textView = textView2;
                    f14 = fWidth;
                }
            }
        }
        return textView;
    }

    /* renamed from: r */
    public void m52054r(String[] strArr, int i14) {
        this.f63139s = strArr;
        m52055s(i14);
    }

    /* renamed from: s */
    public final void m52055s(int i14) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f63131k.size();
        boolean z14 = false;
        for (int i15 = 0; i15 < Math.max(this.f63139s.length, size); i15++) {
            TextView textView = this.f63131k.get(i15);
            if (i15 >= this.f63139s.length) {
                removeView(textView);
                this.f63131k.remove(i15);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(C18818R.layout.material_clockface_textview, (ViewGroup) this, false);
                    this.f63131k.put(i15, textView);
                    addView(textView);
                }
                textView.setText(this.f63139s[i15]);
                textView.setTag(C18818R.id.material_value_index, Integer.valueOf(i15));
                int i16 = (i15 / 12) + 1;
                textView.setTag(C18818R.id.material_clock_level, Integer.valueOf(i16));
                if (i16 > 1) {
                    z14 = true;
                }
                C46023c1.m145021n0(textView, this.f63132l);
                textView.setTextColor(this.f63141u);
                if (i14 != 0) {
                    textView.setContentDescription(getResources().getString(i14, this.f63139s[i15]));
                }
            }
        }
        this.f63127g.m52071p(z14);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f63128h = new Rect();
        this.f63129i = new RectF();
        this.f63130j = new Rect();
        this.f63131k = new SparseArray<>();
        this.f63134n = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.ClockFaceView, i14, C18818R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListM245190a = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.ClockFaceView_clockNumberTextColor);
        this.f63141u = colorStateListM245190a;
        LayoutInflater.from(context).inflate(C18818R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C18818R.id.material_clock_hand);
        this.f63127g = clockHandView;
        this.f63135o = resources.getDimensionPixelSize(C18818R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListM245190a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM245190a.getDefaultColor());
        this.f63133m = new int[]{colorForState, colorForState, colorStateListM245190a.getDefaultColor()};
        clockHandView.m52057b(this);
        int defaultColor = C31123a.m92801a(context, C18818R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListM245190a2 = C78028c.m245190a(context, typedArrayObtainStyledAttributes, C18818R.styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateListM245190a2 != null ? colorStateListM245190a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC19092a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f63132l = new C19093b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m52054r(strArr, 0);
        this.f63136p = resources.getDimensionPixelSize(C18818R.dimen.material_time_picker_minimum_screen_height);
        this.f63137q = resources.getDimensionPixelSize(C18818R.dimen.material_time_picker_minimum_screen_width);
        this.f63138r = resources.getDimensionPixelSize(C18818R.dimen.material_clock_size);
    }
}
