package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSMessagingCard.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0002J&\u0010J\u001a\u00020G2\b\u0010K\u001a\u0004\u0018\u00010:2\b\u0010L\u001a\u0004\u0018\u00010:2\b\u0010M\u001a\u0004\u0018\u00010:H\u0002J\b\u0010N\u001a\u00020GH\u0002J\u0006\u0010O\u001a\u00020GJ\u0006\u0010P\u001a\u00020GJ\u0006\u0010Q\u001a\u00020GJ\u0010\u0010R\u001a\u00020G2\b\u0010S\u001a\u0004\u0018\u00010TJ\u0010\u0010U\u001a\u00020G2\b\u0010S\u001a\u0004\u0018\u00010TR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001d\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b \u0010\u001aR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u000e\u001a\u0004\b(\u0010%R(\u0010,\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00101\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R(\u00104\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R(\u00107\u001a\u0004\u0018\u00010+2\b\u0010*\u001a\u0004\u0018\u00010+8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R(\u0010;\u001a\u0004\u0018\u00010:2\b\u0010*\u001a\u0004\u0018\u00010:8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010@\u001a\u0004\u0018\u00010:2\b\u0010*\u001a\u0004\u0018\u00010:8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010=\"\u0004\bB\u0010?R(\u0010C\u001a\u0004\u0018\u00010:2\b\u0010*\u001a\u0004\u0018\u00010:8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?¨\u0006V"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSMessagingCard;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "parentLayout", "getParentLayout", "()Landroid/widget/LinearLayout;", "parentLayout$delegate", "Lkotlin/properties/ReadOnlyProperty;", "headingTextView", "Lcom/eg/android/ui/components/TextView;", "getHeadingTextView", "()Lcom/eg/android/ui/components/TextView;", "headingTextView$delegate", "bodyTextView", "getBodyTextView", "bodyTextView$delegate", "leftIcon", "Landroid/widget/ImageView;", "getLeftIcon", "()Landroid/widget/ImageView;", "leftIcon$delegate", "leftMark", "getLeftMark", "leftMark$delegate", "leftIconWithBackground", "getLeftIconWithBackground", "leftIconWithBackground$delegate", "bottomLinkTextView", "Lcom/expedia/android/design/component/UDSLink;", "getBottomLinkTextView", "()Lcom/expedia/android/design/component/UDSLink;", "bottomLinkTextView$delegate", "bottomLinkTextViewSecondary", "getBottomLinkTextViewSecondary", "bottomLinkTextViewSecondary$delegate", "value", "", "heading", "getHeading", "()Ljava/lang/CharSequence;", "setHeading", "(Ljava/lang/CharSequence;)V", "body", "getBody", "setBody", "bottomLink", "getBottomLink", "setBottomLink", "bottomLinkSecondary", "getBottomLinkSecondary", "setBottomLinkSecondary", "Landroid/graphics/drawable/Drawable;", "leftIconImage", "getLeftIconImage", "()Landroid/graphics/drawable/Drawable;", "setLeftIconImage", "(Landroid/graphics/drawable/Drawable;)V", "leftMarkImage", "getLeftMarkImage", "setLeftMarkImage", "leftIconImageWithBackground", "getLeftIconImageWithBackground", "setLeftIconImageWithBackground", "bindViewAttributes", "", "typedArray", "Landroid/content/res/TypedArray;", "checkNumberOfIcons", "leftDrawable", "leftDrawableWithBackground", "leftMarkDrawable", "setBorder", "highlightCard", "primaryColorBackground", "secondaryCardBackground", "setBottomLinkClickListener", "clickListener", "Landroid/view/View$OnClickListener;", "setBottomLinkSecondaryClickListener", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSMessagingCard extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "parentLayout", "getParentLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "headingTextView", "getHeadingTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "bodyTextView", "getBodyTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "leftIcon", "getLeftIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "leftMark", "getLeftMark()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "leftIconWithBackground", "getLeftIconWithBackground()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "bottomLinkTextView", "getBottomLinkTextView()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCard.class, "bottomLinkTextViewSecondary", "getBottomLinkTextViewSecondary()Lcom/expedia/android/design/component/UDSLink;", 0))};
    private final AttributeSet attrs;

    /* renamed from: bodyTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bodyTextView;

    /* renamed from: bottomLinkTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bottomLinkTextView;

    /* renamed from: bottomLinkTextViewSecondary$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bottomLinkTextViewSecondary;

    /* renamed from: headingTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty headingTextView;

    /* renamed from: leftIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftIcon;

    /* renamed from: leftIconWithBackground$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftIconWithBackground;

    /* renamed from: leftMark$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftMark;

    /* renamed from: parentLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty parentLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSMessagingCard(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.parentLayout = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_layout);
        this.headingTextView = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_header);
        this.bodyTextView = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_body);
        this.leftIcon = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_icon);
        this.leftMark = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_mark);
        this.leftIconWithBackground = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_icon_with_background);
        this.bottomLinkTextView = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_primary_button);
        this.bottomLinkTextViewSecondary = KotterKnifeKt.bindView(this, C9671R.id.messaging_card_secondary_button);
        View.inflate(getContext(), C9671R.layout.uds_messaging_card, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C9671R.styleable.UDSMessagingCard, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        bindViewAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void bindViewAttributes(TypedArray typedArray) {
        String string = typedArray.getString(C9671R.styleable.UDSMessagingCard_messagingHeading);
        String string2 = typedArray.getString(C9671R.styleable.UDSMessagingCard_messagingBody);
        Drawable drawable = typedArray.getDrawable(C9671R.styleable.UDSMessagingCard_messagingLeftIcon);
        Drawable drawable2 = typedArray.getDrawable(C9671R.styleable.UDSMessagingCard_messagingLeftMark);
        Drawable drawable3 = typedArray.getDrawable(C9671R.styleable.UDSMessagingCard_messagingLeftIconWithBackground);
        String string3 = typedArray.getString(C9671R.styleable.UDSMessagingCard_messagingBottomLink);
        String string4 = typedArray.getString(C9671R.styleable.UDSMessagingCard_messagingBottomLinkSecondary);
        TextViewExtensionsKt.setTextAndVisibility(getHeadingTextView(), string);
        TextViewExtensionsKt.setTextAndVisibility(getBodyTextView(), string2);
        checkNumberOfIcons(drawable, drawable3, drawable2);
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getLeftIcon(), drawable);
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getLeftIconWithBackground(), drawable3);
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getLeftMark(), drawable2);
        setBottomLink(string3);
        setBottomLinkSecondary(string4);
        if (typedArray.getBoolean(C9671R.styleable.UDSMessagingCard_messagingBorder, false)) {
            setBorder();
        }
    }

    private final void checkNumberOfIcons(Drawable leftDrawable, Drawable leftDrawableWithBackground, Drawable leftMarkDrawable) {
        if ((leftDrawable == null ? 0 : 1) + (leftDrawableWithBackground == null ? 0 : 1) + (leftMarkDrawable != null ? 1 : 0) > 1) {
            throw new IllegalStateException("Messaging card can at most have one icon or a mark");
        }
    }

    private final TextView getBodyTextView() {
        return (TextView) this.bodyTextView.getValue(this, $$delegatedProperties[2]);
    }

    private final UDSLink getBottomLinkTextView() {
        return (UDSLink) this.bottomLinkTextView.getValue(this, $$delegatedProperties[6]);
    }

    private final UDSLink getBottomLinkTextViewSecondary() {
        return (UDSLink) this.bottomLinkTextViewSecondary.getValue(this, $$delegatedProperties[7]);
    }

    private final TextView getHeadingTextView() {
        return (TextView) this.headingTextView.getValue(this, $$delegatedProperties[1]);
    }

    private final LinearLayout getParentLayout() {
        return (LinearLayout) this.parentLayout.getValue(this, $$delegatedProperties[0]);
    }

    private final void setBorder() {
        getParentLayout().setBackground(C0149a.getDrawable(getContext(), C9671R.drawable.card_view_border_white_background));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBottomLinkClickListener$lambda$0(UDSMessagingCard uDSMessagingCard, View.OnClickListener onClickListener, View view) {
        if (!uDSMessagingCard.isEnabled() || onClickListener == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBottomLinkSecondaryClickListener$lambda$1(UDSMessagingCard uDSMessagingCard, View.OnClickListener onClickListener, View view) {
        if (!uDSMessagingCard.isEnabled() || onClickListener == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final CharSequence getBody() {
        return getBodyTextView().getText();
    }

    public final CharSequence getBottomLink() {
        return getBottomLinkTextView().getText();
    }

    public final CharSequence getBottomLinkSecondary() {
        return getBottomLinkTextViewSecondary().getText();
    }

    public final CharSequence getHeading() {
        return getHeadingTextView().getText();
    }

    @NotNull
    public final ImageView getLeftIcon() {
        return (ImageView) this.leftIcon.getValue(this, $$delegatedProperties[3]);
    }

    public final Drawable getLeftIconImage() {
        return getLeftIcon().getDrawable();
    }

    public final Drawable getLeftIconImageWithBackground() {
        return getLeftIconWithBackground().getDrawable();
    }

    @NotNull
    public final ImageView getLeftIconWithBackground() {
        return (ImageView) this.leftIconWithBackground.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final ImageView getLeftMark() {
        return (ImageView) this.leftMark.getValue(this, $$delegatedProperties[4]);
    }

    public final Drawable getLeftMarkImage() {
        return getLeftMark().getDrawable();
    }

    public final void highlightCard() {
        getParentLayout().setBackground(C0149a.getDrawable(getContext(), C9671R.drawable.card_view_border_highlighted_background));
    }

    public final void primaryColorBackground() {
        getParentLayout().setBackground(C0149a.getDrawable(getContext(), C9671R.drawable.card_view_primary_background));
    }

    public final void secondaryCardBackground() {
        getParentLayout().setBackground(C0149a.getDrawable(getContext(), C9671R.drawable.card_view_secondary_background));
    }

    public final void setBody(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getBodyTextView(), charSequence);
    }

    public final void setBottomLink(CharSequence charSequence) {
        getBottomLinkTextView().setTextAndVisibility(charSequence);
    }

    public final void setBottomLinkClickListener(final View.OnClickListener clickListener) {
        getBottomLinkTextView().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSMessagingCard.setBottomLinkClickListener$lambda$0(this.f46716d, clickListener, view);
            }
        });
    }

    public final void setBottomLinkSecondary(CharSequence charSequence) {
        getBottomLinkTextViewSecondary().setTextAndVisibility(charSequence);
    }

    public final void setBottomLinkSecondaryClickListener(final View.OnClickListener clickListener) {
        getBottomLinkTextViewSecondary().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSMessagingCard.setBottomLinkSecondaryClickListener$lambda$1(this.f46714d, clickListener, view);
            }
        });
    }

    public final void setHeading(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getHeadingTextView(), charSequence);
    }

    public final void setLeftIconImage(Drawable drawable) {
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getLeftIcon(), drawable);
        getLeftMark().setVisibility(8);
        getLeftIconWithBackground().setVisibility(8);
    }

    public final void setLeftIconImageWithBackground(Drawable drawable) {
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getLeftIconWithBackground(), drawable);
        getLeftIcon().setVisibility(8);
        getLeftMark().setVisibility(8);
    }

    public final void setLeftMarkImage(Drawable drawable) {
        ImageViewExtensionsKt.setImageDrawableAndVisibility(getLeftMark(), drawable);
        getLeftIcon().setVisibility(8);
        getLeftIconWithBackground().setVisibility(8);
    }
}
