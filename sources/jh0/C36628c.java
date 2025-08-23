package jh0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh0.C27269i;
import java.util.concurrent.ConcurrentHashMap;
import jh0.C36627b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import vh0.ViewEvent;

/* compiled from: SessionEndedMetricDispatcher.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0015J!\u0010\"\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)¨\u0006+"}, m122960d2 = {"Ljh0/c;", "Ljh0/d;", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "", "sessionId", "Lfh0/i$c;", "startReason", "", "ntpOffsetAtStartMs", "", "backgroundEventTracking", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lfh0/i$c;JZ)V", "ntpOffsetAtEndMs", "g", "(Ljava/lang/String;J)V", "b", "(Ljava/lang/String;)V", "Lvh0/e;", "viewEvent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lvh0/e;)V", "errorKind", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljh0/b$b;", "missedEventType", "e", "(Ljava/lang/String;Ljh0/b$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "k", "(Ljava/lang/String;Lvh0/e;)Ljava/lang/String;", "Lbf0/a;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljh0/b;", "Ljava/util/concurrent/ConcurrentHashMap;", "metricsBySessionId", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: jh0.c */
/* loaded from: classes17.dex */
public final class C36628c implements InterfaceC36629d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, C36627b> metricsBySessionId;

    /* compiled from: SessionEndedMetricDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.c$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final a f140664d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[Mobile Metric] RUM Session Ended";
        }
    }

    /* compiled from: SessionEndedMetricDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.c$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: e */
        public final /* synthetic */ String f140666e;

        /* renamed from: f */
        public final /* synthetic */ String f140667f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(0);
            this.f140666e = str;
            this.f140667f = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return C36628c.this.m109458j(this.f140666e, this.f140667f);
        }
    }

    /* compiled from: SessionEndedMetricDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: jh0.c$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: e */
        public final /* synthetic */ String f140669e;

        /* renamed from: f */
        public final /* synthetic */ ViewEvent f140670f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, ViewEvent viewEvent) {
            super(0);
            this.f140669e = str;
            this.f140670f = viewEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return C36628c.this.m109459k(this.f140669e, this.f140670f);
        }
    }

    public C36628c(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
        this.metricsBySessionId = new ConcurrentHashMap<>();
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: a */
    public void mo109451a(@NotNull String sessionId, @NotNull ViewEvent viewEvent) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(viewEvent, "viewEvent");
        C36627b c36627b = this.metricsBySessionId.get(sessionId);
        if (c36627b != null ? c36627b.m109435g(viewEvent) : false) {
            return;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, new c(sessionId, viewEvent), null, false, null, 56, null);
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: b */
    public void mo109452b(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C36627b c36627b = this.metricsBySessionId.get(sessionId);
        if (c36627b != null) {
            c36627b.m109434f();
        }
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: c */
    public void mo109453c(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C36627b c36627b = this.metricsBySessionId.get(sessionId);
        if (c36627b != null) {
            c36627b.m109433e();
        }
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: d */
    public void mo109454d(@NotNull String sessionId, String errorKind) {
        Unit unit;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C36627b c36627b = this.metricsBySessionId.get(sessionId);
        if (c36627b != null) {
            c36627b.m109431c(errorKind);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, new b(sessionId, errorKind), null, false, null, 56, null);
        }
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: e */
    public void mo109455e(@NotNull String sessionId, @NotNull C36627b.b missedEventType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(missedEventType, "missedEventType");
        C36627b c36627b = this.metricsBySessionId.get(sessionId);
        if (c36627b != null) {
            c36627b.m109432d(missedEventType);
        }
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: f */
    public void mo109456f(@NotNull String sessionId, @NotNull C27269i.c startReason, long ntpOffsetAtStartMs, boolean backgroundEventTracking) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(startReason, "startReason");
        this.metricsBySessionId.put(sessionId, new C36627b(sessionId, startReason, ntpOffsetAtStartMs, backgroundEventTracking));
    }

    @Override // jh0.InterfaceC36629d
    /* renamed from: g */
    public void mo109457g(@NotNull String sessionId, long ntpOffsetAtEndMs) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C36627b c36627bRemove = this.metricsBySessionId.remove(sessionId);
        if (c36627bRemove != null) {
            InterfaceC6448a.b.m28028d(this.internalLogger, a.f140664d, c36627bRemove.m109442n(ntpOffsetAtEndMs), 15.0f, null, 8, null);
        }
    }

    /* renamed from: j */
    public final String m109458j(String sessionId, String errorKind) {
        return "Failed to track " + errorKind + " error, session " + sessionId + " has ended";
    }

    /* renamed from: k */
    public final String m109459k(String sessionId, ViewEvent viewEvent) {
        String url = viewEvent.getView().getUrl();
        return "Failed to track " + (Intrinsics.m123810e(url, "com/datadog/application-launch/view") ? "AppLaunch" : Intrinsics.m123810e(url, "com/datadog/background/view") ? "Background" : "Custom") + " view in session with different UUID " + sessionId;
    }
}
