package hw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.AbstractC20909z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.InterfaceC84067f3;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84094m;
import xv3.InterfaceC84098n;

/* compiled from: Select.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\r\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001>B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u000e\u0018\u00010\u0015R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\u0018\u0010\nJ!\u0010\u001a\u001a\u00020\f2\u0010\u0010\u0019\u001a\f0\u0015R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00028\u0000H\u0091@¢\u0006\u0004\b\u001c\u0010\nJ2\u0010!\u001a\u00020\f*\u00020\u001d2\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001eH\u0096\u0002¢\u0006\u0004\b!\u0010\"JD\u0010&\u001a\u00020\f\"\u0004\b\u0001\u0010#*\b\u0012\u0004\u0012\u00028\u00010$2\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00040%H\u0096\u0002¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\f*\f0\u0015R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J#\u00103\u001a\u00020\f2\n\u00101\u001a\u0006\u0012\u0002\b\u0003002\u0006\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b5\u0010\u000eJ!\u00107\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u0002092\u0006\u0010\u000b\u001a\u00020\u00042\b\u00106\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010@\u001a\u0004\bA\u0010BR(\u0010E\u001a\u0014\u0012\u000e\u0012\f0\u0015R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010FR\u0016\u0010J\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010FR\u0014\u0010N\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00040\u00048\u0002X\u0082\u0004¨\u0006P"}, m122960d2 = {"Lhw3/i;", "R", "Lxv3/m;", "Lhw3/c;", "", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clauseObject", "", "k", "(Ljava/lang/Object;)V", "z", "w", "internalResult", "", "y", "(Ljava/lang/Object;Ljava/lang/Object;)I", "Lhw3/i$a;", "r", "(Ljava/lang/Object;)Lhw3/i$a;", "m", "selectedClause", "l", "(Lhw3/i$a;)V", "o", "Lhw3/d;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "b", "(Lhw3/d;Lkotlin/jvm/functions/Function1;)V", "Q", "Lhw3/f;", "Lkotlin/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhw3/f;Lkotlin/jvm/functions/Function2;)V", "", "reregister", "u", "(Lhw3/i$a;Z)V", "Lxv3/g1;", "disposableHandle", "n", "(Lxv3/g1;)V", "Lcw3/z;", "segment", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(Lcw3/z;I)V", "e", "result", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lhw3/l;", "x", "(Ljava/lang/Object;Ljava/lang/Object;)Lhw3/l;", "", "cause", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "", "Ljava/util/List;", "clauses", "Ljava/lang/Object;", "disposableHandleOrSegment", "g", "I", "indexInSegment", "h", "t", "()Z", "isSelected", "state", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: hw3.i */
/* loaded from: classes11.dex */
public class C33248i<R> implements InterfaceC84094m, InterfaceC33242c<R>, InterfaceC33249j, InterfaceC84067f3 {

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f125249i = AtomicReferenceFieldUpdater.newUpdater(C33248i.class, Object.class, "state$volatile");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* renamed from: f, reason: from kotlin metadata */
    public Object disposableHandleOrSegment;
    private volatile /* synthetic */ Object state$volatile = C33250k.f125269b;

    /* renamed from: e, reason: from kotlin metadata */
    public List<C33248i<R>.a> clauses = new ArrayList(2);

    /* renamed from: g, reason: from kotlin metadata */
    public int indexInSegment = -1;

    /* renamed from: h, reason: from kotlin metadata */
    public Object internalResult = C33250k.f125272e;

    /* compiled from: Select.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001BÆ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012U\u0010\u000b\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\n\u0012U\u0010\u000e\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\r\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000f\u001a\u00020\u0001\u0012u\u0010\u0014\u001aq\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0010\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\"J?\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010%Rc\u0010\u000b\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&Rc\u0010\u000e\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0083\u0001\u0010\u0014\u001aq\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0010\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010%R\u0016\u0010-\u001a\u00020*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lhw3/i$a;", "", "clauseObject", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lhw3/j;", "select", "param", "", "Lkotlinx/coroutines/selects/RegistrationFunction;", "regFunc", "clauseResult", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "processResFunc", "block", "internalResult", "", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "onCancellationConstructor", "<init>", "(Lhw3/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "Lhw3/i;", "", "e", "(Lhw3/i;)Z", "result", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "argument", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhw3/j;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function3;", PhoneLaunchActivity.TAG, "g", "disposableHandleOrSegment", "", "h", "I", "indexInSegment", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hw3.i$a */
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final Object clauseObject;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Function3<Object, InterfaceC33249j<?>, Object, Unit> regFunc;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Function3<Object, Object, Object, Object> processResFunc;

