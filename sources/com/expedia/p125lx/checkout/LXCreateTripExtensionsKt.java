package com.expedia.p125lx.checkout;

import com.expedia.bookings.data.p075lx.LXCreateTripRequestParams;
import com.expedia.bookings.data.p075lx.TicketInfo;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.infosite.offer.viewholder.ticket.data.TicketCheckoutInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC48320i0;
import md0.EnumC50819u3;
import md0.EnumC51642y3;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityBadge;
import p707wk.ActivityOffer;
import p707wk.ActivityOfferTicketType;
import sk.AndroidActivityDetailsActivityInfoQuery;

/* compiled from: LXCreateTripExtensions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsk/i$b;", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;", "ticketInfo", "Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;", "toCreateTripParams", "(Lsk/i$b;Lcom/expedia/lx/common/LXHelperSource;Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;)Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;", "", "Lcom/expedia/bookings/data/lx/TicketInfo;", "toTicketInfoList", "(Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;)Ljava/util/List;", "", "hasShopWithPoint", "", "getSwpCheckboxState", "(Z)I", "lx_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class LXCreateTripExtensionsKt {
    private static final int getSwpCheckboxState(boolean z14) {
        return z14 ? 1 : 2;
    }

    @NotNull
    public static final LXCreateTripRequestParams toCreateTripParams(@NotNull AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo, @NotNull LXHelperSource lxHelper, @NotNull TicketCheckoutInfo ticketInfo) {
        ActivityOffer.Secondary secondary;
        ActivityBadge activityBadge;
        EnumC51642y3 type;
        AndroidActivityDetailsActivityInfoQuery.Date date;
        AndroidActivityDetailsActivityInfoQuery.Date date2;
        Intrinsics.checkNotNullParameter(activityInfo, "<this>");
        Intrinsics.checkNotNullParameter(lxHelper, "lxHelper");
        Intrinsics.checkNotNullParameter(ticketInfo, "ticketInfo");
        String id4 = activityInfo.getActivity().getId();
        AndroidActivityDetailsActivityInfoQuery.Availability availability = (AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.firstOrNull(activityInfo.m215484b());
        EnumC48320i0 type2 = null;
        String isoFormat = (availability == null || (date2 = availability.getDate()) == null) ? null : date2.getIsoFormat();
        if (isoFormat == null) {
            isoFormat = "";
        }
        AndroidActivityDetailsActivityInfoQuery.Availability availability2 = (AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123306I0(activityInfo.m215484b());
        String isoFormat2 = (availability2 == null || (date = availability2.getDate()) == null) ? null : date.getIsoFormat();
        if (isoFormat2 == null) {
            isoFormat2 = "";
        }
        String regionId = activityInfo.getLocation().getEvent().getRegion().getRegionId();
        String regionName = activityInfo.getLocation().getEvent().getRegion().getRegionName();
        String str = regionName == null ? "" : regionName;
        String regionName2 = activityInfo.getLocation().getEvent().getRegion().getRegionName();
        if (regionName2 == null) {
            regionName2 = "";
        }
        AndroidActivityDetailsActivityInfoQuery.RedemptionType redemptionType = activityInfo.getActivity().getRedemptionType();
        String strName = (redemptionType == null || (type = redemptionType.getType()) == null) ? null : type.name();
        String str2 = strName == null ? "" : strName;
        ActivityOffer.Badges badges = ticketInfo.getSelectedOffer().getBadges();
        if (badges != null && (secondary = badges.getSecondary()) != null && (activityBadge = secondary.getActivityBadge()) != null) {
            type2 = activityBadge.getType();
        }
        String dealTypeForTracking = lxHelper.getDealTypeForTracking(type2);
        String promoId = ticketInfo.getSelectedOffer().getPromoId();
        return new LXCreateTripRequestParams(id4, ticketInfo.getSelectedOffer().getId(), ticketInfo.getSelectedOffer().getAvailableTime().getFormatted(), isoFormat, isoFormat2, regionId, regionName2, str, str2, ticketInfo.getTotalPrice().getLeadPrice().getAmount().setScale(2, 4).doubleValue(), ticketInfo.getSelectedOffer().getCount(), ticketInfo.getHotelPickup(), dealTypeForTracking, promoId != null ? Integer.parseInt(promoId) : 0, getSwpCheckboxState(ticketInfo.getShopWithPoints()), toTicketInfoList(ticketInfo));
    }

    private static final List<TicketInfo> toTicketInfoList(TicketCheckoutInfo ticketCheckoutInfo) {
        int selectedCount;
        int selectedCount2;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<ActivityOfferTicketType, ActivityOfferTicketType.Price> entry : ticketCheckoutInfo.getSelectedTickets().entrySet()) {
            if (ticketCheckoutInfo.getSelectedOffer().getPriceType() == EnumC50819u3.f201951g) {
                selectedCount2 = entry.getValue().getSelectedCount();
                selectedCount = 1;
            } else {
                selectedCount = entry.getValue().getSelectedCount();
                selectedCount2 = 0;
            }
            arrayList.add(new TicketInfo(entry.getKey().getTicketKey(), selectedCount, selectedCount2, entry.getKey().getPromoId(), String.valueOf(entry.getValue().getPerTravelerPrice().getActivityPrice().getLead().getMoney().getAmount())));
        }
        return arrayList;
    }
}
