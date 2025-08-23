package zv3;

import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import du3.C23268a;
import hw3.InterfaceC33245f;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobCancellationException;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84038a;
import xv3.C84071g2;

/* compiled from: ChannelCoroutine.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0015\u001a\u00020\u00032#\u0010\u0014\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0096A¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0096\u0001¢\u0006\u0004\b#\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b(\u0010'R\u000b\u0010*\u001a\u00020\b8\u0016X\u0097\u0005R\u000b\u0010+\u001a\u00020\b8\u0016X\u0097\u0005R\u000b\u0010,\u001a\u00020\b8\u0016X\u0097\u0005R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-8\u0016X\u0096\u0005R\u0017\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 0-8\u0016X\u0096\u0005R\u0013\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000-8\u0016X\u0097\u0005R\u001d\u00103\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000002018\u0016X\u0096\u0005¨\u00064"}, m122960d2 = {"Lzv3/h;", "E", "Lxv3/a;", "", "Lzv3/g;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "_channel", "", "initParentJob", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "<init>", "(Lkotlin/coroutines/CoroutineContext;Lzv3/g;ZZ)V", "", "cause", "q", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "i", "(Lkotlin/jvm/functions/Function1;)V", "Lzv3/i;", "iterator", "()Lzv3/i;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "d", "(Ljava/util/concurrent/CancellationException;)V", "K", "(Ljava/lang/Throwable;)V", "Lzv3/k;", "receiveCatching", "()Lzv3/k;", "tryReceive", "g", "Lzv3/g;", "c1", "()Lzv3/g;", "b1", AppsFlyerProperties.CHANNEL, "isClosedForReceive", "isClosedForSend", "isEmpty", "Lhw3/f;", "onReceive", "onReceiveCatching", "onReceiveOrNull", "", "Lzv3/w;", "onSend", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv3.h */
/* loaded from: classes11.dex */
public class C88749h<E> extends AbstractC84038a<Unit> implements InterfaceC88748g<E> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<E> _channel;

    public C88749h(@NotNull CoroutineContext coroutineContext, @NotNull InterfaceC88748g<E> interfaceC88748g, boolean z14, boolean z15) {
        super(coroutineContext, z14, z15);
        this._channel = interfaceC88748g;
    }

    @Override // xv3.C84071g2
    /* renamed from: K */
    public void mo264540K(@NotNull Throwable cause) {
        CancellationException cancellationExceptionM264522Q0 = C84071g2.m264522Q0(this, cause, null, 1, null);
        this._channel.mo278841d(cancellationExceptionM264522Q0);
        m264534F(cancellationExceptionM264522Q0);
    }

    @NotNull
    /* renamed from: c1 */
    public final InterfaceC88748g<E> m278924c1() {
        return this._channel;
    }

    @Override // xv3.C84071g2, xv3.InterfaceC84046b2
    /* renamed from: d */
    public final void mo264434d(CancellationException cause) {
        if (isCancelled()) {
            return;
        }
        if (cause == null) {
            cause = new JobCancellationException(mo264410R(), null, this);
        }
        mo264540K(cause);
    }

    @Override // zv3.InterfaceC88763v
    /* renamed from: e */
    public Object mo278843e(@NotNull Continuation<? super E> continuation) {
        return this._channel.mo278843e(continuation);
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: i */
    public void mo278849i(@NotNull Function1<? super Throwable, Unit> handler) {
        this._channel.mo278849i(handler);
    }

    @Override // zv3.InterfaceC88763v
    public boolean isEmpty() {
        return this._channel.isEmpty();
    }

    @Override // zv3.InterfaceC88763v
    @NotNull
    public InterfaceC88750i<E> iterator() {
        return this._channel.iterator();
    }

    @Override // zv3.InterfaceC88764w
    @NotNull
    /* renamed from: j */
    public Object mo136338j(E e14) {
        return this._channel.mo136338j(e14);
    }

    @Override // zv3.InterfaceC88763v
    @NotNull
    /* renamed from: k */
    public InterfaceC33245f<C88752k<E>> mo278853k() {
        return this._channel.mo278853k();
    }

    @Override // zv3.InterfaceC88763v
    @NotNull
    /* renamed from: n */
    public Object mo278858n() {
        return this._channel.mo278858n();
    }

    @Override // zv3.InterfaceC88763v
    /* renamed from: o */
    public Object mo278861o(@NotNull Continuation<? super C88752k<? extends E>> continuation) {
        Object objMo278861o = this._channel.mo278861o(continuation);
        C23268a.m68194g();
        return objMo278861o;
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: p */
    public boolean mo278863p() {
        return this._channel.mo278863p();
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: q */
    public boolean mo136339q(Throwable cause) {
        return this._channel.mo136339q(cause);
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: t */
    public Object mo136340t(E e14, @NotNull Continuation<? super Unit> continuation) {
        return this._channel.mo136340t(e14, continuation);
    }

    @NotNull
    /* renamed from: b1 */
    public final InterfaceC88748g<E> m278923b1() {
        return this;
    }
}
