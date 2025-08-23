package sj1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.C36709a2;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p176dc.AffiliatesTravelerCollectionDetailsQuery;
import p237fc.AffiliatesCreatorFragment;
import p237fc.AffiliatesTravelerCollectionDetailsFailureResponseFragment;
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import p378kc.AffiliatesPagingButton;
import p378kc.AffiliatesPagingNextAction;
import p378kc.AffiliatesPagingPrevAction;
import p378kc.AffiliatesTravelerErrorViewFragment;
import p658v0.C76975c;
import rz2.C66903q;
import sj1.C68853p;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: AffiliatesTravelerCollectionDetails.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a3\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010 \u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a/\u0010\"\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\"\u0010!\u001aG\u0010,\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001c2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0001¢\u0006\u0004\b,\u0010-¨\u0006/²\u0006\u000e\u0010.\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ldc/c$c;", "state", "Lkotlin/Function0;", "", "onDismiss", "j", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Lfc/d2$d;", "impressionAnalytics", "Ltz2/v;", "tracking", "D", "(Ljava/util/List;Ltz2/v;)V", "Lfc/y1$c;", "C", "m", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ldc/c$a;", "data", "s", "(Ldc/c$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Lxv3/o0;", "scope", "", "itemCount", "", "loopEnabled", "A", "(Landroidx/compose/foundation/pager/PagerState;Lxv3/o0;IZ)V", "B", "Lfc/d2;", "successResponseFragment", "totalSize", "onCloseSheet", "Lkc/vk;", "nextButtonPagingButtonFragment", "previousButtonPagingFragment", "", "titleHeadingAccessibilityLabel", Defaults.ABLY_VERSION_PARAM, "(Lfc/d2;ILkotlin/jvm/functions/Function0;Lkc/vk;Lkc/vk;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "isSheetVisible", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj1.p */
/* loaded from: classes18.dex */
public final class C68853p {

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$AffiliateTravelerCollectionDetails$2$3$1$1", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275823d;

