package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.element.SDUIButtonAttributes;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIRecentSearchRetryButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIRecentSearchRetryButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUIRecentSearchRetryButtonFactory;", "<init>", "()V", "Lge/m1;", "button", "Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "createRetryButton", "(Lge/m1;)Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIRecentSearchRetryButtonFactoryImpl implements SDUIRecentSearchRetryButtonFactory {
    @Override // com.expedia.bookings.data.sdui.trips.SDUIRecentSearchRetryButtonFactory
    @NotNull
    public com.expedia.bookings.data.sdui.element.SDUIButton createRetryButton(@NotNull EgdsButton button) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(button, "button");
        SDUIButtonType sDUIButtonType = Intrinsics.m123810e(button.get__typename(), ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE) ? SDUIButtonType.PRIMARY : SDUIButtonType.TERTIARY;
        EgdsButton.Analytics analytics = button.getAnalytics();
        return new com.expedia.bookings.data.sdui.element.SDUIButton(sDUIButtonType, new SDUIRetryTripsOperationAction((analytics == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : SDUIAnalyticsExtensionsKt.toSDUIAnalytics(clientSideAnalytics)), button.getPrimary(), button.getAccessibility(), button.getDisabled(), (SDUIButtonAttributes) null, 32, (DefaultConstructorMarker) null);
    }
}
