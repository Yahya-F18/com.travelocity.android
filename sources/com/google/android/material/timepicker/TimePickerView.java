package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.C18818R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

/* loaded from: classes10.dex */
class TimePickerView extends ConstraintLayout {

    /* renamed from: d */
    public final Chip f63175d;

    /* renamed from: e */
    public final Chip f63176e;

    /* renamed from: f */
    public final ClockHandView f63177f;

    /* renamed from: g */
    public final ClockFaceView f63178g;

    /* renamed from: h */
    public final MaterialButtonToggleGroup f63179h;

    /* renamed from: i */
    public final View.OnClickListener f63180i;

    /* renamed from: com.google.android.material.timepicker.TimePickerView$a */
    public class ViewOnClickListenerC19097a implements View.OnClickListener {
        public ViewOnClickListenerC19097a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m52084c(TimePickerView.this);
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$b */
    public class C19098b extends GestureDetector.SimpleOnGestureListener {
        public C19098b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m52085d(TimePickerView.this);
            return false;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$c */
    public class ViewOnTouchListenerC19099c implements View.OnTouchListener {

        /* renamed from: d */
        public final /* synthetic */ GestureDetector f63183d;

        public ViewOnTouchListenerC19099c(GestureDetector gestureDetector) {
            this.f63183d = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f63183d.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$d */
    public interface InterfaceC19100d {
    }

    /* renamed from: com.google.android.material.timepicker.TimePickerView$e */
    public interface InterfaceC19101e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC19101e m52084c(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC19100d m52085d(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* renamed from: e */
    public final void m52086e() {
        this.f63175d.setTag(C18818R.id.selection_type, 12);
        this.f63176e.setTag(C18818R.id.selection_type, 10);
        this.f63175d.setOnClickListener(this.f63180i);
        this.f63176e.setOnClickListener(this.f63180i);
        this.f63175d.setAccessibilityClassName("android.view.View");
        this.f63176e.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* renamed from: f */
    public final void m52087f() {
        ViewOnTouchListenerC19099c viewOnTouchListenerC19099c = new ViewOnTouchListenerC19099c(new GestureDetector(getContext(), new C19098b()));
        this.f63175d.setOnTouchListener(viewOnTouchListenerC19099c);
        this.f63176e.setOnTouchListener(viewOnTouchListenerC19099c);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i14) {
        super.onVisibilityChanged(view, i14);
        if (view == this && i14 == 0) {
            this.f63176e.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f63180i = new ViewOnClickListenerC19097a();
        LayoutInflater.from(context).inflate(C18818R.layout.material_timepicker, this);
        this.f63178g = (ClockFaceView) findViewById(C18818R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C18818R.id.material_clock_period_toggle);
        this.f63179h = materialButtonToggleGroup;
        materialButtonToggleGroup.m50206b(new MaterialButtonToggleGroup.InterfaceC18881d() { // from class: com.google.android.material.timepicker.d
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC18881d
            /* renamed from: a */
            public final void mo50231a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i15, boolean z14) {
                this.f63188a.getClass();
            }
        });
        this.f63175d = (Chip) findViewById(C18818R.id.material_minute_tv);
        this.f63176e = (Chip) findViewById(C18818R.id.material_hour_tv);
        this.f63177f = (ClockHandView) findViewById(C18818R.id.material_clock_hand);
        m52087f();
        m52086e();
    }
}
