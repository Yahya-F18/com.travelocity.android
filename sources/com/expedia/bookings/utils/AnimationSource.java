package com.expedia.bookings.utils;

import android.view.View;
import android.view.animation.Animation;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSource.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/AnimationSource;", "", "getAlphaAnimation", "Landroid/view/animation/Animation;", "fromAlpha", "", "toAlpha", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "(FFLjava/lang/Long;)Landroid/view/animation/Animation;", "crossFade", "", "sourceView", "Landroid/view/View;", "targetView", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AnimationSource {
    void crossFade(@NotNull View sourceView, @NotNull View targetView);

    @NotNull
    Animation getAlphaAnimation(float fromAlpha, float toAlpha, Long duration);
}
