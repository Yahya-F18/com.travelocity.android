package p760y0;

import androidx.collection.C1770o0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C53432f;
import kotlin.C53461k3;
import kotlin.C53517y2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84454k;
import p760y0.C84459n;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0013\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aI\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a@\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u00020\n2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b!\u0010\"\u001a8\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001c2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&\u001a<\u0010'\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u00020\n2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+\u001a'\u0010.\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/\u001a'\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u0002002\u0006\u0010)\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b2\u00103\u001a3\u00105\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001c*\u0002002\u0006\u00104\u001a\u00028\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b5\u00106\u001a#\u00109\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:\u001a\u000f\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010>\u001a\u0004\u0018\u0001002\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b\u001c\u0010@\u001a\u000f\u0010A\u001a\u00020\u0007H\u0002¢\u0006\u0004\bA\u0010&\u001a\u0017\u0010B\u001a\u00020\u00072\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bB\u0010C\u001a-\u0010D\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\nH\u0001¢\u0006\u0004\bD\u0010E\u001a5\u0010G\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\n2\u0006\u0010F\u001a\u00028\u0000H\u0000¢\u0006\u0004\bG\u0010H\u001a-\u0010I\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\nH\u0000¢\u0006\u0004\bI\u0010E\u001a-\u0010J\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u0002072\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\bJ\u0010E\u001a%\u0010K\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u000200*\u00028\u00002\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\bK\u0010:\u001a\u001f\u0010L\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\bL\u0010M\u001a5\u0010R\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000200\u0018\u00010Q2\u0006\u0010,\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020\u0002H\u0002¢\u0006\u0004\bR\u0010S\u001a\u000f\u0010T\u001a\u00020;H\u0002¢\u0006\u0004\bT\u0010=\u001a)\u0010U\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u0002002\u0006\u00104\u001a\u00028\u00002\u0006\u0010)\u001a\u00020\nH\u0001¢\u0006\u0004\bU\u0010V\u001a!\u0010W\u001a\u00028\u0000\"\b\b\u0000\u0010\u001c*\u0002002\u0006\u00104\u001a\u00028\u0000H\u0001¢\u0006\u0004\bW\u0010X\u001a#\u0010[\u001a\u00020\u0002*\u00020\u00022\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u0000H\u0000¢\u0006\u0004\b[\u0010\\\"/\u0010_\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^\"\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\n0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b\" \u0010i\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bd\u0010e\u0012\u0004\bh\u0010&\u001a\u0004\bf\u0010g\"\u0016\u0010l\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k\"\u0016\u0010n\u001a\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010f\"\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q\"\u001a\u0010v\u001a\b\u0012\u0004\u0012\u0002070s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010u\"4\u0010|\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0y\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070x0w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{\"(\u0010~\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u000e0w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{\">\u0010\u0085\u0001\u001a)\u0012\u000f\u0012\r \u0081\u0001*\u0005\u0018\u00010\u0080\u00010\u0080\u00010\u007fj\u0014\u0012\u000f\u0012\r \u0081\u0001*\u0005\u0018\u00010\u0080\u00010\u0080\u0001`\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001\"%\u0010\u008a\u0001\u001a\u00020\n8\u0000X\u0081\u0004¢\u0006\u0016\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u0012\u0005\b\u0089\u0001\u0010&\u001a\u0005\b\u0088\u0001\u0010\f\"\u001a\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u008f\u0001"}, m122960d2 = {"", "id", "Ly0/n;", "invalid", "c0", "(ILy0/n;)I", "handle", "", "Y", "(I)V", "Ly0/k;", "H", "()Ly0/k;", "previousSnapshot", "Lkotlin/Function1;", "", "readObserver", "", "ownsPreviousSnapshot", "D", "(Ly0/k;Lkotlin/jvm/functions/Function1;Z)Ly0/k;", "parentObserver", "mergeReadObserver", "K", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lkotlin/jvm/functions/Function1;", "writeObserver", "M", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "T", "previousGlobalSnapshot", "Lkotlin/ParameterName;", "name", "block", "a0", "(Ly0/k;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "A", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "B", "()V", "b0", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "snapshot", "g0", "(Ly0/k;)V", "currentSnapshot", "candidateSnapshot", "e0", "(IILy0/n;)Z", "Ly0/i0;", "data", "f0", "(Ly0/i0;ILy0/n;)Z", "r", "W", "(Ly0/i0;ILy0/n;)Ly0/i0;", "Ly0/g0;", "state", "X", "(Ly0/i0;Ly0/g0;)Ly0/i0;", "", "V", "()Ljava/lang/Void;", "d0", "(Ly0/g0;)Ly0/i0;", "(Ly0/g0;)Z", "C", "U", "(Ly0/g0;)V", "h0", "(Ly0/i0;Ly0/g0;Ly0/k;)Ly0/i0;", "candidate", "S", "(Ly0/i0;Ly0/g0;Ly0/k;Ly0/i0;)Ly0/i0;", "O", "P", "N", "Q", "(Ly0/k;Ly0/g0;)V", "Ly0/c;", "applyingSnapshot", "invalidSnapshots", "", "R", "(Ly0/c;Ly0/c;Ly0/n;)Ljava/util/Map;", "Z", "G", "(Ly0/i0;Ly0/k;)Ly0/i0;", "F", "(Ly0/i0;)Ly0/i0;", UrlParamsAndKeys.originKey, "until", "z", "(Ly0/n;II)Ly0/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "emptyLambda", "Ln0/y2;", "b", "Ln0/y2;", "threadSnapshot", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "I", "()Ljava/lang/Object;", "getLock$annotations", "lock", "d", "Ly0/n;", "openSnapshots", "e", "nextSnapshotId", "Ly0/m;", PhoneLaunchActivity.TAG, "Ly0/m;", "pinningTable", "Ly0/a0;", "g", "Ly0/a0;", "extraStateObjects", "", "Lkotlin/Function2;", "", "h", "Ljava/util/List;", "applyObservers", "i", "globalWriteObservers", "Ljava/util/concurrent/atomic/AtomicReference;", "Ly0/a;", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "j", "Ljava/util/concurrent/atomic/AtomicReference;", "currentGlobalSnapshot", "k", "Ly0/k;", "J", "getSnapshotInitializer$annotations", "snapshotInitializer", "Ln0/f;", "l", "Ln0/f;", "pendingApplyObserverCount", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.p */
/* loaded from: classes.dex */
public final class C84461p {

    /* renamed from: a */
    @NotNull
    public static final Function1<C84459n, Unit> f348059a = b.f348072d;

    /* renamed from: b */
    @NotNull
    public static final C53517y2<AbstractC84454k> f348060b = new C53517y2<>();

    /* renamed from: c */
    @NotNull
    public static final Object f348061c = new Object();

    /* renamed from: d */
    @NotNull
    public static C84459n f348062d;

    /* renamed from: e */
    public static int f348063e;

    /* renamed from: f */
    @NotNull
    public static final C84458m f348064f;

    /* renamed from: g */
    @NotNull
    public static final C84435a0<InterfaceC84447g0> f348065g;

    /* renamed from: h */
    @NotNull
    public static List<? extends Function2<? super Set<? extends Object>, ? super AbstractC84454k, Unit>> f348066h;

    /* renamed from: i */
    @NotNull
    public static List<? extends Function1<Object, Unit>> f348067i;

    /* renamed from: j */
    @NotNull
    public static final AtomicReference<C84434a> f348068j;

    /* renamed from: k */
    @NotNull
    public static final AbstractC84454k f348069k;

    /* renamed from: l */
    @NotNull
    public static C53432f f348070l;

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.p$c */
    public static final class c extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Object, Unit> f348073d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Object, Unit> f348074e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
            super(1);
            this.f348073d = function1;
            this.f348074e = function12;
        }

        /* renamed from: a */
        public final void m265875a(@NotNull Object obj) {
            this.f348073d.invoke(obj);
            this.f348074e.invoke(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m265875a(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.p$d */
    public static final class d extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Object, Unit> f348075d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Object, Unit> f348076e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
            super(1);
            this.f348075d = function1;
            this.f348076e = function12;
        }

        /* renamed from: a */
        public final void m265876a(@NotNull Object obj) {
            this.f348075d.invoke(obj);
            this.f348076e.invoke(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m265876a(obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Ly0/k;", "T", "Ly0/n;", "invalid", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly0/n;)Ly0/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: y0.p$e */
    public static final class e<T> extends Lambda implements Function1<C84459n, T> {

        /* renamed from: d */
        public final /* synthetic */ Function1<C84459n, T> f348077d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super C84459n, ? extends T> function1) {
            super(1);
            this.f348077d = function1;
        }

        /* JADX WARN: Incorrect return type in method signature: (Ly0/n;)TT; */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC84454k invoke(@NotNull C84459n c84459n) {
            AbstractC84454k abstractC84454k = (AbstractC84454k) this.f348077d.invoke(c84459n);
            synchronized (C84461p.m265821I()) {
                C84461p.f348062d = C84461p.f348062d.m265810v(abstractC84454k.getId());
                Unit unit = Unit.f159932a;
            }
            return abstractC84454k;
        }
    }

    static {
        C84459n.Companion aVar = C84459n.INSTANCE;
        f348062d = aVar.m265811a();
        f348063e = 2;
        f348064f = new C84458m();
        f348065g = new C84435a0<>();
        f348066h = C41063f.m123527n();
        f348067i = C41063f.m123527n();
        int i14 = f348063e;
        f348063e = i14 + 1;
        C84434a c84434a = new C84434a(i14, aVar.m265811a());
        f348062d = f348062d.m265810v(c84434a.getId());
        AtomicReference<C84434a> atomicReference = new AtomicReference<>(c84434a);
        f348068j = atomicReference;
        f348069k = atomicReference.get();
        f348070l = new C53432f(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T m265813A(kotlin.jvm.functions.Function1<? super p760y0.C84459n, ? extends T> r15) {
        /*
            y0.k r0 = p760y0.C84461p.f348069k
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot"
            kotlin.jvm.internal.Intrinsics.m123813h(r0, r1)
            y0.a r0 = (p760y0.C84434a) r0
            java.lang.Object r0 = m265821I()
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference<y0.a> r1 = p760y0.C84461p.f348068j     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L24
            r2 = r1
            y0.a r2 = (p760y0.C84434a) r2     // Catch: java.lang.Throwable -> L24
            androidx.collection.o0 r2 = r2.mo265702E()     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L27
            n0.f r3 = p760y0.C84461p.f348070l     // Catch: java.lang.Throwable -> L24
            r4 = 1
            r3.m167400a(r4)     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r15 = move-exception
            goto Lb1
        L27:
            r3 = r1
            y0.k r3 = (p760y0.AbstractC84454k) r3     // Catch: java.lang.Throwable -> L24
            java.lang.Object r15 = m265840a0(r3, r15)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            r0 = 0
            if (r2 == 0) goto L5a
            r3 = -1
            java.util.List<? extends kotlin.jvm.functions.Function2<? super java.util.Set<? extends java.lang.Object>, ? super y0.k, kotlin.Unit>> r4 = p760y0.C84461p.f348066h     // Catch: java.lang.Throwable -> L4c
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L4c
            r6 = r0
        L3a:
            if (r6 >= r5) goto L4e
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L4c
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Throwable -> L4c
            java.util.Set r8 = p500p0.C59141e.m185099a(r2)     // Catch: java.lang.Throwable -> L4c
            r7.invoke(r8, r1)     // Catch: java.lang.Throwable -> L4c
            int r6 = r6 + 1
            goto L3a
        L4c:
            r15 = move-exception
            goto L54
        L4e:
            n0.f r1 = p760y0.C84461p.f348070l
            r1.m167400a(r3)
            goto L5a
        L54:
            n0.f r0 = p760y0.C84461p.f348070l
            r0.m167400a(r3)
            throw r15
        L5a:
            java.lang.Object r1 = m265821I()
            monitor-enter(r1)
            m265815C()     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto Lad
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L9e
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L9e
            int r4 = r2.length     // Catch: java.lang.Throwable -> L9e
            int r4 = r4 + (-2)
            if (r4 < 0) goto Lab
            r5 = r0
        L6e:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L9e
            long r8 = ~r6     // Catch: java.lang.Throwable -> L9e
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto La6
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L9e
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r0
        L88:
            if (r10 >= r8) goto La4
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.32E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto La0
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L9e
            y0.g0 r11 = (p760y0.InterfaceC84447g0) r11     // Catch: java.lang.Throwable -> L9e
            m265833U(r11)     // Catch: java.lang.Throwable -> L9e
            goto La0
        L9e:
            r15 = move-exception
            goto Laf
        La0:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L88
        La4:
            if (r8 != r9) goto Lab
        La6:
            if (r5 == r4) goto Lab
            int r5 = r5 + 1
            goto L6e
        Lab:
            kotlin.Unit r0 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L9e
        Lad:
            monitor-exit(r1)
            return r15
        Laf:
            monitor-exit(r1)
            throw r15
        Lb1:
            monitor-exit(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p760y0.C84461p.m265813A(kotlin.jvm.functions.Function1):java.lang.Object");
    }

    /* renamed from: B */
    public static final void m265814B() {
        m265813A(a.f348071d);
    }

    /* renamed from: C */
    public static final void m265815C() {
        C84435a0<InterfaceC84447g0> c84435a0 = f348065g;
        int iM265690e = c84435a0.getSize();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= iM265690e) {
                break;
            }
            C53461k3<InterfaceC84447g0> c53461k3 = c84435a0.m265691f()[i14];
            InterfaceC84447g0 interfaceC84447g0 = c53461k3 != null ? c53461k3.get() : null;
            if (interfaceC84447g0 != null && m265832T(interfaceC84447g0)) {
                if (i15 != i14) {
                    c84435a0.m265691f()[i15] = c53461k3;
                    c84435a0.getHashes()[i15] = c84435a0.getHashes()[i14];
                }
                i15++;
            }
            i14++;
        }
        for (int i16 = i15; i16 < iM265690e; i16++) {
            c84435a0.m265691f()[i16] = null;
            c84435a0.getHashes()[i16] = 0;
        }
        if (i15 != iM265690e) {
            c84435a0.m265692g(i15);
        }
    }

    /* renamed from: D */
    public static final AbstractC84454k m265816D(AbstractC84454k abstractC84454k, Function1<Object, Unit> function1, boolean z14) {
        boolean z15 = abstractC84454k instanceof C84438c;
        if (z15 || abstractC84454k == null) {
            return new C84455k0(z15 ? (C84438c) abstractC84454k : null, function1, null, false, z14);
        }
        return new C84457l0(abstractC84454k, function1, false, z14);
    }

    /* renamed from: E */
    public static /* synthetic */ AbstractC84454k m265817E(AbstractC84454k abstractC84454k, Function1 function1, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m265816D(abstractC84454k, function1, z14);
    }

    @PublishedApi
    @NotNull
    /* renamed from: F */
    public static final <T extends AbstractC84451i0> T m265818F(@NotNull T t14) {
        T t15;
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265767c = companion.m265767c();
        T t16 = (T) m265835W(t14, abstractC84454kM265767c.getId(), abstractC84454kM265767c.getInvalid());
        if (t16 != null) {
            return t16;
        }
        synchronized (m265821I()) {
            AbstractC84454k abstractC84454kM265767c2 = companion.m265767c();
            t15 = (T) m265835W(t14, abstractC84454kM265767c2.getId(), abstractC84454kM265767c2.getInvalid());
        }
        if (t15 != null) {
            return t15;
        }
        m265834V();
        throw new KotlinNothingValueException();
    }

    @PublishedApi
    @NotNull
    /* renamed from: G */
    public static final <T extends AbstractC84451i0> T m265819G(@NotNull T t14, @NotNull AbstractC84454k abstractC84454k) {
        T t15 = (T) m265835W(t14, abstractC84454k.getId(), abstractC84454k.getInvalid());
        if (t15 != null) {
            return t15;
        }
        m265834V();
        throw new KotlinNothingValueException();
    }

    @NotNull
    /* renamed from: H */
    public static final AbstractC84454k m265820H() {
        AbstractC84454k abstractC84454kM167692a = f348060b.m167692a();
        return abstractC84454kM167692a == null ? f348068j.get() : abstractC84454kM167692a;
    }

    @NotNull
    /* renamed from: I */
    public static final Object m265821I() {
        return f348061c;
    }

    @NotNull
    /* renamed from: J */
    public static final AbstractC84454k m265822J() {
        return f348069k;
    }

    /* renamed from: K */
    public static final Function1<Object, Unit> m265823K(Function1<Object, Unit> function1, Function1<Object, Unit> function12, boolean z14) {
        if (!z14) {
            function12 = null;
        }
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new c(function1, function12);
    }

    /* renamed from: L */
    public static /* synthetic */ Function1 m265824L(Function1 function1, Function1 function12, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        return m265823K(function1, function12, z14);
    }

    /* renamed from: M */
    public static final Function1<Object, Unit> m265825M(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new d(function1, function12);
    }

    @NotNull
    /* renamed from: N */
    public static final <T extends AbstractC84451i0> T m265826N(@NotNull T t14, @NotNull InterfaceC84447g0 interfaceC84447g0) {
        T t15 = (T) m265846d0(interfaceC84447g0);
        if (t15 != null) {
            t15.m265743h(Integer.MAX_VALUE);
            return t15;
        }
        T t16 = (T) t14.mo9483d();
        t16.m265743h(Integer.MAX_VALUE);
        t16.m265742g(interfaceC84447g0.getFirstStateRecord());
        Intrinsics.m123813h(t16, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked$lambda$16");
        interfaceC84447g0.prependStateRecord(t16);
        Intrinsics.m123813h(t16, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return t16;
    }

    @NotNull
    /* renamed from: O */
    public static final <T extends AbstractC84451i0> T m265827O(@NotNull T t14, @NotNull InterfaceC84447g0 interfaceC84447g0, @NotNull AbstractC84454k abstractC84454k) {
        T t15;
        synchronized (m265821I()) {
            t15 = (T) m265828P(t14, interfaceC84447g0, abstractC84454k);
        }
        return t15;
    }

    /* renamed from: P */
    public static final <T extends AbstractC84451i0> T m265828P(T t14, InterfaceC84447g0 interfaceC84447g0, AbstractC84454k abstractC84454k) {
        T t15 = (T) m265826N(t14, interfaceC84447g0);
        t15.mo9482c(t14);
        t15.m265743h(abstractC84454k.getId());
        return t15;
    }

    @PublishedApi
    /* renamed from: Q */
    public static final void m265829Q(@NotNull AbstractC84454k abstractC84454k, @NotNull InterfaceC84447g0 interfaceC84447g0) {
        abstractC84454k.mo265723w(abstractC84454k.mo265719j() + 1);
        Function1<Object, Unit> function1Mo265720k = abstractC84454k.mo265720k();
        if (function1Mo265720k != null) {
            function1Mo265720k.invoke(interfaceC84447g0);
        }
    }

    /* renamed from: R */
    public static final Map<AbstractC84451i0, AbstractC84451i0> m265830R(C84438c c84438c, C84438c c84438c2, C84459n c84459n) {
        long[] jArr;
        int i14;
        Map<AbstractC84451i0, AbstractC84451i0> map;
        long[] jArr2;
        int i15;
        Map<AbstractC84451i0, AbstractC84451i0> map2;
        int i16;
        C1770o0<InterfaceC84447g0> c1770o0Mo265702E = c84438c2.mo265702E();
        int id4 = c84438c.getId();
        Map<AbstractC84451i0, AbstractC84451i0> map3 = null;
        if (c1770o0Mo265702E == null) {
            return null;
        }
        C84459n c84459nM265809u = c84438c2.getInvalid().m265810v(c84438c2.getId()).m265809u(c84438c2.m265703F());
        Object[] objArr = c1770o0Mo265702E.elements;
        long[] jArr3 = c1770o0Mo265702E.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i17 = 0;
        while (true) {
            long j14 = jArr3[i17];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i18 = 8;
                int i19 = 8 - ((~(i17 - length)) >>> 31);
                int i24 = 0;
                while (i24 < i19) {
                    if ((255 & j14) < 128) {
                        InterfaceC84447g0 interfaceC84447g0 = (InterfaceC84447g0) objArr[(i17 << 3) + i24];
                        AbstractC84451i0 firstStateRecord = interfaceC84447g0.getFirstStateRecord();
                        map2 = map3;
                        AbstractC84451i0 abstractC84451i0M265835W = m265835W(firstStateRecord, id4, c84459n);
                        if (abstractC84451i0M265835W == null) {
                            i16 = i18;
                        } else {
                            i16 = i18;
                            AbstractC84451i0 abstractC84451i0M265835W2 = m265835W(firstStateRecord, id4, c84459nM265809u);
                            if (abstractC84451i0M265835W2 != null && !Intrinsics.m123810e(abstractC84451i0M265835W, abstractC84451i0M265835W2)) {
                                jArr2 = jArr3;
                                i15 = id4;
                                AbstractC84451i0 abstractC84451i0M265835W3 = m265835W(firstStateRecord, c84438c2.getId(), c84438c2.getInvalid());
                                if (abstractC84451i0M265835W3 == null) {
                                    m265834V();
                                    throw new KotlinNothingValueException();
                                }
                                AbstractC84451i0 abstractC84451i0MergeRecords = interfaceC84447g0.mergeRecords(abstractC84451i0M265835W2, abstractC84451i0M265835W, abstractC84451i0M265835W3);
                                if (abstractC84451i0MergeRecords == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(abstractC84451i0M265835W, abstractC84451i0MergeRecords);
                                map4 = map4;
                            }
                        }
                        jArr2 = jArr3;
                        i15 = id4;
                    } else {
                        jArr2 = jArr3;
                        i15 = id4;
                        map2 = map3;
                        i16 = i18;
                    }
                    j14 >>= i16;
                    i24++;
                    map3 = map2;
                    i18 = i16;
                    jArr3 = jArr2;
                    id4 = i15;
                }
                jArr = jArr3;
                i14 = id4;
                map = map3;
                if (i19 != i18) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                i14 = id4;
                map = map3;
            }
            if (i17 == length) {
                return map4;
            }
            i17++;
            map3 = map;
            jArr3 = jArr;
            id4 = i14;
        }
    }

    @NotNull
    /* renamed from: S */
    public static final <T extends AbstractC84451i0> T m265831S(@NotNull T t14, @NotNull InterfaceC84447g0 interfaceC84447g0, @NotNull AbstractC84454k abstractC84454k, @NotNull T t15) {
        T t16;
        if (abstractC84454k.mo265718i()) {
            abstractC84454k.mo265721p(interfaceC84447g0);
        }
        int id4 = abstractC84454k.getId();
        if (t15.getSnapshotId() == id4) {
            return t15;
        }
        synchronized (m265821I()) {
            t16 = (T) m265826N(t14, interfaceC84447g0);
        }
        t16.m265743h(id4);
        if (t15.getSnapshotId() != 1) {
            abstractC84454k.mo265721p(interfaceC84447g0);
        }
        return t16;
    }

    /* renamed from: T */
    public static final boolean m265832T(InterfaceC84447g0 interfaceC84447g0) {
        AbstractC84451i0 abstractC84451i0;
        int iM265795e = f348064f.m265795e(f348063e);
        AbstractC84451i0 abstractC84451i02 = null;
        AbstractC84451i0 firstStateRecord = null;
        int i14 = 0;
        for (AbstractC84451i0 firstStateRecord2 = interfaceC84447g0.getFirstStateRecord(); firstStateRecord2 != null; firstStateRecord2 = firstStateRecord2.getNext()) {
            int iM265741f = firstStateRecord2.getSnapshotId();
            if (iM265741f != 0) {
                if (iM265741f >= iM265795e) {
                    i14++;
                } else if (abstractC84451i02 == null) {
                    i14++;
                    abstractC84451i02 = firstStateRecord2;
                } else {
                    if (firstStateRecord2.getSnapshotId() < abstractC84451i02.getSnapshotId()) {
                        abstractC84451i0 = abstractC84451i02;
                        abstractC84451i02 = firstStateRecord2;
                    } else {
                        abstractC84451i0 = firstStateRecord2;
                    }
                    if (firstStateRecord == null) {
                        firstStateRecord = interfaceC84447g0.getFirstStateRecord();
                        AbstractC84451i0 abstractC84451i03 = firstStateRecord;
                        while (true) {
                            if (firstStateRecord == null) {
                                firstStateRecord = abstractC84451i03;
                                break;
                            }
                            if (firstStateRecord.getSnapshotId() >= iM265795e) {
                                break;
                            }
                            if (abstractC84451i03.getSnapshotId() < firstStateRecord.getSnapshotId()) {
                                abstractC84451i03 = firstStateRecord;
                            }
                            firstStateRecord = firstStateRecord.getNext();
                        }
                    }
                    abstractC84451i02.m265743h(0);
                    abstractC84451i02.mo9482c(firstStateRecord);
                    abstractC84451i02 = abstractC84451i0;
                }
            }
        }
        return i14 > 1;
    }

    /* renamed from: U */
    public static final void m265833U(InterfaceC84447g0 interfaceC84447g0) {
        if (m265832T(interfaceC84447g0)) {
            f348065g.m265686a(interfaceC84447g0);
        }
    }

    /* renamed from: V */
    public static final Void m265834V() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* renamed from: W */
    public static final <T extends AbstractC84451i0> T m265835W(T t14, int i14, C84459n c84459n) {
        T t15 = null;
        while (t14 != null) {
            if (m265850f0(t14, i14, c84459n) && (t15 == null || t15.getSnapshotId() < t14.getSnapshotId())) {
                t15 = t14;
            }
            t14 = (T) t14.getNext();
        }
        if (t15 != null) {
            return t15;
        }
        return null;
    }

    @NotNull
    /* renamed from: X */
    public static final <T extends AbstractC84451i0> T m265836X(@NotNull T t14, @NotNull InterfaceC84447g0 interfaceC84447g0) {
        T t15;
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265767c = companion.m265767c();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265767c.mo265717h();
        if (function1Mo265717h != null) {
            function1Mo265717h.invoke(interfaceC84447g0);
        }
        T t16 = (T) m265835W(t14, abstractC84454kM265767c.getId(), abstractC84454kM265767c.getInvalid());
        if (t16 != null) {
            return t16;
        }
        synchronized (m265821I()) {
            AbstractC84454k abstractC84454kM265767c2 = companion.m265767c();
            AbstractC84451i0 firstStateRecord = interfaceC84447g0.getFirstStateRecord();
            Intrinsics.m123813h(firstStateRecord, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            t15 = (T) m265835W(firstStateRecord, abstractC84454kM265767c2.getId(), abstractC84454kM265767c2.getInvalid());
            if (t15 == null) {
                m265834V();
                throw new KotlinNothingValueException();
            }
        }
        return t15;
    }

    /* renamed from: Y */
    public static final void m265837Y(int i14) {
        f348064f.m265796f(i14);
    }

    /* renamed from: Z */
    public static final Void m265838Z() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* renamed from: a0 */
    public static final <T> T m265840a0(AbstractC84454k abstractC84454k, Function1<? super C84459n, ? extends T> function1) {
        T tInvoke = function1.invoke(f348062d.m265806q(abstractC84454k.getId()));
        synchronized (m265821I()) {
            int i14 = f348063e;
            f348063e = i14 + 1;
            f348062d = f348062d.m265806q(abstractC84454k.getId());
            f348068j.set(new C84434a(i14, f348062d));
            abstractC84454k.mo265678d();
            f348062d = f348062d.m265810v(i14);
            Unit unit = Unit.f159932a;
        }
        return tInvoke;
    }

    /* renamed from: b0 */
    public static final <T extends AbstractC84454k> T m265842b0(Function1<? super C84459n, ? extends T> function1) {
        return (T) m265813A(new e(function1));
    }

    /* renamed from: c0 */
    public static final int m265844c0(int i14, @NotNull C84459n c84459n) {
        int iM265791a;
        int iM265808t = c84459n.m265808t(i14);
        synchronized (m265821I()) {
            iM265791a = f348064f.m265791a(iM265808t);
        }
        return iM265791a;
    }

    /* renamed from: d0 */
    public static final AbstractC84451i0 m265846d0(InterfaceC84447g0 interfaceC84447g0) {
        int iM265795e = f348064f.m265795e(f348063e) - 1;
        C84459n c84459nM265811a = C84459n.INSTANCE.m265811a();
        AbstractC84451i0 abstractC84451i0 = null;
        for (AbstractC84451i0 firstStateRecord = interfaceC84447g0.getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.getNext()) {
            if (firstStateRecord.getSnapshotId() != 0) {
                if (m265850f0(firstStateRecord, iM265795e, c84459nM265811a)) {
                    if (abstractC84451i0 == null) {
                        abstractC84451i0 = firstStateRecord;
                    } else if (firstStateRecord.getSnapshotId() >= abstractC84451i0.getSnapshotId()) {
                        return abstractC84451i0;
                    }
                }
            }
            return firstStateRecord;
        }
        return null;
    }

    /* renamed from: e0 */
    public static final boolean m265848e0(int i14, int i15, C84459n c84459n) {
        return (i15 == 0 || i15 > i14 || c84459n.m265807s(i15)) ? false : true;
    }

    /* renamed from: f0 */
    public static final boolean m265850f0(AbstractC84451i0 abstractC84451i0, int i14, C84459n c84459n) {
        return m265848e0(i14, abstractC84451i0.getSnapshotId(), c84459n);
    }

    /* renamed from: g0 */
    public static final void m265852g0(AbstractC84454k abstractC84454k) {
        int iM265795e;
        if (f348062d.m265807s(abstractC84454k.getId())) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Snapshot is not open: id=");
        sb4.append(abstractC84454k.getId());
        sb4.append(", disposed=");
        sb4.append(abstractC84454k.getDisposed());
        sb4.append(", applied=");
        C84438c c84438c = abstractC84454k instanceof C84438c ? (C84438c) abstractC84454k : null;
        sb4.append(c84438c != null ? Boolean.valueOf(c84438c.m265701D()) : "read-only");
        sb4.append(", lowestPin=");
        synchronized (m265821I()) {
            iM265795e = f348064f.m265795e(-1);
        }
        sb4.append(iM265795e);
        throw new IllegalStateException(sb4.toString().toString());
    }

    @PublishedApi
    @NotNull
    /* renamed from: h0 */
    public static final <T extends AbstractC84451i0> T m265854h0(@NotNull T t14, @NotNull InterfaceC84447g0 interfaceC84447g0, @NotNull AbstractC84454k abstractC84454k) {
        T t15;
        if (abstractC84454k.mo265718i()) {
            abstractC84454k.mo265721p(interfaceC84447g0);
        }
        int id4 = abstractC84454k.getId();
        T t16 = (T) m265835W(t14, id4, abstractC84454k.getInvalid());
        if (t16 == null) {
            m265834V();
            throw new KotlinNothingValueException();
        }
        if (t16.getSnapshotId() == abstractC84454k.getId()) {
            return t16;
        }
        synchronized (m265821I()) {
            t15 = (T) m265835W(interfaceC84447g0.getFirstStateRecord(), id4, abstractC84454k.getInvalid());
            if (t15 == null) {
                m265834V();
                throw new KotlinNothingValueException();
            }
            if (t15.getSnapshotId() != id4) {
                t15 = (T) m265828P(t15, interfaceC84447g0, abstractC84454k);
            }
        }
        Intrinsics.m123813h(t15, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (t16.getSnapshotId() != 1) {
            abstractC84454k.mo265721p(interfaceC84447g0);
        }
        return t15;
    }

    @NotNull
    /* renamed from: z */
    public static final C84459n m265872z(@NotNull C84459n c84459n, int i14, int i15) {
        while (i14 < i15) {
            c84459n = c84459n.m265810v(i14);
            i14++;
        }
        return c84459n;
    }

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly0/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly0/n;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.p$a */
    public static final class a extends Lambda implements Function1<C84459n, Unit> {

        /* renamed from: d */
        public static final a f348071d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C84459n c84459n) {
            m265873a(c84459n);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m265873a(@NotNull C84459n c84459n) {
        }
    }

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly0/n;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly0/n;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y0.p$b */
    public static final class b extends Lambda implements Function1<C84459n, Unit> {

        /* renamed from: d */
        public static final b f348072d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C84459n c84459n) {
            m265874a(c84459n);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m265874a(@NotNull C84459n c84459n) {
        }
    }
}
