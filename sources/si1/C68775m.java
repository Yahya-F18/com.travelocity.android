package si1;

import ad3.EGDSRadioButtonAttributes;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20464f0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivitySelectedValueInput;
import md0.ContextInput;
import md0.jc3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43192u;
import p401l7.CombinedLoadStates;
import p427m7.C46343a;
import p658v0.C76975c;
import p707wk.ActivitySelectionClickActionFragment;
import pq1.C60875j;
import ri1.LXReviewsHeaderData;
import ri1.ReviewItem;
import ri1.ReviewRating;
import ri1.ReviewSortTabItem;
import ri1.ReviewSortTabs;
import s72.C68042r;
import si1.C68775m;
import ti1.C72592b;
import tz2.InterfaceC74590v;
import ui1.C75711i;
import uz2.AbstractC76863d;
import vi1.C77826a;
import vi1.C77827b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zc3.AbstractC87105b;

/* compiled from: LXReviewComponentView.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a?\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aI\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u001f\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t0\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&\u001aK\u0010(\u001a\u00020\t2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010*\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0004\b*\u0010+\u001a=\u0010,\u001a\u00020\t2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014H\u0007¢\u0006\u0004\b/\u00100¨\u00061²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lvi1/b;", "lxReviewsViewModelFactory", "", "activityID", "Lmd0/jc3;", "shoppingPath", "Lmd0/u40;", "context", "Lkotlin/Function0;", "", "onDialogClose", "n", "(Lvi1/b;Ljava/lang/String;Lmd0/jc3;Lmd0/u40;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lvi1/a;", "viewModel", "Ln0/d3;", "Luz2/d;", "Lri1/a;", "summaryData", "Lm7/a;", "Lri1/e;", "reviewItems", Defaults.ABLY_VERSION_PARAM, "(Lvi1/a;Ln0/d3;Lm7/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "Lri1/g;", "sortTabs", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Lkotlin/Function1;", "onOptionClick", "A", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/f2;", "modalBottomSheetState", "K", "(Lxv3/o0;Landroidx/compose/material/f2;)V", "bottomSheetState", "p", "(Ln0/d3;Lm7/a;ILandroidx/compose/material/f2;Lxv3/o0;Landroidx/compose/runtime/a;I)V", "l", "(Lm7/a;Landroidx/compose/runtime/a;I)V", "C", "(Ln0/d3;ILandroidx/compose/material/f2;Lxv3/o0;Landroidx/compose/runtime/a;I)V", Navigation.NAV_CUSTOMER_RECOMMENDATION, "t", "(Lri1/e;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: si1.m */
/* loaded from: classes18.dex */
public final class C68775m {

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.LXReviewComponentViewKt$LXReviewComponentView$1$1", m123675f = "LXReviewComponentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: si1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275628d;

        /* renamed from: e */
        public final /* synthetic */ C77826a f275629e;

        /* renamed from: f */
        public final /* synthetic */ String f275630f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f275631g;

        /* renamed from: h */
        public final /* synthetic */ jc3 f275632h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C77826a c77826a, String str, ContextInput contextInput, jc3 jc3Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f275629e = c77826a;
            this.f275630f = str;
            this.f275631g = contextInput;
            this.f275632h = jc3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f275629e, this.f275630f, this.f275631g, this.f275632h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f275628d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f275629e.m244721z3(this.f275630f, this.f275631g, this.f275632h);
            this.f275629e.m244717v3();
            this.f275629e.m244718w3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: si1.m$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LXReviewsHeaderData>> f275633d;

