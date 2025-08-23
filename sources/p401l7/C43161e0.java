package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;
import p401l7.AbstractC43192u;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88764w;

/* compiled from: PageFetcher.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0003\u001f!#B^\u0012(\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011JI\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00190\u0018*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR9\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010,0\u00188\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m122960d2 = {"Ll7/e0;", "", "Key", "Value", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Ll7/n0;", "pagingSourceFactory", "initialKey", "Ll7/k0;", "config", "Ll7/p0;", "remoteMediator", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ll7/k0;Ll7/p0;)V", "", "l", "()V", "k", "Ll7/f0;", "Lxv3/b2;", "job", "Ll7/q0;", "accessor", "Law3/i;", "Ll7/d0;", "j", "(Ll7/f0;Lxv3/b2;Ll7/q0;)Law3/i;", "previousPagingSource", "h", "(Ll7/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/k0;", "Ll7/h;", "", "d", "Ll7/h;", "refreshEvents", "e", "retryEvents", "Ll7/l0;", PhoneLaunchActivity.TAG, "Law3/i;", "i", "()Law3/i;", CancelUrlParams.flow, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.e0 */
/* loaded from: classes12.dex */
public final class C43161e0<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Continuation<? super AbstractC43179n0<Key, Value>>, Object> pagingSourceFactory;

    /* renamed from: b, reason: from kotlin metadata */
    public final Key initialKey;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C43173k0 config;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C43166h<Boolean> refreshEvents;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C43166h<Unit> retryEvents;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<C43175l0<Value>> flow;

    /* compiled from: PageFetcher.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ll7/e0$a;", "", "Key", "Value", "Ll7/f0;", "snapshot", "Ll7/o0;", "state", "Lxv3/b2;", "job", "<init>", "(Ll7/f0;Ll7/o0;Lxv3/b2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/f0;", "b", "()Ll7/f0;", "Ll7/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll7/o0;", "Lxv3/b2;", "()Lxv3/b2;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.e0$a */
    public static final class a<Key, Value> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C43163f0<Key, Value> snapshot;

        /* renamed from: b, reason: from kotlin metadata */
        public final PagingState<Key, Value> state;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84046b2 job;

        public a(@NotNull C43163f0<Key, Value> snapshot, PagingState<Key, Value> pagingState, @NotNull InterfaceC84046b2 job) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            Intrinsics.checkNotNullParameter(job, "job");
            this.snapshot = snapshot;
            this.state = pagingState;
            this.job = job;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC84046b2 getJob() {
            return this.job;
        }

        @NotNull
        /* renamed from: b */
        public final C43163f0<Key, Value> m136123b() {
            return this.snapshot;
        }

        /* renamed from: c */
        public final PagingState<Key, Value> m136124c() {
            return this.state;
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B\u001d\u0012\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ll7/e0$b;", "", "Key", "Value", "Ll7/q;", "Ll7/f0;", "pageFetcherSnapshot", "<init>", "(Ll7/e0;Ll7/f0;)V", "Ll7/a1;", "viewportHint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/a1;)V", "Ll7/f0;", "getPageFetcherSnapshot$paging_common", "()Ll7/f0;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.e0$b */
    public final class b<Key, Value> implements InterfaceC43184q {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C43163f0<Key, Value> pageFetcherSnapshot;

        /* renamed from: b */
        public final /* synthetic */ C43161e0<Key, Value> f172227b;

        public b(@NotNull C43161e0 c43161e0, C43163f0<Key, Value> pageFetcherSnapshot) {
            Intrinsics.checkNotNullParameter(pageFetcherSnapshot, "pageFetcherSnapshot");
            this.f172227b = c43161e0;
            this.pageFetcherSnapshot = pageFetcherSnapshot;
        }

        @Override // p401l7.InterfaceC43184q
        /* renamed from: a */
        public void mo136125a(@NotNull AbstractC43153a1 viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
            this.pageFetcherSnapshot.m136153o(viewportHint);
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ll7/e0$c;", "Ll7/y0;", "Ll7/h;", "", "retryEventBus", "<init>", "(Ll7/e0;Ll7/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/h;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.e0$c */
    public final class c implements InterfaceC43201y0 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C43166h<Unit> retryEventBus;

        /* renamed from: b */
        public final /* synthetic */ C43161e0<Key, Value> f172229b;

        public c(@NotNull C43161e0 c43161e0, C43166h<Unit> retryEventBus) {
            Intrinsics.checkNotNullParameter(retryEventBus, "retryEventBus");
            this.f172229b = c43161e0;
            this.retryEventBus = retryEventBus;
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/t0;", "Ll7/l0;", "", "<anonymous>", "(Ll7/t0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcher$flow$1", m123675f = "PageFetcher.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.e0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC43191t0<C43175l0<Value>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172230d;

        /* renamed from: e */
        public /* synthetic */ Object f172231e;

        /* renamed from: f */
        public final /* synthetic */ C43161e0<Key, Value> f172232f;

        /* compiled from: PageFetcher.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcher$flow$1$1", m123675f = "PageFetcher.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE, Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
        /* renamed from: l7.e0$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super Boolean>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172233d;

            /* renamed from: e */
            public /* synthetic */ Object f172234e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC43185q0<Key, Value> f172235f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC43185q0<Key, Value> interfaceC43185q0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f172235f = interfaceC43185q0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f172235f, continuation);
                aVar.f172234e = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
            
                if (r1.emit(r7, r6) != r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
            
                return r0;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f172233d
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    kotlin.ResultKt.m122984b(r7)
                    goto L53
                L13:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1b:
                    java.lang.Object r1 = r6.f172234e
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    kotlin.ResultKt.m122984b(r7)
                    goto L3a
                L23:
                    kotlin.ResultKt.m122984b(r7)
                    java.lang.Object r7 = r6.f172234e
                    r1 = r7
                    aw3.j r1 = (aw3.InterfaceC5606j) r1
                    l7.q0<Key, Value> r7 = r6.f172235f
                    if (r7 == 0) goto L3d
                    r6.f172234e = r1
                    r6.f172233d = r4
                    java.lang.Object r7 = r7.m136318a(r6)
                    if (r7 != r0) goto L3a
                    goto L52
                L3a:
                    l7.p0$a r7 = (p401l7.AbstractC43183p0.a) r7
                    goto L3e
                L3d:
                    r7 = r2
                L3e:
                    l7.p0$a r5 = p401l7.AbstractC43183p0.a.LAUNCH_INITIAL_REFRESH
                    if (r7 != r5) goto L43
                    goto L44
                L43:
                    r4 = 0
                L44:
                    java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r4)
                    r6.f172234e = r2
                    r6.f172233d = r3
                    java.lang.Object r6 = r1.emit(r7, r6)
                    if (r6 != r0) goto L53
                L52:
                    return r0
                L53:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43161e0.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* compiled from: PageFetcher.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "Key", "Value", "Ll7/e0$a;", "previousGeneration", "", "triggerRemoteRefresh", "<anonymous>", "(Ll7/e0$a;Z)Ll7/e0$a;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcher$flow$1$2", m123675f = "PageFetcher.kt", m123676l = {73, 77}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: l7.e0$d$b */
        public static final class b extends SuspendLambda implements Function3<a<Key, Value>, Boolean, Continuation<? super a<Key, Value>>, Object> {

            /* renamed from: d */
            public Object f172236d;

            /* renamed from: e */
            public int f172237e;

            /* renamed from: f */
            public /* synthetic */ Object f172238f;

            /* renamed from: g */
            public /* synthetic */ boolean f172239g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC43185q0<Key, Value> f172240h;

            /* renamed from: i */
            public final /* synthetic */ C43161e0<Key, Value> f172241i;

            /* compiled from: PageFetcher.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: l7.e0$d$b$a */
            public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
                public a(Object obj) {
                    super(0, obj, C43161e0.class, "refresh", "refresh()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((C43161e0) this.receiver).m136121l();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC43185q0<Key, Value> interfaceC43185q0, C43161e0<Key, Value> c43161e0, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f172240h = interfaceC43185q0;
                this.f172241i = c43161e0;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Boolean bool, Object obj2) {
                return m136127m((a) obj, bool.booleanValue(), (Continuation) obj2);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x008c A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
                /*
                    Method dump skipped, instructions count: 316
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43161e0.d.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: m */
            public final Object m136127m(a<Key, Value> aVar, boolean z14, Continuation<? super a<Key, Value>> continuation) {
                b bVar = new b(this.f172240h, this.f172241i, continuation);
                bVar.f172238f = aVar;
                bVar.f172239g = z14;
                return bVar.invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: PageFetcher.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/d0;", "it", "", "<anonymous>", "(Ll7/d0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", m123675f = "PageFetcher.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: l7.e0$d$c */
        public static final class c extends SuspendLambda implements Function2<AbstractC43159d0<Value>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172242d;

            /* renamed from: e */
            public /* synthetic */ Object f172243e;

            public c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(continuation);
                cVar.f172243e = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f172242d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC43159d0 abstractC43159d0 = (AbstractC43159d0) this.f172243e;
                InterfaceC43198x interfaceC43198xM136366a = C43200y.m136366a();
                if (interfaceC43198xM136366a != null && interfaceC43198xM136366a.mo136360b(2)) {
                    interfaceC43198xM136366a.mo136359a(2, "Sent " + abstractC43159d0, null);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull AbstractC43159d0<Value> abstractC43159d0, Continuation<? super Unit> continuation) {
                return ((c) create(abstractC43159d0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: PageFetcher.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l7.e0$d$d, reason: collision with other inner class name */
        public /* synthetic */ class C89909d implements InterfaceC5606j, FunctionAdapter {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC43191t0<C43175l0<Value>> f172244d;

            public C89909d(InterfaceC43191t0<C43175l0<Value>> interfaceC43191t0) {
                this.f172244d = interfaceC43191t0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull C43175l0<Value> c43175l0, @NotNull Continuation<? super Unit> continuation) {
                Object objMo136340t = this.f172244d.mo136340t(c43175l0, continuation);
                return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            @NotNull
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.f172244d, InterfaceC43191t0.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* compiled from: FlowExt.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, m122960d2 = {"T", "R", "Law3/j;", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", m123675f = "PageFetcher.kt", m123676l = {106}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: l7.e0$d$e */
        public static final class e extends SuspendLambda implements Function3<InterfaceC5606j<? super C43175l0<Value>>, a<Key, Value>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172245d;

            /* renamed from: e */
            public /* synthetic */ Object f172246e;

            /* renamed from: f */
            public /* synthetic */ Object f172247f;

            /* renamed from: g */
            public final /* synthetic */ C43161e0 f172248g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC43185q0 f172249h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Continuation continuation, C43161e0 c43161e0, InterfaceC43185q0 interfaceC43185q0) {
                super(3, continuation);
                this.f172248g = c43161e0;
                this.f172249h = interfaceC43185q0;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(@NotNull InterfaceC5606j<? super C43175l0<Value>> interfaceC5606j, a<Key, Value> aVar, Continuation<? super Unit> continuation) {
                e eVar = new e(continuation, this.f172248g, this.f172249h);
                eVar.f172246e = interfaceC5606j;
                eVar.f172247f = aVar;
                return eVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f172245d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f172246e;
                    a aVar = (a) this.f172247f;
                    InterfaceC5604i interfaceC5604iM25669T = C5608k.m25669T(this.f172248g.m136119j(aVar.m136123b(), aVar.getJob(), this.f172249h), new c(null));
                    C43161e0 c43161e0 = this.f172248g;
                    C43175l0 c43175l0 = new C43175l0(interfaceC5604iM25669T, new c(c43161e0, c43161e0.retryEvents), new b(this.f172248g, aVar.m136123b()), null, 8, null);
                    this.f172245d = 1;
                    if (interfaceC5606j.emit(c43175l0, this) == objM68194g) {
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC43183p0<Key, Value> abstractC43183p0, C43161e0<Key, Value> c43161e0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f172232f = c43161e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(null, this.f172232f, continuation);
            dVar.f172231e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172230d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC43191t0 interfaceC43191t0 = (InterfaceC43191t0) this.f172231e;
                InterfaceC5604i interfaceC5604iM136257d = C43176m.m136257d(C5608k.m25652C(C43176m.m136256c(C5608k.m25671V(this.f172232f.refreshEvents.m136178a(), new a(null, null)), null, new b(null, this.f172232f, null))), new e(null, this.f172232f, null));
                C89909d c89909d = new C89909d(interfaceC43191t0);
                this.f172230d = 1;
                if (interfaceC5604iM136257d.collect(c89909d, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC43191t0<C43175l0<Value>> interfaceC43191t0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC43191t0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.PageFetcher", m123675f = "PageFetcher.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "generateNewPagingSource")
    /* renamed from: l7.e0$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f172250d;

        /* renamed from: e */
        public Object f172251e;

        /* renamed from: f */
        public /* synthetic */ Object f172252f;

        /* renamed from: g */
        public final /* synthetic */ C43161e0<Key, Value> f172253g;

        /* renamed from: h */
        public int f172254h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C43161e0<Key, Value> c43161e0, Continuation<? super e> continuation) {
            super(continuation);
            this.f172253g = c43161e0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172252f = obj;
            this.f172254h |= Integer.MIN_VALUE;
            return this.f172253g.m136117h(null, this);
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.e0$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, C43161e0.class, "invalidate", "invalidate()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C43161e0) this.receiver).m136120k();
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.e0$g */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, C43161e0.class, "invalidate", "invalidate()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C43161e0) this.receiver).m136120k();
        }
    }

    /* compiled from: PageFetcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/t0;", "Ll7/d0;", "", "<anonymous>", "(Ll7/t0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcher$injectRemoteEvents$1", m123675f = "PageFetcher.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.e0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC43191t0<AbstractC43159d0<Value>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172255d;

        /* renamed from: e */
        public /* synthetic */ Object f172256e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC43185q0<Key, Value> f172257f;

        /* renamed from: g */
        public final /* synthetic */ C43163f0<Key, Value> f172258g;

        /* renamed from: h */
        public final /* synthetic */ C43155b0 f172259h;

        /* compiled from: PageFetcher.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/d0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/d0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: l7.e0$h$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC43191t0<AbstractC43159d0<Value>> f172260d;

            public a(InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0) {
                this.f172260d = interfaceC43191t0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull AbstractC43159d0<Value> abstractC43159d0, @NotNull Continuation<? super Unit> continuation) {
                Object objMo136340t = this.f172260d.mo136340t(abstractC43159d0, continuation);
                return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
            }
        }

        /* compiled from: FlowExt.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T1", "T2", "R", "Ll7/t0;", "", "<anonymous>", "(Ll7/t0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", m123675f = "PageFetcher.kt", m123676l = {162}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: l7.e0$h$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC43191t0<AbstractC43159d0<Value>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172261d;

            /* renamed from: e */
            public /* synthetic */ Object f172262e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5604i f172263f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC5604i f172264g;

            /* renamed from: h */
            public final /* synthetic */ C43155b0 f172265h;

            /* compiled from: FlowExt.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, m122960d2 = {"T1", "T2", "R", "t1", "t2", "Ll7/f;", "updateFrom", "", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", m123675f = "PageFetcher.kt", m123676l = {142}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: l7.e0$h$b$a */
            public static final class a extends SuspendLambda implements Function4<LoadStates, AbstractC43159d0<Value>, EnumC43162f, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f172266d;

                /* renamed from: e */
                public /* synthetic */ Object f172267e;

                /* renamed from: f */
                public /* synthetic */ Object f172268f;

                /* renamed from: g */
                public /* synthetic */ Object f172269g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC43191t0<AbstractC43159d0<Value>> f172270h;

                /* renamed from: i */
                public final /* synthetic */ C43155b0 f172271i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC43191t0 interfaceC43191t0, Continuation continuation, C43155b0 c43155b0) {
                    super(4, continuation);
                    this.f172271i = c43155b0;
                    this.f172270h = interfaceC43191t0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f172266d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Object obj2 = this.f172267e;
                        Object obj3 = this.f172268f;
                        EnumC43162f enumC43162f = (EnumC43162f) this.f172269g;
                        InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0 = this.f172270h;
                        Object cVar = (AbstractC43159d0) obj3;
                        LoadStates loadStates = (LoadStates) obj2;
                        if (enumC43162f == EnumC43162f.RECEIVER) {
                            cVar = new AbstractC43159d0.c(this.f172271i.m136080d(), loadStates);
                        } else if (cVar instanceof AbstractC43159d0.b) {
                            AbstractC43159d0.b bVar = (AbstractC43159d0.b) cVar;
                            this.f172271i.m136078b(bVar.getSourceLoadStates());
                            cVar = AbstractC43159d0.b.m136092c(bVar, null, null, 0, 0, bVar.getSourceLoadStates(), loadStates, 15, null);
                        } else if (cVar instanceof AbstractC43159d0.a) {
                            this.f172271i.m136079c(((AbstractC43159d0.a) cVar).getLoadType(), AbstractC43192u.NotLoading.INSTANCE.m136337b());
                        } else {
                            if (!(cVar instanceof AbstractC43159d0.c)) {
                                if (cVar instanceof AbstractC43159d0.d) {
                                    throw new IllegalStateException("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            AbstractC43159d0.c cVar2 = (AbstractC43159d0.c) cVar;
                            this.f172271i.m136078b(cVar2.getSource());
                            cVar = new AbstractC43159d0.c(cVar2.getSource(), loadStates);
                        }
                        this.f172266d = 1;
                        if (interfaceC43191t0.mo136340t(cVar, this) == objM68194g) {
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

                @Override // kotlin.jvm.functions.Function4
                /* renamed from: m, reason: merged with bridge method [inline-methods] */
                public final Object invoke(LoadStates loadStates, AbstractC43159d0<Value> abstractC43159d0, @NotNull EnumC43162f enumC43162f, Continuation<? super Unit> continuation) {
                    a aVar = new a(this.f172270h, continuation, this.f172271i);
                    aVar.f172267e = loadStates;
                    aVar.f172268f = abstractC43159d0;
                    aVar.f172269g = enumC43162f;
                    return aVar.invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: FlowExt.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T1", "T2", "R", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", m123675f = "FlowExt.kt", m123676l = {148}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: l7.e0$h$b$b, reason: collision with other inner class name */
            public static final class C89910b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f172272d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC43191t0<AbstractC43159d0<Value>> f172273e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC5604i f172274f;

                /* renamed from: g */
                public final /* synthetic */ AtomicInteger f172275g;

                /* renamed from: h */
                public final /* synthetic */ C43203z0 f172276h;

                /* renamed from: i */
                public final /* synthetic */ int f172277i;

                /* compiled from: FlowExt.kt */
                @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T1", "T2", "R", "", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
                @SourceDebugExtension
                /* renamed from: l7.e0$h$b$b$a */
                public static final class a<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ C43203z0 f172278d;

                    /* renamed from: e */
                    public final /* synthetic */ int f172279e;

                    /* compiled from: FlowExt.kt */
                    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: l7.e0$h$b$b$a$a, reason: collision with other inner class name */
                    public static final class C89911a extends ContinuationImpl {

                        /* renamed from: d */
                        public /* synthetic */ Object f172280d;

                        /* renamed from: e */
                        public int f172281e;

                        public C89911a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            this.f172280d = obj;
                            this.f172281e |= Integer.MIN_VALUE;
                            return a.this.emit(null, this);
                        }
                    }

                    public a(C43203z0 c43203z0, int i14) {
                        this.f172278d = c43203z0;
                        this.f172279e = i14;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
                    
                        if (xv3.C84077h3.m264599a(r0) == r1) goto L21;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // aw3.InterfaceC5606j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof p401l7.C43161e0.h.b.C89910b.a.C89911a
                            if (r0 == 0) goto L13
                            r0 = r7
                            l7.e0$h$b$b$a$a r0 = (p401l7.C43161e0.h.b.C89910b.a.C89911a) r0
                            int r1 = r0.f172281e
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.f172281e = r1
                            goto L18
                        L13:
                            l7.e0$h$b$b$a$a r0 = new l7.e0$h$b$b$a$a
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.f172280d
                            java.lang.Object r1 = du3.C23268a.m68194g()
                            int r2 = r0.f172281e
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L38
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            kotlin.ResultKt.m122984b(r7)
                            goto L51
                        L2c:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L34:
                            kotlin.ResultKt.m122984b(r7)
                            goto L48
                        L38:
                            kotlin.ResultKt.m122984b(r7)
                            l7.z0 r7 = r5.f172278d
                            int r5 = r5.f172279e
                            r0.f172281e = r4
                            java.lang.Object r5 = r7.m136373a(r5, r6, r0)
                            if (r5 != r1) goto L48
                            goto L50
                        L48:
                            r0.f172281e = r3
                            java.lang.Object r5 = xv3.C84077h3.m264599a(r0)
                            if (r5 != r1) goto L51
                        L50:
                            return r1
                        L51:
                            kotlin.Unit r5 = kotlin.Unit.f159932a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43161e0.h.b.C89910b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89910b(InterfaceC5604i interfaceC5604i, AtomicInteger atomicInteger, InterfaceC43191t0 interfaceC43191t0, C43203z0 c43203z0, int i14, Continuation continuation) {
                    super(2, continuation);
                    this.f172274f = interfaceC5604i;
                    this.f172275g = atomicInteger;
                    this.f172276h = c43203z0;
                    this.f172277i = i14;
                    this.f172273e = interfaceC43191t0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89910b(this.f172274f, this.f172275g, this.f172273e, this.f172276h, this.f172277i, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    AtomicInteger atomicInteger;
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f172272d;
                    try {
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC5604i interfaceC5604i = this.f172274f;
                            a aVar = new a(this.f172276h, this.f172277i);
                            this.f172272d = 1;
                            if (interfaceC5604i.collect(aVar, this) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            InterfaceC88764w.a.m278969a(this.f172273e, null, 1, null);
                        }
                        return Unit.f159932a;
                    } finally {
                        if (this.f172275g.decrementAndGet() == 0) {
                            InterfaceC88764w.a.m278969a(this.f172273e, null, 1, null);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89910b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: FlowExt.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T1", "T2", "R", "", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: l7.e0$h$b$c */
            public static final class c extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC84039a0 f172283d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(InterfaceC84039a0 interfaceC84039a0) {
                    super(0);
                    this.f172283d = interfaceC84039a0;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    InterfaceC84046b2.a.m264439a(this.f172283d, null, 1, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC5604i interfaceC5604i, InterfaceC5604i interfaceC5604i2, Continuation continuation, C43155b0 c43155b0) {
                super(2, continuation);
                this.f172263f = interfaceC5604i;
                this.f172264g = interfaceC5604i2;
                this.f172265h = c43155b0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f172263f, this.f172264g, continuation, this.f172265h);
                bVar.f172262e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f172261d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC43191t0 interfaceC43191t0 = (InterfaceC43191t0) this.f172262e;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    C43203z0 c43203z0 = new C43203z0(new a(interfaceC43191t0, null, this.f172265h));
                    InterfaceC84039a0 interfaceC84039a0M264499b = C84061e2.m264499b(null, 1, null);
                    int i15 = 0;
                    InterfaceC5604i[] interfaceC5604iArr = {this.f172263f, this.f172264g};
                    int i16 = 0;
                    while (i16 < 2) {
                        InterfaceC43191t0 interfaceC43191t02 = interfaceC43191t0;
                        interfaceC43191t0 = interfaceC43191t02;
                        C84086k.m264625d(interfaceC43191t0, interfaceC84039a0M264499b, null, new C89910b(interfaceC5604iArr[i16], atomicInteger, interfaceC43191t02, c43203z0, i15, null), 2, null);
                        i16++;
                        atomicInteger = atomicInteger;
                        i15++;
                        c43203z0 = c43203z0;
                    }
                    c cVar = new c(interfaceC84039a0M264499b);
                    this.f172261d = 1;
                    if (interfaceC43191t0.mo136332J(cVar, this) == objM68194g) {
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
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC43191t0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC43185q0<Key, Value> interfaceC43185q0, C43163f0<Key, Value> c43163f0, C43155b0 c43155b0, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f172257f = interfaceC43185q0;
            this.f172258g = c43163f0;
            this.f172259h = c43155b0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            h hVar = new h(this.f172257f, this.f172258g, this.f172259h, continuation);
            hVar.f172256e = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172255d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC43191t0 interfaceC43191t0 = (InterfaceC43191t0) this.f172256e;
                InterfaceC5604i interfaceC5604iM136328a = C43189s0.m136328a(new b(this.f172257f.getState(), this.f172258g.m136159u(), null, this.f172259h));
                a aVar = new a(interfaceC43191t0);
                this.f172255d = 1;
                if (interfaceC5604iM136328a.collect(aVar, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC43191t0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C43161e0(@NotNull Function1<? super Continuation<? super AbstractC43179n0<Key, Value>>, ? extends Object> pagingSourceFactory, Key key, @NotNull C43173k0 config, AbstractC43183p0<Key, Value> abstractC43183p0) {
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
        Intrinsics.checkNotNullParameter(config, "config");
        this.pagingSourceFactory = pagingSourceFactory;
        this.initialKey = key;
        this.config = config;
        this.refreshEvents = new C43166h<>(null, 1, null);
        this.retryEvents = new C43166h<>(null, 1, null);
        this.flow = C43189s0.m136328a(new d(abstractC43183p0, this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136117h(p401l7.AbstractC43179n0<Key, Value> r5, kotlin.coroutines.Continuation<? super p401l7.AbstractC43179n0<Key, Value>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p401l7.C43161e0.e
            if (r0 == 0) goto L13
            r0 = r6
            l7.e0$e r0 = (p401l7.C43161e0.e) r0
            int r1 = r0.f172254h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f172254h = r1
            goto L18
        L13:
            l7.e0$e r0 = new l7.e0$e
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f172252f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f172254h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.f172251e
            r5 = r4
            l7.n0 r5 = (p401l7.AbstractC43179n0) r5
            java.lang.Object r4 = r0.f172250d
            l7.e0 r4 = (p401l7.C43161e0) r4
            kotlin.ResultKt.m122984b(r6)
            goto L4c
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.m122984b(r6)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super l7.n0<Key, Value>>, java.lang.Object> r6 = r4.pagingSourceFactory
            r0.f172250d = r4
            r0.f172251e = r5
            r0.f172254h = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            l7.n0 r6 = (p401l7.AbstractC43179n0) r6
            boolean r0 = r6 instanceof p401l7.C43190t
            if (r0 == 0) goto L5c
            r0 = r6
            l7.t r0 = (p401l7.C43190t) r0
            l7.k0 r1 = r4.config
            int r1 = r1.pageSize
            r0.m136331c(r1)
        L5c:
            if (r6 == r5) goto L98
            l7.e0$f r0 = new l7.e0$f
            r0.<init>(r4)
            r6.registerInvalidatedCallback(r0)
            if (r5 == 0) goto L70
            l7.e0$g r0 = new l7.e0$g
            r0.<init>(r4)
            r5.unregisterInvalidatedCallback(r0)
        L70:
            if (r5 == 0) goto L75
            r5.invalidate()
        L75:
            l7.x r4 = p401l7.C43200y.m136366a()
            if (r4 == 0) goto L97
            r5 = 3
            boolean r0 = r4.mo136360b(r5)
            if (r0 != r3) goto L97
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Generated new PagingSource "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r1 = 0
            r4.mo136359a(r5, r0, r1)
        L97:
            return r6
        L98:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43161e0.m136117h(l7.n0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC5604i<C43175l0<Value>> m136118i() {
        return this.flow;
    }

    /* renamed from: j */
    public final InterfaceC5604i<AbstractC43159d0<Value>> m136119j(C43163f0<Key, Value> c43163f0, InterfaceC84046b2 interfaceC84046b2, InterfaceC43185q0<Key, Value> interfaceC43185q0) {
        return interfaceC43185q0 == null ? c43163f0.m136159u() : C43158d.m136084a(interfaceC84046b2, new h(interfaceC43185q0, c43163f0, new C43155b0(), null));
    }

    /* renamed from: k */
    public final void m136120k() {
        this.refreshEvents.m136179b(Boolean.FALSE);
    }

    /* renamed from: l */
    public final void m136121l() {
        this.refreshEvents.m136179b(Boolean.TRUE);
    }
}
