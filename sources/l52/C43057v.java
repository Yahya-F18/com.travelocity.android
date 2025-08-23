package l52;

import android.content.res.Resources;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.EGDSColorTheme;
import du3.C23268a;
import e52.C24064h;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import ke.FarePriceMatchPromisePresentation;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l52.C43057v;
import md0.cx0;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p396l2.C42769r;
import p415lq.ClientActionFragment;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FareHeading;
import p714wr.FlightsFareInformationCard;
import p723x0.C81225c;
import p760y0.SnapshotStateMap;
import qq1.C62931l;
import s72.C68042r;
import sd3.C68270a;
import tz2.InterfaceC74590v;
import xd3.EGDSTeamExpandoListItemWithNoChevron;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: FareInformationCardExpandoVariant.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÇ\u0001\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u00152\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aQ\u0010&\u001a\u00020\f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0003¢\u0006\u0004\b&\u0010'\u001a;\u0010(\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0011\u001a\u00020\u000fH\u0003¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010*\u001a\u00020\f2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b*\u0010+\u001a\u0095\u0001\u0010.\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020 2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u001c\b\u0002\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\f\u0018\u00010\u00152\u0016\b\u0002\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nH\u0003¢\u0006\u0004\b.\u0010/¨\u00062²\u0006\u000e\u00100\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwr/l7;", "data", "Le52/h;", "actionHandler", "Landroidx/compose/ui/Modifier;", "modifier", "", "amenityHighlight", "Lmd0/cx0;", "fareState", "", "Lkotlin/Function0;", "", "actionsOnClick", "Ly0/x;", "", "dialogState", "isExpanded", "containerExpanded", "", "expandedIndex", "Lkotlin/Function2;", "Llq/j;", "onToggleStatusChanged", "Lkotlin/Function1;", "onExpandStatusChanged", "r", "(Lwr/l7;Le52/h;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/cx0;Ljava/util/List;Ly0/x;ZLjava/lang/Boolean;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Ltz2/v;", "tracking", "D", "(ZLwr/l7;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lge/g4;", "fareName", "Lwr/o1;", "heading", "o", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Lge/g4;Lwr/o1;Lmd0/cx0;ZLandroidx/compose/runtime/a;II)V", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lwr/o1;Lge/g4;ZLandroidx/compose/runtime/a;I)V", "i", "(Lwr/o1;Landroidx/compose/runtime/a;I)V", "Lke/q1;", "farePriceMatchPromisePresentation", "m", "(Lwr/l7;Le52/h;Lmd0/cx0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Lke/q1;Ly0/x;Lkotlin/jvm/functions/Function2;Ljava/util/List;Landroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l52.v */
/* loaded from: classes19.dex */
public final class C43057v {

    /* compiled from: FareInformationCardExpandoVariant.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l52.v$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f171662d;

        public a(String str) {
            this.f171662d = str;
        }

        /* renamed from: a */
        public final void m135773a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(543181432, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareHeading.<anonymous>.<anonymous>.<anonymous> (FareInformationCardExpandoVariant.kt:332)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            C18465v0.m46468a(this.f171662d, new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208136g, 0, null, 12, null), modifierM7352o, 0, EnumC39133a.f151749g.getMaxLines(), null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 40);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m135773a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FareInformationCardExpandoVariant.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l52.v$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f171663d;

        /* renamed from: e */
        public final /* synthetic */ float f171664e;

        /* renamed from: f */
        public final /* synthetic */ String f171665f;

        /* renamed from: g */
        public final /* synthetic */ FareHeading f171666g;

        /* renamed from: h */
        public final /* synthetic */ EgdsHeading f171667h;

        /* renamed from: i */
        public final /* synthetic */ boolean f171668i;

        /* renamed from: j */
        public final /* synthetic */ EGDSColorTheme f171669j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC31158c f171670k;

        /* renamed from: l */
        public final /* synthetic */ cx0 f171671l;

