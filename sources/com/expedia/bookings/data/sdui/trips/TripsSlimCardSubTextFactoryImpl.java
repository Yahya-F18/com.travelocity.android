package com.expedia.bookings.data.sdui.trips;

import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import s30.TripsSlimCard;
import s30.TripsText;

/* compiled from: TripsSlimCardSubTextFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/TripsSlimCardSubTextFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/TripsSlimCardSubTextFactory;", "<init>", "()V", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCardSubText;", "subText", "Ls30/qm$i;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUISlimCardSubText;)Ls30/qm$i;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsSlimCardSubTextFactoryImpl implements TripsSlimCardSubTextFactory {
    @Override // com.expedia.bookings.data.sdui.trips.TripsSlimCardSubTextFactory
    @NotNull
    public TripsSlimCard.SlimCardSubText create(@NotNull SDUISlimCardSubText subText) {
        Intrinsics.checkNotNullParameter(subText, "subText");
        String header = subText.getHeader();
        if (header == null) {
            header = "";
        }
        EgdsPlainText egdsPlainText = new EgdsPlainText(header, null);
        String header2 = subText.getHeader();
        if (header2 == null) {
            header2 = "";
        }
        return subText.getIcon() != null ? new TripsSlimCard.SlimCardSubText("", new TripsText("", new EgdsGraphicText(header2, new EgdsGraphicText.Graphic("", new UIGraphicFragment("", null, null, null)), null), null)) : new TripsSlimCard.SlimCardSubText("", new TripsText("", null, egdsPlainText));
    }
}
