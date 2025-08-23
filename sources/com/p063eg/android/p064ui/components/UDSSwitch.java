package com.p063eg.android.p064ui.components;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.android.p064ui.components.UDSSwitch;
import dk0.C22227g;
import dk0.C22228h;
import gk0.C30306b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSSwitch.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\b\u0001\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010)\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u00100\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00103\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R$\u00107\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00128F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u0015¨\u00068"}, m122960d2 = {"Lcom/eg/android/ui/components/UDSSwitch;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "toggle", "()V", "Landroid/graphics/drawable/Drawable;", "getSwitchThumb", "()Landroid/graphics/drawable/Drawable;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "", "enabled", "setEnabled", "(Z)V", "Landroid/content/res/TypedArray;", "typedArray", "e", "(Landroid/content/res/TypedArray;)V", PhoneLaunchActivity.TAG, "", "resource", "", "d", "(I)F", "Lcom/eg/android/ui/components/TextView;", "Lcom/eg/android/ui/components/TextView;", "udsSwitchLabel", "udsSwitchDescription", "Landroidx/appcompat/widget/SwitchCompat;", "Landroidx/appcompat/widget/SwitchCompat;", "udsSwitchCompat", "g", "F", "disabledOpacity", "", "value", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", PillElement.JSON_PROPERTY_LABEL, "getDescription", "setDescription", "description", "getChecked", "()Z", "setChecked", "checked", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class UDSSwitch extends ConstraintLayout {

    /* renamed from: d, reason: from kotlin metadata */
    public TextView udsSwitchLabel;

    /* renamed from: e, reason: from kotlin metadata */
    public TextView udsSwitchDescription;

    /* renamed from: f, reason: from kotlin metadata */
    public SwitchCompat udsSwitchCompat;

    /* renamed from: g, reason: from kotlin metadata */
    public final float disabledOpacity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSSwitch(@NotNull Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.disabledOpacity = m35526d(C8877R.fraction.checkbox__disabled__opacity);
        TypedArray styledAttributes = context.obtainStyledAttributes(attributeSet, C8877R.styleable.UDSSwitch, 0, 0);
        Intrinsics.checkNotNullExpressionValue(styledAttributes, "styledAttributes");
        m35527e(styledAttributes);
        styledAttributes.recycle();
        setOnClickListener(new View.OnClickListener() { // from class: ck0.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                UDSSwitch.m35525c(this.f42647d, view);
            }
        });
    }

    /* renamed from: c */
    public static final void m35525c(UDSSwitch this$0, View view) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggle();
    }

    private final Drawable getSwitchThumb() throws Resources.NotFoundException {
        Drawable switchThumbUncheckBackground = getResources().getDrawable(C8877R.drawable.switch_thumb_unchecked_background, getContext().getTheme());
        Drawable drawableMutate = getResources().getDrawable(C8877R.drawable.switch_thumb_icon_unchecked, getContext().getTheme()).mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "resources.getDrawable(R.drawable.switch_thumb_icon_unchecked, context.theme).mutate()");
        drawableMutate.setTint(getResources().getColor(C8877R.color.checkbox__unselected__default__border_color, getContext().getTheme()));
        Intrinsics.checkNotNullExpressionValue(switchThumbUncheckBackground, "switchThumbUncheckBackground");
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{switchThumbUncheckBackground, drawableMutate});
        Drawable switchThumbCheckBackground = getResources().getDrawable(C8877R.drawable.switch_thumb_checked_background, getContext().getTheme());
        Drawable drawableMutate2 = getResources().getDrawable(C8877R.drawable.switch_thumb_icon_checked, getContext().getTheme()).mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate2, "resources.getDrawable(R.drawable.switch_thumb_icon_checked, context.theme).mutate()");
        drawableMutate2.setTint(getResources().getColor(C8877R.color.switch__selected__background_color, getContext().getTheme()));
        Intrinsics.checkNotNullExpressionValue(switchThumbCheckBackground, "switchThumbCheckBackground");
        LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{switchThumbCheckBackground, drawableMutate2});
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, layerDrawable2);
        stateListDrawable.addState(new int[0], layerDrawable);
        return stateListDrawable;
    }

    private final void toggle() throws Resources.NotFoundException {
        SwitchCompat switchCompat = this.udsSwitchCompat;
        if (switchCompat == null) {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
        if (switchCompat != null) {
            switchCompat.setChecked(!switchCompat.isChecked());
        } else {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
    }

    /* renamed from: d */
    public final float m35526d(int resource) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        getResources().getValue(resource, typedValue, true);
        return typedValue.getFloat();
    }

    /* renamed from: e */
    public final void m35527e(TypedArray typedArray) throws Resources.NotFoundException {
        if (typedArray.getInt(C8877R.styleable.UDSSwitch_alignment, 0) == 0) {
            C22227g c22227gM65075b = C22227g.m65075b(LayoutInflater.from(getContext()), this);
            Intrinsics.checkNotNullExpressionValue(c22227gM65075b, "inflate(LayoutInflater.from(context), this)");
            TextView textView = c22227gM65075b.f76837d;
            Intrinsics.checkNotNullExpressionValue(textView, "leadingBinding.udsSwitchLabel");
            this.udsSwitchLabel = textView;
            TextView textView2 = c22227gM65075b.f76836c;
            Intrinsics.checkNotNullExpressionValue(textView2, "leadingBinding.udsSwitchDescription");
            this.udsSwitchDescription = textView2;
            SwitchCompat switchCompat = c22227gM65075b.f76835b;
            Intrinsics.checkNotNullExpressionValue(switchCompat, "leadingBinding.udsSwitchCompat");
            this.udsSwitchCompat = switchCompat;
        } else {
            C22228h c22228hM65077b = C22228h.m65077b(LayoutInflater.from(getContext()), this);
            Intrinsics.checkNotNullExpressionValue(c22228hM65077b, "inflate(LayoutInflater.from(context), this)");
            TextView textView3 = c22228hM65077b.f76841d;
            Intrinsics.checkNotNullExpressionValue(textView3, "trailingBinding.udsSwitchLabel");
            this.udsSwitchLabel = textView3;
            TextView textView4 = c22228hM65077b.f76840c;
            Intrinsics.checkNotNullExpressionValue(textView4, "trailingBinding.udsSwitchDescription");
            this.udsSwitchDescription = textView4;
            SwitchCompat switchCompat2 = c22228hM65077b.f76839b;
            Intrinsics.checkNotNullExpressionValue(switchCompat2, "trailingBinding.udsSwitchCompat");
            this.udsSwitchCompat = switchCompat2;
        }
        String string = typedArray.getString(C8877R.styleable.UDSSwitch_label);
        TextView textView5 = this.udsSwitchLabel;
        if (textView5 == null) {
            Intrinsics.m123828w("udsSwitchLabel");
            throw null;
        }
        C30306b.m90561a(textView5, string);
        String string2 = typedArray.getString(C8877R.styleable.UDSSwitch_description);
        TextView textView6 = this.udsSwitchDescription;
        if (textView6 == null) {
            Intrinsics.m123828w("udsSwitchDescription");
            throw null;
        }
        C30306b.m90561a(textView6, string2);
        m35528f();
        setEnabled(typedArray.getBoolean(C8877R.styleable.UDSSwitch_android_enabled, true));
        boolean z14 = typedArray.getBoolean(C8877R.styleable.UDSSwitch_android_checked, false);
        SwitchCompat switchCompat3 = this.udsSwitchCompat;
        if (switchCompat3 != null) {
            switchCompat3.setChecked(z14);
        } else {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
    }

    /* renamed from: f */
    public final void m35528f() {
        SwitchCompat switchCompat = this.udsSwitchCompat;
        if (switchCompat == null) {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
        switchCompat.setThumbDrawable(getSwitchThumb());
        SwitchCompat switchCompat2 = this.udsSwitchCompat;
        if (switchCompat2 != null) {
            switchCompat2.setTrackDrawable(getResources().getDrawable(C8877R.drawable.switch_track, getContext().getTheme()));
        } else {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
    }

    public final boolean getChecked() {
        SwitchCompat switchCompat = this.udsSwitchCompat;
        if (switchCompat != null) {
            return switchCompat.isChecked();
        }
        Intrinsics.m123828w("udsSwitchCompat");
        throw null;
    }

    public final CharSequence getDescription() {
        TextView textView = this.udsSwitchDescription;
        if (textView != null) {
            return textView.getText();
        }
        Intrinsics.m123828w("udsSwitchDescription");
        throw null;
    }

    public final CharSequence getLabel() {
        TextView textView = this.udsSwitchLabel;
        if (textView != null) {
            return textView.getText();
        }
        Intrinsics.m123828w("udsSwitchLabel");
        throw null;
    }

    public final void setChecked(boolean z14) throws Resources.NotFoundException {
        SwitchCompat switchCompat = this.udsSwitchCompat;
        if (switchCompat != null) {
            switchCompat.setChecked(z14);
        } else {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
    }

    public final void setDescription(CharSequence charSequence) {
        TextView textView = this.udsSwitchDescription;
        if (textView != null) {
            C30306b.m90561a(textView, charSequence);
        } else {
            Intrinsics.m123828w("udsSwitchDescription");
            throw null;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setAlpha(enabled ? 1.0f : this.disabledOpacity);
        SwitchCompat switchCompat = this.udsSwitchCompat;
        if (switchCompat != null) {
            switchCompat.setEnabled(enabled);
        } else {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
    }

    public final void setLabel(CharSequence charSequence) {
        TextView textView = this.udsSwitchLabel;
        if (textView != null) {
            C30306b.m90561a(textView, charSequence);
        } else {
            Intrinsics.m123828w("udsSwitchLabel");
            throw null;
        }
    }

    public final void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        SwitchCompat switchCompat = this.udsSwitchCompat;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(listener);
        } else {
            Intrinsics.m123828w("udsSwitchCompat");
            throw null;
        }
    }
}
