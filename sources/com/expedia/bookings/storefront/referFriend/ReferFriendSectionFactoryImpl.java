package com.expedia.bookings.storefront.referFriend;

import bg.InlineNotification;
import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import re.ReferAFriendTile;

/* compiled from: ReferFriendSectionFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactoryImpl;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendSectionFactory;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactory;", "friendReferralDataItemFactory", "<init>", "(Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactory;)V", "", "Lbg/a$j;", "list", "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "resList", "createReferFriendItem", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lre/cc0;", "referralConfig", "createTripsReferFriendItem", "(Lre/cc0;Ljava/util/List;)Ljava/util/List;", "Lcom/expedia/bookings/storefront/referFriend/ReferFriendItemFactory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ReferFriendSectionFactoryImpl implements ReferFriendSectionFactory {
    public static final int $stable = 8;

    @NotNull
    private final ReferFriendItemFactory friendReferralDataItemFactory;

    public ReferFriendSectionFactoryImpl(@NotNull ReferFriendItemFactory friendReferralDataItemFactory) {
        Intrinsics.checkNotNullParameter(friendReferralDataItemFactory, "friendReferralDataItemFactory");
        this.friendReferralDataItemFactory = friendReferralDataItemFactory;
    }

    @Override // com.expedia.bookings.storefront.referFriend.ReferFriendSectionFactory
    @NotNull
    public List<StorefrontItem> createReferFriendItem(List<InlineNotification.SubBody> list, @NotNull List<StorefrontItem> resList) {
        Intrinsics.checkNotNullParameter(resList, "resList");
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            List<InlineNotification.SubBody> list2 = list;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            int i14 = 0;
            for (Object obj : list2) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                arrayList2.add(this.friendReferralDataItemFactory.createReferFriendItem((InlineNotification.SubBody) obj, resList.size() + i14, i14));
                i14 = i15;
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.storefront.referFriend.ReferFriendSectionFactory
    @NotNull
    public List<StorefrontItem> createTripsReferFriendItem(ReferAFriendTile referralConfig, @NotNull List<StorefrontItem> resList) {
        Intrinsics.checkNotNullParameter(resList, "resList");
        ArrayList arrayList = new ArrayList();
        if (referralConfig != null) {
            arrayList.add(this.friendReferralDataItemFactory.createTripsReferFriendItem(referralConfig, resList.size()));
        }
        return arrayList;
    }
}
