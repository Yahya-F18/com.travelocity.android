package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.ResourcesExtensionsKt;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSButton.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020\u000bH\u0017J\u0010\u00107\u001a\u0002032\b\b\u0001\u0010\f\u001a\u00020\u0017J\u0010\u00108\u001a\u0002032\b\u00109\u001a\u0004\u0018\u00010:J\b\u0010;\u001a\u0004\u0018\u00010:J\u0017\u0010<\u001a\u0002032\n\b\u0001\u0010=\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010>J\u0010\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020\u0017H\u0007J\u0010\u0010A\u001a\u0002032\u0006\u0010B\u001a\u00020\u0017H\u0007J\u000e\u0010C\u001a\u0002032\u0006\u0010D\u001a\u000205J\b\u0010E\u001a\u000203H\u0002J\u0010\u0010F\u001a\u0002032\b\u0010G\u001a\u0004\u0018\u00010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R$\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b$\u0010 R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b(\u0010)R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b-\u0010.R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "value", "", TextNodeElement.JSON_PROPERTY_TEXT, "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "subText", "getSubText", "setSubText", "badgeText", "getBadgeText", "setBadgeText", "", "labelColor", "getLabelColor", "()I", "setLabelColor", "(I)V", PillElement.JSON_PROPERTY_LABEL, "Lcom/eg/android/ui/components/TextView;", "getLabel", "()Lcom/eg/android/ui/components/TextView;", "label$delegate", "Lkotlin/properties/ReadOnlyProperty;", "subTextLabel", "getSubTextLabel", "subTextLabel$delegate", "badgeTextLabel", "Lcom/eg/android/ui/components/UDSBadge;", "getBadgeTextLabel", "()Lcom/eg/android/ui/components/UDSBadge;", "badgeTextLabel$delegate", IconElement.JSON_PROPERTY_ICON, "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "icon$delegate", "disabledOpacity", "", "setEnabled", "", "enabled", "", "getContentDescription", "setTextFromStringResource", "setIconDrawable", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "setIconResId", "resId", "(Ljava/lang/Integer;)V", "setIconRightMargin", SpacingElement.JSON_PROPERTY_MARGIN, "setIconSize", "size", "showIconDrawable", "visibility", "bindViewAttributes", "setTextAndVisibility", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSButton extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSButton.class, PillElement.JSON_PROPERTY_LABEL, "getLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButton.class, "subTextLabel", "getSubTextLabel()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButton.class, "badgeTextLabel", "getBadgeTextLabel()Lcom/eg/android/ui/components/UDSBadge;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSButton.class, IconElement.JSON_PROPERTY_ICON, "getIcon()Landroid/widget/ImageView;", 0))};

    @NotNull
    private final AttributeSet attrs;

    /* renamed from: badgeTextLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty badgeTextLabel;
    private final float disabledOpacity;

    /* renamed from: icon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty icon;

    /* renamed from: label$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty label;

    /* renamed from: subTextLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subTextLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSButton(@NotNull Context context, @NotNull AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.attrs = attrs;
        this.label = KotterKnifeKt.bindView(this, C9671R.id.uds_button_label);
        this.subTextLabel = KotterKnifeKt.bindView(this, C9671R.id.uds_button_label_subtext);
        this.badgeTextLabel = KotterKnifeKt.bindView(this, C9671R.id.uds_button_label_badge_text);
        this.icon = KotterKnifeKt.bindView(this, C9671R.id.uds_button_icon);
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.disabledOpacity = ResourcesExtensionsKt.getFloatResource(resources, C18515R.fraction.button__disabled__opacity);
        View.inflate(getContext(), C9671R.layout.uds_button, this);
        bindViewAttributes();
    }

    private final void bindViewAttributes() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C9671R.styleable.UDSButton);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C9671R.styleable.UDSButton_textColor);
        CharSequence text = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSButton_text);
        if (text != null) {
            setText(text);
        }
        getLabel().setTextColor(colorStateList);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSButton_subText);
        if (text2 != null) {
            setSubText(text2);
        }
        ViewExtensionsKt.setVisibility(getSubTextLabel(), !(getSubText().length() == 0));
        getSubTextLabel().setTextColor(colorStateList);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(C9671R.styleable.UDSButton_badgeText);
        if (text3 != null) {
            setBadgeText(text3);
        }
        ViewExtensionsKt.setVisibility(getBadgeTextLabel(), !(getBadgeText().length() == 0));
        getIcon().setImageTintList(colorStateList);
        setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(C9671R.styleable.UDSButton_drawable));
        setIconRightMargin(typedArrayObtainStyledAttributes.getDimensionPixelSize(C9671R.styleable.UDSButton_iconMargin, 0));
        setIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(C9671R.styleable.UDSButton_iconSize, getResources().getDimensionPixelSize(C18515R.dimen.button__icon__sizing)));
        getIcon().requestLayout();
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSButton_enabled, true));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C9671R.styleable.UDSButton_badgeStyle, C9671R.style.UDSBadge);
        if (resourceId != C9671R.style.UDSBadge) {
            getBadgeTextLabel().updateStyle(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final UDSBadge getBadgeTextLabel() {
        return (UDSBadge) this.badgeTextLabel.getValue(this, $$delegatedProperties[2]);
    }

    private final ImageView getIcon() {
        return (ImageView) this.icon.getValue(this, $$delegatedProperties[3]);
    }

    private final TextView getLabel() {
        return (TextView) this.label.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getSubTextLabel() {
        return (TextView) this.subTextLabel.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @NotNull
    public final CharSequence getBadgeText() {
        return getBadgeTextLabel().getText();
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        C37921a c37921aM113651c = C37921a.m113651c(getContext(), C9671R.string.accessibility_cont_desc_role_button_TEMPLATE);
        CharSequence contentDescription = super.getContentDescription();
        if (contentDescription == null && (contentDescription = getLabel().getText()) == null) {
            contentDescription = "";
        }
        CharSequence charSequenceM113657b = c37921aM113651c.m113662l("button_label", contentDescription).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    public final Drawable getIconDrawable() {
        return getIcon().getDrawable();
    }

    public final int getLabelColor() {
        return getLabel().getCurrentTextColor();
    }

    @NotNull
    public final CharSequence getSubText() {
        CharSequence text = getSubTextLabel().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    public final CharSequence getText() {
        return getLabel().getText();
    }

    public final void setBadgeText(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getBadgeTextLabel().setText(value);
        ViewExtensionsKt.setVisibility(getBadgeTextLabel(), value.length() > 0);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setAlpha(enabled ? 1.0f : this.disabledOpacity);
    }

    public final void setIconDrawable(Drawable drawable) {
        getIcon().setImageDrawable(drawable);
        ViewExtensionsKt.setVisibility(getIcon(), drawable != null);
    }

    public final void setIconResId(Integer resId) {
        ImageViewExtensionsKt.setImageResourceAndVisibility(getIcon(), resId);
    }

    public final void setIconRightMargin(int margin) {
        ViewGroup.LayoutParams layoutParams = getIcon().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = margin;
        getIcon().setLayoutParams(layoutParams);
    }

    public final void setIconSize(int size) {
        getIcon().getLayoutParams().height = size;
        getIcon().getLayoutParams().width = size;
    }

    public final void setLabelColor(int i14) {
        getLabel().setTextColor(C0149a.getColor(getContext(), i14));
    }

    public final void setSubText(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getSubTextLabel().setText(value);
        ViewExtensionsKt.setVisibility(getSubTextLabel(), value.length() > 0);
    }

    public final void setText(CharSequence charSequence) {
        TextViewExtensionsKt.setTextAndVisibility(getLabel(), charSequence);
    }

    public final void setTextAndVisibility(CharSequence buttonText) {
        setText(buttonText);
        setVisibility(buttonText == null || StringsKt.m130339n0(buttonText) ? 8 : 0);
    }

    public final void setTextFromStringResource(int text) {
        getLabel().setText(text);
    }

    public final void showIconDrawable(boolean visibility) {
        ViewExtensionsKt.setVisibility(getIcon(), visibility);
    }
}
