package com.expedia.packages.psr.detailsPage.compose.flight;

import android.content.Context;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.network.extensions.PackagesGraphQLExtensions;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageState;
import com.expedia.packages.shared.data.Date;
import com.expedia.packages.shared.data.FlightNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.shared.data.Traveler;
import com.expediagroup.egds.tokens.C18518c;
import e52.AbstractC24049c;
import hk2.AbstractC32327f;
import hk2.C32335n;
import java.util.ArrayList;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.DateInput;
import md0.FlightNaturalKeyInput;
import md0.FlightSearchCriteriaInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.MultiItemContextInput;
import md0.ShoppingContextInput;
import md0.TravelerDetailsInput;
import md0.ak2;
import md0.fp3;
import md0.i91;
import md0.t11;
import md0.td1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsSelectionActionFragment;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: LoadFlightContainer.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e*\b\u0012\u0004\u0012\u00020\u00130\u000eH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e¢\u0006\u0004\b\u001f\u0010\u0016¨\u0006!²\u0006\f\u0010 \u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;", "state", "Lmd0/uy0;", "searchCriteriaInput", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "", "action", "LoadFlightContainer", "(Landroidx/compose/ui/Modifier;Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;Lmd0/uy0;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$JourneyCriteria;", "Lmd0/j51;", "toFlightsJourneyCriteriaInput", "(Ljava/util/List;Lmd0/uy0;)Ljava/util/List;", "Lcom/expedia/packages/shared/data/Traveler;", "Lmd0/dp3;", "toTravelerInputType", "(Ljava/util/List;)Ljava/util/List;", "Le52/c$o;", "flightsAction", "detailsPageAction", "handleFareSheetAction", "(Le52/c$o;Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers$FlightPrimers$TravelerDetails;", "travelerDetails", "Lmd0/qd1;", "getTravellersDetails", "shoppingPrimersData", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LoadFlightContainerKt {
    public static final void LoadFlightContainer(Modifier modifier, @NotNull final PackageDetailsPageState state, @NotNull final FlightSearchCriteriaInput searchCriteriaInput, @NotNull final ShoppingPathPrimers shoppingPathPrimers, @NotNull final Function1<? super PackageDetailsPageEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String rawValue;
        List<FlightsTravelerDetailsInput> listM123527n;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria;
        List<ShoppingPathPrimers.FlightPrimers.TravelerDetails> travelerDetails;
        ShoppingPathPrimers.FlightPrimers.DetailsCriteria detailsCriteria2;
        FlightNaturalKey naturalKey;
        MultiItemSessionInfo changeRoom;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(267195222);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(searchCriteriaInput) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(shoppingPathPrimers) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(action) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(267195222, i16, -1, "com.expedia.packages.psr.detailsPage.compose.flight.LoadFlightContainer (LoadFlightContainer.kt:44)");
            }
            interfaceC3048aMo12172C.mo12271u(1552654129);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(1552659311);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(shoppingPathPrimers, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            String sessionId = LoadFlightContainer$lambda$2(interfaceC53449i1).getSessionId();
            if (sessionId == null) {
                sessionId = "";
            }
            ak2.Companion companion3 = ak2.INSTANCE;
            ShoppingPathPrimers.PropertyPrimers propertyPrimers = LoadFlightContainer$lambda$2(interfaceC53449i1).getPropertyPrimers();
            if (propertyPrimers == null || (changeRoom = propertyPrimers.getChangeRoom()) == null || (rawValue = changeRoom.getPackageType()) == null) {
                rawValue = ak2.f187879h.getRawValue();
            }
            ShoppingContextInput shoppingContextInput = new ShoppingContextInput(companion2.m146518b(new MultiItemContextInput(sessionId, companion3.m147297d(rawValue), null, 4, null)));
            Modifier modifierM15206a = C3519q2.m15206a(modifier4, "DetailsFlightCard");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion5 = Modifier.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(i91.f192828g);
            AbstractC46506w0.Present present = new AbstractC46506w0.Present(shoppingContextInput);
            ShoppingPathPrimers.FlightPrimers flightPrimers = shoppingPathPrimers.getFlightPrimers();
            String offerToken = (flightPrimers == null || (naturalKey = flightPrimers.getNaturalKey()) == null) ? null : naturalKey.getOfferToken();
            String str = offerToken == null ? "" : offerToken;
            ShoppingPathPrimers.FlightPrimers flightPrimers2 = shoppingPathPrimers.getFlightPrimers();
            AbstractC46506w0 abstractC46506w0M146519c2 = companion2.m146519c(flightPrimers2 != null ? flightPrimers2.getUpsellOfferToken() : null);
            FlightsSearchContextInput flightsSearchContextInput = new FlightsSearchContextInput(null, null, null, null, null, null, searchCriteriaInput.getPrimary().getTripType(), 63, null);
            ShoppingPathPrimers.FlightPrimers flightPrimers3 = shoppingPathPrimers.getFlightPrimers();
            List<FlightsJourneyCriteriaInput> flightsJourneyCriteriaInput = toFlightsJourneyCriteriaInput((flightPrimers3 == null || (detailsCriteria2 = flightPrimers3.getDetailsCriteria()) == null) ? null : detailsCriteria2.getJourneyCriteria(), searchCriteriaInput);
            ShoppingPathPrimers.FlightPrimers flightPrimers4 = shoppingPathPrimers.getFlightPrimers();
            if (flightPrimers4 == null || (detailsCriteria = flightPrimers4.getDetailsCriteria()) == null || (travelerDetails = detailsCriteria.getTravelerDetails()) == null || (listM123527n = getTravellersDetails(travelerDetails)) == null) {
                listM123527n = C41063f.m123527n();
            }
            AbstractC46506w0.Present present2 = new AbstractC46506w0.Present(new FlightsDetailComponentsCriteriaInput(flightsSearchContextInput, flightsJourneyCriteriaInput, str, null, null, null, listM123527n, abstractC46506w0M146519c2, 56, null));
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(2025676610, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.flight.LoadFlightContainerKt$LoadFlightContainer$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(th4, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a3, int i18) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(2025676610, i18, -1, "com.expedia.packages.psr.detailsPage.compose.flight.LoadFlightContainer.<anonymous>.<anonymous> (LoadFlightContainer.kt:120)");
                    }
                    action.invoke(new PackageDetailsPageEvent.FlightModuleRenderFailed(it));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(833052488);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20520z) | ((57344 & i16) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Object obj = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.flight.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LoadFlightContainerKt.LoadFlightContainer$lambda$7$lambda$6$lambda$5(state, context, tracking, c20520z, action, (AbstractC32327f) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O2 = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Modifier modifier5 = modifier4;
            C32335n.m95727b(null, abstractC46506w0M146519c, null, present2, null, present, false, null, null, null, null, null, false, interfaceC76973aM241308e, null, null, companion5, (Function1) objMo12199O2, interfaceC3048a2, 1572864, 1575936, 57237);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.flight.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LoadFlightContainerKt.LoadFlightContainer$lambda$8(modifier3, state, searchCriteriaInput, shoppingPathPrimers, action, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final ShoppingPathPrimers LoadFlightContainer$lambda$2(InterfaceC53449i1<ShoppingPathPrimers> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadFlightContainer$lambda$7$lambda$6$lambda$5(final PackageDetailsPageState packageDetailsPageState, Context context, InterfaceC74590v interfaceC74590v, C20520z c20520z, final Function1 function1, AbstractC32327f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FlightCardInterInteractionHandler flightCardInterInteractionHandler = packageDetailsPageState.getFlightCardInterInteractionHandler();
        if (flightCardInterInteractionHandler != null) {
            flightCardInterInteractionHandler.handleFlightCardInteraction(it, context, interfaceC74590v, c20520z, new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.flight.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoadFlightContainerKt.LoadFlightContainer$lambda$7$lambda$6$lambda$5$lambda$4(function1, packageDetailsPageState, (FlightCardCallbackEvents) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadFlightContainer$lambda$7$lambda$6$lambda$5$lambda$4(Function1 function1, PackageDetailsPageState packageDetailsPageState, FlightCardCallbackEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof FlightCardCallbackEvents.ChangeFlightButtonClick) {
            FlightCardCallbackEvents.ChangeFlightButtonClick changeFlightButtonClick = (FlightCardCallbackEvents.ChangeFlightButtonClick) event;
            function1.invoke(new PackageDetailsPageEvent.ChangeFlightButtonAction(changeFlightButtonClick.getFlightAction(), changeFlightButtonClick.getIsInbound()));
        } else if (event instanceof FlightCardCallbackEvents.ChangeFareSheetAction) {
            handleFareSheetAction(((FlightCardCallbackEvents.ChangeFareSheetAction) event).getFlightsAction(), packageDetailsPageState, function1);
        } else if (!(event instanceof FlightCardCallbackEvents.FlightDetailClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadFlightContainer$lambda$8(Modifier modifier, PackageDetailsPageState packageDetailsPageState, FlightSearchCriteriaInput flightSearchCriteriaInput, ShoppingPathPrimers shoppingPathPrimers, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LoadFlightContainer(modifier, packageDetailsPageState, flightSearchCriteriaInput, shoppingPathPrimers, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final List<FlightsTravelerDetailsInput> getTravellersDetails(@NotNull List<ShoppingPathPrimers.FlightPrimers.TravelerDetails> travelerDetails) {
        String rawValue;
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        List<ShoppingPathPrimers.FlightPrimers.TravelerDetails> list = travelerDetails;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ShoppingPathPrimers.FlightPrimers.TravelerDetails travelerDetails2 : list) {
            AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(travelerDetails2.getAges());
            int count = travelerDetails2.getCount();
            fp3 type = travelerDetails2.getType();
            if (type == null || (rawValue = type.getRawValue()) == null) {
                rawValue = td1.f201457k.getRawValue();
            }
            arrayList.add(new FlightsTravelerDetailsInput(abstractC46506w0M146519c, count, td1.valueOf(rawValue)));
        }
        return arrayList;
    }

    public static final void handleFareSheetAction(@NotNull AbstractC24049c.FlightsSelectionAction flightsAction, @NotNull PackageDetailsPageState state, @NotNull Function1<? super PackageDetailsPageEvent, Unit> detailsPageAction) {
        FlightNaturalKeyInput flightNaturalKeyInput;
        ShoppingPathPrimers.FlightPrimers flightPrimers;
        FlightNaturalKey naturalKey;
        Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(detailsPageAction, "detailsPageAction");
        ShoppingPathPrimers shoppingPathPrimers = state.getShoppingPathPrimers();
        if (shoppingPathPrimers == null || (flightPrimers = shoppingPathPrimers.getFlightPrimers()) == null || (naturalKey = flightPrimers.getNaturalKey()) == null) {
            flightNaturalKeyInput = null;
        } else {
            FlightsSelectionActionFragment flightsSelectionAction = flightsAction.getFlightsSelectionAction();
            flightNaturalKeyInput = new FlightNaturalKeyInput(null, null, String.valueOf(flightsSelectionAction != null ? flightsSelectionAction.getValue() : null), naturalKey.getProductToken(), toTravelerInputType(naturalKey.getTravelers()), 3, null);
        }
        ShoppingPathPrimers shoppingPathPrimers2 = state.getShoppingPathPrimers();
        detailsPageAction.invoke(new PackageDetailsPageEvent.FareSheetButtonAction(String.valueOf(shoppingPathPrimers2 != null ? shoppingPathPrimers2.getSessionId() : null), flightNaturalKeyInput));
    }

    @NotNull
    public static final List<FlightsJourneyCriteriaInput> toFlightsJourneyCriteriaInput(List<ShoppingPathPrimers.FlightPrimers.JourneyCriteria> list, @NotNull FlightSearchCriteriaInput searchCriteriaInput) {
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        if (list == null) {
            return searchCriteriaInput.getPrimary().m149097a();
        }
        ArrayList arrayList = new ArrayList();
        for (ShoppingPathPrimers.FlightPrimers.JourneyCriteria journeyCriteria : list) {
            Date departureDate = journeyCriteria.getDepartureDate();
            FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = null;
            DateInput dateInput = departureDate != null ? PackagesGraphQLExtensions.INSTANCE.toDateInput(departureDate) : null;
            if (dateInput != null) {
                AbstractC46506w0 abstractC46506w0 = AbstractC46506w0.a.f186573b;
                String destination = journeyCriteria.getDestination();
                String str = destination == null ? "" : destination;
                t11 cabinClass = journeyCriteria.getCabinClass();
                AbstractC46506w0 present = cabinClass != null ? new AbstractC46506w0.Present(cabinClass) : abstractC46506w0;
                String origin = journeyCriteria.getOrigin();
                flightsJourneyCriteriaInput = new FlightsJourneyCriteriaInput(abstractC46506w0, dateInput, str, abstractC46506w0, present, origin == null ? "" : origin, abstractC46506w0);
            }
            if (flightsJourneyCriteriaInput != null) {
                arrayList.add(flightsJourneyCriteriaInput);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final List<TravelerDetailsInput> toTravelerInputType(@NotNull List<Traveler> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Traveler> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (Traveler traveler : list2) {
            arrayList.add(new TravelerDetailsInput(new AbstractC46506w0.Present(traveler.getAge()), traveler.getType()));
        }
        return arrayList;
    }
}
