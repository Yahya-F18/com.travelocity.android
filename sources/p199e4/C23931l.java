package p199e4;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import iw3.InterfaceC35699a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import xv3.C84146z;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84138x;

/* compiled from: SingleProcessDataStore.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 W*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u001a35B\u0081\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012?\b\u0002\u0010\u0011\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t0\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u001a\u001a\u00028\u000021\u0010\u0019\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010(J\u0013\u0010\u0018\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010(J\u0013\u0010*\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010(J\u0013\u0010+\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010(JN\u0010.\u001a\u00028\u000021\u0010\u0019\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t2\u0006\u0010-\u001a\u00020,H\u0082@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010>\u001a\b\u0012\u0004\u0012\u00028\u0000098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR&\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000I0H8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bJ\u0010K\u0012\u0004\bL\u0010MRR\u0010Q\u001a;\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bO\u0010PR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006X"}, m122960d2 = {"Le4/l;", "T", "Le4/e;", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Le4/j;", "serializer", "", "Lkotlin/Function2;", "Le4/h;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "Le4/a;", "corruptionHandler", "Lxv3/o0;", "scope", "<init>", "(Lkotlin/jvm/functions/Function0;Le4/j;Ljava/util/List;Le4/a;Lxv3/o0;)V", "t", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newData", "z", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le4/l$b$a;", "read", "r", "(Le4/l$b$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Le4/l$b$b;", "update", "s", "(Le4/l$b$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Defaults.ABLY_VERSION_PARAM, "x", "w", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "y", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "(Ljava/io/File;)V", "Lkotlin/jvm/functions/Function0;", "b", "Le4/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le4/a;", "d", "Lxv3/o0;", "Law3/i;", "e", "Law3/i;", "getData", "()Law3/i;", "data", "", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "SCRATCH_SUFFIX", "g", "Lkotlin/Lazy;", "q", "()Ljava/io/File;", "file", "Law3/e0;", "Le4/m;", "h", "Law3/e0;", "getDownstreamFlow$annotations", "()V", "downstreamFlow", "i", "Ljava/util/List;", "initTasks", "Le4/k;", "Le4/l$b;", "j", "Le4/k;", "actor", "k", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.l */
/* loaded from: classes.dex */
public final class C23931l<T> implements InterfaceC23924e<T> {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: l */
    @NotNull
    public static final Set<String> f83969l = new LinkedHashSet();

    /* renamed from: m */
    @NotNull
    public static final Object f83970m = new Object();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<File> produceFile;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23929j<T> serializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23920a<T> corruptionHandler;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<T> data;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String SCRATCH_SUFFIX;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy file;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC23932m<T>> downstreamFlow;

