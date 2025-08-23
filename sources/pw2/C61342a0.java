package pw2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import ge.EgdsStandardBadge;
import ge.EgdsStandardSwitch;
import iq1.C35325f;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pw2.C61342a0;
import qr1.C62963h;
import rt2.C65974h;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUITertiaryButton;
import tv2.AbstractC74249l0;
import tv2.InterfaceC74271w0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.TripsUIItineraryBuilderPreferencesCard;
import u90.TripsUIItineraryBuilderPreferencesReplay;
import u90.TripsUIItineraryBuilderPreferencesReplayAction;
import u90.TripsUIItineraryBuilderPreferencesSelectionAction;
import u90.TripsUIItineraryBuilderPreferencesSheet;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;
import xb3.AbstractC82436f;
import xb3.EnumC82438h;
import xv2.C84037a;

/* compiled from: TripItineraryBuilderPreferencesCard.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a?\u0010\u000f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u001c\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0014\u001a\u00020\u0004*\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u001e\b\u0002\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0012\u0004\u0012\u00020\u00040\u000b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aK\u0010 \u001a\u00020\u0004*\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\u000e\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0012\u0004\u0012\u00020\u00040\u000bH\u0007¢\u0006\u0004\b \u0010!\"\u001a\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0018\u0010)\u001a\u00020&*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u001a\u0010/\u001a\u0004\u0018\u00010,*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.\"\u001a\u00102\u001a\u0004\u0018\u00010\u0018*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u001a\u00106\u001a\u0004\u0018\u000103*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\"\u001a\u00109\u001a\u0004\u0018\u00010&*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Lu90/l1;", "card", "", "preferencesSet", "", "u", "(Lu90/l1;ZLandroidx/compose/runtime/a;I)V", "Lu90/r1;", "replayCard", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "Lkotlin/Function1;", "", "Ltv2/l0;", "onResult", "k", "(Lu90/r1;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/o1;", "Lu90/r1$b;", "badges", "r", "(Landroidx/compose/foundation/layout/o1;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lcq1/j;", "bottomSheetDialogHelper", "Lu90/d2;", "sheet", "Lkotlin/Function0;", "onDismiss", "J", "(Lcq1/j;Lu90/d2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lge/u8;", "switch", "n", "(Landroidx/compose/foundation/layout/o1;Lge/u8;Lu90/d2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "E", "(Lu90/l1;)Lu90/r1;", "F", "(Lu90/l1;)Lu90/d2;", "Lke/n;", "B", "(Lu90/l1;)Lke/n;", "analytics", "G", "(Lu90/l1;)Lge/u8;", "Lt50/p4;", "I", "(Lu90/r1;)Lt50/p4;", "tripsUITertiaryButton", "H", "(Lu90/r1;)Lu90/d2;", "tripsUIItineraryBuilderPreferencesSheet", "Lke/m4;", "C", "(Lu90/r1;)Lke/m4;", "clickAnalytics", "D", "(Lu90/r1$b;)Lke/n;", "impressionAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.a0 */
/* loaded from: classes2.dex */
public final class C61342a0 {

    /* compiled from: TripItineraryBuilderPreferencesCard.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"pw2/a0$a", "Lpw2/l;", "", "execute", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.a0$a */
    public static final class a implements InterfaceC61418l {

        /* renamed from: a */
        public final /* synthetic */ C20475j f243926a;

        /* renamed from: b */
        public final /* synthetic */ TripsUIItineraryBuilderPreferencesSheet f243927b;

        /* renamed from: c */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f243928c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243929d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f243930e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C20475j c20475j, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f243926a = c20475j;
            this.f243927b = tripsUIItineraryBuilderPreferencesSheet;
            this.f243928c = function1;
            this.f243929d = interfaceC53449i1;
            this.f243930e = interfaceC53449i12;
        }

