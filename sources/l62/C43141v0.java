package l62;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as.FlightsExperienceActionButtonFragment;
import c32.C7470e;
import c32.EnumC7468c;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import d52.C21270a;
import du3.C23268a;
import e52.AbstractC24049c;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ge.EgdsTextWrapper;
import hz2.C33413b;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md0.EnumC50792ty;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollPeekStyle;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p603sq.FlightsOneClickFareUpgradeLoadedQuery;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import p650uq.FlightsOneClickFareUpgradeLoadedFragment;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p662v4.C77246a;
import p714wr.FlightsClientSideAnalyticsFragment;
import p714wr.FlightsDetailsAndFaresPresentation;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: OneClickFareUpgradeLoaded.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\r\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a_\u0010\"\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b\"\u0010#\u001aM\u0010$\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b$\u0010%\u001a!\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b(\u0010)\u001a5\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010-\u001a\u00020,2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b.\u0010/\u001a!\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020,H\u0001¢\u0006\u0004\b3\u00104\u001aW\u0010;\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010:\u001a\u0002092\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\r\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0002H\u0001¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lsq/b$b;", "loadingData", "Ll62/w;", "oneClickFareUpgradeDataHelper", "Ll62/k1;", "viewModel", "", "L", "(Lsq/b$b;Ll62/w;Ll62/k1;Landroidx/compose/runtime/a;I)V", "C", "(Lsq/b$b;Ll62/k1;Landroidx/compose/runtime/a;I)V", "Lsq/a$b;", "loadedData", "vm", "y", "(Lsq/b$b;Ll62/w;Lsq/a$b;Ll62/k1;Landroidx/compose/runtime/a;II)V", "data", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/h;", "minHeight", "dataHelper", Defaults.ABLY_VERSION_PARAM, "(Lsq/a$b;IFLl62/k1;Ll62/w;Landroidx/compose/runtime/a;II)V", "Ll62/h;", "flightsOneClickFareUpgradedFareSection", "Lmd0/ty;", "cardStatus", "fareScrollIndex", "Lmd0/c81;", "selectedOfferToken", "maxSectionSize", "Landroidx/compose/ui/Modifier;", "modifier", "E", "(Ll62/h;ILmd0/ty;ILmd0/c81;Ll62/k1;Ljava/lang/Integer;Ll62/w;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Y", "(Ll62/h;IILmd0/c81;Ljava/lang/Integer;Ll62/k1;Ll62/w;Landroidx/compose/runtime/a;II)V", "Ll62/r;", "journeyInfoSectionData", "N", "(Ll62/r;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ll62/g;", "flightsOneClickFareUpgradeSelectedFareSection", "", "shouldConsiderMaxSectionSize", "W", "(Ll62/g;Landroidx/compose/ui/Modifier;ZLjava/lang/Integer;Landroidx/compose/runtime/a;II)V", "Ll62/d;", "flightsOneClickFareUpgradeListItem", "isEmptySection", "S", "(Ll62/d;ZLandroidx/compose/runtime/a;II)V", "Lwr/k6;", "detailsAndFares", "Las/x0;", "flightsActionButton", "Ll62/m1;", "upgradeFarePrice", "G", "(Lwr/k6;Las/x0;Ll62/m1;IILmd0/c81;Ll62/k1;Ll62/w;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l62.v0 */
/* loaded from: classes19.dex */
public final class C43141v0 {

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l62.v0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneClickFareUpgradeLoadedCard f172054d;

        /* renamed from: e */
        public final /* synthetic */ int f172055e;

        /* renamed from: f */
        public final /* synthetic */ C43117k1 f172056f;

        /* renamed from: g */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f172057g;

        public a(OneClickFareUpgradeLoadedCard oneClickFareUpgradeLoadedCard, int i14, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
            this.f172054d = oneClickFareUpgradeLoadedCard;
            this.f172055e = i14;
            this.f172056f = c43117k1;
            this.f172057g = oneClickFareUpgradeDataHelper;
        }

        /* renamed from: a */
        public final void m136002a(InterfaceC3048a interfaceC3048a, int i14) {
            boolean z14;
            boolean z15;
            int i15;
            C43117k1 c43117k1;
            OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(844349359, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadedCard.<anonymous>.<anonymous>.<anonymous> (OneClickFareUpgradeLoaded.kt:280)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(companion, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            OneClickFareUpgradeLoadedCard oneClickFareUpgradeLoadedCard = this.f172054d;
            int i16 = this.f172055e;
            C43117k1 c43117k12 = this.f172056f;
            OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper2 = this.f172057g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            JourneyInfoSectionData journeyInfoSectionData = oneClickFareUpgradeLoadedCard.getJourneyInfoSectionData();
            interfaceC3048a.mo12271u(322051206);
            if (journeyInfoSectionData == null) {
                z14 = false;
            } else {
                z14 = false;
                C43141v0.m135963N(journeyInfoSectionData, C2043r1.m7571f(companion, 0.0f, 1, null), interfaceC3048a, 48, 0);
            }
            interfaceC3048a.mo12262r();
            FlightsOneClickFareUpgradeSelectedFareSection selectedFareSection = oneClickFareUpgradeLoadedCard.getSelectedFareSection();
            interfaceC3048a.mo12271u(322064470);
            if (selectedFareSection == null) {
                z15 = z14;
            } else {
                z15 = z14;
                C43141v0.m135972W(selectedFareSection, C2043r1.m7571f(companion, 0.0f, 1, null), oneClickFareUpgradeLoadedCard.getUpgradeFareSection() != null ? true : z14, oneClickFareUpgradeLoadedCard.getMaxSectionsCount().getMaxSelectedFareSection(), interfaceC3048a, 48, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(322081391);
            if (oneClickFareUpgradeLoadedCard.getCardStatus() == EnumC50792ty.f201845j || oneClickFareUpgradeLoadedCard.getCardStatus() == EnumC50792ty.f201844i) {
                i15 = i16;
                c43117k1 = c43117k12;
                oneClickFareUpgradeDataHelper = oneClickFareUpgradeDataHelper2;
            } else {
                oneClickFareUpgradeDataHelper = oneClickFareUpgradeDataHelper2;
                i15 = i16;
                c43117k1 = c43117k12;
                C2049t1.m7612a(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null), interfaceC3048a, z15 ? 1 : 0);
            }
            interfaceC3048a.mo12262r();
            OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper3 = oneClickFareUpgradeDataHelper;
            FlightsOneClickFareUpgradedFareSection upgradeFareSection = oneClickFareUpgradeLoadedCard.getUpgradeFareSection();
            interfaceC3048a.mo12271u(322095213);
            if (upgradeFareSection != null) {
                C43141v0.m135954E(upgradeFareSection, i15, oneClickFareUpgradeLoadedCard.getCardStatus(), oneClickFareUpgradeLoadedCard.getScrollIndex(), oneClickFareUpgradeLoadedCard.getSelectedOfferToken(), c43117k1, oneClickFareUpgradeLoadedCard.getMaxSectionsCount().getMaxUpgradeFareSection(), oneClickFareUpgradeDataHelper3, C2043r1.m7571f(companion, 0.0f, 1, null), interfaceC3048a, 100663296, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m136002a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoadedKt$OCULoadedStateWithCarousel$1$1", m123675f = "OneClickFareUpgradeLoaded.kt", m123676l = {213}, m123677m = "invokeSuspend")
    /* renamed from: l62.v0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172058d;

        /* renamed from: e */
        public final /* synthetic */ int f172059e;

        /* renamed from: f */
        public final /* synthetic */ C43117k1 f172060f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f172061g;

        /* renamed from: h */
        public final /* synthetic */ int f172062h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, C43117k1 c43117k1, PagerState pagerState, int i15, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f172059e = i14;
            this.f172060f = c43117k1;
            this.f172061g = pagerState;
            this.f172062h = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f172059e, this.f172060f, this.f172061g, this.f172062h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172058d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f172059e != this.f172060f.getCurrentFareIndex()) {
                    PagerState pagerState = this.f172061g;
                    int i15 = this.f172059e;
                    C76969y1 c76969y1M240974n = C76914j.m240974n(this.f172062h, 0, C76927m0.m241043e(), 2, null);
                    this.f172058d = 1;
                    if (PagerState.animateScrollToPage$default(pagerState, i15, 0.0f, c76969y1M240974n, this, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l62.v0$c */
    public static final class c implements Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsOneClickFareUpgradeLoadedQuery.Data f172063d;

        /* renamed from: e */
        public final /* synthetic */ C43117k1 f172064e;

        /* renamed from: f */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f172065f;

        public c(FlightsOneClickFareUpgradeLoadedQuery.Data data, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
            this.f172063d = data;
            this.f172064e = c43117k1;
            this.f172065f = oneClickFareUpgradeDataHelper;
        }

        /* renamed from: a */
        public final void m136003a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            if ((i16 & 6) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 4 : 2) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 48) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 32 : 16;
            }
            if ((i17 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-576527722, i17, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadedStateWithCarousel.<anonymous> (OneClickFareUpgradeLoaded.kt:228)");
            }
            C43141v0.m135997v(this.f172063d, i14, ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6764w(i15), this.f172064e, this.f172065f, interfaceC3048a, (i17 << 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, InterfaceC3048a interfaceC3048a, Integer num3) {
            m136003a(num.intValue(), num2.intValue(), interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoadedKt$OCULoadedStateWithCarousel$5$1$1$1", m123675f = "OneClickFareUpgradeLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l62.v0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172066d;

        /* renamed from: e */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f172067e;

        /* renamed from: f */
        public final /* synthetic */ OneClickFareUpgradeToastData f172068f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, OneClickFareUpgradeToastData oneClickFareUpgradeToastData, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f172067e = oneClickFareUpgradeDataHelper;
            this.f172068f = oneClickFareUpgradeToastData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f172067e, this.f172068f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172066d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f172067e.getActionHandler().mo70884b(new AbstractC24049c.FlightsToastAction(null, C7470e.m31345a(this.f172068f)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.v0$e */
    public static final class e implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsOneClickFareUpgradeLoadingQuery.Data f172069d;

        public e(FlightsOneClickFareUpgradeLoadingQuery.Data data) {
            this.f172069d = data;
        }

        /* renamed from: a */
        public final void m136004a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2093316514, i15, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadingStateWithCarousel.<anonymous> (OneClickFareUpgradeLoaded.kt:164)");
            }
            C43099e1.m135840j(this.f172069d, i14, interfaceC3048a, i15 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m136004a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.v0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsOneClickFareUpgradedFareSection f172070d;

        /* renamed from: e */
        public final /* synthetic */ int f172071e;

        /* renamed from: f */
        public final /* synthetic */ int f172072f;

        /* renamed from: g */
        public final /* synthetic */ FlightsOneClickFareLastSelectedTokensInput f172073g;

        /* renamed from: h */
        public final /* synthetic */ Integer f172074h;

        /* renamed from: i */
        public final /* synthetic */ C43117k1 f172075i;

        /* renamed from: j */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f172076j;

        /* compiled from: OneClickFareUpgradeLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l62.v0$f$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsOneClickFareUpgradedFareSection f172077d;

            /* renamed from: e */
            public final /* synthetic */ int f172078e;

            /* renamed from: f */
            public final /* synthetic */ int f172079f;

            /* renamed from: g */
            public final /* synthetic */ FlightsOneClickFareLastSelectedTokensInput f172080g;

            /* renamed from: h */
            public final /* synthetic */ Integer f172081h;

            /* renamed from: i */
            public final /* synthetic */ C43117k1 f172082i;

            /* renamed from: j */
            public final /* synthetic */ OneClickFareUpgradeDataHelper f172083j;

            public a(FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, int i14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, Integer num, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
                this.f172077d = flightsOneClickFareUpgradedFareSection;
                this.f172078e = i14;
                this.f172079f = i15;
                this.f172080g = flightsOneClickFareLastSelectedTokensInput;
                this.f172081h = num;
                this.f172082i = c43117k1;
                this.f172083j = oneClickFareUpgradeDataHelper;
            }

            /* renamed from: a */
            public final void m136006a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-48567353, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeFareSection.<anonymous>.<anonymous>.<anonymous> (OneClickFareUpgradeLoaded.kt:385)");
                }
                C43141v0.m135974Y(this.f172077d, this.f172078e, this.f172079f, this.f172080g, this.f172081h, this.f172082i, this.f172083j, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m136006a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public f(FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, int i14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, Integer num, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
            this.f172070d = flightsOneClickFareUpgradedFareSection;
            this.f172071e = i14;
            this.f172072f = i15;
            this.f172073g = flightsOneClickFareLastSelectedTokensInput;
            this.f172074h = num;
            this.f172075i = c43117k1;
            this.f172076j = oneClickFareUpgradeDataHelper;
        }

        /* renamed from: a */
        public final void m136005a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1274443882, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeFareSection.<anonymous>.<anonymous> (OneClickFareUpgradeLoaded.kt:380)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-48567353, true, new a(this.f172070d, this.f172071e, this.f172072f, this.f172073g, this.f172074h, this.f172075i, this.f172076j), interfaceC3048a, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 76, null), C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048a, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m136005a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoadedKt$OneClickFareUpgradeLoaded$1$1", m123675f = "OneClickFareUpgradeLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l62.v0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172084d;

        /* renamed from: e */
        public final /* synthetic */ C43117k1 f172085e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C43117k1 c43117k1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f172085e = c43117k1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f172085e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172084d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f172085e.m135892E3(true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.v0$h */
    public static final class h implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsOneClickFareUpgradeLoadedQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsOneClickFareUpgradeLoadingQuery.Data f172086d;

        /* renamed from: e */
        public final /* synthetic */ C43117k1 f172087e;

        /* renamed from: f */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f172088f;

        public h(FlightsOneClickFareUpgradeLoadingQuery.Data data, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
            this.f172086d = data;
            this.f172087e = c43117k1;
            this.f172088f = oneClickFareUpgradeDataHelper;
        }

        /* renamed from: a */
        public final void m136007a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data>> state, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2;
            List<FlightsDetailsAndFaresPresentation> listM123527n;
            FlightsOneClickFareUpgradeLoadedQuery.FlightsDetail flightsDetail;
            FlightsOneClickFareUpgradeLoadedQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade;
            FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment;
            FlightsOneClickFareUpgradeLoadedQuery.FlightsDetail flightsDetail2;
            FlightsOneClickFareUpgradeLoadedQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade2;
            FlightsOneClickFareUpgradeLoadedFragment flightsOneClickFareUpgradeLoadedFragment2;
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(state, "state");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(state) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1925764227, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoaded.<anonymous> (OneClickFareUpgradeLoaded.kt:108)");
            }
            AbstractC76863d<FlightsOneClickFareUpgradeLoadedQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(155101522);
                C43141v0.m135952C(this.f172086d, this.f172087e, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(155273107);
                FlightsOneClickFareUpgradeLoadedQuery.Data dataMo240752a = state.getValue().mo240752a();
                if (dataMo240752a == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C43141v0.m136000y(this.f172086d, this.f172088f, dataMo240752a, this.f172087e, interfaceC3048a2, 0, 0);
                }
                Function2<List<FlightsDetailsAndFaresPresentation>, FlightsOneClickFareUpgradeLoadedFragment.LastSelectedOfferTokensInformation, Unit> function2M136014g = this.f172088f.m136014g();
                FlightsOneClickFareUpgradeLoadedQuery.Data dataMo240752a2 = state.getValue().mo240752a();
                if (dataMo240752a2 == null || (flightsDetail2 = dataMo240752a2.getFlightsDetail()) == null || (flightsOneClickFareUpgrade2 = flightsDetail2.getFlightsOneClickFareUpgrade()) == null || (flightsOneClickFareUpgradeLoadedFragment2 = flightsOneClickFareUpgrade2.getFlightsOneClickFareUpgradeLoadedFragment()) == null || (listM123527n = C43148z.m136041d(flightsOneClickFareUpgradeLoadedFragment2)) == null) {
                    listM123527n = C41063f.m123527n();
                }
                FlightsOneClickFareUpgradeLoadedQuery.Data dataMo240752a3 = state.getValue().mo240752a();
                function2M136014g.invoke(listM123527n, (dataMo240752a3 == null || (flightsDetail = dataMo240752a3.getFlightsDetail()) == null || (flightsOneClickFareUpgrade = flightsDetail.getFlightsOneClickFareUpgrade()) == null || (flightsOneClickFareUpgradeLoadedFragment = flightsOneClickFareUpgrade.getFlightsOneClickFareUpgradeLoadedFragment()) == null) ? null : flightsOneClickFareUpgradeLoadedFragment.getLastSelectedOfferTokensInformation());
                this.f172087e.m135897L3().invoke(EnumC7468c.f38593f);
                interfaceC3048a2.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(1251928666);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(156244523);
                interfaceC3048a.mo12262r();
                this.f172088f.m136015h().invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsOneClickFareUpgradeLoadedQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m136007a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoadedKt$OneClickFareUpgradeSectionItem$1$1", m123675f = "OneClickFareUpgradeLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l62.v0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172089d;

        /* renamed from: e */
        public final /* synthetic */ FlightsOneClickFareUpgradeListItem f172090e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f172091f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(FlightsOneClickFareUpgradeListItem flightsOneClickFareUpgradeListItem, InterfaceC74590v interfaceC74590v, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f172090e = flightsOneClickFareUpgradeListItem;
            this.f172091f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f172090e, this.f172091f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172089d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClientSideAnalyticsFragment> listM135824a = this.f172090e.m135824a();
            if (listM135824a != null) {
                InterfaceC74590v interfaceC74590v = this.f172091f;
                Iterator<T> it = listM135824a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b((FlightsClientSideAnalyticsFragment) it.next()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoadedKt$OneClickFareUpgradeSelectedFareSection$1$1", m123675f = "OneClickFareUpgradeLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l62.v0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172092d;

        /* renamed from: e */
        public final /* synthetic */ FlightsOneClickFareUpgradeSelectedFareSection f172093e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f172094f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection, InterfaceC74590v interfaceC74590v, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f172093e = flightsOneClickFareUpgradeSelectedFareSection;
            this.f172094f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f172093e, this.f172094f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172092d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClientSideAnalyticsFragment> listM135856a = this.f172093e.m135856a();
            if (listM135856a != null) {
                InterfaceC74590v interfaceC74590v = this.f172094f;
                Iterator<T> it = listM135856a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b((FlightsClientSideAnalyticsFragment) it.next()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneClickFareUpgradeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.v0$k */
    public /* synthetic */ class k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172095a;

        static {
            int[] iArr = new int[EnumC50792ty.values().length];
            try {
                iArr[EnumC50792ty.f201845j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC50792ty.f201844i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC50792ty.f201843h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172095a = iArr;
        }
    }

    /* renamed from: B */
    public static final Unit m135951B(C43117k1 c43117k1, int i14) {
        c43117k1.m135908Z3(i14);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m135952C(@NotNull final FlightsOneClickFareUpgradeLoadingQuery.Data loadingData, @NotNull final C43117k1 viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        List<FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard> listM217221c;
        List<FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard> listM217221c2;
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(639043270);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loadingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(639043270, i15, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OCULoadingStateWithCarousel (OneClickFareUpgradeLoaded.kt:144)");
            }
            FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade = loadingData.getFlightsDetail().getFlightsOneClickFareUpgrade();
            if (((flightsOneClickFareUpgrade == null || (listM217221c2 = flightsOneClickFareUpgrade.m217221c()) == null) ? 0 : listM217221c2.size()) > 1) {
                interfaceC3048aMo12172C.mo12271u(-1065267666);
                FlightsOneClickFareUpgradeLoadingQuery.FlightsOneClickFareUpgrade flightsOneClickFareUpgrade2 = loadingData.getFlightsDetail().getFlightsOneClickFareUpgrade();
                int size = (flightsOneClickFareUpgrade2 == null || (listM217221c = flightsOneClickFareUpgrade2.m217221c()) == null) ? 0 : listM217221c.size();
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C46540c.m146582g(size, C3519q2.m15206a(Modifier.INSTANCE, "FlightsOneClickFareUpgradeCarousel"), C2079a0.m7737c(viewModel.getCurrentFareIndex(), 0, interfaceC3048aMo12172C, 0, 2), null, null, new CarouselFreeScrollPeekStyle(c18518c.m48309Z4(interfaceC3048aMo12172C, i16), c18518c.m48247R4(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), null), new AbstractC53901a.a(c18518c.m48183J4(interfaceC3048aMo12172C, i16), c18518c.m48247R4(interfaceC3048aMo12172C, i16), c18518c.m48309Z4(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(2093316514, true, new e(loadingData), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (CarouselFreeScrollPeekStyle.f216064d << 15) | 48 | (AbstractC53901a.a.f216054e << 18), 24576, 16280);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(-1064267017);
                Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 0.0f, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7350m);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C43099e1.m135840j(loadingData, 0, interfaceC3048a2, (i15 & 14) | 48);
                interfaceC3048a2.mo12244l();
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43141v0.m135953D(loadingData, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m135953D(FlightsOneClickFareUpgradeLoadingQuery.Data data, C43117k1 c43117k1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135952C(data, c43117k1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135954E(@org.jetbrains.annotations.NotNull final l62.FlightsOneClickFareUpgradedFareSection r19, final int r20, final md0.EnumC50792ty r21, final int r22, final md0.FlightsOneClickFareLastSelectedTokensInput r23, @org.jetbrains.annotations.NotNull final l62.C43117k1 r24, final java.lang.Integer r25, @org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135954E(l62.h, int, md0.ty, int, md0.c81, l62.k1, java.lang.Integer, l62.w, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m135955F(FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, int i14, EnumC50792ty enumC50792ty, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, C43117k1 c43117k1, Integer num, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, Modifier modifier, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m135954E(flightsOneClickFareUpgradedFareSection, i14, enumC50792ty, i15, flightsOneClickFareLastSelectedTokensInput, c43117k1, num, oneClickFareUpgradeDataHelper, modifier, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04fd  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135956G(final p714wr.FlightsDetailsAndFaresPresentation r38, final as.FlightsExperienceActionButtonFragment r39, @org.jetbrains.annotations.NotNull final l62.UpgradeFarePriceData r40, final int r41, final int r42, final md0.FlightsOneClickFareLastSelectedTokensInput r43, l62.C43117k1 r44, @org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135956G(wr.k6, as.x0, l62.m1, int, int, md0.c81, l62.k1, l62.w, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m135957H(C43117k1 c43117k1, DetailsAndFaresTrigger detailsAndFaresTrigger, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
        c43117k1.m135905U3(detailsAndFaresTrigger, oneClickFareUpgradeDataHelper);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m135958I(FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = flightsExperienceActionButtonFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m135959J(C43117k1 c43117k1, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i14, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
        c43117k1.m135906V3(flightsExperienceActionButtonFragment, flightsOneClickFareLastSelectedTokensInput, i14, oneClickFareUpgradeDataHelper);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m135960K(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, UpgradeFarePriceData upgradeFarePriceData, int i14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m135956G(flightsDetailsAndFaresPresentation, flightsExperienceActionButtonFragment, upgradeFarePriceData, i14, i15, flightsOneClickFareLastSelectedTokensInput, c43117k1, oneClickFareUpgradeDataHelper, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m135961L(@NotNull final FlightsOneClickFareUpgradeLoadingQuery.Data loadingData, @NotNull final OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, @NotNull final C43117k1 viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(loadingData, "loadingData");
        Intrinsics.checkNotNullParameter(oneClickFareUpgradeDataHelper, "oneClickFareUpgradeDataHelper");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(434794729);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loadingData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(oneClickFareUpgradeDataHelper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(434794729, i15, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.OneClickFareUpgradeLoaded (OneClickFareUpgradeLoaded.kt:97)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.m135898M3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(-1987389643);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(viewModel, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(loadingData, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            C33413b.m99013b(null, true, EnumC7468c.f38593f.getRawValue(), null, interfaceC53426d3M242495c, C76975c.m241308e(-1925764227, true, new h(loadingData, viewModel, oneClickFareUpgradeDataHelper), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 197040, 9);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43141v0.m135962M(loadingData, oneClickFareUpgradeDataHelper, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m135962M(FlightsOneClickFareUpgradeLoadingQuery.Data data, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, C43117k1 c43117k1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135961L(data, oneClickFareUpgradeDataHelper, c43117k1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x030e  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135963N(@org.jetbrains.annotations.NotNull final l62.JourneyInfoSectionData r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135963N(l62.r, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m135964O(EgdsTextWrapper egdsTextWrapper, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsHeading egdsHeading = egdsTextWrapper.getEgdsHeading();
        String text = egdsHeading != null ? egdsHeading.getText() : null;
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(semantics, text);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m135965P(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m135966Q(JourneyInfoSectionData journeyInfoSectionData, InterfaceC77038w clearAndSetSemantics) {
        EgdsPlainText egdsPlainText;
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        EgdsTextWrapper journeyInfoAirlineName = journeyInfoSectionData.getJourneyInfoAirlineName();
        String text = (journeyInfoAirlineName == null || (egdsPlainText = journeyInfoAirlineName.getEgdsPlainText()) == null) ? null : egdsPlainText.getText();
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, text);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m135967R(JourneyInfoSectionData journeyInfoSectionData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135963N(journeyInfoSectionData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d1  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135968S(@org.jetbrains.annotations.NotNull final l62.FlightsOneClickFareUpgradeListItem r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135968S(l62.d, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m135969T(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m135970U(FlightsOneClickFareUpgradeListItem flightsOneClickFareUpgradeListItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        EgdsPlainText egdsPlainText = flightsOneClickFareUpgradeListItem.getPrimaryText().getEgdsPlainText();
        String text = egdsPlainText != null ? egdsPlainText.getText() : null;
        if (text == null) {
            text = "";
        }
        C77035t.m241632d0(semantics, text);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m135971V(FlightsOneClickFareUpgradeListItem flightsOneClickFareUpgradeListItem, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135968S(flightsOneClickFareUpgradeListItem, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135972W(@org.jetbrains.annotations.NotNull final l62.FlightsOneClickFareUpgradeSelectedFareSection r24, androidx.compose.p019ui.Modifier r25, boolean r26, final java.lang.Integer r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135972W(l62.g, androidx.compose.ui.Modifier, boolean, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m135973X(FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection, Modifier modifier, boolean z14, Integer num, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135972W(flightsOneClickFareUpgradeSelectedFareSection, modifier, z14, num, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0176  */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135974Y(@org.jetbrains.annotations.NotNull final l62.FlightsOneClickFareUpgradedFareSection r17, final int r18, int r19, final md0.FlightsOneClickFareLastSelectedTokensInput r20, final java.lang.Integer r21, @org.jetbrains.annotations.NotNull final l62.C43117k1 r22, @org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135974Y(l62.h, int, int, md0.c81, java.lang.Integer, l62.k1, l62.w, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Z */
    public static final Unit m135975Z(FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, int i14, int i15, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, Integer num, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m135974Y(flightsOneClickFareUpgradedFareSection, i14, i15, flightsOneClickFareLastSelectedTokensInput, num, c43117k1, oneClickFareUpgradeDataHelper, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135997v(@org.jetbrains.annotations.NotNull final p603sq.FlightsOneClickFareUpgradeLoadedQuery.Data r26, final int r27, float r28, l62.C43117k1 r29, @org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m135997v(sq.a$b, int, float, l62.k1, l62.w, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m135998w(OneClickFareUpgradeLoadedCard oneClickFareUpgradeLoadedCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = oneClickFareUpgradeLoadedCard.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m135999x(FlightsOneClickFareUpgradeLoadedQuery.Data data, int i14, float f14, C43117k1 c43117k1, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m135997v(data, i14, f14, c43117k1, oneClickFareUpgradeDataHelper, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011d  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136000y(@org.jetbrains.annotations.NotNull final p603sq.FlightsOneClickFareUpgradeLoadingQuery.Data r24, @org.jetbrains.annotations.NotNull l62.OneClickFareUpgradeDataHelper r25, @org.jetbrains.annotations.NotNull final p603sq.FlightsOneClickFareUpgradeLoadedQuery.Data r26, l62.C43117k1 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43141v0.m136000y(sq.b$b, l62.w, sq.a$b, l62.k1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m136001z(FlightsOneClickFareUpgradeLoadingQuery.Data data, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, FlightsOneClickFareUpgradeLoadedQuery.Data data2, C43117k1 c43117k1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m136000y(data, oneClickFareUpgradeDataHelper, data2, c43117k1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: A */
    public static final int m135950A(int i14) {
        return i14;
    }
}
