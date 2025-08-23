package com.expedia.hotels.infosite.freeCancellation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.ViewInflaterProvider;
import com.expedia.bookings.utils.ViewInflaterSource;
import com.expedia.hotels.C15181R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p167d3.C21209a;

/* compiled from: FreeCancellationSlimCardView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010!\u001a\u00020\"J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020\"H\u0002R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m122960d2 = {"Lcom/expedia/hotels/infosite/freeCancellation/FreeCancellationSlimCardView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "titleContainer", "Lcom/eg/android/ui/components/TextView;", "getTitleContainer", "()Lcom/eg/android/ui/components/TextView;", "titleContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "subTitleContainer", "getSubTitleContainer", "subTitleContainer$delegate", IconElement.JSON_PROPERTY_ICON, "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "icon$delegate", "background", "Landroid/widget/FrameLayout;", "getBackground", "()Landroid/widget/FrameLayout;", "background$delegate", "card", "getCard", "()Landroid/widget/LinearLayout;", "card$delegate", "viewInflaterSource", "Lcom/expedia/bookings/utils/ViewInflaterSource;", "setBorder", "", "setTitleProperties", "setSubtitleProperties", "setIconProperties", "addBorder", "removeBackground", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FreeCancellationSlimCardView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FreeCancellationSlimCardView.class, "titleContainer", "getTitleContainer()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FreeCancellationSlimCardView.class, "subTitleContainer", "getSubTitleContainer()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FreeCancellationSlimCardView.class, IconElement.JSON_PROPERTY_ICON, "getIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FreeCancellationSlimCardView.class, "background", "getBackground()Landroid/widget/FrameLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(FreeCancellationSlimCardView.class, "card", "getCard()Landroid/widget/LinearLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: background$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty background;

    /* renamed from: card$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty card;

    /* renamed from: icon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty icon;

    /* renamed from: subTitleContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subTitleContainer;

    /* renamed from: titleContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty titleContainer;

    @NotNull
    private final ViewInflaterSource viewInflaterSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FreeCancellationSlimCardView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleContainer = KotterKnifeKt.bindView(this, C15181R.id.slim_card_title);
        this.subTitleContainer = KotterKnifeKt.bindView(this, C15181R.id.slim_card_subtitle);
        this.icon = KotterKnifeKt.bindView(this, C15181R.id.slim_card_icon);
        this.background = KotterKnifeKt.bindView(this, C15181R.id.slim_card_background);
        this.card = KotterKnifeKt.bindView(this, C15181R.id.slim_card);
        ViewInflaterProvider viewInflaterProvider = new ViewInflaterProvider(context);
        this.viewInflaterSource = viewInflaterProvider;
        viewInflaterProvider.inflate(C15181R.layout.generic_slim_card, this);
        getBackground().setBackgroundColor(C0149a.getColor(context, C18515R.color.canvas__default__background_color));
        setIconProperties();
        setTitleProperties();
        setSubtitleProperties();
    }

    private final void addBorder() {
        getCard().setBackground(C0149a.getDrawable(getContext(), C15181R.drawable.slim_card_border));
    }

    private final LinearLayout getCard() {
        return (LinearLayout) this.card.getValue(this, $$delegatedProperties[4]);
    }

    private final void removeBackground() {
        getBackground().setBackgroundColor(C0149a.getColor(getContext(), C9671R.color.transparent));
        ViewGroup.LayoutParams layoutParams = getCard().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(0, 0, 0, 0);
    }

    private final void setIconProperties() {
        int i14 = (int) ((10 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        Drawable drawable = getContext().getDrawable(C18515R.drawable.icon__insurance);
        Intrinsics.m123812g(drawable);
        C21209a.m62331n(drawable, C0149a.getColor(getContext(), C18515R.color.brand__2));
        getIcon().setImageDrawable(drawable);
        getIcon().setVisibility(0);
        getIcon().setBackground(getContext().getDrawable(C15181R.drawable.slim_card_icon_ellipse));
        getIcon().getLayoutParams().width = (int) getResources().getDimension(C18515R.dimen.icon__xl__sizing);
        getIcon().getLayoutParams().height = (int) getResources().getDimension(C18515R.dimen.icon__xl__sizing);
        getIcon().setPadding(i14, i14, i14, i14);
    }

    private final void setSubtitleProperties() {
        getSubTitleContainer().setVisibility(0);
        getSubTitleContainer().setTextColor(C0149a.getColor(getContext(), C18515R.color.text__secondary__text_color));
    }

    private final void setTitleProperties() {
        getTitleContainer().setVisibility(0);
    }

    @Override // android.view.View
    @NotNull
    public final FrameLayout getBackground() {
        return (FrameLayout) this.background.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ImageView getIcon() {
        return (ImageView) this.icon.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getSubTitleContainer() {
        return (TextView) this.subTitleContainer.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getTitleContainer() {
        return (TextView) this.titleContainer.getValue(this, $$delegatedProperties[0]);
    }

    public final void setBorder() {
        removeBackground();
        addBorder();
    }
}
