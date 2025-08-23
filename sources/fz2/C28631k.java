package fz2;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vx2.InboundMsgData;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: InboundDataQueue.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lfz2/k;", "", "<init>", "()V", "Lvx2/x;", "data", "", "b", "(Lvx2/x;)V", PhoneLaunchActivity.TAG, "()Lvx2/x;", "d", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Queue;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Queue;", "queue", "Law3/d0;", "Law3/d0;", "g", "()Law3/d0;", "setListener", "(Law3/d0;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Liw3/a;", "Liw3/a;", "coroutineLock", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.k */
/* loaded from: classes2.dex */
public final class C28631k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Queue<InboundMsgData> queue = new LinkedList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5595d0<Object> listener = C5609k0.m25715b(0, 0, null, 7, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a coroutineLock = C35705g.m106817b(false, 1, null);

    /* compiled from: InboundDataQueue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.util.InboundDataQueue$emitEvent$1", m123675f = "InboundDataQueue.kt", m123676l = {55, PinConfig.BITMAP_LENGTH_DP}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fz2.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f106282d;

        /* renamed from: e */
        public Object f106283e;

        /* renamed from: f */
        public int f106284f;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C28631k.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC35699a interfaceC35699a;
            C28631k c28631k;
            Throwable th4;
            InterfaceC35699a interfaceC35699a2;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f106284f;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    interfaceC35699a = C28631k.this.coroutineLock;
                    c28631k = C28631k.this;
                    this.f106282d = interfaceC35699a;
                    this.f106283e = c28631k;
                    this.f106284f = 1;
                    if (interfaceC35699a.mo106785d(null, this) != objM68194g) {
                    }
                    return objM68194g;
                }
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC35699a2 = (InterfaceC35699a) this.f106282d;
                    try {
                        ResultKt.m122984b(obj);
                        Unit unit = Unit.f159932a;
                        interfaceC35699a2.mo106786e(null);
                        return Unit.f159932a;
                    } catch (Throwable th5) {
                        th4 = th5;
                        interfaceC35699a2.mo106786e(null);
                        throw th4;
                    }
                }
                c28631k = (C28631k) this.f106283e;
                InterfaceC35699a interfaceC35699a3 = (InterfaceC35699a) this.f106282d;
                ResultKt.m122984b(obj);
                interfaceC35699a = interfaceC35699a3;
                InterfaceC5595d0<Object> interfaceC5595d0M85280g = c28631k.m85280g();
                this.f106282d = interfaceC35699a;
                this.f106283e = null;
                this.f106284f = 2;
                if (interfaceC5595d0M85280g.emit(null, this) != objM68194g) {
                    interfaceC35699a2 = interfaceC35699a;
                    Unit unit2 = Unit.f159932a;
                    interfaceC35699a2.mo106786e(null);
                    return Unit.f159932a;
                }
                return objM68194g;
            } catch (Throwable th6) {
                InterfaceC35699a interfaceC35699a4 = interfaceC35699a;
                th4 = th6;
                interfaceC35699a2 = interfaceC35699a4;
                interfaceC35699a2.mo106786e(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public final void m85275b(@NotNull InboundMsgData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.queue.offer(data);
    }

    /* renamed from: c */
    public final void m85276c() {
        this.queue.clear();
    }

    /* renamed from: d */
    public final void m85277d() {
        this.queue.remove();
    }

    /* renamed from: e */
    public final void m85278e() {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264494a()), null, null, new a(null), 3, null);
    }

    /* renamed from: f */
    public final InboundMsgData m85279f() {
        return this.queue.peek();
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC5595d0<Object> m85280g() {
        return this.listener;
    }
}
