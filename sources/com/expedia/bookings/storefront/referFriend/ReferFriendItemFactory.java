package com.expedia.bookings.storefront.referFriend;

import bg.InlineNotification;
import com.expedia.bookings.androidcommon.uilistitem.ReferFriendCardItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.ReferAFriendTile;

/* compiled from: ReferFriendItemFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactory;", "", "Lbg/a$j;", "item", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "itemIndex", "Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;", "createReferFriendItem", "(Lbg/a$j;II)Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;", "Lre/cc0;", "referralConfig", "position", "createTripsReferFriendItem", "(Lre/cc0;I)Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReferFriendItemFactory {
    @NotNull
    ReferFriendCardItem createReferFriendItem(@NotNull InlineNotification.SubBody item, int index, int itemIndex);

    @NotNull
    ReferFriendCardItem createTripsReferFriendItem(ReferAFriendTile referralConfig, int position);
}
