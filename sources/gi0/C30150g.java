package gi0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import gg0.C29926d;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import jf0.C36584b;
import jf0.InterfaceC36583a;
import ji0.InterfaceC36670a;
import ki0.SpanEvent;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpanEventSerializer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001f¨\u0006 "}, m122960d2 = {"Lgi0/g;", "Lji0/a;", "Lki0/a;", "Lbf0/a;", "internalLogger", "Ljf0/a;", "dataConstraints", "<init>", "(Lbf0/a;Ljf0/a;)V", "Lcf0/a;", "datadogContext", "model", "", "e", "(Lcf0/a;Lki0/a;)Ljava/lang/String;", "b", "(Lki0/a;)Lki0/a;", "Lki0/a$o;", "usr", "d", "(Lki0/a$o;)Lki0/a$o;", "Lki0/a$g;", "metrics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lki0/a$g;)Lki0/a$g;", "", ModuleResponse.JSON_PROPERTY_ELEMENT, PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbf0/a;", "Ljf0/a;", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gi0.g */
/* loaded from: classes17.dex */
public final class C30150g implements InterfaceC36670a<SpanEvent> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36583a dataConstraints;

    /* compiled from: SpanEventSerializer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gi0.g$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Map.Entry<String, Object> f112626d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map.Entry<String, ? extends Object> entry) {
            super(0);
            this.f112626d = entry;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error converting value for key " + ((Object) this.f112626d.getKey()) + " to meta string, it will be dropped.";
        }
    }

    public C30150g(@NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC36583a dataConstraints) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(dataConstraints, "dataConstraints");
        this.internalLogger = internalLogger;
        this.dataConstraints = dataConstraints;
    }

    /* renamed from: b */
    public final SpanEvent m89959b(SpanEvent model) {
        return model.m121629a((511 & 1) != 0 ? model.traceId : null, (511 & 2) != 0 ? model.spanId : null, (511 & 4) != 0 ? model.parentId : null, (511 & 8) != 0 ? model.resource : null, (511 & 16) != 0 ? model.name : null, (511 & 32) != 0 ? model.service : null, (511 & 64) != 0 ? model.duration : 0L, (511 & 128) != 0 ? model.start : 0L, (511 & 256) != 0 ? model.error : 0L, (511 & 512) != 0 ? model.metrics : m89960c(model.getMetrics()), (511 & 1024) != 0 ? model.meta : SpanEvent.Meta.m121637b(model.getMeta(), null, null, null, null, m89961d(model.getMeta().getUsr()), null, null, null, null, 495, null));
    }

    /* renamed from: c */
    public final SpanEvent.Metrics m89960c(SpanEvent.Metrics metrics) {
        return SpanEvent.Metrics.m121641b(metrics, null, InterfaceC36583a.a.m109254a(this.dataConstraints, metrics.m121643c(), "metrics", null, null, 12, null), 1, null);
    }

    /* renamed from: d */
    public final SpanEvent.Usr m89961d(SpanEvent.Usr usr) {
        String strM89963f;
        Map mapM109254a = InterfaceC36583a.a.m109254a(this.dataConstraints, usr.m121655c(), "meta.usr", null, null, 12, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(mapM109254a.size()));
        for (Map.Entry entry : mapM109254a.entrySet()) {
            Object key = entry.getKey();
            try {
                strM89963f = m89963f(entry.getValue());
            } catch (Exception e14) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), new b(entry), e14, false, null, 48, null);
                strM89963f = null;
            }
            linkedHashMap.put(key, strM89963f);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (((String) entry2.getValue()) != null) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return SpanEvent.Usr.m121653b(usr, null, null, null, C41077t.m123589B(linkedHashMap2), 7, null);
    }

    @Override // ji0.InterfaceC36670a
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public String mo89958a(@NotNull DatadogContext datadogContext, @NotNull SpanEvent model) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        Intrinsics.checkNotNullParameter(model, "model");
        AbstractC19433k abstractC19433kM121632e = m89959b(model).m121632e();
        C19430h c19430h = new C19430h(1);
        c19430h.m53950u(abstractC19433kM121632e);
        C19435m c19435m = new C19435m();
        c19435m.m53972u("spans", c19430h);
        c19435m.m53962A("env", datadogContext.getEnv());
        String string = c19435m.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    /* renamed from: f */
    public final String m89963f(Object element) {
        if (Intrinsics.m123810e(element, C29926d.m89292a()) || element == null) {
            return null;
        }
        return element instanceof Date ? String.valueOf(((Date) element).getTime()) : element instanceof C19437o ? ((C19437o) element).mo53949o() : element.toString();
    }

    public /* synthetic */ C30150g(InterfaceC6448a interfaceC6448a, InterfaceC36583a interfaceC36583a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6448a, (i14 & 2) != 0 ? new C36584b(interfaceC6448a) : interfaceC36583a);
    }
}
