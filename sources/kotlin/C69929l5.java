package kotlin;

import ac.AffiliateCarouselFragment;
import ac.AffiliateCreatorFragment;
import ac.AffiliateCreatorShopFragment;
import ac.AffiliatesCuratedTripCollectionItemFragment;
import ac.MediaItem;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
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
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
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
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import ca3.C7810a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.accompanist.flowlayout.FlowKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C36771f4;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C69929l5;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCuratedTripRequestInput;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.HttpUrl;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesInwardLinkAction;
import p307i2.C33519j;
import p307i2.C33529t;
import p378kc.AffiliatesIconText;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesPagingNextAction;
import p378kc.AffiliatesPagingPrevAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qr1.C62963h;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import xa3.C81911b;
import xv3.InterfaceC84103o0;

/* compiled from: MoreCuratedTripsView.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0017\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b \u0010\n\u001a\u001d\u0010#\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000eH\u0007¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b%\u0010\u001e\u001a!\u0010&\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b&\u0010'\u001a%\u0010*\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070)2\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lac/a;", "data", "", "N", "(Lac/a;Landroidx/compose/runtime/a;I)V", "H", "(Landroidx/compose/runtime/a;I)V", "", "title", "C", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "isFromCuratedTrips", "curatedTrips", "", "Lac/a$b;", "filteredCuratedTrips", "isFiltered", "E", "(ZLac/a;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "items", "w", "(ZILjava/util/List;Landroidx/compose/runtime/a;I)V", "Lac/z;", "item", "u", "(ZLac/z;Landroidx/compose/runtime/a;I)V", "A", "(Lac/z;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "L", "Lac/z$g;", C20314k.a.f69535g, "J", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "p", "s", "(ZLac/z;Landroidx/compose/runtime/a;II)V", "deeplink", "Lkotlin/Pair;", "P", "(Ljava/lang/String;)Lkotlin/Pair;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sv1.l5 */
/* loaded from: classes18.dex */
public final class C69929l5 {

    /* compiled from: MoreCuratedTripsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsViewKt$MoreCuratedTripsHorizontalCarauselView$1", m123675f = "MoreCuratedTripsView.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: sv1.l5$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f280009d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f280010e;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Boolean>> f280011f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Boolean>> f280012g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Integer>> f280013h;

        /* renamed from: i */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Integer>> f280014i;

        /* renamed from: j */
        public final /* synthetic */ AffiliateCarouselFragment f280015j;

        /* renamed from: k */
        public final /* synthetic */ boolean f280016k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC74590v f280017l;

        /* compiled from: MoreCuratedTripsView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: sv1.l5$a$a, reason: collision with other inner class name */
        public static final class C90138a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Integer>> f280018d;

            /* renamed from: e */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Integer>> f280019e;

            /* renamed from: f */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Boolean>> f280020f;

            /* renamed from: g */
            public final /* synthetic */ Ref.ObjectRef<InterfaceC53449i1<Boolean>> f280021g;

            /* renamed from: h */
            public final /* synthetic */ AffiliateCarouselFragment f280022h;

            /* renamed from: i */
            public final /* synthetic */ boolean f280023i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC74590v f280024j;

