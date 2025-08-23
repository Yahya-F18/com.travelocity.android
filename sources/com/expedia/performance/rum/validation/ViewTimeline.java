package com.expedia.performance.rum.validation;

import com.expedia.performance.rum.validation.ViewTimeline;
import cu3.C20691b;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;
import xv3.InterfaceC84046b2;

/* compiled from: ViewTimeline.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J6\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0013R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010(R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/performance/rum/validation/ViewTimeline;", "", "", "Ltj0/x;", "timeline", "Lcom/expedia/performance/rum/validation/RumPerformanceStateMachine;", "stateMachine", "Lxv3/b2;", "job", "<init>", "(Ljava/util/List;Lcom/expedia/performance/rum/validation/RumPerformanceStateMachine;Lxv3/b2;)V", "component1", "()Ljava/util/List;", "event", "", "handleEvent", "(Ltj0/x;)V", "getEvents", "component2", "()Lcom/expedia/performance/rum/validation/RumPerformanceStateMachine;", "component3", "()Lxv3/b2;", "copy", "(Ljava/util/List;Lcom/expedia/performance/rum/validation/RumPerformanceStateMachine;Lxv3/b2;)Lcom/expedia/performance/rum/validation/ViewTimeline;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "Lcom/expedia/performance/rum/validation/RumPerformanceStateMachine;", "getStateMachine", "Lxv3/b2;", "getJob", "setJob", "(Lxv3/b2;)V", "Ljava/util/concurrent/ConcurrentSkipListSet;", "orderedTimeline", "Ljava/util/concurrent/ConcurrentSkipListSet;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ViewTimeline {
    private InterfaceC84046b2 job;

    @NotNull
    private ConcurrentSkipListSet<InterfaceC72669x> orderedTimeline;

    @NotNull
    private final RumPerformanceStateMachine stateMachine;

    @NotNull
    private final List<InterfaceC72669x> timeline;

    public ViewTimeline() {
        this(null, null, null, 7, null);
    }

    private final List<InterfaceC72669x> component1() {
        return this.timeline;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ViewTimeline copy$default(ViewTimeline viewTimeline, List list, RumPerformanceStateMachine rumPerformanceStateMachine, InterfaceC84046b2 interfaceC84046b2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = viewTimeline.timeline;
        }
        if ((i14 & 2) != 0) {
            rumPerformanceStateMachine = viewTimeline.stateMachine;
        }
        if ((i14 & 4) != 0) {
            interfaceC84046b2 = viewTimeline.job;
        }
        return viewTimeline.copy(list, rumPerformanceStateMachine, interfaceC84046b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int orderedTimeline$lambda$2(InterfaceC72669x interfaceC72669x, InterfaceC72669x interfaceC72669x2) {
        return C20691b.m60632e(interfaceC72669x, interfaceC72669x2, new Function1() { // from class: t83.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewTimeline.orderedTimeline$lambda$2$lambda$0((InterfaceC72669x) obj);
            }
        }, new Function1() { // from class: t83.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewTimeline.orderedTimeline$lambda$2$lambda$1((InterfaceC72669x) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable orderedTimeline$lambda$2$lambda$0(InterfaceC72669x interfaceC72669x) {
        return Long.valueOf(interfaceC72669x.getTimestamp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable orderedTimeline$lambda$2$lambda$1(InterfaceC72669x interfaceC72669x) {
        return Integer.valueOf(interfaceC72669x.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int orderedTimeline$lambda$3(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final RumPerformanceStateMachine getStateMachine() {
        return this.stateMachine;
    }

    /* renamed from: component3, reason: from getter */
    public final InterfaceC84046b2 getJob() {
        return this.job;
    }

    @NotNull
    public final ViewTimeline copy(@NotNull List<? extends InterfaceC72669x> timeline, @NotNull RumPerformanceStateMachine stateMachine, InterfaceC84046b2 job) {
        Intrinsics.checkNotNullParameter(timeline, "timeline");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        return new ViewTimeline(timeline, stateMachine, job);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewTimeline)) {
            return false;
        }
        ViewTimeline viewTimeline = (ViewTimeline) other;
        return Intrinsics.m123810e(this.timeline, viewTimeline.timeline) && Intrinsics.m123810e(this.stateMachine, viewTimeline.stateMachine) && Intrinsics.m123810e(this.job, viewTimeline.job);
    }

    @NotNull
    public final List<InterfaceC72669x> getEvents() {
        return CollectionsKt.m123352q1(this.orderedTimeline);
    }

    public final InterfaceC84046b2 getJob() {
        return this.job;
    }

    @NotNull
    public final RumPerformanceStateMachine getStateMachine() {
        return this.stateMachine;
    }

    public final void handleEvent(@NotNull InterfaceC72669x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.orderedTimeline.add(event);
        this.stateMachine.handleEvent(event);
    }

    public int hashCode() {
        int iHashCode = ((this.timeline.hashCode() * 31) + this.stateMachine.hashCode()) * 31;
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        return iHashCode + (interfaceC84046b2 == null ? 0 : interfaceC84046b2.hashCode());
    }

    public final void setJob(InterfaceC84046b2 interfaceC84046b2) {
        this.job = interfaceC84046b2;
    }

    @NotNull
    public String toString() {
        return "ViewTimeline(timeline=" + this.timeline + ", stateMachine=" + this.stateMachine + ", job=" + this.job + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewTimeline(@NotNull List<? extends InterfaceC72669x> timeline, @NotNull RumPerformanceStateMachine stateMachine, InterfaceC84046b2 interfaceC84046b2) {
        Intrinsics.checkNotNullParameter(timeline, "timeline");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.timeline = timeline;
        this.stateMachine = stateMachine;
        this.job = interfaceC84046b2;
        final Function2 function2 = new Function2() { // from class: t83.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ViewTimeline.orderedTimeline$lambda$2((InterfaceC72669x) obj, (InterfaceC72669x) obj2));
            }
        };
        ConcurrentSkipListSet<InterfaceC72669x> concurrentSkipListSet = new ConcurrentSkipListSet<>((Comparator<? super InterfaceC72669x>) new Comparator() { // from class: t83.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ViewTimeline.orderedTimeline$lambda$3(function2, obj, obj2);
            }
        });
        concurrentSkipListSet.addAll(timeline);
        this.orderedTimeline = concurrentSkipListSet;
    }

    public /* synthetic */ ViewTimeline(List list, RumPerformanceStateMachine rumPerformanceStateMachine, InterfaceC84046b2 interfaceC84046b2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? new RumPerformanceStateMachine() : rumPerformanceStateMachine, (i14 & 4) != 0 ? null : interfaceC84046b2);
    }
}
