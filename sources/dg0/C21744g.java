package dg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreadExt.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "durationMs", "Lbf0/a;", "internalLogger", "", "b", "(JLbf0/a;)Z", "Ljava/lang/Runnable;", "task", "", "t", "logger", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Runnable;Ljava/lang/Throwable;Lbf0/a;)V", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dg0.g */
/* loaded from: classes17.dex */
public final class C21744g {

    /* compiled from: ThreadExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.g$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final a f75247d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Thread was unable to set its own interrupted state";
        }
    }

    /* compiled from: ThreadExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.g$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f75248d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Uncaught exception during the task execution";
        }
    }

    /* compiled from: ThreadExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.g$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f75249d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Thread was unable to set its own interrupted state";
        }
    }

    /* compiled from: ThreadExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.g$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f75250d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Thread tried to sleep for a negative amount of time";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63849a(java.lang.Runnable r11, java.lang.Throwable r12, @org.jetbrains.annotations.NotNull bf0.InterfaceC6448a r13) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            java.lang.String r1 = "logger"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            if (r12 != 0) goto L3f
            boolean r1 = r11 instanceof java.util.concurrent.Future
            if (r1 == 0) goto L3f
            r1 = r11
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1
            boolean r1 = r1.isDone()
            if (r1 == 0) goto L3f
            r0 = r11
            java.util.concurrent.Future r0 = (java.util.concurrent.Future) r0     // Catch: java.util.concurrent.ExecutionException -> L1b java.util.concurrent.CancellationException -> L1d java.lang.InterruptedException -> L1f
            r0.get()     // Catch: java.util.concurrent.ExecutionException -> L1b java.util.concurrent.CancellationException -> L1d java.lang.InterruptedException -> L1f
            goto L3f
        L1b:
            r0 = move-exception
            goto L39
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.SecurityException -> L27
            r0.interrupt()     // Catch: java.lang.SecurityException -> L27
            goto L3f
        L27:
            r0 = move-exception
            r6 = r0
            bf0.a$c r3 = bf0.InterfaceC6448a.c.ERROR
            bf0.a$d r4 = bf0.InterfaceC6448a.d.MAINTAINER
            dg0.g$a r5 = dg0.C21744g.a.f75247d
            r9 = 48
            r10 = 0
            r7 = 0
            r8 = 0
            r2 = r13
            bf0.InterfaceC6448a.b.m28025a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L3f
        L39:
            java.lang.Throwable r0 = r0.getCause()
        L3d:
            r6 = r0
            goto L40
        L3f:
            r6 = r12
        L40:
            if (r6 == 0) goto L5b
            bf0.a$c r3 = bf0.InterfaceC6448a.c.ERROR
            bf0.a$d r0 = bf0.InterfaceC6448a.d.USER
            bf0.a$d r1 = bf0.InterfaceC6448a.d.TELEMETRY
            bf0.a$d[] r0 = new bf0.InterfaceC6448a.d[]{r0, r1}
            java.util.List r4 = kotlin.collections.C41063f.m123530q(r0)
            dg0.g$b r5 = dg0.C21744g.b.f75248d
            r9 = 48
            r10 = 0
            r7 = 0
            r8 = 0
            r2 = r13
            bf0.InterfaceC6448a.b.m28026b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dg0.C21744g.m63849a(java.lang.Runnable, java.lang.Throwable, bf0.a):void");
    }

    /* renamed from: b */
    public static final boolean m63850b(long j14, @NotNull InterfaceC6448a internalLogger) throws InterruptedException {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            try {
                Thread.sleep(j14);
                return false;
            } catch (SecurityException e14) {
                InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, c.f75249d, e14, false, null, 48, null);
                return true;
            }
        } catch (IllegalArgumentException e15) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, d.f75250d, e15, false, null, 48, null);
            return false;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return true;
        }
    }
}
