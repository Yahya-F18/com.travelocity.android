package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsAction;
import s30.TripsAvatarGroup;

/* compiled from: SDUITripsAvatarGroupFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroupFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;)V", "Ls30/u2;", "avatarGroup", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;", "create", "(Ls30/u2;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsAvatarGroupFactoryImpl implements SDUITripsAvatarGroupFactory {

    @NotNull
    private final SDUITripsActionFactory actionFactory;

    public SDUITripsAvatarGroupFactoryImpl(@NotNull SDUITripsActionFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsAvatarGroupFactory
    @NotNull
    public SDUITripsAvatarGroup create(@NotNull TripsAvatarGroup avatarGroup) {
        TripsAction tripsAction;
        Intrinsics.checkNotNullParameter(avatarGroup, "avatarGroup");
        TripsAvatarGroup.Accessibility accessibility = avatarGroup.getAccessibility();
        SDUITripsAction sDUITripsActionCreate = null;
        String label = accessibility != null ? accessibility.getLabel() : null;
        boolean showBorder = avatarGroup.getShowBorder();
        SDUITripsAvatarSizeType sDUITripsAvatarSizeType = SDUITripsAvatarGroupKt.toSDUITripsAvatarSizeType(avatarGroup.getAvatarSize());
        TripsAvatarGroup.AvatarAction avatarAction = avatarGroup.getAvatarAction();
        if (avatarAction != null && (tripsAction = avatarAction.getTripsAction()) != null) {
            sDUITripsActionCreate = this.actionFactory.create(tripsAction);
        }
        SDUITripsAction sDUITripsAction = sDUITripsActionCreate;
        List<TripsAvatarGroup.Avatar> listM212515d = avatarGroup.m212515d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM212515d, 10));
        for (TripsAvatarGroup.Avatar avatar : listM212515d) {
            arrayList.add(new SDUIAvatar(avatar.getTripsAvatar().getName(), avatar.getTripsAvatar().getUrl()));
        }
        return new SDUITripsAvatarGroup(label, sDUITripsAction, showBorder, sDUITripsAvatarSizeType, arrayList, (Double) null, 32, (DefaultConstructorMarker) null);
    }
}
