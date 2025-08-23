package com.expedia.bookings.shared;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectableCardButton.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020'H\u0016J\u0018\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020'H\u0002R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/shared/SelectableCardButton;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "iconView", "Landroid/widget/ImageView;", "getIconView", "()Landroid/widget/ImageView;", "iconView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "titleView", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView$delegate", "subtitleView", "getSubtitleView", "subtitleView$delegate", "value", "", "cardContentDescription", "getCardContentDescription", "()Ljava/lang/String;", "setCardContentDescription", "(Ljava/lang/String;)V", "textContainer", "getTextContainer", "()Landroid/widget/LinearLayout;", "textContainer$delegate", "oldElevation", "", "clicked", "", "setSelected", "selected", "", "setEnabled", "enabled", "updateContentDescription", "isEnabled", "isSelected", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SelectableCardButton extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(SelectableCardButton.class, "iconView", "getIconView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SelectableCardButton.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SelectableCardButton.class, "subtitleView", "getSubtitleView()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SelectableCardButton.class, "textContainer", "getTextContainer()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;
    private String cardContentDescription;

    /* renamed from: iconView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty iconView;
    private float oldElevation;

    /* renamed from: subtitleView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtitleView;

    /* renamed from: textContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty textContainer;

    /* renamed from: titleView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty titleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableCardButton(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.iconView = KotterKnifeKt.bindView(this, C9869R.id.icon);
        this.titleView = KotterKnifeKt.bindView(this, C9869R.id.title);
        this.subtitleView = KotterKnifeKt.bindView(this, C9869R.id.subtitle);
        this.textContainer = KotterKnifeKt.bindView(this, C9869R.id.text_container);
        setOrientation(0);
        View.inflate(context, C9869R.layout.selectable_card_button, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C9869R.styleable.SelectableCardButton);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C9869R.styleable.SelectableCardButton_iconSrc, 0);
        String string = typedArrayObtainStyledAttributes.getString(C9869R.styleable.SelectableCardButton_title);
        String string2 = typedArrayObtainStyledAttributes.getString(C9869R.styleable.SelectableCardButton_subtitle);
        float dimension = typedArrayObtainStyledAttributes.getDimension(C9869R.styleable.SelectableCardButton_titleTextSize, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(C9869R.styleable.SelectableCardButton_subtitleTextSize, dimension);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(C9869R.styleable.SelectableCardButton_titleTextColor);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(C9869R.styleable.SelectableCardButton_subtitleTextColor);
        colorStateList2 = colorStateList2 == null ? colorStateList : colorStateList2;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C9869R.styleable.SelectableCardButton_drawablePadding, -1);
        typedArrayObtainStyledAttributes.recycle();
        getIconView().setImageResource(resourceId);
        TextView titleView = getTitleView();
        titleView.setText(string);
        if (dimension != -1.0f) {
            titleView.setTextSize(0, dimension);
        }
        if (colorStateList != null) {
            titleView.setTextColor(colorStateList);
        }
        TextView subtitleView = getSubtitleView();
        subtitleView.setText(string2);
        if (dimension2 != -1.0f) {
            subtitleView.setTextSize(0, dimension2);
        }
        if (colorStateList2 != null) {
            subtitleView.setTextColor(colorStateList2);
        }
        if (dimensionPixelSize != -1) {
            ViewGroup.LayoutParams layoutParams = getTextContainer().getLayoutParams();
            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).setMargins(dimensionPixelSize, 0, 0, 0);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.shared.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f49243d.clicked();
            }
        });
    }

    private final LinearLayout getTextContainer() {
        return (LinearLayout) this.textContainer.getValue(this, $$delegatedProperties[3]);
    }

    private final void updateContentDescription(boolean isEnabled, boolean isSelected) {
        String str;
        if (!isEnabled) {
            setContentDescription(this.cardContentDescription + " " + getContext().getString(C9869R.string.accessibility_cont_desc_role_button_disabled));
            return;
        }
        if (isSelected) {
            str = this.cardContentDescription + " " + getContext().getString(C9869R.string.accessibility_cont_desc_role_button_selected);
        } else {
            str = this.cardContentDescription + " " + getContext().getString(C9869R.string.accessibility_cont_desc_role_button_deselected);
        }
        setContentDescription(str);
    }

    public final void clicked() {
        setSelected(!isSelected());
    }

    public final String getCardContentDescription() {
        return this.cardContentDescription;
    }

    @NotNull
    public final ImageView getIconView() {
        return (ImageView) this.iconView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getSubtitleView() {
        return (TextView) this.subtitleView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getTitleView() {
        return (TextView) this.titleView.getValue(this, $$delegatedProperties[1]);
    }

    public final void setCardContentDescription(String str) {
        this.cardContentDescription = str;
        updateContentDescription(isEnabled(), isSelected());
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        updateContentDescription(enabled, isSelected());
        super.setEnabled(enabled);
        if (this.oldElevation == 0.0f) {
            this.oldElevation = getElevation();
        }
        setElevation(enabled ? this.oldElevation : 0.0f);
        getIconView().setAlpha(enabled ? 1.0f : 0.5f);
        getTitleView().setAlpha(enabled ? 1.0f : 0.5f);
        getSubtitleView().setAlpha(enabled ? 1.0f : 0.5f);
        getIconView().setEnabled(enabled);
        getTitleView().setEnabled(enabled);
        getSubtitleView().setEnabled(enabled);
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        updateContentDescription(isEnabled(), selected);
        super.setSelected(selected);
        getIconView().setSelected(selected);
        getTitleView().setSelected(selected);
        getSubtitleView().setSelected(selected);
    }
}
