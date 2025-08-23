package q62;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as.FlightsExperienceActionButtonFragment;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21270a;
import du3.C23268a;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.C43099e1;
import l62.C43141v0;
import l62.FlightsOneClickFareUpgradeListItem;
import l62.FlightsOneClickFareUpgradeSectionItem;
import l62.FlightsOneClickFareUpgradeSelectedFareSection;
import l62.FlightsOneClickFareUpgradedFareSection;
import l62.OneClickFareUpgradeDataHelper;
import l62.OneClickFareUpgradeTitle;
import l62.UpgradeFarePriceData;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import mr.FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p307i2.C33519j;
import p488or.FlightsOneClickRefundabilityFareUpgradeCardFragment;
import p714wr.FlightsClientSideAnalyticsFragment;
import q62.C62061k;
import qq1.C62927i0;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: RundabilityAsAnAddOnCard.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u000e\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0019\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001e²\u0006\u0014\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ll62/w;", "oneClickFareUpgradeDataHelper", "Lq62/c;", "viewModel", "", "n", "(Ll62/w;Lq62/c;Landroidx/compose/runtime/a;II)V", "Lor/a;", "data", "q", "(Lor/a;Lq62/c;Ll62/w;Landroidx/compose/runtime/a;II)V", "Ll62/h;", "Lmd0/c81;", "selectedOfferToken", "g", "(Ll62/h;Lq62/c;Ll62/w;Lmd0/c81;Landroidx/compose/runtime/a;I)V", "Ll62/g;", "upgradeFareSelectedSection", "l", "(Ll62/g;Landroidx/compose/runtime/a;I)V", "Las/x0;", "flightsActionButton", "Ll62/m1;", "upgradeFarePrice", "dataHelper", "i", "(Las/x0;Ll62/m1;Lq62/c;Ll62/w;Lmd0/c81;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "Lmr/a$b;", "loadedData", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q62.k */
/* loaded from: classes19.dex */
public final class C62061k {

    /* compiled from: RundabilityAsAnAddOnCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.refundability.RundabilityAsAnAddOnCardKt$OneClickRefundabilityFareUpgradeFooter$1$1", m123675f = "RundabilityAsAnAddOnCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: q62.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f246834d;

        /* renamed from: e */
        public final /* synthetic */ UpgradeFarePriceData f246835e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f246836f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(UpgradeFarePriceData upgradeFarePriceData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f246835e = upgradeFarePriceData;
            this.f246836f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f246835e, this.f246836f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<FlightsClientSideAnalyticsFragment> listM135920a;
            C23268a.m68194g();
            if (this.f246834d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            UpgradeFarePriceData upgradeFarePriceData = this.f246835e;
            if (upgradeFarePriceData != null && (listM135920a = upgradeFarePriceData.m135920a()) != null) {
                InterfaceC74590v interfaceC74590v = this.f246836f;
                Iterator<T> it = listM135920a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b((FlightsClientSideAnalyticsFragment) it.next()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RundabilityAsAnAddOnCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.refundability.RundabilityAsAnAddOnCardKt$OneClickRefundabilityFareUpgradeHeader$1$1", m123675f = "RundabilityAsAnAddOnCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: q62.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f246837d;

        /* renamed from: e */
        public final /* synthetic */ FlightsOneClickFareUpgradeSelectedFareSection f246838e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f246839f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f246838e = flightsOneClickFareUpgradeSelectedFareSection;
            this.f246839f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f246838e, this.f246839f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f246837d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClientSideAnalyticsFragment> listM135856a = this.f246838e.m135856a();
            if (listM135856a != null) {
                InterfaceC74590v interfaceC74590v = this.f246839f;
                Iterator<T> it = listM135856a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b((FlightsClientSideAnalyticsFragment) it.next()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RundabilityAsAnAddOnCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.refundability.RundabilityAsAnAddOnCardKt$RefundabilityAsAnAddOnCard$1$1", m123675f = "RundabilityAsAnAddOnCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: q62.k$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f246840d;

        /* renamed from: e */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f246841e;

        /* renamed from: f */
        public final /* synthetic */ C62053c f246842f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC59117a f246843g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, C62053c c62053c, InterfaceC59117a interfaceC59117a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f246841e = oneClickFareUpgradeDataHelper;
            this.f246842f = c62053c;
            this.f246843g = interfaceC59117a;
        }

        /* renamed from: n */
        public static final boolean m193458n(OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
            return oneClickFareUpgradeDataHelper.m136024q().invoke().booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f246841e, this.f246842f, this.f246843g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f246840d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            final OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper = this.f246841e;
            this.f246842f.m193429C3(this.f246843g.mo184982c(), oneClickFareUpgradeDataHelper.getContextInput(), oneClickFareUpgradeDataHelper.m136023p(), oneClickFareUpgradeDataHelper.m136016i(), oneClickFareUpgradeDataHelper.m136017j(), new Function0() { // from class: q62.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C62061k.c.m193458n(oneClickFareUpgradeDataHelper));
                }
            });
            this.f246842f.m193431z3(true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RundabilityAsAnAddOnCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q62.k$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsOneClickRefundabilityFareUpgradeCardFragment f246844d;

        /* renamed from: e */
        public final /* synthetic */ FlightsOneClickFareUpgradedFareSection f246845e;

        /* renamed from: f */
        public final /* synthetic */ C62053c f246846f;

        /* renamed from: g */
        public final /* synthetic */ OneClickFareUpgradeDataHelper f246847g;

        public d(FlightsOneClickRefundabilityFareUpgradeCardFragment flightsOneClickRefundabilityFareUpgradeCardFragment, FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, C62053c c62053c, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
            this.f246844d = flightsOneClickRefundabilityFareUpgradeCardFragment;
            this.f246845e = flightsOneClickFareUpgradedFareSection;
            this.f246846f = c62053c;
            this.f246847g = oneClickFareUpgradeDataHelper;
        }

        /* renamed from: a */
        public final void m193459a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2046675050, i14, -1, "com.eg.shareduicomponents.flights.refundability.RefundabilityAsAnAddOnCardComponent.<anonymous>.<anonymous>.<anonymous> (RundabilityAsAnAddOnCard.kt:107)");
            }
            FlightsOneClickRefundabilityFareUpgradeCardFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation = this.f246844d.getLastSelectedOfferTokensInformation();
            C62061k.m193445g(this.f246845e, this.f246846f, this.f246847g, lastSelectedOfferTokensInformation != null ? C62054d.m193436b(lastSelectedOfferTokensInformation) : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m193459a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m193445g(final FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, @NotNull C62053c viewModel, @NotNull OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C62053c c62053c;
        final OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper2;
        final FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(oneClickFareUpgradeDataHelper, "oneClickFareUpgradeDataHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2083093456);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsOneClickFareUpgradedFareSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(oneClickFareUpgradeDataHelper) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsOneClickFareLastSelectedTokensInput) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightsOneClickFareLastSelectedTokensInput2 = flightsOneClickFareLastSelectedTokensInput;
            oneClickFareUpgradeDataHelper2 = oneClickFareUpgradeDataHelper;
            c62053c = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2083093456, i15, -1, "com.eg.shareduicomponents.flights.refundability.FlightsRefundabilityCardContent (RundabilityAsAnAddOnCard.kt:132)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            interfaceC3048aMo12172C.mo12271u(-2022315361);
            if (flightsOneClickFareUpgradedFareSection == null) {
                flightsOneClickFareLastSelectedTokensInput2 = flightsOneClickFareLastSelectedTokensInput;
                oneClickFareUpgradeDataHelper2 = oneClickFareUpgradeDataHelper;
                c62053c = viewModel;
            } else {
                m193450l(flightsOneClickFareUpgradedFareSection.getFlightsOneClickFareUpgradeSelectedFareSection(), interfaceC3048aMo12172C, 0);
                m193447i(flightsOneClickFareUpgradedFareSection.getFlightsActionButton(), flightsOneClickFareUpgradedFareSection.getUpgradeFarePrice(), viewModel, oneClickFareUpgradeDataHelper, flightsOneClickFareLastSelectedTokensInput, interfaceC3048aMo12172C, (i15 << 3) & 65408);
                c62053c = viewModel;
                oneClickFareUpgradeDataHelper2 = oneClickFareUpgradeDataHelper;
                flightsOneClickFareLastSelectedTokensInput2 = flightsOneClickFareLastSelectedTokensInput;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: q62.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62061k.m193446h(flightsOneClickFareUpgradedFareSection, c62053c, oneClickFareUpgradeDataHelper2, flightsOneClickFareLastSelectedTokensInput2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m193446h(FlightsOneClickFareUpgradedFareSection flightsOneClickFareUpgradedFareSection, C62053c c62053c, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193445g(flightsOneClickFareUpgradedFareSection, c62053c, oneClickFareUpgradeDataHelper, flightsOneClickFareLastSelectedTokensInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m193447i(final FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, final UpgradeFarePriceData upgradeFarePriceData, @NotNull final C62053c viewModel, @NotNull final OneClickFareUpgradeDataHelper dataHelper, final FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<EgdsTextWrapper> list;
        Modifier.Companion companion;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dataHelper, "dataHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(22028247);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsExperienceActionButtonFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(upgradeFarePriceData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dataHelper) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsOneClickFareLastSelectedTokensInput) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(22028247, i15, -1, "com.eg.shareduicomponents.flights.refundability.OneClickRefundabilityFareUpgradeFooter (RundabilityAsAnAddOnCard.kt:193)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-81206690);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(upgradeFarePriceData) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(upgradeFarePriceData, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion2, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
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
            Modifier modifierM7569d2 = C2043r1.m7569d(C1998d1.m7352o(C2044s.f10280a.mo7548c(companion2, companion3.m12804g()), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d2);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1017567284);
            if (flightsExperienceActionButtonFragment == null) {
                companion = companion2;
                list = null;
                i16 = 0;
            } else {
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                String primary = flightsExperienceActionButtonFragment.getPrimary();
                interfaceC3048aMo12172C.mo12271u(1884459243);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(flightsExperienceActionButtonFragment) | interfaceC3048aMo12172C.mo12203Q(flightsOneClickFareLastSelectedTokensInput) | interfaceC3048aMo12172C.mo12203Q(dataHelper);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: q62.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C62061k.m193448j(viewModel, flightsExperienceActionButtonFragment, flightsOneClickFareLastSelectedTokensInput, dataHelper);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                list = null;
                companion = companion2;
                i16 = 0;
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O2, null, dVar, primary, null, false, false, false, null, interfaceC3048aMo12172C, 3078, 996);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion5 = companion;
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion5, 1.0f, false, 2, null), interfaceC3048aMo12172C, i16);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12807j(), interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion5);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            EgdsTextWrapper primaryText = upgradeFarePriceData != null ? upgradeFarePriceData.getPrimaryText() : list;
            interfaceC3048aMo12172C.mo12271u(1884476428);
            if (primaryText != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C62927i0.m195871c(null, primaryText, null, null, null, 0, C33519j.INSTANCE.m99526b(), null, null, interfaceC3048a3, 0, 445);
                interfaceC3048aMo12172C = interfaceC3048a3;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<EgdsTextWrapper> listM135922c = upgradeFarePriceData != null ? upgradeFarePriceData.m135922c() : list;
            interfaceC3048aMo12172C.mo12271u(1884482604);
            if (listM135922c != null) {
                List<EgdsTextWrapper> list2 = listM135922c;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                    C62927i0.m195871c(null, (EgdsTextWrapper) it.next(), null, null, null, 0, C33519j.INSTANCE.m99526b(), null, null, interfaceC3048a4, 0, 445);
                    arrayList.add(Unit.f159932a);
                    interfaceC3048aMo12172C = interfaceC3048a4;
                }
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: q62.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62061k.m193449k(flightsExperienceActionButtonFragment, upgradeFarePriceData, viewModel, dataHelper, flightsOneClickFareLastSelectedTokensInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m193448j(C62053c c62053c, FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper) {
        c62053c.m193430D3(flightsExperienceActionButtonFragment, flightsOneClickFareLastSelectedTokensInput, 0, oneClickFareUpgradeDataHelper);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m193449k(FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment, UpgradeFarePriceData upgradeFarePriceData, C62053c c62053c, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, FlightsOneClickFareLastSelectedTokensInput flightsOneClickFareLastSelectedTokensInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193447i(flightsExperienceActionButtonFragment, upgradeFarePriceData, c62053c, oneClickFareUpgradeDataHelper, flightsOneClickFareLastSelectedTokensInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m193450l(@NotNull final FlightsOneClickFareUpgradeSelectedFareSection upgradeFareSelectedSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Unit unit;
        Intrinsics.checkNotNullParameter(upgradeFareSelectedSection, "upgradeFareSelectedSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1058221419);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(upgradeFareSelectedSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1058221419, i15, -1, "com.eg.shareduicomponents.flights.refundability.OneClickRefundabilityFareUpgradeHeader (RundabilityAsAnAddOnCard.kt:150)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-1591286951);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(upgradeFareSelectedSection) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            Unit unit2 = null;
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(upgradeFareSelectedSection, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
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
            OneClickFareUpgradeTitle title = upgradeFareSelectedSection.getTitle();
            interfaceC3048aMo12172C.mo12271u(1577962003);
            if (title != null) {
                C43099e1.m135847q(title, interfaceC3048aMo12172C, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            List<FlightsOneClickFareUpgradeSectionItem> listM135857b = upgradeFareSelectedSection.m135857b();
            if (listM135857b == null || listM135857b.isEmpty()) {
                listM135857b = null;
            }
            interfaceC3048aMo12172C.mo12271u(1577971312);
            if (listM135857b != null) {
                interfaceC3048aMo12172C.mo12271u(1577972697);
                List<FlightsOneClickFareUpgradeSectionItem> list = listM135857b;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<FlightsOneClickFareUpgradeListItem> listM135852a = ((FlightsOneClickFareUpgradeSectionItem) it.next()).m135852a();
                    interfaceC3048aMo12172C.mo12271u(1577974574);
                    if (listM135852a == null) {
                        unit = unit2;
                    } else {
                        Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
                        InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                        C2044s c2044s2 = C2044s.f10280a;
                        interfaceC3048aMo12172C.mo12271u(63661907);
                        List<FlightsOneClickFareUpgradeListItem> list2 = listM135852a;
                        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
                        Iterator<T> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            C43141v0.m135968S((FlightsOneClickFareUpgradeListItem) it4.next(), false, interfaceC3048aMo12172C, 0, 2);
                            arrayList2.add(Unit.f159932a);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12244l();
                        unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    arrayList.add(unit);
                    unit2 = null;
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: q62.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62061k.m193451m(upgradeFareSelectedSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m193451m(FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193450l(flightsOneClickFareUpgradeSelectedFareSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193452n(@org.jetbrains.annotations.NotNull l62.OneClickFareUpgradeDataHelper r11, final q62.C62053c r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q62.C62061k.m193452n(l62.w, q62.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final AbstractC76863d<FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery.Data> m193453o(InterfaceC53426d3<? extends AbstractC76863d<FlightsOneClickRefundabilityFareUpgradeCardLoadedQuery.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p */
    public static final Unit m193454p(OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, C62053c c62053c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193452n(oneClickFareUpgradeDataHelper, c62053c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0229  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193455q(@org.jetbrains.annotations.NotNull final p488or.FlightsOneClickRefundabilityFareUpgradeCardFragment r25, q62.C62053c r26, @org.jetbrains.annotations.NotNull final l62.OneClickFareUpgradeDataHelper r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q62.C62061k.m193455q(or.a, q62.c, l62.w, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m193456r(FlightsOneClickRefundabilityFareUpgradeCardFragment flightsOneClickRefundabilityFareUpgradeCardFragment, C62053c c62053c, OneClickFareUpgradeDataHelper oneClickFareUpgradeDataHelper, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193455q(flightsOneClickRefundabilityFareUpgradeCardFragment, c62053c, oneClickFareUpgradeDataHelper, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
