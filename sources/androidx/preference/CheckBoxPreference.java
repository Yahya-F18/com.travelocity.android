package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.expedia.bookings.utils.Constants;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* renamed from: J */
    public final C4619a f25555J;

    /* renamed from: androidx.preference.CheckBoxPreference$a */
    public class C4619a implements CompoundButton.OnCheckedChangeListener {
        public C4619a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
            if (CheckBoxPreference.this.m22066a(Boolean.valueOf(z14))) {
                CheckBoxPreference.this.m22103M(z14);
            } else {
                compoundButton.setChecked(!z14);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    @Override // androidx.preference.Preference
    /* renamed from: F */
    public void mo22036F(View view) {
        super.mo22036F(view);
        m22038S(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public final void m22037R(View view) {
        boolean z14 = view instanceof CompoundButton;
        if (z14) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f25646G);
        }
        if (z14) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f25555J);
        }
    }

    /* renamed from: S */
    public final void m22038S(View view) {
        if (((AccessibilityManager) m22068i().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY)).isEnabled()) {
            m22037R(view.findViewById(android.R.id.checkbox));
            m22107Q(view.findViewById(android.R.id.summary));
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25555J = new C4619a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.CheckBoxPreference, i14, i15);
        m22106P(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.CheckBoxPreference_summaryOn, C4628R.styleable.CheckBoxPreference_android_summaryOn));
        m22105O(C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.CheckBoxPreference_summaryOff, C4628R.styleable.CheckBoxPreference_android_summaryOff));
        m22104N(C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.CheckBoxPreference_disableDependentsState, C4628R.styleable.CheckBoxPreference_android_disableDependentsState, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.checkBoxPreferenceStyle, android.R.attr.checkBoxPreferenceStyle));
    }
}
