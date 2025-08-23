package com.expediagroup.egds.components.core.views;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import jb3.C36373b;
import jb3.C36376e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSRadioButton.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSRadioButton;", "Landroidx/appcompat/widget/AppCompatRadioButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/widget/TextView$BufferType;", "type", "", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Landroid/graphics/drawable/LayerDrawable;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/graphics/drawable/LayerDrawable;", "Landroid/graphics/drawable/StateListDrawable;", "b", "()Landroid/graphics/drawable/StateListDrawable;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class EGDSRadioButton extends AppCompatRadioButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSRadioButton(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setButtonDrawable(m46662b());
    }

    /* renamed from: a */
    public final LayerDrawable m46661a() throws Resources.NotFoundException {
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableM108749c = c36373b.m108749c(context, C18376R.drawable.egds_radio_button_selected);
        Intrinsics.m123813h(drawableM108749c, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
        LayerDrawable layerDrawable = (LayerDrawable) drawableM108749c;
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(C18376R.id.radio_button_selected_inner_circle);
        Intrinsics.m123813h(drawableFindDrawableByLayerId, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C18376R.dimen.radio_button__selected__default__border_width);
        C36376e c36376e = C36376e.f139663a;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int dimensionPixelSize2 = (getContext().getResources().getDimensionPixelSize(C18376R.dimen.radio_button__sizing) - (dimensionPixelSize * 2)) - c36376e.m108767b(resources, 4);
        gradientDrawable.mutate();
        gradientDrawable.setSize(dimensionPixelSize2, dimensionPixelSize2);
        return layerDrawable;
    }

    /* renamed from: b */
    public final StateListDrawable m46662b() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, m46661a());
        stateListDrawable.addState(new int[]{R.attr.state_checked}, m46661a());
        stateListDrawable.addState(new int[]{R.attr.state_pressed, R.attr.state_checked}, m46661a());
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        stateListDrawable.addState(new int[0], c36373b.m108749c(context, C18376R.drawable.egds_radio_button_unselected));
        return stateListDrawable;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText("", type);
    }
}