    /* renamed from: i, reason: from kotlin metadata */
    public List<? extends Function2<? super InterfaceC23927h<T>, ? super Continuation<? super Unit>, ? extends Object>> initTasks;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C23930k<b<T>> actor;

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Le4/l$a;", "", "<init>", "()V", "", "", "activeFiles", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Set<String> m70398a() {
            return C23931l.f83969l;
        }

        @NotNull
        /* renamed from: b */
        public final Object m70399b() {
            return C23931l.f83970m;
        }

        public Companion() {
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m122960d2 = {"Le4/l$b;", "T", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Le4/l$b$a;", "Le4/l$b$b;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.l$b */
    public static abstract class b<T> {

        /* compiled from: SingleProcessDataStore.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m122960d2 = {"Le4/l$b$a;", "T", "Le4/l$b;", "Le4/m;", "lastState", "<init>", "(Le4/m;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le4/m;", "()Le4/m;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: e4.l$b$a */
        public static final class a<T> extends b<T> {

            /* renamed from: a, reason: from kotlin metadata */
            public final AbstractC23932m<T> lastState;

            public a(AbstractC23932m<T> abstractC23932m) {
                super(null);
                this.lastState = abstractC23932m;
            }

            /* renamed from: a */
            public AbstractC23932m<T> m70400a() {
                return this.lastState;
            }
        }

        /* compiled from: SingleProcessDataStore.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002Bc\u00121\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011RE\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m122960d2 = {"Le4/l$b$b;", "T", "Le4/l$b;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "Lxv3/x;", "ack", "Le4/m;", "lastState", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "<init>", "(Lkotlin/jvm/functions/Function2;Lxv3/x;Le4/m;Lkotlin/coroutines/CoroutineContext;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "d", "()Lkotlin/jvm/functions/Function2;", "b", "Lxv3/x;", "()Lxv3/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Le4/m;", "()Le4/m;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: e4.l$b$b, reason: collision with other inner class name */
        public static final class C89649b<T> extends b<T> {

            /* renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final Function2<T, Continuation<? super T>, Object> transform;

            /* renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC84138x<T> ack;

            /* renamed from: c, reason: from kotlin metadata */
            public final AbstractC23932m<T> lastState;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final CoroutineContext callerContext;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89649b(@NotNull Function2<? super T, ? super Continuation<? super T>, ? extends Object> transform, @NotNull InterfaceC84138x<T> ack, AbstractC23932m<T> abstractC23932m, @NotNull CoroutineContext callerContext) {
                super(null);
                Intrinsics.checkNotNullParameter(transform, "transform");
                Intrinsics.checkNotNullParameter(ack, "ack");
                Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                this.transform = transform;
                this.ack = ack;
                this.lastState = abstractC23932m;
                this.callerContext = callerContext;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC84138x<T> m70401a() {
                return this.ack;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final CoroutineContext getCallerContext() {
                return this.callerContext;
            }

            /* renamed from: c */
            public AbstractC23932m<T> m70403c() {
                return this.lastState;
            }

            @NotNull
            /* renamed from: d */
            public final Function2<T, Continuation<? super T>, Object> m70404d() {
                return this.transform;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fJ'\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Le4/l$c;", "Ljava/io/OutputStream;", "Ljava/io/FileOutputStream;", "fileOutputStream", "<init>", "(Ljava/io/FileOutputStream;)V", "", "b", "", "write", "(I)V", "", "([B)V", "bytes", "off", "len", "([BII)V", "close", "()V", "flush", "d", "Ljava/io/FileOutputStream;", "getFileOutputStream", "()Ljava/io/FileOutputStream;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.l$c */
    public static final class c extends OutputStream {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final FileOutputStream fileOutputStream;

        public c(@NotNull FileOutputStream fileOutputStream) {
            Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
            this.fileOutputStream = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public void write(int b14) throws IOException {
            this.fileOutputStream.write(b14);
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] b14) throws IOException {
            Intrinsics.checkNotNullParameter(b14, "b");
            this.fileOutputStream.write(b14);
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] bytes, int off, int len) throws IOException {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.fileOutputStream.write(bytes, off, len);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, m122960d2 = {"<anonymous>", "", "T", "it", ""}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.l$d */
    public static final class d extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C23931l<T> f83987d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C23931l<T> c23931l) {
            super(1);
            this.f83987d = c23931l;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            if (th4 != null) {
                this.f83987d.downstreamFlow.setValue(new C23926g(th4));
            }
            Companion companion = C23931l.INSTANCE;
            Object objM70399b = companion.m70399b();
            C23931l<T> c23931l = this.f83987d;
            synchronized (objM70399b) {
                companion.m70398a().remove(c23931l.m70388q().getAbsolutePath());
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Le4/l$b;", "msg", "", "ex", "", "<anonymous>", "(Le4/l$b;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: e4.l$e */
    public static final class e extends Lambda implements Function2<b<T>, Throwable, Unit> {

        /* renamed from: d */
        public static final e f83988d = new e();

        public e() {
            super(2);
        }

        /* renamed from: a */
        public final void m70405a(@NotNull b<T> msg, Throwable th4) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg instanceof b.C89649b) {
                InterfaceC84138x<T> interfaceC84138xM70401a = ((b.C89649b) msg).m70401a();
                if (th4 == null) {
                    th4 = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                interfaceC84138xM70401a.mo264755b(th4);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Throwable th4) {
            m70405a((b) obj, th4);
            return Unit.f159932a;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Le4/l$b;", "msg", "", "<anonymous>", "(Le4/l$b;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore$actor$3", m123675f = "SingleProcessDataStore.kt", m123676l = {239, 242}, m123677m = "invokeSuspend")
    /* renamed from: e4.l$f */
    public static final class f extends SuspendLambda implements Function2<b<T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f83989d;

        /* renamed from: e */
        public /* synthetic */ Object f83990e;

        /* renamed from: f */
        public final /* synthetic */ C23931l<T> f83991f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C23931l<T> c23931l, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f83991f = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            f fVar = new f(this.f83991f, continuation);
            fVar.f83990e = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r4.f83991f.m70389r((p199e4.C23931l.b.a) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        
            if (r4.f83991f.m70390s((p199e4.C23931l.b.C89649b) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f83989d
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
                goto L44
            L1b:
                kotlin.ResultKt.m122984b(r5)
                java.lang.Object r5 = r4.f83990e
                e4.l$b r5 = (p199e4.C23931l.b) r5
                boolean r1 = r5 instanceof p199e4.C23931l.b.a
                if (r1 == 0) goto L33
                e4.l<T> r1 = r4.f83991f
                e4.l$b$a r5 = (p199e4.C23931l.b.a) r5
                r4.f83989d = r3
                java.lang.Object r4 = p199e4.C23931l.m70379h(r1, r5, r4)
                if (r4 != r0) goto L44
                goto L43
            L33:
                boolean r1 = r5 instanceof p199e4.C23931l.b.C89649b
                if (r1 == 0) goto L44
                e4.l<T> r1 = r4.f83991f
                e4.l$b$b r5 = (p199e4.C23931l.b.C89649b) r5
                r4.f83989d = r2
                java.lang.Object r4 = p199e4.C23931l.m70380i(r1, r5, r4)
                if (r4 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull b<T> bVar, Continuation<? super Unit> continuation) {
            return ((f) create(bVar, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore$data$1", m123675f = "SingleProcessDataStore.kt", m123676l = {117}, m123677m = "invokeSuspend")
    /* renamed from: e4.l$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f83992d;

        /* renamed from: e */
        public /* synthetic */ Object f83993e;

        /* renamed from: f */
        public final /* synthetic */ C23931l<T> f83994f;

        /* compiled from: SingleProcessDataStore.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Le4/m;", "it", "", "<anonymous>", "(Le4/m;)Z"}, m122961k = 3, m122962mv = {1, 5, 1})
        @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", m123675f = "SingleProcessDataStore.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: e4.l$g$a */
        public static final class a extends SuspendLambda implements Function2<AbstractC23932m<T>, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f83995d;

            /* renamed from: e */
            public /* synthetic */ Object f83996e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC23932m<T> f83997f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC23932m<T> abstractC23932m, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f83997f = abstractC23932m;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f83997f, continuation);
                aVar.f83996e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f83995d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                AbstractC23932m<T> abstractC23932m = (AbstractC23932m) this.f83996e;
                AbstractC23932m<T> abstractC23932m2 = this.f83997f;
                boolean z14 = false;
                if (!(abstractC23932m2 instanceof C23921b) && !(abstractC23932m2 instanceof C23926g) && abstractC23932m == abstractC23932m2) {
                    z14 = true;
                }
                return Boxing.m123669a(z14);
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull AbstractC23932m<T> abstractC23932m, Continuation<? super Boolean> continuation) {
                return ((a) create(abstractC23932m, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
        /* renamed from: e4.l$g$b */
        public static final class b implements InterfaceC5604i<T> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f83998d;

            /* compiled from: Collect.kt */
            @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m122960d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
            /* renamed from: e4.l$g$b$a */
            public static final class a implements InterfaceC5606j<AbstractC23932m<T>> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f83999d;

                @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
                @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", m123675f = "SingleProcessDataStore.kt", m123676l = {137}, m123677m = "emit")
                /* renamed from: e4.l$g$b$a$a, reason: collision with other inner class name */
                public static final class C89650a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f84000d;

                    /* renamed from: e */
                    public int f84001e;

                    public C89650a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f84000d = obj;
                        this.f84001e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f83999d = interfaceC5606j;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof p199e4.C23931l.g.b.a.C89650a
                        if (r0 == 0) goto L13
                        r0 = r6
                        e4.l$g$b$a$a r0 = (p199e4.C23931l.g.b.a.C89650a) r0
                        int r1 = r0.f84001e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f84001e = r1
                        goto L18
                    L13:
                        e4.l$g$b$a$a r0 = new e4.l$g$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f84000d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f84001e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L53
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f83999d
                        e4.m r5 = (p199e4.AbstractC23932m) r5
                        boolean r6 = r5 instanceof p199e4.C23928i
                        if (r6 != 0) goto L6f
                        boolean r6 = r5 instanceof p199e4.C23926g
                        if (r6 != 0) goto L68
                        boolean r6 = r5 instanceof p199e4.C23921b
                        if (r6 == 0) goto L56
                        e4.b r5 = (p199e4.C23921b) r5
                        java.lang.Object r5 = r5.m70351b()
                        r0.f84001e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L53
                        return r1
                    L53:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    L56:
                        boolean r4 = r5 instanceof p199e4.C23933n
                        if (r4 == 0) goto L62
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                        r4.<init>(r5)
                        throw r4
                    L62:
                        kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                        r4.<init>()
                        throw r4
                    L68:
                        e4.g r5 = (p199e4.C23926g) r5
                        java.lang.Throwable r4 = r5.getFinalException()
                        throw r4
                    L6f:
                        e4.i r5 = (p199e4.C23928i) r5
                        java.lang.Throwable r4 = r5.getReadException()
                        throw r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.g.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(InterfaceC5604i interfaceC5604i) {
                this.f83998d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(@NotNull InterfaceC5606j interfaceC5606j, @NotNull Continuation continuation) {
                Object objCollect = this.f83998d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C23931l<T> c23931l, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f83994f = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            g gVar = new g(this.f83994f, continuation);
            gVar.f83993e = obj;
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f83992d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f83993e;
                AbstractC23932m abstractC23932m = (AbstractC23932m) this.f83994f.downstreamFlow.getValue();
                if (!(abstractC23932m instanceof C23921b)) {
                    this.f83994f.actor.m70372e(new b.a(abstractC23932m));
                }
                b bVar = new b(C5608k.m25711x(this.f83994f.downstreamFlow, new a(abstractC23932m, null)));
                this.f83992d = 1;
                if (C5608k.m25712y(interfaceC5606j, bVar, this) == objM68194g) {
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

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n"}, m122960d2 = {"<anonymous>", "Ljava/io/File;", "T"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.l$h */
    public static final class h extends Lambda implements Function0<File> {

        /* renamed from: d */
        public final /* synthetic */ C23931l<T> f84003d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C23931l<T> c23931l) {
            super(0);
            this.f84003d = c23931l;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final File invoke() {
            File file = (File) this.f84003d.produceFile.invoke();
            String it = file.getAbsolutePath();
            Companion companion = C23931l.INSTANCE;
            synchronized (companion.m70399b()) {
                if (companion.m70398a().contains(it)) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                Set<String> setM70398a = companion.m70398a();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                setM70398a.add(it);
            }
            return file;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {276, 281, 284}, m123677m = "handleUpdate")
    /* renamed from: e4.l$i */
    public static final class i extends ContinuationImpl {

        /* renamed from: d */
        public Object f84004d;

        /* renamed from: e */
        public Object f84005e;

        /* renamed from: f */
        public Object f84006f;

        /* renamed from: g */
        public /* synthetic */ Object f84007g;

        /* renamed from: h */
        public final /* synthetic */ C23931l<T> f84008h;

        /* renamed from: i */
        public int f84009i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C23931l<T> c23931l, Continuation<? super i> continuation) {
            super(continuation);
            this.f84008h = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84007g = obj;
            this.f84009i |= Integer.MIN_VALUE;
            return this.f84008h.m70390s(null, this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {322, 348, 505}, m123677m = "readAndInit")
    /* renamed from: e4.l$j */
    public static final class j extends ContinuationImpl {

        /* renamed from: d */
        public Object f84010d;

        /* renamed from: e */
        public Object f84011e;

        /* renamed from: f */
        public Object f84012f;

        /* renamed from: g */
        public Object f84013g;

        /* renamed from: h */
        public Object f84014h;

        /* renamed from: i */
        public Object f84015i;

        /* renamed from: j */
        public /* synthetic */ Object f84016j;

        /* renamed from: k */
        public final /* synthetic */ C23931l<T> f84017k;

        /* renamed from: l */
        public int f84018l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C23931l<T> c23931l, Continuation<? super j> continuation) {
            super(continuation);
            this.f84017k = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84016j = obj;
            this.f84018l |= Integer.MIN_VALUE;
            return this.f84017k.m70391t(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JF\u0010\t\u001a\u00028\u000021\u0010\b\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m122960d2 = {"e4/l$k", "Le4/h;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.l$k */
    public static final class k implements InterfaceC23927h<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35699a f84019a;

        /* renamed from: b */
        public final /* synthetic */ Ref.BooleanRef f84020b;

        /* renamed from: c */
        public final /* synthetic */ Ref.ObjectRef<T> f84021c;

        /* renamed from: d */
        public final /* synthetic */ C23931l<T> f84022d;

        /* compiled from: SingleProcessDataStore.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", m123675f = "SingleProcessDataStore.kt", m123676l = {503, 337, 339}, m123677m = "updateData")
        /* renamed from: e4.l$k$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f84023d;

            /* renamed from: e */
            public Object f84024e;

            /* renamed from: f */
            public Object f84025f;

            /* renamed from: g */
            public Object f84026g;

            /* renamed from: h */
            public Object f84027h;

            /* renamed from: i */
            public /* synthetic */ Object f84028i;

            /* renamed from: k */
            public int f84030k;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f84028i = obj;
                this.f84030k |= Integer.MIN_VALUE;
                return k.this.mo70363a(null, this);
            }
        }

        public k(InterfaceC35699a interfaceC35699a, Ref.BooleanRef booleanRef, Ref.ObjectRef<T> objectRef, C23931l<T> c23931l) {
            this.f84019a = interfaceC35699a;
            this.f84020b = booleanRef;
            this.f84021c = objectRef;
            this.f84022d = c23931l;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // p199e4.InterfaceC23927h
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object mo70363a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 226
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.k.mo70363a(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {Constants.LX_EXIT_LOB_RESULT_CODE}, m123677m = "readAndInitOrPropagateAndThrowFailure")
    /* renamed from: e4.l$l */
    public static final class l extends ContinuationImpl {

        /* renamed from: d */
        public Object f84031d;

        /* renamed from: e */
        public /* synthetic */ Object f84032e;

        /* renamed from: f */
        public final /* synthetic */ C23931l<T> f84033f;

        /* renamed from: g */
        public int f84034g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C23931l<T> c23931l, Continuation<? super l> continuation) {
            super(continuation);
            this.f84033f = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84032e = obj;
            this.f84034g |= Integer.MIN_VALUE;
            return this.f84033f.m70392u(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {311}, m123677m = "readAndInitOrPropagateFailure")
    /* renamed from: e4.l$m */
    public static final class m extends ContinuationImpl {

        /* renamed from: d */
        public Object f84035d;

        /* renamed from: e */
        public /* synthetic */ Object f84036e;

        /* renamed from: f */
        public final /* synthetic */ C23931l<T> f84037f;

        /* renamed from: g */
        public int f84038g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C23931l<T> c23931l, Continuation<? super m> continuation) {
            super(continuation);
            this.f84037f = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84036e = obj;
            this.f84038g |= Integer.MIN_VALUE;
            return this.f84037f.m70393v(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {381}, m123677m = "readData")
    /* renamed from: e4.l$n */
    public static final class n extends ContinuationImpl {

        /* renamed from: d */
        public Object f84039d;

        /* renamed from: e */
        public Object f84040e;

        /* renamed from: f */
        public Object f84041f;

        /* renamed from: g */
        public /* synthetic */ Object f84042g;

        /* renamed from: h */
        public final /* synthetic */ C23931l<T> f84043h;

        /* renamed from: i */
        public int f84044i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C23931l<T> c23931l, Continuation<? super n> continuation) {
            super(continuation);
            this.f84043h = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84042g = obj;
            this.f84044i |= Integer.MIN_VALUE;
            return this.f84043h.m70394w(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {359, 362, 365}, m123677m = "readDataOrHandleCorruption")
    /* renamed from: e4.l$o */
    public static final class o extends ContinuationImpl {

        /* renamed from: d */
        public Object f84045d;

        /* renamed from: e */
        public Object f84046e;

        /* renamed from: f */
        public /* synthetic */ Object f84047f;

        /* renamed from: g */
        public final /* synthetic */ C23931l<T> f84048g;

        /* renamed from: h */
        public int f84049h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C23931l<T> c23931l, Continuation<? super o> continuation) {
            super(continuation);
            this.f84048g = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84047f = obj;
            this.f84049h |= Integer.MIN_VALUE;
            return this.f84048g.m70395x(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {Constants.LX_SET_SEARCH_PARAMS_RESULT_CODE, 410}, m123677m = "transformAndWrite")
    /* renamed from: e4.l$p */
    public static final class p extends ContinuationImpl {

        /* renamed from: d */
        public Object f84050d;

        /* renamed from: e */
        public Object f84051e;

        /* renamed from: f */
        public Object f84052f;

        /* renamed from: g */
        public /* synthetic */ Object f84053g;

        /* renamed from: h */
        public final /* synthetic */ C23931l<T> f84054h;

        /* renamed from: i */
        public int f84055i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C23931l<T> c23931l, Continuation<? super p> continuation) {
            super(continuation);
            this.f84054h = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84053g = obj;
            this.f84055i |= Integer.MIN_VALUE;
            return this.f84054h.m70396y(null, null, this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m122960d2 = {"T", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 5, 1})
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", m123675f = "SingleProcessDataStore.kt", m123676l = {Constants.LX_SET_SEARCH_PARAMS_RESULT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: e4.l$q */
    public static final class q extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super T>, Object> {

        /* renamed from: d */
        public int f84056d;

        /* renamed from: e */
        public final /* synthetic */ Function2<T, Continuation<? super T>, Object> f84057e;

        /* renamed from: f */
        public final /* synthetic */ T f84058f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, T t14, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f84057e = function2;
            this.f84058f = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new q(this.f84057e, this.f84058f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f84056d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            Function2<T, Continuation<? super T>, Object> function2 = this.f84057e;
            T t14 = this.f84058f;
            this.f84056d = 1;
            Object objInvoke = function2.invoke(t14, this);
            return objInvoke == objM68194g ? objM68194g : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super T> continuation) {
            return ((q) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.datastore.core.SingleProcessDataStore", m123675f = "SingleProcessDataStore.kt", m123676l = {426}, m123677m = "writeData$datastore_core")
    /* renamed from: e4.l$r */
    public static final class r extends ContinuationImpl {

        /* renamed from: d */
        public Object f84059d;

        /* renamed from: e */
        public Object f84060e;

        /* renamed from: f */
        public Object f84061f;

        /* renamed from: g */
        public Object f84062g;

        /* renamed from: h */
        public Object f84063h;

        /* renamed from: i */
        public /* synthetic */ Object f84064i;

        /* renamed from: j */
        public final /* synthetic */ C23931l<T> f84065j;

        /* renamed from: k */
        public int f84066k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(C23931l<T> c23931l, Continuation<? super r> continuation) {
            super(continuation);
            this.f84065j = c23931l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f84064i = obj;
            this.f84066k |= Integer.MIN_VALUE;
            return this.f84065j.m70397z(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C23931l(@NotNull Function0<? extends File> produceFile, @NotNull InterfaceC23929j<T> serializer, @NotNull List<? extends Function2<? super InterfaceC23927h<T>, ? super Continuation<? super Unit>, ? extends Object>> initTasksList, @NotNull InterfaceC23920a<T> corruptionHandler, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.produceFile = produceFile;
        this.serializer = serializer;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = C5608k.m25659J(new g(this, null));
        this.SCRATCH_SUFFIX = ".tmp";
        this.file = LazyKt__LazyJVMKt.m122956b(new h(this));
        this.downstreamFlow = C5629u0.m25784a(C23933n.f84067a);
        this.initTasks = CollectionsKt.m123352q1(initTasksList);
        this.actor = new C23930k<>(scope, new d(this), e.f83988d, new f(this, null));
    }

    @Override // p199e4.InterfaceC23924e
    /* renamed from: a */
    public Object mo70360a(@NotNull Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
        InterfaceC84138x interfaceC84138xM264773b = C84146z.m264773b(null, 1, null);
        this.actor.m70372e(new b.C89649b(function2, interfaceC84138xM264773b, this.downstreamFlow.getValue(), continuation.getContext()));
        return interfaceC84138xM264773b.mo264749l(continuation);
    }

    @Override // p199e4.InterfaceC23924e
    @NotNull
    public InterfaceC5604i<T> getData() {
        return this.data;
    }

    /* renamed from: p */
    public final void m70387p(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(Intrinsics.m123821p("Unable to create parent directories of ", file));
        }
    }

    /* renamed from: q */
    public final File m70388q() {
        return (File) this.file.getValue();
    }

    /* renamed from: r */
    public final Object m70389r(b.a<T> aVar, Continuation<? super Unit> continuation) {
        AbstractC23932m<T> value = this.downstreamFlow.getValue();
        if (!(value instanceof C23921b)) {
            if (value instanceof C23928i) {
                if (value == aVar.m70400a()) {
                    Object objM70393v = m70393v(continuation);
                    return objM70393v == C23268a.m68194g() ? objM70393v : Unit.f159932a;
                }
            } else {
                if (Intrinsics.m123810e(value, C23933n.f84067a)) {
                    Object objM70393v2 = m70393v(continuation);
                    return objM70393v2 == C23268a.m68194g() ? objM70393v2 : Unit.f159932a;
                }
                if (value instanceof C23926g) {
                    throw new IllegalStateException("Can't read in final state.");
                }
            }
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b9, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [e4.l, e4.l<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [e4.l] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70390s(p199e4.C23931l.b.C89649b<T> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70390s(e4.l$b$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70391t(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws androidx.datastore.core.CorruptionException, java.io.FileNotFoundException {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70391t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70392u(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p199e4.C23931l.l
            if (r0 == 0) goto L13
            r0 = r5
            e4.l$l r0 = (p199e4.C23931l.l) r0
            int r1 = r0.f84034g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84034g = r1
            goto L18
        L13:
            e4.l$l r0 = new e4.l$l
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f84032e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f84034g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f84031d
            e4.l r4 = (p199e4.C23931l) r4
            kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L45
        L2d:
            r5 = move-exception
            goto L48
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r5)
            r0.f84031d = r4     // Catch: java.lang.Throwable -> L2d
            r0.f84034g = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r4 = r4.m70391t(r0)     // Catch: java.lang.Throwable -> L2d
            if (r4 != r1) goto L45
            return r1
        L45:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L48:
            aw3.e0<e4.m<T>> r4 = r4.downstreamFlow
            e4.i r0 = new e4.i
            r0.<init>(r5)
            r4.setValue(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70392u(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v0, types: [e4.l, e4.l<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [e4.l] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70393v(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p199e4.C23931l.m
            if (r0 == 0) goto L13
            r0 = r5
            e4.l$m r0 = (p199e4.C23931l.m) r0
            int r1 = r0.f84038g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84038g = r1
            goto L18
        L13:
            e4.l$m r0 = new e4.l$m
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f84036e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f84038g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f84035d
            e4.l r4 = (p199e4.C23931l) r4
            kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r5 = move-exception
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r5)
            r0.f84035d = r4     // Catch: java.lang.Throwable -> L2d
            r0.f84038g = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r4 = r4.m70391t(r0)     // Catch: java.lang.Throwable -> L2d
            if (r4 != r1) goto L4f
            return r1
        L45:
            aw3.e0<e4.m<T>> r4 = r4.downstreamFlow
            e4.i r0 = new e4.i
            r0.<init>(r5)
            r4.setValue(r0)
        L4f:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70393v(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [e4.l] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [e4.l$n, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [e4.l] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v2, types: [e4.j, e4.j<T>] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70394w(kotlin.coroutines.Continuation<? super T> r6) throws java.io.FileNotFoundException {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p199e4.C23931l.n
            if (r0 == 0) goto L13
            r0 = r6
            e4.l$n r0 = (p199e4.C23931l.n) r0
            int r1 = r0.f84044i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84044i = r1
            goto L18
        L13:
            e4.l$n r0 = new e4.l$n
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f84042g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f84044i
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.f84041f
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r1 = r0.f84040e
            java.io.Closeable r1 = (java.io.Closeable) r1
            java.lang.Object r0 = r0.f84039d
            e4.l r0 = (p199e4.C23931l) r0
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Throwable -> L35
            goto L61
        L35:
            r5 = move-exception
            goto L6c
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            kotlin.ResultKt.m122984b(r6)
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L72
            java.io.File r2 = r5.m70388q()     // Catch: java.io.FileNotFoundException -> L72
            r6.<init>(r2)     // Catch: java.io.FileNotFoundException -> L72
            e4.j<T> r2 = r5.serializer     // Catch: java.lang.Throwable -> L67
            r0.f84039d = r5     // Catch: java.lang.Throwable -> L67
            r0.f84040e = r6     // Catch: java.lang.Throwable -> L67
            r4 = 0
            r0.f84041f = r4     // Catch: java.lang.Throwable -> L67
            r0.f84044i = r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r2.mo70367c(r6, r0)     // Catch: java.lang.Throwable -> L67
            if (r0 != r1) goto L5d
            return r1
        L5d:
            r1 = r6
            r6 = r0
            r0 = r5
            r5 = r4
        L61:
            kotlin.p385io.CloseableKt.m123703a(r1, r5)     // Catch: java.io.FileNotFoundException -> L65
            return r6
        L65:
            r5 = move-exception
            goto L75
        L67:
            r0 = move-exception
            r1 = r0
            r0 = r5
            r5 = r1
            r1 = r6
        L6c:
            throw r5     // Catch: java.lang.Throwable -> L6d
        L6d:
            r6 = move-exception
            kotlin.p385io.CloseableKt.m123703a(r1, r5)     // Catch: java.io.FileNotFoundException -> L65
            throw r6     // Catch: java.io.FileNotFoundException -> L65
        L72:
            r6 = move-exception
            r0 = r5
            r5 = r6
        L75:
            java.io.File r6 = r0.m70388q()
            boolean r6 = r6.exists()
            if (r6 != 0) goto L86
            e4.j<T> r5 = r0.serializer
            java.lang.Object r5 = r5.mo70365a()
            return r5
        L86:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70394w(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70395x(kotlin.coroutines.Continuation<? super T> r8) throws androidx.datastore.core.CorruptionException, java.io.FileNotFoundException {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p199e4.C23931l.o
            if (r0 == 0) goto L13
            r0 = r8
            e4.l$o r0 = (p199e4.C23931l.o) r0
            int r1 = r0.f84049h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84049h = r1
            goto L18
        L13:
            e4.l$o r0 = new e4.l$o
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f84047f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f84049h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L55
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r7 = r0.f84046e
            java.lang.Object r0 = r0.f84045d
            androidx.datastore.core.CorruptionException r0 = (androidx.datastore.core.CorruptionException) r0
            kotlin.ResultKt.m122984b(r8)     // Catch: java.io.IOException -> L35
            return r7
        L35:
            r7 = move-exception
            goto L88
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            java.lang.Object r7 = r0.f84046e
            androidx.datastore.core.CorruptionException r7 = (androidx.datastore.core.CorruptionException) r7
            java.lang.Object r2 = r0.f84045d
            e4.l r2 = (p199e4.C23931l) r2
            kotlin.ResultKt.m122984b(r8)
            goto L77
        L4b:
            java.lang.Object r7 = r0.f84045d
            e4.l r7 = (p199e4.C23931l) r7
            kotlin.ResultKt.m122984b(r8)     // Catch: androidx.datastore.core.CorruptionException -> L53
            return r8
        L53:
            r8 = move-exception
            goto L64
        L55:
            kotlin.ResultKt.m122984b(r8)
            r0.f84045d = r7     // Catch: androidx.datastore.core.CorruptionException -> L53
            r0.f84049h = r5     // Catch: androidx.datastore.core.CorruptionException -> L53
            java.lang.Object r7 = r7.m70394w(r0)     // Catch: androidx.datastore.core.CorruptionException -> L53
            if (r7 != r1) goto L63
            goto L83
        L63:
            return r7
        L64:
            e4.a<T> r2 = r7.corruptionHandler
            r0.f84045d = r7
            r0.f84046e = r8
            r0.f84049h = r4
            java.lang.Object r2 = r2.mo70349a(r8, r0)
            if (r2 != r1) goto L73
            goto L83
        L73:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L77:
            r0.f84045d = r7     // Catch: java.io.IOException -> L85
            r0.f84046e = r8     // Catch: java.io.IOException -> L85
            r0.f84049h = r3     // Catch: java.io.IOException -> L85
            java.lang.Object r7 = r2.m70397z(r8, r0)     // Catch: java.io.IOException -> L85
            if (r7 != r1) goto L84
        L83:
            return r1
        L84:
            return r8
        L85:
            r8 = move-exception
            r0 = r7
            r7 = r8
        L88:
            au3.C5427b.m25156a(r0, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70395x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70396y(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r8, kotlin.coroutines.CoroutineContext r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p199e4.C23931l.p
            if (r0 == 0) goto L13
            r0 = r10
            e4.l$p r0 = (p199e4.C23931l.p) r0
            int r1 = r0.f84055i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84055i = r1
            goto L18
        L13:
            e4.l$p r0 = new e4.l$p
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f84053g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f84055i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r7 = r0.f84051e
            java.lang.Object r8 = r0.f84050d
            e4.l r8 = (p199e4.C23931l) r8
            kotlin.ResultKt.m122984b(r10)
            goto L8f
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.lang.Object r7 = r0.f84052f
            java.lang.Object r8 = r0.f84051e
            e4.b r8 = (p199e4.C23921b) r8
            java.lang.Object r9 = r0.f84050d
            e4.l r9 = (p199e4.C23931l) r9
            kotlin.ResultKt.m122984b(r10)
            goto L74
        L49:
            kotlin.ResultKt.m122984b(r10)
            aw3.e0<e4.m<T>> r10 = r7.downstreamFlow
            java.lang.Object r10 = r10.getValue()
            e4.b r10 = (p199e4.C23921b) r10
            r10.m70350a()
            java.lang.Object r2 = r10.m70351b()
            e4.l$q r6 = new e4.l$q
            r6.<init>(r8, r2, r3)
            r0.f84050d = r7
            r0.f84051e = r10
            r0.f84052f = r2
            r0.f84055i = r5
            java.lang.Object r8 = xv3.C84078i.m264606g(r9, r6, r0)
            if (r8 != r1) goto L6f
            goto L8c
        L6f:
            r9 = r10
            r10 = r8
            r8 = r9
            r9 = r7
            r7 = r2
        L74:
            r8.m70350a()
            boolean r8 = kotlin.jvm.internal.Intrinsics.m123810e(r7, r10)
            if (r8 == 0) goto L7e
            return r7
        L7e:
            r0.f84050d = r9
            r0.f84051e = r10
            r0.f84052f = r3
            r0.f84055i = r4
            java.lang.Object r7 = r9.m70397z(r10, r0)
            if (r7 != r1) goto L8d
        L8c:
            return r1
        L8d:
            r8 = r9
            r7 = r10
        L8f:
            aw3.e0<e4.m<T>> r8 = r8.downstreamFlow
            e4.b r9 = new e4.b
            if (r7 == 0) goto L9a
            int r10 = r7.hashCode()
            goto L9b
        L9a:
            r10 = 0
        L9b:
            r9.<init>(r7, r10)
            r8.setValue(r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70396y(kotlin.jvm.functions.Function2, kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m70397z(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p199e4.C23931l.r
            if (r0 == 0) goto L13
            r0 = r9
            e4.l$r r0 = (p199e4.C23931l.r) r0
            int r1 = r0.f84066k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f84066k = r1
            goto L18
        L13:
            e4.l$r r0 = new e4.l$r
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f84064i
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f84066k
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r7 = r0.f84063h
            java.io.FileOutputStream r7 = (java.io.FileOutputStream) r7
            java.lang.Object r8 = r0.f84062g
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            java.lang.Object r1 = r0.f84061f
            java.io.Closeable r1 = (java.io.Closeable) r1
            java.lang.Object r2 = r0.f84060e
            java.io.File r2 = (java.io.File) r2
            java.lang.Object r0 = r0.f84059d
            e4.l r0 = (p199e4.C23931l) r0
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L3d
            goto L89
        L3d:
            r7 = move-exception
            goto Lc2
        L40:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L48:
            kotlin.ResultKt.m122984b(r9)
            java.io.File r9 = r7.m70388q()
            r7.m70387p(r9)
            java.io.File r2 = new java.io.File
            java.io.File r9 = r7.m70388q()
            java.lang.String r9 = r9.getAbsolutePath()
            java.lang.String r4 = r7.SCRATCH_SUFFIX
            java.lang.String r9 = kotlin.jvm.internal.Intrinsics.m123821p(r9, r4)
            r2.<init>(r9)
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.io.IOException -> Lbe
            r9.<init>(r2)     // Catch: java.io.IOException -> Lbe
            e4.j<T> r4 = r7.serializer     // Catch: java.lang.Throwable -> Lc0
            e4.l$c r5 = new e4.l$c     // Catch: java.lang.Throwable -> Lc0
            r5.<init>(r9)     // Catch: java.lang.Throwable -> Lc0
            r0.f84059d = r7     // Catch: java.lang.Throwable -> Lc0
            r0.f84060e = r2     // Catch: java.lang.Throwable -> Lc0
            r0.f84061f = r9     // Catch: java.lang.Throwable -> Lc0
            r6 = 0
            r0.f84062g = r6     // Catch: java.lang.Throwable -> Lc0
            r0.f84063h = r9     // Catch: java.lang.Throwable -> Lc0
            r0.f84066k = r3     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r8 = r4.mo70366b(r8, r5, r0)     // Catch: java.lang.Throwable -> Lc0
            if (r8 != r1) goto L85
            return r1
        L85:
            r0 = r7
            r7 = r9
            r1 = r7
            r8 = r6
        L89:
            java.io.FileDescriptor r7 = r7.getFD()     // Catch: java.lang.Throwable -> L3d
            r7.sync()     // Catch: java.lang.Throwable -> L3d
            kotlin.Unit r7 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L3d
            kotlin.p385io.CloseableKt.m123703a(r1, r8)     // Catch: java.io.IOException -> Lbe
            java.io.File r7 = r0.m70388q()     // Catch: java.io.IOException -> Lbe
            boolean r7 = r2.renameTo(r7)     // Catch: java.io.IOException -> Lbe
            if (r7 == 0) goto La2
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        La2:
            java.io.IOException r7 = new java.io.IOException     // Catch: java.io.IOException -> Lbe
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.io.IOException -> Lbe
            r8.<init>()     // Catch: java.io.IOException -> Lbe
            java.lang.String r9 = "Unable to rename "
            r8.append(r9)     // Catch: java.io.IOException -> Lbe
            r8.append(r2)     // Catch: java.io.IOException -> Lbe
            java.lang.String r9 = ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file."
            r8.append(r9)     // Catch: java.io.IOException -> Lbe
            java.lang.String r8 = r8.toString()     // Catch: java.io.IOException -> Lbe
            r7.<init>(r8)     // Catch: java.io.IOException -> Lbe
            throw r7     // Catch: java.io.IOException -> Lbe
        Lbe:
            r7 = move-exception
            goto Lc8
        Lc0:
            r7 = move-exception
            r1 = r9
        Lc2:
            throw r7     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r8 = move-exception
            kotlin.p385io.CloseableKt.m123703a(r1, r7)     // Catch: java.io.IOException -> Lbe
            throw r8     // Catch: java.io.IOException -> Lbe
        Lc8:
            boolean r8 = r2.exists()
            if (r8 == 0) goto Ld1
            r2.delete()
        Ld1:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p199e4.C23931l.m70397z(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
