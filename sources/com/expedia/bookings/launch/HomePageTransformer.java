package com.expedia.bookings.launch;

import android.R;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomePageTransformer.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/HomePageTransformer;", "Landroidx/viewpager2/widget/ViewPager2$k;", "<init>", "()V", "Landroid/view/View;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "", "position", "", "transformPage", "(Landroid/view/View;F)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HomePageTransformer implements ViewPager2.InterfaceC4861k {
    public static final int $stable = 0;

    @Override // androidx.viewpager2.widget.ViewPager2.InterfaceC4861k
    public void transformPage(@NotNull View page, float position) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setAlpha(0.0f);
        page.setVisibility(0);
        page.animate().alpha(1.0f).setDuration(page.getResources().getInteger(R.integer.config_shortAnimTime)).start();
    }
}
