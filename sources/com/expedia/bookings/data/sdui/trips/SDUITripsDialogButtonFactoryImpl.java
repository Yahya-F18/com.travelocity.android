package com.expedia.bookings.data.sdui.trips;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.SDUIExtensionsKt;
import com.expedia.bookings.data.sdui.SDUIIcon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsButtonFields;
import s30.TripsDialogButton;
import s30.TripsDialogButtonAction;

/* compiled from: SDUITripsDialogButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonActionFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonActionFactory;)V", "Ls30/s8;", "button", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "create", "(Ls30/s8;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsDialogButtonFactoryImpl implements SDUITripsDialogButtonFactory {

    @NotNull
    private final SDUITripsDialogButtonActionFactory actionFactory;

    public SDUITripsDialogButtonFactoryImpl(@NotNull SDUITripsDialogButtonActionFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonFactory
    @NotNull
    public SDUITripsDialogButton create(@NotNull TripsDialogButton button) {
        Icon icon;
        TripsDialogButtonAction tripsDialogButtonAction;
        Intrinsics.checkNotNullParameter(button, "button");
        TripsButtonFields tripsButtonFields = button.getTripsButtonFields();
        TripsDialogButton.Action action = button.getAction();
        SDUIIcon sDUIIcon = null;
        SDUITripsDialogButtonAction sDUITripsDialogButtonActionCreate = (action == null || (tripsDialogButtonAction = action.getTripsDialogButtonAction()) == null) ? null : this.actionFactory.create(tripsDialogButtonAction);
        boolean z14 = !tripsButtonFields.getDisabled();
        TripsButtonFields.Icon icon2 = tripsButtonFields.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            sDUIIcon = SDUIExtensionsKt.toSDUIIcon(icon);
        }
        return new SDUITripsDialogButton(sDUITripsDialogButtonActionCreate, z14, sDUIIcon, tripsButtonFields.getPrimary(), SDUIExtensionsKt.toSDUIViewWidth(tripsButtonFields.getWidth()), SDUITripsButtonTypeHelper.INSTANCE.getButtonTypeOrDefault(button.get__typename()));
    }
}
