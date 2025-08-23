package eh0;

import ai0.TelemetryConfigurationEvent;
import ai0.TelemetryDebugEvent;
import ai0.TelemetryErrorEvent;
import ai0.TelemetryUsageEvent;
import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import gg0.C29925c;
import ig0.InterfaceC34215c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import jf0.C36584b;
import jf0.InterfaceC36583a;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import vh0.ActionEvent;
import vh0.ErrorEvent;
import vh0.LongTaskEvent;
import vh0.ResourceEvent;
import vh0.ViewEvent;

/* compiled from: RumEventSerializer.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001e2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J3\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001e2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'¨\u0006("}, m122960d2 = {"Leh0/g;", "Lig0/c;", "", "Lbf0/a;", "internalLogger", "Ljf0/a;", "dataConstraints", "<init>", "(Lbf0/a;Ljf0/a;)V", "model", "", "serialize", "(Ljava/lang/Object;)Ljava/lang/String;", "Lvh0/e;", PhoneLaunchActivity.TAG, "(Lvh0/e;)Ljava/lang/String;", "Lvh0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lvh0/b;)Ljava/lang/String;", "Lvh0/d;", "e", "(Lvh0/d;)Ljava/lang/String;", "Lvh0/a;", "b", "(Lvh0/a;)Ljava/lang/String;", "Lvh0/c;", "d", "(Lvh0/c;)Ljava/lang/String;", "", C20314k.a.f69536h, "", "g", "(Ljava/util/Map;)Ljava/util/Map;", "h", "Lcom/google/gson/m;", "jsonObject", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lcom/google/gson/m;", "Lbf0/a;", "Ljf0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eh0.g */
/* loaded from: classes17.dex */
public final class C24756g implements InterfaceC34215c<Object> {

    /* renamed from: d */
    @NotNull
    public static final Set<String> f88703d = C41081x.m123634j("action.gesture.direction", "action.gesture.from_state", "action.gesture.to_state", "action.target.parent.resource_id", "action.target.parent.classname", "action.target.parent.index", "action.target.classname", "action.target.resource_id", "action.target.title", "action.target.selected", "action.target.role", "error.resource.method", "error.resource.status_code", "error.resource.url");

    /* renamed from: e */
    @NotNull
    public static final Set<String> f88704e = C41081x.m123634j("_dd.timestamp", "_dd.error_type", "_dd.error.source_type", "_dd.error.is_crash");

    /* renamed from: f */
    @NotNull
    public static final Set<String> f88705f = C41081x.m123634j("_dd.timestamp", "_dd.error_type", "_dd.error.source_type", "_dd.error.is_crash");

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36583a dataConstraints;

