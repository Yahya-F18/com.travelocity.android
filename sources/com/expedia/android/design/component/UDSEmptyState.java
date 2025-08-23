package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSEmptyState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\b\b\u0001\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010*\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010,J\u0006\u0010-\u001a\u00020\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0016\u0010\u0013R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006."}, m122960d2 = {"Lcom/expedia/android/design/component/UDSEmptyState;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "iconImageView", "Landroid/widget/ImageView;", "getIconImageView", "()Landroid/widget/ImageView;", "iconImageView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "headingTextView", "Landroid/widget/TextView;", "getHeadingTextView", "()Landroid/widget/TextView;", "headingTextView$delegate", "bodyTextView", "getBodyTextView", "bodyTextView$delegate", "button", "Lcom/expedia/android/design/component/UDSButton;", "value", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "getButtonText", "()Ljava/lang/CharSequence;", "setButtonText", "(Ljava/lang/CharSequence;)V", "bindViewAttributes", "", "setIconImageResource", "resId", "", "setBodyText", "bodyText", "setHeading", "heading", "setOnclickListenerForButton", "clickListener", "Landroid/view/View$OnClickListener;", "performClickOnButton", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSEmptyState extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSEmptyState.class, "iconImageView", "getIconImageView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSEmptyState.class, "headingTextView", "getHeadingTextView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSEmptyState.class, "bodyTextView", "getBodyTextView()Landroid/widget/TextView;", 0))};

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: bodyTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bodyTextView;
    private UDSButton button;

    /* renamed from: headingTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headingTextView;

    /* renamed from: iconImageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty iconImageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSEmptyState(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.iconImageView = KotterKnifeKt.bindView(this, C9671R.id.empty_state_icon);
        this.headingTextView = KotterKnifeKt.bindView(this, C9671R.id.empty_state_heading);
        this.bodyTextView = KotterKnifeKt.bindView(this, C9671R.id.empty_state_body);
        View.inflate(context, C9671R.layout.uds_empty_state, this);
        bindViewAttributes();
    }

    private final void bindViewAttributes() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C9671R.styleable.UDSEmptyState);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i14 = typedArrayObtainStyledAttributes.getInt(C9671R.styleable.UDSEmptyState_buttonLayoutType, 0);
        ViewStub viewStub = (ViewStub) findViewById(C9671R.id.button_stub);
        viewStub.setLayoutResource(i14 == 0 ? C9671R.layout.uds_button_primary_small : C9671R.layout.uds_button_tertiary);
        View viewInflate = viewStub.inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSButton");
        this.button = (UDSButton) viewInflate;
        CharSequence text = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSEmptyState_buttonText);
        if (text != null) {
            setButtonText(text);
        }
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSEmptyState_headingText);
        if (text2 != null) {
            TextViewExtensionsKt.setTextAndVisibility(getHeadingTextView(), text2);
        }
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSEmptyState_icon);
        int color = typedArrayObtainStyledAttributes.getColor(C9671R.styleable.UDSEmptyState_iconTintColor, 0);
        if (drawable != null) {
            getIconImageView().setVisibility(0);
            getIconImageView().setImageDrawable(drawable);
            if (color != 0) {
                drawable.setTint(color);
            }
        }
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSEmptyState_bodyText);
        if (text3 != null) {
            TextViewExtensionsKt.setTextAndVisibility(getBodyTextView(), text3);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final TextView getBodyTextView() {
        return (TextView) this.bodyTextView.getValue(this, $$delegatedProperties[2]);
    }

    private final TextView getHeadingTextView() {
        return (TextView) this.headingTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final ImageView getIconImageView() {
        return (ImageView) this.iconImageView.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnclickListenerForButton$lambda$4(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final CharSequence getButtonText() {
        UDSButton uDSButton = this.button;
        if (uDSButton == null) {
            Intrinsics.m123828w("button");
            uDSButton = null;
        }
        return uDSButton.getText();
    }

    public final void performClickOnButton() {
        UDSButton uDSButton = this.button;
        if (uDSButton == null) {
            Intrinsics.m123828w("button");
            uDSButton = null;
        }
        uDSButton.performClick();
    }

    public final void setBodyText(CharSequence bodyText) {
        TextViewExtensionsKt.setTextAndVisibility(getBodyTextView(), bodyText);
    }

    public final void setButtonText(CharSequence charSequence) {
        UDSButton uDSButton = this.button;
        if (uDSButton == null) {
            Intrinsics.m123828w("button");
            uDSButton = null;
        }
        uDSButton.setTextAndVisibility(charSequence);
    }

    public final void setHeading(CharSequence heading) {
        TextViewExtensionsKt.setTextAndVisibility(getHeadingTextView(), heading);
    }

    public final void setIconImageResource(int resId) {
        getIconImageView().setVisibility(0);
        getIconImageView().setImageResource(resId);
    }

    public final void setOnclickListenerForButton(final View.OnClickListener clickListener) {
        UDSButton uDSButton = this.button;
        if (uDSButton == null) {
            Intrinsics.m123828w("button");
            uDSButton = null;
        }
        uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSEmptyState.setOnclickListenerForButton$lambda$4(clickListener, view);
            }
        });
    }
}
