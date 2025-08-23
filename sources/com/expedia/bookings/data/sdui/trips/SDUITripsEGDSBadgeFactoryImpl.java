package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadge;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadgeKt;
import com.expedia.bookings.data.sdui.SDUITripsEGDSBadgeTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsEgdsBadge;

/* compiled from: SDUITripsEGDSBadgeFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEGDSBadgeFactory;", "<init>", "()V", "Ls30/d9;", "badge", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "create", "(Ls30/d9;)Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsEGDSBadgeFactoryImpl implements SDUITripsEGDSBadgeFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsEGDSBadgeFactory
    @NotNull
    public SDUITripsEGDSBadge create(@NotNull TripsEgdsBadge badge) {
        Icon icon;
        Intrinsics.checkNotNullParameter(badge, "badge");
        String accessibility = badge.getAccessibility();
        String text = badge.getText();
        String badgeTheme = badge.getBadgeTheme();
        SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme = badgeTheme != null ? SDUITripsEGDSBadgeKt.toSDUITripsEGDSBadgeTheme(badgeTheme) : null;
        TripsEgdsBadge.Graphic graphic = badge.getGraphic();
        SDUIIcon sDUIIcon = (graphic == null || (icon = graphic.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        String size = badge.getSize();
        return new SDUITripsEGDSBadge(accessibility, text, sDUITripsEGDSBadgeTheme, sDUIIcon, size != null ? SDUITripsEGDSBadgeKt.toSDUITripsEGDSBadgeSize(size) : null);
    }
}
