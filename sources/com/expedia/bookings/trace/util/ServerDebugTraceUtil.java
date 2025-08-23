package com.expedia.bookings.trace.util;

import android.os.SystemClock;
import com.expedia.bookings.trace.data.DebugTraceToken;
import com.expedia.bookings.trace.services.ServerDebugTracingServices;
import com.expedia.bookings.trace.util.ServerDebugTraceUtil;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.InterfaceC80856x;

/* compiled from: ServerDebugTraceUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/trace/util/ServerDebugTraceUtil;", "", "<init>", "()V", "Companion", "DebugTokenAndTimestamp", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ServerDebugTraceUtil {
    public static final int $stable = 0;
    private static DebugTokenAndTimestamp debugTokenAndTimeStamp = null;
    private static boolean debugTraceEnabled = false;

    @NotNull
    private static final C78332b<Unit> disabledSubject;

    @NotNull
    private static final C78332b<Throwable> errorSubject;

    @NotNull
    private static final C78332b<Unit> fetchingSubject;

    @NotNull
    private static final ServerDebugTracingServices serverDebugTracingServices;

    @NotNull
    private static final C78332b<String> successSubject;
    private static final long tokenLifeSpanMilliSec = 600000;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final ArrayList<Pair<String, String>> debugTraceData = new ArrayList<>();

    /* compiled from: ServerDebugTraceUtil.kt */
    @Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\t0\t0\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00120\u00120\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u001d0\u001d0\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR%\u0010 \u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\t0\t0\u00158\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001aR<\u0010%\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120#0\"j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120#`$8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/trace/util/ServerDebugTraceUtil$Companion;", "", "<init>", "()V", "", "timeStamp", "", "isTimestampActive", "(Ljava/lang/Long;)Z", "", "requestDebugTraceToken", "Lws3/x;", "Lcom/expedia/bookings/trace/data/DebugTraceToken;", "getDebugTraceTokenResponseObserver", "()Lws3/x;", "toggleDebugTrace", "isDebugTracingAvailable", "()Z", "", "getDebugTokenAndRefreshIfNeeded", "()Ljava/lang/String;", "Lvt3/b;", "kotlin.jvm.PlatformType", "fetchingSubject", "Lvt3/b;", "getFetchingSubject", "()Lvt3/b;", "successSubject", "getSuccessSubject", "", "errorSubject", "getErrorSubject", "disabledSubject", "getDisabledSubject", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "debugTraceData", "Ljava/util/ArrayList;", "debugTraceEnabled", "Z", "Lcom/expedia/bookings/trace/util/ServerDebugTraceUtil$DebugTokenAndTimestamp;", "debugTokenAndTimeStamp", "Lcom/expedia/bookings/trace/util/ServerDebugTraceUtil$DebugTokenAndTimestamp;", "Lcom/expedia/bookings/trace/services/ServerDebugTracingServices;", "serverDebugTracingServices", "Lcom/expedia/bookings/trace/services/ServerDebugTracingServices;", "tokenLifeSpanMilliSec", "J", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final InterfaceC80856x<DebugTraceToken> getDebugTraceTokenResponseObserver() {
            return new AbstractC35179c<DebugTraceToken>() { // from class: com.expedia.bookings.trace.util.ServerDebugTraceUtil$Companion$getDebugTraceTokenResponseObserver$1
                @Override // ws3.InterfaceC80856x
                public void onError(Throwable e14) {
                    Intrinsics.checkNotNullParameter(e14, "e");
                    ServerDebugTraceUtil.INSTANCE.getErrorSubject().onNext(e14);
                }

                @Override // ws3.InterfaceC80856x
                public void onNext(DebugTraceToken debugTraceToken) {
                    Intrinsics.checkNotNullParameter(debugTraceToken, "debugTraceToken");
                    String data = debugTraceToken.getData();
                    if (data == null || StringsKt.m130339n0(data)) {
                        ServerDebugTraceUtil.INSTANCE.getErrorSubject().onNext(new Throwable("Api returned invalid token", null));
                        return;
                    }
                    String data2 = debugTraceToken.getData();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    ServerDebugTraceUtil.Companion companion = ServerDebugTraceUtil.INSTANCE;
                    ServerDebugTraceUtil.debugTokenAndTimeStamp = new ServerDebugTraceUtil.DebugTokenAndTimestamp(data2, jElapsedRealtime);
                    ServerDebugTraceUtil.INSTANCE.getSuccessSubject().onNext(data2);
                }

                @Override // ws3.InterfaceC80856x
                public void onComplete() {
                }
            };
        }

        private final boolean isTimestampActive(Long timeStamp) {
            return timeStamp != null && SystemClock.elapsedRealtime() - timeStamp.longValue() < ServerDebugTraceUtil.tokenLifeSpanMilliSec;
        }

        private final void requestDebugTraceToken() {
            ServerDebugTraceUtil.serverDebugTracingServices.getDebugTraceToken(getDebugTraceTokenResponseObserver());
            getFetchingSubject().onNext(Unit.f159932a);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String getDebugTokenAndRefreshIfNeeded() {
            /*
                r4 = this;
                boolean r0 = com.expedia.bookings.trace.util.ServerDebugTraceUtil.access$getDebugTraceEnabled$cp()
                r1 = 0
                if (r0 == 0) goto L26
                com.expedia.bookings.trace.util.ServerDebugTraceUtil$DebugTokenAndTimestamp r0 = com.expedia.bookings.trace.util.ServerDebugTraceUtil.access$getDebugTokenAndTimeStamp$cp()
                if (r0 == 0) goto L23
                com.expedia.bookings.trace.util.ServerDebugTraceUtil$DebugTokenAndTimestamp r0 = com.expedia.bookings.trace.util.ServerDebugTraceUtil.access$getDebugTokenAndTimeStamp$cp()
                if (r0 == 0) goto L1c
                long r2 = r0.getTimeStamp()
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
                goto L1d
            L1c:
                r0 = r1
            L1d:
                boolean r0 = r4.isTimestampActive(r0)
                if (r0 != 0) goto L26
            L23:
                r4.requestDebugTraceToken()
            L26:
                com.expedia.bookings.trace.util.ServerDebugTraceUtil$DebugTokenAndTimestamp r4 = com.expedia.bookings.trace.util.ServerDebugTraceUtil.access$getDebugTokenAndTimeStamp$cp()
                if (r4 == 0) goto L31
                java.lang.String r4 = r4.getDebugToken()
                return r4
            L31:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.trace.util.ServerDebugTraceUtil.Companion.getDebugTokenAndRefreshIfNeeded():java.lang.String");
        }

        @NotNull
        public final C78332b<Unit> getDisabledSubject() {
            return ServerDebugTraceUtil.disabledSubject;
        }

        @NotNull
        public final C78332b<Throwable> getErrorSubject() {
            return ServerDebugTraceUtil.errorSubject;
        }

        @NotNull
        public final C78332b<Unit> getFetchingSubject() {
            return ServerDebugTraceUtil.fetchingSubject;
        }

        @NotNull
        public final C78332b<String> getSuccessSubject() {
            return ServerDebugTraceUtil.successSubject;
        }

        @JvmStatic
        public final boolean isDebugTracingAvailable() {
            DebugTokenAndTimestamp debugTokenAndTimestamp = ServerDebugTraceUtil.debugTokenAndTimeStamp;
            String debugToken = debugTokenAndTimestamp != null ? debugTokenAndTimestamp.getDebugToken() : null;
            return !(debugToken == null || StringsKt.m130339n0(debugToken));
        }

        public final void toggleDebugTrace() {
            ServerDebugTraceUtil.debugTraceEnabled = !ServerDebugTraceUtil.debugTraceEnabled;
            if (ServerDebugTraceUtil.debugTraceEnabled) {
                getDebugTokenAndRefreshIfNeeded();
            } else {
                ServerDebugTraceUtil.debugTokenAndTimeStamp = null;
                getDisabledSubject().onNext(Unit.f159932a);
            }
        }

        private Companion() {
        }
    }

    /* compiled from: ServerDebugTraceUtil.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/trace/util/ServerDebugTraceUtil$DebugTokenAndTimestamp;", "", "debugToken", "", "timeStamp", "", "<init>", "(Ljava/lang/String;J)V", "getDebugToken", "()Ljava/lang/String;", "getTimeStamp", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DebugTokenAndTimestamp {

        @NotNull
        private final String debugToken;
        private final long timeStamp;

        public DebugTokenAndTimestamp(@NotNull String debugToken, long j14) {
            Intrinsics.checkNotNullParameter(debugToken, "debugToken");
            this.debugToken = debugToken;
            this.timeStamp = j14;
        }

        public static /* synthetic */ DebugTokenAndTimestamp copy$default(DebugTokenAndTimestamp debugTokenAndTimestamp, String str, long j14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = debugTokenAndTimestamp.debugToken;
            }
            if ((i14 & 2) != 0) {
                j14 = debugTokenAndTimestamp.timeStamp;
            }
            return debugTokenAndTimestamp.copy(str, j14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getDebugToken() {
            return this.debugToken;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTimeStamp() {
            return this.timeStamp;
        }

        @NotNull
        public final DebugTokenAndTimestamp copy(@NotNull String debugToken, long timeStamp) {
            Intrinsics.checkNotNullParameter(debugToken, "debugToken");
            return new DebugTokenAndTimestamp(debugToken, timeStamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DebugTokenAndTimestamp)) {
                return false;
            }
            DebugTokenAndTimestamp debugTokenAndTimestamp = (DebugTokenAndTimestamp) other;
            return Intrinsics.m123810e(this.debugToken, debugTokenAndTimestamp.debugToken) && this.timeStamp == debugTokenAndTimestamp.timeStamp;
        }

        @NotNull
        public final String getDebugToken() {
            return this.debugToken;
        }

        public final long getTimeStamp() {
            return this.timeStamp;
        }

        public int hashCode() {
            return (this.debugToken.hashCode() * 31) + Long.hashCode(this.timeStamp);
        }

        @NotNull
        public String toString() {
            return "DebugTokenAndTimestamp(debugToken=" + this.debugToken + ", timeStamp=" + this.timeStamp + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        fetchingSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        successSubject = c78332bM246056c2;
        C78332b<Throwable> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        errorSubject = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        disabledSubject = c78332bM246056c4;
        serverDebugTracingServices = new ServerDebugTracingServices(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
    }

    @JvmStatic
    public static final String getDebugTokenAndRefreshIfNeeded() {
        return INSTANCE.getDebugTokenAndRefreshIfNeeded();
    }

    @JvmStatic
    public static final boolean isDebugTracingAvailable() {
        return INSTANCE.isDebugTracingAvailable();
    }
}