        /* renamed from: e */
        public final /* synthetic */ List<AffiliatesTravelerCollectionDetailsFailureResponseFragment.ImpressionAnalytic> f275824e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f275825f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<AffiliatesTravelerCollectionDetailsFailureResponseFragment.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f275824e = list;
            this.f275825f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f275824e, this.f275825f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f275823d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68853p.m215192C(this.f275824e, this.f275825f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$AffiliatesTravelerCollectionDetailsResponseHandler$2$1$1", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275826d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment f275827e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f275828f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f275827e = affiliatesTravelerCollectionDetailsSuccessResponseFragment;
            this.f275828f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f275827e, this.f275828f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f275826d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68853p.m215193D(this.f275827e.m79421d(), this.f275828f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$AffiliatesTravelerCollectionDetailsResponseHandler$3$1$1", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275829d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsFailureResponseFragment f275830e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f275831f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AffiliatesTravelerCollectionDetailsFailureResponseFragment affiliatesTravelerCollectionDetailsFailureResponseFragment, InterfaceC74590v interfaceC74590v, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f275830e = affiliatesTravelerCollectionDetailsFailureResponseFragment;
            this.f275831f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f275830e, this.f275831f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f275829d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68853p.m215192C(this.f275830e.m80017c(), this.f275831f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sj1.p$d */
    public static final class d implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesPagingButton f275832d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f275833e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f275834f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f275835g;

        /* renamed from: h */
        public final /* synthetic */ int f275836h;

        /* renamed from: i */
        public final /* synthetic */ AffiliatesPagingButton f275837i;

        /* renamed from: j */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails f275838j;

        /* renamed from: k */
        public final /* synthetic */ String f275839k;

        /* renamed from: l */
        public final /* synthetic */ AffiliatesCreatorFragment.CreatorImage f275840l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f275841m;

        /* renamed from: n */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment f275842n;

        /* renamed from: o */
        public final /* synthetic */ String f275843o;

        /* renamed from: p */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader f275844p;

        /* renamed from: q */
        public final /* synthetic */ AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails f275845q;

        public d(AffiliatesPagingButton affiliatesPagingButton, InterfaceC74590v interfaceC74590v, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, AffiliatesPagingButton affiliatesPagingButton2, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, String str, AffiliatesCreatorFragment.CreatorImage creatorImage, Function0<Unit> function0, AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment, String str2, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails) {
            this.f275832d = affiliatesPagingButton;
            this.f275833e = interfaceC74590v;
            this.f275834f = pagerState;
            this.f275835g = interfaceC84103o0;
            this.f275836h = i14;
            this.f275837i = affiliatesPagingButton2;
            this.f275838j = collectionDetails;
            this.f275839k = str;
            this.f275840l = creatorImage;
            this.f275841m = function0;
            this.f275842n = affiliatesTravelerCollectionDetailsSuccessResponseFragment;
            this.f275843o = str2;
            this.f275844p = collectionHeader;
            this.f275845q = shopDetails;
        }

        /* renamed from: i */
        public static final Unit m215222i(AffiliatesPagingButton affiliatesPagingButton, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, InterfaceC74590v interfaceC74590v) {
            AffiliatesPagingNextAction affiliatesPagingNextAction = affiliatesPagingButton.getAction().getAffiliatesPagingNextAction();
            if (affiliatesPagingNextAction != null) {
                C75879b.m237742O1(interfaceC74590v, affiliatesPagingNextAction, "Collection");
            }
            C68853p.m215190A(pagerState, interfaceC84103o0, i14, true);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m215223k(AffiliatesPagingButton affiliatesPagingButton, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i14, InterfaceC74590v interfaceC74590v) {
            AffiliatesPagingPrevAction affiliatesPagingPrevAction = affiliatesPagingButton.getAction().getAffiliatesPagingPrevAction();
            if (affiliatesPagingPrevAction != null) {
                C75879b.m237745P1(interfaceC74590v, affiliatesPagingPrevAction, "Collection");
            }
            C68853p.m215191B(pagerState, interfaceC84103o0, i14, true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m215224h(InterfaceC2296u HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1483846602, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionItems.<anonymous>.<anonymous> (AffiliatesTravelerCollectionDetails.kt:295)");
            }
            interfaceC3048a.mo12271u(879937422);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f275832d) | interfaceC3048a.mo12203Q(this.f275833e) | interfaceC3048a.mo12268t(this.f275834f) | interfaceC3048a.mo12203Q(this.f275835g) | interfaceC3048a.mo12283y(this.f275836h);
            final AffiliatesPagingButton affiliatesPagingButton = this.f275832d;
            final PagerState pagerState = this.f275834f;
            final InterfaceC84103o0 interfaceC84103o0 = this.f275835g;
            final int i16 = this.f275836h;
            final InterfaceC74590v interfaceC74590v = this.f275833e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: sj1.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68853p.d.m215222i(affiliatesPagingButton, pagerState, interfaceC84103o0, i16, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(879955472);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f275837i) | interfaceC3048a.mo12203Q(this.f275833e) | interfaceC3048a.mo12268t(this.f275834f) | interfaceC3048a.mo12203Q(this.f275835g) | interfaceC3048a.mo12283y(this.f275836h);
            final AffiliatesPagingButton affiliatesPagingButton2 = this.f275837i;
            final PagerState pagerState2 = this.f275834f;
            final InterfaceC84103o0 interfaceC84103o02 = this.f275835g;
            final int i17 = this.f275836h;
            final InterfaceC74590v interfaceC74590v2 = this.f275833e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function03 = new Function0() { // from class: sj1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68853p.d.m215223k(affiliatesPagingButton2, pagerState2, interfaceC84103o02, i17, interfaceC74590v2);
                    }
                };
                interfaceC3048a.mo12187I(function03);
                objMo12199O2 = function03;
            }
            Function0 function04 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            if (i14 == this.f275836h - 1) {
                interfaceC3048a.mo12271u(1509391435);
                C68814f0.m215153n(this.f275839k, this.f275838j.getAffiliatesTravelerCollectionFragment().getName(), this.f275840l, this.f275838j.getAffiliatesTravelerCollectionFragment().getDescription(), this.f275841m, this.f275842n, function04, function02, this.f275843o, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1510052572);
                C68800b2.m215058Z(this.f275844p, this.f275838j, this.f275845q, i14, this.f275841m, function02, function04, interfaceC3048a, (i15 << 6) & 7168, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m215224h(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$onNextButtonClickForNavigation$1", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {242}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275846d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f275847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PagerState pagerState, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f275847e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f275847e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275846d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f275847e;
                int currentPage = pagerState.getCurrentPage() + 1;
                this.f275846d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, currentPage, 0.0f, null, this, 6, null) == objM68194g) {
                    return objM68194g;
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$onNextButtonClickForNavigation$2", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {246}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275848d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f275849e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(PagerState pagerState, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f275849e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f275849e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275848d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f275849e;
                this.f275848d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, 0, 0.0f, null, this, 6, null) == objM68194g) {
                    return objM68194g;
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
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$onPreviousButtonClickForNavigation$1", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {260}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275850d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f275851e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(PagerState pagerState, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f275851e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f275851e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275850d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f275851e;
                int currentPage = pagerState.getCurrentPage() - 1;
                this.f275850d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, currentPage, 0.0f, null, this, 6, null) == objM68194g) {
                    return objM68194g;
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionDetails.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsKt$onPreviousButtonClickForNavigation$2", m123675f = "AffiliatesTravelerCollectionDetails.kt", m123676l = {264}, m123677m = "invokeSuspend")
    /* renamed from: sj1.p$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275852d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f275853e;

        /* renamed from: f */
        public final /* synthetic */ int f275854f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(PagerState pagerState, int i14, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f275853e = pagerState;
            this.f275854f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f275853e, this.f275854f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275852d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f275853e;
                int i15 = this.f275854f - 1;
                this.f275852d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, i15, 0.0f, null, this, 6, null) == objM68194g) {
                    return objM68194g;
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m215190A(@NotNull PagerState pagerState, @NotNull InterfaceC84103o0 scope, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        int i15 = i14 - 1;
        if (pagerState.getCurrentPage() < i15) {
            C84086k.m264625d(scope, null, null, new e(pagerState, null), 3, null);
        } else if (pagerState.getCurrentPage() == i15 && z14) {
            C84086k.m264625d(scope, null, null, new f(pagerState, null), 3, null);
        }
    }

    /* renamed from: B */
    public static final void m215191B(@NotNull PagerState pagerState, @NotNull InterfaceC84103o0 scope, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (pagerState.getCurrentPage() != 0) {
            C84086k.m264625d(scope, null, null, new g(pagerState, null), 3, null);
        } else if (z14) {
            C84086k.m264625d(scope, null, null, new h(pagerState, i14, null), 3, null);
        }
    }

    /* renamed from: C */
    public static final void m215192C(List<AffiliatesTravelerCollectionDetailsFailureResponseFragment.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C75879b.m237724I1(interfaceC74590v, ((AffiliatesTravelerCollectionDetailsFailureResponseFragment.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Collection");
            }
        }
    }

    /* renamed from: D */
    public static final void m215193D(List<AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ImpressionAnalytic> list, InterfaceC74590v interfaceC74590v) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C75879b.m237757T1(interfaceC74590v, ((AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent(), "Collection");
            }
        }
    }

    /* renamed from: j */
    public static final void m215203j(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AffiliatesTravelerCollectionDetailsQuery.Data>> state, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        AffiliatesTravelerCollectionDetailsFailureResponseFragment.ErrorView errorView;
        AffiliatesTravelerCollectionDetailsQuery.AffiliatesTravelerCollectionDetails affiliatesTravelerCollectionDetails;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-384927457);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1184476659);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sj1.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68853p.m215204k();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function0<Unit> function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-384927457, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliateTravelerCollectionDetails (AffiliatesTravelerCollectionDetails.kt:73)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AbstractC76863d<AffiliatesTravelerCollectionDetailsQuery.Data> value = state.getValue();
            AbstractC76863d<AffiliatesTravelerCollectionDetailsQuery.Data> value2 = state.getValue();
            if (value2 instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(159624420);
                m215206m(function02, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (value2 instanceof AbstractC76863d.Success) {
                    interfaceC3048aMo12172C.mo12271u(159749877);
                    AffiliatesTravelerCollectionDetailsQuery.Data dataMo240752a = value.mo240752a();
                    AffiliatesTravelerCollectionDetailsQuery.AffiliatesTravelerCollectionDetails affiliatesTravelerCollectionDetails2 = dataMo240752a != null ? dataMo240752a.getAffiliatesTravelerCollectionDetails() : null;
                    if (affiliatesTravelerCollectionDetails2 != null) {
                        m215212s(affiliatesTravelerCollectionDetails2, function02, interfaceC3048aMo12172C, i16 & 112, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(value2 instanceof AbstractC76863d.Error)) {
                        interfaceC3048aMo12172C.mo12271u(-826135354);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(160060125);
                    AffiliatesTravelerCollectionDetailsQuery.Data dataMo240752a2 = value.mo240752a();
                    AffiliatesTravelerCollectionDetailsFailureResponseFragment affiliatesTravelerCollectionDetailsFailureResponseFragment = (dataMo240752a2 == null || (affiliatesTravelerCollectionDetails = dataMo240752a2.getAffiliatesTravelerCollectionDetails()) == null) ? null : affiliatesTravelerCollectionDetails.getAffiliatesTravelerCollectionDetailsFailureResponseFragment();
                    AffiliatesTravelerErrorViewFragment affiliatesTravelerErrorViewFragment = (affiliatesTravelerCollectionDetailsFailureResponseFragment == null || (errorView = affiliatesTravelerCollectionDetailsFailureResponseFragment.getErrorView()) == null) ? null : errorView.getAffiliatesTravelerErrorViewFragment();
                    interfaceC3048aMo12172C.mo12271u(-826111474);
                    if (affiliatesTravelerErrorViewFragment != null) {
                        C36709a2.m109725s(affiliatesTravelerErrorViewFragment, false, function02, interfaceC3048aMo12172C, (i16 << 3) & 896, 2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    List<AffiliatesTravelerCollectionDetailsFailureResponseFragment.ImpressionAnalytic> listM80017c = affiliatesTravelerCollectionDetailsFailureResponseFragment != null ? affiliatesTravelerCollectionDetailsFailureResponseFragment.m80017c() : null;
                    if (listM80017c != null) {
                        interfaceC3048aMo12172C.mo12271u(-424069193);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM80017c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new a(listM80017c, interfaceC74590vM234673a, null);
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90423g0.m167427g(listM80017c, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function0 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68853p.m215205l(state, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m215204k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m215205l(InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215203j(interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m215206m(@NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2115240484);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2115240484, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliateTravelerCollectionDetailsLoading (AffiliatesTravelerCollectionDetails.kt:145)");
            }
            interfaceC3048aMo12172C.mo12271u(1850533970);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (m215207n(interfaceC53449i1)) {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "affilaite_travel_shop_sheet_loading_test_tag");
                EnumC54971t enumC54971t = EnumC54971t.f217476f;
                interfaceC3048aMo12172C.mo12271u(1850550137);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: sj1.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68853p.m215209p(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                AbstractC7990d.e eVar = new AbstractC7990d.e("", (Function0) objMo12199O2, null, enumC54971t, null, null, true, C68852o2.f275818a.m215187a(), 52, null);
                interfaceC3048aMo12172C.mo12271u(1850543424);
                boolean z14 = (i15 & 14) == 4;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: sj1.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68853p.m215210q(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87006f.m273044b(modifierM15206a, null, (Function0) objMo12199O3, eVar, false, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221184, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68853p.m215211r(onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final boolean m215207n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m215208o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m215209p(InterfaceC53449i1 interfaceC53449i1) {
        m215208o(interfaceC53449i1, !m215207n(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m215210q(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m215211r(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215206m(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m215212s(@NotNull final AffiliatesTravelerCollectionDetailsQuery.AffiliatesTravelerCollectionDetails data, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1653274071);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(860592975);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: sj1.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68853p.m215213t();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function0<Unit> function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1653274071, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionDetailsResponseHandler (AffiliatesTravelerCollectionDetails.kt:180)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment = data.getAffiliatesTravelerCollectionDetailsSuccessResponseFragment();
            interfaceC3048aMo12172C.mo12271u(860598356);
            if (affiliatesTravelerCollectionDetailsSuccessResponseFragment != null) {
                List<AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ImpressionAnalytic> listM79421d = affiliatesTravelerCollectionDetailsSuccessResponseFragment.m79421d();
                interfaceC3048aMo12172C.mo12271u(-1233226870);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesTravelerCollectionDetailsSuccessResponseFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(affiliatesTravelerCollectionDetailsSuccessResponseFragment, interfaceC74590vM234673a, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(listM79421d, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
                C68876u2.m215234c(affiliatesTravelerCollectionDetailsSuccessResponseFragment, function02, interfaceC3048aMo12172C, i16 & 112);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesTravelerCollectionDetailsFailureResponseFragment affiliatesTravelerCollectionDetailsFailureResponseFragment = data.getAffiliatesTravelerCollectionDetailsFailureResponseFragment();
            if (affiliatesTravelerCollectionDetailsFailureResponseFragment != null) {
                List<AffiliatesTravelerCollectionDetailsFailureResponseFragment.ImpressionAnalytic> listM80017c = affiliatesTravelerCollectionDetailsFailureResponseFragment.m80017c();
                interfaceC3048aMo12172C.mo12271u(-1233212985);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(affiliatesTravelerCollectionDetailsFailureResponseFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new c(affiliatesTravelerCollectionDetailsFailureResponseFragment, interfaceC74590vM234673a, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(listM80017c, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
                C36709a2.m109725s(affiliatesTravelerCollectionDetailsFailureResponseFragment.getErrorView().getAffiliatesTravelerErrorViewFragment(), false, function02, interfaceC3048aMo12172C, (i16 << 3) & 896, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function0 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68853p.m215214u(data, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m215213t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m215214u(AffiliatesTravelerCollectionDetailsQuery.AffiliatesTravelerCollectionDetails affiliatesTravelerCollectionDetails, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215212s(affiliatesTravelerCollectionDetails, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m215215v(@NotNull final AffiliatesTravelerCollectionDetailsSuccessResponseFragment successResponseFragment, final int i14, @NotNull final Function0<Unit> onCloseSheet, @NotNull final AffiliatesPagingButton nextButtonPagingButtonFragment, @NotNull final AffiliatesPagingButton previousButtonPagingFragment, final String str, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(successResponseFragment, "successResponseFragment");
        Intrinsics.checkNotNullParameter(onCloseSheet, "onCloseSheet");
        Intrinsics.checkNotNullParameter(nextButtonPagingButtonFragment, "nextButtonPagingButtonFragment");
        Intrinsics.checkNotNullParameter(previousButtonPagingFragment, "previousButtonPagingFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2043526686);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(successResponseFragment) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseSheet) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(nextButtonPagingButtonFragment) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(previousButtonPagingFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2043526686, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionItems (AffiliatesTravelerCollectionDetails.kt:278)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails = successResponseFragment.getCollectionDetails();
            AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails = successResponseFragment.getShopDetails();
            AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader = successResponseFragment.getCollectionHeader();
            AffiliatesCreatorFragment.CreatorImage creatorImage = shopDetails.getAffiliatesCreatorShopFragment().getCreator().getAffiliatesCreatorFragment().getCreatorImage();
            String shopName = shopDetails.getAffiliatesCreatorShopFragment().getShopName();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(companion2, 0.0f, 1, null), "affilaite_travel_shop_column_loading_test_tag");
            int i17 = i16;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(-1020671814);
            boolean z14 = (i17 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sj1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C68853p.m215216w(i14));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            PagerState pagerStateM8532k = C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 3);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2287l.m8566a(pagerStateM8532k, C3519q2.m15206a(companion2, "horizontal_pager"), null, null, 0, 0.0f, null, null, false, false, null, null, null, C76975c.m241308e(1483846602, true, new d(nextButtonPagingButtonFragment, interfaceC74590vM234673a, pagerStateM8532k, coroutineScope, i14, previousButtonPagingFragment, collectionDetails, shopName, creatorImage, onCloseSheet, successResponseFragment, str, collectionHeader, shopDetails), interfaceC3048aMo12172C, 54), interfaceC3048a2, 48, 3072, 8188);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68853p.m215217x(successResponseFragment, i14, onCloseSheet, nextButtonPagingButtonFragment, previousButtonPagingFragment, str, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m215217x(AffiliatesTravelerCollectionDetailsSuccessResponseFragment affiliatesTravelerCollectionDetailsSuccessResponseFragment, int i14, Function0 function0, AffiliatesPagingButton affiliatesPagingButton, AffiliatesPagingButton affiliatesPagingButton2, String str, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215215v(affiliatesTravelerCollectionDetailsSuccessResponseFragment, i14, function0, affiliatesPagingButton, affiliatesPagingButton2, str, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final int m215216w(int i14) {
        return i14;
    }
}
