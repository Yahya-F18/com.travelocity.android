package gi0;

import cf0.DatadogContext;
import cf0.UserInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import ej0.C24940k;
import fj0.C27340a;
import hj0.InterfaceC32192a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jj0.C36705a;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoreTracerSpanToSpanEventMapper.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0004\n\u0002\b\b\b\u0000\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lgi0/d;", "Lgi0/a;", "Ljj0/a;", "", "networkInfoEnabled", "<init>", "(Z)V", "Lcf0/a;", "datadogContext", "model", "Lki0/a;", "h", "(Lcf0/a;Ljj0/a;)Lki0/a;", "", "m", "(Ljj0/a;)Ljava/lang/String;", "l", "event", "Lki0/a$g;", "j", "(Ljj0/a;)Lki0/a$g;", "Lki0/a$f;", "i", "(Lcf0/a;Ljj0/a;)Lki0/a$f;", "o", "Lhj0/a;", "link", "Lcom/google/gson/m;", "n", "(Lhj0/a;)Lcom/google/gson/m;", "span", "", "", "k", "(Ljj0/a;)Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getNetworkInfoEnabled$dd_sdk_android_trace_release", "()Z", "b", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gi0.d */
/* loaded from: classes17.dex */
public final class C30147d extends AbstractC30144a<C36705a> {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean networkInfoEnabled;

    public C30147d(boolean z14) {
        this.networkInfoEnabled = z14;
    }

    @Override // gi0.InterfaceC30146c
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public SpanEvent mo89945a(@NotNull DatadogContext datadogContext, @NotNull C36705a model) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        Intrinsics.checkNotNullParameter(model, "model");
        long serverTimeOffsetNs = datadogContext.getTime().getServerTimeOffsetNs();
        SpanEvent.Metrics metricsM89948j = m89948j(model);
        SpanEvent.Meta metaM89947i = m89947i(datadogContext, model);
        String lessSignificantTraceId = C27340a.m81263e(model.m109687l().mo74059d(), 16);
        String strM89951m = m89951m(model);
        String strM89950l = m89950l(model);
        String string = model.m109682g().toString();
        String string2 = model.m109680e().toString();
        String serviceName = model.m109683h();
        long jM109677b = model.m109677b();
        long jM109685j = model.m109685j() + serverTimeOffsetNs;
        long jM109678c = model.m109678c();
        Intrinsics.checkNotNullExpressionValue(lessSignificantTraceId, "lessSignificantTraceId");
        Intrinsics.checkNotNullExpressionValue(serviceName, "serviceName");
        return new SpanEvent(lessSignificantTraceId, strM89951m, strM89950l, string, string2, serviceName, jM109677b, jM109685j, jM109678c, metricsM89948j, metaM89947i);
    }

    /* renamed from: i */
    public final SpanEvent.Meta m89947i(DatadogContext datadogContext, C36705a event) {
        SpanEvent.Application application;
        SpanEvent.Session session;
        SpanEvent.Device deviceM89936b = m89936b(datadogContext.getDeviceInfo());
        SpanEvent.Os osM89939e = m89939e(datadogContext.getDeviceInfo());
        SpanEvent.View view = null;
        SpanEvent.Network networkM89938d = this.networkInfoEnabled ? m89938d(datadogContext.getNetworkInfo()) : null;
        UserInfo userInfo = datadogContext.getUserInfo();
        SpanEvent.Usr usr = new SpanEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), C41077t.m123589B(userInfo.m33384d()));
        String source = datadogContext.getSource();
        Object obj = event.m109686k().get("application_id");
        if (obj != null) {
            application = new SpanEvent.Application(obj instanceof String ? (String) obj : null);
        } else {
            application = null;
        }
        Object obj2 = event.m109686k().get("session_id");
        if (obj2 != null) {
            session = new SpanEvent.Session(obj2 instanceof String ? (String) obj2 : null);
        } else {
            session = null;
        }
        Object obj3 = event.m109686k().get("view.id");
        if (obj3 != null) {
            view = new SpanEvent.View(obj3 instanceof String ? (String) obj3 : null);
        }
        SpanEvent.Dd dd4 = new SpanEvent.Dd(source, application, session, view);
        String mostSignificantTraceId = C27340a.m81263e(event.m109687l().mo74058c(), 16);
        Map<String, Object> mapM109686k = event.m109686k();
        Intrinsics.checkNotNullExpressionValue(mapM109686k, "event.tags");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM109686k.size()));
        Iterator<T> it = mapM109686k.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, String> mapM109676a = event.m109676a();
        Intrinsics.checkNotNullExpressionValue(mapM109676a, "event.baggage");
        linkedHashMap2.putAll(mapM109676a);
        linkedHashMap2.putAll(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mostSignificantTraceId, "mostSignificantTraceId");
        linkedHashMap2.put("_dd.p.id", mostSignificantTraceId);
        linkedHashMap2.put("variant", datadogContext.getVariant());
        String strM89953o = m89953o(event);
        if (strM89953o != null) {
            linkedHashMap2.put("_dd.span_links", strM89953o);
        }
        return new SpanEvent.Meta(datadogContext.getVersion(), dd4, new SpanEvent.l(), new SpanEvent.Tracer(datadogContext.getSdkVersion()), usr, networkM89938d, deviceM89936b, osM89939e, linkedHashMap2);
    }

    /* renamed from: j */
    public final SpanEvent.Metrics m89948j(C36705a event) {
        Map<String, Number> mapM89949k = m89949k(event);
        mapM89949k.put("_sampling_priority_v1", Integer.valueOf(event.m109688m()));
        return new SpanEvent.Metrics(event.m109681f() == 0 ? 1L : null, mapM89949k);
    }

    /* renamed from: k */
    public final Map<String, Number> m89949k(C36705a span) {
        Map<String, Object> mapM109686k = span.m109686k();
        Intrinsics.checkNotNullExpressionValue(mapM109686k, "span.tags");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : mapM109686k.entrySet()) {
            if (entry.getValue() instanceof Number) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.m123813h(value, "null cannot be cast to non-null type kotlin.Number");
            linkedHashMap2.put(key, (Number) value);
        }
        return C41077t.m123589B(linkedHashMap2);
    }

    /* renamed from: l */
    public final String m89950l(C36705a model) {
        String strM74062a = C24940k.m74062a(model.m109681f());
        Intrinsics.checkNotNullExpressionValue(strM74062a, "toHexStringPadded(model.parentId)");
        return strM74062a;
    }

    /* renamed from: m */
    public final String m89951m(C36705a model) {
        String strM74062a = C24940k.m74062a(model.m109684i());
        Intrinsics.checkNotNullExpressionValue(strM74062a, "toHexStringPadded(model.spanId)");
        return strM74062a;
    }

    /* renamed from: n */
    public final C19435m m89952n(InterfaceC32192a link) {
        link.m95364b().mo74057b();
        C24940k.m74062a(link.m95363a());
        link.attributes();
        throw null;
    }

    /* renamed from: o */
    public final String m89953o(C36705a model) {
        if (model.m109679d().isEmpty()) {
            return null;
        }
        List<InterfaceC32192a> listM109679d = model.m109679d();
        Intrinsics.checkNotNullExpressionValue(listM109679d, "model.links");
        List<InterfaceC32192a> list = listM109679d;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (InterfaceC32192a it : list) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            arrayList.add(m89952n(it));
        }
        C19430h c19430h = new C19430h();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            c19430h.m53950u((C19435m) it4.next());
        }
        return c19430h.toString();
    }
}
