package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractCoroutine.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001b\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JL\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010\u00172\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00028\u00012'\u0010)\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190'¢\u0006\u0002\b(¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, m122960d2 = {"Lxv3/a;", "T", "Lxv3/g2;", "Lxv3/b2;", "Lkotlin/coroutines/Continuation;", "Lxv3/o0;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "", "initParentJob", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "<init>", "(Lkotlin/coroutines/CoroutineContext;ZZ)V", "value", "", "Z0", "(Ljava/lang/Object;)V", "", "cause", "handled", "Y0", "(Ljava/lang/Throwable;Z)V", "", "R", "()Ljava/lang/String;", "", "state", "H0", "Lkotlin/Result;", "result", "resumeWith", "X0", "exception", "t0", "(Ljava/lang/Throwable;)V", "C0", "Lxv3/q0;", "start", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "a1", "(Lxv3/q0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", PhoneLaunchActivity.TAG, "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getContext$annotations", "()V", "context", "getCoroutineContext", "coroutineContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "isActive", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC84038a<T> extends C84071g2 implements InterfaceC84046b2, Continuation<T>, InterfaceC84103o0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    public AbstractC84038a(@NotNull CoroutineContext coroutineContext, boolean z14, boolean z15) {
        super(z15);
        if (z14) {
            m264569u0((InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE));
        }
        this.context = coroutineContext.plus(this);
    }

    @Override // xv3.C84071g2
    @NotNull
    /* renamed from: C0 */
    public String mo264408C0() {
        String strM264613g = C84079i0.m264613g(this.context);
        if (strM264613g == null) {
            return super.mo264408C0();
        }
        return '\"' + strM264613g + "\":" + super.mo264408C0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xv3.C84071g2
    /* renamed from: H0 */
    public final void mo264409H0(Object state) {
        if (!(state instanceof C84049c0)) {
            mo264412Z0(state);
        } else {
            C84049c0 c84049c0 = (C84049c0) state;
            mo264411Y0(c84049c0.cause, c84049c0.m264451a());
        }
    }

    @Override // xv3.C84071g2
    @NotNull
    /* renamed from: R */
    public String mo264410R() {
        return C84119s0.m264733a(this) + " was cancelled";
    }

    /* renamed from: X0 */
    public void mo61175X0(Object state) {
        mo61174C(state);
    }

    @Override // xv3.C84071g2, xv3.InterfaceC84046b2
    /* renamed from: a */
    public boolean mo264413a() {
        return super.mo264413a();
    }

    /* renamed from: a1 */
    public final <R> void m264414a1(@NotNull EnumC84111q0 start, R receiver, @NotNull Function2<? super R, ? super Continuation<? super T>, ? extends Object> block) {
        start.m264724b(block, receiver, this);
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: getContext, reason: from getter */
    public final CoroutineContext getF160152d() {
        return this.context;
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.context;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(@NotNull Object result) {
        Object objM264529B0 = m264529B0(C84054d0.m264462b(result));
        if (objM264529B0 == C84076h2.f346763b) {
            return;
        }
        mo61175X0(objM264529B0);
    }

    @Override // xv3.C84071g2
    /* renamed from: t0 */
    public final void mo264415t0(@NotNull Throwable exception) {
        C84095m0.m264670a(this.context, exception);
    }

    /* renamed from: Z0 */
    public void mo264412Z0(T value) {
    }

    /* renamed from: Y0 */
    public void mo264411Y0(@NotNull Throwable cause, boolean handled) {
    }
}
