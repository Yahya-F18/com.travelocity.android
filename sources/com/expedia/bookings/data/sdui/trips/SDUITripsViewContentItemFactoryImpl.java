package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionOrActionContainerAction;
import s30.TripsViewContentItem;

/* compiled from: SDUITripsViewContentItemFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItemFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItemFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;)V", "Ls30/jp;", "tripsViewContentItem", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;", "create", "(Ls30/jp;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsViewContentItemFactoryImpl implements SDUITripsViewContentItemFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    public SDUITripsViewContentItemFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsViewContentItemFactory
    @NotNull
    public SDUITripsViewContentItem create(@NotNull TripsViewContentItem tripsViewContentItem) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Icon icon;
        Intrinsics.checkNotNullParameter(tripsViewContentItem, "tripsViewContentItem");
        String primary = tripsViewContentItem.getPrimary();
        TripsViewContentItem.Icon icon2 = tripsViewContentItem.getIcon();
        SDUIIcon sDUIIcon = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        TripsViewContentItem.Action action = tripsViewContentItem.getAction();
        SDUITripsAction sDUITripsActionCreate = (action == null || (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        TripsViewContentItem.AccessibilityData accessibilityData = tripsViewContentItem.getAccessibilityData();
        return new SDUITripsViewContentItem(sDUITripsActionCreate, sDUIIcon, primary, accessibilityData != null ? accessibilityData.getLabel() : null);
    }
}