            public C90138a(Ref.ObjectRef<InterfaceC53449i1<Integer>> objectRef, Ref.ObjectRef<InterfaceC53449i1<Integer>> objectRef2, Ref.ObjectRef<InterfaceC53449i1<Boolean>> objectRef3, Ref.ObjectRef<InterfaceC53449i1<Boolean>> objectRef4, AffiliateCarouselFragment affiliateCarouselFragment, boolean z14, InterfaceC74590v interfaceC74590v) {
                this.f280018d = objectRef;
                this.f280019e = objectRef2;
                this.f280020f = objectRef3;
                this.f280021g = objectRef4;
                this.f280022h = affiliateCarouselFragment;
                this.f280023i = z14;
                this.f280024j = interfaceC74590v;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<Integer, Integer> pair, Continuation<? super Unit> continuation) {
                List<AffiliatesPagingNextAction.Analytic> listM120173a;
                List<AffiliatesPagingPrevAction.Analytic> listM117101a;
                int iIntValue = pair.m122967a().intValue();
                int iIntValue2 = pair.m122968b().intValue();
                if (iIntValue > this.f280018d.f160328d.getValue().intValue() || (iIntValue == this.f280018d.f160328d.getValue().intValue() && iIntValue2 > this.f280019e.f160328d.getValue().intValue())) {
                    if (!this.f280020f.f160328d.getValue().booleanValue()) {
                        this.f280020f.f160328d.setValue(Boxing.m123669a(true));
                        this.f280021g.f160328d.setValue(Boxing.m123669a(false));
                        System.out.println((Object) ("Scrolled Right to item " + iIntValue));
                        AffiliatesPagingNextAction affiliatesPagingNextAction = this.f280022h.getNextButton().getAffiliatesPagingButton().getAction().getAffiliatesPagingNextAction();
                        if (affiliatesPagingNextAction != null && (listM120173a = affiliatesPagingNextAction.m120173a()) != null) {
                            boolean z14 = this.f280023i;
                            InterfaceC74590v interfaceC74590v = this.f280024j;
                            for (AffiliatesPagingNextAction.Analytic analytic : listM120173a) {
                                if (z14) {
                                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = analytic.getAffiliatesInteractionAnalyticEvent();
                                    C75879b.m237719H(interfaceC74590v, null, affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null, 1, null);
                                } else {
                                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = analytic.getAffiliatesInteractionAnalyticEvent();
                                    C75879b.m237805h0(interfaceC74590v, null, affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null, 1, null);
                                }
                            }
                        }
                    }
                } else if ((iIntValue < this.f280018d.f160328d.getValue().intValue() || (iIntValue == this.f280018d.f160328d.getValue().intValue() && iIntValue2 < this.f280019e.f160328d.getValue().intValue())) && !this.f280021g.f160328d.getValue().booleanValue()) {
                    this.f280021g.f160328d.setValue(Boxing.m123669a(true));
                    this.f280020f.f160328d.setValue(Boxing.m123669a(false));
                    System.out.println((Object) ("Scrolled Left to item " + iIntValue));
                    AffiliatesPagingPrevAction affiliatesPagingPrevAction = this.f280022h.getPreviousButton().getAffiliatesPagingButton().getAction().getAffiliatesPagingPrevAction();
                    if (affiliatesPagingPrevAction != null && (listM117101a = affiliatesPagingPrevAction.m117101a()) != null) {
                        boolean z15 = this.f280023i;
                        InterfaceC74590v interfaceC74590v2 = this.f280024j;
                        for (AffiliatesPagingPrevAction.Analytic analytic2 : listM117101a) {
                            if (z15) {
                                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent3 = analytic2.getAffiliatesInteractionAnalyticEvent();
                                C75879b.m237719H(interfaceC74590v2, null, affiliatesInteractionAnalyticEvent3 != null ? affiliatesInteractionAnalyticEvent3.getPayload() : null, 1, null);
                            } else {
                                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent4 = analytic2.getAffiliatesInteractionAnalyticEvent();
                                C75879b.m237805h0(interfaceC74590v2, null, affiliatesInteractionAnalyticEvent4 != null ? affiliatesInteractionAnalyticEvent4.getPayload() : null, 1, null);
                            }
                        }
                    }
                }
                this.f280018d.f160328d.setValue(Boxing.m123672d(iIntValue));
                this.f280019e.f160328d.setValue(Boxing.m123672d(iIntValue2));
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LazyListState lazyListState, Ref.ObjectRef<InterfaceC53449i1<Boolean>> objectRef, Ref.ObjectRef<InterfaceC53449i1<Boolean>> objectRef2, Ref.ObjectRef<InterfaceC53449i1<Integer>> objectRef3, Ref.ObjectRef<InterfaceC53449i1<Integer>> objectRef4, AffiliateCarouselFragment affiliateCarouselFragment, boolean z14, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f280010e = lazyListState;
            this.f280011f = objectRef;
            this.f280012g = objectRef2;
            this.f280013h = objectRef3;
            this.f280014i = objectRef4;
            this.f280015j = affiliateCarouselFragment;
            this.f280016k = z14;
            this.f280017l = interfaceC74590v;
        }

