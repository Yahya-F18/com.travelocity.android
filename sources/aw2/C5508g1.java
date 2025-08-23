package aw2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.C5508g1;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import e60.TripsUIBookedItemCard;
import e60.TripsUIItemCardCommentActionCount;
import fw2.C28410b1;
import hq1.C32718a;
import io.ably.lib.transport.Defaults;
import iw2.C35696j;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import ke.UiLinkAction;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46996bm;
import md0.ec4;
import md0.vr0;
import op0.Event;
import op0.TripItemSelected;
import org.jetbrains.annotations.NotNull;
import ot2.C58339e;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import x60.TripsUILinkAction;
import xv3.InterfaceC84103o0;
import y40.TripsBookedItemCardAction;

/* compiled from: TripsUIBookedItemCard.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u0004\u001a!\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\r\u001a\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0018*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\" \u0010!\u001a\u0004\u0018\u00010\u001e*\b\u0012\u0004\u0012\u00020\u001d0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Le60/e0;", "tripsUIBookedItemCard", "", "C", "(Le60/e0;Landroidx/compose/runtime/a;I)V", "tripsBookedItemCard", "Landroidx/compose/ui/Modifier;", "modifier", "", "isImageOnLeft", Defaults.ABLY_VERSION_PARAM, "(Le60/e0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "m", "(Le60/e0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "x", "p", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "z", "(Lke/c2;Landroidx/compose/runtime/a;I)V", "Lk50/c;", "Lop0/b;", "N", "(Lk50/c;)Lop0/b;", "Lke/s3;", "M", "(Le60/e0;)Lke/s3;", "tripsCardAction", "", "Le60/e0$f;", "Le60/v1;", "L", "(Ljava/util/List;)Le60/v1;", "commentActionCount", "isSectionVisible", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.g1 */
/* loaded from: classes2.dex */
public final class C5508g1 {

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.TripsUIBookedItemCardKt$TripsUIBookedItemsCard$1$1", m123675f = "TripsUIBookedItemCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: aw2.g1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29554d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIBookedItemCard f29555e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f29556f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29555e = tripsUIBookedItemCard;
            this.f29556f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29555e, this.f29556f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f29554d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TripsUIBookedItemCard.Analytics analytics = this.f29555e.getAnalytics();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = analytics != null ? analytics.getClientSideImpressionEventAnalytics() : null;
            if (clientSideImpressionEventAnalytics != null) {
                InterfaceC74590v.a.m234672f(this.f29556f, clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName(), vr0.f205001h.getRawValue(), null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIBookedItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw2.g1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIBookedItemCard f29557d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f29558e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC80867b f29559f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f29560g;

        /* compiled from: TripsUIBookedItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.g1$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f29561a;

            static {
                int[] iArr = new int[ec4.values().length];
                try {
                    iArr[ec4.f190327g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ec4.f190328h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f29561a = iArr;
            }
        }

        public b(TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f29557d = tripsUIBookedItemCard;
            this.f29558e = interfaceC74590v;
            this.f29559f = interfaceC80867b;
            this.f29560g = interfaceC53449i1;
        }

        /* renamed from: k */
        public static final Unit m25428k(TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b) {
            TripsBookedItemCardAction tripsBookedItemCardAction;
            UiLinkAction uiLinkActionM25397M = C5508g1.m25397M(tripsUIBookedItemCard);
            TripsUIBookedItemCard.BookedCardAction bookedCardAction = tripsUIBookedItemCard.getBookedCardAction();
            TripsUILinkAction tripsUILinkAction = (bookedCardAction == null || (tripsBookedItemCardAction = bookedCardAction.getTripsBookedItemCardAction()) == null) ? null : tripsBookedItemCardAction.getTripsUILinkAction();
            if (uiLinkActionM25397M != null) {
                C68042r.m213549l(interfaceC74590v, uiLinkActionM25397M.getAnalytics().getClientSideAnalytics());
                interfaceC80867b.navigate(C80871f.m255877h(uiLinkActionM25397M));
            } else if (tripsUILinkAction != null) {
                interfaceC74590v.track(C5508g1.m25398N(tripsUILinkAction.getAnalytics().getTripsUIClickstreamAnalytics()), tripsUILinkAction.getAnalytics().getTripsUIClickstreamAnalytics().getPayload());
                interfaceC80867b.navigate(C80871f.m255879j(tripsUILinkAction));
            }
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m25429m(InterfaceC53449i1 interfaceC53449i1) {
            C5508g1.m25389E(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m25430n(TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC77038w semantics) {
            String accessibility;
            TripsBookedItemCardAction tripsBookedItemCardAction;
            TripsUILinkAction tripsUILinkAction;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            UiLinkAction uiLinkActionM25397M = C5508g1.m25397M(tripsUIBookedItemCard);
            if (uiLinkActionM25397M == null || (accessibility = uiLinkActionM25397M.getAccessibility()) == null) {
                TripsUIBookedItemCard.BookedCardAction bookedCardAction = tripsUIBookedItemCard.getBookedCardAction();
                accessibility = (bookedCardAction == null || (tripsBookedItemCardAction = bookedCardAction.getTripsBookedItemCardAction()) == null || (tripsUILinkAction = tripsBookedItemCardAction.getTripsUILinkAction()) == null) ? null : tripsUILinkAction.getAccessibility();
            }
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241600E0(semantics, 1.0f);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m25431i(InterfaceC3048a interfaceC3048a, int i14) {
            TripsUIBookedItemCard tripsUIBookedItemCard;
            TripsUIBookedItemCard.ContextualCardPrimer contextualCardPrimer;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1235626492, i14, -1, "com.eg.shareduicomponents.trips.tripItems.TripsUIBookedItemsCard.<anonymous> (TripsUIBookedItemCard.kt:106)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1649160980);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f29557d) | interfaceC3048a.mo12203Q(this.f29558e) | interfaceC3048a.mo12203Q(this.f29559f);
            final TripsUIBookedItemCard tripsUIBookedItemCard2 = this.f29557d;
            final InterfaceC74590v interfaceC74590v = this.f29558e;
            final InterfaceC80867b interfaceC80867b = this.f29559f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: aw2.h1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5508g1.b.m25428k(tripsUIBookedItemCard2, interfaceC74590v, interfaceC80867b);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM6657c = FocusableKt.m6657c(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), false, null, 2, null);
            interfaceC3048a.mo12271u(1649200404);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f29557d);
            final TripsUIBookedItemCard tripsUIBookedItemCard3 = this.f29557d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: aw2.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5508g1.b.m25430n(tripsUIBookedItemCard3, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O2, 1, null);
            TripsUIBookedItemCard tripsUIBookedItemCard4 = this.f29557d;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f29560g;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            EnumC2048t0 enumC2048t0 = EnumC2048t0.Max;
            Modifier modifierM7555a = C2042r0.m7555a(companion, enumC2048t0);
            InterfaceC3070c.b bVarM12808k = companion2.m12808k();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7555a);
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
            int i15 = a.f29561a[tripsUIBookedItemCard4.getMediaPosition().ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(1193785651);
                Modifier modifierM7348k = C1998d1.m7348k(C2042r0.m7555a(C2043r1.m7573h(companion, 0.0f, 1, null), enumC2048t0), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                tripsUIBookedItemCard = tripsUIBookedItemCard4;
                C5508g1.m25420v(tripsUIBookedItemCard, C2043r1.m7569d(companion, 0.0f, 1, null), false, interfaceC3048a, 48, 4);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
                Unit unit = Unit.f159932a;
            } else if (i15 != 2) {
                interfaceC3048a.mo12271u(592745594);
                interfaceC3048a.mo12262r();
                Unit unit2 = Unit.f159932a;
                tripsUIBookedItemCard = tripsUIBookedItemCard4;
            } else {
                interfaceC3048a.mo12271u(1194572152);
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048a, 48);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                C5508g1.m25420v(tripsUIBookedItemCard4, C2043r1.m7573h(companion, 0.0f, 1, null), false, interfaceC3048a, 432, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
                Unit unit3 = Unit.f159932a;
                tripsUIBookedItemCard = tripsUIBookedItemCard4;
            }
            interfaceC3048a.mo12271u(592750673);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: aw2.j1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5508g1.b.m25429m(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM182576b = C58339e.m182576b(companion, null, (Function0) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM182576b);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            interfaceC3048a.mo12271u(-56511254);
            if (C5508g1.m25388D(interfaceC53449i1) && (contextualCardPrimer = tripsUIBookedItemCard.getContextualCardPrimer()) != null) {
                C28410b1.m84693y(contextualCardPrimer.getTripsUIItemCardContextualContentPrimer().getItemId(), null, null, null, interfaceC3048a, 0, 14);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25431i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m25385A(Image image, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, image.m120541e());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m25386B(Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25424z(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m25387C(@NotNull final TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUIBookedItemCard, "tripsUIBookedItemCard");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1082111157);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIBookedItemCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1082111157, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsUIBookedItemsCard (TripsUIBookedItemCard.kt:77)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            String identifier = tripsUIBookedItemCard.getIdentifier();
            interfaceC3048aMo12172C.mo12271u(122067165);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(identifier);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(122071047);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIBookedItemCard) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(tripsUIBookedItemCard, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(tripsUIBookedItemCard, (Function2) objMo12199O2, interfaceC3048aMo12172C, i15 & 14);
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(1235626492, true, new b(tripsUIBookedItemCard, tracking, interfaceC80867b, interfaceC53449i1), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C1998d1.m7352o(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "tripsUIBookedItemsCard"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5508g1.m25390F(tripsUIBookedItemCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final boolean m25388D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final void m25389E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    public static final Unit m25390F(TripsUIBookedItemCard tripsUIBookedItemCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25387C(tripsUIBookedItemCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final TripsUIItemCardCommentActionCount m25396L(List<TripsUIBookedItemCard.CommentsAndVote> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TripsUIBookedItemCard.CommentsAndVote) next).getTripsUIItemCardCommentActionCount() != null) {
                break;
            }
        }
        TripsUIBookedItemCard.CommentsAndVote commentsAndVote = (TripsUIBookedItemCard.CommentsAndVote) next;
        if (commentsAndVote != null) {
            return commentsAndVote.getTripsUIItemCardCommentActionCount();
        }
        return null;
    }

    /* renamed from: M */
    public static final UiLinkAction m25397M(TripsUIBookedItemCard tripsUIBookedItemCard) {
        TripsUIBookedItemCard.BookedCardAction bookedCardAction = tripsUIBookedItemCard.getBookedCardAction();
        if (bookedCardAction != null) {
            return bookedCardAction.getTripsBookedItemCardAction().getUiLinkAction();
        }
        return null;
    }

    /* renamed from: N */
    public static final TripItemSelected m25398N(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new TripItemSelected(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25411m(final e60.TripsUIBookedItemCard r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5508g1.m25411m(e60.e0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m25412n(TripsUIBookedItemCard tripsUIBookedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25411m(tripsUIBookedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m25413o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0305  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25414p(final e60.TripsUIBookedItemCard r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5508g1.m25414p(e60.e0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m25415q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m25416r(TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, tripsUIBookedItemCard.getPrimary());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m25417s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m25418t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m25419u(TripsUIBookedItemCard tripsUIBookedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25414p(tripsUIBookedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25420v(final e60.TripsUIBookedItemCard r14, androidx.compose.p019ui.Modifier r15, boolean r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5508g1.m25420v(e60.e0, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m25421w(TripsUIBookedItemCard tripsUIBookedItemCard, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25420v(tripsUIBookedItemCard, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m25422x(final TripsUIBookedItemCard tripsUIBookedItemCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(781436871);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIBookedItemCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(781436871, i15, -1, "com.eg.shareduicomponents.trips.tripItems.BookedItemCardMenu (TripsUIBookedItemCard.kt:250)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1078003985);
            C20475j c20475j = new C20475j();
            int i16 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            TripsUIBookedItemCard.Menu menu = tripsUIBookedItemCard.getMenu();
            C35696j.m106767e(coroutineScope, c20475j, menu != null ? menu.getTripsUIItemCardMenu() : null, interfaceC3048aMo12172C, i16 << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5508g1.m25423y(tripsUIBookedItemCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m25423y(TripsUIBookedItemCard tripsUIBookedItemCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25422x(tripsUIBookedItemCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m25424z(final Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC62199a enumC62199aM96931e;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1983311473);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1983311473, i15, -1, "com.eg.shareduicomponents.trips.tripItems.LogoImage (TripsUIBookedItemCard.kt:343)");
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.m120543g(), false, null, false, 12, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(485081859);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aw2.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5508g1.m25385A(image, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "tripsLogoImage");
            EnumC46996bm enumC46996bmM120540d = image.m120540d();
            if (enumC46996bmM120540d == null || (enumC62199aM96931e = C32718a.m96931e(enumC46996bmM120540d, null, 1, null)) == null) {
                enumC62199aM96931e = EnumC62199a.f247568e;
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, modifierM15206a, null, new AbstractC62205g.SizeValue(c18518c.m48191K4(interfaceC3048aMo12172C, i16), c18518c.m48295X4(interfaceC3048aMo12172C, i16), null), enumC62199aM96931e, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8100);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5508g1.m25386B(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