        public b(float f14, float f15, String str, FareHeading fareHeading, EgdsHeading egdsHeading, boolean z14, EGDSColorTheme eGDSColorTheme, AbstractC31158c abstractC31158c, cx0 cx0Var) {
            this.f171663d = f14;
            this.f171664e = f15;
            this.f171665f = str;
            this.f171666g = fareHeading;
            this.f171667h = egdsHeading;
            this.f171668i = z14;
            this.f171669j = eGDSColorTheme;
            this.f171670k = abstractC31158c;
            this.f171671l = cx0Var;
        }

        /* renamed from: a */
        public final void m135774a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1615076539, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCardExpandoHeader.<anonymous> (FareInformationCardExpandoVariant.kt:256)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), this.f171663d, 0.0f, this.f171664e, 0.0f, 10, null);
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            String str = this.f171665f;
            FareHeading fareHeading = this.f171666g;
            EgdsHeading egdsHeading = this.f171667h;
            boolean z14 = this.f171668i;
            EGDSColorTheme eGDSColorTheme = this.f171669j;
            AbstractC31158c abstractC31158c = this.f171670k;
            cx0 cx0Var = this.f171671l;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12809l, interfaceC3048a, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C43057v.m135757k(InterfaceC2035o1.m7538e(C2038p1.f10238a, companion, 1.0f, false, 2, null), str, fareHeading, egdsHeading, z14, interfaceC3048a, 0);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-503566168);
            Iterator<T> it = fareHeading.m254781b().iterator();
            while (it.hasNext()) {
                boolean z15 = z14;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C43058v0.m135790c(((FareHeading.FarePricing) it.next()).getFarePricing(), cx0Var, z15, C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C42759h.m134762p(BoxWithConstraints.mo7530f() * 0.45f), 1, null), interfaceC3048a3, 0, 0);
                interfaceC3048a2 = interfaceC3048a3;
                z14 = z15;
            }
            interfaceC3048a2.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7557A(companion3, c18518c.m48517z5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            C2801r1.m11139a(abstractC31158c, null, C3519q2.m15206a(C2043r1.m7580o(companion3, c18518c.m48172I1(interfaceC3048a2, i16)), "TriggerIcon"), eGDSColorTheme.getOnSurface(), interfaceC3048a2, 48, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m135774a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FareInformationCardExpandoVariant.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l52.v$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Boolean f171672d;

        /* renamed from: e */
        public final /* synthetic */ Integer f171673e;

        /* renamed from: f */
        public final /* synthetic */ boolean f171674f;

        /* renamed from: g */
        public final /* synthetic */ FlightsFareInformationCard f171675g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f171676h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f171677i;

        /* renamed from: j */
        public final /* synthetic */ String f171678j;

        /* renamed from: k */
        public final /* synthetic */ cx0 f171679k;

        /* renamed from: l */
        public final /* synthetic */ C24064h f171680l;

        /* renamed from: m */
        public final /* synthetic */ FarePriceMatchPromisePresentation f171681m;

        /* renamed from: n */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f171682n;

        /* renamed from: o */
        public final /* synthetic */ Function2<Boolean, ClientActionFragment, Unit> f171683o;

        /* renamed from: p */
        public final /* synthetic */ List<Function0<Unit>> f171684p;

        /* compiled from: FareInformationCardExpandoVariant.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: l52.v$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3143y f171685d;

            /* renamed from: e */
            public final /* synthetic */ boolean f171686e;

            /* renamed from: f */
            public final /* synthetic */ String f171687f;

            /* renamed from: g */
            public final /* synthetic */ FlightsFareInformationCard f171688g;

            /* renamed from: h */
            public final /* synthetic */ String f171689h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f171690i;

            /* renamed from: j */
            public final /* synthetic */ Function1<Boolean, Unit> f171691j;

            /* renamed from: k */
            public final /* synthetic */ String f171692k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC2006f1 f171693l;

            /* renamed from: m */
            public final /* synthetic */ cx0 f171694m;

            /* renamed from: n */
            public final /* synthetic */ Boolean f171695n;

            /* renamed from: o */
            public final /* synthetic */ InterfaceC84103o0 f171696o;

            /* renamed from: p */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f171697p;

            /* renamed from: q */
            public final /* synthetic */ Integer f171698q;

            /* renamed from: r */
            public final /* synthetic */ InterfaceC3127m f171699r;

            /* compiled from: FareInformationCardExpandoVariant.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCardExpandoVariantKt$FareInformationCardExpandoVariant$3$2$3$1", m123675f = "FareInformationCardExpandoVariant.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: l52.v$c$a$a, reason: collision with other inner class name */
            public static final class C89898a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f171700d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f171701e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f171702f;

                /* renamed from: g */
                public final /* synthetic */ Integer f171703g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC3127m f171704h;

                /* renamed from: i */
                public final /* synthetic */ C3143y f171705i;

                /* compiled from: FareInformationCardExpandoVariant.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCardExpandoVariantKt$FareInformationCardExpandoVariant$3$2$3$1$1", m123675f = "FareInformationCardExpandoVariant.kt", m123676l = {197}, m123677m = "invokeSuspend")
                /* renamed from: l52.v$c$a$a$a, reason: collision with other inner class name */
                public static final class C89899a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f171706d;

                    /* renamed from: e */
                    public final /* synthetic */ InterfaceC53449i1<Boolean> f171707e;

                    /* renamed from: f */
                    public final /* synthetic */ Integer f171708f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC3127m f171709g;

                    /* renamed from: h */
                    public final /* synthetic */ C3143y f171710h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89899a(InterfaceC53449i1<Boolean> interfaceC53449i1, Integer num, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super C89899a> continuation) {
                        super(2, continuation);
                        this.f171707e = interfaceC53449i1;
                        this.f171708f = num;
                        this.f171709g = interfaceC3127m;
                        this.f171710h = c3143y;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C89899a(this.f171707e, this.f171708f, this.f171709g, this.f171710h, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Integer num;
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f171706d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            if (Intrinsics.m123810e(this.f171707e.getValue(), Boxing.m123669a(true)) && (num = this.f171708f) != null && num.intValue() == 3) {
                                this.f171709g.mo12901p(true);
                                this.f171706d = 1;
                                if (C84143y0.m264760b(100L, this) == objM68194g) {
                                    return objM68194g;
                                }
                            }
                            return Unit.f159932a;
                        }
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                        this.f171710h.m13095g();
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89899a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89898a(InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, Integer num, InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super C89898a> continuation) {
                    super(2, continuation);
                    this.f171701e = interfaceC84103o0;
                    this.f171702f = interfaceC53449i1;
                    this.f171703g = num;
                    this.f171704h = interfaceC3127m;
                    this.f171705i = c3143y;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C89898a(this.f171701e, this.f171702f, this.f171703g, this.f171704h, this.f171705i, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f171700d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    C84086k.m264625d(this.f171701e, null, null, new C89899a(this.f171702f, this.f171703g, this.f171704h, this.f171705i, null), 3, null);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89898a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(C3143y c3143y, boolean z14, String str, FlightsFareInformationCard flightsFareInformationCard, String str2, InterfaceC74590v interfaceC74590v, Function1<? super Boolean, Unit> function1, String str3, InterfaceC2006f1 interfaceC2006f1, cx0 cx0Var, Boolean bool, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, Integer num, InterfaceC3127m interfaceC3127m) {
                this.f171685d = c3143y;
                this.f171686e = z14;
                this.f171687f = str;
                this.f171688g = flightsFareInformationCard;
                this.f171689h = str2;
                this.f171690i = interfaceC74590v;
                this.f171691j = function1;
                this.f171692k = str3;
                this.f171693l = interfaceC2006f1;
                this.f171694m = cx0Var;
                this.f171695n = bool;
                this.f171696o = interfaceC84103o0;
                this.f171697p = interfaceC53449i1;
                this.f171698q = num;
                this.f171699r = interfaceC3127m;
            }

            /* renamed from: i */
            public static final Unit m135784i(final boolean z14, String str, final FlightsFareInformationCard flightsFareInformationCard, String str2, final InterfaceC74590v interfaceC74590v, final Function1 function1, InterfaceC77038w clearAndSetSemantics) {
                String str3;
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                if (z14) {
                    String accessibilityMessage = flightsFareInformationCard.getAccessibilityMessage();
                    str3 = str + ". " + (accessibilityMessage != null ? accessibilityMessage : "");
                } else {
                    String accessibilityMessage2 = flightsFareInformationCard.getAccessibilityMessage();
                    str3 = str2 + ". " + (accessibilityMessage2 != null ? accessibilityMessage2 : "");
                }
                C77035t.m241664t0(clearAndSetSemantics, str3);
                C77035t.m241593B(clearAndSetSemantics, null, new Function0() { // from class: l52.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C43057v.c.a.m135785k(z14, flightsFareInformationCard, interfaceC74590v, function1));
                    }
                }, 1, null);
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final boolean m135785k(boolean z14, FlightsFareInformationCard flightsFareInformationCard, InterfaceC74590v interfaceC74590v, Function1 function1) {
                C43057v.m135746D(z14, flightsFareInformationCard, interfaceC74590v, function1);
                return true;
            }

            /* renamed from: h */
            public final void m135786h(InterfaceC3048a interfaceC3048a, int i14) {
                EgdsHeading egdsHeading;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-679438844, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCardExpandoVariant.<anonymous>.<anonymous> (FareInformationCardExpandoVariant.kt:165)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, this.f171685d), false, null, 3, null), "FareInformationCardExpandoHeader");
                interfaceC3048a.mo12271u(1145779023);
                boolean zMo12274v = interfaceC3048a.mo12274v(this.f171686e) | interfaceC3048a.mo12268t(this.f171687f) | interfaceC3048a.mo12203Q(this.f171688g) | interfaceC3048a.mo12268t(this.f171689h) | interfaceC3048a.mo12203Q(this.f171690i) | interfaceC3048a.mo12268t(this.f171691j);
                final boolean z14 = this.f171686e;
                final String str = this.f171687f;
                final FlightsFareInformationCard flightsFareInformationCard = this.f171688g;
                final String str2 = this.f171689h;
                final InterfaceC74590v interfaceC74590v = this.f171690i;
                final Function1<Boolean, Unit> function1 = this.f171691j;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function12 = new Function1() { // from class: l52.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43057v.c.a.m135784i(z14, str, flightsFareInformationCard, str2, interfaceC74590v, function1, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(function12);
                    objMo12199O = function12;
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
                Iterator<T> it = this.f171688g.m254583g().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        egdsHeading = null;
                        break;
                    } else {
                        egdsHeading = ((FlightsFareInformationCard.FareDetail) it.next()).getEgdsTextWrapper().getEgdsHeading();
                        if (egdsHeading != null) {
                            break;
                        }
                    }
                }
                C43057v.m135761o(modifierM241495c, this.f171692k, this.f171693l, egdsHeading, this.f171688g.getHeading().getFareHeading(), this.f171694m, this.f171686e, interfaceC3048a, 0, 0);
                Boolean bool = this.f171695n;
                interfaceC3048a.mo12271u(1145817647);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f171696o) | interfaceC3048a.mo12268t(this.f171697p) | interfaceC3048a.mo12268t(this.f171698q) | interfaceC3048a.mo12203Q(this.f171699r);
                InterfaceC84103o0 interfaceC84103o0 = this.f171696o;
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f171697p;
                Integer num = this.f171698q;
                InterfaceC3127m interfaceC3127m = this.f171699r;
                C3143y c3143y = this.f171685d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    C89898a c89898a = new C89898a(interfaceC84103o0, interfaceC53449i1, num, interfaceC3127m, c3143y, null);
                    interfaceC3048a.mo12187I(c89898a);
                    objMo12199O2 = c89898a;
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m135786h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: FareInformationCardExpandoVariant.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l52.v$c$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsFareInformationCard f171711d;

            /* renamed from: e */
            public final /* synthetic */ C24064h f171712e;

            /* renamed from: f */
            public final /* synthetic */ cx0 f171713f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC2006f1 f171714g;

            /* renamed from: h */
            public final /* synthetic */ FarePriceMatchPromisePresentation f171715h;

            /* renamed from: i */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f171716i;

            /* renamed from: j */
            public final /* synthetic */ Function2<Boolean, ClientActionFragment, Unit> f171717j;

            /* renamed from: k */
            public final /* synthetic */ List<Function0<Unit>> f171718k;

            /* JADX WARN: Multi-variable type inference failed */
            public b(FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, cx0 cx0Var, InterfaceC2006f1 interfaceC2006f1, FarePriceMatchPromisePresentation farePriceMatchPromisePresentation, SnapshotStateMap<String, Boolean> snapshotStateMap, Function2<? super Boolean, ? super ClientActionFragment, Unit> function2, List<? extends Function0<Unit>> list) {
                this.f171711d = flightsFareInformationCard;
                this.f171712e = c24064h;
                this.f171713f = cx0Var;
                this.f171714g = interfaceC2006f1;
                this.f171715h = farePriceMatchPromisePresentation;
                this.f171716i = snapshotStateMap;
                this.f171717j = function2;
                this.f171718k = list;
            }

            /* renamed from: a */
            public final void m135787a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1661624419, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCardExpandoVariant.<anonymous>.<anonymous> (FareInformationCardExpandoVariant.kt:203)");
                }
                C43057v.m135759m(this.f171711d, this.f171712e, this.f171713f, Modifier.INSTANCE, this.f171714g, this.f171715h, this.f171716i, this.f171717j, this.f171718k, interfaceC3048a, 3072, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m135787a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Boolean bool, Integer num, boolean z14, FlightsFareInformationCard flightsFareInformationCard, InterfaceC74590v interfaceC74590v, Function1<? super Boolean, Unit> function1, String str, cx0 cx0Var, C24064h c24064h, FarePriceMatchPromisePresentation farePriceMatchPromisePresentation, SnapshotStateMap<String, Boolean> snapshotStateMap, Function2<? super Boolean, ? super ClientActionFragment, Unit> function2, List<? extends Function0<Unit>> list) {
            this.f171672d = bool;
            this.f171673e = num;
            this.f171674f = z14;
            this.f171675g = flightsFareInformationCard;
            this.f171676h = interfaceC74590v;
            this.f171677i = function1;
            this.f171678j = str;
            this.f171679k = cx0Var;
            this.f171680l = c24064h;
            this.f171681m = farePriceMatchPromisePresentation;
            this.f171682n = snapshotStateMap;
            this.f171683o = function2;
            this.f171684p = list;
        }

        /* renamed from: k */
        public static final InterfaceC53449i1 m135778k(Boolean bool, Integer num, InterfaceC53449i1 interfaceC53449i1) {
            if (bool == null || num == null || num.intValue() != 3 || Intrinsics.m123810e(interfaceC53449i1.getValue(), bool)) {
                bool = null;
            }
            return C53513x2.m167685f(bool, null, 2, null);
        }

        /* renamed from: m */
        public static final Unit m135779m(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m135780n(boolean z14, FlightsFareInformationCard flightsFareInformationCard, InterfaceC74590v interfaceC74590v, Function1 function1, boolean z15) {
            C43057v.m135746D(z14, flightsFareInformationCard, interfaceC74590v, function1);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m135781i(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(paddingValues) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-841700728, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareInformationCardExpandoVariant.<anonymous> (FareInformationCardExpandoVariant.kt:130)");
            }
            interfaceC3048a.mo12271u(-746116734);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048a.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
            interfaceC3048a.mo12271u(-746112026);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            Object[] objArr = new Object[0];
            interfaceC3048a.mo12271u(-746109237);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f171672d) | interfaceC3048a.mo12268t(this.f171673e);
            final Boolean bool = this.f171672d;
            final Integer num = this.f171673e;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: l52.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C43057v.c.m135778k(bool, num, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O3, interfaceC3048a, 0, 6);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                interfaceC3048a.mo12187I(c53498u);
                objMo12199O4 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O4).getCoroutineScope();
            String strM223057b = C71330i.m223057b(C18376R.string.accessibility_cont_desc_expanded, interfaceC3048a, 0);
            String strM223057b2 = C71330i.m223057b(C18376R.string.accessibility_cont_desc_collapsed, interfaceC3048a, 0);
            interfaceC53449i1.setValue(this.f171672d);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-746087969);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: l52.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43057v.c.m135779m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(C77028m.m241498f(companion2, false, (Function1) objMo12199O5, 1, null), 0.0f, 1, null);
            interfaceC3048a.mo12271u(-746084199);
            float fM48461s5 = this.f171674f ? C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b) : paddingValues.getBottom();
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, fM48461s5, 7, null), "FareInformationCardExpandoList");
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-679438844, true, new a(c3143y, this.f171674f, strM223057b, this.f171675g, strM223057b2, this.f171676h, this.f171677i, this.f171678j, paddingValues, this.f171679k, this.f171672d, coroutineScope, interfaceC53449i12, this.f171673e, interfaceC3127m), interfaceC3048a, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(1661624419, true, new b(this.f171675g, this.f171680l, this.f171679k, paddingValues, this.f171681m, this.f171682n, this.f171683o, this.f171684p), interfaceC3048a, 54);
            boolean z14 = this.f171674f;
            interfaceC3048a.mo12271u(-746072006);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f171674f) | interfaceC3048a.mo12203Q(this.f171675g) | interfaceC3048a.mo12203Q(this.f171676h) | interfaceC3048a.mo12268t(this.f171677i);
            final boolean z15 = this.f171674f;
            final FlightsFareInformationCard flightsFareInformationCard = this.f171675g;
            final InterfaceC74590v interfaceC74590v = this.f171676h;
            final Function1<Boolean, Unit> function1 = this.f171677i;
            Object objMo12199O6 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: l52.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C43057v.c.m135780n(z15, flightsFareInformationCard, interfaceC74590v, function1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O6);
            }
            interfaceC3048a.mo12262r();
            C68270a.m214173a(C41062e.m123518e(new EGDSTeamExpandoListItemWithNoChevron(interfaceC76973aM241308e, interfaceC76973aM241308e2, z14, (Function1) objMo12199O6, false)), modifierM15206a, false, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m135781i(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: D */
    public static final void m135746D(boolean z14, FlightsFareInformationCard flightsFareInformationCard, InterfaceC74590v interfaceC74590v, Function1<? super Boolean, Unit> function1) {
        FlightsFareInformationCard.CollapseAnalytic collapseAnalytic;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!z14));
        }
        if (!z14 || (collapseAnalytic = (FlightsFareInformationCard.CollapseAnalytic) CollectionsKt.firstOrNull(flightsFareInformationCard.m254581e())) == null) {
            return;
        }
        C68042r.m213549l(interfaceC74590v, collapseAnalytic.getClientSideAnalytics());
    }

    /* renamed from: i */
    public static final void m135755i(final FareHeading fareHeading, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2098894334);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(fareHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2098894334, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.BadgeComposable (FareInformationCardExpandoVariant.kt:347)");
            }
            if (C43037m.m135655q(fareHeading)) {
                interfaceC3048aMo12172C.mo12271u(-945179940);
                C43037m.m135650l(fareHeading, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (C43037m.m135654p(fareHeading)) {
                interfaceC3048aMo12172C.mo12271u(-945095651);
                C43037m.m135648j(fareHeading, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-945046454);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l52.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43057v.m135756j(fareHeading, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m135756j(FareHeading fareHeading, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135755i(fareHeading, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m135757k(final Modifier modifier, final String str, final FareHeading fareHeading, final EgdsHeading egdsHeading, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        float fM48461s52;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(334284129);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(fareHeading) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsHeading) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(334284129, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.fareInformationCard.FareHeading (FareInformationCardExpandoVariant.kt:307)");
            }
            boolean z15 = C43037m.m135655q(fareHeading) || C43037m.m135654p(fareHeading);
            if (z15 || str != null) {
                interfaceC3048aMo12172C.mo12271u(-911102998);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-911037526);
                fM48461s5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM7350m = C1998d1.m7350m(modifier, 0.0f, fM48461s5, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            m135755i(fareHeading, interfaceC3048aMo12172C, (i15 >> 6) & 14);
            interfaceC3048aMo12172C.mo12271u(1917213047);
            if (egdsHeading != null) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                if (z15) {
                    interfaceC3048aMo12172C.mo12271u(-943167101);
                    fM48461s52 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                } else {
                    interfaceC3048aMo12172C.mo12271u(-943166269);
                    fM48461s52 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C1998d1.m7352o(companion2, 0.0f, fM48461s52, 0.0f, 0.0f, 13, null), egdsHeading, z14 ? EnumC39133a.f151753k : EnumC39133a.f151749g, um0.f202306m, 0, interfaceC3048aMo12172C, 3072, 16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1917226198);
            if (str != null) {
                C1811f.m6364d(c2044s, !z14, null, null, null, null, C76975c.m241308e(543181432, true, new a(str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 30);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l52.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43057v.m135758l(modifier, str, fareHeading, egdsHeading, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m135758l(Modifier modifier, String str, FareHeading fareHeading, EgdsHeading egdsHeading, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135757k(modifier, str, fareHeading, egdsHeading, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135759m(final p714wr.FlightsFareInformationCard r31, final e52.C24064h r32, final md0.cx0 r33, androidx.compose.p019ui.Modifier r34, androidx.compose.foundation.layout.InterfaceC2006f1 r35, ke.FarePriceMatchPromisePresentation r36, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r37, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, kotlin.Unit> r38, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43057v.m135759m(wr.l7, e52.h, md0.cx0, androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, ke.q1, y0.x, kotlin.jvm.functions.Function2, java.util.List, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m135760n(FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, cx0 cx0Var, Modifier modifier, InterfaceC2006f1 interfaceC2006f1, FarePriceMatchPromisePresentation farePriceMatchPromisePresentation, SnapshotStateMap snapshotStateMap, Function2 function2, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m135759m(flightsFareInformationCard, c24064h, cx0Var, modifier, interfaceC2006f1, farePriceMatchPromisePresentation, snapshotStateMap, function2, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135761o(androidx.compose.p019ui.Modifier r17, java.lang.String r18, androidx.compose.foundation.layout.InterfaceC2006f1 r19, final ge.EgdsHeading r20, final p714wr.FareHeading r21, final md0.cx0 r22, final boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43057v.m135761o(androidx.compose.ui.Modifier, java.lang.String, androidx.compose.foundation.layout.f1, ge.g4, wr.o1, md0.cx0, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m135762p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m135763q(Modifier modifier, String str, InterfaceC2006f1 interfaceC2006f1, EgdsHeading egdsHeading, FareHeading fareHeading, cx0 cx0Var, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135761o(modifier, str, interfaceC2006f1, egdsHeading, fareHeading, cx0Var, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135764r(@org.jetbrains.annotations.NotNull final p714wr.FlightsFareInformationCard r33, @org.jetbrains.annotations.NotNull final e52.C24064h r34, androidx.compose.p019ui.Modifier r35, java.lang.String r36, md0.cx0 r37, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r38, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r39, boolean r40, java.lang.Boolean r41, java.lang.Integer r42, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, kotlin.Unit> r43, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43057v.m135764r(wr.l7, e52.h, androidx.compose.ui.Modifier, java.lang.String, md0.cx0, java.util.List, y0.x, boolean, java.lang.Boolean, java.lang.Integer, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: s */
    public static final int m135765s(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: t */
    public static final Unit m135766t(boolean z14, FlightsFareInformationCard flightsFareInformationCard, InterfaceC74590v interfaceC74590v) {
        FlightsFareInformationCard.CollapsedStateScrollAnalytic collapsedStateScrollAnalytic;
        if (!z14 && (collapsedStateScrollAnalytic = (FlightsFareInformationCard.CollapsedStateScrollAnalytic) CollectionsKt.firstOrNull(flightsFareInformationCard.m254582f())) != null) {
            C68042r.m213549l(interfaceC74590v, collapsedStateScrollAnalytic.getClientSideAnalytics());
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m135767u(FlightsFareInformationCard flightsFareInformationCard, C24064h c24064h, Modifier modifier, String str, cx0 cx0Var, List list, SnapshotStateMap snapshotStateMap, boolean z14, Boolean bool, Integer num, Function2 function2, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135764r(flightsFareInformationCard, c24064h, modifier, str, cx0Var, list, snapshotStateMap, z14, bool, num, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m135768v(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: w */
    public static final int m135769w(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: x */
    public static final void m135770x(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: y */
    public static final Unit m135771y(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m135770x(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m135768v(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }
}
