package com.expedia.performance.rum.providers;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import fs3.InterfaceC27987b;
import fs3.InterfaceC27989d;
import hs3.InterfaceC32968a;
import hs3.InterfaceC32971d;
import io.opentracing.util.GlobalTracer;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zi0.C87432b;

/* compiled from: DatadogRumTraceProvider.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 JI\u0010#\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0!2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b#\u0010$J?\u0010%\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b%\u0010&J)\u0010'\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b)\u0010*J=\u0010+\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0!¢\u0006\u0004\b+\u0010,J#\u0010.\u001a\u00020\b2\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010-0!¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0!2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R&\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0006038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/performance/rum/providers/DefaultDatadogRumTraceProvider;", "Lcom/expedia/performance/rum/providers/DatadogRumTraceProvider;", "Lxv3/k0;", "coroutineDispatcher", "<init>", "(Lxv3/k0;)V", "Lcom/expedia/performance/rum/providers/DatadogTraceNode;", "childrenSpans", "", "closeChildrenSpan", "(Lcom/expedia/performance/rum/providers/DatadogTraceNode;)V", "Lfs3/b;", "span", "", "millisSinceEpoch", "", "errorMessage", "", "isError", "finishSpanAndMarkAsError", "(Lfs3/b;Ljava/lang/Long;Ljava/lang/String;Z)V", "viewId", "parentChildSpanName", "getTargetSpan", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/performance/rum/providers/DatadogTraceNode;", "childSpanName", "getChildSpanKey", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "parentSpanName", "startParentSpan", "(Ljava/lang/String;Ljava/lang/String;)V", "stopParentSpan", "(Ljava/lang/String;Z)V", "", C20314k.a.f69535g, "startChildSpan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Long;)V", "stopChildSpan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Z)V", "dropChildSpan", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "extendParentSpanTimeout", "(Ljava/lang/String;)V", "setChildSpanTags", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "setSpanTags", "(Ljava/util/Map;)V", "getParentContextHeaders", "(Ljava/lang/String;)Ljava/util/Map;", "Lxv3/k0;", "", "spans", "Ljava/util/Map;", "getSpans$PerformanceTracker_release", "()Ljava/util/Map;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class DefaultDatadogRumTraceProvider implements DatadogRumTraceProvider {

    @NotNull
    private final AbstractC84087k0 coroutineDispatcher;

    @NotNull
    private final Map<String, DatadogTraceNode> spans;

    /* compiled from: DatadogRumTraceProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.performance.rum.providers.DefaultDatadogRumTraceProvider$extendParentSpanTimeout$1", m123675f = "DatadogRumTraceProvider.kt", m123676l = {153}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.performance.rum.providers.DefaultDatadogRumTraceProvider$extendParentSpanTimeout$1 */
    public static final class C171711 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $viewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C171711(String str, Continuation<? super C171711> continuation) {
            super(2, continuation);
            this.$viewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultDatadogRumTraceProvider.this.new C171711(this.$viewId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Duration.Companion companion = Duration.INSTANCE;
                long jM130508s = DurationKt.m130508s(20, DurationUnit.f164534h);
                this.label = 1;
                if (C84143y0.m264761c(jM130508s, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            DefaultDatadogRumTraceProvider.stopParentSpan$default(DefaultDatadogRumTraceProvider.this, this.$viewId, false, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C171711) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public DefaultDatadogRumTraceProvider(@NotNull AbstractC84087k0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.coroutineDispatcher = coroutineDispatcher;
        Map<String, DatadogTraceNode> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.spans = mapSynchronizedMap;
    }

    private final void closeChildrenSpan(DatadogTraceNode childrenSpans) {
        Iterator<Map.Entry<String, DatadogTraceNode>> it = childrenSpans.getChildren().entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC27987b span = it.next().getValue().getSpan();
            C87432b c87432b = span instanceof C87432b ? (C87432b) span : null;
            boolean z14 = false;
            if (c87432b != null && !c87432b.m274646A()) {
                z14 = true;
            }
            finishSpanAndMarkAsError$default(this, span, null, "This span reached the timeout limit.\nPlease make sure the screen/component sends the right events.", z14, 2, null);
        }
    }

    public static /* synthetic */ void dropChildSpan$default(DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        defaultDatadogRumTraceProvider.dropChildSpan(str, str2, str3);
    }

    private final void finishSpanAndMarkAsError(InterfaceC27987b span, Long millisSinceEpoch, String errorMessage, boolean isError) {
        C87432b c87432bMo237189f;
        if (isError) {
            C87432b c87432b = span instanceof C87432b ? (C87432b) span : null;
            if (c87432b != null && (c87432bMo237189f = c87432b.mo237189f(true)) != null) {
                c87432bMo237189f.m274649D(new Throwable(errorMessage));
            }
            span.mo83371h();
            return;
        }
        if (millisSinceEpoch == null) {
            span.mo83371h();
        } else {
            Duration.Companion companion = Duration.INSTANCE;
            span.mo83372i(Duration.m130481y(DurationKt.m130509t(millisSinceEpoch.longValue(), DurationUnit.f164533g)));
        }
    }

    public static /* synthetic */ void finishSpanAndMarkAsError$default(DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider, InterfaceC27987b interfaceC27987b, Long l14, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            l14 = null;
        }
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        defaultDatadogRumTraceProvider.finishSpanAndMarkAsError(interfaceC27987b, l14, str, z14);
    }

    private final String getChildSpanKey(String viewId, String childSpanName) {
        return viewId + "_" + childSpanName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getParentContextHeaders$lambda$18$lambda$17$lambda$16(Map map, String str, String str2) {
        Intrinsics.m123812g(str);
        Intrinsics.m123812g(str2);
        map.put(str, str2);
    }

    private final DatadogTraceNode getTargetSpan(String viewId, String parentChildSpanName) {
        DatadogTraceNode datadogTraceNode = this.spans.get(parentChildSpanName);
        return datadogTraceNode == null ? this.spans.get(viewId) : datadogTraceNode;
    }

    public static /* synthetic */ void setChildSpanTags$default(DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider, String str, String str2, String str3, Map map, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        defaultDatadogRumTraceProvider.setChildSpanTags(str, str2, str3, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSpanTags$lambda$15$lambda$14(Map map, DatadogTraceNode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        for (Map.Entry entry : map.entrySet()) {
            it.getSpan().mo83369d((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return Unit.f159932a;
    }

    public static /* synthetic */ void startChildSpan$default(DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider, String str, String str2, String str3, Map map, Long l14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 16) != 0) {
            l14 = null;
        }
        defaultDatadogRumTraceProvider.startChildSpan(str, str2, str3, map, l14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatadogTraceNode startParentSpan$lambda$0(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC27987b interfaceC27987bStart = GlobalTracer.m105270a().mo28643k(str).start();
        Intrinsics.checkNotNullExpressionValue(interfaceC27987bStart, "start(...)");
        return new DatadogTraceNode(interfaceC27987bStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DatadogTraceNode startParentSpan$lambda$1(Function1 function1, Object obj) {
        return (DatadogTraceNode) function1.invoke(obj);
    }

    public static /* synthetic */ void stopChildSpan$default(DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider, String str, String str2, String str3, Long l14, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 8) != 0) {
            l14 = null;
        }
        if ((i14 & 16) != 0) {
            z14 = false;
        }
        defaultDatadogRumTraceProvider.stopChildSpan(str, str2, str3, l14, z14);
    }

    public static /* synthetic */ void stopParentSpan$default(DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        defaultDatadogRumTraceProvider.stopParentSpan(str, z14);
    }

    public final void dropChildSpan(@NotNull String viewId, String parentChildSpanName, @NotNull String childSpanName) {
        DatadogTraceNode datadogTraceNodeRemoveChild;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(childSpanName, "childSpanName");
        DatadogTraceNode targetSpan = getTargetSpan(viewId, parentChildSpanName);
        if (targetSpan == null || (datadogTraceNodeRemoveChild = targetSpan.removeChild(getChildSpanKey(viewId, childSpanName))) == null) {
            return;
        }
        InterfaceC27987b span = datadogTraceNodeRemoveChild.getSpan();
        C87432b c87432b = span instanceof C87432b ? (C87432b) span : null;
        if (c87432b != null) {
            c87432b.mo237188b();
        }
    }

    public final void extendParentSpanTimeout(@NotNull String viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        DatadogTraceNode datadogTraceNode = this.spans.get(viewId);
        if (datadogTraceNode != null) {
            datadogTraceNode.updateTimeoutJob(C84086k.m264625d(C84107p0.m264714a(this.coroutineDispatcher), null, null, new C171711(viewId, null), 3, null));
        }
    }

    @Override // com.expedia.performance.rum.providers.DatadogRumTraceProvider
    @NotNull
    public Map<String, String> getParentContextHeaders(@NotNull String viewId) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        DatadogTraceNode datadogTraceNode = this.spans.get(viewId);
        if (datadogTraceNode == null) {
            return C41077t.m123590j();
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        GlobalTracer.m105270a().mo83374O0(datadogTraceNode.getSpan().mo83370e(), InterfaceC32968a.a.f124291c, new InterfaceC32971d() { // from class: com.expedia.performance.rum.providers.a
            @Override // hs3.InterfaceC32971d
            public final void put(String str, String str2) {
                DefaultDatadogRumTraceProvider.getParentContextHeaders$lambda$18$lambda$17$lambda$16(linkedHashMap, str, str2);
            }
        });
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, DatadogTraceNode> getSpans$PerformanceTracker_release() {
        return this.spans;
    }

    public final void setChildSpanTags(@NotNull String viewId, String parentChildSpanName, @NotNull String childSpanName, @NotNull Map<String, String> tags) {
        Map<String, DatadogTraceNode> children;
        DatadogTraceNode datadogTraceNode;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(childSpanName, "childSpanName");
        Intrinsics.checkNotNullParameter(tags, "tags");
        DatadogTraceNode targetSpan = getTargetSpan(viewId, parentChildSpanName);
        if (targetSpan == null || (children = targetSpan.getChildren()) == null || (datadogTraceNode = children.get(getChildSpanKey(viewId, childSpanName))) == null) {
            return;
        }
        for (Map.Entry<String, String> entry : tags.entrySet()) {
            datadogTraceNode.getSpan().mo83369d(entry.getKey(), entry.getValue());
        }
    }

    public final void setSpanTags(@NotNull final Map<String, ? extends Object> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Iterator<Map.Entry<String, DatadogTraceNode>> it = this.spans.entrySet().iterator();
        while (it.hasNext()) {
            DatadogTraceNode.navigateTree$default(it.next().getValue(), 0, new Function1() { // from class: com.expedia.performance.rum.providers.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DefaultDatadogRumTraceProvider.setSpanTags$lambda$15$lambda$14(tags, (DatadogTraceNode) obj);
                }
            }, 1, null);
        }
    }

    public final void startChildSpan(@NotNull String viewId, String parentChildSpanName, @NotNull String childSpanName, @NotNull Map<String, String> tags, Long millisSinceEpoch) {
        DefaultDatadogRumTraceProvider defaultDatadogRumTraceProvider;
        DatadogTraceNode datadogTraceNode;
        long jM130481y;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(childSpanName, "childSpanName");
        Intrinsics.checkNotNullParameter(tags, "tags");
        DatadogTraceNode targetSpan = getTargetSpan(viewId, parentChildSpanName);
        if (targetSpan != null) {
            DatadogTraceNode datadogTraceNodeRemoveChild = targetSpan.removeChild(getChildSpanKey(viewId, childSpanName));
            if (datadogTraceNodeRemoveChild != null) {
                defaultDatadogRumTraceProvider = this;
                finishSpanAndMarkAsError$default(defaultDatadogRumTraceProvider, datadogTraceNodeRemoveChild.getSpan(), null, "Span prematurely closed: a new span with the same name was started.\nPlease make sure the screen/component sends the right events.", true, 2, null);
            } else {
                defaultDatadogRumTraceProvider = this;
            }
            if (parentChildSpanName == null || (datadogTraceNode = targetSpan.getChildren().get(defaultDatadogRumTraceProvider.getChildSpanKey(viewId, parentChildSpanName))) == null) {
                datadogTraceNode = targetSpan;
            }
            InterfaceC27989d.a aVarMo83376b = GlobalTracer.m105270a().mo28643k(childSpanName).mo83376b(datadogTraceNode.getSpan());
            if (millisSinceEpoch != null) {
                Duration.Companion companion = Duration.INSTANCE;
                jM130481y = Duration.m130481y(DurationKt.m130509t(millisSinceEpoch.longValue(), DurationUnit.f164533g));
            } else {
                Duration.Companion companion2 = Duration.INSTANCE;
                jM130481y = Duration.m130481y(DurationKt.m130509t(System.currentTimeMillis(), DurationUnit.f164533g));
            }
            InterfaceC27987b interfaceC27987bStart = aVarMo83376b.mo83377c(jM130481y).start();
            Intrinsics.m123812g(interfaceC27987bStart);
            targetSpan.addChild(defaultDatadogRumTraceProvider.getChildSpanKey(viewId, childSpanName), new DatadogTraceNode(interfaceC27987bStart));
            defaultDatadogRumTraceProvider.setChildSpanTags(viewId, parentChildSpanName, childSpanName, tags);
            if (interfaceC27987bStart != null) {
                return;
            }
        } else {
            defaultDatadogRumTraceProvider = this;
        }
        defaultDatadogRumTraceProvider.startParentSpan(childSpanName, childSpanName);
        Unit unit = Unit.f159932a;
    }

    public final void startParentSpan(@NotNull String viewId, @NotNull final String parentSpanName) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(parentSpanName, "parentSpanName");
        Map<String, DatadogTraceNode> map = this.spans;
        final Function1 function1 = new Function1() { // from class: com.expedia.performance.rum.providers.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DefaultDatadogRumTraceProvider.startParentSpan$lambda$0(parentSpanName, (String) obj);
            }
        };
        map.computeIfAbsent(viewId, new Function() { // from class: com.expedia.performance.rum.providers.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DefaultDatadogRumTraceProvider.startParentSpan$lambda$1(function1, obj);
            }
        });
        extendParentSpanTimeout(viewId);
    }

    public final void stopChildSpan(@NotNull String viewId, String parentChildSpanName, @NotNull String childSpanName, Long millisSinceEpoch, boolean isError) {
        DatadogTraceNode datadogTraceNodeRemoveChild;
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(childSpanName, "childSpanName");
        DatadogTraceNode targetSpan = getTargetSpan(viewId, parentChildSpanName);
        if (targetSpan == null || (datadogTraceNodeRemoveChild = targetSpan.removeChild(getChildSpanKey(viewId, childSpanName))) == null) {
            stopParentSpan(childSpanName, isError);
            return;
        }
        finishSpanAndMarkAsError(datadogTraceNodeRemoveChild.getSpan(), millisSinceEpoch, "An error occurred while processing the span: " + childSpanName, isError);
    }

    public final void stopParentSpan(@NotNull String viewId, boolean isError) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        DatadogTraceNode datadogTraceNodeRemove = this.spans.remove(viewId);
        if (datadogTraceNodeRemove != null) {
            datadogTraceNodeRemove.updateTimeoutJob(null);
            closeChildrenSpan(datadogTraceNodeRemove);
            finishSpanAndMarkAsError$default(this, datadogTraceNodeRemove.getSpan(), null, "An error occurred while processing the span: " + viewId, isError, 2, null);
        }
    }
}
