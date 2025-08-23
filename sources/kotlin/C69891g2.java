package kotlin;

import ac.AffiliateCarouselFragment;
import ac.AffiliatesCuratedTripItineraryFragment;
import ac.AffiliatesCuratedTripSuccessResponseFragment;
import ac.AffiliatesNavigationBarFragments;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3088p;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kb2.TripsViewData;
import ke.EgdsBasicMap;
import ke.UiPrimaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C69891g2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesDialog;
import p396l2.C42759h;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import s30.TripsToast;
import sj1.C68800b2;
import tv1.C74219r;
import tv1.SelectedItem;
import tz2.InterfaceC74590v;
import uk1.C75879b;
import xa3.C81911b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: CuratedTripsHomeView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a)\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aI\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0013\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0017\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aU\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aI\u0010\u001d\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006$²\u0006\u000e\u0010\u001f\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010#\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lac/o2;", "data", "Lkotlin/Function0;", "", "onDismiss", "y", "(Lac/o2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "", "showFullMap", "Landroidx/compose/foundation/ScrollState;", "scrollState", "z", "(Landroidx/compose/ui/Modifier;Lac/o2;Lkotlin/jvm/functions/Function0;Ln0/i1;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "", "onVideoHeightUpdated", "T", "(Landroidx/compose/foundation/ScrollState;Lac/o2;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "Lkb2/k2;", "handleSaveResult", "d0", "(Lac/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "isSolidToolbar", "onToolbarHeightUpdated", "f0", "(ZLac/o2;Lkotlin/jvm/functions/Function0;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "j0", "(Lac/o2;Lkotlin/jvm/functions/Function0;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "updatedHeightValue", "toolbarHeight", "hasPresentedMoreTrip", "isAtBottom", "showDialog", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.g2 */
/* loaded from: classes18.dex */
public final class C69891g2 {

    /* compiled from: CuratedTripsHomeView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeViewKt$CuratedTripsHomeView$10$1", m123675f = "CuratedTripsHomeView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: sv1.g2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f279885d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesCuratedTripSuccessResponseFragment f279886e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f279887f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f279888g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f279889h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f279886e = affiliatesCuratedTripSuccessResponseFragment;
            this.f279887f = interfaceC53426d3;
            this.f279888g = interfaceC53449i1;
            this.f279889h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f279886e, this.f279887f, this.f279888g, this.f279889h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AffiliatesCuratedTripSuccessResponseFragment.MoreTripsCarousel moreTripsCarousel;
            AffiliateCarouselFragment affiliateCarouselFragment;
            List<AffiliateCarouselFragment.ImpressionAnalytic> listM1316a;
            C23268a.m68194g();
            if (this.f279885d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C69891g2.m218031N(this.f279887f) && !C69891g2.m218026I(this.f279888g)) {
                AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment = this.f279886e;
                if (affiliatesCuratedTripSuccessResponseFragment != null && (moreTripsCarousel = affiliatesCuratedTripSuccessResponseFragment.getMoreTripsCarousel()) != null && (affiliateCarouselFragment = moreTripsCarousel.getAffiliateCarouselFragment()) != null && (listM1316a = affiliateCarouselFragment.m1316a()) != null) {
                    InterfaceC74590v interfaceC74590v = this.f279889h;
                    Iterator<T> it = listM1316a.iterator();
                    while (it.hasNext()) {
                        C75879b.m237797f0(interfaceC74590v, null, ((AffiliateCarouselFragment.ImpressionAnalytic) it.next()).getPayload(), 1, null);
                    }
                }
                C69891g2.m218027J(this.f279888g, true);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CuratedTripsHomeView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.g2$b */
    public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCuratedTripSuccessResponseFragment f279890d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f279891e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f279892f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f279893g;

        public b(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, ScrollState scrollState) {
            this.f279890d = affiliatesCuratedTripSuccessResponseFragment;
            this.f279891e = function0;
            this.f279892f = interfaceC53449i1;
            this.f279893g = scrollState;
        }

