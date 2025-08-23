package l52;

import android.content.res.Resources;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import e52.C24064h;
import h52.FareCardPaddingConfig;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.FarePriceMatchPromisePresentation;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.PriceMatchPromiseHeadingSection;
import p415lq.PriceMatchPromiseToggleCard;
import p659v1.InterfaceC77038w;
import p714wr.FareHeading;
import p714wr.FlightsFareInformationCard;
import p760y0.SnapshotStateMap;

/* compiled from: FareInformationCard.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a»\u0001\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\"\b\u0002\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a©\u0001\u0010%\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\"\b\u0002\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\b\u0002\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a©\u0001\u0010'\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\"\b\u0002\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\b\u0002\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b'\u0010&\u001au\u0010/\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010.\u001a\u0004\u0018\u00010-H\u0003¢\u0006\u0004\b/\u00100\u001a?\u00101\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b1\u00102\u001a7\u00103\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b3\u00104\u001a'\u00107\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b7\u00108\u001a'\u00109\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b9\u00108\u001am\u0010:\u001a\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00072\u0006\u0010*\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b:\u0010;\u001a\u001d\u0010=\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0011¢\u0006\u0004\b=\u0010>\u001a\u0015\u0010?\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0011¢\u0006\u0004\b?\u0010@\u001a\u0015\u0010A\u001a\u00020\r*\u0004\u0018\u00010!H\u0000¢\u0006\u0004\bA\u0010B¨\u0006C²\u0006\u000e\u0010*\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010*\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwr/l7;", "data", "Le52/h;", "actionHandler", "Landroidx/compose/ui/Modifier;", "modifier", "contentModifier", "", "Lkotlin/Function0;", "", "actionsOnClick", "Ly0/x;", "", "", "dialogState", "Lkotlin/Function3;", "Llq/j;", "Lmd0/cx0;", "onToggleStatusChanged", "Ll2/h;", "minHeight", "", "selectedTabIndex", "Lh52/d;", "fareCardPaddingConfig", "isVariantPriceCTAPlacement", "shouldHighlightFare", "E", "(Lwr/l7;Le52/h;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/util/List;Ly0/x;Lkotlin/jvm/functions/Function3;FILh52/d;ZZLandroidx/compose/runtime/a;III)V", "b0", "(Lwr/l7;Z)Z", "H", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;II)V", "Lke/q1;", "farePriceMatchPromisePresentation", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "t", "(Lwr/l7;Le52/h;Landroidx/compose/ui/Modifier;ILjava/util/List;Lke/q1;Ly0/x;Lh52/d;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;II)V", "L", "Lwr/o1;", "fareHeading", "fareState", "Lwr/l7$a;", "actions", "Lke/l;", "scrollClientSideAnalytics", "J", "(Landroidx/compose/ui/Modifier;Lwr/o1;Lmd0/cx0;Ljava/util/List;Le52/h;Ljava/util/List;Ly0/x;Lke/l;Landroidx/compose/runtime/a;II)V", "C", "(Lwr/l7;Lmd0/cx0;Landroidx/compose/ui/Modifier;ILh52/d;Landroidx/compose/runtime/a;II)V", "U", "(Lwr/l7;Landroidx/compose/ui/Modifier;ILh52/d;Landroidx/compose/runtime/a;II)V", "Lwr/l7$e;", "fareDetails", "A", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "S", "r", "(Ljava/util/List;Le52/h;Ljava/util/List;Lmd0/cx0;Ly0/x;Lke/l;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "pdpEnabled", "Y", "(ZLmd0/cx0;)Lmd0/cx0;", "Z", "(Lmd0/cx0;)Z", "a0", "(Lke/q1;)Z", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l52.s0 */
/* loaded from: classes19.dex */
public final class C43052s0 {

    /* compiled from: FareInformationCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l52.s0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f171638d;

        /* renamed from: e */
        public final /* synthetic */ FlightsFareInformationCard f171639e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f171640f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f171641g;

        /* renamed from: h */
        public final /* synthetic */ int f171642h;

        /* renamed from: i */
        public final /* synthetic */ List<Function0<Unit>> f171643i;

        /* renamed from: j */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f171644j;