        /* renamed from: e */
        public final /* synthetic */ int f275634e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f275635f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f275636g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<LXReviewsHeaderData>> interfaceC53426d3, int i14, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0) {
            this.f275633d = interfaceC53426d3;
            this.f275634e = i14;
            this.f275635f = c2738f2;
            this.f275636g = interfaceC84103o0;
        }

        /* renamed from: a */
        public final void m214963a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(839521929, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewDialogContent.<anonymous>.<anonymous>.<anonymous> (LXReviewComponentView.kt:209)");
            }
            C68775m.m214928C(this.f275633d, this.f275634e, this.f275635f, this.f275636g, interfaceC3048a, C2738f2.f14586e << 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m214963a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: si1.m$c */
    public static final class c implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C46343a<ReviewItem> f275637d;

        public c(C46343a<ReviewItem> c46343a) {
            this.f275637d = c46343a;
        }

        /* renamed from: a */
        public final void m214964a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(314916005, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewDialogContent.<anonymous>.<anonymous>.<anonymous> (LXReviewComponentView.kt:222)");
            }
            ReviewItem reviewItemM145985f = this.f275637d.m145985f(i14);
            if (reviewItemM145985f != null) {
                C68775m.m214956t(reviewItemM145985f, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m214964a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: si1.m$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C46343a<ReviewItem> f275638d;

        public d(C46343a<ReviewItem> c46343a) {
            this.f275638d = c46343a;
        }

        /* renamed from: a */
        public final void m214965a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1890680933, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewDialogContent.<anonymous>.<anonymous>.<anonymous> (LXReviewComponentView.kt:241)");
            }
            C68775m.m214948l(this.f275638d, interfaceC3048a, C46343a.f185816h);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m214965a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: si1.m$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewSortTabs f275639d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f275640e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f275641f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f275642g;

        /* renamed from: h */
        public final /* synthetic */ C77826a f275643h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Integer> f275644i;

        public e(ReviewSortTabs reviewSortTabs, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, C77826a c77826a, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f275639d = reviewSortTabs;
            this.f275640e = interfaceC84103o0;
            this.f275641f = c2738f2;
            this.f275642g = interfaceC74590v;
            this.f275643h = c77826a;
            this.f275644i = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m214967h(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, List list, InterfaceC74590v interfaceC74590v, C77826a c77826a, InterfaceC53449i1 interfaceC53449i1, int i14) {
            ActivitySelectionClickActionFragment.ClientSideAnalytics clientSideAnalytics;
            ActivitySelectionClickActionFragment.SelectionList selectionList;
            ActivitySelectionClickActionFragment.SelectionList selectionList2;
            C68775m.m214960x(interfaceC53449i1, i14);
            C68775m.m214936K(interfaceC84103o0, c2738f2);
            ActivitySelectionClickActionFragment clickAction = ((ReviewSortTabItem) list.get(C68775m.m214959w(interfaceC53449i1))).getClickAction();
            ClientSideAnalytics clientSideAnalytics2 = null;
            List<ActivitySelectionClickActionFragment.SelectionList> listM252183c = clickAction != null ? clickAction.m252183c() : null;
            String id4 = (listM252183c == null || (selectionList2 = (ActivitySelectionClickActionFragment.SelectionList) CollectionsKt.firstOrNull(listM252183c)) == null) ? null : selectionList2.getId();
            if (id4 == null) {
                id4 = "";
            }
            String value = (listM252183c == null || (selectionList = (ActivitySelectionClickActionFragment.SelectionList) CollectionsKt.firstOrNull(listM252183c)) == null) ? null : selectionList.getValue();
            ActivitySelectedValueInput activitySelectedValueInput = new ActivitySelectedValueInput(id4, value != null ? value : "");
            if (clickAction != null && (clientSideAnalytics = clickAction.getClientSideAnalytics()) != null) {
                clientSideAnalytics2 = clientSideAnalytics.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
            c77826a.m244712D3(activitySelectedValueInput);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m214968g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1447167647, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewSortingBottomSheet.<anonymous> (LXReviewComponentView.kt:115)");
            }
            ReviewSortTabs reviewSortTabs = this.f275639d;
            final List<ReviewSortTabItem> listM204829b = reviewSortTabs != null ? reviewSortTabs.m204829b() : null;
            if (listM204829b != null) {
                final InterfaceC84103o0 interfaceC84103o0 = this.f275640e;
                final C2738f2 c2738f2 = this.f275641f;
                final InterfaceC74590v interfaceC74590v = this.f275642g;
                final C77826a c77826a = this.f275643h;
                final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f275644i;
                int iM214959w = C68775m.m214959w(interfaceC53449i1);
                interfaceC3048a.mo12271u(1427741613);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c2738f2) | interfaceC3048a.mo12203Q(listM204829b) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(c77826a);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: si1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68775m.e.m214967h(interfaceC84103o0, c2738f2, listM204829b, interfaceC74590v, c77826a, interfaceC53449i1, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C68775m.m214926A(listM204829b, iM214959w, (Function1) objMo12199O, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m214968g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: si1.m$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LXReviewsHeaderData>> f275645d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f275646e;

        /* renamed from: f */
        public final /* synthetic */ C46343a<ReviewItem> f275647f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f275648g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f275649h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Integer> f275650i;

        /* compiled from: LXReviewComponentView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: si1.m$f$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LXReviewsHeaderData>> f275651d;

            /* renamed from: e */
            public final /* synthetic */ C46343a<ReviewItem> f275652e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f275653f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f275654g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53449i1<Integer> f275655h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC53426d3<? extends AbstractC76863d<LXReviewsHeaderData>> interfaceC53426d3, C46343a<ReviewItem> c46343a, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Integer> interfaceC53449i1) {
                this.f275651d = interfaceC53426d3;
                this.f275652e = c46343a;
                this.f275653f = c2738f2;
                this.f275654g = interfaceC84103o0;
                this.f275655h = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m214970a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(513720686, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewSortingBottomSheet.<anonymous>.<anonymous> (LXReviewComponentView.kt:147)");
                }
                C68775m.m214952p(this.f275651d, this.f275652e, C68775m.m214959w(this.f275655h), this.f275653f, this.f275654g, interfaceC3048a, (C46343a.f185816h << 3) | (C2738f2.f14586e << 9));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m214970a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC53426d3<? extends AbstractC76863d<LXReviewsHeaderData>> interfaceC53426d3, Function0<Unit> function0, C46343a<ReviewItem> c46343a, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f275645d = interfaceC53426d3;
            this.f275646e = function0;
            this.f275647f = c46343a;
            this.f275648g = c2738f2;
            this.f275649h = interfaceC84103o0;
            this.f275650i = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m214969a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1202036062, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewSortingBottomSheet.<anonymous> (LXReviewComponentView.kt:143)");
            }
            LXReviewsHeaderData lXReviewsHeaderDataMo240752a = this.f275645d.getValue().mo240752a();
            C20464f0.m59693i(new FullScreenDialogData(lXReviewsHeaderDataMo240752a != null ? lXReviewsHeaderDataMo240752a.getHeading() : null, null, null, null, null, this.f275646e, C76975c.m241308e(513720686, true, new a(this.f275645d, this.f275647f, this.f275648g, this.f275649h, this.f275650i), interfaceC3048a, 54), 0, null, 414, null), interfaceC3048a, FullScreenDialogData.f70451j);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m214969a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXReviewComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.LXReviewComponentViewKt$toggleBottomSheetState$1", m123675f = "LXReviewComponentView.kt", m123676l = {188, 190}, m123677m = "invokeSuspend")
    /* renamed from: si1.m$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275656d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f275657e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2738f2 c2738f2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f275657e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f275657e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.m10810j(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.m10814n(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f275656d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L3c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.material.f2 r5 = r4.f275657e
                boolean r5 = r5.m10812l()
                if (r5 == 0) goto L31
                androidx.compose.material.f2 r5 = r4.f275657e
                r4.f275656d = r3
                java.lang.Object r4 = r5.m10810j(r4)
                if (r4 != r0) goto L3c
                goto L3b
            L31:
                androidx.compose.material.f2 r5 = r4.f275657e
                r4.f275656d = r2
                java.lang.Object r4 = r5.m10814n(r4)
                if (r4 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: si1.C68775m.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m214926A(final List<ReviewSortTabItem> list, final int i14, final Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(625426754);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(625426754, i16, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.SortOptions (LXReviewComponentView.kt:166)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            List<ReviewSortTabItem> list2 = list;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new EGDSRadioButtonAttributes(((ReviewSortTabItem) it.next()).getLabel(), (String) null, (String) null, false, 14, (DefaultConstructorMarker) null));
            }
            C18443m0.m46089c(arrayList, i14, function1, null, null, interfaceC3048aMo12172C, i16 & 1008, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: si1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68775m.m214927B(list, i14, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m214927B(List list, int i14, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214926A(list, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* renamed from: C */
    public static final void m214928C(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<LXReviewsHeaderData>> summaryData, final int i14, @NotNull final C2738f2 bottomSheetState, @NotNull final InterfaceC84103o0 coroutineScope, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        boolean z14;
        ?? r04;
        ReviewSortTabs sortTabs;
        List<ReviewSortTabItem> listM204829b;
        ReviewSortTabs sortTabs2;
        Intrinsics.checkNotNullParameter(summaryData, "summaryData");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-48259227);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(summaryData) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= (i15 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetState) : interfaceC3048aMo12172C.mo12203Q(bottomSheetState) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-48259227, i16, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.SummaryDataContent (LXReviewComponentView.kt:265)");
            }
            AbstractC76863d<LXReviewsHeaderData> value = summaryData.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1179971889);
                LXReviewsHeaderData lXReviewsHeaderDataMo240752a = summaryData.getValue().mo240752a();
                ReviewSortTabItem reviewSortTabItem = null;
                ReviewRating reviewRating = lXReviewsHeaderDataMo240752a != null ? lXReviewsHeaderDataMo240752a.getReviewRating() : null;
                interfaceC3048aMo12172C.mo12271u(377580248);
                if (reviewRating != null) {
                    C75711i.m237201i(reviewRating, interfaceC3048aMo12172C, 0);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                String heading = (lXReviewsHeaderDataMo240752a == null || (sortTabs2 = lXReviewsHeaderDataMo240752a.getSortTabs()) == null) ? null : sortTabs2.getHeading();
                interfaceC3048aMo12172C.mo12271u(377585894);
                if (heading == null) {
                    i17 = i16;
                    z14 = false;
                } else {
                    i17 = i16;
                    z14 = false;
                    C18465v0.m46468a(heading, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 60);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (lXReviewsHeaderDataMo240752a != null && (sortTabs = lXReviewsHeaderDataMo240752a.getSortTabs()) != null && (listM204829b = sortTabs.m204829b()) != null) {
                    reviewSortTabItem = listM204829b.get(i14);
                }
                interfaceC3048aMo12172C.mo12271u(377597497);
                if (reviewSortTabItem == null) {
                    r04 = z14;
                } else {
                    String label = reviewSortTabItem.getLabel();
                    AbstractC87105b.c cVar = AbstractC87105b.c.f360156b;
                    interfaceC3048aMo12172C.mo12271u(1449701726);
                    int i18 = i17;
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(coroutineScope) | (((i18 & 896) == 256 || ((i18 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetState))) ? true : z14);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: si1.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C68775m.m214929D(coroutineScope, bottomSheetState);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    r04 = z14;
                    C18439k0.m46044c(label, true, null, null, cVar, false, null, false, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 24624, 492);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, r04);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1178957383);
                C60875j.m190236l(null, null, null, null, 0.0f, 0.0f, false, null, interfaceC3048aMo12172C, 0, SuggestionResultType.REGION);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(377576711);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1178878519);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: si1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68775m.m214930E(summaryData, i14, bottomSheetState, coroutineScope, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m214929D(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        m214936K(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m214930E(InterfaceC53426d3 interfaceC53426d3, int i14, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214928C(interfaceC53426d3, i14, c2738f2, interfaceC84103o0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m214936K(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new g(c2738f2, null), 3, null);
    }

    /* renamed from: l */
    public static final void m214948l(final C46343a<ReviewItem> c46343a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(683897841);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c46343a) : interfaceC3048aMo12172C.mo12203Q(c46343a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(683897841, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.HandleState (LXReviewComponentView.kt:248)");
            }
            CombinedLoadStates combinedLoadStatesM145988i = c46343a.m145988i();
            if ((combinedLoadStatesM145988i.getRefresh() instanceof AbstractC43192u.Loading) || (combinedLoadStatesM145988i.getPrepend() instanceof AbstractC43192u.Loading)) {
                C60875j.m190246v(null, null, interfaceC3048aMo12172C, 0, 3);
            } else if (!(combinedLoadStatesM145988i.getPrepend() instanceof AbstractC43192u.Error)) {
                combinedLoadStatesM145988i.getRefresh();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: si1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68775m.m214949m(c46343a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m214949m(C46343a c46343a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214948l(c46343a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f8  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214950n(@org.jetbrains.annotations.NotNull final vi1.C77827b r18, @org.jetbrains.annotations.NotNull final java.lang.String r19, @org.jetbrains.annotations.NotNull final md0.jc3 r20, md0.ContextInput r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: si1.C68775m.m214950n(vi1.b, java.lang.String, md0.jc3, md0.u40, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m214951o(C77827b c77827b, String str, jc3 jc3Var, ContextInput contextInput, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214950n(c77827b, str, jc3Var, contextInput, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m214952p(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<LXReviewsHeaderData>> summaryData, @NotNull final C46343a<ReviewItem> reviewItems, final int i14, @NotNull final C2738f2 bottomSheetState, @NotNull final InterfaceC84103o0 coroutineScope, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(summaryData, "summaryData");
        Intrinsics.checkNotNullParameter(reviewItems, "reviewItems");
        Intrinsics.checkNotNullParameter(bottomSheetState, "bottomSheetState");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(493449885);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(summaryData) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(reviewItems) : interfaceC3048aMo12172C.mo12203Q(reviewItems) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 256 : 128;
        } else {
            i17 = i14;
        }
        if ((i15 & 3072) == 0) {
            i16 |= (i15 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetState) : interfaceC3048aMo12172C.mo12203Q(bottomSheetState) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(coroutineScope) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(493449885, i16, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewDialogContent (LXReviewComponentView.kt:202)");
            }
            boolean z14 = true;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(424638451);
            boolean zMo12203Q = ((i16 & 14) == 4) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
            if ((i16 & 112) != 32 && ((i16 & 64) == 0 || !interfaceC3048aMo12172C.mo12203Q(reviewItems))) {
                z14 = false;
            }
            boolean z15 = zMo12203Q | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final int i18 = i17;
                Function1 function1 = new Function1() { // from class: si1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68775m.m214953q(reviewItems, summaryData, i18, bottomSheetState, coroutineScope, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7739a(modifierM7348k, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a2, 0, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: si1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68775m.m214955s(summaryData, reviewItems, i14, bottomSheetState, coroutineScope, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m214953q(C46343a c46343a, InterfaceC53426d3 interfaceC53426d3, int i14, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(839521929, true, new b(interfaceC53426d3, i14, c2738f2, interfaceC84103o0)), 3, null);
        if (c46343a.m145986g() > 0) {
            InterfaceC2252x.m8446e(LazyColumn, c46343a.m145986g(), new Function1() { // from class: si1.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C68775m.m214954r(((Integer) obj).intValue());
                }
            }, null, C76975c.m241306c(314916005, true, new c(c46343a)), 4, null);
            if (Intrinsics.m123810e(c46343a.m145988i().getAppend(), AbstractC43192u.Loading.f172642b)) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C68763a.f275585a.m214924a(), 3, null);
            }
        } else {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1890680933, true, new d(c46343a)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Object m214954r(int i14) {
        return Integer.valueOf(i14);
    }

    /* renamed from: s */
    public static final Unit m214955s(InterfaceC53426d3 interfaceC53426d3, C46343a c46343a, int i14, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214952p(interfaceC53426d3, c46343a, i14, c2738f2, interfaceC84103o0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m214956t(@NotNull final ReviewItem review, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(review, "review");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1230431470);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(review) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1230431470, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.ReviewItemsContent (LXReviewComponentView.kt:306)");
            }
            C72592b.m228754b(review, interfaceC3048aMo12172C, i15 & 14);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: si1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68775m.m214957u(review, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m214957u(ReviewItem reviewItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214956t(reviewItem, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x012f  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214958v(@org.jetbrains.annotations.NotNull final vi1.C77826a r27, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<ri1.LXReviewsHeaderData>> r28, @org.jetbrains.annotations.NotNull final p427m7.C46343a<ri1.ReviewItem> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: si1.C68775m.m214958v(vi1.a, n0.d3, m7.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: w */
    public static final int m214959w(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: x */
    public static final void m214960x(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: y */
    public static final Unit m214961y(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        m214936K(interfaceC84103o0, c2738f2);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m214962z(C77826a c77826a, InterfaceC53426d3 interfaceC53426d3, C46343a c46343a, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m214958v(c77826a, interfaceC53426d3, c46343a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
