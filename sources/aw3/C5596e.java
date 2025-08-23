package aw3;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC7160d;
import kotlin.C7180x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;
import zv3.InterfaceC88761t;
import zv3.InterfaceC88763v;

/* compiled from: Channels.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001e\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u000b\u0010*\u001a\u00020)8\u0002X\u0082\u0004¨\u0006+"}, m122960d2 = {"Law3/e;", "T", "Lbw3/d;", "Lzv3/v;", AppsFlyerProperties.CHANNEL, "", "consume", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Lzv3/v;ZLkotlin/coroutines/CoroutineContext;ILzv3/a;)V", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "Law3/i;", "j", "()Law3/i;", "Lzv3/t;", "scope", "", "e", "(Lzv3/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/o0;", "m", "(Lxv3/o0;)Lzv3/v;", "Law3/j;", "collector", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "o", "()V", "g", "Lzv3/v;", "h", "Z", "", "consumed", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw3.e */
/* loaded from: classes11.dex */
public final class C5596e<T> extends AbstractC7160d<T> {

    /* renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f29787i = AtomicIntegerFieldUpdater.newUpdater(C5596e.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88763v<T> channel;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean consume;

    public /* synthetic */ C5596e(InterfaceC88763v interfaceC88763v, boolean z14, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC88763v, z14, (i15 & 4) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext, (i15 & 8) != 0 ? -3 : i14, (i15 & 16) != 0 ? EnumC88742a.f367004d : enumC88742a);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: c */
    public String mo25604c() {
        return "channel=" + this.channel;
    }

    @Override // kotlin.AbstractC7160d, aw3.InterfaceC5604i
    public Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        if (this.capacity != -3) {
            Object objCollect = super.collect(interfaceC5606j, continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
        m25607o();
        Object objM25734d = C5612m.m25734d(interfaceC5606j, this.channel, this.consume, continuation);
        return objM25734d == C23268a.m68194g() ? objM25734d : Unit.f159932a;
    }

    @Override // kotlin.AbstractC7160d
    /* renamed from: e */
    public Object mo25587e(@NotNull InterfaceC88761t<? super T> interfaceC88761t, @NotNull Continuation<? super Unit> continuation) {
        Object objM25734d = C5612m.m25734d(new C7180x(interfaceC88761t), this.channel, this.consume, continuation);
        return objM25734d == C23268a.m68194g() ? objM25734d : Unit.f159932a;
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: f */
    public AbstractC7160d<T> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return new C5596e(this.channel, this.consume, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: j */
    public InterfaceC5604i<T> mo25605j() {
        return new C5596e(this.channel, this.consume, null, 0, null, 28, null);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: m */
    public InterfaceC88763v<T> mo25606m(@NotNull InterfaceC84103o0 scope) {
        m25607o();
        return this.capacity == -3 ? this.channel : super.mo25606m(scope);
    }

    /* renamed from: o */
    public final void m25607o() {
        if (this.consume && f29787i.getAndSet(this, 1) != 0) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5596e(@NotNull InterfaceC88763v<? extends T> interfaceC88763v, boolean z14, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(coroutineContext, i14, enumC88742a);
        this.channel = interfaceC88763v;
        this.consume = z14;
        this.consumed$volatile = 0;
    }
}
