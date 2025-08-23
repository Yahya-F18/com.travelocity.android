package com.expediagroup.egds.components.core.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.expediagroup.egds.components.core.C18376R;
import jb3.C36373b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSwitch.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002¨\u0006\f"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSSwitch;", "Landroidx/appcompat/widget/SwitchCompat;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getCheckedHandleDrawable", "Landroid/graphics/drawable/LayerDrawable;", "getSwitchThumbDrawable", "Landroid/graphics/drawable/Drawable;", "getUncheckedHandleDrawable", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class EGDSSwitch extends SwitchCompat {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSSwitch(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setThumbDrawable(getSwitchThumbDrawable());
        setTrackDrawable(C36373b.f139656a.m108749c(context, C18376R.drawable.egds_switch_track));
    }

    private final LayerDrawable getCheckedHandleDrawable() {
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableM108749c = c36373b.m108749c(context, C18376R.drawable.egds_switch_checked_handle_background);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM108749c2 = c36373b.m108749c(context2, C18376R.drawable.egds_switch_checked_icon);
        if (drawableM108749c2 != null) {
            Drawable drawableMutate = drawableM108749c2.mutate();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            drawableMutate.setTint(c36373b.m108747a(context3, C18376R.color.switch__handle__selected__icon__fill_color));
        } else {
            drawableM108749c2 = null;
        }
        return new LayerDrawable(new Drawable[]{drawableM108749c, drawableM108749c2});
    }

    private final Drawable getSwitchThumbDrawable() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, getCheckedHandleDrawable());
        stateListDrawable.addState(new int[0], getUncheckedHandleDrawable());
        return stateListDrawable;
    }

    private final LayerDrawable getUncheckedHandleDrawable() {
        C36373b c36373b = C36373b.f139656a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableM108749c = c36373b.m108749c(context, C18376R.drawable.egds_switch_unchecked_handle_background);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableM108749c2 = c36373b.m108749c(context2, C18376R.drawable.egds_switch_unchecked_icon);
        if (drawableM108749c2 != null) {
            Drawable drawableMutate = drawableM108749c2.mutate();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            drawableMutate.setTint(c36373b.m108747a(context3, C18376R.color.switch__handle__unselected__icon__fill_color));
        } else {
            drawableM108749c2 = null;
        }
        return new LayerDrawable(new Drawable[]{drawableM108749c, drawableM108749c2});
    }
}
