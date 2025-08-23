package e52;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e52.AbstractC24049c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsClickActionFragment;
import p415lq.FlightsRedirectOrDialogFragment;
import p415lq.FlightsResourceLinkActionFragment;
import p415lq.FlightsSearchCriteriaChangeAction;
import p415lq.FlightsSelectionActionFragment;
import p415lq.MultiItemSelectProducts;
import p714wr.FlightsBoundNavigationAction;
import p714wr.FlightsNavigateToDetailsAction;

/* compiled from: FlightsClientAction.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00020\u001b2\b\u0010\n\u001a\u0004\u0018\u00010\u00192\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u001e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u00020#2\b\u0010\n\u001a\u0004\u0018\u00010\"2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u00020'2\b\u0010\n\u001a\u0004\u0018\u00010&2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000fH\u0002¢\u0006\u0004\b(\u0010)J)\u0010,\u001a\u00020+2\b\u0010\n\u001a\u0004\u0018\u00010*2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000fH\u0002¢\u0006\u0004\b,\u0010-J)\u00100\u001a\u00020/2\b\u0010\n\u001a\u0004\u0018\u00010.2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Le52/n;", "", "<init>", "()V", "Llq/j;", "clientAction", "Le52/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Llq/j;)Le52/c;", "Lke/s3;", "action", "Le52/c$q;", "j", "(Lke/s3;)Le52/c$q;", "Llq/oe;", "", "Llq/j$a;", "analytics", "Le52/c$m;", "g", "(Llq/oe;Ljava/util/List;)Le52/c$m;", "Llq/f4;", "Le52/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Llq/f4;Ljava/util/List;)Le52/c$c;", "Llq/lf;", "Lke/m4;", "Le52/c$o;", "i", "(Llq/lf;Ljava/util/List;)Le52/c$o;", "Llq/ke;", "Le52/c$l;", PhoneLaunchActivity.TAG, "(Llq/ke;Ljava/util/List;)Le52/c$l;", "Llq/hf;", "Le52/c$n;", "h", "(Llq/hf;Ljava/util/List;)Le52/c$n;", "Lwr/ua;", "Le52/c$f;", "d", "(Lwr/ua;Ljava/util/List;)Le52/c$f;", "Lwr/h4;", "Le52/c$b;", "b", "(Lwr/h4;Ljava/util/List;)Le52/c$b;", "Llq/eg;", "Le52/c$r;", "e", "(Llq/eg;Ljava/util/List;)Le52/c$r;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.n */
/* loaded from: classes19.dex */
public final class C24082n {

