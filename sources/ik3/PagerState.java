package ik3;

import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.LazyListState;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: PagerState.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 <2\u00020\u0001:\u00013B\u0011\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0015JD\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019¢\u0006\u0002\b\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R+\u00102\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u0005R+\u00106\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u0010\u0005R!\u0010:\u001a\u00020\u00028GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0011\u00107\u0012\u0004\b9\u0010\u0015\u001a\u0004\b8\u00100R\u001b\u0010>\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u0010=R/\u0010D\u001a\u0004\u0018\u00010\u00022\b\u0010,\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010.\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR?\u0010K\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010E2\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010E8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010.\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010N\u001a\u0004\u0018\u00010L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010MR\u0016\u0010P\u001a\u0004\u0018\u00010L8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010MR\u0011\u0010T\u001a\u00020Q8F¢\u0006\u0006\u001a\u0004\bR\u0010SR$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00028G@@X\u0086\u000e¢\u0006\f\u001a\u0004\b?\u00100\"\u0004\bU\u0010\u0005R\u0014\u0010W\u001a\u00020V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006Y"}, m122960d2 = {"Lik3/f;", "Landroidx/compose/foundation/gestures/n0;", "", "currentPage", "<init>", "(I)V", "value", "", "name", "", "p", "(ILjava/lang/String;)V", "", "q", "(FLjava/lang/String;)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "pageOffset", "d", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "y", "()V", "o", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "dispatchRawDelta", "(F)F", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/lazy/LazyListState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/LazyListState;", "k", "()Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "<set-?>", "b", "Ln0/i1;", "n", "()I", "x", "_currentPage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "w", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "Ln0/d3;", "m", "getPageCount$annotations", "pageCount", "e", "h", "()F", "currentPageOffset", PhoneLaunchActivity.TAG, "getAnimationTargetPage", "()Ljava/lang/Integer;", "t", "(Ljava/lang/Integer;)V", "animationTargetPage", "Lkotlin/Function0;", "g", "getFlingAnimationTarget$pager_release", "()Lkotlin/jvm/functions/Function0;", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/jvm/functions/Function0;)V", "flingAnimationTarget", "Landroidx/compose/foundation/lazy/l;", "()Landroidx/compose/foundation/lazy/l;", "currentPageLayoutInfo", "l", "mostVisiblePageLayoutInfo", "La0/j;", "i", "()La0/j;", "interactionSource", "u", "", "isScrollInProgress", "()Z", "pager_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ik3.f, reason: from toString */
/* loaded from: classes10.dex */
public final class PagerState implements InterfaceC1928n0 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    @NotNull
    public static final InterfaceC81233k<PagerState, ?> f132860i = C81223a.m256787a(a.f132868d, b.f132869d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyListState lazyListState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _currentPage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 itemSpacing;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 pageCount;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 currentPageOffset;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 animationTargetPage;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 flingAnimationTarget;

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Lik3/f;", "it", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Lik3/f;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, PagerState, List<? extends Object>> {

        /* renamed from: d */
        public static final a f132868d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(@NotNull InterfaceC81235m listSaver, @NotNull PagerState it) {
            Intrinsics.checkNotNullParameter(listSaver, "$this$listSaver");
            Intrinsics.checkNotNullParameter(it, "it");
            return C41062e.m123518e(Integer.valueOf(it.m104309f()));
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "it", "Lik3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lik3/f;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.f$b */
    public static final class b extends Lambda implements Function1<List<? extends Object>, PagerState> {

        /* renamed from: d */
        public static final b f132869d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PagerState invoke(@NotNull List<? extends Object> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object obj = it.get(0);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Int");
            return new PagerState(((Integer) obj).intValue());
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lik3/f$c;", "", "<init>", "()V", "Lx0/k;", "Lik3/f;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "pager_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ik3.f$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<PagerState, ?> m104330a() {
            return PagerState.f132860i;
        }

        public Companion() {
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.accompanist.pager.PagerState", m123675f = "PagerState.kt", m123676l = {239, 244, 247, SuggestionResultType.REGION, 262, 274}, m123677m = "animateScrollToPage")
    /* renamed from: ik3.f$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f132870d;

        /* renamed from: e */
        public int f132871e;

        /* renamed from: f */
        public int f132872f;

        /* renamed from: g */
        public float f132873g;

        /* renamed from: h */
        public /* synthetic */ Object f132874h;

        /* renamed from: j */
        public int f132876j;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f132874h = obj;
            this.f132876j |= Integer.MIN_VALUE;
            return PagerState.this.m104308d(0, 0.0f, this);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.accompanist.pager.PagerState$animateScrollToPage$3", m123675f = "PagerState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ik3.f$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132877d;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f132877d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ik3.f$f */
    public static final class f extends Lambda implements Function0<Float> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            float fM123978p;
            if (PagerState.this.m104310g() != null) {
                fM123978p = C41123b.m123978p((-r0.getOffset()) / (r0.getSize() + PagerState.this.m104313j()), -0.5f, 0.5f);
            } else {
                fM123978p = 0.0f;
            }
            return Float.valueOf(fM123978p);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ik3.f$g */
    public static final class g extends Lambda implements Function0<Integer> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(PagerState.this.getLazyListState().m7718t().mo7670e());
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.google.accompanist.pager.PagerState", m123675f = "PagerState.kt", m123676l = {309, 315}, m123677m = "scrollToPage")
    /* renamed from: ik3.f$h */
    public static final class h extends ContinuationImpl {

        /* renamed from: d */
        public Object f132880d;

        /* renamed from: e */
        public float f132881e;

        /* renamed from: f */
        public /* synthetic */ Object f132882f;

        /* renamed from: h */
        public int f132884h;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f132882f = obj;
            this.f132884h |= Integer.MIN_VALUE;
            return PagerState.this.m104321r(0, 0.0f, this);
        }
    }

    /* compiled from: PagerState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.google.accompanist.pager.PagerState$scrollToPage$2$1", m123675f = "PagerState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ik3.f$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f132885d;

        /* renamed from: e */
        public /* synthetic */ Object f132886e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2135l f132887f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f132888g;

        /* renamed from: h */
        public final /* synthetic */ float f132889h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC2135l interfaceC2135l, PagerState pagerState, float f14, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f132887f = interfaceC2135l;
            this.f132888g = pagerState;
            this.f132889h = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            i iVar = new i(this.f132887f, this.f132888g, this.f132889h, continuation);
            iVar.f132886e = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f132885d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ((InterfaceC1916h0) this.f132886e).mo6809a((this.f132887f.getSize() + this.f132888g.m104313j()) * this.f132889h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PagerState() {
        this(0, 1, null);
    }

    /* renamed from: e */
    public static /* synthetic */ Object m104306e(PagerState pagerState, int i14, float f14, Continuation continuation, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            f14 = 0.0f;
        }
        return pagerState.m104308d(i14, f14, continuation);
    }

    /* renamed from: s */
    public static /* synthetic */ Object m104307s(PagerState pagerState, int i14, float f14, Continuation continuation, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            f14 = 0.0f;
        }
        return pagerState.m104321r(i14, f14, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01c8, code lost:
    
        if (r13.m7707g(r12, r11, r4) != r0) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:70:0x017b, B:71:0x018b, B:73:0x0191, B:76:0x019f, B:78:0x01a3, B:80:0x01ae, B:53:0x00fb, B:54:0x010b, B:56:0x0111, B:60:0x0120, B:62:0x0124, B:65:0x0142, B:67:0x014e, B:31:0x007a, B:44:0x00bf, B:46:0x00cb, B:49:0x00dd, B:34:0x008b, B:36:0x00a0, B:38:0x00a4, B:41:0x00ab, B:40:0x00a8), top: B:89:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dd A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:70:0x017b, B:71:0x018b, B:73:0x0191, B:76:0x019f, B:78:0x01a3, B:80:0x01ae, B:53:0x00fb, B:54:0x010b, B:56:0x0111, B:60:0x0120, B:62:0x0124, B:65:0x0142, B:67:0x014e, B:31:0x007a, B:44:0x00bf, B:46:0x00cb, B:49:0x00dd, B:34:0x008b, B:36:0x00a0, B:38:0x00a4, B:41:0x00ab, B:40:0x00a8), top: B:89:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:70:0x017b, B:71:0x018b, B:73:0x0191, B:76:0x019f, B:78:0x01a3, B:80:0x01ae, B:53:0x00fb, B:54:0x010b, B:56:0x0111, B:60:0x0120, B:62:0x0124, B:65:0x0142, B:67:0x014e, B:31:0x007a, B:44:0x00bf, B:46:0x00cb, B:49:0x00dd, B:34:0x008b, B:36:0x00a0, B:38:0x00a4, B:41:0x00ab, B:40:0x00a8), top: B:89:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:70:0x017b, B:71:0x018b, B:73:0x0191, B:76:0x019f, B:78:0x01a3, B:80:0x01ae, B:53:0x00fb, B:54:0x010b, B:56:0x0111, B:60:0x0120, B:62:0x0124, B:65:0x0142, B:67:0x014e, B:31:0x007a, B:44:0x00bf, B:46:0x00cb, B:49:0x00dd, B:34:0x008b, B:36:0x00a0, B:38:0x00a4, B:41:0x00ab, B:40:0x00a8), top: B:89:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0142 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:70:0x017b, B:71:0x018b, B:73:0x0191, B:76:0x019f, B:78:0x01a3, B:80:0x01ae, B:53:0x00fb, B:54:0x010b, B:56:0x0111, B:60:0x0120, B:62:0x0124, B:65:0x0142, B:67:0x014e, B:31:0x007a, B:44:0x00bf, B:46:0x00cb, B:49:0x00dd, B:34:0x008b, B:36:0x00a0, B:38:0x00a4, B:41:0x00ab, B:40:0x00a8), top: B:89:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:14:0x0033, B:70:0x017b, B:71:0x018b, B:73:0x0191, B:76:0x019f, B:78:0x01a3, B:80:0x01ae, B:53:0x00fb, B:54:0x010b, B:56:0x0111, B:60:0x0120, B:62:0x0124, B:65:0x0142, B:67:0x014e, B:31:0x007a, B:44:0x00bf, B:46:0x00cb, B:49:0x00dd, B:34:0x008b, B:36:0x00a0, B:38:0x00a4, B:41:0x00ab, B:40:0x00a8), top: B:89:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011f A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m104308d(int r11, float r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ik3.PagerState.m104308d(int, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.lazyListState.dispatchRawDelta(delta);
    }

    /* renamed from: f */
    public final int m104309f() {
        return m104317n();
    }

    /* renamed from: g */
    public final InterfaceC2135l m104310g() {
        InterfaceC2135l interfaceC2135lPrevious;
        List<InterfaceC2135l> listMo7673h = this.lazyListState.m7718t().mo7673h();
        ListIterator<InterfaceC2135l> listIterator = listMo7673h.listIterator(listMo7673h.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                interfaceC2135lPrevious = null;
                break;
            }
            interfaceC2135lPrevious = listIterator.previous();
            if (interfaceC2135lPrevious.getIndex() == m104309f()) {
                break;
            }
        }
        return interfaceC2135lPrevious;
    }

    /* renamed from: h */
    public final float m104311h() {
        return ((Number) this.currentPageOffset.getValue()).floatValue();
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC0014j m104312i() {
        return this.lazyListState.m7715q();
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.lazyListState.isScrollInProgress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final int m104313j() {
        return ((Number) this.itemSpacing.getValue()).intValue();
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final LazyListState getLazyListState() {
        return this.lazyListState;
    }

    /* renamed from: l */
    public final InterfaceC2135l m104315l() {
        Object obj;
        InterfaceC2204q interfaceC2204qM7718t = this.lazyListState.m7718t();
        Iterator<T> it = interfaceC2204qM7718t.mo7673h().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                InterfaceC2135l interfaceC2135l = (InterfaceC2135l) next;
                int iMin = Math.min(interfaceC2135l.getOffset() + interfaceC2135l.getSize(), interfaceC2204qM7718t.mo7674i() - interfaceC2204qM7718t.mo7668c()) - Math.max(interfaceC2135l.getOffset(), 0);
                do {
                    Object next2 = it.next();
                    InterfaceC2135l interfaceC2135l2 = (InterfaceC2135l) next2;
                    int iMin2 = Math.min(interfaceC2135l2.getOffset() + interfaceC2135l2.getSize(), interfaceC2204qM7718t.mo7674i() - interfaceC2204qM7718t.mo7668c()) - Math.max(interfaceC2135l2.getOffset(), 0);
                    if (iMin < iMin2) {
                        next = next2;
                        iMin = iMin2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (InterfaceC2135l) obj;
    }

    /* renamed from: m */
    public final int m104316m() {
        return ((Number) this.pageCount.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final int m104317n() {
        return ((Number) this._currentPage.getValue()).intValue();
    }

    /* renamed from: o */
    public final void m104318o() {
        m104322t(null);
    }

    /* renamed from: p */
    public final void m104319p(int value, String name) {
        if (value >= 0) {
            return;
        }
        throw new IllegalArgumentException((name + '[' + value + "] must be >= 0").toString());
    }

    /* renamed from: q */
    public final void m104320q(float value, String name) {
        if (-1.0f > value || value > 1.0f) {
            throw new IllegalArgumentException((name + " must be >= -1 and <= 1").toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m104321r(int r9, float r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof ik3.PagerState.h
            if (r0 == 0) goto L14
            r0 = r11
            ik3.f$h r0 = (ik3.PagerState.h) r0
            int r1 = r0.f132884h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f132884h = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            ik3.f$h r0 = new ik3.f$h
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r4.f132882f
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f132884h
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L49
            if (r1 == r2) goto L3e
            if (r1 != r7) goto L36
            java.lang.Object r8 = r4.f132880d
            ik3.f r8 = (ik3.PagerState) r8
            kotlin.ResultKt.m122984b(r11)     // Catch: java.lang.Throwable -> L32
            goto L99
        L32:
            r0 = move-exception
            r9 = r0
            goto La5
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            float r10 = r4.f132881e
            java.lang.Object r8 = r4.f132880d
            ik3.f r8 = (ik3.PagerState) r8
            kotlin.ResultKt.m122984b(r11)     // Catch: java.lang.Throwable -> L32
        L47:
            r1 = r8
            goto L70
        L49:
            kotlin.ResultKt.m122984b(r11)
            java.lang.String r11 = "page"
            r8.m104319p(r9, r11)
            java.lang.String r11 = "pageOffset"
            r8.m104320q(r10, r11)
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r9)     // Catch: java.lang.Throwable -> L32
            r8.m104322t(r11)     // Catch: java.lang.Throwable -> L32
            androidx.compose.foundation.lazy.LazyListState r1 = r8.lazyListState     // Catch: java.lang.Throwable -> L32
            r4.f132880d = r8     // Catch: java.lang.Throwable -> L32
            r4.f132881e = r10     // Catch: java.lang.Throwable -> L32
            r4.f132884h = r2     // Catch: java.lang.Throwable -> L32
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r9
            java.lang.Object r9 = androidx.compose.foundation.lazy.LazyListState.m7687H(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L32
            if (r9 != r0) goto L47
            goto L97
        L70:
            r1.m104327y()     // Catch: java.lang.Throwable -> L9b
            float r8 = java.lang.Math.abs(r10)     // Catch: java.lang.Throwable -> L9b
            r9 = 953267991(0x38d1b717, float:1.0E-4)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L9f
            androidx.compose.foundation.lazy.l r8 = r1.m104310g()     // Catch: java.lang.Throwable -> L9b
            if (r8 == 0) goto L9f
            ik3.f$i r3 = new ik3.f$i     // Catch: java.lang.Throwable -> L9b
            r9 = 0
            r3.<init>(r8, r1, r10, r9)     // Catch: java.lang.Throwable -> L9b
            r4.f132880d = r1     // Catch: java.lang.Throwable -> L9b
            r4.f132884h = r7     // Catch: java.lang.Throwable -> L9b
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r8 = androidx.compose.foundation.gestures.InterfaceC1928n0.m6972a(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9b
            if (r8 != r0) goto L98
        L97:
            return r0
        L98:
            r8 = r1
        L99:
            r1 = r8
            goto L9f
        L9b:
            r0 = move-exception
            r9 = r0
            r8 = r1
            goto La5
        L9f:
            r1.m104318o()
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        La5:
            r8.m104318o()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ik3.PagerState.m104321r(int, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public Object scroll(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super InterfaceC1916h0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objScroll = this.lazyListState.scroll(enumC2657v0, function2, continuation);
        return objScroll == C23268a.m68194g() ? objScroll : Unit.f159932a;
    }

    /* renamed from: t */
    public final void m104322t(Integer num) {
        this.animationTargetPage.setValue(num);
    }

    @NotNull
    public String toString() {
        return "PagerState(pageCount=" + m104316m() + ", currentPage=" + m104309f() + ", currentPageOffset=" + m104311h() + ')';
    }

    /* renamed from: u */
    public final void m104323u(int i14) {
        if (i14 != m104317n()) {
            m104326x(i14);
        }
    }

    /* renamed from: v */
    public final void m104324v(Function0<Integer> function0) {
        this.flingAnimationTarget.setValue(function0);
    }

    /* renamed from: w */
    public final void m104325w(int i14) {
        this.itemSpacing.setValue(Integer.valueOf(i14));
    }

    /* renamed from: x */
    public final void m104326x(int i14) {
        this._currentPage.setValue(Integer.valueOf(i14));
    }

    /* renamed from: y */
    public final void m104327y() {
        InterfaceC2135l interfaceC2135lM104315l = m104315l();
        if (interfaceC2135lM104315l != null) {
            m104323u(interfaceC2135lM104315l.getIndex());
        }
    }

    public PagerState(int i14) {
        this.lazyListState = new LazyListState(i14, 0, 2, null);
        this._currentPage = C53513x2.m167685f(Integer.valueOf(i14), null, 2, null);
        this.itemSpacing = C53513x2.m167685f(0, null, 2, null);
        this.pageCount = C53493s2.m167617d(new g());
        this.currentPageOffset = C53493s2.m167617d(new f());
        this.animationTargetPage = C53513x2.m167685f(null, null, 2, null);
        this.flingAnimationTarget = C53513x2.m167685f(null, null, 2, null);
    }

    public /* synthetic */ PagerState(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14);
    }
}
