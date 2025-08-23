package com.expedia.android.design.component;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ImageViewExtensionsKt;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.data.UDSPillAttrs;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSPill.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u001dJ\u0017\u00100\u001a\u00020-2\n\b\u0001\u00101\u001a\u0004\u0018\u000102¢\u0006\u0002\u00103J\u000e\u00104\u001a\u00020-2\u0006\u00105\u001a\u000206J\b\u00107\u001a\u00020%H\u0016J\u0006\u00108\u001a\u00020-J\u0006\u00109\u001a\u00020-J\u0006\u0010:\u001a\u00020-J\b\u0010;\u001a\u00020\u001fH\u0017J\b\u0010<\u001a\u00020-H\u0002J\u0010\u0010=\u001a\u00020-2\u0006\u0010>\u001a\u00020?H\u0002J\u001c\u0010@\u001a\u00020-2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\u001c\u0010E\u001a\u00020-2\b\u0010F\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001a\u0010\u0017R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010*\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)¨\u0006G"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSPill;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getAttrs", "()Landroid/util/AttributeSet;", "pillContainer", "getPillContainer", "()Landroid/widget/LinearLayout;", "pillContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "pillText", "Landroid/widget/TextView;", "getPillText", "()Landroid/widget/TextView;", "pillText$delegate", "leftIcon", "Landroid/widget/ImageView;", "getLeftIcon", "()Landroid/widget/ImageView;", "leftIcon$delegate", "rightIcon", "getRightIcon", "rightIcon$delegate", "pillToggleListener", "Lcom/expedia/android/design/component/UDSPillToggleListener;", "value", "", TextNodeElement.JSON_PROPERTY_TEXT, "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "", "isPillSelected", "()Z", "setPillSelected", "(Z)V", "isPillActivated", "setPillActivated", "toggle", "", "setOnClickListener", "clickListener", "setLeftIconResId", "resId", "", "(Ljava/lang/Integer;)V", "bindPillAttributes", C20314k.a.f69536h, "Lcom/expedia/bookings/data/UDSPillAttrs;", "hasOnClickListeners", "setDefaultStyle", "setSelectedStyle", "setActiveStyle", "getContentDescription", "bindViewAttributes", "bindTextAndIconAttributes", "typedArray", "Landroid/content/res/TypedArray;", "setRightIconDrawable", "rightDrawable", "Landroid/graphics/drawable/Drawable;", "textAndIconColor", "Landroid/content/res/ColorStateList;", "setLeftIconDrawable", "leftDrawable", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSPill extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSPill.class, "pillContainer", "getPillContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSPill.class, "pillText", "getPillText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSPill.class, "leftIcon", "getLeftIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSPill.class, "rightIcon", "getRightIcon()Landroid/widget/ImageView;", 0))};
    private final AttributeSet attrs;

    /* renamed from: leftIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftIcon;

    /* renamed from: pillContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pillContainer;

    /* renamed from: pillText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pillText;
    private UDSPillToggleListener pillToggleListener;

    /* renamed from: rightIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSPill(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.pillContainer = KotterKnifeKt.bindView(this, C9671R.id.pill_container);
        this.pillText = KotterKnifeKt.bindView(this, C9671R.id.uds_pill_text);
        this.leftIcon = KotterKnifeKt.bindView(this, C9671R.id.uds_pill_left_icon);
        this.rightIcon = KotterKnifeKt.bindView(this, C9671R.id.uds_pill_right_icon);
        View.inflate(context, C9671R.layout.uds_pill, this);
        bindViewAttributes();
        setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSPill._init_$lambda$0(this.f46720d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(UDSPill uDSPill, View view) {
        uDSPill.toggle();
        UDSPillToggleListener uDSPillToggleListener = uDSPill.pillToggleListener;
        if (uDSPillToggleListener != null) {
            uDSPillToggleListener.performClick();
        }
    }

    private final void bindTextAndIconAttributes(TypedArray typedArray) {
        CharSequence text = typedArray.getText(C9671R.styleable.UDSPill_text);
        if (text == null) {
            text = "";
        }
        ColorStateList colorStateList = typedArray.getColorStateList(C9671R.styleable.UDSPill_textColor);
        getPillText().setText(text);
        if (colorStateList != null) {
            getPillText().setTextColor(colorStateList);
        }
        Drawable drawable = typedArray.getDrawable(C9671R.styleable.UDSPill_drawable);
        Drawable drawable2 = typedArray.getDrawable(C9671R.styleable.UDSPill_rightDrawable);
        setLeftIconDrawable(drawable, colorStateList);
        setRightIconDrawable(drawable2, colorStateList);
    }

    private final void bindViewAttributes() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C9671R.styleable.UDSPill);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setPillSelected(typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSPill_selected, false));
        setPillActivated(typedArrayObtainStyledAttributes.getBoolean(C9671R.styleable.UDSPill_active, false));
        bindTextAndIconAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final ImageView getLeftIcon() {
        return (ImageView) this.leftIcon.getValue(this, $$delegatedProperties[2]);
    }

    private final LinearLayout getPillContainer() {
        return (LinearLayout) this.pillContainer.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getPillText() {
        return (TextView) this.pillText.getValue(this, $$delegatedProperties[1]);
    }

    private final ImageView getRightIcon() {
        return (ImageView) this.rightIcon.getValue(this, $$delegatedProperties[3]);
    }

    private final void setLeftIconDrawable(Drawable leftDrawable, ColorStateList textAndIconColor) {
        if (leftDrawable != null) {
            getLeftIcon().setImageTintList(textAndIconColor);
            getLeftIcon().setImageDrawable(leftDrawable);
            ViewExtensionsKt.setVisibility(getLeftIcon(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setOnClickListener$lambda$1(UDSPill uDSPill) {
        uDSPill.toggle();
        return Unit.f159932a;
    }

    private final void setRightIconDrawable(Drawable rightDrawable, ColorStateList textAndIconColor) {
        if (rightDrawable != null) {
            getRightIcon().setImageTintList(textAndIconColor);
            getRightIcon().setImageDrawable(rightDrawable);
            ViewExtensionsKt.setVisibility(getRightIcon(), true);
        }
    }

    public final void bindPillAttributes(@NotNull UDSPillAttrs attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        setPillSelected(attributes.isSelected());
        setPillActivated(attributes.isActivated());
        UDSPillToggleListener toggleListener = attributes.getToggleListener();
        if (toggleListener != null) {
            setOnClickListener(toggleListener);
        }
        Integer leftIcon = attributes.getLeftIcon();
        if (leftIcon != null) {
            ImageViewExtensionsKt.setImageResourceAndVisibility(getLeftIcon(), Integer.valueOf(leftIcon.intValue()));
        }
        Integer rightIcon = attributes.getRightIcon();
        if (rightIcon != null) {
            ImageViewExtensionsKt.setImageResourceAndVisibility(getRightIcon(), Integer.valueOf(rightIcon.intValue()));
        }
        setText(attributes.getText());
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        CharSequence charSequenceM113657b = C37921a.m113651c(getContext(), isPillSelected() ? C9671R.string.accessibility_cont_desc_pill_selected_TEMPLATE : C9671R.string.accessibility_cont_desc_pill_not_selected_TEMPLATE).m113662l("pill_text", getPillText().getText()).m113657b();
        Intrinsics.checkNotNullExpressionValue(charSequenceM113657b, "format(...)");
        return charSequenceM113657b;
    }

    @NotNull
    public final CharSequence getText() {
        CharSequence text = getPillText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // android.view.View
    public boolean hasOnClickListeners() {
        return this.pillToggleListener != null;
    }

    public final boolean isPillActivated() {
        return getPillContainer().isActivated();
    }

    public final boolean isPillSelected() {
        return getPillContainer().isSelected();
    }

    public final void setActiveStyle() {
        getPillText().setTextColor(getContext().getColor(C18515R.color.pill__active__text_color));
        getLeftIcon().setImageTintList(getContext().getColorStateList(C18515R.color.pill__active__text_color));
        getRightIcon().setImageTintList(getContext().getColorStateList(C18515R.color.pill__active__text_color));
        setBackgroundResource(C9671R.drawable.uds_pill_active_background);
    }

    public final void setDefaultStyle() {
        getPillText().setTextColor(getContext().getColor(C18515R.color.pill__text_color));
        getLeftIcon().setImageTintList(getContext().getColorStateList(C18515R.color.pill__text_color));
        getRightIcon().setImageTintList(getContext().getColorStateList(C18515R.color.pill__text_color));
        setBackgroundResource(C9671R.drawable.uds_pill_default_background);
    }

    public final void setLeftIconResId(Integer resId) {
        ImageViewExtensionsKt.setImageResourceAndVisibility(getLeftIcon(), resId);
    }

    public final void setOnClickListener(@NotNull UDSPillToggleListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.pillToggleListener = clickListener;
        if (clickListener != null) {
            clickListener.setManualToggleCallback(new Function0() { // from class: com.expedia.android.design.component.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UDSPill.setOnClickListener$lambda$1(this.f46721d);
                }
            });
        }
    }

    public final void setPillActivated(boolean z14) {
        getPillContainer().setActivated(z14);
        if (z14) {
            setActiveStyle();
        } else {
            setPillSelected(getPillContainer().isSelected());
        }
    }

    public final void setPillSelected(boolean z14) {
        getPillContainer().setSelected(z14);
        if (isPillSelected()) {
            setSelectedStyle();
            UDSPillToggleListener uDSPillToggleListener = this.pillToggleListener;
            if (uDSPillToggleListener != null) {
                uDSPillToggleListener.onSelect();
                return;
            }
            return;
        }
        setDefaultStyle();
        UDSPillToggleListener uDSPillToggleListener2 = this.pillToggleListener;
        if (uDSPillToggleListener2 != null) {
            uDSPillToggleListener2.onUnselect();
        }
    }

    public final void setSelectedStyle() {
        getPillText().setTextColor(getContext().getColor(C18515R.color.pill__default_selected__text_color));
        getLeftIcon().setImageTintList(getContext().getColorStateList(C18515R.color.pill__default_selected__text_color));
        getRightIcon().setImageTintList(getContext().getColorStateList(C18515R.color.pill__default_selected__text_color));
        setBackgroundResource(C9671R.drawable.uds_pill_selected_background);
    }

    public final void setText(@NotNull CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getPillText().setText(value);
    }

    public final void toggle() {
        setPillSelected(!isPillSelected());
    }
}
