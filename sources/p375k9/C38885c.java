package p375k9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29137c;
import p375k9.InterfaceC38884b;
import p469o9.C57178i;
import p469o9.C57180k;
import p509p9.Size;

/* compiled from: RealInterceptorChain.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, m122960d2 = {"Lk9/c;", "Lk9/b$a;", "Lo9/i;", "initialRequest", "", "Lk9/b;", "interceptors", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, ReqResponseLog.KEY_REQUEST, "Lp9/i;", "size", "Lg9/c;", "eventListener", "", "isPlaceholderCached", "<init>", "(Lo9/i;Ljava/util/List;ILo9/i;Lp9/i;Lg9/c;Z)V", "Lo9/j;", "b", "(Lo9/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interceptor", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo9/i;Lk9/b;)V", "d", "(ILo9/i;Lp9/i;)Lk9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo9/i;", "getInitialRequest", "()Lo9/i;", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "I", "getIndex", "()I", "e", "Lp9/i;", "getSize", "()Lp9/i;", PhoneLaunchActivity.TAG, "Lg9/c;", "()Lg9/c;", "g", "Z", "()Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: k9.c */
/* loaded from: classes12.dex */
public final class C38885c implements InterfaceC38884b.a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C57178i initialRequest;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC38884b> interceptors;

    /* renamed from: c, reason: from kotlin metadata */
    public final int index;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C57178i request;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Size size;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29137c eventListener;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean isPlaceholderCached;

    /* compiled from: RealInterceptorChain.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.intercept.RealInterceptorChain", m123675f = "RealInterceptorChain.kt", m123676l = {25}, m123677m = "proceed")
    /* renamed from: k9.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f150691d;

        /* renamed from: e */
        public Object f150692e;

        /* renamed from: f */
        public /* synthetic */ Object f150693f;

        /* renamed from: h */
        public int f150695h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f150693f = obj;
            this.f150695h |= Integer.MIN_VALUE;
            return C38885c.this.mo116159b(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C38885c(@NotNull C57178i c57178i, @NotNull List<? extends InterfaceC38884b> list, int i14, @NotNull C57178i c57178i2, @NotNull Size size, @NotNull InterfaceC29137c interfaceC29137c, boolean z14) {
        this.initialRequest = c57178i;
        this.interceptors = list;
        this.index = i14;
        this.request = c57178i2;
        this.size = size;
        this.eventListener = interfaceC29137c;
        this.isPlaceholderCached = z14;
    }

    /* renamed from: e */
    public static /* synthetic */ C38885c m116160e(C38885c c38885c, int i14, C57178i c57178i, Size size, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = c38885c.index;
        }
        if ((i15 & 2) != 0) {
            c57178i = c38885c.getRequest();
        }
        if ((i15 & 4) != 0) {
            size = c38885c.getSize();
        }
        return c38885c.m116162d(i14, c57178i, size);
    }

    @Override // p375k9.InterfaceC38884b.a
    @NotNull
    /* renamed from: a, reason: from getter */
    public C57178i getRequest() {
        return this.request;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p375k9.InterfaceC38884b.a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo116159b(@org.jetbrains.annotations.NotNull p469o9.C57178i r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p469o9.AbstractC57179j> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof p375k9.C38885c.a
            if (r0 == 0) goto L13
            r0 = r13
            k9.c$a r0 = (p375k9.C38885c.a) r0
            int r1 = r0.f150695h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f150695h = r1
            goto L18
        L13:
            k9.c$a r0 = new k9.c$a
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f150693f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f150695h
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r11 = r0.f150692e
            k9.b r11 = (p375k9.InterfaceC38884b) r11
            java.lang.Object r12 = r0.f150691d
            k9.c r12 = (p375k9.C38885c) r12
            kotlin.ResultKt.m122984b(r13)
            r10 = r13
            r13 = r11
            r11 = r12
            r12 = r10
            goto L76
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3d:
            kotlin.ResultKt.m122984b(r13)
            int r13 = r11.index
            if (r13 <= 0) goto L50
            java.util.List<k9.b> r2 = r11.interceptors
            int r13 = r13 - r3
            java.lang.Object r13 = r2.get(r13)
            k9.b r13 = (p375k9.InterfaceC38884b) r13
            r11.m116161c(r12, r13)
        L50:
            java.util.List<k9.b> r13 = r11.interceptors
            int r2 = r11.index
            java.lang.Object r13 = r13.get(r2)
            k9.b r13 = (p375k9.InterfaceC38884b) r13
            int r2 = r11.index
            int r5 = r2 + 1
            r8 = 4
            r9 = 0
            r7 = 0
            r4 = r11
            r6 = r12
            k9.c r11 = m116160e(r4, r5, r6, r7, r8, r9)
            r0.f150691d = r4
            r0.f150692e = r13
            r0.f150695h = r3
            java.lang.Object r11 = r13.mo31523a(r11, r0)
            if (r11 != r1) goto L74
            return r1
        L74:
            r12 = r11
            r11 = r4
        L76:
            o9.j r12 = (p469o9.AbstractC57179j) r12
            o9.i r0 = r12.getCom.expedia.cars.utils.ReqResponseLog.KEY_REQUEST java.lang.String()
            r11.m116161c(r0, r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p375k9.C38885c.mo116159b(o9.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final void m116161c(C57178i request, InterfaceC38884b interceptor) {
        if (request.getContext() != this.initialRequest.getContext()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's context.").toString());
        }
        if (request.getData() == C57180k.f226743a) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot set the request's data to null.").toString());
        }
        if (request.getTarget() != this.initialRequest.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's target.").toString());
        }
        if (request.getLifecycle() != this.initialRequest.getLifecycle()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's lifecycle.").toString());
        }
        if (request.getSizeResolver() == this.initialRequest.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* renamed from: d */
    public final C38885c m116162d(int index, C57178i request, Size size) {
        return new C38885c(this.initialRequest, this.interceptors, index, request, size, this.eventListener, this.isPlaceholderCached);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC29137c getEventListener() {
        return this.eventListener;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    @Override // p375k9.InterfaceC38884b.a
    @NotNull
    public Size getSize() {
        return this.size;
    }
}