        /* renamed from: d, reason: from kotlin metadata */
        public final Object param;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Object block;

        /* renamed from: f, reason: from kotlin metadata */
        @JvmField
        public final Function3<InterfaceC33249j<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> onCancellationConstructor;

        /* renamed from: g, reason: from kotlin metadata */
        @JvmField
        public Object disposableHandleOrSegment;

        /* renamed from: h, reason: from kotlin metadata */
        @JvmField
        public int indexInSegment = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Object obj, @NotNull Function3<Object, ? super InterfaceC33249j<?>, Object, Unit> function3, @NotNull Function3<Object, Object, Object, ? extends Object> function32, Object obj2, @NotNull Object obj3, Function3<? super InterfaceC33249j<?>, Object, Object, ? extends Function3<? super Throwable, Object, ? super CoroutineContext, Unit>> function33) {
            this.clauseObject = obj;
            this.regFunc = function3;
            this.processResFunc = function32;
            this.param = obj2;
            this.block = obj3;
            this.onCancellationConstructor = function33;
        }

        /* renamed from: a */
        public final Function3<Throwable, Object, CoroutineContext, Unit> m98493a(@NotNull InterfaceC33249j<?> select, Object internalResult) {
            Function3<InterfaceC33249j<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> function3 = this.onCancellationConstructor;
            if (function3 != null) {
                return function3.invoke(select, this.param, internalResult);
            }
            return null;
        }

        /* renamed from: b */
        public final void m98494b() {
            Object obj = this.disposableHandleOrSegment;
            C33248i<R> c33248i = C33248i.this;
            if (obj instanceof AbstractC20909z) {
                ((AbstractC20909z) obj).mo61180s(this.indexInSegment, null, c33248i.getContext());
                return;
            }
            InterfaceC84070g1 interfaceC84070g1 = obj instanceof InterfaceC84070g1 ? (InterfaceC84070g1) obj : null;
            if (interfaceC84070g1 != null) {
                interfaceC84070g1.dispose();
            }
        }

        /* renamed from: c */
        public final Object m98495c(Object obj, @NotNull Continuation<? super R> continuation) {
            Object obj2 = this.block;
            if (this.param == C33250k.m98506i()) {
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((Function1) obj2).invoke(continuation);
            }
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) obj2).invoke(obj, continuation);
        }

        /* renamed from: d */
        public final Object m98496d(Object result) {
            return this.processResFunc.invoke(this.clauseObject, this.param, result);
        }

        /* renamed from: e */
        public final boolean m98497e(@NotNull C33248i<R> select) {
            this.regFunc.invoke(this.clauseObject, select, this.param);
            return select.internalResult == C33250k.f125272e;
        }
    }

    /* compiled from: Select.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.selects.SelectImplementation", m123675f = "Select.kt", m123676l = {453, 456}, m123677m = "doSelectSuspend")
    /* renamed from: hw3.i$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f125264d;

        /* renamed from: e */
        public /* synthetic */ Object f125265e;

        /* renamed from: f */
        public final /* synthetic */ C33248i<R> f125266f;

        /* renamed from: g */
        public int f125267g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C33248i<R> c33248i, Continuation<? super b> continuation) {
            super(continuation);
            this.f125266f = c33248i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f125265e = obj;
            this.f125267g |= Integer.MIN_VALUE;
            return this.f125266f.m98486q(this);
        }
    }

    public C33248i(@NotNull CoroutineContext coroutineContext) {
        this.context = coroutineContext;
    }

    @PublishedApi
    /* renamed from: p */
    public static /* synthetic */ <R> Object m98473p(C33248i<R> c33248i, Continuation<? super R> continuation) {
        return c33248i.m98475t() ? c33248i.m98483m(continuation) : c33248i.m98486q(continuation);
    }

    /* renamed from: t */
    private final boolean m98475t() {
        return f125249i.get(this) instanceof a;
    }

    /* renamed from: v */
    public static /* synthetic */ void m98476v(C33248i c33248i, a aVar, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c33248i.m98488u(aVar, z14);
    }

    @Override // xv3.InterfaceC84094m
    /* renamed from: a */
    public void mo98477a(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f125249i;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == C33250k.f125270c) {
                return;
            }
        } while (!C56828b.m177246a(atomicReferenceFieldUpdater, this, obj, C33250k.f125271d));
        List<C33248i<R>.a> list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m98494b();
        }
        this.internalResult = C33250k.f125272e;
        this.clauses = null;
    }

    @Override // hw3.InterfaceC33242c
    /* renamed from: b */
    public void mo98463b(@NotNull InterfaceC33243d interfaceC33243d, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1) {
        m98476v(this, new a(interfaceC33243d.getClauseObject(), interfaceC33243d.mo98467c(), interfaceC33243d.mo98466b(), C33250k.m98506i(), function1, interfaceC33243d.mo98465a()), false, 1, null);
    }

    @Override // hw3.InterfaceC33242c
    /* renamed from: c */
    public <Q> void mo98464c(@NotNull InterfaceC33245f<? extends Q> interfaceC33245f, @NotNull Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        m98476v(this, new a(interfaceC33245f.getClauseObject(), interfaceC33245f.mo98467c(), interfaceC33245f.mo98466b(), null, function2, interfaceC33245f.mo98465a()), false, 1, null);
    }

    @Override // xv3.InterfaceC84067f3
    /* renamed from: d */
    public void mo98478d(@NotNull AbstractC20909z<?> segment, int index) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = index;
    }

    @Override // hw3.InterfaceC33249j
    /* renamed from: e */
    public void mo98479e(Object internalResult) {
        this.internalResult = internalResult;
    }

    @Override // hw3.InterfaceC33249j
    /* renamed from: f */
    public boolean mo98480f(@NotNull Object clauseObject, Object result) {
        return m98491y(clauseObject, result) == 0;
    }

    @Override // hw3.InterfaceC33249j
    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    /* renamed from: k */
    public final void m98481k(Object clauseObject) {
        List<C33248i<R>.a> list = this.clauses;
        Intrinsics.m123812g(list);
        List<C33248i<R>.a> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).clauseObject == clauseObject) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + clauseObject).toString());
            }
        }
    }

    /* renamed from: l */
    public final void m98482l(C33248i<R>.a selectedClause) {
        List<C33248i<R>.a> list = this.clauses;
        if (list == null) {
            return;
        }
        for (C33248i<R>.a aVar : list) {
            if (aVar != selectedClause) {
                aVar.m98494b();
            }
        }
        f125249i.set(this, C33250k.f125270c);
        this.internalResult = C33250k.f125272e;
        this.clauses = null;
    }

    /* renamed from: m */
    public final Object m98483m(Continuation<? super R> continuation) {
        Object obj = f125249i.get(this);
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C33248i<R>.a aVar = (a) obj;
        Object obj2 = this.internalResult;
        m98482l(aVar);
        return aVar.m98495c(aVar.m98496d(obj2), continuation);
    }

    /* renamed from: n */
    public void m98484n(@NotNull InterfaceC84070g1 disposableHandle) {
        this.disposableHandleOrSegment = disposableHandle;
    }

    @PublishedApi
    /* renamed from: o */
    public Object m98485o(@NotNull Continuation<? super R> continuation) {
        return m98473p(this, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m98486q(kotlin.coroutines.Continuation<? super R> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof hw3.C33248i.b
            if (r0 == 0) goto L13
            r0 = r6
            hw3.i$b r0 = (hw3.C33248i.b) r0
            int r1 = r0.f125267g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f125267g = r1
            goto L18
        L13:
            hw3.i$b r0 = new hw3.i$b
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f125265e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f125267g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f125264d
            hw3.i r5 = (hw3.C33248i) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4a
        L3c:
            kotlin.ResultKt.m122984b(r6)
            r0.f125264d = r5
            r0.f125267g = r4
            java.lang.Object r6 = r5.m98492z(r0)
            if (r6 != r1) goto L4a
            goto L55
        L4a:
            r6 = 0
            r0.f125264d = r6
            r0.f125267g = r3
            java.lang.Object r5 = r5.m98483m(r0)
            if (r5 != r1) goto L56
        L55:
            return r1
        L56:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hw3.C33248i.m98486q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: r */
    public final C33248i<R>.a m98487r(Object clauseObject) {
        List<C33248i<R>.a> list = this.clauses;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((a) next).clauseObject == clauseObject) {
                obj = next;
                break;
            }
        }
        C33248i<R>.a aVar = (a) obj;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + clauseObject + " is not found").toString());
    }

    @JvmName
    /* renamed from: u */
    public final void m98488u(@NotNull C33248i<R>.a aVar, boolean z14) {
        if (f125249i.get(this) instanceof a) {
            return;
        }
        if (!z14) {
            m98481k(aVar.clauseObject);
        }
        if (!aVar.m98497e(this)) {
            f125249i.set(this, aVar);
            return;
        }
        if (!z14) {
            List<C33248i<R>.a> list = this.clauses;
            Intrinsics.m123812g(list);
            list.add(aVar);
        }
        aVar.disposableHandleOrSegment = this.disposableHandleOrSegment;
        aVar.indexInSegment = this.indexInSegment;
        this.disposableHandleOrSegment = null;
        this.indexInSegment = -1;
    }

    /* renamed from: w */
    public final void m98489w(Object clauseObject) {
        C33248i<R>.a aVarM98487r = m98487r(clauseObject);
        Intrinsics.m123812g(aVarM98487r);
        aVarM98487r.disposableHandleOrSegment = null;
        aVarM98487r.indexInSegment = -1;
        m98488u(aVarM98487r, true);
    }

    @NotNull
    /* renamed from: x */
    public final EnumC33251l m98490x(@NotNull Object clauseObject, Object result) {
        return C33250k.m98498a(m98491y(clauseObject, result));
    }

    /* renamed from: y */
    public final int m98491y(Object clauseObject, Object internalResult) {
        while (true) {
            Object obj = f125249i.get(this);
            if (obj instanceof InterfaceC84098n) {
                C33248i<R>.a aVarM98487r = m98487r(clauseObject);
                if (aVarM98487r == null) {
                    continue;
                } else {
                    Function3<Throwable, Object, CoroutineContext, Unit> function3M98493a = aVarM98487r.m98493a(this, internalResult);
                    if (C56828b.m177246a(f125249i, this, obj, aVarM98487r)) {
                        this.internalResult = internalResult;
                        if (C33250k.m98507j((InterfaceC84098n) obj, function3M98493a)) {
                            return 0;
                        }
                        this.internalResult = C33250k.f125272e;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.m123810e(obj, C33250k.f125270c) || (obj instanceof a)) {
                    return 3;
                }
                if (Intrinsics.m123810e(obj, C33250k.f125271d)) {
                    return 2;
                }
                if (Intrinsics.m123810e(obj, C33250k.f125269b)) {
                    if (C56828b.m177246a(f125249i, this, obj, C41062e.m123518e(clauseObject))) {
                        return 1;
                    }
                } else {
                    if (!(obj instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj).toString());
                    }
                    if (C56828b.m177246a(f125249i, this, obj, CollectionsKt.m123320W0((Collection) obj, clauseObject))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r5 = r0.m264711u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r5 != du3.C23268a.m68194g()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        kotlin.coroutines.jvm.internal.DebugProbesKt.c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r5 != du3.C23268a.m68194g()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        return kotlin.Unit.f159932a;
     */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m98492z(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            xv3.p r0 = new xv3.p
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r6)
            r2 = 1
            r0.<init>(r1, r2)
            r0.m264689B()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = m98471i()
        L11:
            java.lang.Object r2 = r1.get(r5)
            cw3.c0 r3 = hw3.C33250k.m98504g()
            if (r2 != r3) goto L29
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = m98471i()
            boolean r2 = p462o2.C56828b.m177246a(r3, r5, r2, r0)
            if (r2 == 0) goto L11
            xv3.C84114r.m264728c(r0, r5)
            goto L62
        L29:
            boolean r3 = r2 instanceof java.util.List
            if (r3 == 0) goto L4f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = m98471i()
            cw3.c0 r4 = hw3.C33250k.m98504g()
            boolean r3 = p462o2.C56828b.m177246a(r3, r5, r2, r4)
            if (r3 == 0) goto L11
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L41:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L11
            java.lang.Object r3 = r2.next()
            m98472j(r5, r3)
            goto L41
        L4f:
            boolean r1 = r2 instanceof hw3.C33248i.a
            if (r1 == 0) goto L79
            kotlin.Unit r1 = kotlin.Unit.f159932a
            hw3.i$a r2 = (hw3.C33248i.a) r2
            java.lang.Object r3 = m98470h(r5)
            kotlin.jvm.functions.Function3 r5 = r2.m98493a(r5, r3)
            r0.mo106805L(r1, r5)
        L62:
            java.lang.Object r5 = r0.m264711u()
            java.lang.Object r0 = du3.C23268a.m68194g()
            if (r5 != r0) goto L6f
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r6)
        L6f:
            java.lang.Object r6 = du3.C23268a.m68194g()
            if (r5 != r6) goto L76
            return r5
        L76:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        L79:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "unexpected state: "
            r6.append(r0)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hw3.C33248i.m98492z(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