        /* renamed from: k */
        public final /* synthetic */ FareCardPaddingConfig f171645k;

        /* renamed from: l */
        public final /* synthetic */ Function3<Boolean, ClientActionFragment, cx0, Unit> f171646l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, Modifier modifier, int i14, List<? extends Function0<Unit>> list, SnapshotStateMap<String, Boolean> snapshotStateMap, FareCardPaddingConfig fareCardPaddingConfig, Function3<? super Boolean, ? super ClientActionFragment, ? super cx0, Unit> function3) {
            this.f171638d = z14;
            this.f171639e = flightsFareInformationCard;
            this.f171640f = c24064h;
            this.f171641g = modifier;
            this.f171642h = i14;
            this.f171643i = list;
            this.f171644j = snapshotStateMap;
            this.f171645k = fareCardPaddingConfig;
            this.f171646l = function3;
        }

        /* renamed from: a */
        public final void m135742a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(it) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(464064756, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCard.<anonymous> (FareInformationCard.kt:91)");
            }
            if (this.f171638d) {
                interfaceC3048a.mo12271u(-1637882655);
                int i16 = i15;
                FlightsFareInformationCard flightsFareInformationCard = this.f171639e;
                C24064h c24064h = this.f171640f;
                Modifier modifier = this.f171641g;
                FarePriceMatchPromisePresentation farePriceMatchPromisePresentation = null;
                int i17 = this.f171642h;
                List<Function0<Unit>> list = this.f171643i;
                FlightsFareInformationCard.PriceMatchPromise priceMatchPromise = flightsFareInformationCard.getPriceMatchPromise();
                if (priceMatchPromise != null) {
                    farePriceMatchPromisePresentation = priceMatchPromise.getFarePriceMatchPromisePresentation();
                }
                C43052s0.m135699L(flightsFareInformationCard, c24064h, modifier, i17, list, farePriceMatchPromisePresentation, this.f171644j, this.f171645k, this.f171646l, it, interfaceC3048a, 1879048192 & (i16 << 27), 0);
                interfaceC3048a.mo12262r();
            } else {
                int i18 = i15;
                interfaceC3048a.mo12271u(-1637389383);
                FlightsFareInformationCard flightsFareInformationCard2 = this.f171639e;
                C24064h c24064h2 = this.f171640f;
                Modifier modifier2 = this.f171641g;
                int i19 = this.f171642h;
                List<Function0<Unit>> list2 = this.f171643i;
                FlightsFareInformationCard.PriceMatchPromise priceMatchPromise2 = flightsFareInformationCard2.getPriceMatchPromise();
                C43052s0.m135735t(flightsFareInformationCard2, c24064h2, modifier2, i19, list2, priceMatchPromise2 != null ? priceMatchPromise2.getFarePriceMatchPromisePresentation() : null, this.f171644j, this.f171645k, this.f171646l, it, interfaceC3048a, 1879048192 & (i18 << 27), 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m135742a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106 A[LOOP:0: B:49:0x0100->B:51:0x0106, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135688A(final java.util.List<p714wr.FlightsFareInformationCard.FareDetail> r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135688A(java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m135689B(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135688A(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0193  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135690C(p714wr.FlightsFareInformationCard r23, final md0.cx0 r24, androidx.compose.p019ui.Modifier r25, int r26, h52.FareCardPaddingConfig r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135690C(wr.l7, md0.cx0, androidx.compose.ui.Modifier, int, h52.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m135691D(FlightsFareInformationCard flightsFareInformationCard, cx0 cx0Var, Modifier modifier, int i14, FareCardPaddingConfig fareCardPaddingConfig, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m135690C(flightsFareInformationCard, cx0Var, modifier, i14, fareCardPaddingConfig, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135692E(@org.jetbrains.annotations.NotNull final p714wr.FlightsFareInformationCard r32, @org.jetbrains.annotations.NotNull final e52.C24064h r33, androidx.compose.p019ui.Modifier r34, androidx.compose.p019ui.Modifier r35, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r36, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r37, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super md0.cx0, kotlin.Unit> r38, float r39, int r40, h52.FareCardPaddingConfig r41, boolean r42, boolean r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135692E(wr.l7, e52.h, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, java.util.List, y0.x, kotlin.jvm.functions.Function3, float, int, h52.d, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m135693F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m135694G(FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, Modifier modifier, Modifier modifier2, List list, SnapshotStateMap snapshotStateMap, Function3 function3, float f14, int i14, FareCardPaddingConfig fareCardPaddingConfig, boolean z14, boolean z15, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m135692E(flightsFareInformationCard, c24064h, modifier, modifier2, list, snapshotStateMap, function3, f14, i14, fareCardPaddingConfig, z14, z15, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135695H(androidx.compose.p019ui.Modifier r19, float r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r22
            r1 = r23
            r2 = 1769366521(0x697663f9, float:1.8616741E25)
            r3 = r21
            androidx.compose.runtime.a r14 = r3.mo12172C(r2)
            r3 = r1 & 1
            r4 = 2
            if (r3 == 0) goto L18
            r5 = r0 | 6
            r6 = r5
            r5 = r19
            goto L2c
        L18:
            r5 = r0 & 6
            if (r5 != 0) goto L29
            r5 = r19
            boolean r6 = r14.mo12268t(r5)
            if (r6 == 0) goto L26
            r6 = 4
            goto L27
        L26:
            r6 = r4
        L27:
            r6 = r6 | r0
            goto L2c
        L29:
            r5 = r19
            r6 = r0
        L2c:
            r7 = r1 & 2
            if (r7 == 0) goto L35
            r6 = r6 | 48
        L32:
            r8 = r20
            goto L47
        L35:
            r8 = r0 & 48
            if (r8 != 0) goto L32
            r8 = r20
            boolean r9 = r14.mo12277w(r8)
            if (r9 == 0) goto L44
            r9 = 32
            goto L46
        L44:
            r9 = 16
        L46:
            r6 = r6 | r9
        L47:
            r9 = r6 & 19
            r10 = 18
            if (r9 != r10) goto L59
            boolean r9 = r14.mo12229d()
            if (r9 != 0) goto L54
            goto L59
        L54:
            r14.mo12256p()
            r2 = r5
            goto Lad
        L59:
            if (r3 == 0) goto L5e
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L5f
        L5e:
            r3 = r5
        L5f:
            if (r7 == 0) goto L68
            r5 = 0
            float r5 = (float) r5
            float r5 = p396l2.C42759h.m134762p(r5)
            goto L69
        L68:
            r5 = r8
        L69:
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto L75
            r7 = -1
            java.lang.String r8 = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationLoadingCard (FareInformationCard.kt:132)"
            androidx.compose.runtime.C3049b.m12472S(r2, r6, r7, r8)
        L75:
            r2 = 0
            r6 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.C2043r1.m7576k(r3, r5, r2, r4, r6)
            java.lang.String r4 = "FareInformationLoadingCard"
            androidx.compose.ui.Modifier r4 = androidx.compose.p019ui.platform.C3519q2.m15206a(r2, r4)
            sb3.c r7 = sb3.EnumC68178c.f272728e
            l52.a r2 = l52.C43001a.f171420a
            kotlin.jvm.functions.Function3 r13 = r2.m135620a()
            r16 = 6
            r17 = 1004(0x3ec, float:1.407E-42)
            r2 = r3
            r3 = 1
            r8 = r5
            r5 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r15 = r12
            r12 = 0
            r18 = r15
            r15 = 24582(0x6006, float:3.4447E-41)
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lab
            androidx.compose.runtime.C3049b.m12471R()
        Lab:
            r8 = r18
        Lad:
            n0.i2 r3 = r14.mo12181F()
            if (r3 == 0) goto Lbb
            l52.c0 r4 = new l52.c0
            r4.<init>()
            r3.mo12535a(r4)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135695H(androidx.compose.ui.Modifier, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m135696I(Modifier modifier, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135695H(modifier, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135697J(androidx.compose.p019ui.Modifier r31, final p714wr.FareHeading r32, final md0.cx0 r33, final java.util.List<p714wr.FlightsFareInformationCard.Action> r34, final e52.C24064h r35, final java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r36, final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r37, final ke.ClientSideAnalytics r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135697J(androidx.compose.ui.Modifier, wr.o1, md0.cx0, java.util.List, e52.h, java.util.List, y0.x, ke.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m135698K(Modifier modifier, FareHeading fareHeading, cx0 cx0Var, List list, C24064h c24064h, List list2, SnapshotStateMap snapshotStateMap, ClientSideAnalytics clientSideAnalytics, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135697J(modifier, fareHeading, cx0Var, list, c24064h, list2, snapshotStateMap, clientSideAnalytics, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0985  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135699L(final p714wr.FlightsFareInformationCard r38, final e52.C24064h r39, androidx.compose.p019ui.Modifier r40, int r41, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r42, ke.FarePriceMatchPromisePresentation r43, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r44, h52.FareCardPaddingConfig r45, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super md0.cx0, kotlin.Unit> r46, androidx.compose.foundation.layout.InterfaceC2006f1 r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135699L(wr.l7, e52.h, androidx.compose.ui.Modifier, int, java.util.List, ke.q1, y0.x, h52.d, kotlin.jvm.functions.Function3, androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final InterfaceC53449i1 m135700M(FlightsFareInformationCard flightsFareInformationCard) {
        return C53513x2.m167685f(flightsFareInformationCard.getState(), null, 2, null);
    }

    /* renamed from: N */
    public static final cx0 m135701N(InterfaceC53449i1<cx0> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: O */
    public static final void m135702O(InterfaceC53449i1<cx0> interfaceC53449i1, cx0 cx0Var) {
        interfaceC53449i1.setValue(cx0Var);
    }

    /* renamed from: P */
    public static final Unit m135703P(Function3 function3, InterfaceC53449i1 interfaceC53449i1, boolean z14, ClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m135702O(interfaceC53449i1, m135712Y(z14, m135701N(interfaceC53449i1)));
        function3.invoke(Boolean.valueOf(z14), action, m135701N(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m135704Q(Function3 function3, InterfaceC53449i1 interfaceC53449i1, boolean z14, ClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m135702O(interfaceC53449i1, m135712Y(z14, m135701N(interfaceC53449i1)));
        function3.invoke(Boolean.valueOf(z14), action, m135701N(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m135705R(FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, Modifier modifier, int i14, List list, FarePriceMatchPromisePresentation farePriceMatchPromisePresentation, SnapshotStateMap snapshotStateMap, FareCardPaddingConfig fareCardPaddingConfig, Function3 function3, InterfaceC2006f1 interfaceC2006f1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m135699L(flightsFareInformationCard, c24064h, modifier, i14, list, farePriceMatchPromisePresentation, snapshotStateMap, fareCardPaddingConfig, function3, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106 A[LOOP:0: B:49:0x0100->B:51:0x0106, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135706S(final java.util.List<p714wr.FlightsFareInformationCard.FareDetail> r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135706S(java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m135707T(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135706S(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135708U(p714wr.FlightsFareInformationCard r22, androidx.compose.p019ui.Modifier r23, int r24, h52.FareCardPaddingConfig r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135708U(wr.l7, androidx.compose.ui.Modifier, int, h52.d, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m135709V(FlightsFareInformationCard flightsFareInformationCard, Modifier modifier, int i14, FareCardPaddingConfig fareCardPaddingConfig, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m135708U(flightsFareInformationCard, modifier, i14, fareCardPaddingConfig, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: Y */
    public static final cx0 m135712Y(boolean z14, @NotNull cx0 fareState) {
        Intrinsics.checkNotNullParameter(fareState, "fareState");
        return z14 ? m135713Z(fareState) ? cx0.f189455i : cx0.f189457k : m135713Z(fareState) ? cx0.f189454h : cx0.f189456j;
    }

    /* renamed from: Z */
    public static final boolean m135713Z(@NotNull cx0 fareState) {
        Intrinsics.checkNotNullParameter(fareState, "fareState");
        return fareState == cx0.f189455i || fareState == cx0.f189454h;
    }

    /* renamed from: a0 */
    public static final boolean m135715a0(FarePriceMatchPromisePresentation farePriceMatchPromisePresentation) {
        List<FarePriceMatchPromisePresentation.Card> listM120863a;
        FarePriceMatchPromisePresentation.Card card;
        PriceMatchPromiseToggleCard priceMatchPromiseToggleCard;
        PriceMatchPromiseToggleCard.HeadingSection headingSection;
        PriceMatchPromiseHeadingSection priceMatchPromiseHeadingSection;
        PriceMatchPromiseHeadingSection.Badge badge;
        return ((farePriceMatchPromisePresentation == null || (listM120863a = farePriceMatchPromisePresentation.m120863a()) == null || (card = (FarePriceMatchPromisePresentation.Card) CollectionsKt.firstOrNull(listM120863a)) == null || (priceMatchPromiseToggleCard = card.getPriceMatchPromiseToggleCard()) == null || (headingSection = priceMatchPromiseToggleCard.getHeadingSection()) == null || (priceMatchPromiseHeadingSection = headingSection.getPriceMatchPromiseHeadingSection()) == null || (badge = priceMatchPromiseHeadingSection.getBadge()) == null) ? null : badge.getEgdsLoyaltyBadge()) != null;
    }

    /* renamed from: b0 */
    public static final boolean m135717b0(FlightsFareInformationCard flightsFareInformationCard, boolean z14) {
        if (flightsFareInformationCard.getHighlighted()) {
            return true;
        }
        return flightsFareInformationCard.getIsSponsored() && z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013a  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135733r(@org.jetbrains.annotations.NotNull final java.util.List<p714wr.FlightsFareInformationCard.Action> r17, @org.jetbrains.annotations.NotNull final e52.C24064h r18, final java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r19, @org.jetbrains.annotations.NotNull final md0.cx0 r20, final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r21, final ke.ClientSideAnalytics r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135733r(java.util.List, e52.h, java.util.List, md0.cx0, y0.x, ke.l, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m135734s(List list, C24064h c24064h, List list2, cx0 cx0Var, SnapshotStateMap snapshotStateMap, ClientSideAnalytics clientSideAnalytics, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135733r(list, c24064h, list2, cx0Var, snapshotStateMap, clientSideAnalytics, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135735t(final p714wr.FlightsFareInformationCard r32, final e52.C24064h r33, androidx.compose.p019ui.Modifier r34, int r35, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r36, ke.FarePriceMatchPromisePresentation r37, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r38, h52.FareCardPaddingConfig r39, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super md0.cx0, kotlin.Unit> r40, androidx.compose.foundation.layout.InterfaceC2006f1 r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43052s0.m135735t(wr.l7, e52.h, androidx.compose.ui.Modifier, int, java.util.List, ke.q1, y0.x, h52.d, kotlin.jvm.functions.Function3, androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m135736u(Function3 function3, InterfaceC53449i1 interfaceC53449i1, boolean z14, ClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m135741z(interfaceC53449i1, m135712Y(z14, m135740y(interfaceC53449i1)));
        function3.invoke(Boolean.valueOf(z14), action, m135740y(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m135737v(Function3 function3, InterfaceC53449i1 interfaceC53449i1, boolean z14, ClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m135741z(interfaceC53449i1, m135712Y(z14, m135740y(interfaceC53449i1)));
        function3.invoke(Boolean.valueOf(z14), action, m135740y(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m135738w(FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, Modifier modifier, int i14, List list, FarePriceMatchPromisePresentation farePriceMatchPromisePresentation, SnapshotStateMap snapshotStateMap, FareCardPaddingConfig fareCardPaddingConfig, Function3 function3, InterfaceC2006f1 interfaceC2006f1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m135735t(flightsFareInformationCard, c24064h, modifier, i14, list, farePriceMatchPromisePresentation, snapshotStateMap, fareCardPaddingConfig, function3, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final InterfaceC53449i1 m135739x(FlightsFareInformationCard flightsFareInformationCard) {
        return C53513x2.m167685f(flightsFareInformationCard.getState(), null, 2, null);
    }

    /* renamed from: y */
    public static final cx0 m135740y(InterfaceC53449i1<cx0> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final void m135741z(InterfaceC53449i1<cx0> interfaceC53449i1, cx0 cx0Var) {
        interfaceC53449i1.setValue(cx0Var);
    }
}
