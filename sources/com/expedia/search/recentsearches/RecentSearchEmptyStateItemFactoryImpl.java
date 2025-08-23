package com.expedia.search.recentsearches;

import com.expedia.bookings.androidcommon.action.RetryAction;
import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.sharedui.ButtonListItem;
import com.expedia.bookings.androidcommon.uilistitem.EmptyStateListItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.bookings.data.sdui.element.SDUIEmptyState;
import com.expedia.search.C17832R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchEmptyStateItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/search/recentsearches/RecentSearchEmptyStateItemFactoryImpl;", "Lcom/expedia/search/recentsearches/RecentSearchEmptyStateItemFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "drawableResIdHolderFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "createEmptyStateItem", "Lcom/expedia/bookings/androidcommon/uilistitem/EmptyStateListItem;", "sduiEmptyState", "Lcom/expedia/bookings/data/sdui/element/SDUIEmptyState;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchEmptyStateItemFactoryImpl implements RecentSearchEmptyStateItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final DrawableResIdHolderFactory drawableResIdHolderFactory;

    @NotNull
    private final StringSource stringSource;

    public RecentSearchEmptyStateItemFactoryImpl(@NotNull StringSource stringSource, @NotNull DrawableResIdHolderFactory drawableResIdHolderFactory) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(drawableResIdHolderFactory, "drawableResIdHolderFactory");
        this.stringSource = stringSource;
        this.drawableResIdHolderFactory = drawableResIdHolderFactory;
    }

    @Override // com.expedia.search.recentsearches.RecentSearchEmptyStateItemFactory
    @NotNull
    public EmptyStateListItem createEmptyStateItem(@NotNull SDUIEmptyState sduiEmptyState) {
        ButtonListItem buttonListItem;
        SDUIAnalytics sDUIAnalytics;
        Intrinsics.checkNotNullParameter(sduiEmptyState, "sduiEmptyState");
        String id4 = sduiEmptyState.getId();
        if (id4 == null) {
            id4 = "empty_state_item";
        }
        String str = id4;
        String heading = sduiEmptyState.getHeading();
        String body = sduiEmptyState.getBody();
        SDUIIcon icon = sduiEmptyState.getIcon();
        DrawableResource.ResIdHolder resIdHolderCreate = icon != null ? this.drawableResIdHolderFactory.create(icon) : null;
        SDUIButton button = sduiEmptyState.getButton();
        if (button != null) {
            String primaryText = button.getPrimaryText();
            if (primaryText == null) {
                primaryText = this.stringSource.fetch(C17832R.string.recent_search_try_again_button);
            }
            SDUIAction action = button.getAction();
            if (action == null || (sDUIAnalytics = action.getAnalytics()) == null) {
                sDUIAnalytics = new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null);
            }
            buttonListItem = new ButtonListItem(primaryText, null, new RetryAction(sDUIAnalytics));
        } else {
            buttonListItem = null;
        }
        return new EmptyStateListItem(str, heading, body, resIdHolderCreate, buttonListItem);
    }
}