        /* renamed from: a */
        public final void m218084a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1651830539, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeView.<anonymous> (CuratedTripsHomeView.kt:90)");
            }
            C69891g2.m218083z(C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_home_view_sheet"), this.f279890d, this.f279891e, this.f279892f, this.f279893g, interfaceC3048a, 3078, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m218084a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CuratedTripsHomeView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.g2$c */
    public static final class c implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsBasicMap f279894d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<SelectedItem> f279895e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesCuratedTripSuccessResponseFragment f279896f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f279897g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f279898h;

        public c(EgdsBasicMap egdsBasicMap, InterfaceC53449i1<SelectedItem> interfaceC53449i1, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC53449i1<String> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13) {
            this.f279894d = egdsBasicMap;
            this.f279895e = interfaceC53449i1;
            this.f279896f = affiliatesCuratedTripSuccessResponseFragment;
            this.f279897g = interfaceC53449i12;
            this.f279898h = interfaceC53449i13;
        }

        /* renamed from: h */
        public static final Unit m218086h(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
            interfaceC53449i1.setValue(null);
            interfaceC53449i12.setValue(new SelectedItem(false, null, 3, null));
            interfaceC53449i13.setValue(Boolean.FALSE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m218087g(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1296531166, i14, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeView.<anonymous> (CuratedTripsHomeView.kt:105)");
            }
            EgdsBasicMap egdsBasicMap = this.f279894d;
            InterfaceC53449i1<SelectedItem> interfaceC53449i1 = this.f279895e;
            AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment = this.f279896f;
            InterfaceC53449i1<String> interfaceC53449i12 = this.f279897g;
            interfaceC3048a.mo12271u(694279326);
            final InterfaceC53449i1<String> interfaceC53449i13 = this.f279897g;
            final InterfaceC53449i1<SelectedItem> interfaceC53449i14 = this.f279895e;
            final InterfaceC53449i1<Boolean> interfaceC53449i15 = this.f279898h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sv1.h2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69891g2.c.m218086h(interfaceC53449i13, interfaceC53449i14, interfaceC53449i15);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C74219r.m233914t(egdsBasicMap, interfaceC53449i1, affiliatesCuratedTripSuccessResponseFragment, interfaceC53449i12, (Function0) objMo12199O, interfaceC3048a, 27696);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m218087g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m218018A() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m218021D(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218082y(affiliatesCuratedTripSuccessResponseFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m218022E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final int m218023F(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: G */
    public static final void m218024G(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: H */
    public static final void m218025H(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: I */
    public static final boolean m218026I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final void m218027J(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public static final boolean m218028K(ScrollState scrollState, InterfaceC53449i1 interfaceC53449i1) {
        return scrollState.m6678j() + (m218023F(interfaceC53449i1) / 2) > m218023F(interfaceC53449i1);
    }

    /* renamed from: L */
    public static final boolean m218029L(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: M */
    public static final boolean m218030M(ScrollState scrollState) {
        return scrollState.m6678j() >= scrollState.m6677i();
    }

    /* renamed from: N */
    public static final boolean m218031N(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final Unit m218032O(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m218024G(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m218033P(InterfaceC53449i1 interfaceC53449i1, int i14) {
        m218025H(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m218034Q(Modifier modifier, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function0, InterfaceC53449i1 interfaceC53449i1, ScrollState scrollState, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218083z(modifier, affiliatesCuratedTripSuccessResponseFragment, function0, interfaceC53449i1, scrollState, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final int m218035R(int i14) {
        return -i14;
    }

    /* renamed from: S */
    public static final int m218036S(int i14) {
        return -i14;
    }

    /* renamed from: T */
    public static final void m218037T(@NotNull final ScrollState scrollState, final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final Function1<? super Integer, Unit> onVideoHeightUpdated, @NotNull final InterfaceC53449i1<Boolean> showFullMap, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        Modifier.Companion companion;
        final InterfaceC53449i1 interfaceC53449i1;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryButton saveItineraryButton;
        AffiliatesCuratedTripSuccessResponseFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripSuccessResponseFragment.Button1 button;
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Icon icon;
        Icon icon2;
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryDialog saveItineraryDialog;
        AffiliatesCuratedTripSuccessResponseFragment.MoreTripsCarousel moreTripsCarousel;
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        Intrinsics.checkNotNullParameter(onVideoHeightUpdated, "onVideoHeightUpdated");
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-346838476);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(scrollState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onVideoHeightUpdated) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? 2048 : 1024;
        }
        int i17 = i15;
        if ((i17 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-346838476, i17, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHomeViewContent (CuratedTripsHomeView.kt:174)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "tag_curated_trips_home_view_content_box");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-346443273);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion5 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion5.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7571f = C2043r1.m7571f(ScrollKt.m6667f(companion2, scrollState, false, null, false, 14, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1067350718);
            if (affiliatesCuratedTripSuccessResponseFragment == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 48;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = 48;
                C90443p0.m218378t0(onVideoHeightUpdated, C3519q2.m15206a(companion2, "curated_trips_hero_home_view"), affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a2, ((i17 >> 6) & 14) | 48, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            int i18 = i17 >> 3;
            C69991u4.m218419o(C3519q2.m15206a(companion2, "curated_trips_home_summary_view"), affiliatesCuratedTripSuccessResponseFragment, showFullMap, interfaceC3048a2, (i18 & 896) | (i17 & 112) | 6, 0);
            interfaceC3048a2.mo12271u(-1067335875);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == companion5.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sv1.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69891g2.m218038U(interfaceC53449i12, (TripsViewData) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            m218051d0(affiliatesCuratedTripSuccessResponseFragment, (Function1) objMo12199O2, interfaceC3048a2, (i18 & 14) | i16);
            AffiliateCarouselFragment affiliateCarouselFragment = (affiliatesCuratedTripSuccessResponseFragment == null || (moreTripsCarousel = affiliatesCuratedTripSuccessResponseFragment.getMoreTripsCarousel()) == null) ? null : moreTripsCarousel.getAffiliateCarouselFragment();
            interfaceC3048a2.mo12271u(-1067331897);
            if (affiliateCarouselFragment != null) {
                C69929l5.m218250N(affiliateCarouselFragment, interfaceC3048a2, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(modifierM7573h, C42759h.m134762p(c18518c.m48509y5(interfaceC3048a2, i19) + c18518c.m48120B5(interfaceC3048a2, i19))), interfaceC3048a2, 0);
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(-346408856);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion5.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048a2.mo12262r();
            AffiliatesDialog affiliatesDialog = (affiliatesCuratedTripSuccessResponseFragment == null || (saveItineraryDialog = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryDialog()) == null) ? null : saveItineraryDialog.getAffiliatesDialog();
            String token = (affiliatesCuratedTripSuccessResponseFragment == null || (saveItineraryButton = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryButton()) == null || (onAffiliatesButton = saveItineraryButton.getOnAffiliatesButton()) == null || (button = onAffiliatesButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null || (icon = uiPrimaryButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048a2.mo12271u(-346401315);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048a2, i16, 0);
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-346398497);
            if (numM195972m == null) {
                companion = companion2;
                interfaceC53449i1 = interfaceC53449i12;
            } else {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), new AbstractC82436f.Leading(numM195972m.intValue(), null, 2, null), affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryButton().getOnAffiliatesButton().getButton().getUiPrimaryButton().getPrimary(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
                Modifier modifierMo7508d = c2024l.mo7508d(C1998d1.m7352o(C3519q2.m15206a(companion2, "tag_curated_trips_home_view_floating_button"), 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048a2, i19), 7, null), companion3.m12799b());
                interfaceC3048a2.mo12271u(-1067289939);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(affiliatesCuratedTripSuccessResponseFragment);
                Object objMo12199O4 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion5.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: sv1.p1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69891g2.m218041X(affiliatesCuratedTripSuccessResponseFragment, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O4);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierMo7508d, false, (Function1) objMo12199O4, 1, null);
                interfaceC3048a2.mo12271u(-1067282650);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (objMo12199O5 == companion5.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: sv1.q1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69891g2.m218042Y(interfaceC53449i13);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                companion = companion2;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                interfaceC53449i1 = interfaceC53449i12;
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O5, modifierM241498f, null, interfaceC3048a3, 48, 8);
                interfaceC3048a2 = interfaceC3048a3;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-346365346);
            if (m218039V(interfaceC53449i13) && affiliatesDialog != null) {
                interfaceC3048a2.mo12271u(-346356708);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (objMo12199O6 == companion5.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: sv1.r1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69891g2.m218043Z(interfaceC53449i13);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                C70006w5.m218491q(null, affiliatesDialog, (Function0) objMo12199O6, affiliatesCuratedTripSuccessResponseFragment, interfaceC3048a4, ((i17 << 6) & 7168) | 390, 0);
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a2.mo12262r();
            final TripsViewData tripsViewData = (TripsViewData) interfaceC53449i1.getValue();
            interfaceC3048a2.mo12271u(-346354266);
            if (tripsViewData != null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(c2024l.mo7508d(companion, companion3.m12799b()), "tag_curated_trips_home_view_favourite_toast");
                TripsToast toast = tripsViewData.getToast();
                interfaceC3048a2.mo12271u(-1067260381);
                Object objMo12199O7 = interfaceC3048a2.mo12199O();
                if (objMo12199O7 == companion5.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: sv1.s1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69891g2.m218045a0(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O7);
                }
                Function0 function0 = (Function0) objMo12199O7;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-1067259277);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(tripsViewData);
                Object objMo12199O8 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O8 == companion5.m12453a()) {
                    objMo12199O8 = new Function0() { // from class: sv1.u1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69891g2.m218047b0(tripsViewData, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O8);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
                C68800b2.m215019F0(modifierM15206a2, toast, function0, (Function0) objMo12199O8, interfaceC3048a5, 384, 0);
                interfaceC3048a2 = interfaceC3048a5;
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.v1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69891g2.m218049c0(scrollState, affiliatesCuratedTripSuccessResponseFragment, onVideoHeightUpdated, showFullMap, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m218038U(InterfaceC53449i1 interfaceC53449i1, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final boolean m218039V(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: W */
    public static final void m218040W(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: X */
    public static final Unit m218041X(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, InterfaceC77038w semantics) {
        AffiliatesCuratedTripSuccessResponseFragment.SaveItineraryButton saveItineraryButton;
        AffiliatesCuratedTripSuccessResponseFragment.OnAffiliatesButton onAffiliatesButton;
        AffiliatesCuratedTripSuccessResponseFragment.Button1 button;
        UiPrimaryButton uiPrimaryButton;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf((affiliatesCuratedTripSuccessResponseFragment == null || (saveItineraryButton = affiliatesCuratedTripSuccessResponseFragment.getSaveItineraryButton()) == null || (onAffiliatesButton = saveItineraryButton.getOnAffiliatesButton()) == null || (button = onAffiliatesButton.getButton()) == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null) ? null : uiPrimaryButton.getPrimary()));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m218042Y(InterfaceC53449i1 interfaceC53449i1) {
        m218040W(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m218043Z(InterfaceC53449i1 interfaceC53449i1) {
        m218040W(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m218045a0(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m218047b0(TripsViewData tripsViewData, InterfaceC53449i1 interfaceC53449i1) {
        Function0<Unit> function0M116740c = tripsViewData.m116740c();
        if (function0M116740c != null) {
            function0M116740c.invoke();
        }
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m218049c0(ScrollState scrollState, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218037T(scrollState, affiliatesCuratedTripSuccessResponseFragment, function1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final void m218051d0(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final Function1<? super TripsViewData, Unit> handleSaveResult, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesCuratedTripSuccessResponseFragment.Itinerary itinerary;
        AffiliatesCuratedTripItineraryFragment affiliatesCuratedTripItineraryFragment;
        Intrinsics.checkNotNullParameter(handleSaveResult, "handleSaveResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1775371581);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleSaveResult) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1775371581, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsItineraryList (CuratedTripsHomeView.kt:270)");
            }
            List<AffiliatesCuratedTripItineraryFragment.Section> listM1850a = (affiliatesCuratedTripSuccessResponseFragment == null || (itinerary = affiliatesCuratedTripSuccessResponseFragment.getItinerary()) == null || (affiliatesCuratedTripItineraryFragment = itinerary.getAffiliatesCuratedTripItineraryFragment()) == null) ? null : affiliatesCuratedTripItineraryFragment.m1850a();
            if (listM1850a != null) {
                Iterator<T> it = listM1850a.iterator();
                while (it.hasNext()) {
                    C69900h4.m218146D0((AffiliatesCuratedTripItineraryFragment.Section) it.next(), handleSaveResult, interfaceC3048aMo12172C, i15 & 112);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69891g2.m218053e0(affiliatesCuratedTripSuccessResponseFragment, handleSaveResult, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e0 */
    public static final Unit m218053e0(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218051d0(affiliatesCuratedTripSuccessResponseFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m218055f0(final boolean z14, final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0<Unit> function0, @NotNull final InterfaceC53449i1<Boolean> showFullMap, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super Integer, Unit> function12;
        Function1<? super Integer, Unit> function13;
        Function0<Unit> function02;
        final Function1<? super Integer, Unit> function14;
        final Function0<Unit> function03;
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1091485660);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? 2048 : 1024;
        }
        int i18 = i15 & 16;
        if (i18 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function03 = function0;
            function14 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1644555664);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sv1.l1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69891g2.m218057g0();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1644552816);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: sv1.m1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69891g2.m218059h0(((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = (Function1) objMo12199O2;
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1091485660, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsToolbar (CuratedTripsHomeView.kt:288)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(558508450);
                function02 = function0;
                C90443p0.m218388y0(C3519q2.m15206a(Modifier.INSTANCE, "curated_trips_summary_scrolled_toolbar"), affiliatesCuratedTripSuccessResponseFragment, function02, showFullMap, interfaceC3048aMo12172C, (i16 & 112) | 6 | (i16 & 896) | (i16 & 7168), 0);
                interfaceC3048aMo12172C.mo12262r();
                function13 = function12;
            } else {
                Function0<Unit> function04 = function0;
                interfaceC3048aMo12172C.mo12271u(558722009);
                function13 = function12;
                m218063j0(affiliatesCuratedTripSuccessResponseFragment, function04, showFullMap, function13, interfaceC3048aMo12172C, (i16 >> 3) & 8190);
                function02 = function04;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function14 = function13;
            function03 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69891g2.m218061i0(z14, affiliatesCuratedTripSuccessResponseFragment, function03, showFullMap, function14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m218057g0() {
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m218059h0(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m218061i0(boolean z14, AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function0, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218055f0(z14, affiliatesCuratedTripSuccessResponseFragment, function0, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final void m218063j0(final AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, @NotNull final Function0<Unit> onDismiss, @NotNull final InterfaceC53449i1<Boolean> showFullMap, @NotNull final Function1<? super Integer, Unit> onToolbarHeightUpdated, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliatesCuratedTripSuccessResponseFragment.NavigationBar navigationBar;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(showFullMap, "showFullMap");
        Intrinsics.checkNotNullParameter(onToolbarHeightUpdated, "onToolbarHeightUpdated");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(777299642);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripSuccessResponseFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showFullMap) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onToolbarHeightUpdated) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(777299642, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsToolbarWithScrim (CuratedTripsHomeView.kt:313)");
            }
            float top = C1987a2.m7257f(C2007f2.m7417e(InterfaceC2064y1.INSTANCE, interfaceC3048aMo12172C, 6), interfaceC3048aMo12172C, 0).getTop();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            float f14 = 200;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(C3088p.m12868a(companion, 180.0f), 0.0f, 1, null), C42759h.m134762p(f14)), "tag_curated_trips_hero_home_toolbar_scrim");
            C69860c c69860c = C69860c.f279812a;
            AbstractC6422c.a aVar = new AbstractC6422c.a(new AbstractC6420a.b(c69860c.m217997a()));
            int i17 = AbstractC6422c.a.f33425b;
            C81911b.m259384a(aVar, modifierM15206a, null, interfaceC3048aMo12172C, i17 | 48, 4);
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69860c.m217998b())), C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(C3088p.m12868a(companion, 180.0f), 0.0f, 1, null), C42759h.m134762p(f14)), "tag_curated_trips_hero_home_toolbar_scrim1"), null, interfaceC3048aMo12172C, i17 | 48, 4);
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(c69860c.m217999c())), C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(C3088p.m12868a(companion, 180.0f), 0.0f, 1, null), C42759h.m134762p(f14)), "tag_curated_trips_hero_home_toolbar_scrim2"), null, interfaceC3048aMo12172C, i17 | 48, 4);
            AffiliatesNavigationBarFragments affiliatesNavigationBarFragments = (affiliatesCuratedTripSuccessResponseFragment == null || (navigationBar = affiliatesCuratedTripSuccessResponseFragment.getNavigationBar()) == null) ? null : navigationBar.getAffiliatesNavigationBarFragments();
            interfaceC3048aMo12172C.mo12271u(341422286);
            if (affiliatesNavigationBarFragments != null) {
                C90443p0.m218346d0(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, top, 0.0f, 0.0f, 13, null), "curated_trips_hero_home_toolbar"), affiliatesNavigationBarFragments, onDismiss, showFullMap, onToolbarHeightUpdated, interfaceC3048aMo12172C, (i16 << 3) & 65408, 0);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.x1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69891g2.m218065k0(affiliatesCuratedTripSuccessResponseFragment, onDismiss, showFullMap, onToolbarHeightUpdated, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k0 */
    public static final Unit m218065k0(AffiliatesCuratedTripSuccessResponseFragment affiliatesCuratedTripSuccessResponseFragment, Function0 function0, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218063j0(affiliatesCuratedTripSuccessResponseFragment, function0, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218082y(final ac.AffiliatesCuratedTripSuccessResponseFragment r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69891g2.m218082y(ac.o2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0216  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218083z(androidx.compose.p019ui.Modifier r17, final ac.AffiliatesCuratedTripSuccessResponseFragment r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.Boolean> r20, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.ScrollState r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69891g2.m218083z(androidx.compose.ui.Modifier, ac.o2, kotlin.jvm.functions.Function0, n0.i1, androidx.compose.foundation.ScrollState, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final int m218019B(int i14) {
        return i14;
    }

    /* renamed from: C */
    public static final int m218020C(int i14) {
        return i14;
    }
}
