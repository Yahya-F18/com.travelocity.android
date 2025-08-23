package aw3;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C7161e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88763v;

/* compiled from: Channels.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"T", "Law3/j;", "Lzv3/v;", AppsFlyerProperties.CHANNEL, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/j;Lzv3/v;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "consume", "d", "(Law3/j;Lzv3/v;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", PhoneLaunchActivity.TAG, "(Lzv3/v;)Law3/i;", "b", "Lxv3/o0;", "scope", "e", "(Law3/i;Lxv3/o0;)Lzv3/v;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: aw3.m */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5612m {

    /* compiled from: Channels.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m123675f = "Channels.kt", m123676l = {32, WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "emitAllImpl$FlowKt__ChannelsKt")
    /* renamed from: aw3.m$a */
    public static final class a<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f29838d;

        /* renamed from: e */
        public Object f29839e;

        /* renamed from: f */
        public Object f29840f;

        /* renamed from: g */
        public boolean f29841g;

        /* renamed from: h */
        public /* synthetic */ Object f29842h;

        /* renamed from: i */
        public int f29843i;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f29842h = obj;
            this.f29843i |= Integer.MIN_VALUE;
            return C5612m.m25734d(null, null, false, this);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m25732b(@NotNull InterfaceC88763v<? extends T> interfaceC88763v) {
        return new C5596e(interfaceC88763v, true, null, 0, null, 28, null);
    }

    /* renamed from: c */
    public static final <T> Object m25733c(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull InterfaceC88763v<? extends T> interfaceC88763v, @NotNull Continuation<? super Unit> continuation) {
        Object objM25734d = m25734d(interfaceC5606j, interfaceC88763v, true, continuation);
        return objM25734d == C23268a.m68194g() ? objM25734d : Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [aw3.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25734d(aw3.InterfaceC5606j<? super T> r6, zv3.InterfaceC88763v<? extends T> r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof aw3.C5612m.a
            if (r0 == 0) goto L13
            r0 = r9
            aw3.m$a r0 = (aw3.C5612m.a) r0
            int r1 = r0.f29843i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29843i = r1
            goto L18
        L13:
            aw3.m$a r0 = new aw3.m$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f29842h
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f29843i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f29841g
            java.lang.Object r6 = r0.f29840f
            zv3.i r6 = (zv3.InterfaceC88750i) r6
            java.lang.Object r7 = r0.f29839e
            zv3.v r7 = (zv3.InterfaceC88763v) r7
            java.lang.Object r2 = r0.f29838d
            aw3.j r2 = (aw3.InterfaceC5606j) r2
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f29841g
            java.lang.Object r6 = r0.f29840f
            zv3.i r6 = (zv3.InterfaceC88750i) r6
            java.lang.Object r7 = r0.f29839e
            zv3.v r7 = (zv3.InterfaceC88763v) r7
            java.lang.Object r2 = r0.f29838d
            aw3.j r2 = (aw3.InterfaceC5606j) r2
            kotlin.ResultKt.m122984b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            kotlin.ResultKt.m122984b(r9)
            aw3.C5608k.m25651B(r6)
            zv3.i r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f29838d = r6     // Catch: java.lang.Throwable -> L3c
            r0.f29839e = r7     // Catch: java.lang.Throwable -> L3c
            r0.f29840f = r9     // Catch: java.lang.Throwable -> L3c
            r0.f29841g = r8     // Catch: java.lang.Throwable -> L3c
            r0.f29843i = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.mo278881a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f29838d = r2     // Catch: java.lang.Throwable -> L3c
            r0.f29839e = r7     // Catch: java.lang.Throwable -> L3c
            r0.f29840f = r6     // Catch: java.lang.Throwable -> L3c
            r0.f29841g = r8     // Catch: java.lang.Throwable -> L3c
            r0.f29843i = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            zv3.C88755n.m278954a(r7, r6)
        L9a:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            zv3.C88755n.m278954a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5612m.m25734d(aw3.j, zv3.v, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC88763v<T> m25735e(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull InterfaceC84103o0 interfaceC84103o0) {
        return C7161e.m30388b(interfaceC5604i).mo25606m(interfaceC84103o0);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5604i<T> m25736f(@NotNull InterfaceC88763v<? extends T> interfaceC88763v) {
        return new C5596e(interfaceC88763v, false, null, 0, null, 28, null);
    }
}
