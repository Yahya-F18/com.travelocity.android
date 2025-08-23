package ww2;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.trips.C9483R;
import gv2.C30777b;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md0.wh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pq1.C60875j;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import rz2.C66903q;
import s72.C68032h;
import s72.C68036l;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import vv2.C78447g;
import wa0.SharedUIAndroid_TripPlanningQuery;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import ww2.C81019t;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;
import ya0.TripsUIPlanningFailureResponse;
import ya0.TripsUIPlanningSuccessResponse;
import ya0.TripsUIPlanningTripCard;
import ya0.TripsUIPlanningUnauthenticatedResponse;
import ya0.TripsUIUpdateTripItemTripPrimer;

/* compiled from: TripPlanning.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a;\u0010\t\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0014\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00162\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u0007H\u0003¢\u0006\u0004\b%\u0010&\u001a)\u0010,\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030*0)H\u0002¢\u0006\u0004\b,\u0010-\"\u0018\u00102\u001a\u00020/*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0018\u00106\u001a\u000203*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0018\u0010:\u001a\u000207*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\"\u001a\u0010<\u001a\u0004\u0018\u000107*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00109\"\u001a\u0010<\u001a\u0004\u0018\u000107*\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\"\u0018\u0010C\u001a\u00020@*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\"\u0018\u0010F\u001a\u000207*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E\"\u0018\u0010H\u001a\u000207*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010E\"\u0018\u0010L\u001a\u00020I*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K\"\u0018\u0010:\u001a\u000207*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N\"\u001a\u0010Q\u001a\u0004\u0018\u00010\u0016*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P\"\u001a\u0010T\u001a\u0004\u0018\u00010\r*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u001a\u0010W\u001a\u0004\u0018\u00010\u0013*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006X"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwa0/a$b;", "state", "Liz2/c;", "forceRefresh", "Lkotlin/Function0;", "", "onResult", "N", "(Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "s", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "Lya0/m;", ReqResponseLog.KEY_RESPONSE, "Lwt2/b;", "navigator", "K", "(Lya0/m;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Lya0/a;", "H", "(Lya0/a;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lya0/d;", "A", "(Lya0/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lya0/g;", "card", "D", "(Lya0/g;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lya0/g$c;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "y", "(Lya0/g$c;Landroidx/compose/runtime/a;I)V", "Lya0/g$d;", "badge", Defaults.ABLY_VERSION_PARAM, "(Lya0/g$d;Landroidx/compose/runtime/a;I)V", "q", "(Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "egSignalProvider", "", "Ltv2/l0;", "signals", "e0", "(Lvj0/d;Ljava/util/List;)V", "Lya0/m$a;", "Lke/l;", "R", "(Lya0/m$a;)Lke/l;", "analytics", "", "S", "(Lya0/m$a;)Z", "openExternally", "", "d0", "(Lya0/m$a;)Ljava/lang/String;", "url", "U", "primary", "Lya0/a$a;", "T", "(Lya0/a$a;)Ljava/lang/String;", "Lya0/p;", "b0", "(Lya0/g;)Lya0/p;", "updateTripItemTripPrimer", "V", "(Lya0/g$d;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "X", "token", "Lmd0/wh1;", "W", "(Lya0/g$d;)Lmd0/wh1;", "theme", "c0", "(Lya0/g$c;)Ljava/lang/String;", "Z", "(Lwa0/a$b;)Lya0/d;", "tripsUIPlanningSuccessResponse", "a0", "(Lwa0/a$b;)Lya0/m;", "tripsUIPlanningUnauthenticatedResponse", "Y", "(Lwa0/a$b;)Lya0/a;", "tripsUIPlanningErrorResponse", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ww2.t */
/* loaded from: classes2.dex */
public final class C81019t {

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ww2.t$a */
    public static final class a extends Lambda implements Function1 {

