package gh3;

import a40.TravelContentTextQuery;
import ah3.C1009b;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bh3.MerchandisingScreenState;
import bt2.EnumC7011i;
import c40.TextClickActions;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.utils.EGResultExtensionsKt;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import eh3.C24795a;
import eh3.C24796b;
import eh3.C24797c;
import eh3.C24798d;
import eh3.C24799e;
import fh3.CollectionCarouselConfig;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import gh3.C30138k;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryFlightCollectionQuery;
import p046bu.DiscoveryPackageCollectionQuery;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUpdate;
import ug3.InterfaceC75622c;
import vg3.C77766a;
import ws3.AbstractC80857y;
import ws3.C80845m;
import xs2.EnumC83959j;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84137w2;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yg3.InterfaceC85419a;
import zg3.MerchandisingNavigationArgs;
import zs3.InterfaceC88517g;

/* compiled from: MerchandisingViewModel.kt */
@Metadata(m122959d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bu\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u001d\u0010&\u001a\u00020\u001f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b&\u0010'Jk\u00103\u001a\u00020\u001f\"\b\b\u0000\u0010(*\u00020$\"\u0004\b\u0001\u0010)2\u0006\u0010+\u001a\u00020*2(\u00101\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010/0.0-\u0012\u0006\u0012\u0004\u0018\u0001000,2\u0018\u00102\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010/\u0012\u0004\u0012\u00028\u00000,H\u0002¢\u0006\u0004\b3\u00104J/\u0010:\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J/\u0010<\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b<\u0010;J/\u0010=\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010;J/\u0010>\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b>\u0010;J'\u0010B\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u0010?\u001a\u0002052\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ'\u0010D\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u00107\u001a\u0002052\u0006\u0010?\u001a\u000205H\u0002¢\u0006\u0004\bD\u0010EJ'\u0010G\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u0010?\u001a\u0002052\u0006\u0010A\u001a\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*2\u0006\u0010?\u001a\u000205H\u0002¢\u0006\u0004\bI\u0010JJ\u0013\u0010L\u001a\u00020K*\u000205H\u0002¢\u0006\u0004\bL\u0010MJ\u001b\u0010N\u001a\u00020\u001f*\u00020$2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\bN\u0010OJ(\u0010S\u001a\u00020\u001f2\u0017\u0010R\u001a\u0013\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020P0,¢\u0006\u0002\bQH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u001fH\u0014¢\u0006\u0004\bY\u0010!J\u0017\u0010\\\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020P0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\"\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020P0|8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001f\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001f\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u0002050#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0089\u0001¨\u0006\u0094\u0001"}, m122960d2 = {"Lgh3/k;", "Lgh3/a;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Leh3/b;", "getDiscoveryFlightModuleUseCase", "Leh3/c;", "getDiscoveryPackageModuleUseCase", "Leh3/d;", "getMerchandisingComponentsUseCase", "Leh3/a;", "getCollectionLodgingCarouselUseCase", "Leh3/e;", "getTravelContentTextUseCase", "Ltj0/c0;", "rumPerformanceTracker", "Lah3/b;", "merchandisingKeyComponents", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "networkConnectivity", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lvg3/a;", "merchandisingProductSelectorItemFactory", "Lxv3/k0;", "ioDispatcher", "Lws3/y;", "ioScheduler", "<init>", "(Landroidx/lifecycle/s0;Leh3/b;Leh3/c;Leh3/d;Leh3/a;Leh3/e;Ltj0/c0;Lah3/b;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lvg3/a;Lxv3/k0;Lws3/y;)V", "", "h4", "()V", "fetchTemplate", "", "Lyg3/a;", "components", "S3", "(Ljava/util/List;)V", "T", "R", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "fetchFunction", "createComponent", "R3", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "id", "pageName", "Lfh3/a;", "config", "N3", "(ILjava/lang/String;Ljava/lang/String;Lfh3/a;)V", "P3", "T3", "V3", "contentTopic", "Lbt2/i;", "style", "d4", "(ILjava/lang/String;Lbt2/i;)V", "b4", "(ILjava/lang/String;Ljava/lang/String;)V", "Lxs2/j;", "Z3", "(ILjava/lang/String;Lxs2/j;)V", "X3", "(ILjava/lang/String;)V", "", "g4", "(Ljava/lang/String;)Z", "j4", "(Lyg3/a;I)V", "Lbh3/a;", "Lkotlin/ExtensionFunctionType;", "reduce", "i4", "(Lkotlin/jvm/functions/Function1;)V", "", "error", "f4", "(Ljava/lang/Throwable;)V", "onCleared", "Lug3/c;", "action", "I1", "(Lug3/c;)V", "d", "Leh3/b;", "e", "Leh3/c;", PhoneLaunchActivity.TAG, "Leh3/d;", "g", "Leh3/a;", "h", "Leh3/e;", "i", "Ltj0/c0;", "j", "Lah3/b;", "k", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "l", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "m", "Lvg3/a;", "n", "Lxv3/k0;", "o", "Lws3/y;", "getIoScheduler", "()Lws3/y;", "Law3/e0;", "p", "Law3/e0;", "_state", "Law3/s0;", "q", "Law3/s0;", "getState", "()Law3/s0;", "state", "Lxs3/b;", "r", "Lxs3/b;", "disposables", "", "Lxv3/b2;", "s", "Ljava/util/List;", "componentJobs", "t", "Lxv3/b2;", "fetchTemplateJob", "Lzg3/b;", "u", "Lzg3/b;", "merchandisingNavigationArgs", Defaults.ABLY_VERSION_PARAM, "componentsListIds", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh3.k */
/* loaded from: classes6.dex */
public final class C30138k extends AbstractC4086d1 implements InterfaceC30128a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C24796b getDiscoveryFlightModuleUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C24797c getDiscoveryPackageModuleUseCase;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C24798d getMerchandisingComponentsUseCase;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C24795a getCollectionLodgingCarouselUseCase;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C24799e getTravelContentTextUseCase;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72640c0 rumPerformanceTracker;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C1009b merchandisingKeyComponents;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final NetworkConnectivity networkConnectivity;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final UserLoginStateChangeListener userLoginStateChangeListener;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C77766a merchandisingProductSelectorItemFactory;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 ioDispatcher;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final AbstractC80857y ioScheduler;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<MerchandisingScreenState> _state;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<MerchandisingScreenState> state;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C83961b disposables;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC84046b2> componentJobs;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC84046b2 fetchTemplateJob;

    /* renamed from: u, reason: from kotlin metadata */
    public MerchandisingNavigationArgs merchandisingNavigationArgs;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public List<String> componentsListIds;

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lfo/b$r;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchCollectionLodgingCarousel$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$a */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends CollectionLodgingCarouselComponentLoadQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112551d;

        /* renamed from: f */
        public final /* synthetic */ String f112553f;

        /* renamed from: g */
        public final /* synthetic */ CollectionCarouselConfig f112554g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, CollectionCarouselConfig collectionCarouselConfig, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f112553f = str;
            this.f112554g = collectionCarouselConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new a(this.f112553f, this.f112554g, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends CollectionLodgingCarouselComponentLoadQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<CollectionLodgingCarouselComponentLoadQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112551d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return C30138k.this.getCollectionLodgingCarouselUseCase.m73586a(this.f112553f, this.f112554g);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<CollectionLodgingCarouselComponentLoadQuery.Data>>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lfo/b$r;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchCollectionLodgingList$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends CollectionLodgingCarouselComponentLoadQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112555d;

        /* renamed from: f */
        public final /* synthetic */ String f112557f;

        /* renamed from: g */
        public final /* synthetic */ CollectionCarouselConfig f112558g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, CollectionCarouselConfig collectionCarouselConfig, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f112557f = str;
            this.f112558g = collectionCarouselConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new b(this.f112557f, this.f112558g, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends CollectionLodgingCarouselComponentLoadQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<CollectionLodgingCarouselComponentLoadQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112555d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return C30138k.this.getCollectionLodgingCarouselUseCase.m73586a(this.f112557f, this.f112558g);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<CollectionLodgingCarouselComponentLoadQuery.Data>>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchComponent$job$1", m123675f = "MerchandisingViewModel.kt", m123676l = {244, 244}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112559d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends R>>>, Object> f112560e;

        /* renamed from: f */
        public final /* synthetic */ C30138k f112561f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EGResult<? extends R>, T> f112562g;

        /* renamed from: h */
        public final /* synthetic */ int f112563h;

        /* JADX INFO: Add missing generic type declarations: [R] */
        /* compiled from: MerchandisingViewModel.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, m122960d2 = {"<anonymous>", "", "R", "result", "Lcom/expedia/bookings/platformfeatures/result/EGResult;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchComponent$job$1$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: gh3.k$c$a */
        public static final class a<R> extends SuspendLambda implements Function2<EGResult<? extends R>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f112564d;

            /* renamed from: e */
            public /* synthetic */ Object f112565e;

            /* renamed from: f */
            public final /* synthetic */ C30138k f112566f;

            /* renamed from: g */
            public final /* synthetic */ Function1<EGResult<? extends R>, T> f112567g;

            /* renamed from: h */
            public final /* synthetic */ int f112568h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C30138k c30138k, Function1<? super EGResult<? extends R>, ? extends T> function1, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f112566f = c30138k;
                this.f112567g = function1;
                this.f112568h = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f112566f, this.f112567g, this.f112568h, continuation);
                aVar.f112565e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(EGResult<? extends R> eGResult, Continuation<? super Unit> continuation) {
                return ((a) create(eGResult, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f112564d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f112566f.m89925j4((InterfaceC85419a) this.f112567g.invoke((EGResult) this.f112565e), this.f112568h);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends R>>>, ? extends Object> function1, C30138k c30138k, Function1<? super EGResult<? extends R>, ? extends T> function12, int i14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f112560e = function1;
            this.f112561f = c30138k;
            this.f112562g = function12;
            this.f112563h = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f112560e, this.f112561f, this.f112562g, this.f112563h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (aw3.C5608k.m25696k((aw3.InterfaceC5604i) r8, r1, r7) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f112559d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r8)
                goto L43
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                kotlin.ResultKt.m122984b(r8)
                goto L2c
            L1e:
                kotlin.ResultKt.m122984b(r8)
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super aw3.i<? extends com.expedia.bookings.platformfeatures.result.EGResult<? extends R>>>, java.lang.Object> r8 = r7.f112560e
                r7.f112559d = r3
                java.lang.Object r8 = r8.invoke(r7)
                if (r8 != r0) goto L2c
                goto L42
            L2c:
                aw3.i r8 = (aw3.InterfaceC5604i) r8
                gh3.k$c$a r1 = new gh3.k$c$a
                gh3.k r3 = r7.f112561f
                kotlin.jvm.functions.Function1<com.expedia.bookings.platformfeatures.result.EGResult<? extends R>, T> r4 = r7.f112562g
                int r5 = r7.f112563h
                r6 = 0
                r1.<init>(r3, r4, r5, r6)
                r7.f112559d = r2
                java.lang.Object r7 = aw3.C5608k.m25696k(r8, r1, r7)
                if (r7 != r0) goto L43
            L42:
                return r0
            L43:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: gh3.C30138k.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lbu/b$e;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchDiscoveryFlightModule$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$d */
    public static final class d extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends DiscoveryFlightCollectionQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112569d;

        /* renamed from: f */
        public final /* synthetic */ String f112571f;

        /* renamed from: g */
        public final /* synthetic */ CollectionCarouselConfig f112572g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, CollectionCarouselConfig collectionCarouselConfig, Continuation<? super d> continuation) {
            super(1, continuation);
            this.f112571f = str;
            this.f112572g = collectionCarouselConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new d(this.f112571f, this.f112572g, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends DiscoveryFlightCollectionQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<DiscoveryFlightCollectionQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112569d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return C30138k.this.getDiscoveryFlightModuleUseCase.m73587a(this.f112571f, this.f112572g);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<DiscoveryFlightCollectionQuery.Data>>> continuation) {
            return ((d) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lbu/c$e;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchDiscoveryPackageModule$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$e */
    public static final class e extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends DiscoveryPackageCollectionQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112573d;

        /* renamed from: f */
        public final /* synthetic */ String f112575f;

        /* renamed from: g */
        public final /* synthetic */ CollectionCarouselConfig f112576g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, CollectionCarouselConfig collectionCarouselConfig, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f112575f = str;
            this.f112576g = collectionCarouselConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new e(this.f112575f, this.f112576g, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends DiscoveryPackageCollectionQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<DiscoveryPackageCollectionQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112573d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return C30138k.this.getDiscoveryPackageModuleUseCase.m73588a(this.f112575f, this.f112576g);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<DiscoveryPackageCollectionQuery.Data>>> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "La40/a$e;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchSignInButton$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$f */
    public static final class f extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112577d;

        /* renamed from: f */
        public final /* synthetic */ String f112579f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f112579f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new f(this.f112579f, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112577d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24799e c24799e = C30138k.this.getTravelContentTextUseCase;
            String str = this.f112579f;
            MerchandisingNavigationArgs merchandisingNavigationArgs = C30138k.this.merchandisingNavigationArgs;
            return c24799e.m73594a(str, merchandisingNavigationArgs != null ? merchandisingNavigationArgs.getCampaignName() : null);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>> continuation) {
            return ((f) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchTemplate$2", m123675f = "MerchandisingViewModel.kt", m123676l = {128}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f112580d;

        /* compiled from: MerchandisingViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gh3.k$g$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C30138k f112582d;

            public a(C30138k c30138k) {
                this.f112582d = c30138k;
            }

            /* renamed from: c */
            public static final MerchandisingScreenState m89927c(C30138k c30138k, EGResult eGResult, MerchandisingScreenState updateState) {
                Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
                return updateState.m28564a(c30138k.networkConnectivity.hasInternetCapability(), eGResult);
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(final EGResult<? extends List<? extends InterfaceC85419a>> eGResult, Continuation<? super Unit> continuation) {
                final C30138k c30138k = this.f112582d;
                c30138k.m89924i4(new Function1() { // from class: gh3.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30138k.g.a.m89927c(c30138k, eGResult, (MerchandisingScreenState) obj);
                    }
                });
                if (eGResult instanceof EGResult.Success) {
                    C30138k c30138k2 = this.f112582d;
                    C1009b c1009b = c30138k2.merchandisingKeyComponents;
                    EGResult.Success success = (EGResult.Success) eGResult;
                    Iterable iterable = (Iterable) success.getData();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
                    Iterator<T> it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InterfaceC85419a) it.next()).getComponentId());
                    }
                    c30138k2.componentsListIds = c1009b.m3112b(arrayList);
                    this.f112582d.rumPerformanceTracker.trackEvent(new ViewUpdate(ScreenId.MERCHANDISING.getId(), this.f112582d.componentsListIds, null, 4, null));
                    this.f112582d.m89914S3((List) success.getData());
                }
                return Unit.f159932a;
            }
        }

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C30138k.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f112580d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC72640c0 interfaceC72640c0 = C30138k.this.rumPerformanceTracker;
                ScreenId screenId = ScreenId.MERCHANDISING;
                interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), C41063f.m123527n(), null, 8, null));
                MerchandisingNavigationArgs merchandisingNavigationArgs = C30138k.this.merchandisingNavigationArgs;
                if (merchandisingNavigationArgs != null) {
                    C30138k c30138k = C30138k.this;
                    if (!StringsKt.m130339n0(merchandisingNavigationArgs.getDeeplinkURL())) {
                        InterfaceC5604i<EGResult<List<InterfaceC85419a>>> interfaceC5604iM73591c = c30138k.getMerchandisingComponentsUseCase.m73591c(merchandisingNavigationArgs);
                        a aVar = new a(c30138k);
                        this.f112580d = 1;
                        if (interfaceC5604iM73591c.collect(aVar, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        c30138k.m89921f4(new IllegalStateException("Deeplink URL is null"));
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "La40/a$e;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchTravelContentExperienceCard$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$h */
    public static final class h extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112583d;

        /* renamed from: f */
        public final /* synthetic */ String f112585f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, Continuation<? super h> continuation) {
            super(1, continuation);
            this.f112585f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new h(this.f112585f, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112583d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24799e c24799e = C30138k.this.getTravelContentTextUseCase;
            String str = this.f112585f;
            MerchandisingNavigationArgs merchandisingNavigationArgs = C30138k.this.merchandisingNavigationArgs;
            return c24799e.m73594a(str, merchandisingNavigationArgs != null ? merchandisingNavigationArgs.getCampaignName() : null);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>> continuation) {
            return ((h) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "La40/a$e;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchTravelContentHeroBanner$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$i */
    public static final class i extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112586d;

        /* renamed from: f */
        public final /* synthetic */ String f112588f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, Continuation<? super i> continuation) {
            super(1, continuation);
            this.f112588f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new i(this.f112588f, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112586d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24799e c24799e = C30138k.this.getTravelContentTextUseCase;
            String str = this.f112588f;
            MerchandisingNavigationArgs merchandisingNavigationArgs = C30138k.this.merchandisingNavigationArgs;
            return c24799e.m73594a(str, merchandisingNavigationArgs != null ? merchandisingNavigationArgs.getCampaignName() : null);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>> continuation) {
            return ((i) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "La40/a$e;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.merchandising.viewmodel.MerchandisingViewModelImpl$fetchTravelContentText$1", m123675f = "MerchandisingViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gh3.k$j */
    public static final class j extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>>, Object> {

        /* renamed from: d */
        public int f112589d;

        /* renamed from: f */
        public final /* synthetic */ String f112591f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, Continuation<? super j> continuation) {
            super(1, continuation);
            this.f112591f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C30138k.this.new j(this.f112591f, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends TravelContentTextQuery.Data>>> continuation) {
            return invoke2((Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f112589d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C24799e c24799e = C30138k.this.getTravelContentTextUseCase;
            String str = this.f112591f;
            MerchandisingNavigationArgs merchandisingNavigationArgs = C30138k.this.merchandisingNavigationArgs;
            return c24799e.m73594a(str, merchandisingNavigationArgs != null ? merchandisingNavigationArgs.getCampaignName() : null);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super InterfaceC5604i<? extends EGResult<TravelContentTextQuery.Data>>> continuation) {
            return ((j) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh3.k$k */
    public static final class k<T> implements InterfaceC88517g {
        public k() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(C80845m<Boolean> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C30138k.this.fetchTemplate();
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh3.k$l */
    public static final class l<T> implements InterfaceC88517g {

        /* renamed from: d */
        public static final l<T> f112593d = new l<>();

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }
    }

    /* compiled from: MerchandisingViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh3.k$m */
    public static final class m<T> implements InterfaceC88517g {
        public m() {
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C30138k.this.m89921f4(it);
        }
    }

    public C30138k(@NotNull C4135s0 savedStateHandle, @NotNull C24796b getDiscoveryFlightModuleUseCase, @NotNull C24797c getDiscoveryPackageModuleUseCase, @NotNull C24798d getMerchandisingComponentsUseCase, @NotNull C24795a getCollectionLodgingCarouselUseCase, @NotNull C24799e getTravelContentTextUseCase, @NotNull InterfaceC72640c0 rumPerformanceTracker, @NotNull C1009b merchandisingKeyComponents, @NotNull NetworkConnectivity networkConnectivity, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull C77766a merchandisingProductSelectorItemFactory, @NotNull AbstractC84087k0 ioDispatcher, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y ioScheduler) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(getDiscoveryFlightModuleUseCase, "getDiscoveryFlightModuleUseCase");
        Intrinsics.checkNotNullParameter(getDiscoveryPackageModuleUseCase, "getDiscoveryPackageModuleUseCase");
        Intrinsics.checkNotNullParameter(getMerchandisingComponentsUseCase, "getMerchandisingComponentsUseCase");
        Intrinsics.checkNotNullParameter(getCollectionLodgingCarouselUseCase, "getCollectionLodgingCarouselUseCase");
        Intrinsics.checkNotNullParameter(getTravelContentTextUseCase, "getTravelContentTextUseCase");
        Intrinsics.checkNotNullParameter(rumPerformanceTracker, "rumPerformanceTracker");
        Intrinsics.checkNotNullParameter(merchandisingKeyComponents, "merchandisingKeyComponents");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(merchandisingProductSelectorItemFactory, "merchandisingProductSelectorItemFactory");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(ioScheduler, "ioScheduler");
        this.getDiscoveryFlightModuleUseCase = getDiscoveryFlightModuleUseCase;
        this.getDiscoveryPackageModuleUseCase = getDiscoveryPackageModuleUseCase;
        this.getMerchandisingComponentsUseCase = getMerchandisingComponentsUseCase;
        this.getCollectionLodgingCarouselUseCase = getCollectionLodgingCarouselUseCase;
        this.getTravelContentTextUseCase = getTravelContentTextUseCase;
        this.rumPerformanceTracker = rumPerformanceTracker;
        this.merchandisingKeyComponents = merchandisingKeyComponents;
        this.networkConnectivity = networkConnectivity;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.merchandisingProductSelectorItemFactory = merchandisingProductSelectorItemFactory;
        this.ioDispatcher = ioDispatcher;
        this.ioScheduler = ioScheduler;
        InterfaceC5597e0<MerchandisingScreenState> interfaceC5597e0M25784a = C5629u0.m25784a(new MerchandisingScreenState(false, null, 3, null));
        this._state = interfaceC5597e0M25784a;
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
        this.disposables = new C83961b();
        this.componentJobs = new ArrayList();
        this.componentsListIds = C41063f.m123527n();
        String str = (String) savedStateHandle.m18773g("merchandisingDeeplinkURL");
        this.merchandisingNavigationArgs = new MerchandisingNavigationArgs(str == null ? "" : str, (String) savedStateHandle.m18773g("merchandisingCampaign"), BoolExtensionsKt.orTrue((Boolean) savedStateHandle.m18773g("navigateToHomeScreenOnBack")));
        m89923h4();
        fetchTemplate();
    }

    /* renamed from: O3 */
    public static final InterfaceC85419a.CollectionLodgingCarousel m89890O3(String str, String str2, CollectionCarouselConfig collectionCarouselConfig, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.CollectionLodgingCarousel(null, str, str2, collectionCarouselConfig, EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: Q3 */
    public static final InterfaceC85419a.CollectionLodgingList m89891Q3(String str, String str2, CollectionCarouselConfig collectionCarouselConfig, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.CollectionLodgingList(null, str, str2, collectionCarouselConfig, EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: U3 */
    public static final InterfaceC85419a.DiscoveryFlightModule m89892U3(String str, String str2, CollectionCarouselConfig collectionCarouselConfig, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.DiscoveryFlightModule(null, str, str2, collectionCarouselConfig, EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: W3 */
    public static final InterfaceC85419a.DiscoveryPackageModule m89893W3(String str, String str2, CollectionCarouselConfig collectionCarouselConfig, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.DiscoveryPackageModule(null, str, str2, collectionCarouselConfig, EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: Y3 */
    public static final InterfaceC85419a.SignInButton m89894Y3(String str, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.SignInButton(null, str, EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: a4 */
    public static final InterfaceC85419a.TravelContentExperienceCard m89895a4(String str, EnumC83959j enumC83959j, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.TravelContentExperienceCard(null, str, enumC83959j, EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: c4 */
    public static final InterfaceC85419a.TravelContentHeroBanner m89896c4(String str, String str2, C30138k c30138k, EGResult result) {
        TravelContentTextQuery.TravelExperienceManagerContent travelExperienceManagerContent;
        TravelContentTextQuery.EditorialComponent editorialComponent;
        TravelContentTextQuery.Content content;
        TravelContentTextQuery.OnEMRichTextMediaActions onEMRichTextMediaActions;
        List<TravelContentTextQuery.ClickAction> listM657c;
        TravelContentTextQuery.ClickAction clickAction;
        TextClickActions textClickActions;
        TextClickActions.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(result, "result");
        TravelContentTextQuery.Data data = (TravelContentTextQuery.Data) result.getData();
        return new InterfaceC85419a.TravelContentHeroBanner(null, str, str2, BoolExtensionsKt.orFalse(((data == null || (travelExperienceManagerContent = data.getTravelExperienceManagerContent()) == null || (editorialComponent = travelExperienceManagerContent.getEditorialComponent()) == null || (content = editorialComponent.getContent()) == null || (onEMRichTextMediaActions = content.getOnEMRichTextMediaActions()) == null || (listM657c = onEMRichTextMediaActions.m657c()) == null || (clickAction = (TravelContentTextQuery.ClickAction) CollectionsKt.firstOrNull(listM657c)) == null || (textClickActions = clickAction.getTextClickActions()) == null || (action = textClickActions.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue()) != null ? Boolean.valueOf(!c30138k.m89922g4(r0)) : null), EGResultExtensionsKt.toSharedUIEGResult(result), 1, null);
    }

    /* renamed from: e4 */
    public static final InterfaceC85419a.TravelContentText m89897e4(String str, EnumC7011i enumC7011i, EGResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new InterfaceC85419a.TravelContentText(null, str, EGResultExtensionsKt.toSharedUIEGResult(result), enumC7011i, 1, null);
    }

    /* renamed from: k4 */
    public static final MerchandisingScreenState m89898k4(int i14, InterfaceC85419a interfaceC85419a, MerchandisingScreenState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        List<InterfaceC85419a> data = updateState.m28565c().getData();
        if (data != null) {
            List listT1 = CollectionsKt.m123358t1(data);
            listT1.set(i14, interfaceC85419a);
            MerchandisingScreenState merchandisingScreenStateM28563b = MerchandisingScreenState.m28563b(updateState, false, new EGResult.Success(listT1), 1, null);
            if (merchandisingScreenStateM28563b != null) {
                return merchandisingScreenStateM28563b;
            }
        }
        return MerchandisingScreenState.m28563b(updateState, false, new EGResult.Error(null, new IllegalStateException("Components list is null")), 1, null);
    }

    @Override // gh3.InterfaceC30128a
    /* renamed from: I1 */
    public void mo89876I1(@NotNull InterfaceC75622c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC75622c.j) {
            fetchTemplate();
        }
    }

    /* renamed from: N3 */
    public final void m89911N3(int index, final String id4, final String pageName, final CollectionCarouselConfig config) {
        m89913R3(index, new a(id4, config, null), new Function1() { // from class: gh3.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89890O3(pageName, id4, config, (EGResult) obj);
            }
        });
    }

    /* renamed from: P3 */
    public final void m89912P3(int index, final String id4, final String pageName, final CollectionCarouselConfig config) {
        m89913R3(index, new b(id4, config, null), new Function1() { // from class: gh3.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89891Q3(pageName, id4, config, (EGResult) obj);
            }
        });
    }

    /* renamed from: R3 */
    public final <T extends InterfaceC85419a, R> void m89913R3(int index, Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends R>>>, ? extends Object> fetchFunction, Function1<? super EGResult<? extends R>, ? extends T> createComponent) {
        this.componentJobs.add(C84086k.m264625d(C4089e1.m18680a(this), this.ioDispatcher.plus(C84137w2.m264752b(null, 1, null)), null, new c(fetchFunction, this, createComponent, index, null), 2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S3 */
    public final void m89914S3(List<? extends InterfaceC85419a> components) {
        int i14 = 0;
        for (Object obj : components) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            InterfaceC85419a interfaceC85419a = (InterfaceC85419a) obj;
            if (interfaceC85419a instanceof InterfaceC85419a.CollectionLodgingCarousel) {
                InterfaceC85419a.CollectionLodgingCarousel collectionLodgingCarousel = (InterfaceC85419a.CollectionLodgingCarousel) interfaceC85419a;
                m89911N3(i14, collectionLodgingCarousel.getId(), collectionLodgingCarousel.getPageName(), collectionLodgingCarousel.getConfig());
            } else if (interfaceC85419a instanceof InterfaceC85419a.CollectionLodgingList) {
                InterfaceC85419a.CollectionLodgingList collectionLodgingList = (InterfaceC85419a.CollectionLodgingList) interfaceC85419a;
                m89912P3(i14, collectionLodgingList.getId(), collectionLodgingList.getPageName(), collectionLodgingList.getConfig());
            } else if (interfaceC85419a instanceof InterfaceC85419a.DiscoveryFlightModule) {
                InterfaceC85419a.DiscoveryFlightModule discoveryFlightModule = (InterfaceC85419a.DiscoveryFlightModule) interfaceC85419a;
                m89915T3(i14, discoveryFlightModule.getId(), discoveryFlightModule.getPageName(), discoveryFlightModule.getConfig());
            } else if (interfaceC85419a instanceof InterfaceC85419a.DiscoveryPackageModule) {
                InterfaceC85419a.DiscoveryPackageModule discoveryPackageModule = (InterfaceC85419a.DiscoveryPackageModule) interfaceC85419a;
                m89916V3(i14, discoveryPackageModule.getId(), discoveryPackageModule.getPageName(), discoveryPackageModule.getConfig());
            } else if (interfaceC85419a instanceof InterfaceC85419a.TravelContentText) {
                InterfaceC85419a.TravelContentText travelContentText = (InterfaceC85419a.TravelContentText) interfaceC85419a;
                m89920d4(i14, travelContentText.getContentTopic(), travelContentText.getStyle());
            } else if (interfaceC85419a instanceof InterfaceC85419a.TravelContentHeroBanner) {
                InterfaceC85419a.TravelContentHeroBanner travelContentHeroBanner = (InterfaceC85419a.TravelContentHeroBanner) interfaceC85419a;
                m89919b4(i14, travelContentHeroBanner.getPageName(), travelContentHeroBanner.getContentTopic());
            } else if (interfaceC85419a instanceof InterfaceC85419a.TravelContentExperienceCard) {
                InterfaceC85419a.TravelContentExperienceCard travelContentExperienceCard = (InterfaceC85419a.TravelContentExperienceCard) interfaceC85419a;
                m89918Z3(i14, travelContentExperienceCard.getContentTopic(), travelContentExperienceCard.getStyle());
            } else if (interfaceC85419a instanceof InterfaceC85419a.SignInButton) {
                m89917X3(i14, ((InterfaceC85419a.SignInButton) interfaceC85419a).getContentTopic());
            } else if (interfaceC85419a instanceof InterfaceC85419a.LobSelector) {
                String str = null;
                m89925j4(new InterfaceC85419a.LobSelector(str, this.merchandisingProductSelectorItemFactory.m243900a(true), 1, 0 == true ? 1 : 0), i14);
            }
            i14 = i15;
        }
    }

    /* renamed from: T3 */
    public final void m89915T3(int index, final String id4, final String pageName, final CollectionCarouselConfig config) {
        m89913R3(index, new d(id4, config, null), new Function1() { // from class: gh3.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89892U3(pageName, id4, config, (EGResult) obj);
            }
        });
    }

    /* renamed from: V3 */
    public final void m89916V3(int index, final String id4, final String pageName, final CollectionCarouselConfig config) {
        m89913R3(index, new e(id4, config, null), new Function1() { // from class: gh3.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89893W3(pageName, id4, config, (EGResult) obj);
            }
        });
    }

    /* renamed from: X3 */
    public final void m89917X3(int index, final String contentTopic) {
        m89913R3(index, new f(contentTopic, null), new Function1() { // from class: gh3.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89894Y3(contentTopic, (EGResult) obj);
            }
        });
    }

    /* renamed from: Z3 */
    public final void m89918Z3(int index, final String contentTopic, final EnumC83959j style) {
        m89913R3(index, new h(contentTopic, null), new Function1() { // from class: gh3.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89895a4(contentTopic, style, (EGResult) obj);
            }
        });
    }

    /* renamed from: b4 */
    public final void m89919b4(int index, final String pageName, final String contentTopic) {
        m89913R3(index, new i(contentTopic, null), new Function1() { // from class: gh3.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89896c4(pageName, contentTopic, this, (EGResult) obj);
            }
        });
    }

    /* renamed from: d4 */
    public final void m89920d4(int index, final String contentTopic, final EnumC7011i style) {
        m89913R3(index, new j(contentTopic, null), new Function1() { // from class: gh3.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89897e4(contentTopic, style, (EGResult) obj);
            }
        });
    }

    /* renamed from: f4 */
    public final void m89921f4(Throwable error) {
        MerchandisingScreenState value;
        InterfaceC5597e0<MerchandisingScreenState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, MerchandisingScreenState.m28563b(value, false, new EGResult.Error(null, error), 1, null)));
    }

    public final void fetchTemplate() {
        Iterator<T> it = this.componentJobs.iterator();
        while (it.hasNext()) {
            InterfaceC84046b2.a.m264439a((InterfaceC84046b2) it.next(), null, 1, null);
        }
        this.componentJobs.clear();
        InterfaceC84046b2 interfaceC84046b2 = this.fetchTemplateJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.fetchTemplateJob = C84086k.m264625d(C4089e1.m18680a(this), this.ioDispatcher, null, new g(null), 2, null);
    }

    /* renamed from: g4 */
    public final boolean m89922g4(String str) {
        MerchandisingNavigationArgs merchandisingNavigationArgs = this.merchandisingNavigationArgs;
        String deeplinkURL = merchandisingNavigationArgs != null ? merchandisingNavigationArgs.getDeeplinkURL() : null;
        if (deeplinkURL == null) {
            deeplinkURL = "";
        }
        return StringsKt.m130301U(str, deeplinkURL, false, 2, null);
    }

    @Override // gh3.InterfaceC30128a
    @NotNull
    public InterfaceC5625s0<MerchandisingScreenState> getState() {
        return this.state;
    }

    /* renamed from: h4 */
    public final void m89923h4() {
        this.disposables.m264282e();
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().doOnEach(new k()).subscribeOn(this.ioScheduler).subscribe(l.f112593d, new m());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        this.disposables.mo25118a(interfaceC83962cSubscribe);
    }

    /* renamed from: i4 */
    public final void m89924i4(Function1<? super MerchandisingScreenState, MerchandisingScreenState> reduce) {
        MerchandisingScreenState value;
        InterfaceC5597e0<MerchandisingScreenState> interfaceC5597e0 = this._state;
        do {
            value = interfaceC5597e0.getValue();
        } while (!interfaceC5597e0.compareAndSet(value, reduce.invoke(value)));
    }

    /* renamed from: j4 */
    public final void m89925j4(final InterfaceC85419a interfaceC85419a, final int i14) {
        m89924i4(new Function1() { // from class: gh3.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30138k.m89898k4(i14, interfaceC85419a, (MerchandisingScreenState) obj);
            }
        });
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.disposables.m264282e();
        Iterator<T> it = this.componentJobs.iterator();
        while (it.hasNext()) {
            InterfaceC84046b2.a.m264439a((InterfaceC84046b2) it.next(), null, 1, null);
        }
        this.componentJobs.clear();
        InterfaceC84046b2 interfaceC84046b2 = this.fetchTemplateJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.fetchTemplateJob = null;
    }
}
