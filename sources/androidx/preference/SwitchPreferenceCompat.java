package androidx.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.expedia.bookings.utils.Constants;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* renamed from: J */
    public final C4633a f25640J;

    /* renamed from: K */
    public CharSequence f25641K;

    /* renamed from: L */
    public CharSequence f25642L;

    /* renamed from: androidx.preference.SwitchPreferenceCompat$a */
    public class C4633a implements CompoundButton.OnCheckedChangeListener {
        public C4633a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
            if (SwitchPreferenceCompat.this.m22066a(Boolean.valueOf(z14))) {
                SwitchPreferenceCompat.this.m22103M(z14);
            } else {
                compoundButton.setChecked(!z14);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25640J = new C4633a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.SwitchPreferenceCompat, i14, i15);
        m22106P(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreferenceCompat_summaryOn, C4628R.styleable.SwitchPreferenceCompat_android_summaryOn));
        m22105O(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreferenceCompat_summaryOff, C4628R.styleable.SwitchPreferenceCompat_android_summaryOff));
        m22101S(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreferenceCompat_switchTextOn, C4628R.styleable.SwitchPreferenceCompat_android_switchTextOn));
        m22100R(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreferenceCompat_switchTextOff, C4628R.styleable.SwitchPreferenceCompat_android_switchTextOff));
        m22104N(C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.SwitchPreferenceCompat_disableDependentsState, C4628R.styleable.SwitchPreferenceCompat_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T */
    private void m22098T(View view) throws Resources.NotFoundException {
        boolean z14 = view instanceof SwitchCompat;
        if (z14) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f25646G);
        }
        if (z14) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f25641K);
            switchCompat.setTextOff(this.f25642L);
            switchCompat.setOnCheckedChangeListener(this.f25640J);
        }
    }

    /* renamed from: U */
    private void m22099U(View view) throws Resources.NotFoundException {
        if (((AccessibilityManager) m22068i().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY)).isEnabled()) {
            m22098T(view.findViewById(C4628R.id.switchWidget));
            m22107Q(view.findViewById(android.R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: F */
    public void mo22036F(View view) throws Resources.NotFoundException {
        super.mo22036F(view);
        m22099U(view);
    }

    /* renamed from: R */
    public void m22100R(CharSequence charSequence) {
        this.f25642L = charSequence;
        mo22042y();
    }

    /* renamed from: S */
    public void m22101S(CharSequence charSequence) {
        this.f25641K = charSequence;
        mo22042y();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4628R.attr.switchPreferenceCompatStyle);
    }
}