        /* renamed from: d */
        public static final a f334687d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((TripsUIPlanningSuccessResponse.Card) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(TripsUIPlanningSuccessResponse.Card card) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ww2.t$b */
    public static final class b extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f334688d;

        /* renamed from: e */
        public final /* synthetic */ List f334689e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1 function1, List list) {
            super(1);
            this.f334688d = function1;
            this.f334689e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f334688d.invoke(this.f334689e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ww2.t$c */
    public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f334690d;

        /* renamed from: e */
        public final /* synthetic */ Function0 f334691e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, Function0 function0) {
            super(4);
            this.f334690d = list;
            this.f334691e = function0;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            TripsUIPlanningSuccessResponse.Card card = (TripsUIPlanningSuccessResponse.Card) this.f334690d.get(i14);
            interfaceC3048a.mo12271u(2129593983);
            TripsUIPlanningTripCard tripsUIPlanningTripCard = card.getTripsUIPlanningTripCard();
            Intrinsics.m123812g(tripsUIPlanningTripCard);
            C81019t.m256218D(tripsUIPlanningTripCard, this.f334691e, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TripPlanning.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ww2.t$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIPlanningTripCard f334692d;

        public d(TripsUIPlanningTripCard tripsUIPlanningTripCard) {
            this.f334692d = tripsUIPlanningTripCard;
        }

        /* renamed from: h */
        public static final Unit m256273h(TripsUIPlanningTripCard tripsUIPlanningTripCard, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241632d0(semantics, tripsUIPlanningTripCard.getAccessibility());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m256274g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(763330247, i14, -1, "com.eg.shareduicomponents.trips.tripPlanning.TripPlanningCard.<anonymous> (TripPlanning.kt:254)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion.m12809l();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-911570529);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f334692d);
            final TripsUIPlanningTripCard tripsUIPlanningTripCard = this.f334692d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ww2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81019t.d.m256273h(tripsUIPlanningTripCard, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion2, true, (Function1) objMo12199O);
            TripsUIPlanningTripCard tripsUIPlanningTripCard2 = this.f334692d;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241497e);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C81019t.m256270y(tripsUIPlanningTripCard2.getImage(), interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion.m12809l(), interfaceC3048a, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, companion2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C18465v0.m46468a(tripsUIPlanningTripCard2.getPrimary(), new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(1553032411);
            for (String str : tripsUIPlanningTripCard2.m267732g()) {
                Modifier.Companion companion4 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b3 = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, companion4);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b3, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                C18465v0.m46468a(str, new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 60);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            TripsUIPlanningTripCard.SaveIcon saveIcon = tripsUIPlanningTripCard2.getSaveIcon();
            interfaceC3048a.mo12271u(-869751630);
            if (saveIcon != null) {
                C81019t.m256267v(saveIcon, interfaceC3048a, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256274g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m256215A(final TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponse, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1235449595);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIPlanningSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1235449595, i16, -1, "com.eg.shareduicomponents.trips.tripPlanning.TripPlanning (TripPlanning.kt:203)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18465v0.m46468a(tripsUIPlanningSuccessResponse.getPrimary(), new AbstractC52073a.e(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(2012045981);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIPlanningSuccessResponse) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ww2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81019t.m256216B(tripsUIPlanningSuccessResponse, function0, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81019t.m256217C(tripsUIPlanningSuccessResponse, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m256216B(TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponse, Function0 function0, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<TripsUIPlanningSuccessResponse.Card> listM267718a = tripsUIPlanningSuccessResponse.m267718a();
        LazyColumn.mo7967j(listM267718a.size(), null, new b(a.f334687d, listM267718a), C76975c.m241306c(-632812321, true, new c(listM267718a, function0)));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m256217C(TripsUIPlanningSuccessResponse tripsUIPlanningSuccessResponse, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256215A(tripsUIPlanningSuccessResponse, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m256218D(@NotNull final TripsUIPlanningTripCard card, @NotNull final Function0<Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1808312170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1808312170, i15, -1, "com.eg.shareduicomponents.trips.tripPlanning.TripPlanningCard (TripPlanning.kt:228)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            TripsUIUpdateTripItemTripPrimer tripsUIUpdateTripItemTripPrimerM256244b0 = m256244b0(card);
            interfaceC3048aMo12172C.mo12271u(1023537125);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ww2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81019t.m256219E(interfaceC77835d, onResult, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC78415a interfaceC78415aM91862b = C30777b.m91862b(tripsUIUpdateTripItemTripPrimerM256244b0, "TripPlanningCard", (Function1) objMo12199O, interfaceC3048aMo12172C, 48);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "TripPlanningView_TripCard"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48183J4(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null);
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(763330247, true, new d(card), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null);
            interfaceC3048aMo12172C.mo12271u(1023593496);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(card) | interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM91862b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ww2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81019t.m256220F(tracking, card, interfaceC78415aM91862b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM7352o, (Function0) objMo12199O2, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81019t.m256221G(card, onResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m256219E(InterfaceC77835d interfaceC77835d, Function0 function0, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m256250e0(interfaceC77835d, it);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m256220F(InterfaceC74590v interfaceC74590v, TripsUIPlanningTripCard tripsUIPlanningTripCard, InterfaceC78415a interfaceC78415a) {
        C84037a.m264407d(interfaceC74590v, tripsUIPlanningTripCard.getAnalytics().getUisPrimeClientSideAnalytics(), null, null, 6, null);
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m256221G(TripsUIPlanningTripCard tripsUIPlanningTripCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256218D(tripsUIPlanningTripCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m256222H(TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse, final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse2;
        int i16;
        final TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse3;
        String string;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1108275229);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            tripsUIPlanningFailureResponse2 = tripsUIPlanningFailureResponse;
        } else if ((i14 & 6) == 0) {
            tripsUIPlanningFailureResponse2 = tripsUIPlanningFailureResponse;
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsUIPlanningFailureResponse2) ? 4 : 2) | i14;
        } else {
            tripsUIPlanningFailureResponse2 = tripsUIPlanningFailureResponse;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripsUIPlanningFailureResponse3 = tripsUIPlanningFailureResponse2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            tripsUIPlanningFailureResponse3 = i17 != 0 ? null : tripsUIPlanningFailureResponse2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1108275229, i16, -1, "com.eg.shareduicomponents.trips.tripPlanning.TripPlanningError (TripPlanning.kt:175)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 10, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o2);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (tripsUIPlanningFailureResponse3 == null || (string = tripsUIPlanningFailureResponse3.getPrimary()) == null) {
                string = context.getString(C9483R.string.error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(string, new AbstractC52073a.e(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.e.f208129f << 3, 60);
            interfaceC3048a2.mo12244l();
            TripsUIPlanningFailureResponse.TryAgainButton tryAgainButton = tripsUIPlanningFailureResponse3 != null ? tripsUIPlanningFailureResponse3.getTryAgainButton() : null;
            interfaceC3048a2.mo12271u(-676042807);
            if (tryAgainButton != null) {
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048a2, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, m256234T(tryAgainButton), false, false, false, null, 122, null);
                interfaceC3048a2.mo12271u(1880838185);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC35841c);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ww2.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81019t.m256223I(interfaceC35841c);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C2043r1.m7573h(companion, 0.0f, 1, null), null, interfaceC3048a2, 384, 8);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81019t.m256224J(tripsUIPlanningFailureResponse3, interfaceC35841c, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m256223I(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m256224J(TripsUIPlanningFailureResponse tripsUIPlanningFailureResponse, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256222H(tripsUIPlanningFailureResponse, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02dd  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256225K(final ya0.TripsUIPlanningUnauthenticatedResponse r28, wt2.InterfaceC80867b r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ww2.C81019t.m256225K(ya0.m, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m256226L(InterfaceC74590v interfaceC74590v, TripsUIPlanningUnauthenticatedResponse tripsUIPlanningUnauthenticatedResponse, InterfaceC80867b interfaceC80867b) {
        C68042r.m213549l(interfaceC74590v, m256232R(tripsUIPlanningUnauthenticatedResponse.getSignInButton()));
        interfaceC80867b.navigate(new InterfaceC80868c.e(m256248d0(tripsUIPlanningUnauthenticatedResponse.getSignInButton()), m256233S(tripsUIPlanningUnauthenticatedResponse.getSignInButton()), false, false, false, 28, null));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m256227M(TripsUIPlanningUnauthenticatedResponse tripsUIPlanningUnauthenticatedResponse, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256225K(tripsUIPlanningUnauthenticatedResponse, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x016f  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256228N(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<wa0.SharedUIAndroid_TripPlanningQuery.Data>> r7, iz2.InterfaceC35841c r8, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r9, androidx.compose.runtime.InterfaceC3048a r10, final int r11, final int r12) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ww2.C81019t.m256228N(n0.d3, iz2.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m256229O(InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256228N(interfaceC53426d3, interfaceC35841c, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final ClientSideAnalytics m256232R(TripsUIPlanningUnauthenticatedResponse.SignInButton signInButton) {
        return signInButton.getTripsUILinkButton().getAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: S */
    public static final boolean m256233S(TripsUIPlanningUnauthenticatedResponse.SignInButton signInButton) {
        return signInButton.getTripsUILinkButton().getAction().getUiLinkAction().getTarget() == uq4.f202406g;
    }

    /* renamed from: T */
    public static final String m256234T(TripsUIPlanningFailureResponse.TryAgainButton tryAgainButton) {
        return tryAgainButton.getTripsUIPrimaryButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: U */
    public static final String m256235U(TripsUIPlanningUnauthenticatedResponse.SignInButton signInButton) {
        return signInButton.getTripsUILinkButton().getButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: V */
    public static final String m256236V(TripsUIPlanningTripCard.SaveIcon saveIcon) {
        return saveIcon.getIcon().getDescription();
    }

    /* renamed from: W */
    public static final wh1 m256237W(TripsUIPlanningTripCard.SaveIcon saveIcon) {
        wh1 theme = saveIcon.getIcon().getTheme();
        return theme == null ? wh1.f368260default : theme;
    }

    /* renamed from: X */
    public static final String m256238X(TripsUIPlanningTripCard.SaveIcon saveIcon) {
        return saveIcon.getIcon().getToken();
    }

    /* renamed from: Y */
    public static final TripsUIPlanningFailureResponse m256239Y(SharedUIAndroid_TripPlanningQuery.Data data) {
        return data.getTripPlanning().getTripsUIPlanningFailureResponse();
    }

    /* renamed from: Z */
    public static final TripsUIPlanningSuccessResponse m256240Z(SharedUIAndroid_TripPlanningQuery.Data data) {
        return data.getTripPlanning().getTripsUIPlanningSuccessResponse();
    }

    /* renamed from: a0 */
    public static final TripsUIPlanningUnauthenticatedResponse m256242a0(SharedUIAndroid_TripPlanningQuery.Data data) {
        return data.getTripPlanning().getTripsUIPlanningUnauthenticatedResponse();
    }

    /* renamed from: b0 */
    public static final TripsUIUpdateTripItemTripPrimer m256244b0(TripsUIPlanningTripCard tripsUIPlanningTripCard) {
        return tripsUIPlanningTripCard.getAction().getTripsUIUpdateTripItemTripPrimer();
    }

    /* renamed from: c0 */
    public static final String m256246c0(TripsUIPlanningTripCard.Image image) {
        return image.getImage().m120543g();
    }

    /* renamed from: d0 */
    public static final String m256248d0(TripsUIPlanningUnauthenticatedResponse.SignInButton signInButton) {
        return signInButton.getTripsUILinkButton().getAction().getUiLinkAction().getResource().getUri().getValue();
    }

    /* renamed from: e0 */
    public static final void m256250e0(InterfaceC77835d interfaceC77835d, List<? extends AbstractC74249l0<?>> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
    }

    /* renamed from: q */
    public static final void m256262q(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(974514036);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(974514036, i14, -1, "com.eg.shareduicomponents.trips.tripPlanning.Loading (TripPlanning.kt:329)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48509y5 = c18518c.m48509y5(interfaceC3048aMo12172C, i15);
            float fM48128C5 = c18518c.m48128C5(interfaceC3048aMo12172C, i15);
            Float fValueOf = Float.valueOf(C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp));
            float f14 = 0.0f;
            Object obj = null;
            if (fValueOf.floatValue() <= 0.0f) {
                fValueOf = null;
            }
            float fFloatValue = ((fValueOf != null ? fValueOf.floatValue() : 1.0f) / (fM48509y5 + fM48128C5)) - 1.0f;
            int i16 = 1;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), c18518c.m48144E5(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i15), 0.0f, 10, null);
            int i17 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(1759960777);
            int i18 = (int) fFloatValue;
            int i19 = 0;
            while (i19 < i18) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, fM48128C5, 7, null), f14, i16, obj), fM48509y5);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, i17);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i17);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C60875j.m190233i(C3519q2.m15206a(C2043r1.m7574i(companion2, fM48509y5), "TripPlanningView_Loading"), null, 0.0f, fM48509y5, 0.0f, Float.valueOf(1.0f), false, null, interfaceC3048aMo12172C, 196608, 214);
                interfaceC3048aMo12172C.mo12244l();
                i19++;
                i16 = i16;
                obj = null;
                f14 = 0.0f;
                i17 = i17;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C81019t.m256263r(i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m256263r(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256262q(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m256264s(final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripPlanningQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-602412151);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-602412151, i15, -1, "com.eg.shareduicomponents.trips.tripPlanning.LogTripPlanningViewTelemetry (TripPlanning.kt:119)");
            }
            AbstractC76863d<SharedUIAndroid_TripPlanningQuery.Data> value = interfaceC53426d3.getValue();
            interfaceC3048aMo12172C.mo12271u(-1471767028);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ww2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81019t.m256265t((SharedUIAndroid_TripPlanningQuery.Data) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78447g.m246319f("SharedUIAndroid_TripPlanningQuery", value, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 24582, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81019t.m256266u(interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r2.equals("TripsUIPlanningFailureResponse") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (r2.equals("TripsUIPlanningUnauthenticatedResponse") == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        return new vv2.InterfaceC78449i.Error(r2);
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final vv2.InterfaceC78449i m256265t(wa0.SharedUIAndroid_TripPlanningQuery.Data r2) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            wa0.a$c r2 = r2.getTripPlanning()
            java.lang.String r2 = r2.get__typename()
            int r0 = r2.hashCode()
            r1 = 194284600(0xb948c38, float:5.7218504E-32)
            if (r0 == r1) goto L36
            r1 = 825324684(0x3131748c, float:2.582314E-9)
            if (r0 == r1) goto L2d
            r1 = 1276443141(0x4c14fa05, float:3.9053332E7)
            if (r0 == r1) goto L21
            goto L3e
        L21:
            java.lang.String r0 = "TripsUIPlanningSuccessResponse"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L2a
            goto L3e
        L2a:
            vv2.i$c r2 = vv2.InterfaceC78449i.c.f321365a
            return r2
        L2d:
            java.lang.String r0 = "TripsUIPlanningFailureResponse"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3e
            goto L41
        L36:
            java.lang.String r0 = "TripsUIPlanningUnauthenticatedResponse"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L41
        L3e:
            vv2.i$b r2 = vv2.InterfaceC78449i.b.f321364a
            return r2
        L41:
            vv2.i$a r0 = new vv2.i$a
            r0.<init>(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ww2.C81019t.m256265t(wa0.a$b):vv2.i");
    }

    /* renamed from: u */
    public static final Unit m256266u(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256264s(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m256267v(final TripsUIPlanningTripCard.SaveIcon saveIcon, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(876003770);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(saveIcon) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(876003770, i15, -1, "com.eg.shareduicomponents.trips.tripPlanning.SavedBadge (TripPlanning.kt:309)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12807j(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1679352598);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(saveIcon);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ww2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81019t.m256268w(saveIcon, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), m256238X(saveIcon)), EnumC59867a.f237975f, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "TripPlanningView_SavedBadgeIcon"), null, C68032h.m213511b(m256237W(saveIcon)).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 48, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81019t.m256269x(saveIcon, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m256268w(TripsUIPlanningTripCard.SaveIcon saveIcon, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, m256236V(saveIcon));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m256269x(TripsUIPlanningTripCard.SaveIcon saveIcon, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256267v(saveIcon, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m256270y(final TripsUIPlanningTripCard.Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(871202451);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(871202451, i15, -1, "com.eg.shareduicomponents.trips.tripPlanning.TripImage (TripPlanning.kt:288)");
            }
            if (image != null) {
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18399a0.m45666b(new AbstractC62206h.Remote(m256246c0(image), true, null, false, 12, null), null, null, new AbstractC62205g.SizeValue(c18518c.m48460s4(interfaceC3048aMo12172C, i16), c18518c.m48460s4(interfaceC3048aMo12172C, i16), null), null, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), null, 0, false, null, null, null, null, interfaceC3048aMo12172C, 196608, 0, 8150);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, c18518c.m48143E4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ww2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81019t.m256271z(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m256271z(TripsUIPlanningTripCard.Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256270y(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
