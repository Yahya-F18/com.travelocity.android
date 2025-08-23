package ly1;

import a03.InterfaceC0078e;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.destination.navigation.ScreenKt;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.AbstractC45640k0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationRecommendationCard;
import p183dn.WishlistToast;
import p183dn.WishlistToggle;
import p709wm.AddDestinationToWishlistMutation;
import p709wm.DeleteDestinationFromWishlistMutation;
import p709wm.DestinationCategoryQuery;
import p709wm.DestinationTravelGuideRecommendationQuery;
import p709wm.DestinationsGalleryQuery;
import p709wm.ExploreGuidesByFiltersQuery;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import xy1.WishlistButton;

/* compiled from: TravelGuidesWishlistViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010'\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020)0$¢\u0006\u0004\b*\u0010(J\u001b\u0010,\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020+0$¢\u0006\u0004\b,\u0010(J\u001b\u0010.\u001a\u00020\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020-0$¢\u0006\u0004\b.\u0010(J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\r¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000f¢\u0006\u0004\b2\u00103JA\u0010=\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000f0:¢\u0006\u0004\b=\u0010>JI\u0010@\u001a\u00020\u000f2\u0006\u00105\u001a\u00020?2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010\u0019\u001a\u00020\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000f0:¢\u0006\u0004\b@\u0010AJY\u0010D\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u0002062\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000f0B2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000f0:¢\u0006\u0004\bD\u0010EJA\u0010F\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u0002062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bF\u0010GJ%\u0010H\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00107\u001a\u0002062\u0006\u0010\u0019\u001a\u00020\u001f¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010B¢\u0006\u0004\bJ\u0010KR\u001e\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0002j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR$\u0010[\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR'\u0010a\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010X0\\8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R$\u0010c\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010ZR'\u0010f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010X0\\8\u0006¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010`R&\u0010i\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0g0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010ZR)\u0010l\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0g0\\8\u0006¢\u0006\f\n\u0004\bj\u0010^\u001a\u0004\bk\u0010`R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\r0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010ZR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\r0\\8\u0006¢\u0006\f\n\u0004\bo\u0010^\u001a\u0004\bp\u0010`¨\u0006r"}, m122960d2 = {"Lly1/z0;", "Landroidx/lifecycle/d1;", "La03/e;", "Lwm/b$b;", "Lcom/eg/shareduicomponents/destination/wishlist/viewmodel/DeleteDestinationMutation;", "deleteWishlistMutation", "Lwm/a$c;", "Lcom/eg/shareduicomponents/destination/wishlist/viewmodel/AddDestinationMutation;", "addWishlistMutation", "<init>", "(La03/e;La03/e;)V", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "", "isSaved", "", "f4", "(Ljava/lang/String;Z)V", "Ltz2/v;", "tracking", "Lly1/f0;", "externalAnalyticsData", "Lwm/b;", "mutationQuery", "Lly1/p0;", "handler", "D3", "(Ljava/lang/String;Ltz2/v;Lly1/f0;Lwm/b;Lly1/p0;)V", "Lwm/a;", "C3", "(Ljava/lang/String;Ltz2/v;Lly1/f0;Lwm/a;Lly1/p0;)V", "Lly1/q0;", "Y3", "(Lwm/b;Lly1/q0;)V", "X3", "(Lwm/a;Lly1/q0;)V", "", "Lwm/d$b;", "cards", "a4", "(Ljava/util/List;)V", "Lwm/k$e;", "c4", "Lwm/m$i;", "d4", "Lwm/i$h;", "b4", "state", "e4", "(Z)V", "Z3", "()V", "Lxy1/i1;", "data", "Lmd0/u40;", "contextInput", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "Lly1/l0;", "onLoginFlow", "O3", "(Lxy1/i1;Lmd0/u40;Ltz2/v;Liz2/c;Lkotlin/jvm/functions/Function1;)V", "Ldn/p9;", "U3", "(Ldn/p9;Ltz2/v;Lmd0/u40;Liz2/c;Lly1/q0;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "refresh", "R3", "(Lxy1/i1;Ltz2/v;Lly1/f0;Lmd0/u40;Lkotlin/jvm/functions/Function0;Lly1/p0;Lkotlin/jvm/functions/Function1;)V", "L3", "(Ljava/lang/String;Lmd0/u40;Ltz2/v;Lly1/f0;Lly1/p0;)V", "N3", "(Ljava/lang/String;Lmd0/u40;Lly1/q0;)V", "G3", "()Lkotlin/jvm/functions/Function0;", "d", "La03/e;", "e", "Lxv3/b2;", PhoneLaunchActivity.TAG, "Lxv3/b2;", "job", "Lly1/k0;", "g", "Lly1/k0;", "lastFailedAction", "Law3/e0;", "Luz2/d;", "h", "Law3/e0;", "_deleteMutationQueryState", "Law3/s0;", "i", "Law3/s0;", "F3", "()Law3/s0;", "deleteMutationQueryState", "j", "_addMutationQueryState", "k", "E3", "addMutationQueryState", "", "l", "_savedDestinations", "m", "J3", "savedDestinations", "n", "_toolbarStatus", "o", "K3", "toolbarStatus", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ly1.z0 */
/* loaded from: classes18.dex */
public final class C45670z0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<DeleteDestinationFromWishlistMutation.Data> deleteWishlistMutation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<AddDestinationToWishlistMutation.Data> addWishlistMutation;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* renamed from: g, reason: from kotlin metadata */
    public AbstractC45640k0 lastFailedAction;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> _deleteMutationQueryState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> deleteMutationQueryState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<AddDestinationToWishlistMutation.Data>> _addMutationQueryState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AddDestinationToWishlistMutation.Data>> addMutationQueryState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, Boolean>> _savedDestinations;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, Boolean>> savedDestinations;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _toolbarStatus;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> toolbarStatus;

    /* compiled from: TravelGuidesWishlistViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$fetchAddMutationData$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ly1.z0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183386d;

        /* renamed from: e */
        public /* synthetic */ Object f183387e;

        /* renamed from: g */
        public final /* synthetic */ AddDestinationToWishlistMutation f183389g;

        /* renamed from: h */
        public final /* synthetic */ String f183390h;

        /* renamed from: i */
        public final /* synthetic */ TravelGuideRecommendationHandler f183391i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f183392j;

        /* renamed from: k */
        public final /* synthetic */ ExternalDestinationAnalyticsData f183393k;

        /* compiled from: TravelGuidesWishlistViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwm/a$c;", "state", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$fetchAddMutationData$1$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ly1.z0$a$a, reason: collision with other inner class name */
        public static final class C89948a extends SuspendLambda implements Function2<AbstractC76863d<? extends AddDestinationToWishlistMutation.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f183394d;

            /* renamed from: e */
            public /* synthetic */ Object f183395e;

            /* renamed from: f */
            public final /* synthetic */ C45670z0 f183396f;

            /* renamed from: g */
            public final /* synthetic */ String f183397g;

            /* renamed from: h */
            public final /* synthetic */ TravelGuideRecommendationHandler f183398h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f183399i;

            /* renamed from: j */
            public final /* synthetic */ ExternalDestinationAnalyticsData f183400j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89948a(C45670z0 c45670z0, String str, TravelGuideRecommendationHandler travelGuideRecommendationHandler, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Continuation<? super C89948a> continuation) {
                super(2, continuation);
                this.f183396f = c45670z0;
                this.f183397g = str;
                this.f183398h = travelGuideRecommendationHandler;
                this.f183399i = interfaceC74590v;
                this.f183400j = externalDestinationAnalyticsData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89948a c89948a = new C89948a(this.f183396f, this.f183397g, this.f183398h, this.f183399i, this.f183400j, continuation);
                c89948a.f183395e = obj;
                return c89948a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends AddDestinationToWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<AddDestinationToWishlistMutation.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AddDestinationToWishlistMutation.Impression impression;
                ClientSideAnalytics clientSideAnalytics;
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a;
                AddDestinationToWishlistMutation.AddDestinationToWishlist addDestinationToWishlist;
                AddDestinationToWishlistMutation.Toast toast;
                WishlistToast wishlistToast;
                TravelGuideRecommendationHandler travelGuideRecommendationHandler;
                Function1<WishlistToast, Unit> function1M143855f;
                AddDestinationToWishlistMutation.Impression impression2;
                ClientSideAnalytics clientSideAnalytics2;
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a2;
                AddDestinationToWishlistMutation.AddDestinationToWishlist addDestinationToWishlist2;
                AddDestinationToWishlistMutation.Toast toast2;
                WishlistToast wishlistToast2;
                Function2<WishlistToast, Function0<Unit>, Unit> function2M143854e;
                C23268a.m68194g();
                if (this.f183394d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f183395e;
                AddDestinationToWishlistMutation.Data data = (AddDestinationToWishlistMutation.Data) abstractC76863d.mo240752a();
                AddDestinationToWishlistMutation.AddDestinationToWishlist addDestinationToWishlist3 = data != null ? data.getAddDestinationToWishlist() : null;
                this.f183396f._addMutationQueryState.setValue(abstractC76863d);
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    AddDestinationToWishlistMutation.Data data2 = (AddDestinationToWishlistMutation.Data) ((AbstractC76863d.Error) abstractC76863d).mo240752a();
                    if (data2 != null && (addDestinationToWishlist2 = data2.getAddDestinationToWishlist()) != null && (toast2 = addDestinationToWishlist2.getToast()) != null && (wishlistToast2 = toast2.getWishlistToast()) != null) {
                        TravelGuideRecommendationHandler travelGuideRecommendationHandler2 = this.f183398h;
                        C45670z0 c45670z0 = this.f183396f;
                        if (travelGuideRecommendationHandler2 != null && (function2M143854e = travelGuideRecommendationHandler2.m143854e()) != null) {
                            function2M143854e.invoke(wishlistToast2, c45670z0.m143900G3());
                        }
                    }
                    if (addDestinationToWishlist3 != null && (impression2 = addDestinationToWishlist3.getImpression()) != null && (clientSideAnalytics2 = impression2.getClientSideAnalytics()) != null && (destinationRecommendationAnalyticsM143805a2 = C45638j1.m143805a(clientSideAnalytics2)) != null) {
                        InterfaceC74590v interfaceC74590v = this.f183399i;
                        ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f183400j;
                        if (interfaceC74590v != null) {
                            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143805a2, externalDestinationAnalyticsData);
                        }
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f183396f.m143916f4(this.f183397g, true);
                    AddDestinationToWishlistMutation.Data data3 = (AddDestinationToWishlistMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                    if (data3 != null && (addDestinationToWishlist = data3.getAddDestinationToWishlist()) != null && (toast = addDestinationToWishlist.getToast()) != null && (wishlistToast = toast.getWishlistToast()) != null && (travelGuideRecommendationHandler = this.f183398h) != null && (function1M143855f = travelGuideRecommendationHandler.m143855f()) != null) {
                        function1M143855f.invoke(wishlistToast);
                    }
                    if (addDestinationToWishlist3 != null && (impression = addDestinationToWishlist3.getImpression()) != null && (clientSideAnalytics = impression.getClientSideAnalytics()) != null && (destinationRecommendationAnalyticsM143805a = C45638j1.m143805a(clientSideAnalytics)) != null) {
                        InterfaceC74590v interfaceC74590v2 = this.f183399i;
                        ExternalDestinationAnalyticsData externalDestinationAnalyticsData2 = this.f183400j;
                        if (interfaceC74590v2 != null) {
                            C45622e0.m143640A1(interfaceC74590v2, destinationRecommendationAnalyticsM143805a, externalDestinationAnalyticsData2);
                        }
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<AddDestinationToWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((C89948a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AddDestinationToWishlistMutation addDestinationToWishlistMutation, String str, TravelGuideRecommendationHandler travelGuideRecommendationHandler, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f183389g = addDestinationToWishlistMutation;
            this.f183390h = str;
            this.f183391i = travelGuideRecommendationHandler;
            this.f183392j = interfaceC74590v;
            this.f183393k = externalDestinationAnalyticsData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C45670z0.this.new a(this.f183389g, this.f183390h, this.f183391i, this.f183392j, this.f183393k, continuation);
            aVar.f183387e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183386d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f183387e;
            InterfaceC0078e.a.m222a(C45670z0.this.addWishlistMutation, this.f183389g, null, 2, null);
            C5608k.m25664O(C5608k.m25669T(C45670z0.this.addWishlistMutation.getState(), new C89948a(C45670z0.this, this.f183390h, this.f183391i, this.f183392j, this.f183393k, null)), interfaceC84103o0);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelGuidesWishlistViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$fetchDeleteMutationData$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ly1.z0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183401d;

        /* renamed from: e */
        public /* synthetic */ Object f183402e;

        /* renamed from: g */
        public final /* synthetic */ DeleteDestinationFromWishlistMutation f183404g;

        /* renamed from: h */
        public final /* synthetic */ String f183405h;

        /* renamed from: i */
        public final /* synthetic */ TravelGuideRecommendationHandler f183406i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f183407j;

        /* renamed from: k */
        public final /* synthetic */ ExternalDestinationAnalyticsData f183408k;

        /* compiled from: TravelGuidesWishlistViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwm/b$b;", "state", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$fetchDeleteMutationData$1$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ly1.z0$b$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends DeleteDestinationFromWishlistMutation.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f183409d;

            /* renamed from: e */
            public /* synthetic */ Object f183410e;

            /* renamed from: f */
            public final /* synthetic */ C45670z0 f183411f;

            /* renamed from: g */
            public final /* synthetic */ String f183412g;

            /* renamed from: h */
            public final /* synthetic */ TravelGuideRecommendationHandler f183413h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC74590v f183414i;

            /* renamed from: j */
            public final /* synthetic */ ExternalDestinationAnalyticsData f183415j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C45670z0 c45670z0, String str, TravelGuideRecommendationHandler travelGuideRecommendationHandler, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f183411f = c45670z0;
                this.f183412g = str;
                this.f183413h = travelGuideRecommendationHandler;
                this.f183414i = interfaceC74590v;
                this.f183415j = externalDestinationAnalyticsData;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f183411f, this.f183412g, this.f183413h, this.f183414i, this.f183415j, continuation);
                aVar.f183410e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends DeleteDestinationFromWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                DeleteDestinationFromWishlistMutation.Impression impression;
                ClientSideAnalytics clientSideAnalytics;
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a;
                DeleteDestinationFromWishlistMutation.Toast toast;
                WishlistToast wishlistToast;
                TravelGuideRecommendationHandler travelGuideRecommendationHandler;
                Function1<WishlistToast, Unit> function1M143855f;
                DeleteDestinationFromWishlistMutation.Impression impression2;
                ClientSideAnalytics clientSideAnalytics2;
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a2;
                DeleteDestinationFromWishlistMutation.Toast toast2;
                WishlistToast wishlistToast2;
                Function2<WishlistToast, Function0<Unit>, Unit> function2M143854e;
                C23268a.m68194g();
                if (this.f183409d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f183410e;
                DeleteDestinationFromWishlistMutation.Data data = (DeleteDestinationFromWishlistMutation.Data) abstractC76863d.mo240752a();
                DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist = data != null ? data.getDeleteDestinationFromWishlist() : null;
                this.f183411f._deleteMutationQueryState.setValue(abstractC76863d);
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    if (deleteDestinationFromWishlist != null && (toast2 = deleteDestinationFromWishlist.getToast()) != null && (wishlistToast2 = toast2.getWishlistToast()) != null) {
                        TravelGuideRecommendationHandler travelGuideRecommendationHandler2 = this.f183413h;
                        C45670z0 c45670z0 = this.f183411f;
                        if (travelGuideRecommendationHandler2 != null && (function2M143854e = travelGuideRecommendationHandler2.m143854e()) != null) {
                            function2M143854e.invoke(wishlistToast2, c45670z0.m143900G3());
                        }
                    }
                    if (deleteDestinationFromWishlist != null && (impression2 = deleteDestinationFromWishlist.getImpression()) != null && (clientSideAnalytics2 = impression2.getClientSideAnalytics()) != null && (destinationRecommendationAnalyticsM143805a2 = C45638j1.m143805a(clientSideAnalytics2)) != null) {
                        InterfaceC74590v interfaceC74590v = this.f183414i;
                        ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f183415j;
                        if (interfaceC74590v != null) {
                            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143805a2, externalDestinationAnalyticsData);
                        }
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f183411f.m143916f4(this.f183412g, false);
                    if (deleteDestinationFromWishlist != null && (toast = deleteDestinationFromWishlist.getToast()) != null && (wishlistToast = toast.getWishlistToast()) != null && (travelGuideRecommendationHandler = this.f183413h) != null && (function1M143855f = travelGuideRecommendationHandler.m143855f()) != null) {
                        function1M143855f.invoke(wishlistToast);
                    }
                    if (deleteDestinationFromWishlist != null && (impression = deleteDestinationFromWishlist.getImpression()) != null && (clientSideAnalytics = impression.getClientSideAnalytics()) != null && (destinationRecommendationAnalyticsM143805a = C45638j1.m143805a(clientSideAnalytics)) != null) {
                        InterfaceC74590v interfaceC74590v2 = this.f183414i;
                        ExternalDestinationAnalyticsData externalDestinationAnalyticsData2 = this.f183415j;
                        if (interfaceC74590v2 != null) {
                            C45622e0.m143640A1(interfaceC74590v2, destinationRecommendationAnalyticsM143805a, externalDestinationAnalyticsData2);
                        }
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DeleteDestinationFromWishlistMutation deleteDestinationFromWishlistMutation, String str, TravelGuideRecommendationHandler travelGuideRecommendationHandler, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f183404g = deleteDestinationFromWishlistMutation;
            this.f183405h = str;
            this.f183406i = travelGuideRecommendationHandler;
            this.f183407j = interfaceC74590v;
            this.f183408k = externalDestinationAnalyticsData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C45670z0.this.new b(this.f183404g, this.f183405h, this.f183406i, this.f183407j, this.f183408k, continuation);
            bVar.f183402e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183401d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f183402e;
            InterfaceC0078e.a.m222a(C45670z0.this.deleteWishlistMutation, this.f183404g, null, 2, null);
            C5608k.m25664O(C5608k.m25669T(C45670z0.this.deleteWishlistMutation.getState(), new a(C45670z0.this, this.f183405h, this.f183406i, this.f183407j, this.f183408k, null)), interfaceC84103o0);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelGuidesWishlistViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$invokeAddMutation$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ly1.z0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183416d;

        /* renamed from: e */
        public /* synthetic */ Object f183417e;

        /* renamed from: g */
        public final /* synthetic */ TravelGuideToolbarHandler f183419g;

        /* compiled from: TravelGuidesWishlistViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwm/a$c;", "state", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$invokeAddMutation$1$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ly1.z0$c$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends AddDestinationToWishlistMutation.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f183420d;

            /* renamed from: e */
            public /* synthetic */ Object f183421e;

            /* renamed from: f */
            public final /* synthetic */ TravelGuideToolbarHandler f183422f;

            /* renamed from: g */
            public final /* synthetic */ C45670z0 f183423g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TravelGuideToolbarHandler travelGuideToolbarHandler, C45670z0 c45670z0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f183422f = travelGuideToolbarHandler;
                this.f183423g = c45670z0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f183422f, this.f183423g, continuation);
                aVar.f183421e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends AddDestinationToWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<AddDestinationToWishlistMutation.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AddDestinationToWishlistMutation.Toast toast;
                WishlistToast wishlistToast;
                AddDestinationToWishlistMutation.Impression impression;
                ClientSideAnalytics clientSideAnalytics;
                AddDestinationToWishlistMutation.Toast toast2;
                AddDestinationToWishlistMutation.Impression impression2;
                ClientSideAnalytics clientSideAnalytics2;
                C23268a.m68194g();
                if (this.f183420d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f183421e;
                AddDestinationToWishlistMutation.Data data = (AddDestinationToWishlistMutation.Data) abstractC76863d.mo240752a();
                AddDestinationToWishlistMutation.AddDestinationToWishlist addDestinationToWishlist = data != null ? data.getAddDestinationToWishlist() : null;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f183422f.m143857b().invoke(Boxing.m123669a(false));
                    if (addDestinationToWishlist != null && (impression2 = addDestinationToWishlist.getImpression()) != null && (clientSideAnalytics2 = impression2.getClientSideAnalytics()) != null) {
                        this.f183422f.m143859d().invoke(clientSideAnalytics2);
                    }
                    if (addDestinationToWishlist != null && (toast2 = addDestinationToWishlist.getToast()) != null && toast2.getWishlistToast() != null) {
                        this.f183422f.m143856a().invoke(this.f183423g.m143900G3());
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f183422f.m143857b().invoke(Boxing.m123669a(true));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f183423g._toolbarStatus.setValue(Boxing.m123669a(true));
                    this.f183422f.m143857b().invoke(Boxing.m123669a(false));
                    if (addDestinationToWishlist != null && (impression = addDestinationToWishlist.getImpression()) != null && (clientSideAnalytics = impression.getClientSideAnalytics()) != null) {
                        this.f183422f.m143859d().invoke(clientSideAnalytics);
                    }
                    if (addDestinationToWishlist != null && (toast = addDestinationToWishlist.getToast()) != null && (wishlistToast = toast.getWishlistToast()) != null) {
                        this.f183422f.m143858c().invoke(wishlistToast);
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<AddDestinationToWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TravelGuideToolbarHandler travelGuideToolbarHandler, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f183419g = travelGuideToolbarHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = C45670z0.this.new c(this.f183419g, continuation);
            cVar.f183417e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183416d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C5608k.m25664O(C5608k.m25669T(C45670z0.this.addWishlistMutation.getState(), new a(this.f183419g, C45670z0.this, null)), (InterfaceC84103o0) this.f183417e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TravelGuidesWishlistViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$invokeDeleteMutation$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ly1.z0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183424d;

        /* renamed from: e */
        public /* synthetic */ Object f183425e;

        /* renamed from: g */
        public final /* synthetic */ TravelGuideToolbarHandler f183427g;

        /* compiled from: TravelGuidesWishlistViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lwm/b$b;", "state", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.common.TravelGuidesWishlistViewModel$invokeDeleteMutation$1$1", m123675f = "TravelGuidesWishlistViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ly1.z0$d$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC76863d<? extends DeleteDestinationFromWishlistMutation.Data>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f183428d;

            /* renamed from: e */
            public /* synthetic */ Object f183429e;

            /* renamed from: f */
            public final /* synthetic */ TravelGuideToolbarHandler f183430f;

            /* renamed from: g */
            public final /* synthetic */ C45670z0 f183431g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TravelGuideToolbarHandler travelGuideToolbarHandler, C45670z0 c45670z0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f183430f = travelGuideToolbarHandler;
                this.f183431g = c45670z0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f183430f, this.f183431g, continuation);
                aVar.f183429e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends DeleteDestinationFromWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return invoke2((AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>) abstractC76863d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                DeleteDestinationFromWishlistMutation.Toast toast;
                WishlistToast wishlistToast;
                DeleteDestinationFromWishlistMutation.Impression impression;
                ClientSideAnalytics clientSideAnalytics;
                DeleteDestinationFromWishlistMutation.Toast toast2;
                DeleteDestinationFromWishlistMutation.Impression impression2;
                ClientSideAnalytics clientSideAnalytics2;
                C23268a.m68194g();
                if (this.f183428d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC76863d abstractC76863d = (AbstractC76863d) this.f183429e;
                DeleteDestinationFromWishlistMutation.Data data = (DeleteDestinationFromWishlistMutation.Data) abstractC76863d.mo240752a();
                DeleteDestinationFromWishlistMutation.DeleteDestinationFromWishlist deleteDestinationFromWishlist = data != null ? data.getDeleteDestinationFromWishlist() : null;
                if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f183430f.m143857b().invoke(Boxing.m123669a(false));
                    if (deleteDestinationFromWishlist != null && (impression2 = deleteDestinationFromWishlist.getImpression()) != null && (clientSideAnalytics2 = impression2.getClientSideAnalytics()) != null) {
                        this.f183430f.m143859d().invoke(clientSideAnalytics2);
                    }
                    if (deleteDestinationFromWishlist != null && (toast2 = deleteDestinationFromWishlist.getToast()) != null && toast2.getWishlistToast() != null) {
                        this.f183430f.m143856a().invoke(this.f183431g.m143900G3());
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f183430f.m143857b().invoke(Boxing.m123669a(true));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f183431g._toolbarStatus.setValue(Boxing.m123669a(false));
                    this.f183430f.m143857b().invoke(Boxing.m123669a(false));
                    if (deleteDestinationFromWishlist != null && (impression = deleteDestinationFromWishlist.getImpression()) != null && (clientSideAnalytics = impression.getClientSideAnalytics()) != null) {
                        this.f183430f.m143859d().invoke(clientSideAnalytics);
                    }
                    if (deleteDestinationFromWishlist != null && (toast = deleteDestinationFromWishlist.getToast()) != null && (wishlistToast = toast.getWishlistToast()) != null) {
                        this.f183430f.m143858c().invoke(wishlistToast);
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                return ((a) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(TravelGuideToolbarHandler travelGuideToolbarHandler, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f183427g = travelGuideToolbarHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C45670z0.this.new d(this.f183427g, continuation);
            dVar.f183425e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183424d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C5608k.m25664O(C5608k.m25669T(C45670z0.this.deleteWishlistMutation.getState(), new a(this.f183427g, C45670z0.this, null)), (InterfaceC84103o0) this.f183425e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C45670z0(@NotNull InterfaceC0078e<DeleteDestinationFromWishlistMutation.Data> deleteWishlistMutation, @NotNull InterfaceC0078e<AddDestinationToWishlistMutation.Data> addWishlistMutation) {
        Intrinsics.checkNotNullParameter(deleteWishlistMutation, "deleteWishlistMutation");
        Intrinsics.checkNotNullParameter(addWishlistMutation, "addWishlistMutation");
        this.deleteWishlistMutation = deleteWishlistMutation;
        this.addWishlistMutation = addWishlistMutation;
        InterfaceC5597e0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._deleteMutationQueryState = interfaceC5597e0M25784a;
        this.deleteMutationQueryState = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC76863d<AddDestinationToWishlistMutation.Data>> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._addMutationQueryState = interfaceC5597e0M25784a2;
        this.addMutationQueryState = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<Map<String, Boolean>> interfaceC5597e0M25784a3 = C5629u0.m25784a(C41077t.m123590j());
        this._savedDestinations = interfaceC5597e0M25784a3;
        this.savedDestinations = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a4 = C5629u0.m25784a(Boolean.FALSE);
        this._toolbarStatus = interfaceC5597e0M25784a4;
        this.toolbarStatus = C5608k.m25678b(interfaceC5597e0M25784a4);
    }

    /* renamed from: H3 */
    public static final Unit m143875H3(C45670z0 c45670z0, AbstractC45640k0 abstractC45640k0) {
        AbstractC45640k0.ToggleAction toggleAction = (AbstractC45640k0.ToggleAction) abstractC45640k0;
        m143877M3(c45670z0, toggleAction.getPlaceId(), toggleAction.getContextInput(), null, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: I3 */
    public static final Unit m143876I3(C45670z0 c45670z0, AbstractC45640k0 abstractC45640k0) {
        AbstractC45640k0.ToolbarAction toolbarAction = (AbstractC45640k0.ToolbarAction) abstractC45640k0;
        c45670z0.m143904N3(toolbarAction.getPlaceId(), toolbarAction.getContextInput(), toolbarAction.getHandler());
        return Unit.f159932a;
    }

    /* renamed from: M3 */
    public static /* synthetic */ void m143877M3(C45670z0 c45670z0, String str, ContextInput contextInput, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, TravelGuideRecommendationHandler travelGuideRecommendationHandler, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            interfaceC74590v = null;
        }
        if ((i14 & 8) != 0) {
            externalDestinationAnalyticsData = null;
        }
        if ((i14 & 16) != 0) {
            travelGuideRecommendationHandler = null;
        }
        c45670z0.m143903L3(str, contextInput, interfaceC74590v, externalDestinationAnalyticsData, travelGuideRecommendationHandler);
    }

    /* renamed from: P3 */
    public static final Unit m143878P3(WishlistButton wishlistButton, C45670z0 c45670z0, ContextInput contextInput, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clickAnalytics = wishlistButton.getClickAnalytics();
        if (clickAnalytics != null) {
            C45622e0.m143643B1(interfaceC74590v, clickAnalytics);
        }
        m143877M3(c45670z0, wishlistButton.getPlaceId(), contextInput, interfaceC74590v, null, null, 24, null);
        return Unit.f159932a;
    }

    /* renamed from: Q3 */
    public static final Unit m143879Q3(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: S3 */
    public static final Unit m143880S3(WishlistButton wishlistButton, C45670z0 c45670z0, ContextInput contextInput, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, TravelGuideRecommendationHandler travelGuideRecommendationHandler) {
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM143805a = C45638j1.m143805a(wishlistButton.getClickAnalytics());
        if (destinationRecommendationAnalyticsM143805a != null) {
            C45622e0.m143640A1(interfaceC74590v, destinationRecommendationAnalyticsM143805a, externalDestinationAnalyticsData);
        }
        c45670z0.m143903L3(wishlistButton.getPlaceId(), contextInput, interfaceC74590v, externalDestinationAnalyticsData, travelGuideRecommendationHandler);
        return Unit.f159932a;
    }

    /* renamed from: T3 */
    public static final Unit m143881T3(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: V3 */
    public static final Unit m143882V3(InterfaceC74590v interfaceC74590v, WishlistToggle wishlistToggle, C45670z0 c45670z0, ContextInput contextInput, TravelGuideToolbarHandler travelGuideToolbarHandler) {
        C45622e0.m143643B1(interfaceC74590v, wishlistToggle.getClickAnalytics().getClientSideAnalytics());
        String placeId = wishlistToggle.getPlaceId();
        if (placeId != null) {
            c45670z0.m143904N3(placeId, contextInput, travelGuideToolbarHandler);
        }
        return Unit.f159932a;
    }

    /* renamed from: W3 */
    public static final Unit m143883W3(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C3 */
    public final void m143896C3(String placeId, InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalAnalyticsData, AddDestinationToWishlistMutation mutationQuery, TravelGuideRecommendationHandler handler) {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(mutationQuery, placeId, handler, tracking, externalAnalyticsData, null), 3, null);
    }

    /* renamed from: D3 */
    public final void m143897D3(String placeId, InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalAnalyticsData, DeleteDestinationFromWishlistMutation mutationQuery, TravelGuideRecommendationHandler handler) {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(mutationQuery, placeId, handler, tracking, externalAnalyticsData, null), 3, null);
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC5625s0<AbstractC76863d<AddDestinationToWishlistMutation.Data>> m143898E3() {
        return this.addMutationQueryState;
    }

    @NotNull
    /* renamed from: F3 */
    public final InterfaceC5625s0<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> m143899F3() {
        return this.deleteMutationQueryState;
    }

    /* renamed from: G3 */
    public final Function0<Unit> m143900G3() {
        final AbstractC45640k0 abstractC45640k0 = this.lastFailedAction;
        if (abstractC45640k0 instanceof AbstractC45640k0.ToggleAction) {
            return new Function0() { // from class: ly1.r0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C45670z0.m143875H3(this.f183311d, abstractC45640k0);
                }
            };
        }
        if (abstractC45640k0 instanceof AbstractC45640k0.ToolbarAction) {
            return new Function0() { // from class: ly1.s0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C45670z0.m143876I3(this.f183319d, abstractC45640k0);
                }
            };
        }
        if (abstractC45640k0 == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: J3 */
    public final InterfaceC5625s0<Map<String, Boolean>> m143901J3() {
        return this.savedDestinations;
    }

    @NotNull
    /* renamed from: K3 */
    public final InterfaceC5625s0<Boolean> m143902K3() {
        return this.toolbarStatus;
    }

    /* renamed from: L3 */
    public final void m143903L3(@NotNull String placeId, @NotNull ContextInput contextInput, InterfaceC74590v tracking, ExternalDestinationAnalyticsData externalAnalyticsData, TravelGuideRecommendationHandler handler) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.lastFailedAction = new AbstractC45640k0.ToggleAction(placeId, contextInput);
        DeleteDestinationFromWishlistMutation deleteDestinationFromWishlistMutation = new DeleteDestinationFromWishlistMutation(contextInput, placeId);
        AddDestinationToWishlistMutation addDestinationToWishlistMutation = new AddDestinationToWishlistMutation(contextInput, placeId);
        if (Intrinsics.m123810e(this._savedDestinations.getValue().get(placeId), Boolean.TRUE)) {
            m143897D3(placeId, tracking, externalAnalyticsData, deleteDestinationFromWishlistMutation, handler);
        } else {
            m143896C3(placeId, tracking, externalAnalyticsData, addDestinationToWishlistMutation, handler);
        }
    }

    /* renamed from: N3 */
    public final void m143904N3(@NotNull String placeId, @NotNull ContextInput contextInput, @NotNull TravelGuideToolbarHandler handler) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.lastFailedAction = new AbstractC45640k0.ToolbarAction(placeId, contextInput, handler);
        DeleteDestinationFromWishlistMutation deleteDestinationFromWishlistMutation = new DeleteDestinationFromWishlistMutation(contextInput, placeId);
        AddDestinationToWishlistMutation addDestinationToWishlistMutation = new AddDestinationToWishlistMutation(contextInput, placeId);
        if (this._toolbarStatus.getValue().booleanValue()) {
            m143909Y3(deleteDestinationFromWishlistMutation, handler);
        } else {
            m143908X3(addDestinationToWishlistMutation, handler);
        }
    }

    /* renamed from: O3 */
    public final void m143905O3(@NotNull final WishlistButton data, @NotNull final ContextInput contextInput, @NotNull final InterfaceC74590v tracking, @NotNull final InterfaceC35841c forceRefresh, @NotNull Function1<? super LoginResultHandler, Unit> onLoginFlow) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        onLoginFlow.invoke(new LoginResultHandler(new Function0() { // from class: ly1.x0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45670z0.m143878P3(data, this, contextInput, tracking);
            }
        }, new Function0() { // from class: ly1.y0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45670z0.m143879Q3(forceRefresh);
            }
        }));
    }

    /* renamed from: R3 */
    public final void m143906R3(@NotNull final WishlistButton data, @NotNull final InterfaceC74590v tracking, final ExternalDestinationAnalyticsData externalAnalyticsData, @NotNull final ContextInput contextInput, @NotNull final Function0<Unit> refresh, @NotNull final TravelGuideRecommendationHandler handler, @NotNull Function1<? super LoginResultHandler, Unit> onLoginFlow) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        onLoginFlow.invoke(new LoginResultHandler(new Function0() { // from class: ly1.v0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45670z0.m143880S3(data, this, contextInput, tracking, externalAnalyticsData, handler);
            }
        }, new Function0() { // from class: ly1.w0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45670z0.m143881T3(refresh);
            }
        }));
    }

    /* renamed from: U3 */
    public final void m143907U3(@NotNull final WishlistToggle data, @NotNull final InterfaceC74590v tracking, @NotNull final ContextInput contextInput, @NotNull final InterfaceC35841c forceRefresh, @NotNull final TravelGuideToolbarHandler handler, @NotNull Function1<? super LoginResultHandler, Unit> onLoginFlow) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(forceRefresh, "forceRefresh");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(onLoginFlow, "onLoginFlow");
        onLoginFlow.invoke(new LoginResultHandler(new Function0() { // from class: ly1.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45670z0.m143882V3(tracking, data, this, contextInput, handler);
            }
        }, new Function0() { // from class: ly1.u0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C45670z0.m143883W3(forceRefresh);
            }
        }));
    }

    /* renamed from: X3 */
    public final void m143908X3(AddDestinationToWishlistMutation mutationQuery, TravelGuideToolbarHandler handler) {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(handler, null), 3, null);
        InterfaceC0078e.a.m222a(this.addWishlistMutation, mutationQuery, null, 2, null);
    }

    /* renamed from: Y3 */
    public final void m143909Y3(DeleteDestinationFromWishlistMutation mutationQuery, TravelGuideToolbarHandler handler) {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(handler, null), 3, null);
        InterfaceC0078e.a.m222a(this.deleteWishlistMutation, mutationQuery, null, 2, null);
    }

    /* renamed from: Z3 */
    public final void m143910Z3() {
        this._deleteMutationQueryState.setValue(null);
        this._addMutationQueryState.setValue(null);
    }

    /* renamed from: a4 */
    public final void m143911a4(@NotNull List<DestinationCategoryQuery.Card> cards) {
        WishlistToggle wishlistToggle;
        WishlistToggle wishlistToggle2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        ArrayList arrayList = new ArrayList();
        for (DestinationCategoryQuery.Card card : cards) {
            DestinationRecommendationCard.WishlistButton wishlistButton = card.getDestinationRecommendationCard().getWishlistButton();
            String placeId = (wishlistButton == null || (wishlistToggle2 = wishlistButton.getWishlistToggle()) == null) ? null : wishlistToggle2.getPlaceId();
            DestinationRecommendationCard.WishlistButton wishlistButton2 = card.getDestinationRecommendationCard().getWishlistButton();
            Boolean boolValueOf = (wishlistButton2 == null || (wishlistToggle = wishlistButton2.getWishlistToggle()) == null) ? null : Boolean.valueOf(wishlistToggle.getIsSaved());
            Pair pairM122991a = placeId != null ? TuplesKt.m122991a(placeId, Boolean.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : false)) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        this._savedDestinations.setValue(C41077t.m123602v(arrayList));
    }

    /* renamed from: b4 */
    public final void m143912b4(@NotNull List<DestinationTravelGuideRecommendationQuery.Card> cards) {
        WishlistToggle wishlistToggle;
        WishlistToggle wishlistToggle2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        ArrayList arrayList = new ArrayList();
        for (DestinationTravelGuideRecommendationQuery.Card card : cards) {
            DestinationRecommendationCard.WishlistButton wishlistButton = card.getDestinationRecommendationCard().getWishlistButton();
            String placeId = (wishlistButton == null || (wishlistToggle2 = wishlistButton.getWishlistToggle()) == null) ? null : wishlistToggle2.getPlaceId();
            DestinationRecommendationCard.WishlistButton wishlistButton2 = card.getDestinationRecommendationCard().getWishlistButton();
            Boolean boolValueOf = (wishlistButton2 == null || (wishlistToggle = wishlistButton2.getWishlistToggle()) == null) ? null : Boolean.valueOf(wishlistToggle.getIsSaved());
            Pair pairM122991a = placeId != null ? TuplesKt.m122991a(placeId, Boolean.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : false)) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        this._savedDestinations.setValue(C41077t.m123602v(arrayList));
    }

    /* renamed from: c4 */
    public final void m143913c4(@NotNull List<DestinationsGalleryQuery.Card1> cards) {
        WishlistToggle wishlistToggle;
        WishlistToggle wishlistToggle2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        ArrayList arrayList = new ArrayList();
        for (DestinationsGalleryQuery.Card1 card1 : cards) {
            DestinationsGalleryQuery.WishlistButton wishlistButton = card1.getWishlistButton();
            String placeId = (wishlistButton == null || (wishlistToggle2 = wishlistButton.getWishlistToggle()) == null) ? null : wishlistToggle2.getPlaceId();
            DestinationsGalleryQuery.WishlistButton wishlistButton2 = card1.getWishlistButton();
            Boolean boolValueOf = (wishlistButton2 == null || (wishlistToggle = wishlistButton2.getWishlistToggle()) == null) ? null : Boolean.valueOf(wishlistToggle.getIsSaved());
            Pair pairM122991a = placeId != null ? TuplesKt.m122991a(placeId, Boolean.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : false)) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        this._savedDestinations.setValue(C41077t.m123602v(arrayList));
    }

    /* renamed from: d4 */
    public final void m143914d4(@NotNull List<ExploreGuidesByFiltersQuery.Guide> cards) {
        WishlistToggle wishlistToggle;
        WishlistToggle wishlistToggle2;
        Intrinsics.checkNotNullParameter(cards, "cards");
        ArrayList arrayList = new ArrayList();
        for (ExploreGuidesByFiltersQuery.Guide guide : cards) {
            DestinationRecommendationCard.WishlistButton wishlistButton = guide.getCard().getDestinationRecommendationCard().getWishlistButton();
            String placeId = (wishlistButton == null || (wishlistToggle2 = wishlistButton.getWishlistToggle()) == null) ? null : wishlistToggle2.getPlaceId();
            DestinationRecommendationCard.WishlistButton wishlistButton2 = guide.getCard().getDestinationRecommendationCard().getWishlistButton();
            Boolean boolValueOf = (wishlistButton2 == null || (wishlistToggle = wishlistButton2.getWishlistToggle()) == null) ? null : Boolean.valueOf(wishlistToggle.getIsSaved());
            Pair pairM122991a = placeId != null ? TuplesKt.m122991a(placeId, Boolean.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : false)) : null;
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        this._savedDestinations.setValue(C41077t.m123602v(arrayList));
    }

    /* renamed from: e4 */
    public final void m143915e4(boolean state) {
        this._toolbarStatus.setValue(Boolean.valueOf(state));
    }

    /* renamed from: f4 */
    public final void m143916f4(String placeId, boolean isSaved) {
        Map<String, Boolean> value;
        Map<String, Boolean> mapM123589B;
        InterfaceC5597e0<Map<String, Boolean>> interfaceC5597e0 = this._savedDestinations;
        do {
            value = interfaceC5597e0.getValue();
            mapM123589B = C41077t.m123589B(value);
            mapM123589B.put(placeId, Boolean.valueOf(isSaved));
        } while (!interfaceC5597e0.compareAndSet(value, mapM123589B));
    }
}
