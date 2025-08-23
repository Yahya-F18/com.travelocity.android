package gi0;

import cf0.DatadogContext;
import cf0.UserInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg0.C29929g;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zi0.C87432b;

/* compiled from: DdSpanToSpanEventMapper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lgi0/e;", "Lgi0/a;", "Lzi0/b;", "", "networkInfoEnabled", "Lgi0/b;", "bigIntegerUtils", "<init>", "(ZLgi0/b;)V", "Lcf0/a;", "datadogContext", "model", "Lki0/a;", "h", "(Lcf0/a;Lzi0/b;)Lki0/a;", "event", "Lki0/a$g;", "j", "(Lzi0/b;)Lki0/a$g;", "Lki0/a$f;", "i", "(Lcf0/a;Lzi0/b;)Lki0/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getNetworkInfoEnabled$dd_sdk_android_trace_release", "()Z", "b", "Lgi0/b;", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gi0.e */
/* loaded from: classes17.dex */
public final class C30148e extends AbstractC30144a<C87432b> {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean networkInfoEnabled;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C30145b bigIntegerUtils;

    public /* synthetic */ C30148e(boolean z14, C30145b c30145b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? C30145b.f112613a : c30145b);
    }

    @Override // gi0.InterfaceC30146c
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public SpanEvent mo89945a(@NotNull DatadogContext datadogContext, @NotNull C87432b model) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        Intrinsics.checkNotNullParameter(model, "model");
        long serverTimeOffsetNs = datadogContext.getTime().getServerTimeOffsetNs();
        SpanEvent.Metrics metricsM89956j = m89956j(model);
        SpanEvent.Meta metaM89955i = m89955i(datadogContext, model);
        C30145b c30145b = this.bigIntegerUtils;
        BigInteger bigIntegerM274667y = model.m274667y();
        Intrinsics.checkNotNullExpressionValue(bigIntegerM274667y, "model.traceId");
        String strM89943b = c30145b.m89943b(bigIntegerM274667y);
        BigInteger bigIntegerM274664v = model.m274664v();
        Intrinsics.checkNotNullExpressionValue(bigIntegerM274664v, "model.spanId");
        String strM89302d = C29929g.m89302d(bigIntegerM274664v);
        BigInteger bigIntegerM274660r = model.m274660r();
        Intrinsics.checkNotNullExpressionValue(bigIntegerM274660r, "model.parentId");
        String strM89302d2 = C29929g.m89302d(bigIntegerM274660r);
        String resourceName = model.m274661s();
        String operationName = model.m274659q();
        String serviceName = model.m274663u();
        long jM274655m = model.m274655m();
        long jM274665w = model.m274665w() + serverTimeOffsetNs;
        Boolean boolM274668z = model.m274668z();
        Intrinsics.checkNotNullExpressionValue(boolM274668z, "model.isError");
        long j14 = boolM274668z.booleanValue() ? 1L : 0L;
        Intrinsics.checkNotNullExpressionValue(resourceName, "resourceName");
        Intrinsics.checkNotNullExpressionValue(operationName, "operationName");
        Intrinsics.checkNotNullExpressionValue(serviceName, "serviceName");
        return new SpanEvent(strM89943b, strM89302d, strM89302d2, resourceName, operationName, serviceName, jM274655m, jM274665w, j14, metricsM89956j, metaM89955i);
    }

    /* renamed from: i */
    public final SpanEvent.Meta m89955i(DatadogContext datadogContext, C87432b event) {
        SpanEvent.Application application;
        SpanEvent.Session session;
        SpanEvent.View view = null;
        SpanEvent.Network networkM89938d = this.networkInfoEnabled ? m89938d(datadogContext.getNetworkInfo()) : null;
        SpanEvent.Device deviceM89936b = m89936b(datadogContext.getDeviceInfo());
        SpanEvent.Os osM89939e = m89939e(datadogContext.getDeviceInfo());
        UserInfo userInfo = datadogContext.getUserInfo();
        C30145b c30145b = this.bigIntegerUtils;
        BigInteger bigIntegerM274667y = event.m274667y();
        Intrinsics.checkNotNullExpressionValue(bigIntegerM274667y, "event.traceId");
        String strM89944c = c30145b.m89944c(bigIntegerM274667y);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_dd.p.id", strM89944c);
        linkedHashMap.put("variant", datadogContext.getVariant());
        Map<String, String> mapM274657o = event.m274657o();
        Intrinsics.checkNotNullExpressionValue(mapM274657o, "event.meta");
        linkedHashMap.putAll(mapM274657o);
        SpanEvent.Usr usrM89941g = m89941g(userInfo);
        String source = datadogContext.getSource();
        Object obj = event.m274666x().get("application_id");
        if (obj != null) {
            application = new SpanEvent.Application(obj instanceof String ? (String) obj : null);
        } else {
            application = null;
        }
        Object obj2 = event.m274666x().get("session_id");
        if (obj2 != null) {
            session = new SpanEvent.Session(obj2 instanceof String ? (String) obj2 : null);
        } else {
            session = null;
        }
        Object obj3 = event.m274666x().get("view.id");
        if (obj3 != null) {
            view = new SpanEvent.View(obj3 instanceof String ? (String) obj3 : null);
        }
        return new SpanEvent.Meta(datadogContext.getVersion(), new SpanEvent.Dd(source, application, session, view), new SpanEvent.l(), new SpanEvent.Tracer(datadogContext.getSdkVersion()), usrM89941g, networkM89938d, deviceM89936b, osM89939e, linkedHashMap);
    }

    /* renamed from: j */
    public final SpanEvent.Metrics m89956j(C87432b event) {
        Long l14 = event.m274660r().longValue() == 0 ? 1L : null;
        Map<String, Number> mapM274658p = event.m274658p();
        Intrinsics.checkNotNullExpressionValue(mapM274658p, "event.metrics");
        return new SpanEvent.Metrics(l14, mapM274658p);
    }

    public C30148e(boolean z14, @NotNull C30145b bigIntegerUtils) {
        Intrinsics.checkNotNullParameter(bigIntegerUtils, "bigIntegerUtils");
        this.networkInfoEnabled = z14;
        this.bigIntegerUtils = bigIntegerUtils;
    }
}
