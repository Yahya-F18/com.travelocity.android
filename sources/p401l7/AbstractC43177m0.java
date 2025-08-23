package p401l7;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41399e;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;
import p401l7.C43169i0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;

/* compiled from: PagingDataDiffer.kt */
@Metadata(m122959d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001U\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0019\u001a\u00020\u00182\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010%\u001a\u0004\u0018\u00010\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\"\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180#H¦@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001c\u0010-\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010,\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0004\b-\u0010.J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u00020\u00182\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00180#¢\u0006\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180#0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010R\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\"\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001f\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Z0Y8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00180`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, m122960d2 = {"Ll7/m0;", "", "T", "Ll7/j;", "differCallback", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "Ll7/l0;", "cachedPagingData", "<init>", "(Ll7/j;Lkotlin/coroutines/CoroutineContext;Ll7/l0;)V", "", "Ll7/x0;", "pages", "", "placeholdersBefore", "placeholdersAfter", "", "dispatchLoadStates", "Ll7/v;", "sourceLoadStates", "mediatorLoadStates", "Ll7/q;", "newHintReceiver", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;IIZLl7/v;Ll7/v;Ll7/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "source", "mediator", "r", "(Ll7/v;Ll7/v;)V", "Ll7/c0;", "previousList", "newList", "lastAccessedIndex", "Lkotlin/Function0;", "onListPresentable", "w", "(Ll7/c0;Ll7/c0;ILkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "()Z", "pagingData", "q", "(Ll7/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "s", "(I)Ljava/lang/Object;", "Ll7/s;", "x", "()Ll7/s;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "p", "(Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/j;", "b", "Lkotlin/coroutines/CoroutineContext;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll7/q;", "hintReceiver", "Ll7/y0;", "d", "Ll7/y0;", "uiReceiver", "Ll7/i0;", "e", "Ll7/i0;", "presenter", "Ll7/a0;", PhoneLaunchActivity.TAG, "Ll7/a0;", "combinedLoadStatesCollection", "Ljava/util/concurrent/CopyOnWriteArrayList;", "g", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onPagesUpdatedListeners", "Ll7/v0;", "h", "Ll7/v0;", "collectFromRunner", "i", "Z", "lastAccessedIndexUnfulfilled", "j", "I", "l7/m0$e", "k", "Ll7/m0$e;", "processPageEventCallback", "Law3/s0;", "Ll7/g;", "l", "Law3/s0;", "t", "()Law3/s0;", "loadStateFlow", "Law3/d0;", "m", "Law3/d0;", "_onPagesUpdatedFlow", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.m0 */
/* loaded from: classes12.dex */
public abstract class AbstractC43177m0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43170j differCallback;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext mainContext;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC43184q hintReceiver;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC43201y0 uiReceiver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C43169i0<T> presenter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C43152a0 combinedLoadStatesCollection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<Function0<Unit>> onPagesUpdatedListeners;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C43195v0 collectFromRunner;

    /* renamed from: i, reason: from kotlin metadata */
    public volatile boolean lastAccessedIndexUnfulfilled;

    /* renamed from: j, reason: from kotlin metadata */
    public volatile int lastAccessedIndex;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final e processPageEventCallback;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CombinedLoadStates> loadStateFlow;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Unit> _onPagesUpdatedFlow;

    /* compiled from: PagingDataDiffer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.m0$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC43177m0<T> f172543d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC43177m0<T> abstractC43177m0) {
            super(0);
            this.f172543d = abstractC43177m0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f172543d._onPagesUpdatedFlow.mo25601h(Unit.f159932a);
        }
    }

    /* compiled from: PagingDataDiffer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "T", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.PagingDataDiffer$collectFrom$2", m123675f = "PagingDataDiffer.kt", m123676l = {140}, m123677m = "invokeSuspend")
    /* renamed from: l7.m0$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172544d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC43177m0<T> f172545e;

        /* renamed from: f */
        public final /* synthetic */ C43175l0<T> f172546f;

        /* compiled from: PagingDataDiffer.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Ll7/d0;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/d0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: l7.m0$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ AbstractC43177m0<T> f172547d;

            /* renamed from: e */
            public final /* synthetic */ C43175l0<T> f172548e;

            /* compiled from: PagingDataDiffer.kt */
            @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.paging.PagingDataDiffer$collectFrom$2$1$2", m123675f = "PagingDataDiffer.kt", m123676l = {159, 169, 186}, m123677m = "invokeSuspend")
            @SourceDebugExtension
            /* renamed from: l7.m0$b$a$a, reason: collision with other inner class name */
            public static final class C89922a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f172549d;

                /* renamed from: e */
                public final /* synthetic */ AbstractC43159d0<T> f172550e;

                /* renamed from: f */
                public final /* synthetic */ AbstractC43177m0<T> f172551f;

                /* renamed from: g */
                public final /* synthetic */ C43175l0<T> f172552g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89922a(AbstractC43159d0<T> abstractC43159d0, AbstractC43177m0<T> abstractC43177m0, C43175l0<T> c43175l0, Continuation<? super C89922a> continuation) {
                    super(2, continuation);
                    this.f172550e = abstractC43159d0;
                    this.f172551f = abstractC43177m0;
                    this.f172552g = c43175l0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89922a(this.f172550e, this.f172551f, this.f172552g, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
                
                    if (r0.m136281v(r1, r2, r4, true, r5, r6, r7, r10) == r9) goto L32;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x00c0, code lost:
                
                    if (r0.m136281v(r1, 0, 0, r4, r5, r6, r7, r10) == r9) goto L32;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
                
                    if (xv3.C84077h3.m264599a(r10) == r9) goto L32;
                 */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00eb  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00f6  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                    /*
                        Method dump skipped, instructions count: 524
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p401l7.AbstractC43177m0.b.a.C89922a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89922a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(AbstractC43177m0<T> abstractC43177m0, C43175l0<T> c43175l0) {
                this.f172547d = abstractC43177m0;
                this.f172548e = c43175l0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull AbstractC43159d0<T> abstractC43159d0, @NotNull Continuation<? super Unit> continuation) {
                InterfaceC43198x interfaceC43198xM136366a = C43200y.m136366a();
                if (interfaceC43198xM136366a != null && interfaceC43198xM136366a.mo136360b(2)) {
                    interfaceC43198xM136366a.mo136359a(2, "Collected " + abstractC43159d0, null);
                }
                Object objM264606g = C84078i.m264606g(this.f172547d.mainContext, new C89922a(abstractC43159d0, this.f172547d, this.f172548e, null), continuation);
                return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC43177m0<T> abstractC43177m0, C43175l0<T> c43175l0, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f172545e = abstractC43177m0;
            this.f172546f = c43175l0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new b(this.f172545e, this.f172546f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172544d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f172545e.uiReceiver = this.f172546f.getUiReceiver();
                InterfaceC5604i<AbstractC43159d0<T>> interfaceC5604iM136247d = this.f172546f.m136247d();
                a aVar = new a(this.f172545e, this.f172546f);
                this.f172544d = 1;
                if (interfaceC5604iM136247d.collect(aVar, this) == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PagingDataDiffer.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.paging.PagingDataDiffer", m123675f = "PagingDataDiffer.kt", m123676l = {460}, m123677m = "presentNewList")
    /* renamed from: l7.m0$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f172553d;

        /* renamed from: e */
        public Object f172554e;

        /* renamed from: f */
        public Object f172555f;

        /* renamed from: g */
        public Object f172556g;

        /* renamed from: h */
        public Object f172557h;

        /* renamed from: i */
        public boolean f172558i;

        /* renamed from: j */
        public /* synthetic */ Object f172559j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC43177m0<T> f172560k;

        /* renamed from: l */
        public int f172561l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC43177m0<T> abstractC43177m0, Continuation<? super c> continuation) {
            super(continuation);
            this.f172560k = abstractC43177m0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f172559j = obj;
            this.f172561l |= Integer.MIN_VALUE;
            return this.f172560k.m136281v(null, 0, 0, false, null, null, null, this);
        }
    }

    /* compiled from: PagingDataDiffer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "T", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.m0$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC43177m0<T> f172562d;

        /* renamed from: e */
        public final /* synthetic */ C43169i0<T> f172563e;

        /* renamed from: f */
        public final /* synthetic */ Ref.BooleanRef f172564f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC43184q f172565g;

        /* renamed from: h */
        public final /* synthetic */ LoadStates f172566h;

        /* renamed from: i */
        public final /* synthetic */ List<TransformablePage<T>> f172567i;

        /* renamed from: j */
        public final /* synthetic */ int f172568j;

        /* renamed from: k */
        public final /* synthetic */ int f172569k;

        /* renamed from: l */
        public final /* synthetic */ LoadStates f172570l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC43177m0<T> abstractC43177m0, C43169i0<T> c43169i0, Ref.BooleanRef booleanRef, InterfaceC43184q interfaceC43184q, LoadStates loadStates, List<TransformablePage<T>> list, int i14, int i15, LoadStates loadStates2) {
            super(0);
            this.f172562d = abstractC43177m0;
            this.f172563e = c43169i0;
            this.f172564f = booleanRef;
            this.f172565g = interfaceC43184q;
            this.f172566h = loadStates;
            this.f172567i = list;
            this.f172568j = i14;
            this.f172569k = i15;
            this.f172570l = loadStates2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<T> listM136362b;
            List<T> listM136362b2;
            this.f172562d.presenter = this.f172563e;
            this.f172564f.f160321d = true;
            this.f172562d.hintReceiver = this.f172565g;
            LoadStates loadStates = this.f172566h;
            List<TransformablePage<T>> list = this.f172567i;
            int i14 = this.f172568j;
            int i15 = this.f172569k;
            InterfaceC43184q interfaceC43184q = this.f172565g;
            LoadStates loadStates2 = this.f172570l;
            InterfaceC43198x interfaceC43198xM136366a = C43200y.m136366a();
            if (interfaceC43198xM136366a == null || !interfaceC43198xM136366a.mo136360b(3)) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Presenting data:\n                            |   first item: ");
            TransformablePage transformablePage = (TransformablePage) CollectionsKt.firstOrNull(list);
            sb4.append((transformablePage == null || (listM136362b2 = transformablePage.m136362b()) == null) ? null : CollectionsKt.firstOrNull(listM136362b2));
            sb4.append("\n                            |   last item: ");
            TransformablePage transformablePage2 = (TransformablePage) CollectionsKt.m123306I0(list);
            sb4.append((transformablePage2 == null || (listM136362b = transformablePage2.m136362b()) == null) ? null : CollectionsKt.m123306I0(listM136362b));
            sb4.append("\n                            |   placeholdersBefore: ");
            sb4.append(i14);
            sb4.append("\n                            |   placeholdersAfter: ");
            sb4.append(i15);
            sb4.append("\n                            |   hintReceiver: ");
            sb4.append(interfaceC43184q);
            sb4.append("\n                            |   sourceLoadStates: ");
            sb4.append(loadStates2);
            sb4.append("\n                        ");
            String string = sb4.toString();
            if (loadStates != null) {
                string = string + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            interfaceC43198xM136366a.mo136359a(3, C41399e.m130389h(string + "|)", null, 1, null), null);
        }
    }

    /* compiled from: PagingDataDiffer.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007J!\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"l7/m0$e", "Ll7/i0$b;", "", "position", "count", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Ll7/v;", "source", "mediator", "e", "(Ll7/v;Ll7/v;)V", "Ll7/w;", "loadType", "", "fromMediator", "Ll7/u;", "loadState", "d", "(Ll7/w;ZLl7/u;)V", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.m0$e */
    public static final class e implements C43169i0.b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC43177m0<T> f172571a;

        public e(AbstractC43177m0<T> abstractC43177m0) {
            this.f172571a = abstractC43177m0;
        }

        @Override // p401l7.C43169i0.b
        /* renamed from: a */
        public void mo136226a(int position, int count) {
            this.f172571a.differCallback.mo136231a(position, count);
        }

        @Override // p401l7.C43169i0.b
        /* renamed from: b */
        public void mo136227b(int position, int count) {
            this.f172571a.differCallback.mo136232b(position, count);
        }

        @Override // p401l7.C43169i0.b
        /* renamed from: c */
        public void mo136228c(int position, int count) {
            this.f172571a.differCallback.mo136233c(position, count);
        }

        @Override // p401l7.C43169i0.b
        /* renamed from: d */
        public void mo136229d(@NotNull EnumC43196w loadType, boolean fromMediator, @NotNull AbstractC43192u loadState) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            this.f172571a.combinedLoadStatesCollection.m136057g(loadType, fromMediator, loadState);
        }

        @Override // p401l7.C43169i0.b
        /* renamed from: e */
        public void mo136230e(@NotNull LoadStates source, LoadStates mediator) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.f172571a.m136277r(source, mediator);
        }
    }

    public AbstractC43177m0(@NotNull InterfaceC43170j differCallback, @NotNull CoroutineContext mainContext, C43175l0<T> c43175l0) {
        AbstractC43159d0.b<T> bVarM136246c;
        Intrinsics.checkNotNullParameter(differCallback, "differCallback");
        Intrinsics.checkNotNullParameter(mainContext, "mainContext");
        this.differCallback = differCallback;
        this.mainContext = mainContext;
        this.presenter = C43169i0.INSTANCE.m136225a(c43175l0 != null ? c43175l0.m136246c() : null);
        C43152a0 c43152a0 = new C43152a0();
        if (c43175l0 != null && (bVarM136246c = c43175l0.m136246c()) != null) {
            c43152a0.m136056f(bVarM136246c.getSourceLoadStates(), bVarM136246c.getMediatorLoadStates());
        }
        this.combinedLoadStatesCollection = c43152a0;
        this.onPagesUpdatedListeners = new CopyOnWriteArrayList<>();
        this.collectFromRunner = new C43195v0(false, 1, null);
        this.processPageEventCallback = new e(this);
        this.loadStateFlow = c43152a0.m136055e();
        this._onPagesUpdatedFlow = C5609k0.m25714a(0, 64, EnumC88742a.f367005e);
        m136275p(new a(this));
    }

    /* renamed from: p */
    public final void m136275p(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPagesUpdatedListeners.add(listener);
    }

    /* renamed from: q */
    public final Object m136276q(@NotNull C43175l0<T> c43175l0, @NotNull Continuation<? super Unit> continuation) {
        Object objM136350c = C43195v0.m136350c(this.collectFromRunner, 0, new b(this, c43175l0, null), continuation, 1, null);
        return objM136350c == C23268a.m68194g() ? objM136350c : Unit.f159932a;
    }

    /* renamed from: r */
    public final void m136277r(@NotNull LoadStates source, LoadStates mediator) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.combinedLoadStatesCollection.m136056f(source, mediator);
    }

    /* renamed from: s */
    public final T m136278s(int index) {
        this.lastAccessedIndexUnfulfilled = true;
        this.lastAccessedIndex = index;
        InterfaceC43198x interfaceC43198xM136366a = C43200y.m136366a();
        if (interfaceC43198xM136366a != null && interfaceC43198xM136366a.mo136360b(2)) {
            interfaceC43198xM136366a.mo136359a(2, "Accessing item index[" + index + ']', null);
        }
        InterfaceC43184q interfaceC43184q = this.hintReceiver;
        if (interfaceC43184q != null) {
            interfaceC43184q.mo136125a(this.presenter.m136208b(index));
        }
        return this.presenter.m136213g(index);
    }

    @NotNull
    /* renamed from: t */
    public final InterfaceC5625s0<CombinedLoadStates> m136279t() {
        return this.loadStateFlow;
    }

    /* renamed from: u */
    public boolean m136280u() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136281v(java.util.List<p401l7.TransformablePage<T>> r17, int r18, int r19, boolean r20, p401l7.LoadStates r21, p401l7.LoadStates r22, p401l7.InterfaceC43184q r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p401l7.AbstractC43177m0.m136281v(java.util.List, int, int, boolean, l7.v, l7.v, l7.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: w */
    public abstract Object mo136282w(@NotNull InterfaceC43157c0<T> interfaceC43157c0, @NotNull InterfaceC43157c0<T> interfaceC43157c02, int i14, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Integer> continuation);

    @NotNull
    /* renamed from: x */
    public final C43188s<T> m136283x() {
        return this.presenter.m136224r();
    }
}
