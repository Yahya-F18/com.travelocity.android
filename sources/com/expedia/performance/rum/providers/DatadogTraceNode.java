package com.expedia.performance.rum.providers;

import fs3.InterfaceC27987b;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;

/* compiled from: DatadogTraceNode.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00000#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, m122960d2 = {"Lcom/expedia/performance/rum/providers/DatadogTraceNode;", "", "Lfs3/b;", "span", "<init>", "(Lfs3/b;)V", "", "childId", "child", "addChild", "(Ljava/lang/String;Lcom/expedia/performance/rum/providers/DatadogTraceNode;)Lcom/expedia/performance/rum/providers/DatadogTraceNode;", "removeChild", "(Ljava/lang/String;)Lcom/expedia/performance/rum/providers/DatadogTraceNode;", "", "currentDepth", "Lkotlin/Function1;", "", "action", "navigateTree", "(ILkotlin/jvm/functions/Function1;)V", "Lxv3/b2;", "job", "updateTimeoutJob", "(Lxv3/b2;)V", "Lfs3/b;", "getSpan", "()Lfs3/b;", "value", "timeoutJob", "Lxv3/b2;", "getTimeoutJob$PerformanceTracker_release", "()Lxv3/b2;", "", "_children", "Ljava/util/Map;", "", "getChildren", "()Ljava/util/Map;", "children", "Companion", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DatadogTraceNode {
    public static final int MAX_DEPTH = 5;

    @NotNull
    private final Map<String, DatadogTraceNode> _children;

    @NotNull
    private final InterfaceC27987b span;
    private InterfaceC84046b2 timeoutJob;

    public DatadogTraceNode(@NotNull InterfaceC27987b span) {
        Intrinsics.checkNotNullParameter(span, "span");
        this.span = span;
        Map<String, DatadogTraceNode> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this._children = mapSynchronizedMap;
    }

    public static /* synthetic */ void navigateTree$default(DatadogTraceNode datadogTraceNode, int i14, Function1 function1, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 0;
        }
        datadogTraceNode.navigateTree(i14, function1);
    }

    public static /* synthetic */ void updateTimeoutJob$default(DatadogTraceNode datadogTraceNode, InterfaceC84046b2 interfaceC84046b2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC84046b2 = null;
        }
        datadogTraceNode.updateTimeoutJob(interfaceC84046b2);
    }

    @NotNull
    public final DatadogTraceNode addChild(@NotNull String childId, @NotNull DatadogTraceNode child) {
        Intrinsics.checkNotNullParameter(childId, "childId");
        Intrinsics.checkNotNullParameter(child, "child");
        this._children.put(childId, child);
        return child;
    }

    @NotNull
    public final Map<String, DatadogTraceNode> getChildren() {
        Map<String, DatadogTraceNode> mapUnmodifiableMap = Collections.unmodifiableMap(this._children);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    @NotNull
    public final InterfaceC27987b getSpan() {
        return this.span;
    }

    /* renamed from: getTimeoutJob$PerformanceTracker_release, reason: from getter */
    public final InterfaceC84046b2 getTimeoutJob() {
        return this.timeoutJob;
    }

    public final void navigateTree(int currentDepth, @NotNull Function1<? super DatadogTraceNode, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(this);
        if (currentDepth < 5) {
            Iterator<T> it = getChildren().values().iterator();
            while (it.hasNext()) {
                ((DatadogTraceNode) it.next()).navigateTree(currentDepth + 1, action);
            }
        }
    }

    public final DatadogTraceNode removeChild(@NotNull String childId) {
        Intrinsics.checkNotNullParameter(childId, "childId");
        return this._children.remove(childId);
    }

    public final void updateTimeoutJob(InterfaceC84046b2 job) {
        InterfaceC84046b2 interfaceC84046b2 = this.timeoutJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.timeoutJob = job;
    }
}
