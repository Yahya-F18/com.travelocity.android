package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.data.UDSLinkAttrs;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.TextView;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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

/* compiled from: UDSLink.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010$\u001a\u00020\u000bH\u0017J\b\u0010%\u001a\u00020\u0012H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020\u0012H\u0002J\"\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00172\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020,H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b\"\u0010\u0019¨\u00064"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSLink;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", C20314k.a.f69536h, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttributes", "()Landroid/util/AttributeSet;", "value", "", TextNodeElement.JSON_PROPERTY_TEXT, "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "setTextAndVisibility", "", "styleLinkByAttributes", "attrs", "Lcom/expedia/bookings/data/UDSLinkAttrs;", "leftIcon", "Landroid/widget/ImageView;", "getLeftIcon", "()Landroid/widget/ImageView;", "leftIcon$delegate", "Lkotlin/properties/ReadOnlyProperty;", "linkText", "Lcom/eg/android/ui/components/TextView;", "getLinkText", "()Lcom/eg/android/ui/components/TextView;", "linkText$delegate", "rightIcon", "getRightIcon", "rightIcon$delegate", "getContentDescription", "bindAttributes", "bindIconAttributes", "styledAttributes", "Landroid/content/res/TypedArray;", "bindTextAttributes", "setInlineStyle", "linkMask", "", "nonLinkTextColor", "setTextColorAndRemoveLinkMask", "updateIconImageView", "imageView", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "drawableSize", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSLink extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSLink.class, "leftIcon", "getLeftIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSLink.class, "linkText", "getLinkText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSLink.class, "rightIcon", "getRightIcon()Landroid/widget/ImageView;", 0))};
    private final AttributeSet attributes;

    /* renamed from: leftIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftIcon;

    /* renamed from: linkText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty linkText;

    /* renamed from: rightIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSLink(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attributes = attributeSet;
        this.leftIcon = KotterKnifeKt.bindView(this, C9671R.id.uds_link_left_icon);
        this.linkText = KotterKnifeKt.bindView(this, C9671R.id.uds_link_text);
        this.rightIcon = KotterKnifeKt.bindView(this, C9671R.id.uds_link_right_icon);
        View.inflate(context, C9671R.layout.uds_link, this);
        bindAttributes();
    }

    private final void bindAttributes() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attributes, C9671R.styleable.UDSLink);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        bindIconAttributes(typedArrayObtainStyledAttributes);
        bindTextAttributes(typedArrayObtainStyledAttributes);
    }

    private final void bindIconAttributes(TypedArray styledAttributes) {
        int dimensionPixelSize = styledAttributes.getDimensionPixelSize(C9671R.styleable.UDSLink_iconSize, getResources().getDimensionPixelSize(C18515R.dimen.link__type_300__icon__sizing));
        Drawable drawable = styledAttributes.getDrawable(C9671R.styleable.UDSLink_rightIcon);
        Drawable drawable2 = styledAttributes.getDrawable(C9671R.styleable.UDSLink_leftIcon);
        if (drawable2 != null && drawable != null) {
            throw new IllegalStateException("Link cannot have both left and right icons");
        }
        updateIconImageView(getRightIcon(), drawable, dimensionPixelSize);
        updateIconImageView(getLeftIcon(), drawable2, dimensionPixelSize);
    }

    private final void bindTextAttributes(TypedArray styledAttributes) {
        float dimension = styledAttributes.getDimension(C8877R.styleable.UDSLink_android_textSize, getResources().getDimension(C18515R.dimen.link__type_300__font_size));
        CharSequence text = styledAttributes.getText(C9671R.styleable.UDSLink_text);
        boolean z14 = styledAttributes.getBoolean(C9671R.styleable.UDSLink_linkIsInline, false);
        int integer = styledAttributes.getInteger(C8877R.styleable.UDSLink_android_gravity, 8388611);
        int integer2 = styledAttributes.getInteger(C8877R.styleable.UDSLink_android_autoLink, 15);
        int color = styledAttributes.getColor(C9671R.styleable.UDSLink_nonLinkTextColor, getContext().getColor(C18515R.color.text__secondary__text_color));
        getLinkText().setText(text);
        getLinkText().setGravity(integer);
        getLinkText().setTextSize(0, dimension);
        if (z14) {
            setInlineStyle(integer2, color);
        } else {
            setTextColorAndRemoveLinkMask();
        }
    }

    private final ImageView getLeftIcon() {
        return (ImageView) this.leftIcon.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getLinkText() {
        return (TextView) this.linkText.getValue(this, $$delegatedProperties[1]);
    }

    private final ImageView getRightIcon() {
        return (ImageView) this.rightIcon.getValue(this, $$delegatedProperties[2]);
    }

    private final void setInlineStyle(int linkMask, int nonLinkTextColor) {
        getRightIcon().setVisibility(8);
        getLeftIcon().setVisibility(8);
        getLinkText().setAutoLinkMask(linkMask);
        getLinkText().setTextColor(nonLinkTextColor);
    }

    private final void setTextColorAndRemoveLinkMask() {
        getLinkText().setAutoLinkMask(0);
        getLinkText().setTextColor(C0149a.getColor(getContext(), C18515R.color.link__default__text_color));
    }

    private final void updateIconImageView(ImageView imageView, Drawable drawable, int drawableSize) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = drawableSize;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = drawableSize;
        }
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
            imageView.requestLayout();
        }
    }

    public final AttributeSet getAttributes() {
        return this.attributes;
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        C37921a c37921aM113651c = C37921a.m113651c(getContext(), C9671R.string.accessibility_cont_desc_role_button_TEMPLATE);
        CharSequence contentDescription = super.getContentDescription();
        if (contentDescription == null && (contentDescription = getLinkText().getText()) == null) {
            contentDescription = "";
        }
        CharSequence charSequenceM113657b = c37921aM113651c.m113662l("button_label", contentDescription).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    public final CharSequence getText() {
        return getLinkText().getText();
    }

    public final void setText(CharSequence charSequence) {
        getLinkText().setText(charSequence);
    }

    public final void setTextAndVisibility(CharSequence text) {
        setText(text);
        ViewExtensionsKt.setVisibility(this, !(text == null || StringsKt.m130339n0(text)));
    }

    public final void styleLinkByAttributes(@NotNull UDSLinkAttrs attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setTextAndVisibility(attrs.getText());
        Integer leftIcon = attrs.getLeftIcon();
        if (leftIcon != null) {
            updateIconImageView(getLeftIcon(), getContext().getDrawable(leftIcon.intValue()), getResources().getDimensionPixelSize(attrs.getIconSize()));
        }
        Integer rightIcon = attrs.getRightIcon();
        if (rightIcon != null) {
            updateIconImageView(getRightIcon(), getContext().getDrawable(rightIcon.intValue()), getResources().getDimensionPixelSize(attrs.getIconSize()));
        }
        Integer paddingTop = attrs.getPaddingTop();
        if (paddingTop != null) {
            setPadding(0, getResources().getDimensionPixelSize(paddingTop.intValue()), 0, 0);
        }
        getLinkText().setTextSize(0, getResources().getDimensionPixelSize(attrs.getTextSize()));
    }
}
