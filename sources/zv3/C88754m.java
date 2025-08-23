package zv3;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import cw3.AbstractC20909z;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BufferedChannel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*J!\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0001\u0010\u0010R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¨\u00064"}, m122960d2 = {"Lzv3/m;", "E", "Lcw3/z;", "", "id", "prev", "Lzv3/e;", AppsFlyerProperties.CHANNEL, "", "pointers", "<init>", "(JLzv3/m;Lzv3/e;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ModuleResponse.JSON_PROPERTY_ELEMENT, "", "G", "(ILjava/lang/Object;)V", "A", "(I)Ljava/lang/Object;", "D", "w", "(I)V", "", "B", "value", "F", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "", Defaults.ABLY_VERSION_PARAM, "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "x", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "s", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "receiver", "C", "(IZ)V", "h", "Lzv3/e;", "_channel", "y", "()Lzv3/e;", "r", "()I", "numberOfSlots", "data", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv3.m */
/* loaded from: classes11.dex */
public final class C88754m<E> extends AbstractC20909z<C88754m<E>> {

    /* renamed from: h, reason: from kotlin metadata */
    public final C88746e<E> _channel;

    /* renamed from: i */
    public final /* synthetic */ AtomicReferenceArray f367073i;

    public C88754m(long j14, C88754m<E> c88754m, C88746e<E> c88746e, int i14) {
        super(j14, c88754m, i14);
        this._channel = c88746e;
        this.f367073i = new AtomicReferenceArray(C88747f.f367045b * 2);
    }

    /* renamed from: A */
    public final E m278942A(int index) {
        return (E) getF367073i().get(index * 2);
    }

    /* renamed from: B */
    public final Object m278943B(int index) {
        return getF367073i().get((index * 2) + 1);
    }

    /* renamed from: C */
    public final void m278944C(int index, boolean receiver) {
        if (receiver) {
            m278952y().m278872u1((this.id * C88747f.f367045b) + index);
        }
        m61181t();
    }

    /* renamed from: D */
    public final E m278945D(int index) {
        E eM278942A = m278942A(index);
        m278950w(index);
        return eM278942A;
    }

    /* renamed from: E */
    public final void m278946E(int index, Object value) {
        getF367073i().set(index * 2, value);
    }

    /* renamed from: F */
    public final void m278947F(int index, Object value) {
        getF367073i().set((index * 2) + 1, value);
    }

    /* renamed from: G */
    public final void m278948G(int index, E element) {
        m278946E(index, element);
    }

    @Override // cw3.AbstractC20909z
    /* renamed from: r */
    public int mo61179r() {
        return C88747f.f367045b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        m278950w(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0067, code lost:
    
        r3 = m278952y().onUndeliveredElement;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r3 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        cw3.C20905v.m61168a(r3, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // cw3.AbstractC20909z
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo61180s(int r4, java.lang.Throwable r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r6) {
        /*
            r3 = this;
            int r5 = zv3.C88747f.f367045b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.m278942A(r4)
        Le:
            java.lang.Object r1 = r3.m278943B(r4)
            boolean r2 = r1 instanceof xv3.InterfaceC84067f3
            if (r2 != 0) goto L73
            boolean r2 = r1 instanceof zv3.WaiterEB
            if (r2 == 0) goto L1b
            goto L73
        L1b:
            cw3.c0 r2 = zv3.C88747f.m278904j()
            if (r1 == r2) goto L62
            cw3.c0 r2 = zv3.C88747f.m278903i()
            if (r1 != r2) goto L28
            goto L62
        L28:
            cw3.c0 r2 = zv3.C88747f.m278910p()
            if (r1 == r2) goto Le
            cw3.c0 r2 = zv3.C88747f.m278911q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            cw3.c0 r3 = zv3.C88747f.m278900f()
            if (r1 == r3) goto L99
            cw3.c0 r3 = zv3.C88747f.f367047d
            if (r1 != r3) goto L40
            goto L99
        L40:
            cw3.c0 r3 = zv3.C88747f.m278920z()
            if (r1 != r3) goto L47
            goto L99
        L47:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "unexpected state: "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L62:
            r3.m278950w(r4)
            if (r0 == 0) goto L99
            zv3.e r3 = r3.m278952y()
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r3 = r3.onUndeliveredElement
            if (r3 == 0) goto L99
            cw3.C20905v.m61168a(r3, r5, r6)
            return
        L73:
            if (r0 == 0) goto L7a
            cw3.c0 r2 = zv3.C88747f.m278904j()
            goto L7e
        L7a:
            cw3.c0 r2 = zv3.C88747f.m278903i()
        L7e:
            boolean r1 = r3.m278949v(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.m278950w(r4)
            r1 = r0 ^ 1
            r3.m278944C(r4, r1)
            if (r0 == 0) goto L99
            zv3.e r3 = r3.m278952y()
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r3 = r3.onUndeliveredElement
            if (r3 == 0) goto L99
            cw3.C20905v.m61168a(r3, r5, r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88754m.mo61180s(int, java.lang.Throwable, kotlin.coroutines.CoroutineContext):void");
    }

    /* renamed from: v */
    public final boolean m278949v(int index, Object from, Object to4) {
        return C88753l.m278941a(getF367073i(), (index * 2) + 1, from, to4);
    }

    /* renamed from: w */
    public final void m278950w(int index) {
        m278946E(index, null);
    }

    /* renamed from: x */
    public final Object m278951x(int index, Object update) {
        return getF367073i().getAndSet((index * 2) + 1, update);
    }

    @NotNull
    /* renamed from: y */
    public final C88746e<E> m278952y() {
        C88746e<E> c88746e = this._channel;
        Intrinsics.m123812g(c88746e);
        return c88746e;
    }

    /* renamed from: z, reason: from getter */
    public final /* synthetic */ AtomicReferenceArray getF367073i() {
        return this.f367073i;
    }
}