        /* renamed from: n */
        public static final Pair m218280n(LazyListState lazyListState) {
            return TuplesKt.m122991a(Integer.valueOf(lazyListState.m7712n()), Integer.valueOf(lazyListState.m7713o()));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f280010e, this.f280011f, this.f280012g, this.f280013h, this.f280014i, this.f280015j, this.f280016k, this.f280017l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f280009d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f280010e.isScrollInProgress()) {
                    final LazyListState lazyListState = this.f280010e;
                    InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: sv1.k5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69929l5.a.m218280n(lazyListState);
                        }
                    });
                    C90138a c90138a = new C90138a(this.f280013h, this.f280014i, this.f280011f, this.f280012g, this.f280015j, this.f280016k, this.f280017l);
                    this.f280009d = 1;
                    if (interfaceC5604iM167632s.collect(c90138a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    this.f280011f.f160328d.setValue(Boxing.m123669a(false));
                    this.f280012g.f160328d.setValue(Boxing.m123669a(false));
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MoreCuratedTripsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sv1.l5$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f280025d;

        /* renamed from: e */
        public final /* synthetic */ List<AffiliateCarouselFragment.Item> f280026e;

        public b(boolean z14, List<AffiliateCarouselFragment.Item> list) {
            this.f280025d = z14;
            this.f280026e = list;
        }

        /* renamed from: a */
        public final void m218282a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-157522160, i15, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsHorizontalCarauselView.<anonymous>.<anonymous>.<anonymous> (MoreCuratedTripsView.kt:203)");
            }
            C69929l5.m218275w(this.f280025d, i14, this.f280026e, interfaceC3048a, i15 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m218282a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MoreCuratedTripsView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sv1.l5$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AffiliatesCuratedTripCollectionItemFragment.Tag> f280027d;

        public c(List<AffiliatesCuratedTripCollectionItemFragment.Tag> list) {
            this.f280027d = list;
        }

        /* renamed from: a */
        public final void m218283a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(498993149, i14, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsTagsView.<anonymous> (MoreCuratedTripsView.kt:382)");
            }
            Iterator<T> it = this.f280027d.iterator();
            while (it.hasNext()) {
                C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316545f, EnumC77608b.f316457k), null, ((AffiliatesCuratedTripCollectionItemFragment.Tag) it.next()).getAffiliatesBadgeFragment().getBadge().getEgdsStandardBadge().getText(), null, null, interfaceC3048a, AbstractC77610d.Standard.f316509e, 26);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m218283a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m218237A(@NotNull final AffiliatesCuratedTripCollectionItemFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1513157945);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1513157945, i15, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsDescription (MoreCuratedTripsView.kt:341)");
            }
            C18465v0.m46468a(item.m2008c().get(0).getAffiliatesSpannableTextFragment().m1759a().get(0).getText(), new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C2043r1.m7572g(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "tag_more_trips_card_description"), 0.9f), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.d5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218238B(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m218238B(AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218237A(affiliatesCuratedTripCollectionItemFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m218239C(@NotNull final String title, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(294240751);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(title) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(294240751, i15, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsHeadingView (MoreCuratedTripsView.kt:101)");
            }
            C18465v0.m46468a(title, new AbstractC52073a.e(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "more_trips_heading"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.e.f208129f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.z4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218240D(title, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m218240D(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218239C(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, n0.i1] */
    /* JADX WARN: Type inference failed for: r6v17, types: [T, n0.i1] */
    /* JADX WARN: Type inference failed for: r6v21, types: [T, n0.i1] */
    /* JADX WARN: Type inference failed for: r6v26, types: [T, n0.i1] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m218241E(boolean r33, @org.jetbrains.annotations.NotNull final ac.AffiliateCarouselFragment r34, java.util.List<ac.AffiliateCarouselFragment.Item> r35, boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C69929l5.m218241E(boolean, ac.a, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m218242F(boolean z14, AffiliateCarouselFragment affiliateCarouselFragment, List list, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218241E(z14, affiliateCarouselFragment, list, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m218243G(List list, boolean z14, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        InterfaceC2252x.m8446e(LazyRow, list.size(), null, null, C76975c.m241306c(-157522160, true, new b(z14, list)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m218244H(InterfaceC3048a interfaceC3048a, final int i14) {
        long jM47016Kl;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-546413469);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-546413469, i14, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsSeparatorView (MoreCuratedTripsView.kt:86)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "more_trips_separator_view"), 0.0f, 1, null);
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1048764);
                jM47016Kl = C18516a.f60310a.m48023x4(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1050482);
                jM47016Kl = C18516a.f60310a.m47016Kl(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C2049t1.m7612a(C1882e.m6778d(modifierM7573h, jM47016Kl, null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.a5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218245I(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m218245I(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218244H(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m218246J(@NotNull final List<AffiliatesCuratedTripCollectionItemFragment.Tag> tags, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tags, "tags");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(377269559);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tags) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(377269559, i15, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsTagsView (MoreCuratedTripsView.kt:374)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "more_trips_card_flow_row");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            FlowKt.m49506c(C1998d1.m7348k(modifierM15206a, c18518c.m48120B5(interfaceC3048aMo12172C, i16)), null, null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), null, c18518c.m48112A5(interfaceC3048aMo12172C, i16), null, C76975c.m241308e(498993149, true, new c(tags), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 86);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.y4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218247K(tags, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m218247K(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218246J(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m218248L(@NotNull final String text, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1115298496);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1115298496, i15, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsTitle (MoreCuratedTripsView.kt:358)");
            }
            C18465v0.m46468a(text, new AbstractC52073a.d(EnumC52076d.f208150g, EnumC52075c.f208141l, 0, null, 12, null), C2043r1.m7572g(C3519q2.m15206a(Modifier.INSTANCE, "more_trips_card_title"), 0.9f), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (i15 & 14) | 28032 | (AbstractC52073a.d.f208128f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.e5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218249M(text, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m218249M(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218248L(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m218250N(@NotNull AffiliateCarouselFragment data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AffiliateCarouselFragment affiliateCarouselFragment;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-742652985);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            affiliateCarouselFragment = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-742652985, i15, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsView (MoreCuratedTripsView.kt:74)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_more_trips_column");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            m218244H(interfaceC3048aMo12172C, 0);
            m218239C(data.getTitle(), interfaceC3048aMo12172C, 0);
            affiliateCarouselFragment = data;
            m218241E(true, affiliateCarouselFragment, null, false, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6, 12);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.w4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218251O(affiliateCarouselFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m218251O(AffiliateCarouselFragment affiliateCarouselFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218250N(affiliateCarouselFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: P */
    public static final Pair<String, String> m218252P(@NotNull String deeplink) {
        List<String> listM123527n;
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(deeplink);
        if (httpUrl == null || (listM123527n = httpUrl.pathSegments()) == null) {
            listM123527n = C41063f.m123527n();
        }
        String str = null;
        String str2 = (listM123527n.size() <= 1 || !Intrinsics.m123810e(listM123527n.get(0), "shop")) ? null : listM123527n.get(1);
        if (listM123527n.size() > 3 && Intrinsics.m123810e(listM123527n.get(2), "curatedtrip")) {
            str = listM123527n.get(3);
        }
        return new Pair<>(str2, str);
    }

    /* renamed from: p */
    public static final void m218268p(@NotNull final AffiliatesCuratedTripCollectionItemFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        String str;
        int i16;
        int i17;
        AffiliateCreatorShopFragment affiliateCreatorShopFragment;
        AffiliateCreatorShopFragment.Creator creator;
        AffiliateCreatorFragment affiliateCreatorFragment;
        AffiliateCreatorFragment.PartnerEngagementText partnerEngagementText;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliateCreatorShopFragment affiliateCreatorShopFragment2;
        AffiliateCreatorShopFragment affiliateCreatorShopFragment3;
        AffiliateCreatorShopFragment.Creator creator2;
        AffiliateCreatorFragment affiliateCreatorFragment2;
        AffiliateCreatorFragment.CreatorImage creatorImage;
        Image image;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(166976089);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(166976089, i15, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroAvatar (MoreCuratedTripsView.kt:394)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), "more_trips_avatar_row");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AffiliatesCuratedTripCollectionItemFragment.ShopDetails shopDetails = item.getShopDetails();
            String strM120543g = (shopDetails == null || (affiliateCreatorShopFragment3 = shopDetails.getAffiliateCreatorShopFragment()) == null || (creator2 = affiliateCreatorShopFragment3.getCreator()) == null || (affiliateCreatorFragment2 = creator2.getAffiliateCreatorFragment()) == null || (creatorImage = affiliateCreatorFragment2.getCreatorImage()) == null || (image = creatorImage.getImage()) == null) ? null : image.m120543g();
            interfaceC3048aMo12172C.mo12271u(1164199051);
            if (strM120543g == null) {
                i17 = i18;
                companion = companion2;
                str = null;
                i16 = 0;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null);
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48383j(interfaceC3048aMo12172C, i18), c18518c.m48383j(interfaceC3048aMo12172C, i18), null);
                EnumC62199a enumC62199a = EnumC62199a.f247576m;
                EnumC62201c enumC62201c = EnumC62201c.f247587e;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "more_trips_avatar");
                interfaceC3048aMo12172C.mo12271u(-916198590);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sv1.v4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69929l5.m218269q((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                companion = companion2;
                str = null;
                i16 = 0;
                i17 = i18;
                C18399a0.m45666b(remote, C3080h.m12843a(BorderKt.m6643e(C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O), C1962k.m7183a(c18518c.m48367h(interfaceC3048aMo12172C, i18), C18516a.f60310a.m48071z0(interfaceC3048aMo12172C, C18516a.f60311b)), C2329e.m8720d(c18518c.m48375i(interfaceC3048aMo12172C, i18))), C2329e.m8723g()), null, sizeValue, enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597440, 0, 8100);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion5 = companion;
            Modifier modifierM7352o = C1998d1.m7352o(companion5, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, i16);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            AffiliatesCuratedTripCollectionItemFragment.ShopDetails shopDetails2 = item.getShopDetails();
            String shopName = (shopDetails2 == null || (affiliateCreatorShopFragment2 = shopDetails2.getAffiliateCreatorShopFragment()) == null) ? str : affiliateCreatorShopFragment2.getShopName();
            interfaceC3048aMo12172C.mo12271u(-916181002);
            if (shopName != null) {
                C18465v0.m46468a(shopName, new AbstractC52073a.a(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(companion5, "more_trips_avatar_name"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 3) | 384, 56);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesCuratedTripCollectionItemFragment.ShopDetails shopDetails3 = item.getShopDetails();
            String text = (shopDetails3 == null || (affiliateCreatorShopFragment = shopDetails3.getAffiliateCreatorShopFragment()) == null || (creator = affiliateCreatorShopFragment.getCreator()) == null || (affiliateCreatorFragment = creator.getAffiliateCreatorFragment()) == null || (partnerEngagementText = affiliateCreatorFragment.getPartnerEngagementText()) == null || (affiliatesSpannableText = partnerEngagementText.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = listM119443b.get(i16)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? str : affiliatesText.getText();
            interfaceC3048aMo12172C.mo12271u(-916162055);
            if (text != null) {
                C18465v0.m46468a(text, new AbstractC52073a.a(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C1998d1.m7352o(C3519q2.m15206a(companion5, "more_trips_avatar_title"), 0.0f, c18518c.m48469t5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 56);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.b5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218270r(item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m218269q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m218270r(AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218268p(affiliatesCuratedTripCollectionItemFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m218271s(boolean z14, @NotNull final AffiliatesCuratedTripCollectionItemFragment item, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z15;
        int i16;
        final boolean z16;
        float fM48112A5;
        float fM48144E5;
        int i17;
        AffiliatesIconText affiliatesIconText;
        AffiliatesIconText.Text text;
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        AffiliatesIconText affiliatesIconText2;
        AffiliatesIconText.Graphic graphic;
        Icon icon;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(419325601);
        int i18 = i15 & 1;
        if (i18 != 0) {
            i16 = i14 | 6;
            z15 = z14;
        } else if ((i14 & 6) == 0) {
            z15 = z14;
            i16 = (interfaceC3048aMo12172C.mo12274v(z15) ? 4 : 2) | i14;
        } else {
            z15 = z14;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z16 = z15;
        } else {
            z16 = i18 != 0 ? true : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(419325601, i16, -1, "com.eg.shareduicomponents.curatedtrips.CuratedTripsHeroLocation (MoreCuratedTripsView.kt:458)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "more_trips_location");
            if (z16) {
                interfaceC3048aMo12172C.mo12271u(1817854470);
                fM48112A5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1817855302);
                fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48112A5;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048aMo12172C, i19);
            if (z16) {
                interfaceC3048aMo12172C.mo12271u(1817858982);
                fM48144E5 = c18518c.m48120B5(interfaceC3048aMo12172C, i19);
            } else {
                interfaceC3048aMo12172C.mo12271u(1817859814);
                fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i19);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, f14, fM48120B5, fM48144E5, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C2038p1 c2038p1 = C2038p1.f10238a;
            AffiliatesCuratedTripCollectionItemFragment.Location location = item.getLocation();
            String text2 = null;
            String token = (location == null || (affiliatesIconText2 = location.getAffiliatesIconText()) == null || (graphic = affiliatesIconText2.getGraphic()) == null || (icon = graphic.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(1517316043);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1517317831);
            if (numM195972m != null) {
                i17 = i19;
                C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237975f, C3519q2.m15206a(companion, "more_trips_location_icon"), null, Integer.valueOf(EnumC52075c.f208141l.getColor()), interfaceC3048aMo12172C, 432, 8);
            } else {
                i17 = i19;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesCuratedTripCollectionItemFragment.Location location2 = item.getLocation();
            if (location2 != null && (affiliatesIconText = location2.getAffiliatesIconText()) != null && (text = affiliatesIconText.getText()) != null && (egdsStylizedTextFragment = text.getEgdsStylizedTextFragment()) != null) {
                text2 = egdsStylizedTextFragment.getText();
            }
            String str = text2;
            interfaceC3048aMo12172C.mo12271u(1517329526);
            if (str != null) {
                C18465v0.m46468a(str, z16 ? new AbstractC52073a.a(EnumC52076d.f208148e, EnumC52075c.f208141l, C33519j.INSTANCE.m99525a(), null, 8, null) : new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, C33519j.INSTANCE.m99525a(), null, 8, null), C1998d1.m7352o(C3519q2.m15206a(companion, "more_trips_location_name"), c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 0.0f, 14, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.c5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218272t(z16, item, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m218272t(boolean z14, AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218271s(z14, affiliatesCuratedTripCollectionItemFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m218273u(final boolean z14, @NotNull final AffiliatesCuratedTripCollectionItemFragment item, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1978929957);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(item) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1978929957, i16, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsCardBottomView (MoreCuratedTripsView.kt:306)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-121261997);
            for (int i17 = 0; i17 < 3; i17++) {
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C69867d.f279831a.m218003a())), C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "tag_more_trips_card_bottom_scrim"), null, interfaceC3048aMo12172C, AbstractC6422c.a.f33425b | 48, 4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "tag_more_trips_card_bottom_column");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(c2024l.mo7508d(modifierM15206a, companion2.m12799b()), 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m218248L(item.m2009d().get(0).getAffiliatesSpannableTextFragment().m1759a().get(0).getText(), interfaceC3048aMo12172C, 0);
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(285399461);
                m218268p(item, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(285465088);
                m218237A(item, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            m218271s(z14, item, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.x4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218274v(z14, item, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m218274v(boolean z14, AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m218273u(z14, affiliatesCuratedTripCollectionItemFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m218275w(final boolean z14, final int i14, @NotNull final List<AffiliateCarouselFragment.Item> items, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        final AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment;
        final InterfaceC53449i1 interfaceC53449i1;
        int i17;
        final InterfaceC53449i1 interfaceC53449i12;
        final InterfaceC53449i1 interfaceC53449i13;
        List<AffiliatesCuratedTripCollectionItemFragment.Tag> list;
        InterfaceC53449i1 interfaceC53449i14;
        int i18;
        int i19;
        Modifier.Companion companion;
        InterfaceC3048a interfaceC3048a2;
        String str;
        AffiliatesCuratedTripCollectionItemFragment.Hero hero;
        MediaItem mediaItem;
        Image image;
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-176789587);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(items) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-176789587, i16, -1, "com.eg.shareduicomponents.curatedtrips.MoreCuratedTripsCardView (MoreCuratedTripsView.kt:218)");
            }
            AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment2 = items.get(i14).getAffiliatesCuratedTripCollectionItemFragment();
            interfaceC3048aMo12172C.mo12271u(1660760226);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1660762498);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1660764762);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i17 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7574i(C2043r1.m7557A(C3519q2.m15206a(companion3, "more_trips_card_view"), C42759h.m134762p(z14 ? 257 : 311)), C42759h.m134762p(z14 ? 340 : 412)), C2329e.m8720d(C42759h.m134762p(16)));
            interfaceC3048aMo12172C.mo12271u(1660776332);
            int i24 = i16 & 14;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesCuratedTripCollectionItemFragment2) | (i24 == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion2.m12453a()) {
                affiliatesCuratedTripCollectionItemFragment = affiliatesCuratedTripCollectionItemFragment2;
                interfaceC53449i1 = interfaceC53449i16;
                i17 = i24;
                interfaceC53449i12 = interfaceC53449i15;
                interfaceC53449i13 = interfaceC53449i17;
                Function0 function0 = new Function0() { // from class: sv1.h5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69929l5.m218276x(affiliatesCuratedTripCollectionItemFragment, z14, interfaceC53449i12, interfaceC53449i1, interfaceC53449i13, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O4 = function0;
            } else {
                interfaceC53449i12 = interfaceC53449i15;
                interfaceC53449i1 = interfaceC53449i16;
                interfaceC53449i13 = interfaceC53449i17;
                i17 = i24;
                affiliatesCuratedTripCollectionItemFragment = affiliatesCuratedTripCollectionItemFragment2;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM12843a, false, null, null, (Function0) objMo12199O4, 7, null);
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion4.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            InterfaceC53449i1 interfaceC53449i18 = interfaceC53449i12;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-1963632363);
            String strM120543g = (affiliatesCuratedTripCollectionItemFragment == null || (hero = affiliatesCuratedTripCollectionItemFragment.getHero()) == null || (mediaItem = hero.getMediaItem()) == null || (image = mediaItem.getImage()) == null) ? null : image.m120543g();
            interfaceC3048aMo12172C.mo12271u(-1963630730);
            if (strM120543g == null) {
                interfaceC53449i14 = interfaceC53449i1;
                i18 = i17;
                companion = companion3;
                list = null;
                i19 = 1;
            } else {
                list = null;
                interfaceC53449i14 = interfaceC53449i1;
                i18 = i17;
                i19 = 1;
                companion = companion3;
                C18399a0.m45666b(new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7573h(companion3, 0.0f, 1, null), "more_trips_card_image_view"), null, new AbstractC62205g.SizeValue(C42759h.m134762p(z14 ? 340 : 412), C42759h.m134762p(z14 ? 257 : 311), null), EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1597488, 0, 8100);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, i19, list), "more_trips_card_column_view");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7424e(), companion4.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<AffiliatesCuratedTripCollectionItemFragment.Tag> listM2013h = affiliatesCuratedTripCollectionItemFragment != null ? affiliatesCuratedTripCollectionItemFragment.m2013h() : list;
            interfaceC3048aMo12172C.mo12271u(119359226);
            if (listM2013h != null) {
                m218246J(listM2013h, interfaceC3048aMo12172C, 0);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(119361119);
            if (affiliatesCuratedTripCollectionItemFragment != null) {
                m218273u(z14, affiliatesCuratedTripCollectionItemFragment, interfaceC3048aMo12172C, i18);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (!((Boolean) interfaceC53449i13.getValue()).booleanValue() || (str = (String) interfaceC53449i18.getValue()) == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String str2 = (String) interfaceC53449i14.getValue();
                interfaceC3048aMo12172C.mo12271u(1660845961);
                if (str2 == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    AffiliatesClientContextInput affiliatesClientContextInputM110173d = C36771f4.f141304a.m110173d();
                    AffiliatesCuratedTripRequestInput affiliatesCuratedTripRequestInput = new AffiliatesCuratedTripRequestInput(str, str2);
                    interfaceC3048aMo12172C.mo12271u(119381509);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O5 == companion2.m12453a()) {
                        objMo12199O5 = new Function0() { // from class: sv1.i5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C69929l5.m218277y(interfaceC53449i13);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C69943n5.m218298b(null, affiliatesClientContextInputM110173d, affiliatesCuratedTripRequestInput, null, null, null, false, null, null, null, (Function0) objMo12199O5, interfaceC3048a2, 0, 6, 1017);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sv1.j5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69929l5.m218278z(z14, i14, items, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m218276x(AffiliatesCuratedTripCollectionItemFragment affiliatesCuratedTripCollectionItemFragment, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC74590v interfaceC74590v) {
        AffiliatesCuratedTripCollectionItemFragment.CardLinkAction cardLinkAction;
        AffiliatesInwardLinkAction affiliatesInwardLinkAction;
        if (affiliatesCuratedTripCollectionItemFragment != null && (cardLinkAction = affiliatesCuratedTripCollectionItemFragment.getCardLinkAction()) != null && (affiliatesInwardLinkAction = cardLinkAction.getAffiliatesInwardLinkAction()) != null) {
            if (z14) {
                Iterator<T> it = affiliatesInwardLinkAction.m79414a().iterator();
                while (it.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesInwardLinkAction.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                    C75879b.m237725J(interfaceC74590v, null, affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null, 1, null);
                }
            } else {
                Iterator<T> it4 = affiliatesInwardLinkAction.m79414a().iterator();
                while (it4.hasNext()) {
                    AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesInwardLinkAction.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
                    C75879b.m237702B0(interfaceC74590v, null, affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null, 1, null);
                }
            }
            interfaceC53449i1.setValue(m218252P(affiliatesInwardLinkAction.getUrl()).m122970e());
            interfaceC53449i12.setValue(m218252P(affiliatesInwardLinkAction.getUrl()).m122971f());
            interfaceC53449i13.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m218277y(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m218278z(boolean z14, int i14, List list, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m218275w(z14, i14, list, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
