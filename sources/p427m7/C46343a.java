package p427m7;

import android.util.Log;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43177m0;
import p401l7.C43175l0;
import p401l7.C43188s;
import p401l7.C43200y;
import p401l7.CombinedLoadStates;
import p401l7.InterfaceC43157c0;
import p401l7.InterfaceC43170j;
import p401l7.InterfaceC43198x;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: LazyPagingItems.kt */
@Metadata(m122959d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u001d\b\u0007\u0018\u0000 .*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0016B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\rH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\rH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR7\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010-\u001a\u00020(2\u0006\u0010!\u001a\u00020(8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\"\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0011\u00100\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b.\u0010/\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, m122960d2 = {"Lm7/a;", "", "T", "Law3/i;", "Ll7/l0;", CancelUrlParams.flow, "<init>", "(Law3/i;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(I)Ljava/lang/Object;", "j", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "m", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/i;", "Lxv3/k2;", "b", "Lxv3/k2;", "mainDispatcher", "Ll7/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/j;", "differCallback", "m7/a$f", "Lm7/a$f;", "pagingDataDiffer", "Ll7/s;", "<set-?>", "Ln0/i1;", "h", "()Ll7/s;", "k", "(Ll7/s;)V", "itemSnapshotList", "Ll7/g;", "i", "()Ll7/g;", "l", "(Ll7/g;)V", "loadState", "g", "()I", "itemCount", "paging-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m7.a */
/* loaded from: classes12.dex */
public final class C46343a<T> {

    /* renamed from: h */
    public static final int f185816h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<C43175l0<T>> flow;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84089k2 mainDispatcher;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43170j differCallback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final f pagingDataDiffer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 itemSnapshotList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 loadState;

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"m7/a$a", "Ll7/x;", "", BranchConstants.BRANCH_EVENT_LEVEL, "", "b", "(I)Z", "", GrowthMobileProviderImpl.MESSAGE, "", "tr", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILjava/lang/String;Ljava/lang/Throwable;)V", "paging-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m7.a$a */
    public static final class a implements InterfaceC43198x {
        @Override // p401l7.InterfaceC43198x
        /* renamed from: a */
        public void mo136359a(int level, @NotNull String message, Throwable tr4) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (tr4 != null && level == 3) {
                Log.d("Paging", message, tr4);
                return;
            }
            if (tr4 != null && level == 2) {
                Log.v("Paging", message, tr4);
                return;
            }
            if (level == 3) {
                Log.d("Paging", message);
                return;
            }
            if (level == 2) {
                Log.v("Paging", message);
                return;
            }
            throw new IllegalArgumentException("debug level " + level + " is requested but Paging only supports default logging for level 2 (DEBUG) or level 3 (VERBOSE)");
        }

        @Override // p401l7.InterfaceC43198x
        /* renamed from: b */
        public boolean mo136360b(int level) {
            return Log.isLoggable("Paging", level);
        }
    }

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Ll7/g;", "it", "", "<anonymous>", "(Ll7/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: m7.a$c */
    public static final class c implements InterfaceC5606j<CombinedLoadStates> {

        /* renamed from: d */
        public final /* synthetic */ C46343a<T> f185823d;

        public c(C46343a<T> c46343a) {
            this.f185823d = c46343a;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull CombinedLoadStates combinedLoadStates, @NotNull Continuation<? super Unit> continuation) {
            this.f185823d.m145991l(combinedLoadStates);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Ll7/l0;", "it", "", "<anonymous>", "(Ll7/l0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", m123675f = "LazyPagingItems.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
    /* renamed from: m7.a$d */
    public static final class d extends SuspendLambda implements Function2<C43175l0<T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f185824d;

        /* renamed from: e */
        public /* synthetic */ Object f185825e;

        /* renamed from: f */
        public final /* synthetic */ C46343a<T> f185826f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C46343a<T> c46343a, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f185826f = c46343a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            d dVar = new d(this.f185826f, continuation);
            dVar.f185825e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f185824d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C43175l0<T> c43175l0 = (C43175l0) this.f185825e;
                f fVar = this.f185826f.pagingDataDiffer;
                this.f185824d = 1;
                if (fVar.m136276q(c43175l0, this) == objM68194g) {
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
        public final Object invoke(@NotNull C43175l0<T> c43175l0, Continuation<? super Unit> continuation) {
            return ((d) create(c43175l0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m122960d2 = {"m7/a$e", "Ll7/j;", "", "position", "count", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "paging-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m7.a$e */
    public static final class e implements InterfaceC43170j {

        /* renamed from: a */
        public final /* synthetic */ C46343a<T> f185827a;

        public e(C46343a<T> c46343a) {
            this.f185827a = c46343a;
        }

        @Override // p401l7.InterfaceC43170j
        /* renamed from: a */
        public void mo136231a(int position, int count) {
            if (count > 0) {
                this.f185827a.m145992m();
            }
        }

        @Override // p401l7.InterfaceC43170j
        /* renamed from: b */
        public void mo136232b(int position, int count) {
            if (count > 0) {
                this.f185827a.m145992m();
            }
        }

        @Override // p401l7.InterfaceC43170j
        /* renamed from: c */
        public void mo136233c(int position, int count) {
            if (count > 0) {
                this.f185827a.m145992m();
            }
        }
    }

    /* compiled from: LazyPagingItems.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JG\u0010\n\u001a\u0004\u0018\u00010\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m122960d2 = {"m7/a$f", "Ll7/m0;", "Ll7/c0;", "previousList", "newList", "", "lastAccessedIndex", "Lkotlin/Function0;", "", "onListPresentable", "w", "(Ll7/c0;Ll7/c0;ILkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-compose_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m7.a$f */
    public static final class f extends AbstractC43177m0<T> {

        /* renamed from: n */
        public final /* synthetic */ C46343a<T> f185828n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C46343a<T> c46343a, InterfaceC43170j interfaceC43170j, AbstractC84089k2 abstractC84089k2, C43175l0<T> c43175l0) {
            super(interfaceC43170j, abstractC84089k2, c43175l0);
            this.f185828n = c46343a;
        }

        @Override // p401l7.AbstractC43177m0
        /* renamed from: w */
        public Object mo136282w(@NotNull InterfaceC43157c0<T> interfaceC43157c0, @NotNull InterfaceC43157c0<T> interfaceC43157c02, int i14, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Integer> continuation) {
            function0.invoke();
            this.f185828n.m145992m();
            return null;
        }
    }

    static {
        InterfaceC43198x interfaceC43198xM136366a = C43200y.m136366a();
        if (interfaceC43198xM136366a == null) {
            interfaceC43198xM136366a = new a();
        }
        C43200y.m136367b(interfaceC43198xM136366a);
    }

    public C46343a(@NotNull InterfaceC5604i<C43175l0<T>> flow) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.flow = flow;
        AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
        this.mainDispatcher = abstractC84089k2M264496c;
        e eVar = new e(this);
        this.differCallback = eVar;
        f fVar = new f(this, eVar, abstractC84089k2M264496c, flow instanceof InterfaceC5605i0 ? (C43175l0) CollectionsKt.firstOrNull(((InterfaceC5605i0) flow).mo25609a()) : null);
        this.pagingDataDiffer = fVar;
        this.itemSnapshotList = C53513x2.m167685f(fVar.m136283x(), null, 2, null);
        CombinedLoadStates value = fVar.m136279t().getValue();
        this.loadState = C53513x2.m167685f(value == null ? new CombinedLoadStates(C46344b.f185830b.getRefresh(), C46344b.f185830b.getPrepend(), C46344b.f185830b.getAppend(), C46344b.f185830b, null, 16, null) : value, null, 2, null);
    }

    /* renamed from: d */
    public final Object m145983d(@NotNull Continuation<? super Unit> continuation) {
        Object objCollect = C5608k.m25652C(this.pagingDataDiffer.m136279t()).collect(new c(this), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: e */
    public final Object m145984e(@NotNull Continuation<? super Unit> continuation) {
        Object objM25696k = C5608k.m25696k(this.flow, new d(this, null), continuation);
        return objM25696k == C23268a.m68194g() ? objM25696k : Unit.f159932a;
    }

    /* renamed from: f */
    public final T m145985f(int index) {
        this.pagingDataDiffer.m136278s(index);
        return m145987h().get(index);
    }

    /* renamed from: g */
    public final int m145986g() {
        return m145987h().size();
    }

    @NotNull
    /* renamed from: h */
    public final C43188s<T> m145987h() {
        return (C43188s) this.itemSnapshotList.getValue();
    }

    @NotNull
    /* renamed from: i */
    public final CombinedLoadStates m145988i() {
        return (CombinedLoadStates) this.loadState.getValue();
    }

    /* renamed from: j */
    public final T m145989j(int index) {
        return m145987h().get(index);
    }

    /* renamed from: k */
    public final void m145990k(C43188s<T> c43188s) {
        this.itemSnapshotList.setValue(c43188s);
    }

    /* renamed from: l */
    public final void m145991l(CombinedLoadStates combinedLoadStates) {
        this.loadState.setValue(combinedLoadStates);
    }

    /* renamed from: m */
    public final void m145992m() {
        m145990k(this.pagingDataDiffer.m136283x());
    }
}
