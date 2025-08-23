package q52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsSelectionActionFragment;
import p714wr.DnfTriggerClientAction;
import p714wr.DnfTriggerFlightsActionButton;
import p714wr.DnfTriggerFlightsActionLink;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsFareInformationCard;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsNavigateToDetailsAction;

/* compiled from: FlightsDetailsAndFaresExtensions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\u0006*\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lwr/l7$a;", "Llq/j;", "b", "(Lwr/l7$a;)Llq/j;", "Lmd0/cx0;", "state", "", "d", "(Lwr/l7$a;Lmd0/cx0;)Ljava/lang/String;", "Lwr/w7$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwr/w7$b;Lmd0/cx0;)Ljava/lang/String;", "Lwr/k6$i;", "", "Lwr/p$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwr/k6$i;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q52.a */
/* loaded from: classes19.dex */
public final class C61979a {
    /* renamed from: a */
    public static final List<DnfTriggerClientAction.AnalyticsList> m193303a(@NotNull FlightsDetailsAndFaresPresentation.Trigger trigger) {
        DnfTriggerFlightsActionLink dnfTriggerFlightsActionLink;
        DnfTriggerFlightsActionLink.ClientAction clientAction;
        DnfTriggerClientAction dnfTriggerClientAction;
        DnfTriggerFlightsActionButton.ClientAction clientAction2;
        DnfTriggerClientAction dnfTriggerClientAction2;
        Intrinsics.checkNotNullParameter(trigger, "<this>");
        if (trigger.getOnFlightsDialogTrigger().getTrigger().getDnfFlightsDialogTriggerType().getDnfTriggerFlightsActionButton() != null) {
            DnfTriggerFlightsActionButton dnfTriggerFlightsActionButton = trigger.getOnFlightsDialogTrigger().getTrigger().getDnfFlightsDialogTriggerType().getDnfTriggerFlightsActionButton();
            if (dnfTriggerFlightsActionButton == null || (clientAction2 = dnfTriggerFlightsActionButton.getClientAction()) == null || (dnfTriggerClientAction2 = clientAction2.getDnfTriggerClientAction()) == null) {
                return null;
            }
            return dnfTriggerClientAction2.m254849a();
        }
        if (trigger.getOnFlightsDialogTrigger().getTrigger().getDnfFlightsDialogTriggerType().getDnfTriggerFlightsActionLink() == null || (dnfTriggerFlightsActionLink = trigger.getOnFlightsDialogTrigger().getTrigger().getDnfFlightsDialogTriggerType().getDnfTriggerFlightsActionLink()) == null || (clientAction = dnfTriggerFlightsActionLink.getClientAction()) == null || (dnfTriggerClientAction = clientAction.getDnfTriggerClientAction()) == null) {
            return null;
        }
        return dnfTriggerClientAction.m254849a();
    }

    @NotNull
    /* renamed from: b */
    public static final ClientActionFragment m193304b(@NotNull FlightsFareInformationCard.Action action) {
        Intrinsics.checkNotNullParameter(action, "<this>");
        return action.getFareActionFragment().getAction().getFlightsActionButtonFragment().getClientAction().getClientActionFragment();
    }

    /* renamed from: c */
    public static final String m193305c(@NotNull FlightsFaresInformation.Fare fare, @NotNull cx0 state) {
        Intrinsics.checkNotNullParameter(fare, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<T> it = fare.getFlightsFareInformationCard().m254578b().iterator();
        while (it.hasNext()) {
            String strM193306d = m193306d((FlightsFareInformationCard.Action) it.next(), state);
            if (strM193306d != null) {
                return strM193306d;
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final String m193306d(@NotNull FlightsFareInformationCard.Action action, @NotNull cx0 state) {
        FlightsSelectionActionFragment flightsSelectionActionFragment;
        Intrinsics.checkNotNullParameter(action, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if (action.getFareActionFragment().m140790d().contains(state)) {
            ClientActionFragment clientActionFragmentM193304b = m193304b(action);
            FlightsNavigateToDetailsAction flightsNavigateToDetailsAction = clientActionFragmentM193304b.getFlightsNavigateToDetailsAction();
            if ((flightsNavigateToDetailsAction != null ? flightsNavigateToDetailsAction.getJcid() : null) != null) {
                FlightsNavigateToDetailsAction flightsNavigateToDetailsAction2 = clientActionFragmentM193304b.getFlightsNavigateToDetailsAction();
                if (flightsNavigateToDetailsAction2 != null) {
                    return flightsNavigateToDetailsAction2.getJcid();
                }
                return null;
            }
            FlightsBoundNavigationAction flightsBoundNavigationAction = clientActionFragmentM193304b.getFlightsBoundNavigationAction();
            if ((flightsBoundNavigationAction != null ? flightsBoundNavigationAction.getFlightsBoundNavigationJcid() : null) != null) {
                FlightsBoundNavigationAction flightsBoundNavigationAction2 = clientActionFragmentM193304b.getFlightsBoundNavigationAction();
                if (flightsBoundNavigationAction2 != null) {
                    return flightsBoundNavigationAction2.getFlightsBoundNavigationJcid();
                }
                return null;
            }
            FlightsSelectionActionFragment flightsSelectionActionFragment2 = clientActionFragmentM193304b.getFlightsSelectionActionFragment();
            if ((flightsSelectionActionFragment2 != null ? flightsSelectionActionFragment2.getValue() : null) != null && (flightsSelectionActionFragment = clientActionFragmentM193304b.getFlightsSelectionActionFragment()) != null) {
                return flightsSelectionActionFragment.getValue();
            }
        }
        return null;
    }
}