    public C24756g(@NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC36583a dataConstraints) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(dataConstraints, "dataConstraints");
        this.internalLogger = internalLogger;
        this.dataConstraints = dataConstraints;
    }

    /* renamed from: a */
    public final C19435m m73450a(C19435m jsonObject) {
        if (jsonObject.m53969H("context")) {
            C19435m c19435mM53967F = jsonObject.m53967F("context");
            Set<Map.Entry<String, AbstractC19433k>> setM53964C = c19435mM53967F.m53964C();
            Intrinsics.checkNotNullExpressionValue(setM53964C, "contextObject\n                .entrySet()");
            ArrayList<Map.Entry> arrayList = new ArrayList();
            for (Object obj : setM53964C) {
                if (f88703d.contains(((Map.Entry) obj).getKey())) {
                    arrayList.add(obj);
                }
            }
            for (Map.Entry entry : arrayList) {
                c19435mM53967F.m53971K((String) entry.getKey());
                jsonObject.m53972u((String) entry.getKey(), (AbstractC19433k) entry.getValue());
            }
        }
        return jsonObject;
    }

    /* renamed from: b */
    public final String m73451b(ActionEvent model) {
        ActionEvent.Usr usr = model.getUsr();
        ActionEvent.Usr usrM244007c = usr != null ? ActionEvent.Usr.m244007c(usr, null, null, null, null, C41077t.m123589B(C29925c.f111649a.m89290a(m73457h(model.getUsr().m244009d()), this.internalLogger)), 15, null) : null;
        ActionEvent.Context context = model.getContext();
        C19435m c19435mM53956k = ActionEvent.m243928b(model, 0L, null, null, null, null, null, null, null, null, usrM244007c, null, null, null, null, null, null, null, null, context != null ? context.m244019a(C41077t.m123589B(C29925c.f111649a.m89290a(m73456g(model.getContext().m244020b()), this.internalLogger))) : null, null, null, 1834495, null).m243932e().m53956k();
        Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "sanitizedModel.toJson().asJsonObject");
        String string = m73450a(c19435mM53956k).toString();
        Intrinsics.checkNotNullExpressionValue(string, "extractKnownAttributes(s….asJsonObject).toString()");
        return string;
    }

    /* renamed from: c */
    public final String m73452c(ErrorEvent model) {
        ErrorEvent.Usr usr = model.getUsr();
        ErrorEvent.Usr usrM244145c = usr != null ? ErrorEvent.Usr.m244145c(usr, null, null, null, null, C41077t.m123589B(C29925c.f111649a.m89290a(m73457h(model.getUsr().m244147d()), this.internalLogger)), 15, null) : null;
        ErrorEvent.Context context = model.getContext();
        C19435m c19435mM53956k = ErrorEvent.m244045b(model, 0L, null, null, null, null, null, null, null, null, usrM244145c, null, null, null, null, null, null, null, null, context != null ? context.m244120a(C41077t.m123589B(C29925c.f111649a.m89290a(m73456g(model.getContext().m244121b()), this.internalLogger))) : null, null, null, null, null, null, 16514559, null).m244050f().m53956k();
        Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "sanitizedModel.toJson().asJsonObject");
        String string = m73450a(c19435mM53956k).toString();
        Intrinsics.checkNotNullExpressionValue(string, "extractKnownAttributes(s….asJsonObject).toString()");
        return string;
    }

    /* renamed from: d */
    public final String m73453d(LongTaskEvent model) {
        LongTaskEvent.Usr usr = model.getUsr();
        LongTaskEvent.Usr usrM244215c = usr != null ? LongTaskEvent.Usr.m244215c(usr, null, null, null, null, C41077t.m123589B(C29925c.f111649a.m89290a(m73457h(model.getUsr().m244217d()), this.internalLogger)), 15, null) : null;
        LongTaskEvent.Context context = model.getContext();
        C19435m c19435mM53956k = LongTaskEvent.m244180b(model, 0L, null, null, null, null, null, null, null, null, usrM244215c, null, null, null, null, null, null, null, null, context != null ? context.m244231a(C41077t.m123589B(C29925c.f111649a.m89290a(m73456g(model.getContext().m244232b()), this.internalLogger))) : null, null, null, null, 3931647, null).m244184e().m53956k();
        Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "sanitizedModel.toJson().asJsonObject");
        String string = m73450a(c19435mM53956k).toString();
        Intrinsics.checkNotNullExpressionValue(string, "extractKnownAttributes(s….asJsonObject).toString()");
        return string;
    }

    /* renamed from: e */
    public final String m73454e(ResourceEvent model) {
        ResourceEvent.Usr usr = model.getUsr();
        ResourceEvent.Usr usrM244374c = usr != null ? ResourceEvent.Usr.m244374c(usr, null, null, null, null, C41077t.m123589B(C29925c.f111649a.m89290a(m73457h(model.getUsr().m244376d()), this.internalLogger)), 15, null) : null;
        ResourceEvent.Context context = model.getContext();
        C19435m c19435mM53956k = ResourceEvent.m244279b(model, 0L, null, null, null, null, null, null, null, null, usrM244374c, null, null, null, null, null, null, null, null, context != null ? context.m244339a(C41077t.m123589B(C29925c.f111649a.m89290a(m73456g(model.getContext().m244340b()), this.internalLogger))) : null, null, null, null, 3931647, null).m244283e().m53956k();
        Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "sanitizedModel.toJson().asJsonObject");
        String string = m73450a(c19435mM53956k).toString();
        Intrinsics.checkNotNullExpressionValue(string, "extractKnownAttributes(s….asJsonObject).toString()");
        return string;
    }

    /* renamed from: f */
    public final String m73455f(ViewEvent model) {
        ViewEvent.Usr usr = model.getUsr();
        ViewEvent.Usr usrM244572c = usr != null ? ViewEvent.Usr.m244572c(usr, null, null, null, null, C41077t.m123589B(C29925c.f111649a.m89290a(m73457h(model.getUsr().m244574d()), this.internalLogger)), 15, null) : null;
        ViewEvent.Context context = model.getContext();
        ViewEvent.Context contextM244493a = context != null ? context.m244493a(C41077t.m123589B(C29925c.f111649a.m89290a(m73456g(model.getContext().m244494b()), this.internalLogger))) : null;
        ViewEvent.ViewEventView view = model.getView();
        ViewEvent.CustomTimings customTimings = model.getView().getCustomTimings();
        C19435m c19435mM53956k = ViewEvent.m244410b(model, 0L, null, null, null, null, null, null, null, view.m244439a((2013265919 & 1) != 0 ? view.id : null, (2013265919 & 2) != 0 ? view.referrer : null, (2013265919 & 4) != 0 ? view.url : null, (2013265919 & 8) != 0 ? view.name : null, (2013265919 & 16) != 0 ? view.loadingTime : null, (2013265919 & 32) != 0 ? view.networkSettledTime : null, (2013265919 & 64) != 0 ? view.interactionToNextViewTime : null, (2013265919 & 128) != 0 ? view.loadingType : null, (2013265919 & 256) != 0 ? view.timeSpent : 0L, (2013265919 & 512) != 0 ? view.firstContentfulPaint : null, (2013265919 & 1024) != 0 ? view.largestContentfulPaint : null, (2013265919 & 2048) != 0 ? view.largestContentfulPaintTargetSelector : null, (2013265919 & 4096) != 0 ? view.firstInputDelay : null, (2013265919 & Segment.SIZE) != 0 ? view.firstInputTime : null, (2013265919 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? view.firstInputTargetSelector : null, (2013265919 & 32768) != 0 ? view.interactionToNextPaint : null, (2013265919 & 65536) != 0 ? view.interactionToNextPaintTime : null, (2013265919 & 131072) != 0 ? view.interactionToNextPaintTargetSelector : null, (2013265919 & 262144) != 0 ? view.cumulativeLayoutShift : null, (2013265919 & 524288) != 0 ? view.cumulativeLayoutShiftTime : null, (2013265919 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? view.cumulativeLayoutShiftTargetSelector : null, (2013265919 & 2097152) != 0 ? view.domComplete : null, (2013265919 & 4194304) != 0 ? view.domContentLoaded : null, (2013265919 & 8388608) != 0 ? view.domInteractive : null, (2013265919 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? view.loadEvent : null, (2013265919 & 33554432) != 0 ? view.firstByte : null, (2013265919 & 67108864) != 0 ? view.customTimings : customTimings != null ? customTimings.m244507a(this.dataConstraints.mo109253b(model.getView().getCustomTimings().m244508b())) : null, (2013265919 & 134217728) != 0 ? view.isActive : null, (2013265919 & 268435456) != 0 ? view.isSlowRendered : null, (2013265919 & 536870912) != 0 ? view.action : null, (2013265919 & 1073741824) != 0 ? view.error : null, (2013265919 & Integer.MIN_VALUE) != 0 ? view.crash : null, (262143 & 1) != 0 ? view.longTask : null, (262143 & 2) != 0 ? view.frozenFrame : null, (262143 & 4) != 0 ? view.slowFrames : null, (262143 & 8) != 0 ? view.resource : null, (262143 & 16) != 0 ? view.frustration : null, (262143 & 32) != 0 ? view.inForegroundPeriods : null, (262143 & 64) != 0 ? view.memoryAverage : null, (262143 & 128) != 0 ? view.memoryMax : null, (262143 & 256) != 0 ? view.cpuTicksCount : null, (262143 & 512) != 0 ? view.cpuTicksPerSecond : null, (262143 & 1024) != 0 ? view.refreshRateAverage : null, (262143 & 2048) != 0 ? view.refreshRateMin : null, (262143 & 4096) != 0 ? view.slowFramesRate : null, (262143 & Segment.SIZE) != 0 ? view.freezeRate : null, (262143 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? view.flutterBuildTime : null, (262143 & 32768) != 0 ? view.flutterRasterTime : null, (262143 & 65536) != 0 ? view.jsRefreshRate : null, (262143 & 131072) != 0 ? view.performance : null), usrM244572c, null, null, null, null, null, null, null, null, contextM244493a, null, null, null, 3931391, null).m244423n().m53956k();
        Intrinsics.checkNotNullExpressionValue(c19435mM53956k, "sanitizedModel.toJson().asJsonObject");
        String string = m73450a(c19435mM53956k).toString();
        Intrinsics.checkNotNullExpressionValue(string, "extractKnownAttributes(s….asJsonObject).toString()");
        return string;
    }

    /* renamed from: g */
    public final Map<String, Object> m73456g(Map<String, ? extends Object> attributes) {
        InterfaceC36583a interfaceC36583a = this.dataConstraints;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
            if (!f88705f.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return InterfaceC36583a.a.m109254a(interfaceC36583a, linkedHashMap, "context", null, f88704e, 4, null);
    }

    /* renamed from: h */
    public final Map<String, Object> m73457h(Map<String, ? extends Object> attributes) {
        return this.dataConstraints.mo109252a(attributes, "usr", "user extra information", f88704e);
    }

    @Override // ig0.InterfaceC34215c
    @NotNull
    public String serialize(@NotNull Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof ViewEvent) {
            return m73455f((ViewEvent) model);
        }
        if (model instanceof ErrorEvent) {
            return m73452c((ErrorEvent) model);
        }
        if (model instanceof ActionEvent) {
            return m73451b((ActionEvent) model);
        }
        if (model instanceof ResourceEvent) {
            return m73454e((ResourceEvent) model);
        }
        if (model instanceof LongTaskEvent) {
            return m73453d((LongTaskEvent) model);
        }
        if (model instanceof TelemetryDebugEvent) {
            String string = ((TelemetryDebugEvent) model).m3251a().toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n                model.….toString()\n            }");
            return string;
        }
        if (model instanceof TelemetryErrorEvent) {
            String string2 = ((TelemetryErrorEvent) model).m3275a().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "{\n                model.….toString()\n            }");
            return string2;
        }
        if (model instanceof TelemetryConfigurationEvent) {
            String string3 = ((TelemetryConfigurationEvent) model).m3224a().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "{\n                model.….toString()\n            }");
            return string3;
        }
        if (model instanceof TelemetryUsageEvent) {
            String string4 = ((TelemetryUsageEvent) model).m3301a().toString();
            Intrinsics.checkNotNullExpressionValue(string4, "{\n                model.….toString()\n            }");
            return string4;
        }
        if (model instanceof C19435m) {
            return model.toString();
        }
        String string5 = new C19435m().toString();
        Intrinsics.checkNotNullExpressionValue(string5, "{\n                JsonOb….toString()\n            }");
        return string5;
    }

    public /* synthetic */ C24756g(InterfaceC6448a interfaceC6448a, InterfaceC36583a interfaceC36583a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC6448a, (i14 & 2) != 0 ? new C36584b(interfaceC6448a) : interfaceC36583a);
    }
}
