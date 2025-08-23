package com.expedia.bookings.androidcommon.socialshare;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GrowthShareButton.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u000e\b\u0004\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0005"}, m122960d2 = {"doOnViewDetach", "", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "action", "Lkotlin/Function0;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GrowthShareButtonKt {
    public static final void doOnViewDetach(@NotNull GrowthShareButton growthShareButton, @NotNull final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(growthShareButton, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        growthShareButton.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.bookings.androidcommon.socialshare.GrowthShareButtonKt.doOnViewDetach.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v14) {
                Intrinsics.checkNotNullParameter(v14, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v14) {
                Intrinsics.checkNotNullParameter(v14, "v");
                action.invoke();
            }
        });
    }
}
