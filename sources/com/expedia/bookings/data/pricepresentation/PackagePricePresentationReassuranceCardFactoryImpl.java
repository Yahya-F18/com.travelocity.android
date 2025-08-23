package com.expedia.bookings.data.pricepresentation;

import com.bex.graphqlmodels.egds.fragment.Icon;
import ge.EgdsStandardMessagingCard;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.fl0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagePricePresentationReassuranceCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationReassuranceCardFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/PackagePricePresentationReassuranceCardFactory;", "<init>", "()V", "Lge/b8;", "card", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "create", "(Lge/b8;)Lcom/expedia/bookings/data/pricepresentation/PricePresentationReassuranceCard;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PackagePricePresentationReassuranceCardFactoryImpl implements PackagePricePresentationReassuranceCardFactory {
    @Override // com.expedia.bookings.data.pricepresentation.PackagePricePresentationReassuranceCardFactory
    @NotNull
    public PricePresentationReassuranceCard create(@NotNull EgdsStandardMessagingCard card) {
        EgdsStandardMessagingCard.OnMark onMark;
        EgdsStandardMessagingCard.MarkUrl markUrl;
        HttpURI httpURI;
        EgdsStandardMessagingCard.OnIcon onIcon;
        Icon icon;
        Intrinsics.checkNotNullParameter(card, "card");
        String heading = card.getHeading();
        String message = card.getMessage();
        EgdsStandardMessagingCard.Graphic graphic = card.getGraphic();
        String value = null;
        String id4 = (graphic == null || (onIcon = graphic.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getId();
        EgdsStandardMessagingCard.Graphic graphic2 = card.getGraphic();
        if (graphic2 != null && (onMark = graphic2.getOnMark()) != null && (markUrl = onMark.getMarkUrl()) != null && (httpURI = markUrl.getHttpURI()) != null) {
            value = httpURI.getValue();
        }
        String str = value;
        String background = card.getBackground();
        List<fl0> listM87343j = card.m87343j();
        boolean z14 = false;
        if (listM87343j != null) {
            List<fl0> list = listM87343j;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((fl0) it.next()) == fl0.f191148g) {
                        z14 = true;
                        break;
                    }
                }
            }
        }
        return new PricePresentationReassuranceCard(heading, message, id4, str, background, z14);
    }
}
