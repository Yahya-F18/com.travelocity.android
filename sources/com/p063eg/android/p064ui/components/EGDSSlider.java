package com.p063eg.android.p064ui.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.p064ui.helpers.EGDSSliderHelper;
import dk0.C22223c;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: EGDSSlider.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0002CDB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010)\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010$\u0012\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010B\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, m122960d2 = {"Lcom/eg/android/ui/components/EGDSSlider;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "minValue", "maxValue", "", "g", "(II)V", "step", "setStep", "(I)V", PhoneLaunchActivity.TAG, "", "enabled", "setEnabled", "(Z)V", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "thumb", "", "e", "(Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;II)Ljava/lang/String;", "Lcom/eg/android/ui/components/EGDSSlider$b;", "labelFormatter", "h", "(IILcom/eg/android/ui/components/EGDSSlider$b;)V", "Ldk0/c;", "d", "Ldk0/c;", "binding", "Lcom/eg/android/ui/helpers/EGDSSliderHelper;", "Lcom/eg/android/ui/helpers/EGDSSliderHelper;", "getSeekbar", "()Lcom/eg/android/ui/helpers/EGDSSliderHelper;", "getSeekbar$annotations", "()V", "seekbar", "Lcom/eg/android/ui/components/TextView;", "Lcom/eg/android/ui/components/TextView;", "maxValueLabel", "minValueLabel", "Lcom/eg/android/ui/components/EGDSSlider$b;", "getLabelFormatter", "()Lcom/eg/android/ui/components/EGDSSlider$b;", "setLabelFormatter", "(Lcom/eg/android/ui/components/EGDSSlider$b;)V", "Lcom/eg/android/ui/components/EGDSSlider$c;", "i", "Lcom/eg/android/ui/components/EGDSSlider$c;", "getOnValuesChanged", "()Lcom/eg/android/ui/components/EGDSSlider$c;", "setOnValuesChanged", "(Lcom/eg/android/ui/components/EGDSSlider$c;)V", "onValuesChanged", "j", "I", "minRangeValue", "k", "maxRangeValue", "l", "Z", "isDoubleSlidingBar", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class EGDSSlider extends ConstraintLayout {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C22223c binding;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EGDSSliderHelper seekbar;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView maxValueLabel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TextView minValueLabel;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC8875b labelFormatter;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC8876c onValuesChanged;

    /* renamed from: j, reason: from kotlin metadata */
    public int minRangeValue;

    /* renamed from: k, reason: from kotlin metadata */
    public int maxRangeValue;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isDoubleSlidingBar;

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/eg/android/ui/components/EGDSSlider$a", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$c;", "", "minValue", "maxValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)V", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "thumb", "b", "(IILcom/eg/android/ui/helpers/EGDSSliderHelper$d;)V", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.EGDSSlider$a */
    public static final class C8874a implements EGDSSliderHelper.InterfaceC8901c {
        public C8874a() {
        }

        @Override // com.p063eg.android.p064ui.helpers.EGDSSliderHelper.InterfaceC8901c
        /* renamed from: a */
        public void mo35512a(int minValue, int maxValue) {
            EGDSSlider eGDSSlider = EGDSSlider.this;
            eGDSSlider.m35511h(minValue + eGDSSlider.minRangeValue, EGDSSlider.this.minRangeValue + maxValue, EGDSSlider.this.getLabelFormatter());
        }

        @Override // com.p063eg.android.p064ui.helpers.EGDSSliderHelper.InterfaceC8901c
        /* renamed from: b */
        public void mo35513b(int minValue, int maxValue, EGDSSliderHelper.EnumC8902d thumb) {
            int i14 = minValue + EGDSSlider.this.minRangeValue;
            int i15 = EGDSSlider.this.minRangeValue + maxValue;
            EGDSSlider eGDSSlider = EGDSSlider.this;
            EGDSSliderHelper.EnumC8902d enumC8902d = EGDSSliderHelper.EnumC8902d.MIN;
            if (enumC8902d != thumb) {
                enumC8902d = EGDSSliderHelper.EnumC8902d.MAX;
            }
            eGDSSlider.announceForAccessibility(eGDSSlider.m35508e(enumC8902d, i14, i15));
            EGDSSlider eGDSSlider2 = EGDSSlider.this;
            eGDSSlider2.m35511h(i14, i15, eGDSSlider2.getLabelFormatter());
            InterfaceC8876c onValuesChanged = EGDSSlider.this.getOnValuesChanged();
            if (onValuesChanged == null) {
                return;
            }
            onValuesChanged.getValues(i14, i15);
        }
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/android/ui/components/EGDSSlider$b;", "", "", "value", "", "format", "(I)Ljava/lang/String;", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.EGDSSlider$b */
    public interface InterfaceC8875b {
        @NotNull
        String format(int value);
    }

    /* compiled from: EGDSSlider.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/android/ui/components/EGDSSlider$c;", "", "", "minValue", "maxValue", "", "getValues", "(II)V", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.components.EGDSSlider$c */
    public interface InterfaceC8876c {
        void getValues(int minValue, int maxValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSSlider(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C22223c c22223cM65064c = C22223c.m65064c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c22223cM65064c, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = c22223cM65064c;
        EGDSSliderHelper eGDSSliderHelper = c22223cM65064c.f76808d;
        Intrinsics.checkNotNullExpressionValue(eGDSSliderHelper, "binding.seekbar");
        this.seekbar = eGDSSliderHelper;
        TextView textView = c22223cM65064c.f76806b;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.maxValueLabel");
        this.maxValueLabel = textView;
        TextView textView2 = c22223cM65064c.f76807c;
        Intrinsics.checkNotNullExpressionValue(textView2, "binding.minValueLabel");
        this.minValueLabel = textView2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.EDGSSlider, 0, 0);
        this.isDoubleSlidingBar = typedArrayObtainStyledAttributes.getBoolean(C8877R.styleable.EDGSSlider_isDoubleBar, false);
        String string = typedArrayObtainStyledAttributes.getString(C8877R.styleable.EDGSSlider_sliderValueAccessibilityLabel);
        string = string == null ? context.getString(C8877R.string.default_accessibility_label) : string;
        Intrinsics.checkNotNullExpressionValue(string, "styledAttributes.getString(R.styleable.EDGSSlider_sliderValueAccessibilityLabel) ?: context.getString(R.string.default_accessibility_label)");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        eGDSSliderHelper.setSliderValueAccessibilityLabel(string);
        if (this.isDoubleSlidingBar) {
            eGDSSliderHelper.setIsSingleBar(false);
            layoutParams2.addRule(11, -1);
        } else {
            eGDSSliderHelper.setIsSingleBar(true);
        }
        m35509f(typedArrayObtainStyledAttributes.getInt(C8877R.styleable.EDGSSlider_minValue, 0), typedArrayObtainStyledAttributes.getInt(C8877R.styleable.EDGSSlider_maxValue, 100));
        eGDSSliderHelper.setOnRangeSeekBarChangeListener(new C8874a());
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(C8877R.styleable.EDGSSlider_android_enabled, true));
        eGDSSliderHelper.setStep(typedArrayObtainStyledAttributes.getInt(C8877R.styleable.EDGSSlider_stepValue, 10));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    public final String m35508e(EGDSSliderHelper.EnumC8902d thumb, int minValue, int maxValue) {
        if (!this.isDoubleSlidingBar) {
            C37921a c37921aM113653e = C37921a.m113653e(getContext().getString(C8877R.string.f44330x152d94f7));
            InterfaceC8875b interfaceC8875b = this.labelFormatter;
            return c37921aM113653e.m113662l("value", interfaceC8875b == null ? String.valueOf(maxValue) : interfaceC8875b.format(maxValue)).m113657b().toString();
        }
        if (thumb == EGDSSliderHelper.EnumC8902d.MIN) {
            C37921a c37921aM113653e2 = C37921a.m113653e(getContext().getString(C8877R.string.f44331xad124f9e));
            InterfaceC8875b interfaceC8875b2 = this.labelFormatter;
            return c37921aM113653e2.m113662l("value", interfaceC8875b2 == null ? String.valueOf(minValue) : interfaceC8875b2.format(minValue)).m113657b().toString();
        }
        C37921a c37921aM113653e3 = C37921a.m113653e(getContext().getString(C8877R.string.f44328xed7216cc));
        InterfaceC8875b interfaceC8875b3 = this.labelFormatter;
        return c37921aM113653e3.m113662l("value", interfaceC8875b3 == null ? String.valueOf(maxValue) : interfaceC8875b3.format(maxValue)).m113657b().toString();
    }

    /* renamed from: f */
    public final void m35509f(int minValue, int maxValue) {
        this.minRangeValue = minValue;
        this.maxRangeValue = maxValue;
        this.seekbar.setUpperLimit(maxValue - minValue);
        if (this.isDoubleSlidingBar) {
            this.seekbar.setLowerLimit(this.minRangeValue);
        }
        m35511h(minValue, maxValue, this.labelFormatter);
    }

    /* renamed from: g */
    public final void m35510g(int minValue, int maxValue) {
        if (this.isDoubleSlidingBar) {
            this.seekbar.setMinValue(minValue - this.minRangeValue);
            this.seekbar.setMaxValue(maxValue - this.minRangeValue);
        } else {
            this.seekbar.setMaxValue(maxValue - this.minRangeValue);
            this.seekbar.setMinValue(0);
        }
        m35511h(minValue, maxValue, this.labelFormatter);
    }

    public final InterfaceC8875b getLabelFormatter() {
        return this.labelFormatter;
    }

    public final InterfaceC8876c getOnValuesChanged() {
        return this.onValuesChanged;
    }

    @NotNull
    public final EGDSSliderHelper getSeekbar() {
        return this.seekbar;
    }

    /* renamed from: h */
    public final void m35511h(int minValue, int maxValue, InterfaceC8875b labelFormatter) {
        if (this.isDoubleSlidingBar) {
            this.minValueLabel.setText(labelFormatter == null ? String.valueOf(minValue) : labelFormatter.format(minValue));
        }
        this.maxValueLabel.setText(labelFormatter == null ? String.valueOf(maxValue) : labelFormatter.format(maxValue));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.seekbar.setEnabled(enabled);
        if (enabled) {
            this.maxValueLabel.setTextColor(C0149a.getColor(getContext(), C8877R.color.neutral__700));
            if (this.isDoubleSlidingBar) {
                this.minValueLabel.setTextColor(C0149a.getColor(getContext(), C8877R.color.neutral__700));
                return;
            }
            return;
        }
        this.maxValueLabel.setTextColor(C0149a.getColor(getContext(), C8877R.color.neutral__500));
        if (this.isDoubleSlidingBar) {
            this.minValueLabel.setTextColor(C0149a.getColor(getContext(), C8877R.color.neutral__500));
        }
    }

    public final void setLabelFormatter(InterfaceC8875b interfaceC8875b) {
        this.labelFormatter = interfaceC8875b;
    }

    public final void setOnValuesChanged(InterfaceC8876c interfaceC8876c) {
        this.onValuesChanged = interfaceC8876c;
    }

    public final void setStep(int step) {
        this.seekbar.setStep(step);
    }

    public static /* synthetic */ void getSeekbar$annotations() {
    }
}
