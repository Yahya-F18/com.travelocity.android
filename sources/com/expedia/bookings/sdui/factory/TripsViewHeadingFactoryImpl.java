package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsButton;
import d53.ViewHeadingViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewHeadingFactory.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;", "rightActionItemFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;)V", "", "title", "subTitle", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "rightAction", "tag", "Lj23/d$p1;", "create", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Ljava/lang/String;)Lj23/d$p1;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavRightActionItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsViewHeadingFactoryImpl implements TripsViewHeadingFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsTopNavRightActionItemFactory rightActionItemFactory;

    public TripsViewHeadingFactoryImpl(@NotNull TripsTopNavRightActionItemFactory rightActionItemFactory) {
        Intrinsics.checkNotNullParameter(rightActionItemFactory, "rightActionItemFactory");
        this.rightActionItemFactory = rightActionItemFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsViewHeadingFactory
    @NotNull
    public AbstractC36062d.ViewHeading create(@NotNull String title, String subTitle, SDUIButton rightAction, String tag) {
        SDUITripsButton button;
        Intrinsics.checkNotNullParameter(title, "title");
        return new AbstractC36062d.ViewHeading(new ViewHeadingViewModel(title, subTitle, (rightAction == null || (button = rightAction.getButton()) == null) ? null : this.rightActionItemFactory.create(button), tag));
    }
}
