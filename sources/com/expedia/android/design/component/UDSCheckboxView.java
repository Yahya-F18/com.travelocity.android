package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ResourcesExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.android.p064ui.components.TextView;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSCheckboxView.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u000207J\u000e\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u000207J\u0010\u0010=\u001a\u0002072\b\u0010>\u001a\u0004\u0018\u00010\u001fJ\u0012\u0010?\u001a\u0002072\b\u0010@\u001a\u0004\u0018\u00010!H\u0016J\b\u0010A\u001a\u00020#H\u0017J\b\u0010B\u001a\u00020)H\u0016J\b\u0010C\u001a\u000207H\u0002J\b\u0010D\u001a\u00020)H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0019\u0010\u0013R\u001b\u0010\u001b\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001c\u0010\u0013R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010.\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R$\u00100\u001a\u00020#2\u0006\u0010\"\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(R$\u00103\u001a\u00020#2\u0006\u0010\"\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010&\"\u0004\b5\u0010(¨\u0006E"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSCheckboxView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "checkbox", "Landroidx/appcompat/widget/AppCompatCheckBox;", "getCheckbox", "()Landroidx/appcompat/widget/AppCompatCheckBox;", "checkbox$delegate", "Lkotlin/properties/ReadOnlyProperty;", "checkboxLabel", "Lcom/eg/android/ui/components/TextView;", "getCheckboxLabel", "()Lcom/eg/android/ui/components/TextView;", "checkboxLabel$delegate", "errorLabel", "getErrorLabel", "errorLabel$delegate", "descriptionLabel", "getDescriptionLabel", "descriptionLabel$delegate", "priceLabel", "getPriceLabel", "priceLabel$delegate", "containerClickListener", "Lcom/expedia/android/design/component/UDSCheckboxListener;", "externalClickListener", "Landroid/view/View$OnClickListener;", "value", "", "displayValue", "getDisplayValue", "()Ljava/lang/CharSequence;", "setDisplayValue", "(Ljava/lang/CharSequence;)V", "", "isChecked", "()Z", "setChecked", "(Z)V", "isViewEnabled", "setViewEnabled", "priceLabelValue", "getPriceLabelValue", "setPriceLabelValue", "description", "getDescription", "setDescription", "toggle", "", "reset", "setError", "errorMessage", "", "clearError", "setCheckBoxListener", "clickListener", "setOnClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "getContentDescription", "hasOnClickListeners", "bindViewAttributes", "isErrorVisible", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSCheckboxView extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSCheckboxView.class, "checkbox", "getCheckbox()Landroidx/appcompat/widget/AppCompatCheckBox;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSCheckboxView.class, "checkboxLabel", "getCheckboxLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSCheckboxView.class, "errorLabel", "getErrorLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSCheckboxView.class, "descriptionLabel", "getDescriptionLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSCheckboxView.class, "priceLabel", "getPriceLabel()Lcom/eg/android/ui/components/TextView;", 0))};

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: checkbox$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty checkbox;

    /* renamed from: checkboxLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty checkboxLabel;
    private UDSCheckboxListener containerClickListener;

    /* renamed from: descriptionLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty descriptionLabel;

    /* renamed from: errorLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorLabel;
    private View.OnClickListener externalClickListener;

    /* renamed from: priceLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSCheckboxView(@NotNull Context context, @NotNull AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.checkbox = KotterKnifeKt.bindView(this, C9671R.id.checkbox);
        this.checkboxLabel = KotterKnifeKt.bindView(this, C9671R.id.checkbox_Label);
        this.errorLabel = KotterKnifeKt.bindView(this, C9671R.id.error_label);
        this.descriptionLabel = KotterKnifeKt.bindView(this, C9671R.id.description_label);
        this.priceLabel = KotterKnifeKt.bindView(this, C9671R.id.price_Label);
        View.inflate(getContext(), C9671R.layout.uds_checkbox, this);
        bindViewAttributes();
        super.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSCheckboxView._init_$lambda$0(this.f46707d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(UDSCheckboxView uDSCheckboxView, View view) {
        uDSCheckboxView.toggle();
        View.OnClickListener onClickListener = uDSCheckboxView.externalClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private final void bindViewAttributes() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C9671R.styleable.UDSCheckboxView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setViewEnabled(typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSCheckboxView_enabled, true));
        setChecked(typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSCheckboxView_checked, false));
        CharSequence text = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSCheckboxView_displayLabel);
        if (text == null) {
            text = "";
        }
        setDisplayValue(text);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSCheckboxView_priceLabel);
        if (text2 == null) {
            text2 = "";
        }
        setPriceLabelValue(text2);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSCheckboxView_descLabel);
        if (text3 == null) {
            text3 = "";
        }
        setDescription(text3);
        CharSequence text4 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSCheckboxView_errorLabel);
        CharSequence charSequence = text4 != null ? text4 : "";
        if (charSequence.length() > 0) {
            setError(charSequence.toString());
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final AppCompatCheckBox getCheckbox() {
        return (AppCompatCheckBox) this.checkbox.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getCheckboxLabel() {
        return (TextView) this.checkboxLabel.getValue(this, $$delegatedProperties[1]);
    }

    private final TextView getDescriptionLabel() {
        return (TextView) this.descriptionLabel.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getErrorLabel() {
        return (TextView) this.errorLabel.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getPriceLabel() {
        return (TextView) this.priceLabel.getValue(this, $$delegatedProperties[4]);
    }

    private final boolean isErrorVisible() {
        return getErrorLabel().getVisibility() == 0;
    }

    public final void clearError() {
        getErrorLabel().setText("");
        getErrorLabel().setVisibility(8);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        CharSequence charSequenceM113657b = C37921a.m113651c(getContext(), isEnabled() ? isChecked() ? C9671R.string.accessibility_cont_desc_filter_checked_TEMPLATE : C9671R.string.accessibility_cont_desc_filter_not_checked_TEMPLATE : isChecked() ? C9671R.string.accessibility_cont_desc_filter_checked_disabled_TEMPLATE : C9671R.string.accessibility_cont_desc_filter_not_checked_disabled_TEMPLATE).m113662l("filter_label", getDisplayValue()).m113662l("error_label", isErrorVisible() ? getErrorLabel().getText() : "").m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    @NotNull
    public final CharSequence getDescription() {
        CharSequence text = getDescriptionLabel().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @NotNull
    public final CharSequence getDisplayValue() {
        CharSequence text = getCheckboxLabel().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @NotNull
    public final CharSequence getPriceLabelValue() {
        CharSequence text = getPriceLabel().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // android.view.View
    public boolean hasOnClickListeners() {
        return this.containerClickListener != null;
    }

    public final boolean isChecked() {
        return getCheckbox().isChecked();
    }

    public final boolean isViewEnabled() {
        return isEnabled();
    }

    public final void reset() {
        setChecked(false);
    }

    public final void setCheckBoxListener(UDSCheckboxListener clickListener) {
        this.containerClickListener = clickListener;
    }

    public final void setChecked(boolean z14) {
        getCheckbox().setChecked(z14);
    }

    public final void setDescription(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TextViewExtensionsKt.setTextAndVisibility(getDescriptionLabel(), value);
    }

    public final void setDisplayValue(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getCheckboxLabel().setText(value);
    }

    public final void setError(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        getErrorLabel().setText(errorMessage);
        getErrorLabel().setVisibility(0);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener listener) {
        this.externalClickListener = listener;
    }

    public final void setPriceLabelValue(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TextViewExtensionsKt.setTextAndVisibility(getPriceLabel(), value);
    }

    public final void setViewEnabled(boolean z14) throws Resources.NotFoundException {
        float floatResource;
        setEnabled(z14);
        if (z14) {
            floatResource = 1.0f;
        } else {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            floatResource = ResourcesExtensionsKt.getFloatResource(resources, C18515R.fraction.opacity__1);
        }
        setAlpha(floatResource);
    }

    public final void toggle() {
        setChecked(!isChecked());
        if (isEnabled()) {
            if (isChecked()) {
                UDSCheckboxListener uDSCheckboxListener = this.containerClickListener;
                if (uDSCheckboxListener != null) {
                    uDSCheckboxListener.onSelect();
                    return;
                }
                return;
            }
            UDSCheckboxListener uDSCheckboxListener2 = this.containerClickListener;
            if (uDSCheckboxListener2 != null) {
                uDSCheckboxListener2.onUnselect();
            }
        }
    }
}
