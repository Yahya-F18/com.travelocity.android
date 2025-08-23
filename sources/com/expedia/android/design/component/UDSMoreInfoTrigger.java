package com.expedia.android.design.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.android.p064ui.components.TextView;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSMoreInfoTrigger.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\b\u0010\u001e\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0002J4\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%2\b\b\u0001\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\b\b\u0001\u0010)\u001a\u00020'2\b\b\u0001\u0010*\u001a\u00020'R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "value", "", TextNodeElement.JSON_PROPERTY_TEXT, "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "moreInfoText", "Lcom/eg/android/ui/components/TextView;", "getMoreInfoText", "()Lcom/eg/android/ui/components/TextView;", "moreInfoText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "moreInfoIcon", "Landroid/widget/ImageView;", "getMoreInfoIcon", "()Landroid/widget/ImageView;", "moreInfoIcon$delegate", "setMoreInfoTriggerClickListener", "", "clickListener", "Landroid/view/View$OnClickListener;", "bindAttributes", "bindTriggerIcon", "styledAttributes", "Landroid/content/res/TypedArray;", "bindTriggerText", "updateMoreInfoAttributes", "triggerText", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "", "textGravity", TextElement.JSON_PROPERTY_TEXT_SIZE, "iconSize", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSMoreInfoTrigger extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSMoreInfoTrigger.class, "moreInfoText", "getMoreInfoText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSMoreInfoTrigger.class, "moreInfoIcon", "getMoreInfoIcon()Landroid/widget/ImageView;", 0))};
    private final AttributeSet attributeSet;

    /* renamed from: moreInfoIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty moreInfoIcon;

    /* renamed from: moreInfoText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty moreInfoText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSMoreInfoTrigger(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attributeSet = attributeSet;
        this.moreInfoText = KotterKnifeKt.bindView(this, C9671R.id.uds_more_info_text);
        this.moreInfoIcon = KotterKnifeKt.bindView(this, C9671R.id.uds_more_info_icon);
        View.inflate(context, C9671R.layout.uds_more_info_trigger, this);
        bindAttributes();
    }

    private final void bindAttributes() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attributeSet, C9671R.styleable.UDSMoreInfoTrigger);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        bindTriggerText(typedArrayObtainStyledAttributes);
        bindTriggerIcon(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void bindTriggerIcon(TypedArray styledAttributes) {
        ColorStateList colorStateList = styledAttributes.getColorStateList(C9671R.styleable.UDSMoreInfoTrigger_android_textColor);
        int dimension = (int) styledAttributes.getDimension(C9671R.styleable.UDSMoreInfoTrigger_iconSize, getResources().getDimension(C18515R.dimen.more_info_trigger__type_200__icon__sizing));
        getMoreInfoIcon().setImageTintList(colorStateList);
        ViewGroup.LayoutParams layoutParams = getMoreInfoIcon().getLayoutParams();
        layoutParams.height = dimension;
        layoutParams.width = dimension;
    }

    private final void bindTriggerText(TypedArray styledAttributes) {
        ColorStateList colorStateList = styledAttributes.getColorStateList(C9671R.styleable.UDSMoreInfoTrigger_android_textColor);
        float dimension = styledAttributes.getDimension(C9671R.styleable.UDSMoreInfoTrigger_android_textSize, getResources().getDimension(C18515R.dimen.font__size__200));
        CharSequence text = styledAttributes.getText(C9671R.styleable.UDSMoreInfoTrigger_text);
        int integer = styledAttributes.getInteger(C9671R.styleable.UDSMoreInfoTrigger_android_gravity, 8388611);
        getMoreInfoText().setTextSize(0, dimension);
        if (colorStateList != null) {
            getMoreInfoText().setTextColor(colorStateList);
        }
        setText(text);
        getMoreInfoText().setGravity(integer);
    }

    private final ImageView getMoreInfoIcon() {
        return (ImageView) this.moreInfoIcon.getValue(this, $$delegatedProperties[1]);
    }

    private final TextView getMoreInfoText() {
        return (TextView) this.moreInfoText.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMoreInfoTriggerClickListener$lambda$0(UDSMoreInfoTrigger uDSMoreInfoTrigger, View.OnClickListener onClickListener, View view) {
        if (!uDSMoreInfoTrigger.isEnabled() || onClickListener == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    public final CharSequence getText() {
        return getMoreInfoText().getText();
    }

    public final void setMoreInfoTriggerClickListener(final View.OnClickListener clickListener) {
        setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSMoreInfoTrigger.setMoreInfoTriggerClickListener$lambda$0(this.f46718d, clickListener, view);
            }
        });
    }

    public final void setText(CharSequence charSequence) {
        getMoreInfoText().setText(charSequence);
        C37921a c37921aM113651c = C37921a.m113651c(getContext(), C9671R.string.accessibility_cont_desc_role_link_TEMPLATE);
        if (charSequence == null) {
            charSequence = "";
        }
        setContentDescription(c37921aM113651c.m113662l("link_text", charSequence).m113657b());
    }

    public final void updateMoreInfoAttributes(@NotNull String triggerText, int textColor, int textGravity, int textSize, int iconSize) {
        Intrinsics.checkNotNullParameter(triggerText, "triggerText");
        getMoreInfoText().setTextSize(0, getResources().getDimension(textSize));
        getMoreInfoText().setTextColor(C0149a.getColor(getContext(), textColor));
        setText(triggerText);
        getMoreInfoText().setGravity(textGravity);
        getMoreInfoIcon().setImageTintList(C0149a.getColorStateList(getContext(), textColor));
        ViewGroup.LayoutParams layoutParams = getMoreInfoIcon().getLayoutParams();
        layoutParams.height = (int) getResources().getDimension(iconSize);
        layoutParams.width = (int) getResources().getDimension(iconSize);
    }
}
