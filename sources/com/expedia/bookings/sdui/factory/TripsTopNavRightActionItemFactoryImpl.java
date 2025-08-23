package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81563b;

/* compiled from: TripsTopNavRightActionItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "drawableResIdHolderFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "button", "Lx43/b;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;)Lx43/b;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/androidcommon/data/DrawableResIdHolderFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsTopNavRightActionItemFactoryImpl implements TripsTopNavRightActionItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final DrawableResIdHolderFactory drawableResIdHolderFactory;

    public TripsTopNavRightActionItemFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull DrawableResIdHolderFactory drawableResIdHolderFactory) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(drawableResIdHolderFactory, "drawableResIdHolderFactory");
        this.clickListenerFactory = clickListenerFactory;
        this.drawableResIdHolderFactory = drawableResIdHolderFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsTopNavRightActionItemFactory
    public InterfaceViewOnClickListenerC81563b create(@NotNull SDUITripsButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        String primary = button.getPrimary();
        SDUIIcon icon = button.getIcon();
        SDUITripsAction action = button.getAction();
        if (action == null) {
            return null;
        }
        String accessibilityLabel = button.getAccessibilityLabel();
        if ((primary == null || StringsKt.m130339n0(primary)) && icon == null) {
            return null;
        }
        return new TripsToolbarActionItemModel(primary, icon != null ? this.drawableResIdHolderFactory.create(icon) : null, this.clickListenerFactory.create(action), accessibilityLabel);
    }
}
