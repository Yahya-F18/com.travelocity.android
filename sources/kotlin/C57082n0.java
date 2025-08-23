package kotlin;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29275d;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C57082n0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43219h;
import l72.InterfaceC43220i;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterBookingViewQuery;
import p658v0.C76975c;
import p72.C59687k;
import re.EgdsButtonFragment;
import re.UiTertiaryButtonFragment;
import uz2.AbstractC76863d;
import za3.C87006f;

/* compiled from: HelpCenterTripBookingDetailsView.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001ak\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/i$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "showTripBookingDetails", "", "tripName", "timePeriod", "", "d", "(Ln0/d3;Landroidx/compose/ui/Modifier;Ll72/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.n0 */
/* loaded from: classes19.dex */
public final class C57082n0 {

    /* compiled from: HelpCenterTripBookingDetailsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o72.n0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226220d;

        /* renamed from: e */
        public final /* synthetic */ String f226221e;

        /* renamed from: f */
        public final /* synthetic */ String f226222f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC43220i f226223g;

        /* renamed from: h */
        public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226224h;

        /* renamed from: i */
        public final /* synthetic */ HelpCenterBookingViewQuery.HelpCenterBookingView f226225i;

        /* renamed from: j */
        public final /* synthetic */ String f226226j;

        /* renamed from: k */
        public final /* synthetic */ Modifier f226227k;

        /* compiled from: HelpCenterTripBookingDetailsView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o72.n0$a$a, reason: collision with other inner class name */
        public static final class C90025a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226228d;

            /* renamed from: e */
            public final /* synthetic */ String f226229e;

            /* renamed from: f */
            public final /* synthetic */ String f226230f;

