package com.expedia.bookings.androidcommon.filters.utils;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilterAction;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;

/* compiled from: FilterExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lzj/j8$a;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "toFilterAnalytics", "(Lzj/j8$a;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "Lke/l;", "(Lke/l;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "Lzj/cb;", "getClientSideRevealAnalytics", "(Lzj/cb;)Lke/l;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FilterExtensionsKt {
    public static final ClientSideAnalytics getClientSideRevealAnalytics(@NotNull ShoppingSortAndFilters shoppingSortAndFilters) {
        ShoppingSortAndFilters.Container container;
        ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        ShoppingSortAndFilters.RevealAction1 revealAction;
        UiFloatingActionButton uiFloatingActionButton;
        UiFloatingActionButton.Action action;
        ShoppingSortAndFilterAction shoppingSortAndFilterAction;
        ShoppingSortAndFilterAction.Analytics analytics;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilters, "<this>");
        List<ShoppingSortAndFilters.Container> listM275027d = shoppingSortAndFilters.m275027d();
        if (listM275027d == null || (container = (ShoppingSortAndFilters.Container) CollectionsKt.m123365x0(listM275027d, 0)) == null || (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) == null || (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) == null || (uiFloatingActionButton = revealAction.getUiFloatingActionButton()) == null || (action = uiFloatingActionButton.getAction()) == null || (shoppingSortAndFilterAction = action.getShoppingSortAndFilterAction()) == null || (analytics = shoppingSortAndFilterAction.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    public static final FilterAnalytics toFilterAnalytics(ShoppingSortAndFilterAction.Analytics analytics) {
        if (analytics != null) {
            return new FilterAnalytics(analytics.getClientSideAnalytics().getLinkName(), analytics.getClientSideAnalytics().getReferrerId());
        }
        return null;
    }

    @NotNull
    public static final FilterAnalytics toFilterAnalytics(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new FilterAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
    }
}
