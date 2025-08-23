package gb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46463b;
import ma.C46466c0;
import ma.C46467d;
import ma.InterfaceC46502u0;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import qa.C62140b;
import qa.C62141c;
import qa.C62142d;
import xv3.InterfaceC84103o0;

/* compiled from: WsProtocol.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001:\u0002\t&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\b\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\b\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H&¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0018\u001a\u00020\u0017*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0004¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\f*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b*\u00020\fH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0004¢\u0006\u0004\b\u001e\u0010\u000fJ%\u0010\u001f\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0004¢\u0006\u0004\b\u001f\u0010\u000fJ-\u0010\"\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0006\u0010!\u001a\u00020 H\u0004¢\u0006\u0004\b\"\u0010#J\u001e\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0084@¢\u0006\u0004\b$\u0010\nJ\u0010\u0010%\u001a\u00020\bH\u0096@¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lgb/j;", "", "Lgb/f;", "webSocketConnection", "Lgb/j$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lgb/f;Lgb/j$b;)V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "messageMap", "d", "(Ljava/util/Map;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "k", "(Lma/d;)V", "l", "Lokio/ByteString;", "m", "(Ljava/util/Map;)Lokio/ByteString;", "o", "(Ljava/util/Map;)Ljava/lang/String;", "n", "(Ljava/lang/String;)Ljava/util/Map;", "i", "j", "Lgb/i;", "frameType", "h", "(Ljava/util/Map;Lgb/i;)V", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Lgb/f;", "getWebSocketConnection", "()Lgb/f;", "Lgb/j$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lgb/j$b;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb.j */
/* loaded from: classes12.dex */
public abstract class AbstractC29220j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29216f webSocketConnection;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    /* compiled from: WsProtocol.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m122960d2 = {"Lgb/j$a;", "", "Lgb/f;", "webSocketConnection", "Lgb/j$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lxv3/o0;", "scope", "Lgb/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lgb/f;Lgb/j$b;Lxv3/o0;)Lgb/j;", "", "getName", "()Ljava/lang/String;", "name", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.j$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        AbstractC29220j mo86925a(@NotNull InterfaceC29216f webSocketConnection, @NotNull b listener, @NotNull InterfaceC84103o0 scope);

        @NotNull
        String getName();
    }

    /* compiled from: WsProtocol.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\f\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, m122960d2 = {"Lgb/j$b;", "", "", "id", "", "payload", "", "d", "(Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "b", "(Ljava/util/Map;)V", "", "cause", "e", "(Ljava/lang/Throwable;)V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.j$b */
    public interface b {
        /* renamed from: a */
        void mo86942a(@NotNull String id4, Map<String, ? extends Object> payload);

        /* renamed from: b */
        void mo86943b(Map<String, ? extends Object> payload);

        /* renamed from: c */
        void mo86944c(@NotNull String id4);

        /* renamed from: d */
        void mo86945d(@NotNull String id4, @NotNull Map<String, ? extends Object> payload);

        /* renamed from: e */
        void mo86946e(@NotNull Throwable cause);
    }

    /* compiled from: WsProtocol.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.j$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f108521a;

        static {
            int[] iArr = new int[EnumC29219i.values().length];
            try {
                iArr[EnumC29219i.f108515d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC29219i.f108516e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f108521a = iArr;
        }
    }

    /* compiled from: WsProtocol.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WsProtocol", m123675f = "WsProtocol.kt", m123676l = {130}, m123677m = "receiveMessageMap")
    /* renamed from: gb.j$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f108522d;

        /* renamed from: e */
        public Object f108523e;

        /* renamed from: f */
        public /* synthetic */ Object f108524f;

        /* renamed from: h */
        public int f108526h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f108524f = obj;
            this.f108526h |= Integer.MIN_VALUE;
            return AbstractC29220j.this.m86951e(this);
        }
    }

    /* compiled from: WsProtocol.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WsProtocol", m123675f = "WsProtocol.kt", m123676l = {143}, m123677m = "run$suspendImpl")
    /* renamed from: gb.j$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f108527d;

        /* renamed from: e */
        public Object f108528e;

        /* renamed from: f */
        public /* synthetic */ Object f108529f;

        /* renamed from: h */
        public int f108531h;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f108529f = obj;
            this.f108531h |= Integer.MIN_VALUE;
            return AbstractC29220j.m86948g(AbstractC29220j.this, this);
        }
    }

    public AbstractC29220j(@NotNull InterfaceC29216f webSocketConnection, @NotNull b listener) {
        Intrinsics.checkNotNullParameter(webSocketConnection, "webSocketConnection");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.webSocketConnection = webSocketConnection;
        this.listener = listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004b -> B:23:0x004c). Please report as a decompilation issue!!! */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object m86948g(gb.AbstractC29220j r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            boolean r0 = r5 instanceof gb.AbstractC29220j.e
            if (r0 == 0) goto L13
            r0 = r5
            gb.j$e r0 = (gb.AbstractC29220j.e) r0
            int r1 = r0.f108531h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f108531h = r1
            goto L18
        L13:
            gb.j$e r0 = new gb.j$e
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f108529f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f108531h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f108528e
            gb.j r4 = (gb.AbstractC29220j) r4
            java.lang.Object r2 = r0.f108527d
            gb.j r2 = (gb.AbstractC29220j) r2
            kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Exception -> L31 java.util.concurrent.CancellationException -> L5e
            goto L4c
        L31:
            r4 = move-exception
            goto L56
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.m122984b(r5)
        L3e:
            r0.f108527d = r4     // Catch: java.lang.Exception -> L53 java.util.concurrent.CancellationException -> L5e
            r0.f108528e = r4     // Catch: java.lang.Exception -> L53 java.util.concurrent.CancellationException -> L5e
            r0.f108531h = r3     // Catch: java.lang.Exception -> L53 java.util.concurrent.CancellationException -> L5e
            java.lang.Object r5 = r4.m86951e(r0)     // Catch: java.lang.Exception -> L53 java.util.concurrent.CancellationException -> L5e
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r2 = r4
        L4c:
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Exception -> L31 java.util.concurrent.CancellationException -> L5e
            r4.mo86922d(r5)     // Catch: java.lang.Exception -> L31 java.util.concurrent.CancellationException -> L5e
            r4 = r2
            goto L3e
        L53:
            r5 = move-exception
            r2 = r4
            r4 = r5
        L56:
            gb.j$b r5 = r2.listener
            r5.mo86946e(r4)
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L5e:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.AbstractC29220j.m86948g(gb.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: a */
    public void m86949a() {
        this.webSocketConnection.close();
    }

    /* renamed from: b */
    public abstract Object mo86921b(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    /* renamed from: c, reason: from getter */
    public final b getListener() {
        return this.listener;
    }

    /* renamed from: d */
    public abstract void mo86922d(@NotNull Map<String, ? extends Object> messageMap);

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004b -> B:19:0x004c). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m86951e(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof gb.AbstractC29220j.d
            if (r0 == 0) goto L13
            r0 = r5
            gb.j$d r0 = (gb.AbstractC29220j.d) r0
            int r1 = r0.f108526h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f108526h = r1
            goto L18
        L13:
            gb.j$d r0 = new gb.j$d
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f108524f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f108526h
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.f108523e
            gb.j r4 = (gb.AbstractC29220j) r4
            java.lang.Object r2 = r0.f108522d
            gb.j r2 = (gb.AbstractC29220j) r2
            kotlin.ResultKt.m122984b(r5)
            goto L4c
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.m122984b(r5)
        L3c:
            gb.f r5 = r4.webSocketConnection
            r0.f108522d = r4
            r0.f108523e = r4
            r0.f108526h = r3
            java.lang.Object r5 = r5.mo86920e(r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r2 = r4
        L4c:
            java.lang.String r5 = (java.lang.String) r5
            java.util.Map r4 = r4.m86957n(r5)
            if (r4 == 0) goto L55
            return r4
        L55:
            r4 = r2
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.AbstractC29220j.m86951e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public Object m86952f(@NotNull Continuation<? super Unit> continuation) {
        return m86948g(this, continuation);
    }

    /* renamed from: h */
    public final void m86953h(@NotNull Map<String, ? extends Object> messageMap, @NotNull EnumC29219i frameType) {
        Intrinsics.checkNotNullParameter(messageMap, "messageMap");
        Intrinsics.checkNotNullParameter(frameType, "frameType");
        int i14 = c.f108521a[frameType.ordinal()];
        if (i14 == 1) {
            m86955j(messageMap);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m86954i(messageMap);
        }
    }

    /* renamed from: i */
    public final void m86954i(@NotNull Map<String, ? extends Object> messageMap) {
        Intrinsics.checkNotNullParameter(messageMap, "messageMap");
        this.webSocketConnection.send(m86956m(messageMap));
    }

    /* renamed from: j */
    public final void m86955j(@NotNull Map<String, ? extends Object> messageMap) {
        Intrinsics.checkNotNullParameter(messageMap, "messageMap");
        this.webSocketConnection.send(m86958o(messageMap));
    }

    /* renamed from: k */
    public abstract <D extends InterfaceC46502u0.a> void mo86923k(@NotNull C46467d<D> request);

    /* renamed from: l */
    public abstract <D extends InterfaceC46502u0.a> void mo86924l(@NotNull C46467d<D> request);

    @NotNull
    /* renamed from: m */
    public final ByteString m86956m(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Buffer buffer = new Buffer();
        C62140b.m193573a(new C62141c(buffer, null), map);
        return buffer.readByteString();
    }

    /* renamed from: n */
    public final Map<String, Object> m86957n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Object objFromJson = C46463b.f186413g.fromJson(new C62142d(new Buffer().writeUtf8(str)), C46466c0.f186428i);
            if (objFromJson instanceof Map) {
                return (Map) objFromJson;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @NotNull
    /* renamed from: o */
    public final String m86958o(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Buffer buffer = new Buffer();
        C62140b.m193573a(new C62141c(buffer, null), map);
        return buffer.readUtf8();
    }
}
