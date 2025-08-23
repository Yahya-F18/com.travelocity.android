package dg0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import if0.BackPressureStrategy;
import if0.EnumC34186a;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackPressuredBlockingQueue.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u000e\u0010\u0014J+\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ldg0/b;", "", "E", "Ljava/util/concurrent/LinkedBlockingQueue;", "Lbf0/a;", "logger", "", "executorContext", "Lif0/b;", "backPressureStrategy", "<init>", "(Lbf0/a;Ljava/lang/String;Lif0/b;)V", "e", "", "offer", "(Ljava/lang/Object;)Z", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)Z", "Lkotlin/Function1;", "operation", "j", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "", "n", "()V", "item", "m", "(Ljava/lang/Object;)V", "d", "Lbf0/a;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lif0/b;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dg0.b */
/* loaded from: classes17.dex */
public final class C21739b<E> extends LinkedBlockingQueue<E> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a logger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String executorContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final BackPressureStrategy backPressureStrategy;

    /* compiled from: BackPressuredBlockingQueue.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f75235a;

        static {
            int[] iArr = new int[EnumC34186a.values().length];
            try {
                iArr[EnumC34186a.DROP_OLDEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC34186a.IGNORE_NEWEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f75235a = iArr;
        }
    }

    /* compiled from: BackPressuredBlockingQueue.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"<anonymous>", "", "E", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.b$b */
    public static final class b extends Lambda implements Function1<E, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ C21739b<E> f75236d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C21739b<E> c21739b) {
            super(1);
            this.f75236d = c21739b;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return invoke((b) obj);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull E it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(C21739b.super.offer(it));
        }
    }

    /* compiled from: BackPressuredBlockingQueue.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "E", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ E f75237d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(E e14) {
            super(0);
            this.f75237d = e14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Dropped item in BackPressuredBlockingQueue queue: " + this.f75237d;
        }
    }

    /* compiled from: BackPressuredBlockingQueue.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "E", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ C21739b<E> f75238d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C21739b<E> c21739b) {
            super(0);
            this.f75238d = c21739b;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "BackPressuredBlockingQueue reached capacity:" + this.f75238d.backPressureStrategy.getCapacity();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21739b(@NotNull InterfaceC6448a logger, @NotNull String executorContext, @NotNull BackPressureStrategy backPressureStrategy) {
        super(backPressureStrategy.getCapacity());
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        Intrinsics.checkNotNullParameter(backPressureStrategy, "backPressureStrategy");
        this.logger = logger;
        this.executorContext = executorContext;
        this.backPressureStrategy = backPressureStrategy;
    }

    /* renamed from: j */
    public final boolean m63842j(E e14, Function1<? super E, Boolean> operation) throws InterruptedException {
        int iRemainingCapacity = remainingCapacity();
        if (iRemainingCapacity != 0) {
            if (iRemainingCapacity == 1) {
                m63845n();
            }
            return operation.invoke(e14).booleanValue();
        }
        int i14 = a.f75235a[this.backPressureStrategy.getBackpressureMitigation().ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m63844m(e14);
            return true;
        }
        E first = take();
        Intrinsics.checkNotNullExpressionValue(first, "first");
        m63844m(first);
        return operation.invoke(e14).booleanValue();
    }

    /* renamed from: l */
    public /* bridge */ int m63843l() {
        return super.size();
    }

    /* renamed from: m */
    public final void m63844m(E item) {
        this.backPressureStrategy.m101858c().invoke(item);
        this.logger.mo28019a(InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new c(item), null, false, C41077t.m123594n(TuplesKt.m122991a("backpressure.capacity", Integer.valueOf(this.backPressureStrategy.getCapacity())), TuplesKt.m122991a("executor.context", this.executorContext)));
    }

    /* renamed from: n */
    public final void m63845n() {
        this.backPressureStrategy.m101859d().invoke();
        this.logger.mo28023e(InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new d(this), null, false, C41077t.m123594n(TuplesKt.m122991a("backpressure.capacity", Integer.valueOf(this.backPressureStrategy.getCapacity())), TuplesKt.m122991a("executor.context", this.executorContext)));
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(@NotNull E e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        return m63842j(e14, new b(this));
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return m63843l();
    }

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.concurrent.BlockingQueue
    public boolean offer(@NotNull E e14, long timeout, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(e14, "e");
        if (!super.offer(e14, timeout, unit)) {
            return offer(e14);
        }
        if (remainingCapacity() != 0) {
            return true;
        }
        m63845n();
        return true;
    }
}