            /* JADX WARN: Multi-variable type inference failed */
            public C90025a(Function0<? extends InterfaceC53449i1<Boolean>> function0, String str, String str2) {
                this.f226228d = function0;
                this.f226229e = str;
                this.f226230f = str2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m177950h(Function0 function0) {
                ((InterfaceC53449i1) function0.invoke()).setValue(Boolean.FALSE);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m177951g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1901861320, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsView.<anonymous>.<anonymous> (HelpCenterTripBookingDetailsView.kt:57)");
                }
                EnumC54975x enumC54975x = EnumC54975x.f217496e;
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                interfaceC3048a.mo12271u(-822416003);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f226228d);
                final Function0<InterfaceC53449i1<Boolean>> function0 = this.f226228d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o72.m0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57082n0.a.C90025a.m177950h(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O, 14, null), new EGDSToolBarTitleItem(this.f226229e, this.f226230f, null, 4, null), null, 8, null), null, null, interfaceC3048a, 0, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m177951g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: HelpCenterTripBookingDetailsView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o72.n0$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC43220i f226231d;

            /* renamed from: e */
            public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226232e;

            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC43220i interfaceC43220i, Function0<? extends InterfaceC53449i1<Boolean>> function0) {
                this.f226231d = interfaceC43220i;
                this.f226232e = function0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m177953h(InterfaceC43220i interfaceC43220i, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                interfaceC43220i.handle(new InterfaceC43219h.Redirect(it, null, 2, null));
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m177954g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(485869093, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsView.<anonymous>.<anonymous> (HelpCenterTripBookingDetailsView.kt:69)");
                }
                interfaceC3048a.mo12271u(-822401831);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f226231d);
                final InterfaceC43220i interfaceC43220i = this.f226231d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: o72.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C57082n0.a.b.m177953h(interfaceC43220i, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C59687k.m186618b(null, null, null, null, false, null, null, null, (Function1) objMo12199O, null, this.f226232e.invoke().getValue().booleanValue(), interfaceC3048a, 805306368, 0, SuggestionResultType.REGION);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m177954g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: HelpCenterTripBookingDetailsView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o72.n0$a$c */
        public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ HelpCenterBookingViewQuery.HelpCenterBookingView f226233d;

            /* renamed from: e */
            public final /* synthetic */ String f226234e;

            /* renamed from: f */
            public final /* synthetic */ Modifier f226235f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC43220i f226236g;

            /* renamed from: h */
            public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226237h;

            /* JADX WARN: Multi-variable type inference failed */
            public c(HelpCenterBookingViewQuery.HelpCenterBookingView helpCenterBookingView, String str, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0<? extends InterfaceC53449i1<Boolean>> function0) {
                this.f226233d = helpCenterBookingView;
                this.f226234e = str;
                this.f226235f = modifier;
                this.f226236g = interfaceC43220i;
                this.f226237h = function0;
            }

            /* renamed from: a */
            public final void m177955a(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(padding, "padding");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(723208431, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsView.<anonymous>.<anonymous> (HelpCenterTripBookingDetailsView.kt:76)");
                }
                C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
                InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 10, null), 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
                HelpCenterBookingViewQuery.HelpCenterBookingView helpCenterBookingView = this.f226233d;
                String str = this.f226234e;
                Modifier modifier = this.f226235f;
                InterfaceC43220i interfaceC43220i = this.f226236g;
                Function0<InterfaceC53449i1<Boolean>> function0 = this.f226237h;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, bVarM12808k, interfaceC3048a, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                List<HelpCenterBookingViewQuery.TripBooking> listM113896d = helpCenterBookingView.m113896d();
                interfaceC3048a.mo12271u(-1833654120);
                if (listM113896d != null) {
                    Iterator<T> it = listM113896d.iterator();
                    while (it.hasNext()) {
                        C57055e0.m177876e(modifier, C41062e.m123518e((HelpCenterBookingViewQuery.TripBooking) it.next()), interfaceC43220i, function0, interfaceC3048a, 0);
                    }
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1833645289);
                if (str != null) {
                    C57051d.m177859c(str, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m177955a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends InterfaceC53449i1<Boolean>> function0, String str, String str2, InterfaceC43220i interfaceC43220i, Function0<? extends InterfaceC53449i1<Boolean>> function02, HelpCenterBookingViewQuery.HelpCenterBookingView helpCenterBookingView, String str3, Modifier modifier) {
            this.f226220d = function0;
            this.f226221e = str;
            this.f226222f = str2;
            this.f226223g = interfaceC43220i;
            this.f226224h = function02;
            this.f226225i = helpCenterBookingView;
            this.f226226j = str3;
            this.f226227k = modifier;
        }

        /* renamed from: a */
        public final void m177948a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1795380755, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsView.<anonymous> (HelpCenterTripBookingDetailsView.kt:55)");
            }
            C2821u2.m11207a(null, null, C76975c.m241308e(1901861320, true, new C90025a(this.f226220d, this.f226221e, this.f226222f), interfaceC3048a, 54), null, null, C76975c.m241308e(485869093, true, new b(this.f226223g, this.f226224h), interfaceC3048a, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(723208431, true, new c(this.f226225i, this.f226226j, this.f226227k, this.f226223g, this.f226224h), interfaceC3048a, 54), interfaceC3048a, 196992, 12582912, 131035);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m177948a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m177944d(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<HelpCenterBookingViewQuery.Data>> state, @NotNull final Modifier modifier, @NotNull final InterfaceC43220i actionHandler, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> showTripBookingDetails, @NotNull final String tripName, @NotNull final String timePeriod, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        HelpCenterBookingViewQuery.HelpCenterPersonalization helpCenterPersonalization;
        HelpCenterBookingViewQuery.HelpCenterBookingView helpCenterBookingView;
        UiTertiaryButtonFragment.OnEGDSButton onEGDSButton;
        EgdsButtonFragment egdsButtonFragment;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        Intrinsics.checkNotNullParameter(showTripBookingDetails, "showTripBookingDetails");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(timePeriod, "timePeriod");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-987408486);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(showTripBookingDetails) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripName) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(timePeriod) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-987408486, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsView (HelpCenterTripBookingDetailsView.kt:41)");
            }
            AbstractC76863d<HelpCenterBookingViewQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(232744288);
                C90426i0.m177917e(showTripBookingDetails, tripName, timePeriod, interfaceC3048aMo12172C, (i15 >> 12) & 1022);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(232969875);
                HelpCenterBookingViewQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a == null || (helpCenterPersonalization = dataMo240752a.getHelpCenterPersonalization()) == null || (helpCenterBookingView = helpCenterPersonalization.getHelpCenterBookingView()) == null) {
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.j0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C57082n0.m177945e(state, modifier, actionHandler, isVAEnabled, showTripBookingDetails, tripName, timePeriod, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                HelpCenterBookingViewQuery.GoToTrips goToTrips = helpCenterBookingView.getGoToTrips();
                UiTertiaryButtonFragment uiTertiaryButtonFragment = goToTrips != null ? goToTrips.getUiTertiaryButtonFragment() : null;
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(-1795380755, true, new a(showTripBookingDetails, tripName, timePeriod, actionHandler, isVAEnabled, helpCenterBookingView, (uiTertiaryButtonFragment == null || (onEGDSButton = uiTertiaryButtonFragment.getOnEGDSButton()) == null || (egdsButtonFragment = onEGDSButton.getEgdsButtonFragment()) == null) ? null : egdsButtonFragment.getPrimary(), modifier), interfaceC3048aMo12172C, 54), 1, null);
                interfaceC3048aMo12172C.mo12271u(1947265512);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o72.k0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57082n0.m177946f();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87006f.m273044b(null, null, (Function0) objMo12199O, cVar, true, false, interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 9) | 221568, 3);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(235748715);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o72.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57082n0.m177947g(state, modifier, actionHandler, isVAEnabled, showTripBookingDetails, tripName, timePeriod, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m177945e(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, Function0 function02, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177944d(interfaceC53426d3, modifier, interfaceC43220i, function0, function02, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m177946f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m177947g(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, Function0 function02, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177944d(interfaceC53426d3, modifier, interfaceC43220i, function0, function02, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
