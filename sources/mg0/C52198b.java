package mg0;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.AppMeasurement;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import dg0.C21745h;
import gg0.C29931i;
import gg0.C29932j;
import hf0.InterfaceC32015a;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kf0.AbstractC40363a;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qg0.C62323d;

/* compiled from: DatadogExceptionHandler.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\"\u0010#\u001a\u0010\u0012\f\u0012\n !*\u0004\u0018\u00010\u00040\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m122960d2 = {"Lmg0/b;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "Ldf0/e;", "sdkCore", "Landroid/content/Context;", "appContext", "<init>", "(Ldf0/e;Landroid/content/Context;)V", "Ljava/lang/Thread;", "t", "", "e", "", "uncaughtException", "(Ljava/lang/Thread;Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "throwable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;)Ljava/lang/String;", "crashedThread", "", "Lkf0/b;", "b", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Ljava/util/List;", "", "", "Ljava/lang/StackTraceElement;", "d", "()Ljava/util/Map;", "Ldf0/e;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "contextRef", PhoneLaunchActivity.TAG, "Ljava/lang/Thread$UncaughtExceptionHandler;", "previousHandler", "g", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mg0.b */
/* loaded from: classes17.dex */
public final class C52198b implements Thread.UncaughtExceptionHandler {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Context> contextRef;

    /* renamed from: f, reason: from kotlin metadata */
    public Thread.UncaughtExceptionHandler previousHandler;

    /* compiled from: DatadogExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mg0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f208934d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to get all threads dump";
        }
    }

    /* compiled from: DatadogExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mg0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f208935d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Logs feature is not registered, won't report crash as log.";
        }
    }

    /* compiled from: DatadogExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mg0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f208936d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature is not registered, won't report crash as RUM event.";
        }
    }

    /* compiled from: DatadogExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: mg0.b$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f208937d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Datadog SDK is in an unexpected state due to an ongoing crash. Some events could be lost.";
        }
    }

    public C52198b(@NotNull InterfaceC21725e sdkCore, @NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.sdkCore = sdkCore;
        this.contextRef = new WeakReference<>(appContext);
    }

    /* renamed from: a */
    public final String m164230a(Throwable throwable) {
        String message = throwable.getMessage();
        if (message != null && !StringsKt.m130339n0(message)) {
            return message;
        }
        String canonicalName = throwable.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = throwable.getClass().getSimpleName();
        }
        return "Application crash detected: " + canonicalName;
    }

    /* renamed from: b */
    public final List<ThreadDump> m164231b(Thread crashedThread, Throwable e14) {
        String name = crashedThread.getName();
        Thread.State state = crashedThread.getState();
        Intrinsics.checkNotNullExpressionValue(state, "crashedThread.state");
        String strM89304a = C29931i.m89304a(state);
        String strM194186a = C62323d.m194186a(e14);
        Intrinsics.checkNotNullExpressionValue(name, "name");
        List listM123533t = C41063f.m123533t(new ThreadDump(name, strM89304a, strM194186a, true));
        Map<Thread, StackTraceElement[]> mapM164233d = m164233d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Thread, StackTraceElement[]> entry : mapM164233d.entrySet()) {
            if (!Intrinsics.m123810e(entry.getKey(), crashedThread)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            if (!(((StackTraceElement[]) entry2.getValue()).length == 0)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            Thread thread = (Thread) entry3.getKey();
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry3.getValue();
            String name2 = thread.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "thread.name");
            Thread.State state2 = thread.getState();
            Intrinsics.checkNotNullExpressionValue(state2, "thread.state");
            arrayList.add(new ThreadDump(name2, C29931i.m89304a(state2), C29931i.m89305b(stackTraceElementArr), false));
        }
        return CollectionsKt.m123319V0(listM123533t, arrayList);
    }

    /* renamed from: c */
    public final void m164232c() {
        this.previousHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: d */
    public final Map<Thread, StackTraceElement[]> m164233d() {
        try {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            Intrinsics.checkNotNullExpressionValue(allStackTraces, "{\n            Thread.getAllStackTraces()\n        }");
            return allStackTraces;
        } catch (Throwable th4) {
            InterfaceC6448a.b.m28025a(this.sdkCore.mo63813g(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, b.f208934d, th4, false, null, 48, null);
            return C41077t.m123590j();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread t14, @NotNull Throwable e14) throws Throwable {
        Intrinsics.checkNotNullParameter(t14, "t");
        Intrinsics.checkNotNullParameter(e14, "e");
        List<ThreadDump> listM164231b = m164231b(t14, e14);
        InterfaceC21724d feature = this.sdkCore.getFeature("logs");
        if (feature != null) {
            String name = t14.getName();
            Intrinsics.checkNotNullExpressionValue(name, "t.name");
            feature.mo63805a(new AbstractC40363a.Logs(name, e14, System.currentTimeMillis(), m164230a(e14), AppMeasurement.CRASH_ORIGIN, listM164231b));
        } else {
            InterfaceC6448a.b.m28025a(this.sdkCore.mo63813g(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, c.f208935d, null, false, null, 56, null);
        }
        InterfaceC21724d feature2 = this.sdkCore.getFeature("rum");
        if (feature2 != null) {
            feature2.mo63805a(new AbstractC40363a.Rum(e14, m164230a(e14), listM164231b));
        } else {
            InterfaceC6448a.b.m28025a(this.sdkCore.mo63813g(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, d.f208936d, null, false, null, 56, null);
        }
        InterfaceC21725e interfaceC21725e = this.sdkCore;
        if (interfaceC21725e instanceof InterfaceC32015a) {
            ExecutorService executorServiceMo94799y = ((InterfaceC32015a) interfaceC21725e).mo94799y();
            ThreadPoolExecutor threadPoolExecutor = executorServiceMo94799y instanceof ThreadPoolExecutor ? (ThreadPoolExecutor) executorServiceMo94799y : null;
            if (!(threadPoolExecutor != null ? C21745h.m63852b(threadPoolExecutor, 100L, this.sdkCore.mo63813g()) : true)) {
                InterfaceC6448a.b.m28025a(this.sdkCore.mo63813g(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, e.f208937d, null, false, null, 56, null);
            }
        }
        Context context = this.contextRef.get();
        if (context != null && AbstractC4905h0.m23407n()) {
            C29932j.m89308b(context, this.sdkCore.getName(), this.sdkCore.mo63813g());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.previousHandler;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t14, e14);
        }
    }
}