    /* renamed from: a */
    @NotNull
    public static final C24082n f85037a = new C24082n();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final AbstractC24049c m70972a(@NotNull ClientActionFragment clientAction) {
        List<FlightsSelectionActionFragment.AnalyticsList> listM141147a;
        List<FlightsBoundNavigationAction.AnalyticsList> listM254293b;
        List<FlightsNavigateToDetailsAction.AnalyticsList> listM255266b;
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        String str = clientAction.get__typename();
        ArrayList arrayList = null;
        switch (str.hashCode()) {
            case -843499905:
                if (str.equals("FlightsSelectionAction")) {
                    FlightsSelectionActionFragment flightsSelectionActionFragment = clientAction.getFlightsSelectionActionFragment();
                    FlightsSelectionActionFragment flightsSelectionActionFragment2 = clientAction.getFlightsSelectionActionFragment();
                    if (flightsSelectionActionFragment2 != null && (listM141147a = flightsSelectionActionFragment2.m141147a()) != null) {
                        List<FlightsSelectionActionFragment.AnalyticsList> list = listM141147a;
                        arrayList = new ArrayList(C41064g.m123540y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((FlightsSelectionActionFragment.AnalyticsList) it.next()).getUisPrimeClientSideAnalytics());
                        }
                    }
                    return m70980i(flightsSelectionActionFragment, arrayList);
                }
                return null;
            case -287227638:
                if (str.equals("FlightsRedirectOrDialog")) {
                    return m70977f(clientAction.getFlightsRedirectOrDialogFragment(), clientAction.m140951b());
                }
                return null;
            case 159941996:
                if (str.equals("MultiItemSelectProducts")) {
                    return m70976e(clientAction.getMultiItemSelectProducts(), clientAction.m140951b());
                }
                return null;
            case 267029967:
                if (str.equals("FlightsBoundNavigation")) {
                    FlightsBoundNavigationAction flightsBoundNavigationAction = clientAction.getFlightsBoundNavigationAction();
                    FlightsBoundNavigationAction flightsBoundNavigationAction2 = clientAction.getFlightsBoundNavigationAction();
                    if (flightsBoundNavigationAction2 != null && (listM254293b = flightsBoundNavigationAction2.m254293b()) != null) {
                        List<FlightsBoundNavigationAction.AnalyticsList> list2 = listM254293b;
                        arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                        Iterator<T> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList.add(((FlightsBoundNavigationAction.AnalyticsList) it4.next()).getUisPrimeClientSideAnalytics());
                        }
                    }
                    return m70973b(flightsBoundNavigationAction, arrayList);
                }
                return null;
            case 343680272:
                if (str.equals("FlightsSearchCriteriaChangeAction")) {
                    return m70979h(clientAction.getFlightsSearchCriteriaChangeAction(), clientAction.m140951b());
                }
                return null;
            case 1099032769:
                if (str.equals("FlightsResourceLinkAction")) {
                    return m70978g(clientAction.getFlightsResourceLinkActionFragment(), clientAction.m140951b());
                }
                return null;
            case 1371206651:
                if (str.equals("FlightsClickAction")) {
                    return m70974c(clientAction.getFlightsClickActionFragment(), clientAction.m140951b());
                }
                return null;
            case 1378202931:
                if (str.equals("FlightsNavigateToDetails")) {
                    FlightsNavigateToDetailsAction flightsNavigateToDetailsAction = clientAction.getFlightsNavigateToDetailsAction();
                    FlightsNavigateToDetailsAction flightsNavigateToDetailsAction2 = clientAction.getFlightsNavigateToDetailsAction();
                    if (flightsNavigateToDetailsAction2 != null && (listM255266b = flightsNavigateToDetailsAction2.m255266b()) != null) {
                        List<FlightsNavigateToDetailsAction.AnalyticsList> list3 = listM255266b;
                        arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                        Iterator<T> it5 = list3.iterator();
                        while (it5.hasNext()) {
                            arrayList.add(((FlightsNavigateToDetailsAction.AnalyticsList) it5.next()).getUisPrimeClientSideAnalytics());
                        }
                    }
                    return m70975d(flightsNavigateToDetailsAction, arrayList);
                }
                return null;
            default:
                return null;
        }
    }

    /* renamed from: b */
    public final AbstractC24049c.FlightsBoundNavigation m70973b(FlightsBoundNavigationAction action, List<UisPrimeClientSideAnalytics> analytics) {
        return new AbstractC24049c.FlightsBoundNavigation(new FlightsActionAnalytics(null, null, analytics, 3, null), action);
    }

    /* renamed from: c */
    public final AbstractC24049c.FlightsClickAction m70974c(FlightsClickActionFragment action, List<ClientActionFragment.AnalyticsList> analytics) {
        return new AbstractC24049c.FlightsClickAction(new FlightsActionAnalytics(analytics, null, null, 6, null), action);
    }

    /* renamed from: d */
    public final AbstractC24049c.FlightsNavigateToDetails m70975d(FlightsNavigateToDetailsAction action, List<UisPrimeClientSideAnalytics> analytics) {
        return new AbstractC24049c.FlightsNavigateToDetails(new FlightsActionAnalytics(null, null, analytics, 3, null), action);
    }

    /* renamed from: e */
    public final AbstractC24049c.MultiItemSelectProducts m70976e(MultiItemSelectProducts action, List<ClientActionFragment.AnalyticsList> analytics) {
        return new AbstractC24049c.MultiItemSelectProducts(new FlightsActionAnalytics(analytics, null, null, 6, null), action);
    }

    /* renamed from: f */
    public final AbstractC24049c.FlightsRedirectOrDialog m70977f(FlightsRedirectOrDialogFragment action, List<ClientActionFragment.AnalyticsList> analytics) {
        FlightsRedirectOrDialogFragment.NextPage nextPage;
        Uri uri;
        HttpURI httpURI;
        FlightsRedirectOrDialogFragment.NextPage nextPage2;
        Uri uri2;
        HttpURI httpURI2;
        String relativePath = null;
        iz2.HttpURI httpURI3 = new iz2.HttpURI(String.valueOf((action == null || (nextPage2 = action.getNextPage()) == null || (uri2 = nextPage2.getUri()) == null || (httpURI2 = uri2.getHttpURI()) == null) ? null : httpURI2.getValue()));
        if (action != null && (nextPage = action.getNextPage()) != null && (uri = nextPage.getUri()) != null && (httpURI = uri.getHttpURI()) != null) {
            relativePath = httpURI.getRelativePath();
        }
        return new AbstractC24049c.FlightsRedirectOrDialog(new FlightsActionAnalytics(analytics, null, null, 6, null), httpURI3, relativePath);
    }

    /* renamed from: g */
    public final AbstractC24049c.FlightsResourceLinkAction m70978g(FlightsResourceLinkActionFragment action, List<ClientActionFragment.AnalyticsList> analytics) {
        FlightsResourceLinkActionFragment.Resource resource;
        Uri uri;
        HttpURI httpURI;
        FlightsResourceLinkActionFragment.Resource resource2;
        Uri uri2;
        HttpURI httpURI2;
        FlightsActionAnalytics flightsActionAnalytics = new FlightsActionAnalytics(analytics, null, null, 6, null);
        String relativePath = null;
        iz2.HttpURI httpURI3 = new iz2.HttpURI(String.valueOf((action == null || (resource2 = action.getResource()) == null || (uri2 = resource2.getUri()) == null || (httpURI2 = uri2.getHttpURI()) == null) ? null : httpURI2.getValue()));
        if (action != null && (resource = action.getResource()) != null && (uri = resource.getUri()) != null && (httpURI = uri.getHttpURI()) != null) {
            relativePath = httpURI.getRelativePath();
        }
        return new AbstractC24049c.FlightsResourceLinkAction(flightsActionAnalytics, httpURI3, relativePath);
    }

    /* renamed from: h */
    public final AbstractC24049c.FlightsSearchCriteriaChange m70979h(FlightsSearchCriteriaChangeAction action, List<ClientActionFragment.AnalyticsList> analytics) {
        return new AbstractC24049c.FlightsSearchCriteriaChange(new FlightsActionAnalytics(analytics, null, null, 6, null), action != null ? action.getSearchCriteria() : null);
    }

    /* renamed from: i */
    public final AbstractC24049c.FlightsSelectionAction m70980i(FlightsSelectionActionFragment action, List<UisPrimeClientSideAnalytics> analytics) {
        return new AbstractC24049c.FlightsSelectionAction(new FlightsActionAnalytics(null, null, analytics, 3, null), action, null, null, null, 28, null);
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC24049c.LinkAction m70981j(@NotNull UiLinkAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new AbstractC24049c.LinkAction(new FlightsActionAnalytics(null, action.getAnalytics().getClientSideAnalytics(), null, 5, null), action.getTarget(), action.getResource().getUri());
    }
}
