package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.List;
import ke.Mark;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionLinkFragment;
import p415lq.FlightsAnalytics;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p714wr.FlightsClientActionElement;
import p714wr.FlightsListingMessagingCard;
import p714wr.FlightsMessagingCardPlacardFragment;
import rr1.IconVO;

/* compiled from: FlightsListingMessageViewHolder.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsListingMessageViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "root", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Landroid/content/Context;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "", "data", "", "setUpListingMessageComposableComponent", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "Lwr/ka;", "", "linkTextData", "(Lwr/ka;)Ljava/lang/String;", "", "Llq/j$a;", "getAnalyticsData", "(Lwr/ka;)Ljava/util/List;", "trackMessagingCardViewAnalytics", "(Lwr/ka;)V", "trackClickEvent", "(Ljava/util/List;)V", "bind", "(Ljava/lang/Object;)V", "Landroidx/compose/ui/platform/ComposeView;", "getRoot", "()Landroidx/compose/ui/platform/ComposeView;", "setRoot", "(Landroidx/compose/ui/platform/ComposeView;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "getFlightsResultsTracking", "()Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "setFlightsResultsTracking", "(Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsListingMessageViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private FlightsResultsTracking flightsResultsTracking;

    @NotNull
    private ComposeView root;

    @NotNull
    private final SignInLauncher signInLauncher;

    /* compiled from: FlightsListingMessageViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder$setUpListingMessageComposableComponent$1 */
    public static final class C149801 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Object $data;

        public C149801(Object obj) {
            this.$data = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(FlightsListingMessageViewHolder flightsListingMessageViewHolder, Context context, Object obj) {
            flightsListingMessageViewHolder.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
            List analyticsData = flightsListingMessageViewHolder.getAnalyticsData((FlightsListingMessagingCard) obj);
            if (analyticsData != null) {
                flightsListingMessageViewHolder.trackClickEvent(analyticsData);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(FlightsListingMessageViewHolder flightsListingMessageViewHolder, Context context, Object obj) {
            flightsListingMessageViewHolder.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
            List analyticsData = flightsListingMessageViewHolder.getAnalyticsData((FlightsListingMessagingCard) obj);
            if (analyticsData != null) {
                flightsListingMessageViewHolder.trackClickEvent(analyticsData);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            UIGraphicFragment uIGraphicFragment;
            UIGraphicFragment.OnMark onMark;
            Mark mark;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1315694534, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder.setUpListingMessageComposableComponent.<anonymous> (FlightsListingMessageViewHolder.kt:36)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Context context2 = FlightsListingMessageViewHolder.this.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            NamedDrawableFinder namedDrawableFinder = new NamedDrawableFinder(context2);
            FlightsMessagingCardPlacardFragment.Graphic graphic = ((FlightsListingMessagingCard) this.$data).getMessagingCard().getFlightsMessagingCardPlacardFragment().getMessagingCard().getGraphic();
            Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName((graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onMark = uIGraphicFragment.getOnMark()) == null || (mark = onMark.getMark()) == null) ? null : mark.getDescription());
            int iIntValue = iconDrawableIdFromName != null ? iconDrawableIdFromName.intValue() : C18515R.drawable.mark__mod;
            String primary = ((FlightsListingMessagingCard) this.$data).getMessagingCard().getFlightsMessagingCardPlacardFragment().getMessagingCard().getPrimary();
            if (primary == null) {
                primary = "";
            }
            IconVO iconVO = new IconVO(iIntValue, null, null, null, null, null, 62, null);
            String strLinkTextData = FlightsListingMessageViewHolder.this.linkTextData((FlightsListingMessagingCard) this.$data);
            interfaceC3048a.mo12271u(100381966);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(FlightsListingMessageViewHolder.this) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.$data);
            final FlightsListingMessageViewHolder flightsListingMessageViewHolder = FlightsListingMessageViewHolder.this;
            final Object obj = this.$data;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsListingMessageViewHolder.C149801.invoke$lambda$1$lambda$0(flightsListingMessageViewHolder, context, obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(100396496);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(FlightsListingMessageViewHolder.this) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.$data);
            final FlightsListingMessageViewHolder flightsListingMessageViewHolder2 = FlightsListingMessageViewHolder.this;
            final Object obj2 = this.$data;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.flights.results.recyclerView.viewHolders.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsListingMessageViewHolder.C149801.invoke$lambda$3$lambda$2(flightsListingMessageViewHolder2, context, obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C20486m1.m59757z(null, null, primary, iconVO, function0, true, strLinkTextData, null, null, (Function0) objMo12199O2, null, null, null, null, null, null, null, null, false, interfaceC3048a, 196656, 0, 523649);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsListingMessageViewHolder(@NotNull ComposeView root, @NotNull Context context, @NotNull SignInLauncher signInLauncher, @NotNull FlightsResultsTracking flightsResultsTracking) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "flightsResultsTracking");
        this.root = root;
        this.context = context;
        this.signInLauncher = signInLauncher;
        this.flightsResultsTracking = flightsResultsTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ClientActionFragment.AnalyticsList> getAnalyticsData(FlightsListingMessagingCard flightsListingMessagingCard) {
        FlightsClientActionElement flightsClientActionElement;
        FlightsActionLinkFragment flightsActionLinkFragment;
        FlightsActionLinkFragment.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        FlightsMessagingCardPlacardFragment.ActionElement actionElement = flightsListingMessagingCard.getMessagingCard().getFlightsMessagingCardPlacardFragment().getActionElement();
        if (actionElement == null || (flightsClientActionElement = actionElement.getFlightsClientActionElement()) == null || (flightsActionLinkFragment = flightsClientActionElement.getFlightsActionLinkFragment()) == null || (clientAction = flightsActionLinkFragment.getClientAction()) == null || (clientActionFragment = clientAction.getClientActionFragment()) == null) {
            return null;
        }
        return clientActionFragment.m140951b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String linkTextData(FlightsListingMessagingCard flightsListingMessagingCard) {
        FlightsClientActionElement flightsClientActionElement;
        FlightsMessagingCardPlacardFragment.ActionElement actionElement = flightsListingMessagingCard.getMessagingCard().getFlightsMessagingCardPlacardFragment().getActionElement();
        FlightsActionLinkFragment flightsActionLinkFragment = (actionElement == null || (flightsClientActionElement = actionElement.getFlightsClientActionElement()) == null) ? null : flightsClientActionElement.getFlightsActionLinkFragment();
        if (flightsActionLinkFragment != null) {
            return flightsActionLinkFragment.getPrimary();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpListingMessageComposableComponent(final Object obj, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-419634730);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(obj) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-419634730, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder.setUpListingMessageComposableComponent (FlightsListingMessageViewHolder.kt:32)");
            }
            if (obj instanceof FlightsListingMessagingCard) {
                trackMessagingCardViewAnalytics((FlightsListingMessagingCard) obj);
                kotlin.Function0.m31514c(C76975c.m241308e(1315694534, true, new C149801(obj), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FlightsListingMessageViewHolder.setUpListingMessageComposableComponent$lambda$0(this.f52314d, obj, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpListingMessageComposableComponent$lambda$0(FlightsListingMessageViewHolder flightsListingMessageViewHolder, Object obj, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsListingMessageViewHolder.setUpListingMessageComposableComponent(obj, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackClickEvent(List<ClientActionFragment.AnalyticsList> list) {
        FlightsResultsTracking flightsResultsTracking = this.flightsResultsTracking;
        List<ClientActionFragment.AnalyticsList> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ClientActionFragment.AnalyticsList analyticsList : list2) {
            arrayList.add(new FlightsAnalytics(analyticsList.getClientSideAnalytics().getReferrerId(), analyticsList.getClientSideAnalytics().getLinkName()));
        }
        flightsResultsTracking.trackClick(arrayList);
    }

    private final void trackMessagingCardViewAnalytics(FlightsListingMessagingCard data) {
        FlightsAnalytics flightsAnalytics;
        FlightsMessagingCardPlacardFragment.OnViewedAnalytics onViewedAnalytics = data.getMessagingCard().getFlightsMessagingCardPlacardFragment().getOnViewedAnalytics();
        if (onViewedAnalytics == null || (flightsAnalytics = onViewedAnalytics.getFlightsAnalytics()) == null) {
            return;
        }
        this.flightsResultsTracking.trackImpression(new FlightsAnalytics(flightsAnalytics.getLinkName(), flightsAnalytics.getReferrerId()));
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.root.setContent(C76975c.m241306c(717199487, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder.bind.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(717199487, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder.bind.<anonymous> (FlightsListingMessageViewHolder.kt:26)");
                }
                FlightsListingMessageViewHolder.this.setUpListingMessageComposableComponent(data, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final FlightsResultsTracking getFlightsResultsTracking() {
        return this.flightsResultsTracking;
    }

    @NotNull
    public final ComposeView getRoot() {
        return this.root;
    }

    public final void setFlightsResultsTracking(@NotNull FlightsResultsTracking flightsResultsTracking) {
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "<set-?>");
        this.flightsResultsTracking = flightsResultsTracking;
    }

    public final void setRoot(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<set-?>");
        this.root = composeView;
    }
}
