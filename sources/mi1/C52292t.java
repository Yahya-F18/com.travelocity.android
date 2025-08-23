package mi1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ii1.C34631c;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import li1.LXOverviewDataModel;
import md3.AbstractC52073a;
import mi1.C52292t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p707wk.ActivityLocationMapDialog;
import p707wk.ActivityMap;
import p707wk.ActivityMapMarker;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qq1.C62931l;
import qq1.C62942w;
import qr1.C62963h;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import yq1.C85920f0;
import yq1.DynamicMapData;

/* compiled from: LocationComponent.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aQ\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\t\u001a\u0004\u0018\u00010\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b#\u0010$\u001a/\u0010)\u001a\u00020\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u001bH\u0003¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010-\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b-\u0010.\"\"\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lli1/f;", "result", "Lke/l;", "clientSideAnalytics", "triggerAnalytics", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "egMapConfig", "egFullMapConfig", "", "p", "(Landroidx/compose/ui/Modifier;Lli1/f;Lke/l;Lke/l;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/runtime/a;II)V", "Lwk/r3$d;", "trigger", "Lkotlin/Function0;", "onClick", Defaults.ABLY_VERSION_PARAM, "(Lwk/r3$d;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lwk/r3$g;", "dataModel", "k", "(Landroidx/compose/ui/Modifier;Lwk/r3$g;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lwk/r3;", "data", "onDismiss", "Ln0/i1;", "Lcom/expedia/android/maps/api/MapFeature;", "activityCardDetail", "Lcq1/v;", "o", "(Lwk/r3;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/runtime/a;II)Lcq1/v;", "Lyq1/a;", "egdsBasicMapSchema", "egMapConfiguration", "t", "(Lyq1/a;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/runtime/a;I)V", "", "Lwk/a4$b;", "markerList", "mapFeature", "i", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lcom/expedia/android/maps/api/MapFeature;Landroidx/compose/runtime/a;I)V", "Lwk/e4$e;", "content", "m", "(Landroidx/compose/ui/Modifier;Lwk/e4$e;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "A", "()Ln0/i1;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mi1.t */
/* loaded from: classes18.dex */
public final class C52292t {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC53449i1<MapFeature> f209336a = C53513x2.m167685f(null, null, 2, null);

    /* compiled from: LocationComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mi1.t$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f209337d;

        /* renamed from: e */
        public final /* synthetic */ ActivityMapMarker.PlaceCard f209338e;

        /* compiled from: LocationComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mi1.t$a$a, reason: collision with other inner class name */
        public static final class C89975a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final C89975a f209339d = new C89975a();

