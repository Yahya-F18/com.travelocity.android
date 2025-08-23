package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUITripsBadge;
import com.expedia.bookings.data.sdui.SDUITripsBadgeKt;
import com.expedia.bookings.data.sdui.SDUITripsBadgeTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.us3;
import org.jetbrains.annotations.NotNull;
import s30.TripsBadge;

/* compiled from: SDUITripsBadgeFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsBadgeFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsBadgeFactory;", "<init>", "()V", "Ls30/a3;", "badge", "Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "create", "(Ls30/a3;)Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsBadgeFactoryImpl implements SDUITripsBadgeFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsBadgeFactory
    @NotNull
    public SDUITripsBadge create(@NotNull TripsBadge badge) {
        Icon icon;
        Intrinsics.checkNotNullParameter(badge, "badge");
        String accessibility = badge.getAccessibility();
        String text = badge.getText();
        us3 theme = badge.getTheme();
        SDUIIcon sDUIIcon = null;
        SDUITripsBadgeTheme sDUITripsBadgeTheme = theme != null ? SDUITripsBadgeKt.toSDUITripsBadgeTheme(theme) : null;
        TripsBadge.Graphic graphic = badge.getGraphic();
        if (graphic != null && (icon = graphic.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        return new SDUITripsBadge(accessibility, text, sDUITripsBadgeTheme, sDUIIcon);
    }
}
