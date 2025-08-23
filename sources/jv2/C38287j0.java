package jv2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.avatar.EGDSAvatarGroupKt;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qr1.C62963h;
import ra0.SharedUIAndroid_TripManageParticipantsQuery;
import rq2.C65876c;
import rt2.C65974h;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUISheetToolbar;
import t50.TripsUITertiaryButton;
import ta0.TripsUIAvatarGroup;
import ta0.TripsUIAvatarGroupItem;
import ta0.TripsUIInviteToTripSheetPrimer;
import ta0.TripsUIManageParticipantsSheet;
import ta0.TripsUIManageParticipantsSheetToolbar;
import ta0.TripsUIManageParticipantsSuccessResponse;
import ta0.TripsUIOpenInviteToTripSheetButton;
import ta0.TripsUIOpenManageParticipantsSheetAction;
import ta0.TripsUIParticipantsAvatarGroup;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vv2.C78447g;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xb3.AbstractC82436f;
import xv2.C84037a;

/* compiled from: TripsUIManageParticipantsView.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a9\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!\"\u001a\u0010$\u001a\u0004\u0018\u00010\n*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u001a\u0010'\u001a\u0004\u0018\u00010\u0013*\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006+²\u0006\u000e\u0010)\u001a\u00020(8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010*\u001a\u00020(8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lra0/a$b;", "state", "Lkotlin/Function1;", "", "", "onError", "l", "(Ln0/d3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lta0/y0;", ReqResponseLog.KEY_RESPONSE, "C", "(Lta0/y0;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "Lta0/y0$b;", "avatars", "n", "(Lta0/y0$b;Landroidx/compose/runtime/a;I)V", "", "tripId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "E", "(Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "Lta0/a;", "", "Lub3/c;", "I", "(Lta0/a;)Ljava/util/List;", "H", "(Lra0/a$b;)Lta0/y0;", "tripsUIManageParticipantsSuccessResponse", "G", "(Lta0/y0;)Ljava/lang/String;", MJExtensionShareKt.SHARE_TRIP_TRIPID, "", "loadShareData", "showSheet", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jv2.j0 */
/* loaded from: classes2.dex */
public final class C38287j0 {
    /* renamed from: A */
    public static final Unit m114586A(InterfaceC53449i1 interfaceC53449i1) {
        m114618x(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m114587B(TripsUIManageParticipantsSuccessResponse tripsUIManageParticipantsSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114616v(tripsUIManageParticipantsSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m114588C(final TripsUIManageParticipantsSuccessResponse tripsUIManageParticipantsSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-453025413);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIManageParticipantsSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-453025413, i15, -1, "com.eg.shareduicomponents.trips.participants.TripsUIManageParticipantsResponse (TripsUIManageParticipantsView.kt:154)");
            }
            if (tripsUIManageParticipantsSuccessResponse != null) {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "TripsUIManageParticipantsView");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                m114608n(tripsUIManageParticipantsSuccessResponse.getParticipantAvatars(), interfaceC3048aMo12172C, 0);
                m114616v(tripsUIManageParticipantsSuccessResponse, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38287j0.m114589D(tripsUIManageParticipantsSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m114589D(TripsUIManageParticipantsSuccessResponse tripsUIManageParticipantsSuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114588C(tripsUIManageParticipantsSuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m114590E(@NotNull String tripId, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripManageParticipantsQuery(tripId, C66892f0.m209689n().contextInput()), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: F */
    public static /* synthetic */ void m114591F(String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 8) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m114590E(str, enumC81214a, enumC76865f, abstractC78634e);
    }

    /* renamed from: G */
    public static final String m114592G(TripsUIManageParticipantsSuccessResponse tripsUIManageParticipantsSuccessResponse) {
        TripsUIOpenInviteToTripSheetButton.Primer primer;
        TripsUIInviteToTripSheetPrimer tripsUIInviteToTripSheetPrimer;
        TripsUIOpenInviteToTripSheetButton tripsUIOpenInviteToTripSheetButton = tripsUIManageParticipantsSuccessResponse.getButton().getTripsUIInviteToTripButton().getTripsUIOpenInviteToTripSheetButton();
        if (tripsUIOpenInviteToTripSheetButton == null || (primer = tripsUIOpenInviteToTripSheetButton.getPrimer()) == null || (tripsUIInviteToTripSheetPrimer = primer.getTripsUIInviteToTripSheetPrimer()) == null) {
            return null;
        }
        return tripsUIInviteToTripSheetPrimer.getTripId();
    }

    /* renamed from: H */
    public static final TripsUIManageParticipantsSuccessResponse m114593H(SharedUIAndroid_TripManageParticipantsQuery.Data data) {
        return data.getTripManageParticipants().getTripsUIManageParticipantsResponse().getTripsUIManageParticipantsSuccessResponse();
    }

    /* renamed from: I */
    public static final List<AbstractC75423c> m114594I(TripsUIAvatarGroup tripsUIAvatarGroup) {
        List<TripsUIAvatarGroup.Item> listM224584a = tripsUIAvatarGroup.m224584a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM224584a, 10));
        Iterator<T> it = listM224584a.iterator();
        while (it.hasNext()) {
            TripsUIAvatarGroupItem tripsUIAvatarGroupItem = ((TripsUIAvatarGroup.Item) it.next()).getTripsUIAvatarGroupItem();
            arrayList.add(tripsUIAvatarGroupItem.getTripsUIIconAvatarGroupItem() != null ? new AbstractC75423c.a(Integer.parseInt(tripsUIAvatarGroupItem.getTripsUIIconAvatarGroupItem().getIcon().getIconFragment().getId()), tripsUIAvatarGroupItem.getTripsUIIconAvatarGroupItem().getIcon().getIconFragment().getDescription()) : tripsUIAvatarGroupItem.getTripsUIImageAvatarGroupItem() != null ? new AbstractC75423c.b(new AbstractC62206h.Remote(tripsUIAvatarGroupItem.getTripsUIImageAvatarGroupItem().getImage().getImage().m120543g(), false, null, false, 14, null), tripsUIAvatarGroupItem.getTripsUIImageAvatarGroupItem().getImage().getImage().m120541e()) : tripsUIAvatarGroupItem.getTripsUITextAvatarGroupItem() != null ? new AbstractC75423c.c(tripsUIAvatarGroupItem.getTripsUITextAvatarGroupItem().getText()) : new AbstractC75423c.c(""));
        }
        return arrayList;
    }

    /* renamed from: l */
    public static final void m114606l(@NotNull InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripManageParticipantsQuery.Data>> state, final Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripManageParticipantsQuery.Data>> interfaceC53426d3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1490299107);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53426d3 = state;
        } else {
            if (i17 != 0) {
                function3 = C38268a.f147900a.m114561a();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1490299107, i16, -1, "com.eg.shareduicomponents.trips.participants.TripsManageParticipantsView (TripsUIManageParticipantsView.kt:67)");
            }
            interfaceC53426d3 = state;
            C78447g.m246320g(interfaceC53426d3, "SharedUIAndroid_TripManageParticipantsQuery", null, interfaceC3048aMo12172C, (i16 & 14) | 48, 4);
            AbstractC76863d<SharedUIAndroid_TripManageParticipantsQuery.Data> value = interfaceC53426d3.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-2034328544);
                m114588C(m114593H((SharedUIAndroid_TripManageParticipantsQuery.Data) ((AbstractC76863d.Success) value).mo240752a()), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-619807101);
                function3.invoke(((AbstractC76863d.Error) value).getThrowable(), interfaceC3048aMo12172C, Integer.valueOf(i16 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Loading)) {
                    interfaceC3048aMo12172C.mo12271u(-619814749);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-2034095114);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38287j0.m114607m(interfaceC53426d3, function3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m114607m(InterfaceC53426d3 interfaceC53426d3, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114606l(interfaceC53426d3, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m114608n(final TripsUIManageParticipantsSuccessResponse.ParticipantAvatars participantAvatars, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String accessibility;
        TripsUIOpenManageParticipantsSheetAction.Sheet sheet;
        TripsUIManageParticipantsSheet tripsUIManageParticipantsSheet;
        TripsUIManageParticipantsSheet.Toolbar toolbar;
        TripsUIManageParticipantsSheetToolbar tripsUIManageParticipantsSheetToolbar;
        TripsUIManageParticipantsSheetToolbar.Toolbar toolbar2;
        TripsUISheetToolbar tripsUISheetToolbar;
        TripsUISheetToolbar.CloseAnalytics closeAnalytics;
        TripsUIOpenManageParticipantsSheetAction.Analytics analytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1393278110);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(participantAvatars) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1393278110, i15, -1, "com.eg.shareduicomponents.trips.participants.TripsUIManageParticipantsAvatars (TripsUIManageParticipantsView.kt:217)");
            }
            TripsUIParticipantsAvatarGroup tripsUIParticipantsAvatarGroup = participantAvatars.getTripsUIParticipantsAvatars().getTripsUIParticipantsAvatarGroup();
            if (tripsUIParticipantsAvatarGroup != null) {
                interfaceC3048aMo12172C.mo12271u(2133039234);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                ClientSideAnalytics clientSideAnalytics = null;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
                TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction = tripsUIParticipantsAvatarGroup.getManageParticipantsAction().getTripsUIOpenManageParticipantsSheetAction();
                final ClientSideAnalytics clientSideAnalytics2 = (tripsUIOpenManageParticipantsSheetAction == null || (analytics = tripsUIOpenManageParticipantsSheetAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
                TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction2 = tripsUIParticipantsAvatarGroup.getManageParticipantsAction().getTripsUIOpenManageParticipantsSheetAction();
                if (tripsUIOpenManageParticipantsSheetAction2 != null && (sheet = tripsUIOpenManageParticipantsSheetAction2.getSheet()) != null && (tripsUIManageParticipantsSheet = sheet.getTripsUIManageParticipantsSheet()) != null && (toolbar = tripsUIManageParticipantsSheet.getToolbar()) != null && (tripsUIManageParticipantsSheetToolbar = toolbar.getTripsUIManageParticipantsSheetToolbar()) != null && (toolbar2 = tripsUIManageParticipantsSheetToolbar.getToolbar()) != null && (tripsUISheetToolbar = toolbar2.getTripsUISheetToolbar()) != null && (closeAnalytics = tripsUISheetToolbar.getCloseAnalytics()) != null) {
                    clientSideAnalytics = closeAnalytics.getClientSideAnalytics();
                }
                ClientSideAnalytics clientSideAnalytics3 = clientSideAnalytics;
                TripsUIAvatarGroup tripsUIAvatarGroup = tripsUIParticipantsAvatarGroup.getAvatarGroup().getTripsUIAvatarGroup();
                TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction3 = tripsUIParticipantsAvatarGroup.getManageParticipantsAction().getTripsUIOpenManageParticipantsSheetAction();
                final List<AbstractC75423c> listM114594I = m114594I(tripsUIAvatarGroup);
                int iMin = Math.min(listM114594I.size(), 4);
                StringBuilder sb4 = new StringBuilder();
                TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction4 = tripsUIParticipantsAvatarGroup.getManageParticipantsAction().getTripsUIOpenManageParticipantsSheetAction();
                if (tripsUIOpenManageParticipantsSheetAction4 != null && (accessibility = tripsUIOpenManageParticipantsSheetAction4.getAccessibility()) != null) {
                    sb4.append(accessibility);
                    sb4.append("\n");
                }
                final String string = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsUIManageParticipantsAvatarButton");
                interfaceC3048aMo12172C.mo12271u(2133079144);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string) | interfaceC3048aMo12172C.mo12203Q(listM114594I);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: jv2.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38287j0.m114611q(string, listM114594I, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2);
                interfaceC3048aMo12172C.mo12271u(2133098637);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics2) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: jv2.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38287j0.m114613s(clientSideAnalytics2, interfaceC74590vM234673a, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSAvatarGroupKt.m45689a(listM114594I, EnumC75422b.f305395k, C2258n.m8471d(modifierM241495c, false, null, null, (Function0) objMo12199O3, 7, null), iMin, null, interfaceC3048aMo12172C, 48, 16);
                interfaceC3048aMo12172C.mo12271u(-1574269044);
                if (m114609o(interfaceC53449i1) && tripsUIOpenManageParticipantsSheetAction3 != null) {
                    interfaceC3048aMo12172C.mo12271u(2133112053);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: jv2.d0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C38287j0.m114614t(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C38301x.m114653j(tripsUIOpenManageParticipantsSheetAction3, clientSideAnalytics3, (Function0) objMo12199O4, interfaceC3048aMo12172C, 384);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38287j0.m114615u(participantAvatars, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final boolean m114609o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final void m114610p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m114611q(String str, List list, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241598D0(clearAndSetSemantics, true);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(clearAndSetSemantics, str + CollectionsKt.m123302E0(list, null, null, null, 0, null, new Function1() { // from class: jv2.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38287j0.m114612r((AbstractC75423c) obj);
            }
        }, 31, null));
        C77035t.m241593B(clearAndSetSemantics, null, null, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final CharSequence m114612r(AbstractC75423c avatarType) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        if (avatarType instanceof AbstractC75423c.a) {
            return ((AbstractC75423c.a) avatarType).getContentDescription();
        }
        if (avatarType instanceof AbstractC75423c.b) {
            return ((AbstractC75423c.b) avatarType).getContentDescription();
        }
        if (avatarType instanceof AbstractC75423c.c) {
            return ((AbstractC75423c.c) avatarType).getText();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: s */
    public static final Unit m114613s(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        m114610p(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m114614t(InterfaceC53449i1 interfaceC53449i1) {
        m114610p(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m114615u(TripsUIManageParticipantsSuccessResponse.ParticipantAvatars participantAvatars, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114608n(participantAvatars, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m114616v(final TripsUIManageParticipantsSuccessResponse tripsUIManageParticipantsSuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        String strM114592G;
        Icon icon;
        TripsUIOpenInviteToTripSheetButton.Button button;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1665723114);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIManageParticipantsSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1665723114, i15, -1, "com.eg.shareduicomponents.trips.participants.TripsUIManageParticipantsButton (TripsUIManageParticipantsView.kt:172)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            TripsUIOpenInviteToTripSheetButton tripsUIOpenInviteToTripSheetButton = tripsUIManageParticipantsSuccessResponse.getButton().getTripsUIInviteToTripButton().getTripsUIOpenInviteToTripSheetButton();
            TripsUITertiaryButton tripsUITertiaryButton = (tripsUIOpenInviteToTripSheetButton == null || (button = tripsUIOpenInviteToTripSheetButton.getButton()) == null) ? null : button.getTripsUITertiaryButton();
            interfaceC3048aMo12172C.mo12271u(-1837482579);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1837480548);
            if (tripsUITertiaryButton != null) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsUIManageParticipantsButton");
                TripsUIButton.Icon icon2 = tripsUITertiaryButton.getTripsUIButton().getIcon();
                String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
                interfaceC3048aMo12172C.mo12271u(-1837476508);
                Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
                interfaceC3048aMo12172C.mo12262r();
                AbstractC82436f leading = numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), tripsUITertiaryButton.getTripsUIButton().getIcon().getIcon().getDescription()) : AbstractC82436f.d.f340245d;
                interfaceC3048aMo12172C.mo12271u(-1837466722);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: jv2.f0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38287j0.m114619y(interfaceC74590vM234673a, interfaceC53449i1, (UisPrimeClientSideAnalytics) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C65974h.m207028k(tripsUITertiaryButton, modifierM15206a, null, null, leading, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48, 6);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (!m114617w(interfaceC53449i1) || (strM114592G = m114592G(tripsUIManageParticipantsSuccessResponse)) == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                xx1 xx1Var = xx1.f206411o;
                sk3 sk3Var = sk3.f200872o;
                AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                AbstractC46506w0.Present presentM146518b = companion2.m146518b("app.Trip.Overview");
                ShareDestinationContextInput shareDestinationContextInput = new ShareDestinationContextInput(null, null, null, null, null, companion2.m146518b(strM114592G), 31, null);
                interfaceC3048aMo12172C.mo12271u(1575436908);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: jv2.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38287j0.m114620z();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1575438215);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: jv2.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C38287j0.m114586A(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C65876c.m206783b(xx1Var, shareDestinationContextInput, null, sk3Var, presentM146518b, null, null, null, null, null, false, null, null, null, null, function0, (Function0) objMo12199O4, interfaceC3048a2, 3078, 1794048, 16356);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38287j0.m114587B(tripsUIManageParticipantsSuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final boolean m114617w(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m114618x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final Unit m114619y(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        if (uisPrimeClientSideAnalytics != null) {
            C84037a.m264407d(interfaceC74590v, uisPrimeClientSideAnalytics, null, null, 6, null);
        }
        m114618x(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m114620z() {
        return Unit.f159932a;
    }
}