            /* renamed from: a */
            public final void m164440a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m164440a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mi1.t$a$b */
        public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f209340d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C3673l0 c3673l0) {
                super(1);
                this.f209340d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f209340d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: mi1.t$a$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f209341d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f209342e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f209343f;

            /* renamed from: g */
            public final /* synthetic */ Modifier f209344g;

            /* renamed from: h */
            public final /* synthetic */ ActivityMapMarker.PlaceCard f209345h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, Modifier modifier, ActivityMapMarker.PlaceCard placeCard) {
                super(2);
                this.f209342e = constraintLayoutScope;
                this.f209343f = function0;
                this.f209344g = modifier;
                this.f209345h = placeCard;
                this.f209341d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                Unit unit;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f209342e.getHelpersHashCode();
                this.f209342e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f209342e;
                interfaceC3048a.mo12271u(713586478);
                C3662g c3662gM15583a = constraintLayoutScope.m15582q().m15583a();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM48388j4 = c18518c.m48388j4(interfaceC3048a, i15);
                float fM48183J4 = c18518c.m48183J4(interfaceC3048a, i15);
                Modifier modifierM7351n = C1998d1.m7351n(companion, c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), fM48183J4, fM48388j4);
                interfaceC3048a.mo12271u(-1639533160);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C89975a.f209339d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM7351n, c3662gM15583a, (Function1) objMo12199O);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                Modifier modifierM7560D = C2043r1.m7560D(modifierM15580o, companion2.m12809l(), true);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048a, i15)), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7560D);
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
                C52292t.m164425m(this.f209344g, this.f209345h.getTag(), interfaceC3048a, 0);
                EgdsHeading egdsHeading = this.f209345h.getPrimary().getEgdsHeading();
                interfaceC3048a.mo12271u(-1482622941);
                if (egdsHeading != null) {
                    C62931l.m195906b(null, egdsHeading, null, null, 0, interfaceC3048a, 0, 29);
                }
                interfaceC3048a.mo12262r();
                List<ActivityMapMarker.Secondary> listM251170b = this.f209345h.m251170b();
                interfaceC3048a.mo12271u(-1482617329);
                if (listM251170b != null) {
                    List<ActivityMapMarker.Secondary> list = listM251170b;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        EgdsPlainText egdsPlainText = ((ActivityMapMarker.Secondary) it.next()).getEgdsPlainText();
                        interfaceC3048a.mo12271u(-1482615193);
                        if (egdsPlainText == null) {
                            unit = null;
                        } else {
                            C62942w.m195928b(egdsPlainText, null, 0, 0, null, interfaceC3048a, 0, 30);
                            unit = Unit.f159932a;
                        }
                        interfaceC3048a.mo12262r();
                        arrayList.add(unit);
                    }
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
                if (this.f209342e.getHelpersHashCode() != helpersHashCode) {
                    this.f209343f.invoke();
                }
            }
        }

        public a(Modifier modifier, ActivityMapMarker.PlaceCard placeCard) {
            this.f209337d = modifier;
            this.f209338e = placeCard;
        }

        /* renamed from: a */
        public final void m164439a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1682992509, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.ActivityPlaceCard.<anonymous>.<anonymous>.<anonymous> (LocationComponent.kt:243)");
            }
            Modifier modifier = this.f209337d;
            ActivityMapMarker.PlaceCard placeCard = this.f209338e;
            interfaceC3048a.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new c(constraintLayoutScope, 0, pairM15574j.m122968b(), modifier, placeCard)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164439a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LocationComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mi1.t$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<MapFeature> f209346d;

        /* renamed from: e */
        public final /* synthetic */ ActivityLocationMapDialog f209347e;

        /* renamed from: f */
        public final /* synthetic */ EGMapConfiguration f209348f;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"mi1/t$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: mi1.t$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC53449i1 f209349a;

            public a(InterfaceC53449i1 interfaceC53449i1) {
                this.f209349a = interfaceC53449i1;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f209349a.setValue(null);
            }
        }

        public b(InterfaceC53449i1<MapFeature> interfaceC53449i1, ActivityLocationMapDialog activityLocationMapDialog, EGMapConfiguration eGMapConfiguration) {
            this.f209346d = interfaceC53449i1;
            this.f209347e = activityLocationMapDialog;
            this.f209348f = eGMapConfiguration;
        }

        /* renamed from: h */
        public static final InterfaceC53418c0 m164442h(InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new a(interfaceC53449i1);
        }

        /* renamed from: g */
        public final void m164443g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-51070174, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.FullScreenMap.<anonymous> (LocationComponent.kt:191)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "FullScreenMap");
            ActivityLocationMapDialog activityLocationMapDialog = this.f209347e;
            EGMapConfiguration eGMapConfiguration = this.f209348f;
            InterfaceC53449i1<MapFeature> interfaceC53449i1 = this.f209346d;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C52292t.m164432t(C34631c.m103248l(activityLocationMapDialog.getDynamicMap().getActivityMap().getEgMap().getEgdsBasicMap(), false, 1, null), eGMapConfiguration, interfaceC3048a, 0);
            C52292t.m164421i(activityLocationMapDialog.getDynamicMap().getActivityMap().m250917b(), c2024l.mo7508d(companion, companion2.m12799b()), interfaceC53449i1.getValue(), interfaceC3048a, MapFeature.$stable << 6);
            interfaceC3048a.mo12244l();
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(1441468015);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f209346d);
            final InterfaceC53449i1<MapFeature> interfaceC53449i12 = this.f209346d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mi1.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52292t.b.m164442h(interfaceC53449i12, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164443g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: A */
    public static final InterfaceC53449i1<MapFeature> m164412A() {
        return f209336a;
    }

    /* renamed from: i */
    public static final void m164421i(final List<ActivityMap.Marker> list, final Modifier modifier, final MapFeature mapFeature, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(669298747);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(mapFeature) : interfaceC3048aMo12172C.mo12203Q(mapFeature) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(669298747, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.ActivityPlaceCard (LocationComponent.kt:228)");
            }
            if (mapFeature != null) {
                ActivityMapMarker.PlaceCard placeCard = list.get(Integer.parseInt(mapFeature.getId())).getActivityMapMarker().getPlaceCard();
                interfaceC3048aMo12172C.mo12271u(165941152);
                if (placeCard != null) {
                    C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-1682992509, true, new a(modifier, placeCard), interfaceC3048aMo12172C, 54)), EnumC68177b.f272713e, null, null, EnumC68178c.f272727d, false, false, 108, null), C1998d1.m7350m(C2043r1.m7561E(C3519q2.m15206a(modifier, "PlaceCard"), null, false, 3, null), 0.0f, 0.0f, 3, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52292t.m164422j(list, modifier, mapFeature, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m164422j(List list, Modifier modifier, MapFeature mapFeature, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164421i(list, modifier, mapFeature, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a7  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164423k(final androidx.compose.p019ui.Modifier r22, final p707wk.ActivityLocationMapDialog.Trigger r23, com.expedia.android.maps.api.configuration.EGMapConfiguration r24, final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mi1.C52292t.m164423k(androidx.compose.ui.Modifier, wk.r3$g, com.expedia.android.maps.api.configuration.EGMapConfiguration, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m164424l(Modifier modifier, ActivityLocationMapDialog.Trigger trigger, EGMapConfiguration eGMapConfiguration, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164423k(modifier, trigger, eGMapConfiguration, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m164425m(final Modifier modifier, final ActivityMapMarker.Tag tag, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1078596314);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tag) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1078596314, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.ActivityTag (LocationComponent.kt:284)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            Integer numM195972m = C62963h.m195972m(tag.getIcon().getIcon().getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12271u(-1717196955);
            if (numM195972m != null) {
                C18470y.m46501b(C71326e.m223049c(numM195972m.intValue(), interfaceC3048aMo12172C, 0), EnumC59867a.f237976g, null, tag.getIcon().getIcon().getDescription(), EnumC59869c.f237993d, interfaceC3048aMo12172C, 24624, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(tag.getText(), new AbstractC52073a.a(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52292t.m164426n(modifier, tag, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m164426n(Modifier modifier, ActivityMapMarker.Tag tag, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164425m(modifier, tag, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final FullScreenDialogData m164427o(ActivityLocationMapDialog activityLocationMapDialog, EGMapConfiguration eGMapConfiguration, Function0<Unit> function0, InterfaceC53449i1<MapFeature> interfaceC53449i1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(249556965);
        InterfaceC53449i1<MapFeature> interfaceC53449i1M167685f = (i15 & 8) != 0 ? C53513x2.m167685f(null, null, 2, null) : interfaceC53449i1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(249556965, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.FullScreenMap (LocationComponent.kt:185)");
        }
        FullScreenDialogData fullScreenDialogData = new FullScreenDialogData(activityLocationMapDialog.getDialog().getEgdsFullScreenDialog().getToolbar().getEgdsDialogToolbar().getTitle(), null, null, null, null, function0, C76975c.m241308e(-51070174, true, new b(interfaceC53449i1M167685f, activityLocationMapDialog, eGMapConfiguration), interfaceC3048a, 54), 0, activityLocationMapDialog.getDialog().getEgdsFullScreenDialog().getToolbar().getEgdsDialogToolbar().getCloseText(), 158, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fullScreenDialogData;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164428p(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final li1.LXOverviewDataModel r28, ke.ClientSideAnalytics r29, ke.ClientSideAnalytics r30, com.expedia.android.maps.api.configuration.EGMapConfiguration r31, com.expedia.android.maps.api.configuration.EGMapConfiguration r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mi1.C52292t.m164428p(androidx.compose.ui.Modifier, li1.f, ke.l, ke.l, com.expedia.android.maps.api.configuration.EGMapConfiguration, com.expedia.android.maps.api.configuration.EGMapConfiguration, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m164429q(Modifier modifier, LXOverviewDataModel lXOverviewDataModel, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, EGMapConfiguration eGMapConfiguration, EGMapConfiguration eGMapConfiguration2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164428p(modifier, lXOverviewDataModel, clientSideAnalytics, clientSideAnalytics2, eGMapConfiguration, eGMapConfiguration2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m164430r(C20520z c20520z, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        c20520z.m59847g();
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m164431s(FullScreenDialogData fullScreenDialogData, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, C20520z c20520z) {
        if (fullScreenDialogData != null) {
            c20520z.m59848h(fullScreenDialogData);
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m164432t(final DynamicMapData dynamicMapData, final EGMapConfiguration eGMapConfiguration, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-560605597);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(dynamicMapData) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(eGMapConfiguration) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-560605597, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.Map (LocationComponent.kt:216)");
            }
            C85920f0.m269832x(dynamicMapData, null, eGMapConfiguration, null, false, false, null, null, null, false, null, null, null, null, null, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 3) & 896), 0, 32762);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52292t.m164433u(dynamicMapData, eGMapConfiguration, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m164433u(DynamicMapData dynamicMapData, EGMapConfiguration eGMapConfiguration, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164432t(dynamicMapData, eGMapConfiguration, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m164434v(final ActivityLocationMapDialog.OnActivityMapDialogTrigger onActivityMapDialogTrigger, final Function0<Unit> function0, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(628963029);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onActivityMapDialogTrigger) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(628963029, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.MapLink (LocationComponent.kt:140)");
            }
            String label = onActivityMapDialogTrigger.getLabel();
            if (label == null) {
                label = "";
            }
            C18409b0.m45711a(new AbstractC72106j.c(label, EnumC72105i.f289076g, false, false, 0.0f, 0, onActivityMapDialogTrigger.getAccessibility(), 60, null), modifier, function0, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | ((i15 >> 3) & 112) | ((i15 << 3) & 896), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52292t.m164435w(onActivityMapDialogTrigger, function0, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m164435w(ActivityLocationMapDialog.OnActivityMapDialogTrigger onActivityMapDialogTrigger, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164434v(onActivityMapDialogTrigger, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
