package com.expedia.p125lx.searchresults.header;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p475of.ActivityAssortedComponentsTile;
import p707wk.ActivityAnalytics;

/* compiled from: SortDisclaimer.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lof/b$d;", "Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "toSortDisclaimer", "(Lof/b$d;)Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "lx_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SortDisclaimerKt {
    @NotNull
    public static final SortDisclaimer toSortDisclaimer(@NotNull ActivityAssortedComponentsTile.SortDisclaimer sortDisclaimer) {
        ActivityAssortedComponentsTile.OnActivityLinkClickAction onActivityLinkClickAction;
        ActivityAssortedComponentsTile.Analytics analytics;
        ActivityAnalytics activityAnalytics;
        ActivityAssortedComponentsTile.OnActivityLinkClickAction onActivityLinkClickAction2;
        ActivityAssortedComponentsTile.Analytics analytics2;
        ActivityAnalytics activityAnalytics2;
        ActivityAssortedComponentsTile.OnActivityLinkClickAction onActivityLinkClickAction3;
        Intrinsics.checkNotNullParameter(sortDisclaimer, "<this>");
        String text = sortDisclaimer.getText();
        ActivityAssortedComponentsTile.ClickAction clickAction = sortDisclaimer.getClickAction();
        String referrerId = null;
        String anchorTagUrl = (clickAction == null || (onActivityLinkClickAction3 = clickAction.getOnActivityLinkClickAction()) == null) ? null : onActivityLinkClickAction3.getAnchorTagUrl();
        ActivityAssortedComponentsTile.ClickAction clickAction2 = sortDisclaimer.getClickAction();
        String linkName = (clickAction2 == null || (onActivityLinkClickAction2 = clickAction2.getOnActivityLinkClickAction()) == null || (analytics2 = onActivityLinkClickAction2.getAnalytics()) == null || (activityAnalytics2 = analytics2.getActivityAnalytics()) == null) ? null : activityAnalytics2.getLinkName();
        ActivityAssortedComponentsTile.ClickAction clickAction3 = sortDisclaimer.getClickAction();
        if (clickAction3 != null && (onActivityLinkClickAction = clickAction3.getOnActivityLinkClickAction()) != null && (analytics = onActivityLinkClickAction.getAnalytics()) != null && (activityAnalytics = analytics.getActivityAnalytics()) != null) {
            referrerId = activityAnalytics.getReferrerId();
        }
        return new SortDisclaimer(text, new SortDisclaimerClickAction(anchorTagUrl, new Analytics(linkName, referrerId)));
    }
}
