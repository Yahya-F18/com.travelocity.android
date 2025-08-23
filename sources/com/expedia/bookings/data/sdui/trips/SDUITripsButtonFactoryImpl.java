package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIViewWidth;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsButtonFields;

/* compiled from: SDUITripsButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;)V", "Ls30/d3;", "button", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "create", "(Ls30/d3;)Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionOrActionContainerFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsButtonFactoryImpl implements SDUITripsButtonFactory {

    @NotNull
    private final SDUITripsActionOrActionContainerFactory actionFactory;

    public SDUITripsButtonFactoryImpl(@NotNull SDUITripsActionOrActionContainerFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsButtonFactory
    @NotNull
    public SDUIButton create(@NotNull TripsButton button) {
        Icon icon;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Intrinsics.checkNotNullParameter(button, "button");
        TripsButtonFields tripsButtonFields = button.getTripsButtonFields();
        TripsButton.ButtonAction buttonAction = button.getButtonAction();
        SDUITripsAction sDUITripsActionCreate = (buttonAction == null || (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) == null) ? null : this.actionFactory.create(tripsActionOrActionContainerAction);
        boolean z14 = !tripsButtonFields.getDisabled();
        TripsButtonFields.Icon icon2 = tripsButtonFields.getIcon();
        SDUIIcon sDUIIcon = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : SDUIExtensionsKt.toSDUIIcon(icon);
        String primary = tripsButtonFields.getPrimary();
        SDUIViewWidth sDUIViewWidth = SDUIExtensionsKt.toSDUIViewWidth(tripsButtonFields.getWidth());
        TripsButtonFields.Accessibility accessibility = tripsButtonFields.getAccessibility();
        return new SDUIButton(new SDUITripsButton(sDUITripsActionCreate, z14, sDUIIcon, primary, sDUIViewWidth, accessibility != null ? accessibility.getLabel() : null), SDUITripsButtonTypeHelper.INSTANCE.getButtonTypeOrDefault(button.get__typename()), (Double) null, 4, (DefaultConstructorMarker) null);
    }
}
