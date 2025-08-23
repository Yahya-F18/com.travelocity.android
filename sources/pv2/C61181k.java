package pv2;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import dd3.AbstractC21638a;
import dd3.AbstractC21640c;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import ex2.AbstractC25960k;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import jk3.C37047j;
import jk3.InterfaceC37044g;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.TripsUIRideShareLocationInput;
import md0.um0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import mo0.LocationSharingSelected;
import org.jetbrains.annotations.NotNull;
import ot2.C58350p;
import qq1.C62931l;
import qv2.EnumC63245b;
import qv2.EnumC63246c;
import rv2.C66084a;
import sv2.C70029c;
import t80.SharedUIAndroid_TripItemRideShareSummaryQuery;
import tz2.InterfaceC74590v;
import ut2.C76442d;
import uz2.AbstractC76863d;
import v80.TripsUITripItemRideShareSummaryResponse;

/* compiled from: RideShareSummaryComponent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001aQ\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lt80/c$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lma/w0;", "Lmd0/ak4;", "pickupLocation", "dropoffLocation", "", "j", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lma/w0;Lma/w0;Landroidx/compose/runtime/a;II)V", "Lv80/r0;", OTUXParamsKeys.OT_UX_SUMMARY, "initialPickup", "initialDropOff", "l", "(Landroidx/compose/ui/Modifier;Lv80/r0;Lmd0/ak4;Lmd0/ak4;Landroidx/compose/runtime/a;II)V", "u", "(Landroidx/compose/ui/Modifier;Lv80/r0;Landroidx/compose/runtime/a;II)V", "s", "(Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pv2.k */
/* loaded from: classes2.dex */
public final class C61181k {

