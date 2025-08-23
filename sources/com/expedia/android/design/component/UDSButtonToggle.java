package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.components.core.views.EGDSTextView;
import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p167d3.C21209a;

/* compiled from: UDSButtonToggle.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u000209H\u0002J\u0012\u0010=\u001a\u0002092\b\u0010>\u001a\u0004\u0018\u00010?H\u0016J\u0010\u0010@\u001a\u0002092\u0006\u0010A\u001a\u00020BH\u0016J\u0006\u0010C\u001a\u000209J\b\u0010D\u001a\u00020)H\u0017J\b\u0010E\u001a\u00020FH\u0002J\b\u0010G\u001a\u000209H\u0002J\u0010\u0010H\u001a\u0002092\u0006\u0010I\u001a\u00020BH\u0016J\u0010\u0010J\u001a\u0002092\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010M\u001a\u0002092\u0006\u0010K\u001a\u00020LH\u0002J\b\u0010N\u001a\u00020OH\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u000bR\u001b\u0010\u0016\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001a\u0010\u0011R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010/\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R(\u00102\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R(\u00105\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.¨\u0006P"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSButtonToggle;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rowIconImageView", "Landroid/widget/ImageView;", "getRowIconImageView", "()Landroid/widget/ImageView;", "rowIconImageView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "rowLabelTextView", "Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "getRowLabelTextView", "()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", "rowLabelTextView$delegate", "stackedIconImageView", "getStackedIconImageView", "stackedIconImageView$delegate", "stackedLabelTextView", "getStackedLabelTextView", "stackedLabelTextView$delegate", "stackedSubLabelTextView", "getStackedSubLabelTextView", "stackedSubLabelTextView$delegate", "buttonStateListener", "Lcom/expedia/android/design/component/UDSCheckboxListener;", "getButtonStateListener", "()Lcom/expedia/android/design/component/UDSCheckboxListener;", "setButtonStateListener", "(Lcom/expedia/android/design/component/UDSCheckboxListener;)V", "value", "Landroid/graphics/drawable/Drawable;", "rowIcon", "getRowIcon", "()Landroid/graphics/drawable/Drawable;", "setRowIcon", "(Landroid/graphics/drawable/Drawable;)V", "", "rowLabelText", "getRowLabelText", "()Ljava/lang/CharSequence;", "setRowLabelText", "(Ljava/lang/CharSequence;)V", "stackedIcon", "getStackedIcon", "setStackedIcon", "stackedLabelText", "getStackedLabelText", "setStackedLabelText", "stackedSubLabelText", "getStackedSubLabelText", "setStackedSubLabelText", "bindViewAttributes", "", "styledAttributes", "Landroid/content/res/TypedArray;", "updateStackedLabelTypeFaceIfApplicable", "setOnClickListener", "clickListener", "Landroid/view/View$OnClickListener;", "setSelected", "selected", "", "toggle", "getContentDescription", "getCompleteStringForAccessibility", "", "updateTints", "setEnabled", "enabled", "updateTextColor", "color", "", "updateIconColor", "disabledOpacity", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSButtonToggle extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSButtonToggle.class, "rowIconImageView", "getRowIconImageView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButtonToggle.class, "rowLabelTextView", "getRowLabelTextView()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButtonToggle.class, "stackedIconImageView", "getStackedIconImageView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButtonToggle.class, "stackedLabelTextView", "getStackedLabelTextView()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButtonToggle.class, "stackedSubLabelTextView", "getStackedSubLabelTextView()Lcom/expediagroup/egds/components/core/views/EGDSTextView;", 0))};
    private UDSCheckboxListener buttonStateListener;

    /* renamed from: rowIconImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rowIconImageView;

    /* renamed from: rowLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rowLabelTextView;

    /* renamed from: stackedIconImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stackedIconImageView;

    /* renamed from: stackedLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stackedLabelTextView;

    /* renamed from: stackedSubLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty stackedSubLabelTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSButtonToggle(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rowIconImageView = KotterKnifeKt.bindView(this, C9671R.id.rowIcon);
        this.rowLabelTextView = KotterKnifeKt.bindView(this, C9671R.id.rowLabel);
        this.stackedIconImageView = KotterKnifeKt.bindView(this, C9671R.id.stacked_icon);
        this.stackedLabelTextView = KotterKnifeKt.bindView(this, C9671R.id.stacked_label);
        this.stackedSubLabelTextView = KotterKnifeKt.bindView(this, C9671R.id.stacked_sublabel);
        View.inflate(context, C9671R.layout.uds_button_toggle, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C9671R.styleable.UDSButtonToggle, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        bindViewAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void bindViewAttributes(TypedArray styledAttributes) {
        Drawable drawable = styledAttributes.getDrawable(C9671R.styleable.UDSButtonToggle_rowIcon);
        String string = styledAttributes.getString(C9671R.styleable.UDSButtonToggle_rowLabel);
        Drawable drawable2 = styledAttributes.getDrawable(C9671R.styleable.UDSButtonToggle_stackedIcon);
        String string2 = styledAttributes.getString(C9671R.styleable.UDSButtonToggle_stackedLabel);
        String string3 = styledAttributes.getString(C9671R.styleable.UDSButtonToggle_stackedSubLabel);
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getRowIconImageView(), drawable);
        TextViewExtensionsKt.setTextAndVisibility(getRowLabelTextView(), string);
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getStackedIconImageView(), drawable2);
        TextViewExtensionsKt.setTextAndVisibility(getStackedLabelTextView(), string2);
        TextViewExtensionsKt.setTextAndVisibility(getStackedSubLabelTextView(), string3);
        updateTints();
        updateStackedLabelTypeFaceIfApplicable();
        setOnClickListener(null);
    }

    private final float disabledOpacity() throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        getResources().getValue(C18515R.fraction.opacity__disabled, typedValue, true);
        return typedValue.getFloat();
    }

    private final String getCompleteStringForAccessibility() {
        StringBuilder sb4 = new StringBuilder();
        CharSequence rowLabelText = getRowLabelText();
        if (rowLabelText != null && !StringsKt.m130339n0(rowLabelText)) {
            sb4.append(getRowLabelText());
        }
        CharSequence stackedLabelText = getStackedLabelText();
        if (stackedLabelText != null && !StringsKt.m130339n0(stackedLabelText)) {
            sb4.append(getStackedLabelText());
        }
        CharSequence stackedSubLabelText = getStackedSubLabelText();
        if (stackedSubLabelText != null && !StringsKt.m130339n0(stackedSubLabelText)) {
            sb4.append(" " + ((Object) getStackedSubLabelText()));
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final ImageView getRowIconImageView() {
        return (ImageView) this.rowIconImageView.getValue(this, $$delegatedProperties[0]);
    }

    private final EGDSTextView getRowLabelTextView() {
        return (EGDSTextView) this.rowLabelTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final ImageView getStackedIconImageView() {
        return (ImageView) this.stackedIconImageView.getValue(this, $$delegatedProperties[2]);
    }

    private final EGDSTextView getStackedLabelTextView() {
        return (EGDSTextView) this.stackedLabelTextView.getValue(this, $$delegatedProperties[3]);
    }

    private final EGDSTextView getStackedSubLabelTextView() {
        return (EGDSTextView) this.stackedSubLabelTextView.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnClickListener$lambda$0(UDSButtonToggle uDSButtonToggle, View.OnClickListener onClickListener, View view) {
        if (uDSButtonToggle.isEnabled()) {
            uDSButtonToggle.setSelected(!uDSButtonToggle.isSelected());
            if (onClickListener != null) {
                onClickListener.onClick(uDSButtonToggle);
            }
        }
    }

    private final void updateIconColor(int color) {
        Drawable drawable = getRowIconImageView().getDrawable();
        if (drawable != null) {
            Drawable drawableM62335r = C21209a.m62335r(drawable);
            Intrinsics.checkNotNullExpressionValue(drawableM62335r, "wrap(...)");
            C21209a.m62331n(drawableM62335r.mutate(), color);
        }
        Drawable drawable2 = getStackedIconImageView().getDrawable();
        if (drawable2 != null) {
            Drawable drawableM62335r2 = C21209a.m62335r(drawable2);
            Intrinsics.checkNotNullExpressionValue(drawableM62335r2, "wrap(...)");
            C21209a.m62331n(drawableM62335r2.mutate(), color);
        }
    }

    private final void updateStackedLabelTypeFaceIfApplicable() {
        Typeface typeface;
        CharSequence stackedSubLabelText = getStackedSubLabelText();
        if (stackedSubLabelText == null || StringsKt.m130339n0(stackedSubLabelText)) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            typeface = new AbstractC18527l.d(context).getTypeface();
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            typeface = new AbstractC18527l.a(context2).getTypeface();
        }
        getStackedLabelTextView().setTypeface(typeface);
    }

    private final void updateTextColor(int color) {
        getRowLabelTextView().setTextColor(color);
        getStackedLabelTextView().setTextColor(color);
        getStackedSubLabelTextView().setTextColor(color);
    }

    private final void updateTints() {
        int color = C0149a.getColor(getContext(), isSelected() ? C18515R.color.button_toggle__default_selected__text_color : C18515R.color.button_toggle__text_color);
        updateIconColor(color);
        updateTextColor(color);
    }

    public final UDSCheckboxListener getButtonStateListener() {
        return this.buttonStateListener;
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        CharSequence charSequenceM113657b = C37921a.m113651c(getContext(), isEnabled() ? isSelected() ? C9671R.string.accessibility_cont_desc_filter_checked_TEMPLATE : C9671R.string.accessibility_cont_desc_filter_not_checked_TEMPLATE : isSelected() ? C9671R.string.accessibility_cont_desc_filter_checked_disabled_TEMPLATE : C9671R.string.accessibility_cont_desc_filter_not_checked_disabled_TEMPLATE).m113662l("filter_label", getCompleteStringForAccessibility()).m113662l("error_label", "").m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    public final Drawable getRowIcon() {
        return getRowIconImageView().getDrawable();
    }

    public final CharSequence getRowLabelText() {
        return getRowLabelTextView().getText();
    }

    public final Drawable getStackedIcon() {
        return getStackedIconImageView().getDrawable();
    }

    public final CharSequence getStackedLabelText() {
        return getStackedLabelTextView().getText();
    }

    public final CharSequence getStackedSubLabelText() {
        return getStackedSubLabelTextView().getText();
    }

    public final void setButtonStateListener(UDSCheckboxListener uDSCheckboxListener) {
        this.buttonStateListener = uDSCheckboxListener;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setAlpha(enabled ? 1.0f : disabledOpacity());
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener clickListener) {
        super.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSButtonToggle.setOnClickListener$lambda$0(this.f46684d, clickListener, view);
            }
        });
    }

    public final void setRowIcon(Drawable drawable) {
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getRowIconImageView(), drawable);
        updateTints();
    }

    public final void setRowLabelText(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getRowLabelTextView(), charSequence);
        updateTints();
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        updateTints();
        if (selected) {
            UDSCheckboxListener uDSCheckboxListener = this.buttonStateListener;
            if (uDSCheckboxListener != null) {
                uDSCheckboxListener.onSelect();
                return;
            }
            return;
        }
        UDSCheckboxListener uDSCheckboxListener2 = this.buttonStateListener;
        if (uDSCheckboxListener2 != null) {
            uDSCheckboxListener2.onUnselect();
        }
    }

    public final void setStackedIcon(Drawable drawable) {
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getStackedIconImageView(), drawable);
        updateTints();
    }

    public final void setStackedLabelText(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getStackedLabelTextView(), charSequence);
        updateTints();
    }

    public final void setStackedSubLabelText(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getStackedSubLabelTextView(), charSequence);
        updateStackedLabelTypeFaceIfApplicable();
        updateTints();
    }

    public final void toggle() {
        if (isEnabled()) {
            setSelected(!isSelected());
        }
    }
}