        /* renamed from: b */
        public static final Unit m191627b(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            interfaceC53449i1.setValue(Boolean.valueOf(!((Boolean) interfaceC53449i1.getValue()).booleanValue()));
            interfaceC53449i12.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        @Override // pw2.InterfaceC61418l
        public void execute() {
            C20475j c20475j = this.f243926a;
            TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet = this.f243927b;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f243928c;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f243929d;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f243930e;
            C61342a0.m191596J(c20475j, tripsUIItineraryBuilderPreferencesSheet, function1, new Function0() { // from class: pw2.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C61342a0.a.m191627b(interfaceC53449i1, interfaceC53449i12);
                }
            });
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.a0$b */
    public static final class b implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIItineraryBuilderPreferencesReplay.Badge> f243931d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f243932e;

        public b(List<TripsUIItineraryBuilderPreferencesReplay.Badge> list, InterfaceC74590v interfaceC74590v) {
            this.f243931d = list;
            this.f243932e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m191628a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(382342441, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.ReplaySectionContent.<anonymous> (TripItineraryBuilderPreferencesCard.kt:157)");
            }
            List<TripsUIItineraryBuilderPreferencesReplay.Badge> list = this.f243931d;
            InterfaceC74590v interfaceC74590v = this.f243932e;
            for (TripsUIItineraryBuilderPreferencesReplay.Badge badge : list) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, EnumC77608b.f316456j), C3519q2.m15206a(C3080h.m12843a(Modifier.INSTANCE, C2329e.m8720d(C18518c.f60317a.m48407m(interfaceC3048a, C18518c.f60318b))), "BADGE"), badge.getEgdsStandardBadge().getText(), C35325f.m105610h(badge.getEgdsStandardBadge(), interfaceC3048a, 0), null, interfaceC3048a2, AbstractC77610d.Standard.f316509e | (AbstractC79166b.f326105c << 9), 16);
                C84037a.m264406c(interfaceC74590v, C61342a0.m191590D(badge), null, 2, null);
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m191628a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.a0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryBuilderPreferencesCard f243933d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f243934e;

