package p265g9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.memory.MemoryCache;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29137c;
import p265g9.InterfaceC29139e;
import p283h9.C31551b;
import p314i9.InterfaceC33914a;
import p340j9.C36270a;
import p340j9.C36271b;
import p340j9.C36272c;
import p340j9.C36273d;
import p340j9.C36274e;
import p340j9.C36278i;
import p340j9.C36279j;
import p340j9.C36280k;
import p375k9.C38883a;
import p375k9.C38885c;
import p375k9.InterfaceC38884b;
import p403l9.C43280a;
import p403l9.C43282c;
import p429m9.C46415a;
import p429m9.C46416b;
import p429m9.C46417c;
import p429m9.C46419e;
import p429m9.C46420f;
import p429m9.C46421g;
import p469o9.AbstractC57179j;
import p469o9.C57172c;
import p469o9.C57175f;
import p469o9.C57178i;
import p469o9.C57181l;
import p469o9.C57185p;
import p469o9.InterfaceC57174e;
import p509p9.Size;
import p532q9.InterfaceC62111b;
import p615t9.C71915m;
import p615t9.C71919q;
import p615t9.ComponentCallbacks2C71923u;
import p615t9.InterfaceC71921s;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84091l0;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84131v0;

/* compiled from: RealImageLoader.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 ?2\u00020\u0001:\u0001\u001dBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u001fH\u0083@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J)\u00101\u001a\u00020!2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J)\u00104\u001a\u00020!2\u0006\u0010,\u001a\u0002032\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010;\u001a\u0004\b<\u0010=R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b?\u0010@R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0006¢\u0006\f\n\u0004\b%\u0010>\u001a\u0004\bA\u0010@R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b)\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010PR\u0014\u0010T\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010SR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010VR\u001a\u0010Y\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010I\u001a\u0004\bX\u0010KR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010b\u001a\u0004\b_\u0010cR\u001d\u0010g\u001a\u0004\u0018\u00010\u00078VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bB\u0010d*\u0004\be\u0010f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006h"}, m122960d2 = {"Lg9/h;", "Lg9/e;", "Landroid/content/Context;", "context", "Lo9/c;", "defaults", "Lkotlin/Lazy;", "Lcoil/memory/MemoryCache;", "memoryCacheLazy", "Li9/a;", "diskCacheLazy", "Lokhttp3/Call$Factory;", "callFactoryLazy", "Lg9/c$c;", "eventListenerFactory", "Lg9/b;", "componentRegistry", "Lt9/q;", UrlParamsAndKeys.optionsParam, "Lt9/s;", "logger", "<init>", "(Landroid/content/Context;Lo9/c;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lg9/c$c;Lg9/b;Lt9/q;Lt9/s;)V", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "Lo9/e;", "b", "(Lo9/i;)Lo9/e;", "Lo9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo9/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", BranchConstants.BRANCH_EVENT_LEVEL, "", "t", "(I)V", "Lg9/e$a;", "d", "()Lg9/e$a;", "initialRequest", "type", "h", "(Lo9/i;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil/request/SuccessResult;", "result", "Lq9/a;", "target", "Lg9/c;", "eventListener", "s", "(Lcoil/request/SuccessResult;Lq9/a;Lg9/c;)V", "Lo9/f;", "r", "(Lo9/f;Lq9/a;Lg9/c;)V", "q", "(Lo9/i;Lg9/c;)V", "Landroid/content/Context;", "k", "()Landroid/content/Context;", "Lo9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo9/c;", "Lkotlin/Lazy;", "o", "()Lkotlin/Lazy;", "l", "e", "i", PhoneLaunchActivity.TAG, "Lg9/c$c;", "m", "()Lg9/c$c;", "g", "Lg9/b;", "j", "()Lg9/b;", "Lt9/q;", "p", "()Lt9/q;", "Lxv3/o0;", "Lxv3/o0;", "scope", "Lt9/u;", "Lt9/u;", "systemCallbacks", "Lo9/p;", "Lo9/p;", "requestService", "getComponents", "components", "", "Lk9/b;", "Ljava/util/List;", "interceptors", "Ljava/util/concurrent/atomic/AtomicBoolean;", "n", "Ljava/util/concurrent/atomic/AtomicBoolean;", "shutdown", "Lt9/s;", "()Lt9/s;", "()Lcoil/memory/MemoryCache;", "getMemoryCache$delegate", "(Lg9/h;)Ljava/lang/Object;", "memoryCache", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g9.h */
/* loaded from: classes12.dex */
public final class C29142h implements InterfaceC29139e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57172c defaults;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy<MemoryCache> memoryCacheLazy;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy<InterfaceC33914a> diskCacheLazy;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy<Call.Factory> callFactoryLazy;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29137c.c eventListenerFactory;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C29136b componentRegistry;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C71919q options;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope = C84107p0.m264714a(C84137w2.m264752b(null, 1, null).plus(C84060e1.m264496c().mo270681K0()).plus(new f(InterfaceC84091l0.INSTANCE, this)));

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ComponentCallbacks2C71923u systemCallbacks;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C57185p requestService;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C29136b components;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC38884b> interceptors;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean shutdown;

    /* compiled from: RealImageLoader.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lo9/j;", "<anonymous>", "(Lxv3/o0;)Lo9/j;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.RealImageLoader$enqueue$job$1", m123675f = "RealImageLoader.kt", m123676l = {117}, m123677m = "invokeSuspend")
    /* renamed from: g9.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC57179j>, Object> {

        /* renamed from: d */
        public int f108191d;

        /* renamed from: f */
        public final /* synthetic */ C57178i f108193f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C57178i c57178i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f108193f = c57178i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C29142h.this.new b(this.f108193f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108191d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C29142h c29142h = C29142h.this;
                C57178i c57178i = this.f108193f;
                this.f108191d = 1;
                obj = c29142h.m86771h(c57178i, 0, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C29142h c29142h2 = C29142h.this;
            if (((AbstractC57179j) obj) instanceof C57175f) {
                c29142h2.m86777n();
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC57179j> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RealImageLoader.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lo9/j;", "<anonymous>", "(Lxv3/o0;)Lo9/j;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.RealImageLoader$execute$2", m123675f = "RealImageLoader.kt", m123676l = {140}, m123677m = "invokeSuspend")
    /* renamed from: g9.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC57179j>, Object> {

        /* renamed from: d */
        public int f108194d;

        /* renamed from: e */
        public /* synthetic */ Object f108195e;

        /* renamed from: f */
        public final /* synthetic */ C57178i f108196f;

        /* renamed from: g */
        public final /* synthetic */ C29142h f108197g;

        /* compiled from: RealImageLoader.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lo9/j;", "<anonymous>", "(Lxv3/o0;)Lo9/j;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "coil.RealImageLoader$execute$2$job$1", m123675f = "RealImageLoader.kt", m123676l = {133}, m123677m = "invokeSuspend")
        /* renamed from: g9.h$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC57179j>, Object> {

            /* renamed from: d */
            public int f108198d;

            /* renamed from: e */
            public final /* synthetic */ C29142h f108199e;

            /* renamed from: f */
            public final /* synthetic */ C57178i f108200f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C29142h c29142h, C57178i c57178i, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f108199e = c29142h;
                this.f108200f = c57178i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f108199e, this.f108200f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f108198d;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    return obj;
                }
                ResultKt.m122984b(obj);
                C29142h c29142h = this.f108199e;
                C57178i c57178i = this.f108200f;
                this.f108198d = 1;
                Object objM86771h = c29142h.m86771h(c57178i, 1, this);
                return objM86771h == objM68194g ? objM68194g : objM86771h;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC57179j> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C57178i c57178i, C29142h c29142h, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f108196f = c57178i;
            this.f108197g = c29142h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f108196f, this.f108197g, continuation);
            cVar.f108195e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108194d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            InterfaceC84131v0<? extends AbstractC57179j> interfaceC84131v0M264623b = C84086k.m264623b((InterfaceC84103o0) this.f108195e, C84060e1.m264496c().mo270681K0(), null, new a(this.f108197g, this.f108196f, null), 2, null);
            if (this.f108196f.getTarget() instanceof InterfaceC62111b) {
                C71915m.m224470l(((InterfaceC62111b) this.f108196f.getTarget()).getView()).m178316b(interfaceC84131v0M264623b);
            }
            this.f108194d = 1;
            Object objMo264749l = interfaceC84131v0M264623b.mo264749l(this);
            return objMo264749l == objM68194g ? objM68194g : objMo264749l;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC57179j> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RealImageLoader.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.RealImageLoader", m123675f = "RealImageLoader.kt", m123676l = {166, 178, 182}, m123677m = "executeMain")
    /* renamed from: g9.h$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f108201d;

        /* renamed from: e */
        public Object f108202e;

        /* renamed from: f */
        public Object f108203f;

        /* renamed from: g */
        public Object f108204g;

        /* renamed from: h */
        public Object f108205h;

        /* renamed from: i */
        public /* synthetic */ Object f108206i;

        /* renamed from: k */
        public int f108208k;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f108206i = obj;
            this.f108208k |= Integer.MIN_VALUE;
            return C29142h.this.m86771h(null, 0, this);
        }
    }

    /* compiled from: RealImageLoader.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lo9/j;", "<anonymous>", "(Lxv3/o0;)Lo9/j;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "coil.RealImageLoader$executeMain$result$1", m123675f = "RealImageLoader.kt", m123676l = {191}, m123677m = "invokeSuspend")
    /* renamed from: g9.h$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC57179j>, Object> {

        /* renamed from: d */
        public int f108209d;

        /* renamed from: e */
        public final /* synthetic */ C57178i f108210e;

        /* renamed from: f */
        public final /* synthetic */ C29142h f108211f;

        /* renamed from: g */
        public final /* synthetic */ Size f108212g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29137c f108213h;

        /* renamed from: i */
        public final /* synthetic */ Bitmap f108214i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C57178i c57178i, C29142h c29142h, Size size, InterfaceC29137c interfaceC29137c, Bitmap bitmap, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f108210e = c57178i;
            this.f108211f = c29142h;
            this.f108212g = size;
            this.f108213h = interfaceC29137c;
            this.f108214i = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f108210e, this.f108211f, this.f108212g, this.f108213h, this.f108214i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108209d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            C38885c c38885c = new C38885c(this.f108210e, this.f108211f.interceptors, 0, this.f108210e, this.f108212g, this.f108213h, this.f108214i != null);
            C57178i c57178i = this.f108210e;
            this.f108209d = 1;
            Object objMo116159b = c38885c.mo116159b(c57178i, this);
            return objMo116159b == objM68194g ? objM68194g : objMo116159b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC57179j> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"g9/h$f", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lxv3/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g9.h$f */
    public static final class f extends AbstractCoroutineContextElement implements InterfaceC84091l0 {

        /* renamed from: d */
        public final /* synthetic */ C29142h f108215d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC84091l0.Companion companion, C29142h c29142h) {
            super(companion);
            this.f108215d = c29142h;
        }

        @Override // xv3.InterfaceC84091l0
        public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
            this.f108215d.m86777n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C29142h(@NotNull Context context, @NotNull C57172c c57172c, @NotNull Lazy<? extends MemoryCache> lazy, @NotNull Lazy<? extends InterfaceC33914a> lazy2, @NotNull Lazy<? extends Call.Factory> lazy3, @NotNull InterfaceC29137c.c cVar, @NotNull C29136b c29136b, @NotNull C71919q c71919q, InterfaceC71921s interfaceC71921s) {
        this.context = context;
        this.defaults = c57172c;
        this.memoryCacheLazy = lazy;
        this.diskCacheLazy = lazy2;
        this.callFactoryLazy = lazy3;
        this.eventListenerFactory = cVar;
        this.componentRegistry = c29136b;
        this.options = c71919q;
        ComponentCallbacks2C71923u componentCallbacks2C71923u = new ComponentCallbacks2C71923u(this, context, c71919q.getNetworkObserverEnabled());
        this.systemCallbacks = componentCallbacks2C71923u;
        C57185p c57185p = new C57185p(this, componentCallbacks2C71923u, null);
        this.requestService = c57185p;
        this.components = c29136b.m86722h().m86729e(new C46417c(), HttpUrl.class).m86729e(new C46421g(), String.class).m86729e(new C46416b(), Uri.class).m86729e(new C46420f(), Uri.class).m86729e(new C46419e(), Integer.class).m86729e(new C46415a(), byte[].class).m86728d(new C43282c(), Uri.class).m86728d(new C43280a(c71919q.getAddLastModifiedToFileCacheKey()), File.class).m86726b(new C36279j.b(lazy3, lazy2, c71919q.getRespectCacheHeaders()), Uri.class).m86726b(new C36278i.a(), File.class).m86726b(new C36270a.a(), Uri.class).m86726b(new C36273d.a(), Uri.class).m86726b(new C36280k.b(), Uri.class).m86726b(new C36274e.a(), Drawable.class).m86726b(new C36271b.a(), Bitmap.class).m86726b(new C36272c.a(), ByteBuffer.class).m86725a(new C31551b.c(c71919q.getBitmapFactoryMaxParallelism(), c71919q.getBitmapFactoryExifOrientationPolicy())).m86730f();
        this.interceptors = CollectionsKt.m123320W0(getComponents().m86717c(), new C38883a(this, c57185p, null));
        this.shutdown = new AtomicBoolean(false);
        componentCallbacks2C71923u.m224499c();
    }

    @Override // p265g9.InterfaceC29139e
    /* renamed from: a */
    public Object mo86754a(@NotNull C57178i c57178i, @NotNull Continuation<? super AbstractC57179j> continuation) {
        return C84107p0.m264718e(new c(c57178i, this, null), continuation);
    }

    @Override // p265g9.InterfaceC29139e
    @NotNull
    /* renamed from: b */
    public InterfaceC57174e mo86755b(@NotNull C57178i request) {
        InterfaceC84131v0<? extends AbstractC57179j> interfaceC84131v0M264623b = C84086k.m264623b(this.scope, null, null, new b(request, null), 3, null);
        return request.getTarget() instanceof InterfaceC62111b ? C71915m.m224470l(((InterfaceC62111b) request.getTarget()).getView()).m178316b(interfaceC84131v0M264623b) : new C57181l(interfaceC84131v0M264623b);
    }

    @Override // p265g9.InterfaceC29139e
    @NotNull
    /* renamed from: c, reason: from getter */
    public C57172c getDefaults() {
        return this.defaults;
    }

    @Override // p265g9.InterfaceC29139e
    @NotNull
    /* renamed from: d */
    public InterfaceC29139e.a mo86757d() {
        return new InterfaceC29139e.a(this);
    }

    @Override // p265g9.InterfaceC29139e
    /* renamed from: e */
    public MemoryCache mo86758e() {
        return this.memoryCacheLazy.getValue();
    }

    @Override // p265g9.InterfaceC29139e
    @NotNull
    public C29136b getComponents() {
        return this.components;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116 A[Catch: all -> 0x00f6, TryCatch #1 {all -> 0x00f6, blocks: (B:43:0x00fa, B:45:0x0100, B:47:0x0106, B:50:0x010e, B:53:0x0116, B:55:0x0128, B:57:0x012e, B:58:0x0131, B:60:0x013a, B:61:0x013d, B:54:0x0124, B:32:0x00ce, B:34:0x00d6, B:36:0x00db, B:81:0x01af, B:82:0x01b4), top: B:95:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124 A[Catch: all -> 0x00f6, TryCatch #1 {all -> 0x00f6, blocks: (B:43:0x00fa, B:45:0x0100, B:47:0x0106, B:50:0x010e, B:53:0x0116, B:55:0x0128, B:57:0x012e, B:58:0x0131, B:60:0x013a, B:61:0x013d, B:54:0x0124, B:32:0x00ce, B:34:0x00d6, B:36:0x00db, B:81:0x01af, B:82:0x01b4), top: B:95:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e A[Catch: all -> 0x00f6, TryCatch #1 {all -> 0x00f6, blocks: (B:43:0x00fa, B:45:0x0100, B:47:0x0106, B:50:0x010e, B:53:0x0116, B:55:0x0128, B:57:0x012e, B:58:0x0131, B:60:0x013a, B:61:0x013d, B:54:0x0124, B:32:0x00ce, B:34:0x00d6, B:36:0x00db, B:81:0x01af, B:82:0x01b4), top: B:95:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a A[Catch: all -> 0x00f6, TryCatch #1 {all -> 0x00f6, blocks: (B:43:0x00fa, B:45:0x0100, B:47:0x0106, B:50:0x010e, B:53:0x0116, B:55:0x0128, B:57:0x012e, B:58:0x0131, B:60:0x013a, B:61:0x013d, B:54:0x0124, B:32:0x00ce, B:34:0x00d6, B:36:0x00db, B:81:0x01af, B:82:0x01b4), top: B:95:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0189 A[Catch: all -> 0x0194, TryCatch #0 {all -> 0x0194, blocks: (B:69:0x0183, B:71:0x0189, B:74:0x0198, B:76:0x019c), top: B:94:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198 A[Catch: all -> 0x0194, TryCatch #0 {all -> 0x0194, blocks: (B:69:0x0183, B:71:0x0189, B:74:0x0198, B:76:0x019c), top: B:94:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b9 A[Catch: all -> 0x01ca, TRY_LEAVE, TryCatch #4 {all -> 0x01ca, blocks: (B:83:0x01b5, B:85:0x01b9, B:90:0x01cc, B:91:0x01cf), top: B:100:0x01b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cc A[Catch: all -> 0x01ca, TRY_ENTER, TryCatch #4 {all -> 0x01ca, blocks: (B:83:0x01b5, B:85:0x01b9, B:90:0x01cc, B:91:0x01cf), top: B:100:0x01b5 }] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m86771h(p469o9.C57178i r20, int r21, kotlin.coroutines.Continuation<? super p469o9.AbstractC57179j> r22) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p265g9.C29142h.m86771h(o9.i, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: i */
    public final Lazy<Call.Factory> m86772i() {
        return this.callFactoryLazy;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final C29136b getComponentRegistry() {
        return this.componentRegistry;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: l */
    public final Lazy<InterfaceC33914a> m86775l() {
        return this.diskCacheLazy;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final InterfaceC29137c.c getEventListenerFactory() {
        return this.eventListenerFactory;
    }

    /* renamed from: n */
    public final InterfaceC71921s m86777n() {
        return null;
    }

    @NotNull
    /* renamed from: o */
    public final Lazy<MemoryCache> m86778o() {
        return this.memoryCacheLazy;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final C71919q getOptions() {
        return this.options;
    }

    /* renamed from: q */
    public final void m86780q(C57178i request, InterfaceC29137c eventListener) {
        eventListener.mo86735c(request);
        C57178i.b listener = request.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (listener != null) {
            listener.mo86735c(request);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m86781r(p469o9.C57175f r3, p532q9.InterfaceC62110a r4, p265g9.InterfaceC29137c r5) {
        /*
            r2 = this;
            o9.i r2 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            boolean r0 = r4 instanceof p600s9.InterfaceC68086d
            if (r0 != 0) goto Lb
            if (r4 == 0) goto L37
            goto L1e
        Lb:
            o9.i r0 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            s9.c$a r0 = r0.getTransitionFactory()
            r1 = r4
            s9.d r1 = (p600s9.InterfaceC68086d) r1
            s9.c r0 = r0.mo213703a(r1, r3)
            boolean r1 = r0 instanceof p600s9.C68084b
            if (r1 == 0) goto L26
        L1e:
            android.graphics.drawable.Drawable r0 = r3.getDrawable()
            r4.mo34552c(r0)
            goto L37
        L26:
            o9.i r4 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            r5.m86750r(r4, r0)
            r0.mo213700a()
            o9.i r4 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            r5.m86747o(r4, r0)
        L37:
            r5.mo86734b(r2, r3)
            o9.i$b r4 = r2.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String()
            if (r4 == 0) goto L43
            r4.mo86734b(r2, r3)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p265g9.C29142h.m86781r(o9.f, q9.a, g9.c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m86782s(coil.request.SuccessResult r3, p532q9.InterfaceC62110a r4, p265g9.InterfaceC29137c r5) {
        /*
            r2 = this;
            o9.i r2 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            r3.getDataSource()
            boolean r0 = r4 instanceof p600s9.InterfaceC68086d
            if (r0 != 0) goto Le
            if (r4 == 0) goto L3a
            goto L21
        Le:
            o9.i r0 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            s9.c$a r0 = r0.getTransitionFactory()
            r1 = r4
            s9.d r1 = (p600s9.InterfaceC68086d) r1
            s9.c r0 = r0.mo213703a(r1, r3)
            boolean r1 = r0 instanceof p600s9.C68084b
            if (r1 == 0) goto L29
        L21:
            android.graphics.drawable.Drawable r0 = r3.getDrawable()
            r4.mo34550a(r0)
            goto L3a
        L29:
            o9.i r4 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            r5.m86750r(r4, r0)
            r0.mo213700a()
            o9.i r4 = r3.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            r5.m86747o(r4, r0)
        L3a:
            r5.mo86733a(r2, r3)
            o9.i$b r4 = r2.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String()
            if (r4 == 0) goto L46
            r4.mo86733a(r2, r3)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p265g9.C29142h.m86782s(coil.request.SuccessResult, q9.a, g9.c):void");
    }

    /* renamed from: t */
    public final void m86783t(int level) {
        MemoryCache value;
        Lazy<MemoryCache> lazy = this.memoryCacheLazy;
        if (lazy == null || (value = lazy.getValue()) == null) {
            return;
        }
        value.mo34607a(level);
    }
}
