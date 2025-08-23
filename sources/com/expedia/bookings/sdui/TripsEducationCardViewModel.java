package com.expedia.bookings.sdui;

import a33.InterfaceC0215e;
import android.content.Context;
import android.view.View;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.sdui.triplist.TripsActionHandler;
import com.expedia.trips.common.navigation.NavigatorImpl;
import com.expedia.trips.common.navigation.TripsNavigator;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pt2.AbstractC60971a;

/* compiled from: TripsEducationCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0012¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsEducationCardViewModel;", "La33/e;", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "tripsActionHandler", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "tripsNavigator", "<init>", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/trips/common/navigation/TripsNavigator;)V", "Landroid/view/View;", "view", "Lpt2/a;", "interaction", "", "onClick", "(Landroid/view/View;Lpt2/a;)V", "component1", "()Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "component2", "()Lcom/expedia/trips/common/navigation/TripsNavigator;", "copy", "(Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;Lcom/expedia/trips/common/navigation/TripsNavigator;)Lcom/expedia/bookings/sdui/TripsEducationCardViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/sdui/triplist/TripsActionHandler;", "getTripsActionHandler", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "getTripsNavigator", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsEducationCardViewModel implements InterfaceC0215e {
    public static final int $stable = 0;

    @NotNull
    private final TripsActionHandler tripsActionHandler;

    @NotNull
    private final TripsNavigator tripsNavigator;

    public TripsEducationCardViewModel(@NotNull TripsActionHandler tripsActionHandler, @NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsNavigator, "tripsNavigator");
        this.tripsActionHandler = tripsActionHandler;
        this.tripsNavigator = tripsNavigator;
    }

    public static /* synthetic */ TripsEducationCardViewModel copy$default(TripsEducationCardViewModel tripsEducationCardViewModel, TripsActionHandler tripsActionHandler, TripsNavigator tripsNavigator, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripsActionHandler = tripsEducationCardViewModel.tripsActionHandler;
        }
        if ((i14 & 2) != 0) {
            tripsNavigator = tripsEducationCardViewModel.tripsNavigator;
        }
        return tripsEducationCardViewModel.copy(tripsActionHandler, tripsNavigator);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripsActionHandler getTripsActionHandler() {
        return this.tripsActionHandler;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TripsNavigator getTripsNavigator() {
        return this.tripsNavigator;
    }

    @NotNull
    public final TripsEducationCardViewModel copy(@NotNull TripsActionHandler tripsActionHandler, @NotNull TripsNavigator tripsNavigator) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(tripsNavigator, "tripsNavigator");
        return new TripsEducationCardViewModel(tripsActionHandler, tripsNavigator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsEducationCardViewModel)) {
            return false;
        }
        TripsEducationCardViewModel tripsEducationCardViewModel = (TripsEducationCardViewModel) other;
        return Intrinsics.m123810e(this.tripsActionHandler, tripsEducationCardViewModel.tripsActionHandler) && Intrinsics.m123810e(this.tripsNavigator, tripsEducationCardViewModel.tripsNavigator);
    }

    @NotNull
    public final TripsActionHandler getTripsActionHandler() {
        return this.tripsActionHandler;
    }

    @NotNull
    public final TripsNavigator getTripsNavigator() {
        return this.tripsNavigator;
    }

    public int hashCode() {
        return (this.tripsActionHandler.hashCode() * 31) + this.tripsNavigator.hashCode();
    }

    @Override // a33.InterfaceC0215e
    public void onClick(@NotNull View view, @NotNull AbstractC60971a interaction) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC60971a.CreateNewTripAction) {
            TripsActionHandler tripsActionHandler = this.tripsActionHandler;
            TripsAction.TripsOpenCreateNewTripDrawerAction tripsOpenCreateNewTripDrawerAction = TripsAction.TripsOpenCreateNewTripDrawerAction.INSTANCE;
            ClientSideAnalytics analytics = ((AbstractC60971a.CreateNewTripAction) interaction).getAnalytics();
            tripsActionHandler.onClick(view, tripsOpenCreateNewTripDrawerAction, analytics != null ? SDUIAnalyticsExtensionsKt.toSDUIAnalytics(analytics) : null, Boolean.FALSE);
            return;
        }
        if (!(interaction instanceof AbstractC60971a.UILinkNavigationAction)) {
            throw new NoWhenBranchMatchedException();
        }
        TripsNavigator tripsNavigator = this.tripsNavigator;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        new NavigatorImpl(tripsNavigator, context, false).navigate(((AbstractC60971a.UILinkNavigationAction) interaction).getNavigationAction());
    }

    @NotNull
    public String toString() {
        return "TripsEducationCardViewModel(tripsActionHandler=" + this.tripsActionHandler + ", tripsNavigator=" + this.tripsNavigator + ")";
    }
}