        /* renamed from: f */
        public final /* synthetic */ boolean f243935f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, boolean z14) {
            this.f243933d = tripsUIItineraryBuilderPreferencesCard;
            this.f243934e = function1;
            this.f243935f = z14;
        }

        /* renamed from: a */
        public final void m191629a(InterfaceC2006f1 contentPadding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(contentPadding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1592980705, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderPreferencesCard.<anonymous> (TripItineraryBuilderPreferencesCard.kt:59)");
            }
            TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard = this.f243933d;
            boolean z14 = this.f243935f;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f243934e;
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7347j = C1998d1.m7347j(companion, contentPadding);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C61416k4.m191877s(tripsUIItineraryBuilderPreferencesCard.getGraphic().getUIGraphicFragment(), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7569d(C2043r1.m7587v(companion, C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048a, 0);
            EgdsStandardSwitch egdsStandardSwitchM191593G = C61342a0.m191593G(tripsUIItineraryBuilderPreferencesCard);
            interfaceC3048a.mo12271u(-1215852235);
            if (egdsStandardSwitchM191593G != null) {
                C61342a0.m191613n(c2038p1, egdsStandardSwitchM191593G, C61342a0.m191592F(tripsUIItineraryBuilderPreferencesCard), z14, function1, interfaceC3048a, 6);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            C61342a0.m191610k(C61342a0.m191591E(this.f243933d), contentPadding, this.f243934e, interfaceC3048a, (i15 << 3) & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m191629a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.a0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f243936d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIItineraryBuilderPreferencesSheet f243937e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f243938f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f243939g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(C20475j c20475j, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f243936d = c20475j;
            this.f243937e = tripsUIItineraryBuilderPreferencesSheet;
            this.f243938f = function0;
            this.f243939g = function1;
        }

        /* renamed from: a */
        public final void m191630a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1303506881, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.showTripItineraryBuilderPreferencesSheet.<anonymous> (TripItineraryBuilderPreferencesCard.kt:183)");
            }
            C61357c1.m191670a0(null, this.f243936d, this.f243937e, this.f243938f, this.f243939g, interfaceC3048a, C20475j.f70343e << 3, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191630a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final ClientSideImpressionEventAnalytics m191588B(TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard) {
        return tripsUIItineraryBuilderPreferencesCard.getImpressionAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: C */
    public static final UisPrimeClientSideAnalytics m191589C(TripsUIItineraryBuilderPreferencesReplay tripsUIItineraryBuilderPreferencesReplay) {
        TripsUIButton tripsUIButton;
        TripsUIButton.ClickAnalytics clickAnalytics;
        TripsUITertiaryButton tripsUITertiaryButtonM191595I = m191595I(tripsUIItineraryBuilderPreferencesReplay);
        if (tripsUITertiaryButtonM191595I == null || (tripsUIButton = tripsUITertiaryButtonM191595I.getTripsUIButton()) == null || (clickAnalytics = tripsUIButton.getClickAnalytics()) == null) {
            return null;
        }
        return clickAnalytics.getUisPrimeClientSideAnalytics();
    }

    /* renamed from: D */
    public static final ClientSideImpressionEventAnalytics m191590D(TripsUIItineraryBuilderPreferencesReplay.Badge badge) {
        EgdsStandardBadge.ImpressionAnalytics impressionAnalytics = badge.getEgdsStandardBadge().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    /* renamed from: E */
    public static final TripsUIItineraryBuilderPreferencesReplay m191591E(TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard) {
        TripsUIItineraryBuilderPreferencesCard.Replay replay = tripsUIItineraryBuilderPreferencesCard.getReplay();
        if (replay != null) {
            return replay.getTripsUIItineraryBuilderPreferencesReplay();
        }
        return null;
    }

    /* renamed from: F */
    public static final TripsUIItineraryBuilderPreferencesSheet m191592F(TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard) {
        TripsUIItineraryBuilderPreferencesSelectionAction.Sheet sheet;
        TripsUIItineraryBuilderPreferencesSelectionAction tripsUIItineraryBuilderPreferencesSelectionAction = tripsUIItineraryBuilderPreferencesCard.getAction().getTripsUIItineraryBuilderPreferencesAction().getTripsUIItineraryBuilderPreferencesSelectionAction();
        if (tripsUIItineraryBuilderPreferencesSelectionAction == null || (sheet = tripsUIItineraryBuilderPreferencesSelectionAction.getSheet()) == null) {
            return null;
        }
        return sheet.getTripsUIItineraryBuilderPreferencesSheet();
    }

    /* renamed from: G */
    public static final EgdsStandardSwitch m191593G(TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard) {
        TripsUIItineraryBuilderPreferencesSelectionAction.Switch r04;
        TripsUIItineraryBuilderPreferencesSelectionAction tripsUIItineraryBuilderPreferencesSelectionAction = tripsUIItineraryBuilderPreferencesCard.getAction().getTripsUIItineraryBuilderPreferencesAction().getTripsUIItineraryBuilderPreferencesSelectionAction();
        if (tripsUIItineraryBuilderPreferencesSelectionAction == null || (r04 = tripsUIItineraryBuilderPreferencesSelectionAction.getSwitch()) == null) {
            return null;
        }
        return r04.getEgdsStandardSwitch();
    }

    /* renamed from: H */
    public static final TripsUIItineraryBuilderPreferencesSheet m191594H(TripsUIItineraryBuilderPreferencesReplay tripsUIItineraryBuilderPreferencesReplay) {
        TripsUIItineraryBuilderPreferencesReplayAction tripsUIItineraryBuilderPreferencesReplayAction;
        TripsUIItineraryBuilderPreferencesReplayAction.Sheet sheet;
        TripsUIItineraryBuilderPreferencesReplay.Action action = tripsUIItineraryBuilderPreferencesReplay.getAction();
        if (action == null || (tripsUIItineraryBuilderPreferencesReplayAction = action.getTripsUIItineraryBuilderPreferencesReplayAction()) == null || (sheet = tripsUIItineraryBuilderPreferencesReplayAction.getSheet()) == null) {
            return null;
        }
        return sheet.getTripsUIItineraryBuilderPreferencesSheet();
    }

    /* renamed from: I */
    public static final TripsUITertiaryButton m191595I(TripsUIItineraryBuilderPreferencesReplay tripsUIItineraryBuilderPreferencesReplay) {
        TripsUIItineraryBuilderPreferencesReplayAction tripsUIItineraryBuilderPreferencesReplayAction;
        TripsUIItineraryBuilderPreferencesReplayAction.Button button;
        TripsUIItineraryBuilderPreferencesReplay.Action action = tripsUIItineraryBuilderPreferencesReplay.getAction();
        if (action == null || (tripsUIItineraryBuilderPreferencesReplayAction = action.getTripsUIItineraryBuilderPreferencesReplayAction()) == null || (button = tripsUIItineraryBuilderPreferencesReplayAction.getButton()) == null) {
            return null;
        }
        return button.getTripsUITertiaryButton();
    }

    /* renamed from: J */
    public static final void m191596J(C20475j c20475j, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Function0<Unit> function0) {
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-1303506881, true, new d(c20475j, tripsUIItineraryBuilderPreferencesSheet, function0, function1)), 0, 5, null), false, false, 6, null);
    }

    /* renamed from: K */
    public static /* synthetic */ void m191597K(C20475j c20475j, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, Function1 function1, Function0 function0, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: pw2.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C61342a0.m191598L((List) obj2);
                }
            };
        }
        if ((i14 & 8) != 0) {
            function0 = new Function0() { // from class: pw2.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C61342a0.m191599M();
                }
            };
        }
        m191596J(c20475j, tripsUIItineraryBuilderPreferencesSheet, function1, function0);
    }

    /* renamed from: L */
    public static final Unit m191598L(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m191599M() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m191610k(final TripsUIItineraryBuilderPreferencesReplay tripsUIItineraryBuilderPreferencesReplay, @NotNull final InterfaceC2006f1 padding, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Integer numM195972m;
        TripsUIButton tripsUIButton;
        TripsUIButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(209656132);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesReplay) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(padding) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(209656132, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.PreferencesCardReplaySection (TripItineraryBuilderPreferencesCard.kt:94)");
            }
            if (tripsUIItineraryBuilderPreferencesReplay != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                EnumC42771t enumC42771t = EnumC42771t.Ltr;
                float fM7346i = C1998d1.m7346i(padding, enumC42771t);
                EnumC42771t enumC42771t2 = EnumC42771t.Rtl;
                C18452r.m46347a(C1998d1.m7352o(companion, fM7346i, 0.0f, C1998d1.m7346i(padding, enumC42771t2), 0.0f, 10, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(1690748976);
                final C20475j c20475j = new C20475j();
                c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                Modifier modifierM7351n = C1998d1.m7351n(C3519q2.m15206a(companion, "replaySection"), C1998d1.m7346i(padding, enumC42771t), padding.getTop(), C1998d1.m7346i(padding, enumC42771t2), padding.getBottom());
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                m191617r(C2038p1.f10238a, tripsUIItineraryBuilderPreferencesReplay.m235852b(), interfaceC3048aMo12172C, 6);
                TripsUIItineraryBuilderPreferencesReplay.Action action = tripsUIItineraryBuilderPreferencesReplay.getAction();
                interfaceC3048aMo12172C.mo12271u(588718780);
                if (action != null) {
                    TripsUITertiaryButton tripsUITertiaryButtonM191595I = m191595I(tripsUIItineraryBuilderPreferencesReplay);
                    String token = (tripsUITertiaryButtonM191595I == null || (tripsUIButton = tripsUITertiaryButtonM191595I.getTripsUIButton()) == null || (icon = tripsUIButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
                    interfaceC3048aMo12172C.mo12271u(588721748);
                    if (token == null) {
                        numM195972m = null;
                        z14 = false;
                    } else {
                        z14 = false;
                        numM195972m = C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    TripsUITertiaryButton tripsUITertiaryButtonM191595I2 = m191595I(tripsUIItineraryBuilderPreferencesReplay);
                    interfaceC3048aMo12172C.mo12271u(588726826);
                    if (tripsUITertiaryButtonM191595I2 != null) {
                        Modifier modifierM7591z = C2043r1.m7591z(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                        EnumC82438h enumC82438h = EnumC82438h.f340252f;
                        AbstractC82436f leading = numM195972m != null ? new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
                        interfaceC3048aMo12172C.mo12271u(-1979391808);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesReplay) | interfaceC3048aMo12172C.mo12203Q(c20475j) | ((i15 & 896) == 256 ? true : z14);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: pw2.t
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C61342a0.m191611l(tracking, tripsUIItineraryBuilderPreferencesReplay, c20475j, onResult, (UisPrimeClientSideAnalytics) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C65974h.m207028k(tripsUITertiaryButtonM191595I2, modifierM7591z, enumC82438h, null, leading, (Function1) objMo12199O, interfaceC3048aMo12172C, 384, 4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61342a0.m191612m(tripsUIItineraryBuilderPreferencesReplay, padding, onResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m191611l(InterfaceC74590v interfaceC74590v, TripsUIItineraryBuilderPreferencesReplay tripsUIItineraryBuilderPreferencesReplay, C20475j c20475j, Function1 function1, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        C84037a.m264407d(interfaceC74590v, m191589C(tripsUIItineraryBuilderPreferencesReplay), null, null, 6, null);
        TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheetM191594H = m191594H(tripsUIItineraryBuilderPreferencesReplay);
        if (tripsUIItineraryBuilderPreferencesSheetM191594H != null) {
            m191597K(c20475j, tripsUIItineraryBuilderPreferencesSheetM191594H, function1, null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m191612m(TripsUIItineraryBuilderPreferencesReplay tripsUIItineraryBuilderPreferencesReplay, InterfaceC2006f1 interfaceC2006f1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191610k(tripsUIItineraryBuilderPreferencesReplay, interfaceC2006f1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [T, pw2.a0$a] */
    /* renamed from: n */
    public static final void m191613n(@NotNull InterfaceC2035o1 interfaceC2035o1, @NotNull final EgdsStandardSwitch egdsStandardSwitch, final TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, final boolean z14, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC2035o1 interfaceC2035o12;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
        Intrinsics.checkNotNullParameter(egdsStandardSwitch, "switch");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1564618523);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsStandardSwitch) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC2035o12 = interfaceC2035o1;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1564618523, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.PreferencesCardTrailingSwitch (TripItineraryBuilderPreferencesCard.kt:200)");
            }
            interfaceC3048aMo12172C.mo12271u(-1827634769);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(egdsStandardSwitch);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(egdsStandardSwitch.getChecked()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1827631793);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(egdsStandardSwitch);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(egdsStandardSwitch.getEnabled()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1827628142);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) | interfaceC3048aMo12172C.mo12203Q(egdsStandardSwitch) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: pw2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61342a0.m191614o(interfaceC53449i12, egdsStandardSwitch, interfaceC53449i1, (InterfaceC74271w0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C61416k4.m191870l((Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1827610206);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (tripsUIItineraryBuilderPreferencesSheet != null) {
                objectRef.f160328d = new a(c20475j, tripsUIItineraryBuilderPreferencesSheet, onResult, interfaceC53449i1, interfaceC53449i12);
            }
            interfaceC2035o12 = interfaceC2035o1;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C61416k4.m191881w(interfaceC2035o12.mo7513c(InterfaceC2035o1.m7538e(interfaceC2035o1, Modifier.INSTANCE, 1.0f, false, 2, null), InterfaceC3070c.INSTANCE.m12806i()), egdsStandardSwitch, ((Boolean) interfaceC53449i1.getValue()).booleanValue(), ((Boolean) interfaceC53449i12.getValue()).booleanValue(), new Function1() { // from class: pw2.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61342a0.m191615p(interfaceC53449i1, interfaceC53449i12, z14, objectRef, onResult, ((Boolean) obj).booleanValue());
                }
            }, interfaceC3048a2, i15 & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC2035o1 interfaceC2035o13 = interfaceC2035o12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61342a0.m191616q(interfaceC2035o13, egdsStandardSwitch, tripsUIItineraryBuilderPreferencesSheet, z14, onResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m191614o(InterfaceC53449i1 interfaceC53449i1, EgdsStandardSwitch egdsStandardSwitch, InterfaceC53449i1 interfaceC53449i12, InterfaceC74271w0 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (payload instanceof InterfaceC74271w0.c) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else if (payload instanceof InterfaceC74271w0.b) {
            interfaceC53449i1.setValue(Boolean.valueOf(egdsStandardSwitch.getEnabled()));
            interfaceC53449i12.setValue(Boolean.valueOf(egdsStandardSwitch.getChecked()));
        } else if (!(payload instanceof InterfaceC74271w0.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m191615p(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14, Ref.ObjectRef objectRef, Function1 function1, boolean z15) {
        interfaceC53449i1.setValue(Boolean.valueOf(z15));
        interfaceC53449i12.setValue(Boolean.FALSE);
        C61416k4.m191856A(z15, z14, (InterfaceC61418l) objectRef.f160328d, function1);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m191616q(InterfaceC2035o1 interfaceC2035o1, EgdsStandardSwitch egdsStandardSwitch, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191613n(interfaceC2035o1, egdsStandardSwitch, tripsUIItineraryBuilderPreferencesSheet, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m191617r(@NotNull InterfaceC2035o1 interfaceC2035o1, @NotNull final List<TripsUIItineraryBuilderPreferencesReplay.Badge> badges, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC2035o1 interfaceC2035o12;
        Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
        Intrinsics.checkNotNullParameter(badges, "badges");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1161957700);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2035o1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(badges) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC2035o12 = interfaceC2035o1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1161957700, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.ReplaySectionContent (TripItineraryBuilderPreferencesCard.kt:146)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC2035o12 = interfaceC2035o1;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(interfaceC2035o12, Modifier.INSTANCE, 1.0f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(1412028954);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61342a0.m191618s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7538e, false, (Function1) objMo12199O, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C1997d0.m7318a(modifierM241498f, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0, 0, null, C76975c.m241308e(382342441, true, new b(badges, tracking), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61342a0.m191619t(interfaceC2035o12, badges, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m191618s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m191619t(InterfaceC2035o1 interfaceC2035o1, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191617r(interfaceC2035o1, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m191620u(@NotNull final TripsUIItineraryBuilderPreferencesCard card, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-487075693);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-487075693, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderPreferencesCard (TripItineraryBuilderPreferencesCard.kt:53)");
            }
            C61416k4.m191873o(C3519q2.m15206a(Modifier.INSTANCE, "TripsUIItineraryBuilderPreferencesCard"), m191588B(card), C76975c.m241308e(1592980705, true, new c(card, C61416k4.m191857B(interfaceC3048aMo12172C, 0), z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 390, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61342a0.m191621v(card, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m191621v(TripsUIItineraryBuilderPreferencesCard tripsUIItineraryBuilderPreferencesCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191620u(tripsUIItineraryBuilderPreferencesCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
