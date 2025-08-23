package com.expedia.bookings.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p148vm.POSViewModel;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: POSView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0019\u0010\u0016¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/widget/POSView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "countryLabelTextView", "Lcom/eg/android/ui/components/TextView;", "getCountryLabelTextView", "()Lcom/eg/android/ui/components/TextView;", "countryLabelTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "countryTextView", "getCountryTextView", "countryTextView$delegate", "flagIconView", "Landroid/widget/ImageView;", "getFlagIconView", "()Landroid/widget/ImageView;", "flagIconView$delegate", "posSelectorImageView", "getPosSelectorImageView", "posSelectorImageView$delegate", "bindViewAttributes", "", "setTextStyles", "textLabelStyle", "", "textValueStyle", "setPOSData", "posViewModel", "Lcom/expedia/vm/POSViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class POSView extends RelativeLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(POSView.class, "countryLabelTextView", "getCountryLabelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(POSView.class, "countryTextView", "getCountryTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(POSView.class, "flagIconView", "getFlagIconView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(POSView.class, "posSelectorImageView", "getPosSelectorImageView()Landroid/widget/ImageView;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: countryLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty countryLabelTextView;

    /* renamed from: countryTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty countryTextView;

    /* renamed from: flagIconView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty flagIconView;

    /* renamed from: posSelectorImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty posSelectorImageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POSView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.countryLabelTextView = KotterKnifeKt.bindView(this, C9869R.id.country_label);
        this.countryTextView = KotterKnifeKt.bindView(this, C9869R.id.country);
        this.flagIconView = KotterKnifeKt.bindView(this, C9869R.id.flagView);
        this.posSelectorImageView = KotterKnifeKt.bindView(this, C9869R.id.pos_selector_image_view);
        View.inflate(getContext(), C9869R.layout.account_settings_country, this);
        bindViewAttributes();
    }

    private final void bindViewAttributes() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C9869R.styleable.POSView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setTextStyles(typedArrayObtainStyledAttributes.getResourceId(C9869R.styleable.POSView_textLabelStyle, C9869R.style.AccountDashboardLabel), typedArrayObtainStyledAttributes.getResourceId(C9869R.styleable.POSView_textValueStyle, C9869R.style.AccountDashboardValue));
        typedArrayObtainStyledAttributes.recycle();
    }

    private final TextView getCountryLabelTextView() {
        return (TextView) this.countryLabelTextView.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getCountryTextView() {
        return (TextView) this.countryTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final ImageView getFlagIconView() {
        return (ImageView) this.flagIconView.getValue(this, $$delegatedProperties[2]);
    }

    private final ImageView getPosSelectorImageView() {
        return (ImageView) this.posSelectorImageView.getValue(this, $$delegatedProperties[3]);
    }

    private final void setTextStyles(int textLabelStyle, int textValueStyle) {
        getCountryLabelTextView().setTextAppearance(textLabelStyle);
        getCountryTextView().setTextAppearance(textValueStyle);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final void setPOSData(@NotNull POSViewModel posViewModel) {
        Intrinsics.checkNotNullParameter(posViewModel, "posViewModel");
        getCountryTextView().setText(posViewModel.getCountryText());
        getFlagIconView().setImageResource(posViewModel.getFlagIconView());
        setContentDescription(posViewModel.getContentDescription());
        getPosSelectorImageView().setVisibility(posViewModel.getPOSSelectorVisibility());
    }
}
