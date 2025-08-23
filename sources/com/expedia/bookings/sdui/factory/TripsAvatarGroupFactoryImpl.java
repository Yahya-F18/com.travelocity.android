package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUIAvatar;
import com.expedia.bookings.data.sdui.trips.SDUITripsAvatarGroup;
import com.expedia.bookings.sdui.TripsAvatarGroupViewModel;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l23.InterfaceViewOnClickListenerC42817f;
import org.jetbrains.annotations.NotNull;
import ub3.EnumC75422b;

/* compiled from: TripsAvatarGroupFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsAvatarGroupFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsAvatarGroupFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;", "sduiAvatarGroup", "Lj23/d;", "Ll23/f;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;)Lj23/d;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsAvatarGroupFactoryImpl implements TripsAvatarGroupFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    public TripsAvatarGroupFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        this.clickListenerFactory = clickListenerFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsAvatarGroupFactory
    @NotNull
    public AbstractC36062d<InterfaceViewOnClickListenerC42817f> create(@NotNull SDUITripsAvatarGroup sduiAvatarGroup) {
        Intrinsics.checkNotNullParameter(sduiAvatarGroup, "sduiAvatarGroup");
        boolean showBorder = sduiAvatarGroup.getShowBorder();
        EnumC75422b enumC75422bValueOf = EnumC75422b.valueOf(sduiAvatarGroup.getAvatarType().name());
        List<SDUIAvatar> avatars = sduiAvatarGroup.getAvatars();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(avatars, 10));
        Iterator<T> it = avatars.iterator();
        while (it.hasNext()) {
            arrayList.add(((SDUIAvatar) it.next()).getName());
        }
        Double grow = sduiAvatarGroup.getGrow();
        return new AbstractC36062d.EGAvatarGroup(new TripsAvatarGroupViewModel(showBorder, enumC75422bValueOf, arrayList, grow != null ? Float.valueOf((float) grow.doubleValue()) : null, sduiAvatarGroup.getAccessibility(), this.clickListenerFactory.create(sduiAvatarGroup.getAction())));
    }
}