    /* compiled from: RideShareSummaryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv2.k$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, C70029c.class, "handleSwapperClicked", "handleSwapperClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C70029c) this.receiver).m218524z3();
        }
    }

    /* compiled from: RideShareSummaryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pv2.k$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<EnumC63246c, Unit> {
        public b(Object obj) {
            super(1, obj, C70029c.class, "handleInputFieldClicked", "handleInputFieldClicked(Lcom/eg/shareduicomponents/trips/rideshare/summary/data/InputField;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC63246c enumC63246c) {
            m191132r(enumC63246c);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m191132r(EnumC63246c p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C70029c) this.receiver).m218522w3(p04);
        }
    }

    /* renamed from: j */
    public static final void m191119j(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemRideShareSummaryQuery.Data>> state, Modifier modifier, AbstractC46506w0<TripsUIRideShareLocationInput> abstractC46506w0, AbstractC46506w0<TripsUIRideShareLocationInput> abstractC46506w02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final AbstractC46506w0<TripsUIRideShareLocationInput> abstractC46506w03;
        AbstractC46506w0<TripsUIRideShareLocationInput> abstractC46506w04;
        Modifier modifier2;
        final AbstractC46506w0<TripsUIRideShareLocationInput> abstractC46506w05;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1279144051);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= ((i15 & 4) == 0 && interfaceC3048aMo12172C.mo12203Q(abstractC46506w0)) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            if ((i15 & 8) == 0) {
                abstractC46506w03 = abstractC46506w02;
                int i18 = interfaceC3048aMo12172C.mo12203Q(abstractC46506w03) ? 2048 : 1024;
                i16 |= i18;
            } else {
                abstractC46506w03 = abstractC46506w02;
            }
            i16 |= i18;
        } else {
            abstractC46506w03 = abstractC46506w02;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            abstractC46506w05 = abstractC46506w0;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if (i17 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i15 & 4) != 0) {
                    abstractC46506w04 = AbstractC46506w0.a.f186573b;
                    i16 &= -897;
                } else {
                    abstractC46506w04 = abstractC46506w0;
                }
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                    modifier2 = modifier;
                    abstractC46506w03 = AbstractC46506w0.a.f186573b;
                } else {
                    modifier2 = modifier;
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                }
                modifier2 = modifier;
                abstractC46506w04 = abstractC46506w0;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1279144051, i16, -1, "com.eg.shareduicomponents.trips.rideshare.summary.RideShareSummaryComponent (RideShareSummaryComponent.kt:62)");
            }
            AbstractC76863d<SharedUIAndroid_TripItemRideShareSummaryQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-6250310);
                m191128s(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-6156318);
                m191121l(modifier2, ((SharedUIAndroid_TripItemRideShareSummaryQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getTripItemRideShare().getSummary().getTripsUITripItemRideShareSummaryResponse(), abstractC46506w04.m146515a(), abstractC46506w03.m146515a(), interfaceC3048aMo12172C, (i16 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-1108581941);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-5893562);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            abstractC46506w05 = abstractC46506w04;
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pv2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61181k.m191120k(state, modifier3, abstractC46506w05, abstractC46506w03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m191120k(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191119j(interfaceC53426d3, modifier, abstractC46506w0, abstractC46506w02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191121l(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final v80.TripsUITripItemRideShareSummaryResponse r28, md0.TripsUIRideShareLocationInput r29, md0.TripsUIRideShareLocationInput r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pv2.C61181k.m191121l(androidx.compose.ui.Modifier, v80.r0, md0.ak4, md0.ak4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m191122m(C70029c c70029c, EnumC63245b enumC63245b, C76442d c76442d, final InterfaceC37044g interfaceC37044g, AbstractC25960k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c70029c.m218511A3(it, enumC63245b, c76442d, C37047j.m110685f(interfaceC37044g.getStatus()), new Function0() { // from class: pv2.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C61181k.m191123n(interfaceC37044g);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m191123n(InterfaceC37044g interfaceC37044g) {
        interfaceC37044g.mo110667a();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m191124o(InterfaceC37044g interfaceC37044g, TripsUITripItemRideShareSummaryResponse.RequestLocation requestLocation, InterfaceC74590v interfaceC74590v) {
        interfaceC37044g.mo110667a();
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM207302a = C66084a.m207302a(requestLocation);
        if (tripsUIClickstreamAnalyticsM207302a != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C66084a.m207306e(tripsUIClickstreamAnalyticsM207302a), null, 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m191125p(Modifier modifier, TripsUITripItemRideShareSummaryResponse tripsUITripItemRideShareSummaryResponse, TripsUIRideShareLocationInput tripsUIRideShareLocationInput, TripsUIRideShareLocationInput tripsUIRideShareLocationInput2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191121l(modifier, tripsUITripItemRideShareSummaryResponse, tripsUIRideShareLocationInput, tripsUIRideShareLocationInput2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m191126q(TripsUITripItemRideShareSummaryResponse tripsUITripItemRideShareSummaryResponse, Context context, C70029c c70029c, C76442d c76442d, InterfaceC74590v interfaceC74590v, boolean z14) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM207302a;
        LocationSharingSelected locationSharingSelectedM207307f;
        if (z14) {
            TripsUITripItemRideShareSummaryResponse.RequestLocation requestLocation = tripsUITripItemRideShareSummaryResponse.getRequestLocation();
            if (requestLocation != null && (tripsUIClickstreamAnalyticsM207302a = C66084a.m207302a(requestLocation)) != null && (locationSharingSelectedM207307f = C66084a.m207307f(tripsUIClickstreamAnalyticsM207302a, C58350p.m182602a(context))) != null) {
                InterfaceC74590v.a.m234668b(interfaceC74590v, locationSharingSelectedM207307f, null, 2, null);
            }
            c70029c.m218523x3(c76442d);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final String m191127r(Context context, int i14) {
        String string = context.getString(i14);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: s */
    public static final void m191128s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1790397934);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1790397934, i14, -1, "com.eg.shareduicomponents.trips.rideshare.summary.RideShareSummaryComponentLoader (RideShareSummaryComponent.kt:169)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "RideShareShareSummaryLoader");
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC21644g.b.Primary primary = new AbstractC21644g.b.Primary(new AbstractC21641d.FromTypography(AbstractC52077e.f.f208203b));
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            AbstractC21640c.Rounded rounded = new AbstractC21640c.Rounded(c18518c.m48361g1(interfaceC3048aMo12172C, i15), null);
            C61171a c61171a = C61171a.f243329a;
            Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3M191102a = c61171a.m191102a();
            int i16 = (AbstractC21644g.b.Primary.f74855d << 3) | 100663302;
            int i17 = AbstractC21640c.Rounded.f74835c;
            C18449p0.m46232b(false, primary, null, 0, false, null, rounded, null, function3M191102a, interfaceC3048aMo12172C, i16 | (i17 << 18), 188);
            C18449p0.m46232b(false, new AbstractC21644g.b.Secondary(new AbstractC21641d.FromText(new AbstractC52073a.c(null, null, 0, null, 15, null))), C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null), 0, false, null, new AbstractC21640c.Rounded(c18518c.m48361g1(interfaceC3048aMo12172C, i15), null), null, c61171a.m191103b(), interfaceC3048aMo12172C, (AbstractC21644g.b.Secondary.f74857d << 3) | 100663302 | (i17 << 18), 184);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48444q4(interfaceC3048aMo12172C, i15));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC21644g.a aVar = AbstractC21644g.a.f74852b;
            AbstractC21638a.FillMaximumSize fillMaximumSize = new AbstractC21638a.FillMaximumSize(0.0f, 1, null);
            AbstractC21640c.Rounded rounded2 = new AbstractC21640c.Rounded(c18518c.m48361g1(interfaceC3048aMo12172C, i15), null);
            Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3M191104c = c61171a.m191104c();
            int i18 = AbstractC21644g.a.f74853c;
            int i19 = AbstractC21638a.FillMaximumSize.f74825b;
            C18449p0.m46232b(false, aVar, null, 0, false, null, rounded2, fillMaximumSize, function3M191104c, interfaceC3048aMo12172C, (i18 << 3) | 100663302 | (i17 << 18) | (i19 << 21), 60);
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            Modifier modifierM7574i2 = C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48444q4(interfaceC3048aMo12172C, i15));
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C18449p0.m46232b(false, aVar, null, 0, false, null, new AbstractC21640c.Rounded(c18518c.m48361g1(interfaceC3048aMo12172C, i15), null), new AbstractC21638a.FillMaximumSize(0.0f, 1, null), c61171a.m191105d(), interfaceC3048aMo12172C, (i18 << 3) | 100663302 | (i17 << 18) | (i19 << 21), 60);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pv2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61181k.m191129t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m191129t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191128s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m191130u(Modifier modifier, @NotNull final TripsUITripItemRideShareSummaryResponse summary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(summary, "summary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(405981686);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(summary) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(405981686, i16, -1, "com.eg.shareduicomponents.trips.rideshare.summary.RideShareSummaryContent (RideShareSummaryComponent.kt:146)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "RideShareShareSummaryContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUITripItemRideShareSummaryResponse.Badge badge = summary.getBadge();
            EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
            interfaceC3048aMo12172C.mo12271u(97300269);
            if (egdsStandardBadge != null) {
                C35325f.m105605c(null, egdsStandardBadge, null, interfaceC3048aMo12172C, 0, 5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C62931l.m195906b(C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), new EgdsHeading(summary.getPrimary(), um0.f202303j), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            String secondary = summary.getSecondary();
            interfaceC3048aMo12172C.mo12271u(97310576);
            if (secondary != null) {
                C18465v0.m46468a(secondary, new AbstractC52073a.d(null, null, 0, null, 15, null), C1998d1.m7352o(companion2, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pv2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61181k.m191131v(modifier3, summary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m191131v(Modifier modifier, TripsUITripItemRideShareSummaryResponse tripsUITripItemRideShareSummaryResponse, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191130u(modifier, tripsUITripItemRideShareSummaryResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
