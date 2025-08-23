package ch0;

import android.os.Handler;
import bf0.InterfaceC6448a;
import com.datadog.android.rum.internal.anr.ANRException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import gg0.C29931i;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qg0.C62323d;
import zg0.C87222a;
import zg0.EnumC87226e;

/* compiled from: ANRDetectorRunnable.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000  2\u00020\u0001:\u0002\u0013\u000eB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ!\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lch0/a;", "Ljava/lang/Runnable;", "Ldf0/e;", "sdkCore", "Landroid/os/Handler;", "handler", "", "anrThresholdMs", "anrTestDelayMs", "<init>", "(Ldf0/e;Landroid/os/Handler;JJ)V", "", "run", "()V", "b", "", "Ljava/lang/Thread;", "", "Ljava/lang/StackTraceElement;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "d", "Ldf0/e;", "e", "Landroid/os/Handler;", PhoneLaunchActivity.TAG, "J", "g", "", "h", "Z", "shouldStop", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ch0.a */
/* loaded from: classes17.dex */
public final class RunnableC8194a implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: f, reason: from kotlin metadata */
    public final long anrThresholdMs;

    /* renamed from: g, reason: from kotlin metadata */
    public final long anrTestDelayMs;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean shouldStop;

    /* compiled from: ANRDetectorRunnable.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lch0/a$a;", "Ljava/lang/Object;", "Ljava/lang/Runnable;", "<init>", "()V", "", "run", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "d", "Z", "called", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ch0.a$a */
    public static final class a implements Runnable {

        /* renamed from: d, reason: from kotlin metadata */
        public boolean called;

        /* renamed from: a, reason: from getter */
        public final boolean getCalled() {
            return this.called;
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            this.called = true;
            notifyAll();
        }
    }

    /* compiled from: ANRDetectorRunnable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ch0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f42025d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to get all stack traces.";
        }
    }

    public RunnableC8194a(@NotNull InterfaceC21725e sdkCore, @NotNull Handler handler, long j14, long j15) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.sdkCore = sdkCore;
        this.handler = handler;
        this.anrThresholdMs = j14;
        this.anrTestDelayMs = j15;
    }

    /* renamed from: a */
    public final Map<Thread, StackTraceElement[]> m33548a() {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            Intrinsics.checkNotNullExpressionValue(allStackTraces, "{\n            Thread.getAllStackTraces()\n        }");
            return allStackTraces;
        } catch (Throwable th4) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, c.f42025d, th4, false, null, 48, null);
            return C41077t.m123590j();
        }
    }

    /* renamed from: b */
    public final void m33549b() {
        this.shouldStop = true;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        while (!Thread.interrupted() && !this.shouldStop) {
            try {
                a aVar = new a();
                synchronized (aVar) {
                    try {
                        if (!this.handler.post(aVar)) {
                            return;
                        }
                        aVar.wait(this.anrThresholdMs);
                        if (!aVar.getCalled()) {
                            Thread thread = this.handler.getLooper().getThread();
                            Intrinsics.checkNotNullExpressionValue(thread, "handler.looper.thread");
                            ANRException aNRException = new ANRException(thread);
                            String name = thread.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "anrThread.name");
                            Thread.State state = thread.getState();
                            Intrinsics.checkNotNullExpressionValue(state, "anrThread.state");
                            List listM123533t = C41063f.m123533t(new ThreadDump(name, C29931i.m89304a(state), C62323d.m194186a(aNRException), false));
                            Map<Thread, StackTraceElement[]> mapM33548a = m33548a();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Thread, StackTraceElement[]> entry : mapM33548a.entrySet()) {
                                if (!Intrinsics.m123810e(entry.getKey(), thread)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                if (!(((StackTraceElement[]) entry2.getValue()).length == 0)) {
                                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                            Iterator it = linkedHashMap2.entrySet().iterator();
                            while (it.hasNext()) {
                                Thread thread2 = (Thread) ((Map.Entry) it.next()).getKey();
                                String name2 = thread2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "thread.name");
                                Thread.State state2 = thread2.getState();
                                Intrinsics.checkNotNullExpressionValue(state2, "thread.state");
                                String strM89304a = C29931i.m89304a(state2);
                                StackTraceElement[] stackTrace = thread2.getStackTrace();
                                Intrinsics.checkNotNullExpressionValue(stackTrace, "thread.stackTrace");
                                arrayList.add(new ThreadDump(name2, strM89304a, C29931i.m89305b(stackTrace), false));
                            }
                            C87222a.m274015a(this.sdkCore).mo171562b("Application Not Responding", EnumC87226e.SOURCE, aNRException, C41076s.m123584f(TuplesKt.m122991a("_dd.error.threads", CollectionsKt.m123319V0(listM123533t, arrayList))));
                            aVar.wait();
                        }
                        Unit unit = Unit.f159932a;
                    } finally {
                    }
                }
                long j14 = this.anrTestDelayMs;
                if (j14 > 0) {
                    Thread.sleep(j14);
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public /* synthetic */ RunnableC8194a(InterfaceC21725e interfaceC21725e, Handler handler, long j14, long j15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC21725e, handler, (i14 & 4) != 0 ? 5000L : j14, (i14 & 8) != 0 ? 500L : j15);
    }
}
