package com.expedia.bookings.storefront.airattach;

import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.uilistitem.AirAttachCardItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.itin.tripstore.data.AttachCard;
import com.expedia.bookings.itin.tripstore.data.AttachCardAction;
import com.expedia.bookings.itin.tripstore.data.AttachCardTemplateActionType;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.BookedTripFilter;
import com.expedia.p125lx.C16007R;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rr1.IllustrationVO;
import rr1.MarkVO;

/* compiled from: AirAttachCardFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactoryImpl;", "Lcom/expedia/bookings/storefront/airattach/AirAttachCardFactory;", "bookedTripFilter", "Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/BookedTripFilter;)V", "airAttachCard", "Lcom/expedia/bookings/androidcommon/uilistitem/AirAttachCardItem;", "tripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "findAirAttachCard", "folder", "getActionUrl", "", "attachCard", "Lcom/expedia/bookings/itin/tripstore/data/AttachCard;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class AirAttachCardFactoryImpl implements AirAttachCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final BookedTripFilter bookedTripFilter;

    public AirAttachCardFactoryImpl(@NotNull BookedTripFilter bookedTripFilter) {
        Intrinsics.checkNotNullParameter(bookedTripFilter, "bookedTripFilter");
        this.bookedTripFilter = bookedTripFilter;
    }

    private final AirAttachCardItem findAirAttachCard(TripFolder folder) {
        List<AttachCard> attachCards = folder.getAttachCards();
        if (attachCards != null) {
            for (AttachCard attachCard : attachCards) {
                String actionUrl = getActionUrl(attachCard);
                AirAttachCardItem airAttachCardItem = actionUrl == null ? null : new AirAttachCardItem(attachCard.getContent().getText(), Intrinsics.m123810e(attachCard.getContent().getIconToken(), "icon__mod") ? new MarkVO(C18515R.drawable.mark__mod, null, null, null, 14, null) : new IllustrationVO(C16007R.drawable.ic_add_on, null, null, 6, null), new DeepLinkAction(actionUrl, new SDUIAnalytics("App Landing", "App.LS.Attach.Hotel", (SDUIEventType) null, "Launch.Attach.Hotel", (List) null, (SDUIClickstreamAnalytics) null, 52, (DefaultConstructorMarker) null)), null, attachCard.getContent().getLinkText(), attachCard.getContent().getTitle(), 8, null);
                if (airAttachCardItem != null) {
                    return airAttachCardItem;
                }
            }
        }
        return null;
    }

    private final String getActionUrl(AttachCard attachCard) {
        Object next;
        List<AttachCardAction> actions = attachCard.getContent().getActions();
        if (actions != null) {
            Iterator<T> it = actions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((AttachCardAction) next).getType() == AttachCardTemplateActionType.BANNER) {
                    break;
                }
            }
            AttachCardAction attachCardAction = (AttachCardAction) next;
            if (attachCardAction != null) {
                return attachCardAction.getUrl();
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.storefront.airattach.AirAttachCardFactory
    public AirAttachCardItem airAttachCard(@NotNull List<TripFolder> tripFolders) {
        Intrinsics.checkNotNullParameter(tripFolders, "tripFolders");
        Iterator<T> it = this.bookedTripFilter.filterCurrentOrUpcomingTripFolders(tripFolders).iterator();
        while (it.hasNext()) {
            AirAttachCardItem airAttachCardItemFindAirAttachCard = findAirAttachCard((TripFolder) it.next());
            if (airAttachCardItemFindAirAttachCard != null) {
                return airAttachCardItemFindAirAttachCard;
            }
        }
        return null;
    }
}
