package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p401l7.AbstractC43159d0;
import p401l7.AbstractC43179n0;
import p401l7.AbstractC43192u;
import p401l7.C43167h0;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PageFetcherSnapshot.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B{\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\n*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001d0\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0082@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J7\u0010.\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00018\u00002\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010+H\u0002¢\u0006\u0004\b.\u0010/J+\u00101\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001002\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0004\b1\u00102J3\u00105\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00104\u001a\u000203H\u0082@ø\u0001\u0000¢\u0006\u0004\b5\u00106J9\u00109\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u001dH\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\n¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010]0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R \u0010d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR#\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010]0\t8\u0006¢\u0006\f\n\u0004\bi\u0010K\u001a\u0004\bj\u0010k\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006m"}, m122960d2 = {"Ll7/f0;", "", "Key", "Value", "initialKey", "Ll7/n0;", "pagingSource", "Ll7/k0;", "config", "Law3/i;", "", "retryFlow", "Ll7/r0;", "remoteMediatorConnection", "Ll7/o0;", "previousPagingState", "Lkotlin/Function0;", "jumpCallback", "<init>", "(Ljava/lang/Object;Ll7/n0;Ll7/k0;Law3/i;Ll7/r0;Ll7/o0;Lkotlin/jvm/functions/Function0;)V", "Ll7/w;", "loadType", "Ll7/a1;", "viewportHint", "A", "(Ll7/w;Ll7/a1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/o0;", "D", "(Lxv3/o0;)V", "", "q", "(Law3/i;Ll7/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "Ll7/n0$a;", "x", "(Ll7/w;Ljava/lang/Object;)Ll7/n0$a;", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll7/n;", "generationalHint", "t", "(Ll7/w;Ll7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadKey", "Ll7/n0$b;", "result", "", "y", "(Ll7/w;Ljava/lang/Object;Ll7/n0$b;)Ljava/lang/String;", "Ll7/h0;", "C", "(Ll7/h0;Ll7/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll7/u$a;", "error", "B", "(Ll7/h0;Ll7/w;Ll7/u$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generationId", "presentedItemsBeyondAnchor", "z", "(Ll7/h0;Ll7/w;II)Ljava/lang/Object;", "o", "(Ll7/a1;)V", "p", "()V", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getInitialKey$paging_common", "()Ljava/lang/Object;", "b", "Ll7/n0;", Defaults.ABLY_VERSION_PARAM, "()Ll7/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/k0;", "d", "Law3/i;", "e", "Ll7/r0;", "w", "()Ll7/r0;", PhoneLaunchActivity.TAG, "Ll7/o0;", "g", "Lkotlin/jvm/functions/Function0;", "Ll7/o;", "h", "Ll7/o;", "hintHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pageEventChCollected", "Lzv3/g;", "Ll7/d0;", "j", "Lzv3/g;", "pageEventCh", "Ll7/h0$a;", "k", "Ll7/h0$a;", "stateHolder", "Lxv3/a0;", "l", "Lxv3/a0;", "pageEventChannelFlowJob", "m", "u", "()Law3/i;", "pageEventFlow", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.f0 */
/* loaded from: classes12.dex */
public final class C43163f0<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata */
    public final Key initialKey;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC43179n0<Key, Value> pagingSource;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C43173k0 config;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Unit> retryFlow;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC43187r0<Key, Value> remoteMediatorConnection;

    /* renamed from: f, reason: from kotlin metadata */
    public final PagingState<Key, Value> previousPagingState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> jumpCallback;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C43180o hintHandler;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pageEventChCollected;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<AbstractC43159d0<Value>> pageEventCh;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C43167h0.a<Key, Value> stateHolder;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84039a0 pageEventChannelFlowJob;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<AbstractC43159d0<Value>> pageEventFlow;

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.f0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172301a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172301a = iArr;
        }
    }

    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, m122960d2 = {"T", "R", "Law3/j;", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1", m123675f = "PageFetcherSnapshot.kt", m123676l = {232, 99}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.f0$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC5606j<? super GenerationalViewportHint>, Integer, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172302d;

        /* renamed from: e */
        public /* synthetic */ Object f172303e;

        /* renamed from: f */
        public /* synthetic */ Object f172304f;

        /* renamed from: g */
        public final /* synthetic */ C43163f0 f172305g;

        /* renamed from: h */
        public final /* synthetic */ EnumC43196w f172306h;

        /* renamed from: i */
        public Object f172307i;

        /* renamed from: j */
        public int f172308j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, C43163f0 c43163f0, EnumC43196w enumC43196w) {
            super(3, continuation);
            this.f172305g = c43163f0;
            this.f172306h = enumC43196w;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(@NotNull InterfaceC5606j<? super GenerationalViewportHint> interfaceC5606j, Integer num, Continuation<? super Unit> continuation) {
            b bVar = new b(continuation, this.f172305g, this.f172306h);
            bVar.f172303e = interfaceC5606j;
            bVar.f172304f = num;
            return bVar.invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00c5, code lost:
        
            if (aw3.C5608k.m25712y(r7, r12, r11) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f172302d
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2e
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.m122984b(r12)
                goto Lc8
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1c:
                int r1 = r11.f172308j
                java.lang.Object r5 = r11.f172307i
                iw3.a r5 = (iw3.InterfaceC35699a) r5
                java.lang.Object r6 = r11.f172304f
                l7.h0$a r6 = (p401l7.C43167h0.a) r6
                java.lang.Object r7 = r11.f172303e
                aw3.j r7 = (aw3.InterfaceC5606j) r7
                kotlin.ResultKt.m122984b(r12)
                goto L59
            L2e:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f172303e
                r7 = r12
                aw3.j r7 = (aw3.InterfaceC5606j) r7
                java.lang.Object r12 = r11.f172304f
                java.lang.Number r12 = (java.lang.Number) r12
                int r1 = r12.intValue()
                l7.f0 r12 = r11.f172305g
                l7.h0$a r6 = p401l7.C43163f0.m136145k(r12)
                iw3.a r5 = p401l7.C43167h0.a.m136201a(r6)
                r11.f172303e = r7
                r11.f172304f = r6
                r11.f172307i = r5
                r11.f172308j = r1
                r11.f172302d = r3
                java.lang.Object r12 = r5.mo106785d(r4, r11)
                if (r12 != r0) goto L59
                goto Lc7
            L59:
                l7.h0 r12 = p401l7.C43167h0.a.m136202b(r6)     // Catch: java.lang.Throwable -> L7e
                l7.b0 r6 = r12.getSourceLoadStates()     // Catch: java.lang.Throwable -> L7e
                l7.w r8 = r11.f172306h     // Catch: java.lang.Throwable -> L7e
                l7.u r6 = r6.m136077a(r8)     // Catch: java.lang.Throwable -> L7e
                l7.u$c$a r8 = p401l7.AbstractC43192u.NotLoading.INSTANCE     // Catch: java.lang.Throwable -> L7e
                l7.u$c r9 = r8.m136336a()     // Catch: java.lang.Throwable -> L7e
                boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r9)     // Catch: java.lang.Throwable -> L7e
                r9 = 0
                if (r6 == 0) goto L80
                l7.n[] r12 = new p401l7.GenerationalViewportHint[r9]     // Catch: java.lang.Throwable -> L7e
                aw3.i r12 = aw3.C5608k.m25662M(r12)     // Catch: java.lang.Throwable -> L7e
                r5.mo106786e(r4)
                goto Lb9
            L7e:
                r11 = move-exception
                goto Lcb
            L80:
                l7.b0 r6 = r12.getSourceLoadStates()     // Catch: java.lang.Throwable -> L7e
                l7.w r10 = r11.f172306h     // Catch: java.lang.Throwable -> L7e
                l7.u r6 = r6.m136077a(r10)     // Catch: java.lang.Throwable -> L7e
                boolean r6 = r6 instanceof p401l7.AbstractC43192u.Error     // Catch: java.lang.Throwable -> L7e
                if (r6 != 0) goto L9b
                l7.b0 r12 = r12.getSourceLoadStates()     // Catch: java.lang.Throwable -> L7e
                l7.w r6 = r11.f172306h     // Catch: java.lang.Throwable -> L7e
                l7.u$c r8 = r8.m136337b()     // Catch: java.lang.Throwable -> L7e
                r12.m136079c(r6, r8)     // Catch: java.lang.Throwable -> L7e
            L9b:
                kotlin.Unit r12 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L7e
                r5.mo106786e(r4)
                l7.f0 r12 = r11.f172305g
                l7.o r12 = p401l7.C43163f0.m136139e(r12)
                l7.w r5 = r11.f172306h
                aw3.i r12 = r12.m136300c(r5)
                if (r1 != 0) goto Laf
                r3 = r9
            Laf:
                aw3.i r12 = aw3.C5608k.m25710w(r12, r3)
                l7.f0$e r3 = new l7.f0$e
                r3.<init>(r12, r1)
                r12 = r3
            Lb9:
                r11.f172303e = r4
                r11.f172304f = r4
                r11.f172307i = r4
                r11.f172302d = r2
                java.lang.Object r11 = aw3.C5608k.m25712y(r7, r12, r11)
                if (r11 != r0) goto Lc8
            Lc7:
                return r0
            Lc8:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            Lcb:
                r5.mo106786e(r4)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/n;", "previous", "next", "<anonymous>", "(Ll7/n;Ll7/n;)Ll7/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", m123675f = "PageFetcherSnapshot.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l7.f0$c */
    public static final class c extends SuspendLambda implements Function3<GenerationalViewportHint, GenerationalViewportHint, Continuation<? super GenerationalViewportHint>, Object> {

        /* renamed from: d */
        public int f172309d;

        /* renamed from: e */
        public /* synthetic */ Object f172310e;

        /* renamed from: f */
        public /* synthetic */ Object f172311f;

        /* renamed from: g */
        public final /* synthetic */ EnumC43196w f172312g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(EnumC43196w enumC43196w, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f172312g = enumC43196w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f172309d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            GenerationalViewportHint generationalViewportHint = (GenerationalViewportHint) this.f172310e;
            GenerationalViewportHint generationalViewportHint2 = (GenerationalViewportHint) this.f172311f;
            return C43165g0.m136177a(generationalViewportHint2, generationalViewportHint, this.f172312g) ? generationalViewportHint2 : generationalViewportHint;
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull GenerationalViewportHint generationalViewportHint, @NotNull GenerationalViewportHint generationalViewportHint2, Continuation<? super GenerationalViewportHint> continuation) {
            c cVar = new c(this.f172312g, continuation);
            cVar.f172310e = generationalViewportHint;
            cVar.f172311f = generationalViewportHint2;
            return cVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/n;", "generationalHint", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.f0$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ C43163f0<Key, Value> f172313d;

        /* renamed from: e */
        public final /* synthetic */ EnumC43196w f172314e;

        public d(C43163f0<Key, Value> c43163f0, EnumC43196w enumC43196w) {
            this.f172313d = c43163f0;
            this.f172314e = enumC43196w;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(@NotNull GenerationalViewportHint generationalViewportHint, @NotNull Continuation<? super Unit> continuation) throws Throwable {
            Object objM136158t = this.f172313d.m136158t(this.f172314e, generationalViewportHint, continuation);
            return objM136158t == C23268a.m68194g() ? objM136158t : Unit.f159932a;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.f0$e */
    public static final class e implements InterfaceC5604i<GenerationalViewportHint> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f172315d;

        /* renamed from: e */
        public final /* synthetic */ int f172316e;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: l7.f0$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f172317d;

            /* renamed from: e */
            public final /* synthetic */ int f172318e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$lambda$5$$inlined$map$1$2", m123675f = "PageFetcherSnapshot.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: l7.f0$e$a$a, reason: collision with other inner class name */
            public static final class C89912a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f172319d;

                /* renamed from: e */
                public int f172320e;

                public C89912a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172319d = obj;
                    this.f172320e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, int i14) {
                this.f172317d = interfaceC5606j;
                this.f172318e = i14;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof p401l7.C43163f0.e.a.C89912a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l7.f0$e$a$a r0 = (p401l7.C43163f0.e.a.C89912a) r0
                    int r1 = r0.f172320e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172320e = r1
                    goto L18
                L13:
                    l7.f0$e$a$a r0 = new l7.f0$e$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f172319d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172320e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L48
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f172317d
                    l7.a1 r5 = (p401l7.AbstractC43153a1) r5
                    l7.n r2 = new l7.n
                    int r4 = r4.f172318e
                    r2.<init>(r4, r5)
                    r0.f172320e = r3
                    java.lang.Object r4 = r6.emit(r2, r0)
                    if (r4 != r1) goto L48
                    return r1
                L48:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(InterfaceC5604i interfaceC5604i, int i14) {
            this.f172315d = interfaceC5604i;
            this.f172316e = i14;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super GenerationalViewportHint> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f172315d.collect(new a(interfaceC5606j, this.f172316e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot", m123675f = "PageFetcherSnapshot.kt", m123676l = {645}, m123677m = "currentPagingState")
    /* renamed from: l7.f0$f */
    public static final class f extends ContinuationImpl {

        /* renamed from: d */
        public Object f172322d;

        /* renamed from: e */
        public Object f172323e;

        /* renamed from: f */
        public Object f172324f;

        /* renamed from: g */
        public /* synthetic */ Object f172325g;

        /* renamed from: h */
        public final /* synthetic */ C43163f0<Key, Value> f172326h;

        /* renamed from: i */
        public int f172327i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C43163f0<Key, Value> c43163f0, Continuation<? super f> continuation) {
            super(continuation);
            this.f172326h = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172325g = obj;
            this.f172327i |= Integer.MIN_VALUE;
            return this.f172326h.m136156r(this);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot", m123675f = "PageFetcherSnapshot.kt", m123676l = {645, 284, 290, 667, 689, 326, 711, 733, 354}, m123677m = "doInitialLoad")
    /* renamed from: l7.f0$g */
    public static final class g extends ContinuationImpl {

        /* renamed from: d */
        public Object f172328d;

        /* renamed from: e */
        public Object f172329e;

        /* renamed from: f */
        public Object f172330f;

        /* renamed from: g */
        public Object f172331g;

        /* renamed from: h */
        public /* synthetic */ Object f172332h;

        /* renamed from: i */
        public final /* synthetic */ C43163f0<Key, Value> f172333i;

        /* renamed from: j */
        public int f172334j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C43163f0<Key, Value> c43163f0, Continuation<? super g> continuation) {
            super(continuation);
            this.f172333i = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172332h = obj;
            this.f172334j |= Integer.MIN_VALUE;
            return this.f172333i.m136157s(this);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot", m123675f = "PageFetcherSnapshot.kt", m123676l = {646, 658, 415, 424, 680, 722, 472, 744, 495, 521, 756}, m123677m = "doLoad")
    /* renamed from: l7.f0$h */
    public static final class h extends ContinuationImpl {

        /* renamed from: d */
        public Object f172335d;

        /* renamed from: e */
        public Object f172336e;

        /* renamed from: f */
        public Object f172337f;

        /* renamed from: g */
        public Object f172338g;

        /* renamed from: h */
        public Object f172339h;

        /* renamed from: i */
        public Object f172340i;

        /* renamed from: j */
        public Object f172341j;

        /* renamed from: k */
        public Object f172342k;

        /* renamed from: l */
        public Object f172343l;

        /* renamed from: m */
        public Object f172344m;

        /* renamed from: n */
        public Object f172345n;

        /* renamed from: o */
        public int f172346o;

        /* renamed from: p */
        public int f172347p;

        /* renamed from: q */
        public /* synthetic */ Object f172348q;

        /* renamed from: r */
        public final /* synthetic */ C43163f0<Key, Value> f172349r;

        /* renamed from: s */
        public int f172350s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C43163f0<Key, Value> c43163f0, Continuation<? super h> continuation) {
            super(continuation);
            this.f172349r = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172348q = obj;
            this.f172350s |= Integer.MIN_VALUE;
            return this.f172349r.m136158t(null, null, this);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/t0;", "Ll7/d0;", "", "<anonymous>", "(Ll7/t0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", m123675f = "PageFetcherSnapshot.kt", m123676l = {645, DateTimeConstants.HOURS_PER_WEEK, 657}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.f0$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC43191t0<AbstractC43159d0<Value>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f172351d;

        /* renamed from: e */
        public Object f172352e;

        /* renamed from: f */
        public Object f172353f;

        /* renamed from: g */
        public int f172354g;

        /* renamed from: h */
        public /* synthetic */ Object f172355h;

        /* renamed from: i */
        public final /* synthetic */ C43163f0<Key, Value> f172356i;

        /* compiled from: PageFetcherSnapshot.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", m123675f = "PageFetcherSnapshot.kt", m123676l = {91}, m123677m = "invokeSuspend")
        /* renamed from: l7.f0$i$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172357d;

            /* renamed from: e */
            public final /* synthetic */ C43163f0<Key, Value> f172358e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC43191t0<AbstractC43159d0<Value>> f172359f;

            /* compiled from: PageFetcherSnapshot.kt */
            @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/d0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/d0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: l7.f0$i$a$a, reason: collision with other inner class name */
            public static final class C89913a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC43191t0<AbstractC43159d0<Value>> f172360d;

                /* compiled from: PageFetcherSnapshot.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2$1", m123675f = "PageFetcherSnapshot.kt", m123676l = {TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "emit")
                /* renamed from: l7.f0$i$a$a$a, reason: collision with other inner class name */
                public static final class C89914a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f172361d;

                    /* renamed from: e */
                    public final /* synthetic */ C89913a<T> f172362e;

                    /* renamed from: f */
                    public int f172363f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89914a(C89913a<? super T> c89913a, Continuation<? super C89914a> continuation) {
                        super(continuation);
                        this.f172362e = c89913a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f172361d = obj;
                        this.f172363f |= Integer.MIN_VALUE;
                        return this.f172362e.emit(null, this);
                    }
                }

                public C89913a(InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0) {
                    this.f172360d = interfaceC43191t0;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(@org.jetbrains.annotations.NotNull p401l7.AbstractC43159d0<Value> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof p401l7.C43163f0.i.a.C89913a.C89914a
                        if (r0 == 0) goto L13
                        r0 = r6
                        l7.f0$i$a$a$a r0 = (p401l7.C43163f0.i.a.C89913a.C89914a) r0
                        int r1 = r0.f172363f
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f172363f = r1
                        goto L18
                    L13:
                        l7.f0$i$a$a$a r0 = new l7.f0$i$a$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f172361d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f172363f
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        goto L3f
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        l7.t0<l7.d0<Value>> r4 = r4.f172360d     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        r0.f172363f = r3     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        java.lang.Object r4 = r4.mo136340t(r5, r0)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L3f
                        if (r4 != r1) goto L3f
                        return r1
                    L3f:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.i.a.C89913a.emit(l7.d0, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C43163f0<Key, Value> c43163f0, InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f172358e = c43163f0;
                this.f172359f = interfaceC43191t0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f172358e, this.f172359f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f172357d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25704q = C5608k.m25704q(this.f172358e.pageEventCh);
                    C89913a c89913a = new C89913a(this.f172359f);
                    this.f172357d = 1;
                    if (interfaceC5604iM25704q.collect(c89913a, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: PageFetcherSnapshot.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", m123675f = "PageFetcherSnapshot.kt", m123676l = {105}, m123677m = "invokeSuspend")
        /* renamed from: l7.f0$i$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172364d;

            /* renamed from: e */
            public final /* synthetic */ C43163f0<Key, Value> f172365e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC88748g<Unit> f172366f;

            /* compiled from: PageFetcherSnapshot.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: l7.f0$i$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC88748g<Unit> f172367d;

                public a(InterfaceC88748g<Unit> interfaceC88748g) {
                    this.f172367d = interfaceC88748g;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation) {
                    this.f172367d.mo136338j(unit);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C43163f0<Key, Value> c43163f0, InterfaceC88748g<Unit> interfaceC88748g, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f172365e = c43163f0;
                this.f172366f = interfaceC88748g;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f172365e, this.f172366f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f172364d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604i = this.f172365e.retryFlow;
                    a aVar = new a(this.f172366f);
                    this.f172364d = 1;
                    if (interfaceC5604i.collect(aVar, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: PageFetcherSnapshot.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", m123675f = "PageFetcherSnapshot.kt", m123676l = {110}, m123677m = "invokeSuspend")
        /* renamed from: l7.f0$i$c */
        public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172368d;

            /* renamed from: e */
            public /* synthetic */ Object f172369e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC88748g<Unit> f172370f;

            /* renamed from: g */
            public final /* synthetic */ C43163f0<Key, Value> f172371g;

            /* compiled from: PageFetcherSnapshot.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: l7.f0$i$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ C43163f0<Key, Value> f172372d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC84103o0 f172373e;

                /* compiled from: PageFetcherSnapshot.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
                /* renamed from: l7.f0$i$c$a$a, reason: collision with other inner class name */
                public /* synthetic */ class C89915a {

                    /* renamed from: a */
                    public static final /* synthetic */ int[] f172374a;

                    static {
                        int[] iArr = new int[EnumC43196w.values().length];
                        try {
                            iArr[EnumC43196w.REFRESH.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        f172374a = iArr;
                    }
                }

                /* compiled from: PageFetcherSnapshot.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", m123675f = "PageFetcherSnapshot.kt", m123676l = {645, 658, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 670, 128, 682, 695, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 707, 128, 719, 732, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, 744, 128, 756}, m123677m = "emit")
                /* renamed from: l7.f0$i$c$a$b */
                public static final class b extends ContinuationImpl {

                    /* renamed from: d */
                    public Object f172375d;

                    /* renamed from: e */
                    public Object f172376e;

                    /* renamed from: f */
                    public Object f172377f;

                    /* renamed from: g */
                    public Object f172378g;

                    /* renamed from: h */
                    public Object f172379h;

                    /* renamed from: i */
                    public Object f172380i;

                    /* renamed from: j */
                    public Object f172381j;

                    /* renamed from: k */
                    public Object f172382k;

                    /* renamed from: l */
                    public /* synthetic */ Object f172383l;

                    /* renamed from: m */
                    public final /* synthetic */ a<T> f172384m;

                    /* renamed from: n */
                    public int f172385n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public b(a<? super T> aVar, Continuation<? super b> continuation) {
                        super(continuation);
                        this.f172384m = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f172383l = obj;
                        this.f172385n |= Integer.MIN_VALUE;
                        return this.f172384m.emit(null, this);
                    }
                }

                public a(C43163f0<Key, Value> c43163f0, InterfaceC84103o0 interfaceC84103o0) {
                    this.f172372d = c43163f0;
                    this.f172373e = interfaceC84103o0;
                }

                /* JADX WARN: Code restructure failed: missing block: B:121:0x040a, code lost:
                
                    if (r11.mo106785d(null, r12) == r0) goto L168;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:0x02f5, code lost:
                
                    if (r11.mo106785d(null, r12) == r0) goto L168;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:107:0x038c  */
                /* JADX WARN: Removed duplicated region for block: B:108:0x0390  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x03e8  */
                /* JADX WARN: Removed duplicated region for block: B:120:0x03f0  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x0434 A[PHI: r1 r11 r13
  0x0434: PHI (r1v53 xv3.o0) = (r1v27 xv3.o0), (r1v56 xv3.o0) binds: [B:89:0x0327, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]
  0x0434: PHI (r11v56 l7.v) = (r11v29 l7.v), (r11v63 l7.v) binds: [B:89:0x0327, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]
  0x0434: PHI (r13v52 l7.f0<Key, Value>) = (r13v29 l7.f0<Key, Value>), (r13v53 l7.f0<Key, Value>) binds: [B:89:0x0327, B:127:0x0426] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:136:0x043e  */
                /* JADX WARN: Removed duplicated region for block: B:144:0x047c  */
                /* JADX WARN: Removed duplicated region for block: B:145:0x047e  */
                /* JADX WARN: Removed duplicated region for block: B:153:0x049a  */
                /* JADX WARN: Removed duplicated region for block: B:154:0x049e  */
                /* JADX WARN: Removed duplicated region for block: B:163:0x04f0  */
                /* JADX WARN: Removed duplicated region for block: B:166:0x04f7  */
                /* JADX WARN: Removed duplicated region for block: B:173:0x052a  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x0259  */
                /* JADX WARN: Removed duplicated region for block: B:58:0x026c  */
                /* JADX WARN: Removed duplicated region for block: B:61:0x027a  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x027e  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x02d4  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x02dc  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x0329  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x036c  */
                /* JADX WARN: Removed duplicated region for block: B:99:0x036e  */
                /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, l7.f0$i$c$a, l7.f0$i$c$a<T>] */
                /* JADX WARN: Type inference failed for: r11v1, types: [iw3.a] */
                /* JADX WARN: Type inference failed for: r11v100 */
                /* JADX WARN: Type inference failed for: r11v101 */
                /* JADX WARN: Type inference failed for: r11v103 */
                /* JADX WARN: Type inference failed for: r11v104 */
                /* JADX WARN: Type inference failed for: r11v106 */
                /* JADX WARN: Type inference failed for: r11v107 */
                /* JADX WARN: Type inference failed for: r11v14, types: [iw3.a] */
                /* JADX WARN: Type inference failed for: r11v2, types: [iw3.a] */
                /* JADX WARN: Type inference failed for: r11v3, types: [iw3.a] */
                /* JADX WARN: Type inference failed for: r11v41, types: [iw3.a] */
                /* JADX WARN: Type inference failed for: r11v72, types: [iw3.a] */
                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(@org.jetbrains.annotations.NotNull kotlin.Unit r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
                    /*
                        Method dump skipped, instructions count: 1382
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.i.c.a.emit(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC88748g<Unit> interfaceC88748g, C43163f0<Key, Value> c43163f0, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f172370f = interfaceC88748g;
                this.f172371g = c43163f0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(this.f172370f, this.f172371g, continuation);
                cVar.f172369e = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f172368d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f172369e;
                    InterfaceC5604i interfaceC5604iM25704q = C5608k.m25704q(this.f172370f);
                    a aVar = new a(this.f172371g, interfaceC84103o0);
                    this.f172368d = 1;
                    if (interfaceC5604iM25704q.collect(aVar, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C43163f0<Key, Value> c43163f0, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f172356i = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            i iVar = new i(this.f172356i, continuation);
            iVar.f172355h = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC43191t0<AbstractC43159d0<Value>> interfaceC43191t0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC43191t0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Law3/j;", "Ll7/d0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$2", m123675f = "PageFetcherSnapshot.kt", m123676l = {645, 179}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.f0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC43159d0<Value>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f172386d;

        /* renamed from: e */
        public Object f172387e;

        /* renamed from: f */
        public int f172388f;

        /* renamed from: g */
        public /* synthetic */ Object f172389g;

        /* renamed from: h */
        public final /* synthetic */ C43163f0<Key, Value> f172390h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C43163f0<Key, Value> c43163f0, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f172390h = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            j jVar = new j(this.f172390h, continuation);
            jVar.f172389g = obj;
            return jVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC43159d0<Value>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
        
            if (r1.emit(r2, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f172388f
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r7)
                goto L70
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                java.lang.Object r1 = r6.f172387e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                java.lang.Object r2 = r6.f172386d
                iw3.a r2 = (iw3.InterfaceC35699a) r2
                java.lang.Object r5 = r6.f172389g
                l7.h0$a r5 = (p401l7.C43167h0.a) r5
                kotlin.ResultKt.m122984b(r7)
                goto L4d
            L2b:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f172389g
                r1 = r7
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                l7.f0<Key, Value> r7 = r6.f172390h
                l7.h0$a r5 = p401l7.C43163f0.m136145k(r7)
                iw3.a r7 = p401l7.C43167h0.a.m136201a(r5)
                r6.f172389g = r5
                r6.f172386d = r7
                r6.f172387e = r1
                r6.f172388f = r2
                java.lang.Object r2 = r7.mo106785d(r4, r6)
                if (r2 != r0) goto L4c
                goto L6f
            L4c:
                r2 = r7
            L4d:
                l7.h0 r7 = p401l7.C43167h0.a.m136202b(r5)     // Catch: java.lang.Throwable -> L73
                l7.b0 r7 = r7.getSourceLoadStates()     // Catch: java.lang.Throwable -> L73
                l7.v r7 = r7.m136080d()     // Catch: java.lang.Throwable -> L73
                r2.mo106786e(r4)
                l7.d0$c r2 = new l7.d0$c
                r2.<init>(r7, r4, r3, r4)
                r6.f172389g = r4
                r6.f172386d = r4
                r6.f172387e = r4
                r6.f172388f = r3
                java.lang.Object r6 = r1.emit(r2, r6)
                if (r6 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L73:
                r6 = move-exception
                r2.mo106786e(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1", m123675f = "PageFetcherSnapshot.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.f0$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172391d;

        /* renamed from: e */
        public final /* synthetic */ C43163f0<Key, Value> f172392e;

        /* compiled from: PageFetcherSnapshot.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "Key", "Value", "Ll7/a1;", "hint", "", "<anonymous>", "(Ll7/a1;)Z"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$1$jumpHint$1", m123675f = "PageFetcherSnapshot.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: l7.f0$k$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC43153a1, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f172393d;

            /* renamed from: e */
            public /* synthetic */ Object f172394e;

            /* renamed from: f */
            public final /* synthetic */ C43163f0<Key, Value> f172395f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C43163f0<Key, Value> c43163f0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f172395f = c43163f0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f172395f, continuation);
                aVar.f172394e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f172393d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC43153a1 abstractC43153a1 = (AbstractC43153a1) this.f172394e;
                return Boxing.m123669a(abstractC43153a1.getPresentedItemsBefore() * (-1) > this.f172395f.config.jumpThreshold || abstractC43153a1.getPresentedItemsAfter() * (-1) > this.f172395f.config.jumpThreshold);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull AbstractC43153a1 abstractC43153a1, Continuation<? super Boolean> continuation) {
                return ((a) create(abstractC43153a1, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C43163f0<Key, Value> c43163f0, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f172392e = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new k(this.f172392e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172391d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25667R = C5608k.m25667R(this.f172392e.hintHandler.m136300c(EnumC43196w.APPEND), this.f172392e.hintHandler.m136300c(EnumC43196w.PREPEND));
                a aVar = new a(this.f172392e, null);
                this.f172391d = 1;
                obj = C5608k.m25656G(interfaceC5604iM25667R, aVar, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            AbstractC43153a1 abstractC43153a1 = (AbstractC43153a1) obj;
            if (abstractC43153a1 != null) {
                C43163f0<Key, Value> c43163f0 = this.f172392e;
                InterfaceC43198x interfaceC43198xM136366a = C43200y.m136366a();
                if (interfaceC43198xM136366a != null && interfaceC43198xM136366a.mo136360b(3)) {
                    interfaceC43198xM136366a.mo136359a(3, "Jump triggered on PagingSource " + c43163f0.m136160v() + " by " + abstractC43153a1, null);
                }
                this.f172392e.jumpCallback.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$2", m123675f = "PageFetcherSnapshot.kt", m123676l = {645, 233}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.f0$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f172396d;

        /* renamed from: e */
        public Object f172397e;

        /* renamed from: f */
        public Object f172398f;

        /* renamed from: g */
        public int f172399g;

        /* renamed from: h */
        public final /* synthetic */ C43163f0<Key, Value> f172400h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C43163f0<Key, Value> c43163f0, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f172400h = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new l(this.f172400h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.m136155q(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f172399g
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                java.lang.Object r1 = r6.f172398f
                l7.f0 r1 = (p401l7.C43163f0) r1
                java.lang.Object r3 = r6.f172397e
                iw3.a r3 = (iw3.InterfaceC35699a) r3
                java.lang.Object r5 = r6.f172396d
                l7.h0$a r5 = (p401l7.C43167h0.a) r5
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L2b:
                kotlin.ResultKt.m122984b(r7)
                l7.f0<Key, Value> r1 = r6.f172400h
                l7.h0$a r5 = p401l7.C43163f0.m136145k(r1)
                iw3.a r7 = p401l7.C43167h0.a.m136201a(r5)
                r6.f172396d = r5
                r6.f172397e = r7
                r6.f172398f = r1
                r6.f172399g = r3
                java.lang.Object r3 = r7.mo106785d(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                l7.h0 r7 = p401l7.C43167h0.a.m136202b(r5)     // Catch: java.lang.Throwable -> L67
                aw3.i r7 = r7.m136185f()     // Catch: java.lang.Throwable -> L67
                r3.mo106786e(r4)
                l7.w r3 = p401l7.EnumC43196w.PREPEND
                r6.f172396d = r4
                r6.f172397e = r4
                r6.f172398f = r4
                r6.f172399g = r2
                java.lang.Object r6 = p401l7.C43163f0.m136135a(r1, r7, r3, r6)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L67:
                r6 = move-exception
                r3.mo106786e(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PageFetcherSnapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.PageFetcherSnapshot$startConsumingHints$3", m123675f = "PageFetcherSnapshot.kt", m123676l = {645, 238}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l7.f0$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f172401d;

        /* renamed from: e */
        public Object f172402e;

        /* renamed from: f */
        public Object f172403f;

        /* renamed from: g */
        public int f172404g;

        /* renamed from: h */
        public final /* synthetic */ C43163f0<Key, Value> f172405h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C43163f0<Key, Value> c43163f0, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f172405h = c43163f0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new m(this.f172405h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
        
            if (r1.m136155q(r7, r3, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f172404g
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r7)
                goto L64
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                java.lang.Object r1 = r6.f172403f
                l7.f0 r1 = (p401l7.C43163f0) r1
                java.lang.Object r3 = r6.f172402e
                iw3.a r3 = (iw3.InterfaceC35699a) r3
                java.lang.Object r5 = r6.f172401d
                l7.h0$a r5 = (p401l7.C43167h0.a) r5
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L2b:
                kotlin.ResultKt.m122984b(r7)
                l7.f0<Key, Value> r1 = r6.f172405h
                l7.h0$a r5 = p401l7.C43163f0.m136145k(r1)
                iw3.a r7 = p401l7.C43167h0.a.m136201a(r5)
                r6.f172401d = r5
                r6.f172402e = r7
                r6.f172403f = r1
                r6.f172404g = r3
                java.lang.Object r3 = r7.mo106785d(r4, r6)
                if (r3 != r0) goto L47
                goto L63
            L47:
                r3 = r7
            L48:
                l7.h0 r7 = p401l7.C43167h0.a.m136202b(r5)     // Catch: java.lang.Throwable -> L67
                aw3.i r7 = r7.m136184e()     // Catch: java.lang.Throwable -> L67
                r3.mo106786e(r4)
                l7.w r3 = p401l7.EnumC43196w.APPEND
                r6.f172401d = r4
                r6.f172402e = r4
                r6.f172403f = r4
                r6.f172404g = r2
                java.lang.Object r6 = p401l7.C43163f0.m136135a(r1, r7, r3, r6)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L67:
                r6 = move-exception
                r3.mo106786e(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C43163f0(Key key, @NotNull AbstractC43179n0<Key, Value> pagingSource, @NotNull C43173k0 config, @NotNull InterfaceC5604i<Unit> retryFlow, InterfaceC43187r0<Key, Value> interfaceC43187r0, PagingState<Key, Value> pagingState, @NotNull Function0<Unit> jumpCallback) {
        Intrinsics.checkNotNullParameter(pagingSource, "pagingSource");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(retryFlow, "retryFlow");
        Intrinsics.checkNotNullParameter(jumpCallback, "jumpCallback");
        this.initialKey = key;
        this.pagingSource = pagingSource;
        this.config = config;
        this.retryFlow = retryFlow;
        this.remoteMediatorConnection = interfaceC43187r0;
        this.previousPagingState = pagingState;
        this.jumpCallback = jumpCallback;
        if (config.jumpThreshold != Integer.MIN_VALUE && !pagingSource.getJumpingSupported()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.");
        }
        this.hintHandler = new C43180o();
        this.pageEventChCollected = new AtomicBoolean(false);
        this.pageEventCh = C88751j.m278926b(-2, null, null, 6, null);
        this.stateHolder = new C43167h0.a<>(config);
        InterfaceC84039a0 interfaceC84039a0M264499b = C84061e2.m264499b(null, 1, null);
        this.pageEventChannelFlowJob = interfaceC84039a0M264499b;
        this.pageEventFlow = C5608k.m25671V(C43158d.m136084a(interfaceC84039a0M264499b, new i(this, null)), new j(this, null));
    }

    /* renamed from: A */
    public final Object m136149A(EnumC43196w enumC43196w, AbstractC43153a1 abstractC43153a1, Continuation<? super Unit> continuation) throws Throwable {
        if (a.f172301a[enumC43196w.ordinal()] == 1) {
            Object objM136157s = m136157s(continuation);
            return objM136157s == C23268a.m68194g() ? objM136157s : Unit.f159932a;
        }
        if (abstractC43153a1 == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        this.hintHandler.m136298a(enumC43196w, abstractC43153a1);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public final Object m136150B(C43167h0<Key, Value> c43167h0, EnumC43196w enumC43196w, AbstractC43192u.Error error, Continuation<? super Unit> continuation) {
        if (Intrinsics.m123810e(c43167h0.getSourceLoadStates().m136077a(enumC43196w), error)) {
            return Unit.f159932a;
        }
        c43167h0.getSourceLoadStates().m136079c(enumC43196w, error);
        Object objMo136340t = this.pageEventCh.mo136340t(new AbstractC43159d0.c(c43167h0.getSourceLoadStates().m136080d(), null), continuation);
        return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
    }

    /* renamed from: C */
    public final Object m136151C(C43167h0<Key, Value> c43167h0, EnumC43196w enumC43196w, Continuation<? super Unit> continuation) {
        AbstractC43192u abstractC43192uM136077a = c43167h0.getSourceLoadStates().m136077a(enumC43196w);
        AbstractC43192u.Loading loading = AbstractC43192u.Loading.f172642b;
        if (Intrinsics.m123810e(abstractC43192uM136077a, loading)) {
            return Unit.f159932a;
        }
        c43167h0.getSourceLoadStates().m136079c(enumC43196w, loading);
        Object objMo136340t = this.pageEventCh.mo136340t(new AbstractC43159d0.c(c43167h0.getSourceLoadStates().m136080d(), null), continuation);
        return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
    }

    /* renamed from: D */
    public final void m136152D(InterfaceC84103o0 interfaceC84103o0) {
        if (this.config.jumpThreshold != Integer.MIN_VALUE) {
            C84086k.m264625d(interfaceC84103o0, null, null, new k(this, null), 3, null);
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new l(this, null), 3, null);
        C84086k.m264625d(interfaceC84103o0, null, null, new m(this, null), 3, null);
    }

    /* renamed from: o */
    public final void m136153o(@NotNull AbstractC43153a1 viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        this.hintHandler.m136301d(viewportHint);
    }

    /* renamed from: p */
    public final void m136154p() {
        InterfaceC84046b2.a.m264439a(this.pageEventChannelFlowJob, null, 1, null);
    }

    /* renamed from: q */
    public final Object m136155q(InterfaceC5604i<Integer> interfaceC5604i, EnumC43196w enumC43196w, Continuation<? super Unit> continuation) {
        Object objCollect = C5608k.m25703p(C43176m.m136255b(C43176m.m136257d(interfaceC5604i, new b(null, this, enumC43196w)), new c(enumC43196w, null))).collect(new d(this, enumC43196w), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136156r(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p401l7.PagingState<Key, Value>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p401l7.C43163f0.f
            if (r0 == 0) goto L13
            r0 = r6
            l7.f0$f r0 = (p401l7.C43163f0.f) r0
            int r1 = r0.f172327i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f172327i = r1
            goto L18
        L13:
            l7.f0$f r0 = new l7.f0$f
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f172325g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f172327i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r5 = r0.f172324f
            iw3.a r5 = (iw3.InterfaceC35699a) r5
            java.lang.Object r1 = r0.f172323e
            l7.h0$a r1 = (p401l7.C43167h0.a) r1
            java.lang.Object r0 = r0.f172322d
            l7.f0 r0 = (p401l7.C43163f0) r0
            kotlin.ResultKt.m122984b(r6)
            r2 = r5
            r5 = r0
            goto L59
        L38:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L40:
            kotlin.ResultKt.m122984b(r6)
            l7.h0$a<Key, Value> r6 = r5.stateHolder
            iw3.a r2 = p401l7.C43167h0.a.m136201a(r6)
            r0.f172322d = r5
            r0.f172323e = r6
            r0.f172324f = r2
            r0.f172327i = r3
            java.lang.Object r0 = r2.mo106785d(r4, r0)
            if (r0 != r1) goto L58
            return r1
        L58:
            r1 = r6
        L59:
            l7.h0 r6 = p401l7.C43167h0.a.m136202b(r1)     // Catch: java.lang.Throwable -> L6b
            l7.o r5 = r5.hintHandler     // Catch: java.lang.Throwable -> L6b
            l7.a1$a r5 = r5.m136299b()     // Catch: java.lang.Throwable -> L6b
            l7.o0 r5 = r6.m136186g(r5)     // Catch: java.lang.Throwable -> L6b
            r2.mo106786e(r4)
            return r5
        L6b:
            r5 = move-exception
            r2.mo106786e(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.m136156r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0155 A[PHI: r0 r1
  0x0155: PHI (r0v12 l7.f0) = (r0v8 l7.f0), (r0v14 l7.f0) binds: [B:47:0x0151, B:26:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x0155: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v1 java.lang.Object) binds: [B:47:0x0151, B:26:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0199 A[Catch: all -> 0x01a7, TryCatch #3 {all -> 0x01a7, blocks: (B:55:0x0175, B:57:0x0199, B:60:0x01aa, B:62:0x01b3), top: B:146:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b3 A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #3 {all -> 0x01a7, blocks: (B:55:0x0175, B:57:0x0199, B:60:0x01aa, B:62:0x01b3), top: B:146:0x0175 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0242  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136157s(kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.m136157s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x06c9, code lost:
    
        r0 = r7;
        r7 = r8;
        r8 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:204:0x0655, B:207:0x0660], limit reached: 252 */
    /* JADX WARN: Path cross not found for [B:210:0x0665, B:213:0x066f], limit reached: 252 */
    /* JADX WARN: Removed duplicated region for block: B:124:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05a3 A[Catch: all -> 0x05d6, TRY_LEAVE, TryCatch #1 {all -> 0x05d6, blocks: (B:177:0x0595, B:179:0x05a3, B:188:0x05dc, B:190:0x05f3, B:192:0x05ff, B:194:0x0607, B:196:0x0614, B:195:0x060e, B:197:0x0617), top: B:248:0x0595 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x05f3 A[Catch: all -> 0x05d6, TryCatch #1 {all -> 0x05d6, blocks: (B:177:0x0595, B:179:0x05a3, B:188:0x05dc, B:190:0x05f3, B:192:0x05ff, B:194:0x0607, B:196:0x0614, B:195:0x060e, B:197:0x0617), top: B:248:0x0595 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0607 A[Catch: all -> 0x05d6, TryCatch #1 {all -> 0x05d6, blocks: (B:177:0x0595, B:179:0x05a3, B:188:0x05dc, B:190:0x05f3, B:192:0x05ff, B:194:0x0607, B:196:0x0614, B:195:0x060e, B:197:0x0617), top: B:248:0x0595 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x060e A[Catch: all -> 0x05d6, TryCatch #1 {all -> 0x05d6, blocks: (B:177:0x0595, B:179:0x05a3, B:188:0x05dc, B:190:0x05f3, B:192:0x05ff, B:194:0x0607, B:196:0x0614, B:195:0x060e, B:197:0x0617), top: B:248:0x0595 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06e2 A[Catch: all -> 0x025d, TRY_ENTER, TryCatch #5 {all -> 0x025d, blocks: (B:43:0x022a, B:68:0x02d9, B:50:0x0240, B:52:0x0250, B:55:0x0261, B:57:0x026b, B:59:0x0284, B:60:0x0287, B:62:0x029f, B:65:0x02bd, B:67:0x02d6, B:240:0x06e2, B:241:0x06e7), top: B:256:0x022a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0325 A[Catch: all -> 0x0349, TRY_LEAVE, TryCatch #3 {all -> 0x0349, blocks: (B:73:0x030c, B:75:0x0325), top: B:252:0x030c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03c5  */
    /* JADX WARN: Type inference failed for: r12v41, types: [java.lang.Object, l7.f0] */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r14v26, types: [l7.f0] */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [iw3.a] */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [T] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v32, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v48, types: [java.lang.Object, l7.f0] */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:221:0x06a0 -> B:259:0x06a4). Please report as a decompilation issue!!! */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136158t(p401l7.EnumC43196w r18, p401l7.GenerationalViewportHint r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.C43163f0.m136158t(l7.w, l7.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC5604i<AbstractC43159d0<Value>> m136159u() {
        return this.pageEventFlow;
    }

    @NotNull
    /* renamed from: v */
    public final AbstractC43179n0<Key, Value> m136160v() {
        return this.pagingSource;
    }

    /* renamed from: w */
    public final InterfaceC43187r0<Key, Value> m136161w() {
        return this.remoteMediatorConnection;
    }

    /* renamed from: x */
    public final AbstractC43179n0.a<Key> m136162x(EnumC43196w loadType, Key key) {
        return AbstractC43179n0.a.INSTANCE.m136290a(loadType, key, loadType == EnumC43196w.REFRESH ? this.config.initialLoadSize : this.config.pageSize, this.config.enablePlaceholders);
    }

    /* renamed from: y */
    public final String m136163y(EnumC43196w loadType, Key loadKey, AbstractC43179n0.b<Key, Value> result) {
        if (result == null) {
            return "End " + loadType + " with loadkey " + loadKey + ". Load CANCELLED.";
        }
        return "End " + loadType + " with loadKey " + loadKey + ". Returned " + result;
    }

    /* renamed from: z */
    public final Key m136164z(C43167h0<Key, Value> c43167h0, EnumC43196w enumC43196w, int i14, int i15) {
        if (i14 == c43167h0.m136189j(enumC43196w) && !(c43167h0.getSourceLoadStates().m136077a(enumC43196w) instanceof AbstractC43192u.Error) && i15 < this.config.prefetchDistance) {
            return enumC43196w == EnumC43196w.PREPEND ? (Key) ((AbstractC43179n0.b.C89925b) CollectionsKt.m123361v0(c43167h0.m136192m())).m136296o() : (Key) ((AbstractC43179n0.b.C89925b) CollectionsKt.m123304G0(c43167h0.m136192m())).m136295n();
        }
        return null;
    }
}
