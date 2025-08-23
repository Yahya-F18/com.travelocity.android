package androidx.metrics.performance;

import android.view.View;
import android.view.ViewParent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p281h7.C31467h;

/* compiled from: PerformanceMetricsState.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0003\u0015\u0011\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0003J;\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017¨\u0006 "}, m122960d2 = {"Landroidx/metrics/performance/h;", "", "<init>", "()V", "Landroidx/metrics/performance/h$c;", "stateData", "", "d", "(Landroidx/metrics/performance/h$c;)V", "", "startTime", "endTime", "", "Lh7/h;", "frameStates", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JJLjava/util/List;)V", "b", "frameStartTime", "frameEndTime", "activeStates", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJLjava/util/List;Ljava/util/List;)V", "Ljava/util/List;", "states", "singleFrameStates", "statesHolder", "", "statesToBeCleared", "e", "stateDataPool", PhoneLaunchActivity.TAG, "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.metrics.performance.h */
/* loaded from: classes12.dex */
public final class C4600h {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<c> states;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<c> singleFrameStates;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<c> statesHolder;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> statesToBeCleared;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<c> stateDataPool;

    /* compiled from: PerformanceMetricsState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/metrics/performance/h$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/metrics/performance/h$b;", "b", "(Landroid/view/View;)Landroidx/metrics/performance/h$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;)Landroid/view/View;", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final b m22012a(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            b bVarM22013b = m22013b(view);
            if (bVarM22013b.getState() == null) {
                bVarM22013b.m22016b(new C4600h(null));
            }
            return bVarM22013b;
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final b m22013b(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            View viewM22014c = m22014c(view);
            Object tag = viewM22014c.getTag(C4592R.id.metricsStateHolder);
            if (tag == null) {
                tag = new b();
                viewM22014c.setTag(C4592R.id.metricsStateHolder, tag);
            }
            return (b) tag;
        }

        @NotNull
        /* renamed from: c */
        public final View m22014c(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                view = parent;
                parent = view.getParent();
            }
            return view;
        }

        public Companion() {
        }
    }

    /* compiled from: PerformanceMetricsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Landroidx/metrics/performance/h$b;", "", "<init>", "()V", "Landroidx/metrics/performance/h;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/metrics/performance/h;", "()Landroidx/metrics/performance/h;", "b", "(Landroidx/metrics/performance/h;)V", "state", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.h$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public C4600h state;

        /* renamed from: a, reason: from getter */
        public final C4600h getState() {
            return this.state;
        }

        /* renamed from: b */
        public final void m22016b(C4600h c4600h) {
            this.state = c4600h;
        }
    }

    /* compiled from: PerformanceMetricsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/metrics/performance/h$c;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "b", "()J", "setTimeAdded", "(J)V", "timeAdded", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "timeRemoved", "Lh7/h;", "state", "Lh7/h;", "()Lh7/h;", "setState", "(Lh7/h;)V", "metrics-performance_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.metrics.performance.h$c */
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        public long timeAdded;

        /* renamed from: b, reason: from kotlin metadata */
        public long timeRemoved;

        @NotNull
        /* renamed from: a */
        public final C31467h m22017a() {
            return null;
        }

        /* renamed from: b, reason: from getter */
        public final long getTimeAdded() {
            return this.timeAdded;
        }

        /* renamed from: c, reason: from getter */
        public final long getTimeRemoved() {
            return this.timeRemoved;
        }

        /* renamed from: d */
        public final void m22020d(long j14) {
            this.timeRemoved = j14;
        }
    }

    public /* synthetic */ C4600h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public final void m22008a(long frameStartTime, long frameEndTime, List<C31467h> frameStates, List<c> activeStates) {
        int size = activeStates.size() - 1;
        if (size >= 0) {
            while (true) {
                int i14 = size - 1;
                c cVar = activeStates.get(size);
                if (cVar.getTimeRemoved() > 0 && cVar.getTimeRemoved() < frameStartTime) {
                    m22011d(activeStates.remove(size));
                } else if (cVar.getTimeAdded() < frameEndTime) {
                    this.statesHolder.add(cVar);
                    if (Intrinsics.m123810e(activeStates, this.singleFrameStates) && cVar.getTimeRemoved() == -1) {
                        cVar.m22020d(System.nanoTime());
                    }
                }
                if (i14 < 0) {
                    break;
                } else {
                    size = i14;
                }
            }
        }
        if (this.statesHolder.size() > 0) {
            int size2 = this.statesHolder.size();
            for (int i15 = 0; i15 < size2; i15++) {
                if (!this.statesToBeCleared.contains(Integer.valueOf(i15))) {
                    c cVar2 = this.statesHolder.get(i15);
                    int i16 = i15 + 1;
                    if (i16 < this.statesHolder.size()) {
                        this.statesHolder.get(i16);
                        cVar2.m22017a();
                        throw null;
                    }
                }
            }
            for (int size3 = this.statesToBeCleared.size() - 1; -1 < size3; size3--) {
                this.statesHolder.remove(this.statesToBeCleared.get(size3).intValue());
            }
            int size4 = this.statesHolder.size();
            for (int i17 = 0; i17 < size4; i17++) {
                this.statesHolder.get(i17).m22017a();
                frameStates.add(null);
            }
            this.statesHolder.clear();
            this.statesToBeCleared.clear();
        }
    }

    /* renamed from: b */
    public final void m22009b() {
        synchronized (this.singleFrameStates) {
            try {
                for (int size = this.singleFrameStates.size() - 1; -1 < size; size--) {
                    if (this.singleFrameStates.get(size).getTimeRemoved() != -1) {
                        m22011d(this.singleFrameStates.remove(size));
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public final void m22010c(long startTime, long endTime, @NotNull List<C31467h> frameStates) {
        Intrinsics.checkNotNullParameter(frameStates, "frameStates");
        synchronized (this.singleFrameStates) {
            frameStates.clear();
            m22008a(startTime, endTime, frameStates, this.states);
            m22008a(startTime, endTime, frameStates, this.singleFrameStates);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: d */
    public final void m22011d(@NotNull c stateData) {
        Intrinsics.checkNotNullParameter(stateData, "stateData");
        synchronized (this.stateDataPool) {
            try {
                this.stateDataPool.add(stateData);
            } catch (OutOfMemoryError unused) {
                this.stateDataPool.clear();
                this.stateDataPool.add(stateData);
            }
        }
    }

    public C4600h() {
        this.states = new ArrayList();
        this.singleFrameStates = new ArrayList();
        this.statesHolder = new ArrayList();
        this.statesToBeCleared = new ArrayList();
        this.stateDataPool = new ArrayList();
    }
}
