package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ox1;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsActionOrActionContainerAction;
import s30.TripsEgdsBadge;
import s30.TripsFullBleedImageCard;
import s30.TripsViewContentItem;

/* compiled from: SDUITripsFullBleedImageCardFactory.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullBleedImageCardFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFullBleedImageCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "egdsBadgeFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSInviteButtonFactory;", "egdsInviteButtonFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondaryFactory;", "enrichedSecondaryFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSInviteButtonFactory;Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondaryFactory;)V", "Ls30/fb;", "card", "Lmd0/ox1;", "containerTheme", "Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "create", "(Ls30/fb;Lmd0/ox1;)Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSInviteButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondaryFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsFullBleedImageCardFactoryImpl implements SDUITripsFullBleedImageCardFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    @NotNull
    private final SDUITripsEGDSBadgeFactory egdsBadgeFactory;

    @NotNull
    private final SDUITripsEGDSInviteButtonFactory egdsInviteButtonFactory;

    @NotNull
    private final SDUIEnrichedSecondaryFactory enrichedSecondaryFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    public SDUITripsFullBleedImageCardFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory, @NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory, @NotNull SDUITripsEGDSBadgeFactory egdsBadgeFactory, @NotNull SDUITripsEGDSInviteButtonFactory egdsInviteButtonFactory, @NotNull SDUIEnrichedSecondaryFactory enrichedSecondaryFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        Intrinsics.checkNotNullParameter(egdsBadgeFactory, "egdsBadgeFactory");
        Intrinsics.checkNotNullParameter(egdsInviteButtonFactory, "egdsInviteButtonFactory");
        Intrinsics.checkNotNullParameter(enrichedSecondaryFactory, "enrichedSecondaryFactory");
        this.actionFactory = actionFactory;
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
        this.egdsBadgeFactory = egdsBadgeFactory;
        this.egdsInviteButtonFactory = egdsInviteButtonFactory;
        this.enrichedSecondaryFactory = enrichedSecondaryFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFullBleedImageCardFactory
    @NotNull
    public SDUIFullBleedImageCard create(@NotNull TripsFullBleedImageCard card, ox1 containerTheme) {
        List listM123527n;
        ArrayList arrayList;
        ArrayList arrayList2;
        TripsViewContentItem tripsViewContentItem;
        TripsViewContentItem.Icon icon;
        Icon icon2;
        TripsViewContentItem tripsViewContentItem2;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        Image image;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Intrinsics.checkNotNullParameter(card, "card");
        TripsFullBleedImageCard.Action action = card.getAction();
        SDUITripsAction sDUITripsActionCreate = (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        TripsFullBleedImageCard.Background background = card.getBackground();
        SDUIImage sDUIImage = (background == null || (image = background.getImage()) == null) ? null : SDUIExtensionsKt.toSDUIImage(image);
        List<TripsFullBleedImageCard.Icon> listM211072g = card.m211072g();
        if (listM211072g != null) {
            List<TripsFullBleedImageCard.Icon> list = listM211072g;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(SDUIExtensionsKt.toSDUIIcon(((TripsFullBleedImageCard.Icon) it.next()).getIcon()));
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        String primary = card.getPrimary();
        List<String> listM211077l = card.m211077l();
        if (listM211077l == null) {
            listM211077l = C41063f.m123527n();
        }
        List<String> list2 = listM211077l;
        TripsFullBleedImageCard.Accessibility accessibility = card.getAccessibility();
        String label = accessibility != null ? accessibility.getLabel() : null;
        TripsFullBleedImageCard.ImpressionTracking impressionTracking = card.getImpressionTracking();
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = (impressionTracking == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null) ? null : this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        List<TripsFullBleedImageCard.BadgeList> listM211069d = card.m211069d();
        if (listM211069d != null) {
            List<TripsFullBleedImageCard.BadgeList> list3 = listM211069d;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((TripsFullBleedImageCard.BadgeList) it4.next()).getTripsEgdsBadge());
            }
            SDUITripsEGDSBadgeFactory sDUITripsEGDSBadgeFactory = this.egdsBadgeFactory;
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                SDUITripsEGDSBadge sDUITripsEGDSBadgeCreate = sDUITripsEGDSBadgeFactory.create((TripsEgdsBadge) it5.next());
                if (sDUITripsEGDSBadgeCreate != null) {
                    arrayList4.add(sDUITripsEGDSBadgeCreate);
                }
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        TripsFullBleedImageCard.TripsViewContentItem tripsViewContentItem3 = card.getTripsViewContentItem();
        String primary2 = (tripsViewContentItem3 == null || (tripsViewContentItem2 = tripsViewContentItem3.getTripsViewContentItem()) == null) ? null : tripsViewContentItem2.getPrimary();
        TripsFullBleedImageCard.TripsViewContentItem tripsViewContentItem4 = card.getTripsViewContentItem();
        SDUIIcon sDUIIcon = (tripsViewContentItem4 == null || (tripsViewContentItem = tripsViewContentItem4.getTripsViewContentItem()) == null || (icon = tripsViewContentItem.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon2);
        TripsFullBleedImageCard.InviteButton inviteButton = card.getInviteButton();
        SDUIButton sDUIButtonCreate = inviteButton != null ? this.egdsInviteButtonFactory.create(inviteButton) : null;
        List<TripsFullBleedImageCard.EnrichedSecondary> listM211071f = card.m211071f();
        if (listM211071f != null) {
            List<TripsFullBleedImageCard.EnrichedSecondary> list4 = listM211071f;
            arrayList2 = new ArrayList(C41064g.m123540y(list4, 10));
            for (Iterator it6 = list4.iterator(); it6.hasNext(); it6 = it6) {
                arrayList2.add(this.enrichedSecondaryFactory.create(((TripsFullBleedImageCard.EnrichedSecondary) it6.next()).getTripsGraphicTextGroup()));
            }
        } else {
            arrayList2 = null;
        }
        ox1 layout = card.getLayout();
        return new SDUIFullBleedImageCard(sDUITripsActionCreate, sDUIImage, listM123527n, primary, list2, sDUIImpressionAnalyticsCreate, label, arrayList, primary2, sDUIIcon, sDUIButtonCreate, arrayList2, layout != null ? SDUIExtensionsKt.toSDUILayoutTheme(layout) : null, containerTheme != null ? SDUIExtensionsKt.toSDUILayoutTheme(containerTheme) : null);
    }
}
