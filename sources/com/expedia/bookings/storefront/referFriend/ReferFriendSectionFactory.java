package com.expedia.bookings.storefront.referFriend;

import bg.InlineNotification;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import re.ReferAFriendTile;

/* compiled from: ReferFriendSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;", "", "", "Lbg/a$j;", "list", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "resList", "createReferFriendItem", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lre/cc0;", "referralConfig", "createTripsReferFriendItem", "(Lre/cc0;Ljava/util/List;)Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ReferFriendSectionFactory {
    @NotNull
    List<StorefrontItem> createReferFriendItem(List<InlineNotification.SubBody> list, @NotNull List<StorefrontItem> resList);

    @NotNull
    List<StorefrontItem> createTripsReferFriendItem(ReferAFriendTile referralConfig, @NotNull List<StorefrontItem> resList);
}
