package com.expedia.bookings.sdui.factory;

import android.view.View;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSnackbarViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsSnackbarViewModelFactoryImpl;", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "navEventProducer", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsActionFactory", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "<init>", "(Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "create", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "sduiToast", "Lcom/expedia/bookings/data/sdui/SDUIToast;", "anchorView", "Landroid/view/View;", "onToastActionPerformed", "Lkotlin/Function0;", "", "handleAction", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsSnackbarViewModelFactoryImpl implements TripsSnackbarViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsLogger analyticsLogger;

    @NotNull
    private final TripsNavigationEventProducer navEventProducer;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    public TripsSnackbarViewModelFactoryImpl(@NotNull TripsNavigationEventProducer navEventProducer, @NotNull TripsActionFactory tripsActionFactory, @NotNull AnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(navEventProducer, "navEventProducer");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.navEventProducer = navEventProducer;
        this.tripsActionFactory = tripsActionFactory;
        this.analyticsLogger = analyticsLogger;
    }

    private final Function0<Unit> handleAction(final SDUITripsAction action, final Function0<Unit> onToastActionPerformed) {
        final Function0 function0 = new Function0() { // from class: com.expedia.bookings.sdui.factory.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsSnackbarViewModelFactoryImpl.handleAction$lambda$3(action, this);
            }
        };
        return new Function0() { // from class: com.expedia.bookings.sdui.factory.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripsSnackbarViewModelFactoryImpl.handleAction$lambda$4(function0, onToastActionPerformed, this, action);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleAction$lambda$3(SDUITripsAction sDUITripsAction, TripsSnackbarViewModelFactoryImpl tripsSnackbarViewModelFactoryImpl) {
        if (sDUITripsAction instanceof SDUITripsAction.NavigateToViewAction) {
            tripsSnackbarViewModelFactoryImpl.navEventProducer.navigate(tripsSnackbarViewModelFactoryImpl.tripsActionFactory.create(sDUITripsAction));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleAction$lambda$4(Function0 function0, Function0 function02, TripsSnackbarViewModelFactoryImpl tripsSnackbarViewModelFactoryImpl, SDUITripsAction sDUITripsAction) {
        function0.invoke();
        if (function02 != null) {
            function02.invoke();
        }
        AnalyticsLogger.DefaultImpls.logEvent$default(tripsSnackbarViewModelFactoryImpl.analyticsLogger, sDUITripsAction.getAnalytics(), null, 2, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory
    @NotNull
    public SnackbarViewModel create(@NotNull SDUIToast sduiToast, View anchorView, Function0<Unit> onToastActionPerformed) {
        Intrinsics.checkNotNullParameter(sduiToast, "sduiToast");
        if (sduiToast instanceof SDUIToast.SDUIInlineActionToast) {
            SDUIToast.SDUIInlineActionToast sDUIInlineActionToast = (SDUIToast.SDUIInlineActionToast) sduiToast;
            String primary = sDUIInlineActionToast.getPrimary();
            String primary2 = sDUIInlineActionToast.getButton().getButton().getPrimary();
            SDUITripsAction action = sDUIInlineActionToast.getButton().getButton().getAction();
            return new SnackbarViewModel(primary, null, 0, anchorView, primary2, action != null ? handleAction(action, onToastActionPerformed) : null, 6, null);
        }
        if (!(sduiToast instanceof SDUIToast.SDUIStackedActionToast)) {
            return new SnackbarViewModel(sduiToast.getPrimary(), null, 0, anchorView, null, null, 54, null);
        }
        SDUIToast.SDUIStackedActionToast sDUIStackedActionToast = (SDUIToast.SDUIStackedActionToast) sduiToast;
        String primary3 = sDUIStackedActionToast.getPrimary();
        String primary4 = sDUIStackedActionToast.getButton().getButton().getPrimary();
        SDUITripsAction action2 = sDUIStackedActionToast.getButton().getButton().getAction();
        return new SnackbarViewModel(primary3, null, 0, anchorView, primary4, action2 != null ? handleAction(action2, onToastActionPerformed) : null, 6, null);
    }
}
