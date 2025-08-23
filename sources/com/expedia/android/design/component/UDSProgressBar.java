package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSProgressBar.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R(\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR&\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020!8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006+"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSProgressBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "labelTextView", "Lcom/eg/android/ui/components/TextView;", "getLabelTextView", "()Lcom/eg/android/ui/components/TextView;", "labelTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "valueTextView", "getValueTextView", "valueTextView$delegate", "fillPercentageTextView", "Lcom/expedia/android/design/component/UDSLoader;", "getFillPercentageTextView", "()Lcom/expedia/android/design/component/UDSLoader;", "fillPercentageTextView$delegate", "value", "", PillElement.JSON_PROPERTY_LABEL, "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "getValue", "setValue", "", "percentage", "getPercentage", "()I", "setPercentage", "(I)V", "bindViewAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSProgressBar extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSProgressBar.class, "labelTextView", "getLabelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSProgressBar.class, "valueTextView", "getValueTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSProgressBar.class, "fillPercentageTextView", "getFillPercentageTextView()Lcom/expedia/android/design/component/UDSLoader;", 0))};
    private final AttributeSet attrs;

    /* renamed from: fillPercentageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fillPercentageTextView;

    /* renamed from: labelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty labelTextView;
    private int percentage;

    /* renamed from: valueTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty valueTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSProgressBar(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.labelTextView = KotterKnifeKt.bindView(this, C9671R.id.progress_bar_label);
        this.valueTextView = KotterKnifeKt.bindView(this, C9671R.id.progress_bar_value);
        this.fillPercentageTextView = KotterKnifeKt.bindView(this, C9671R.id.progress_bar_fill);
        View.inflate(getContext(), C9671R.layout.uds_progress_bar, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C9671R.styleable.UDSProgressBar, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        bindViewAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void bindViewAttributes(TypedArray typedArray) {
        setLabel(typedArray.getString(C9671R.styleable.UDSProgressBar_barLabel));
        setValue(typedArray.getString(C9671R.styleable.UDSProgressBar_barValue));
        setPercentage(typedArray.getInt(C9671R.styleable.UDSProgressBar_barPercentage, 0));
    }

    private final UDSLoader getFillPercentageTextView() {
        return (UDSLoader) this.fillPercentageTextView.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getLabelTextView() {
        return (TextView) this.labelTextView.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getValueTextView() {
        return (TextView) this.valueTextView.getValue(this, $$delegatedProperties[1]);
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final CharSequence getLabel() {
        return getLabelTextView().getText();
    }

    public final int getPercentage() {
        return getFillPercentageTextView().getProgress();
    }

    public final CharSequence getValue() {
        return getValueTextView().getText();
    }

    public final void setLabel(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getLabelTextView(), charSequence);
    }

    public final void setPercentage(int i14) {
        getFillPercentageTextView().setProgress(i14);
        this.percentage = i14;
    }

    public final void setValue(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getValueTextView(), charSequence);
    }
}
