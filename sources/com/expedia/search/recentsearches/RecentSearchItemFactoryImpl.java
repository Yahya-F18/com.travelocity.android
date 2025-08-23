package com.expedia.search.recentsearches;

import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsActionListItem;
import com.expedia.search.p141vo.RecentSearchItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchItemFactoryImpl;", "Lcom/expedia/search/recentsearches/RecentSearchItemFactory;", "drawableResIdHolderFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "<init>", "(Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "createSearchItem", "Lcom/expedia/search/vo/RecentSearchItem;", "actionListItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListItem;", "id", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchItemFactoryImpl implements RecentSearchItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final DrawableResIdHolderFactory drawableResIdHolderFactory;

    public RecentSearchItemFactoryImpl(@NotNull DrawableResIdHolderFactory drawableResIdHolderFactory) {
        Intrinsics.checkNotNullParameter(drawableResIdHolderFactory, "drawableResIdHolderFactory");
        this.drawableResIdHolderFactory = drawableResIdHolderFactory;
    }

    @Override // com.expedia.search.recentsearches.RecentSearchItemFactory
    @NotNull
    public RecentSearchItem createSearchItem(@NotNull SDUITripsActionListItem actionListItem, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(actionListItem, "actionListItem");
        Intrinsics.checkNotNullParameter(id4, "id");
        String primary = actionListItem.getPrimary();
        List<String> secondaries = actionListItem.getSecondaries();
        SDUIIcon icon = actionListItem.getIcon();
        DrawableResource.ResIdHolder resIdHolderCreate = icon != null ? this.drawableResIdHolderFactory.create(icon) : null;
        String url = actionListItem.getAction().getUrl();
        return new RecentSearchItem(id4, primary, secondaries, resIdHolderCreate, url != null ? new DeepLinkAction(url, actionListItem.getAction().getAnalytics()) : null);
    }
}
