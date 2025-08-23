package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.expedia.bookings.utils.Constants;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class SwitchPreference extends TwoStatePreference {

    /* renamed from: J */
    public final C4632a f25636J;

    /* renamed from: K */
    public CharSequence f25637K;

    /* renamed from: L */
    public CharSequence f25638L;

    /* renamed from: androidx.preference.SwitchPreference$a */
    public class C4632a implements CompoundButton.OnCheckedChangeListener {
        public C4632a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
            if (SwitchPreference.this.m22066a(Boolean.valueOf(z14))) {
                SwitchPreference.this.m22103M(z14);
            } else {
                compoundButton.setChecked(!z14);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25636J = new C4632a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.SwitchPreference, i14, i15);
        m22106P(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreference_summaryOn, C4628R.styleable.SwitchPreference_android_summaryOn));
        m22105O(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreference_summaryOff, C4628R.styleable.SwitchPreference_android_summaryOff));
        m22096S(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreference_switchTextOn, C4628R.styleable.SwitchPreference_android_switchTextOn));
        m22095R(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreference_switchTextOff, C4628R.styleable.SwitchPreference_android_switchTextOff));
        m22104N(C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreference_disableDependentsState, C4628R.styleable.SwitchPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: U */
    private void m22094U(View view) {
        if (((AccessibilityManager) m22068i().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY)).isEnabled()) {
            m22097T(view.findViewById(android.R.id.switch_widget));
            m22107Q(view.findViewById(android.R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: F */
    public void mo22036F(View view) {
        super.mo22036F(view);
        m22094U(view);
    }

    /* renamed from: R */
    public void m22095R(CharSequence charSequence) {
        this.f25638L = charSequence;
        mo22042y();
    }

    /* renamed from: S */
    public void m22096S(CharSequence charSequence) {
        this.f25637K = charSequence;
        mo22042y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T */
    public final void m22097T(View view) {
        boolean z14 = view instanceof Switch;
        if (z14) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f25646G);
        }
        if (z14) {
            Switch r44 = (Switch) view;
            r44.setTextOn(this.f25637K);
            r44.setTextOff(this.f25638L);
            r44.setOnCheckedChangeListener(this.f25636J);
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.switchPreferenceStyle, android.R.attr.switchPreferenceStyle));
    }
}
