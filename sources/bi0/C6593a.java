package bi0;

import af0.C0755b;
import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import di0.C21885a;
import fi0.C27314b;
import hi0.C32110a;
import io.ably.lib.transport.Defaults;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ti0.C72590a;
import xi0.InterfaceC83018b;
import yi0.InterfaceC85491a;
import zi0.C87436f;
import zi0.InterfaceC87439i;

/* compiled from: AndroidTracer.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u001f2\u00020\u0001:\u0002 !B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00060\u0012R\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00060\u0012R\u00020\u0001*\u00060\u0012R\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, m122960d2 = {"Lbi0/a;", "Lzi0/f;", "Ldf0/e;", "sdkCore", "Lti0/a;", "config", "Lxi0/b;", "writer", "Ljava/util/Random;", "random", "Lzi0/i;", "logsHandler", "", "bundleWithRum", "<init>", "(Ldf0/e;Lti0/a;Lxi0/b;Ljava/util/Random;Lzi0/i;Z)V", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "Lzi0/f$b;", "z", "(Ljava/lang/String;)Lzi0/f$b;", "toString", "()Ljava/lang/String;", "A", "(Lzi0/f$b;)Lzi0/f$b;", Defaults.ABLY_VERSION_PARAM, "Ldf0/e;", "w", "Lzi0/i;", "x", "Z", "y", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bi0.a */
/* loaded from: classes17.dex */
public final class C6593a extends C87436f {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC87439i logsHandler;

    /* renamed from: x, reason: from kotlin metadata */
    public final boolean bundleWithRum;

    /* compiled from: AndroidTracer.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"bi0/a$a", "Lyi0/a;", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bi0.a$a */
    public static final class a implements InterfaceC85491a {
        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6593a(@NotNull InterfaceC21725e sdkCore, @NotNull C72590a config, @NotNull InterfaceC83018b writer, @NotNull Random random, @NotNull InterfaceC87439i logsHandler, boolean z14) {
        super(config, writer, random);
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(logsHandler, "logsHandler");
        this.sdkCore = sdkCore;
        this.logsHandler = logsHandler;
        this.bundleWithRum = z14;
        m274701g(new a());
    }

    /* renamed from: A */
    public final C87436f.b m28642A(C87436f.b bVar) {
        if (!this.bundleWithRum) {
            return bVar;
        }
        Map<String, Object> mapMo63810a = this.sdkCore.mo63810a("rum");
        Object obj = mapMo63810a.get("application_id");
        C87436f.b bVarM274721o = bVar.m274721o("application_id", obj instanceof String ? (String) obj : null);
        Object obj2 = mapMo63810a.get("session_id");
        C87436f.b bVarM274721o2 = bVarM274721o.m274721o("session_id", obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = mapMo63810a.get("view_id");
        C87436f.b bVarM274721o3 = bVarM274721o2.m274721o("view.id", obj3 instanceof String ? (String) obj3 : null);
        Object obj4 = mapMo63810a.get("action_id");
        C87436f.b bVarM274721o4 = bVarM274721o3.m274721o("user_action.id", obj4 instanceof String ? (String) obj4 : null);
        Intrinsics.checkNotNullExpressionValue(bVarM274721o4, "{\n            val rumCon…d\"] as? String)\n        }");
        return bVarM274721o4;
    }

    @Override // zi0.C87436f
    @NotNull
    public String toString() {
        return "AndroidTracer/" + super.toString();
    }

    @Override // zi0.C87436f, fs3.InterfaceC27989d
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C87436f.b mo28643k(@NotNull String operationName) {
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        C87436f.b bVarM274716j = new C87436f.b(operationName, m274706v()).m274717k(this.logsHandler).m274716j(this.sdkCore.getInternalLogger());
        Intrinsics.checkNotNullExpressionValue(bVarM274716j, "DDSpanBuilder(operationN…r(sdkCore.internalLogger)");
        return m28642A(bVarM274716j);
    }

    /* compiled from: AndroidTracer.kt */
    @Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u001c\u0010+\u001a\u00020(8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b\"\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R \u00106\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lbi0/a$b;", "", "Ldf0/e;", "sdkCore", "Lzi0/i;", "logsHandler", "<init>", "(Ldf0/e;Lzi0/i;)V", "Lbf0/b;", "(Lbf0/b;)V", "Lbi0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbi0/a;", "", "Lbi0/d;", "headerTypes", "g", "(Ljava/util/Set;)Lbi0/a$b;", "", "enabled", "e", "(Z)Lbi0/a$b;", "", "sampleRate", PhoneLaunchActivity.TAG, "(D)Lbi0/a$b;", "Ljava/util/Properties;", "d", "()Ljava/util/Properties;", "Lti0/a;", "b", "()Lti0/a;", "Ldf0/e;", "Lzi0/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Set;", "tracingHeaderTypes", "Z", "bundleWithRumEnabled", "D", "", "Ljava/lang/String;", "()Ljava/lang/String;", "serviceName", "", "I", "partialFlushThreshold", "Ljava/util/Random;", "h", "Ljava/util/Random;", "random", "", "i", "Ljava/util/Map;", "globalTags", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bi0.a$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC21725e sdkCore;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC87439i logsHandler;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Set<? extends EnumC6596d> tracingHeaderTypes;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean bundleWithRumEnabled;

        /* renamed from: e, reason: from kotlin metadata */
        public double sampleRate;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public String serviceName;

        /* renamed from: g, reason: from kotlin metadata */
        public int partialFlushThreshold;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public Random random;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Map<String, String> globalTags;

        /* compiled from: AndroidTracer.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: bi0.a$b$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final a f34685d = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "You're trying to create an AndroidTracer instance, but either the SDK was not initialized or the Tracing feature was not registered/initialized. No tracing data will be sent.";
            }
        }

        /* compiled from: AndroidTracer.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: bi0.a$b$b, reason: collision with other inner class name */
        public static final class C89325b extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final C89325b f34686d = new C89325b();

            public C89325b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Default service name is missing during AndroidTracer.Builder creation, did you initialize SDK?";
            }
        }

        public b(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC87439i logsHandler) {
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            Intrinsics.checkNotNullParameter(logsHandler, "logsHandler");
            this.sdkCore = sdkCore;
            this.logsHandler = logsHandler;
            this.tracingHeaderTypes = C41081x.m123634j(EnumC6596d.DATADOG, EnumC6596d.TRACECONTEXT);
            this.bundleWithRumEnabled = true;
            this.sampleRate = 100.0d;
            this.serviceName = "";
            this.partialFlushThreshold = 5;
            this.random = new SecureRandom();
            this.globalTags = new LinkedHashMap();
        }

        @NotNull
        /* renamed from: a */
        public final C6593a m28645a() {
            InterfaceC83018b c27314b;
            InterfaceC21724d feature = this.sdkCore.getFeature("tracing");
            C21885a c21885a = feature != null ? (C21885a) feature.mo63806b() : null;
            if (c21885a == null) {
                InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, a.f34685d, null, false, null, 56, null);
            }
            InterfaceC21725e interfaceC21725e = this.sdkCore;
            C72590a c72590aM28646b = m28646b();
            if (c21885a == null || (c27314b = c21885a.getLegacyTracerWriter()) == null) {
                c27314b = new C27314b();
            }
            return new C6593a(interfaceC21725e, c72590aM28646b, c27314b, this.random, this.logsHandler, this.bundleWithRumEnabled);
        }

        /* renamed from: b */
        public final C72590a m28646b() {
            C72590a c72590aM228720c = C72590a.m228720c(m28648d());
            Intrinsics.checkNotNullExpressionValue(c72590aM228720c, "get(properties())");
            return c72590aM228720c;
        }

        /* renamed from: c */
        public final String m28647c() {
            String strMo28033k = this.serviceName;
            if (strMo28033k.length() == 0) {
                strMo28033k = this.sdkCore.mo28033k();
                if (strMo28033k.length() == 0) {
                    InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, C89325b.f34686d, null, false, null, 56, null);
                }
            }
            return strMo28033k;
        }

        @NotNull
        /* renamed from: d */
        public final Properties m28648d() {
            Properties properties = new Properties();
            properties.setProperty("service.name", m28647c());
            properties.setProperty("trace.partial.flush.min.spans", String.valueOf(this.partialFlushThreshold));
            Map<String, String> map = this.globalTags;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(((Object) entry.getKey()) + ":" + ((Object) entry.getValue()));
            }
            properties.setProperty(C20314k.a.f69535g, CollectionsKt.m123302E0(arrayList, ",", null, null, 0, null, null, 62, null));
            properties.setProperty("trace.sample.rate", String.valueOf(this.sampleRate / 100.0d));
            String strE0 = CollectionsKt.m123302E0(this.tracingHeaderTypes, ",", null, null, 0, null, null, 62, null);
            properties.setProperty("propagation.style.extract", strE0);
            properties.setProperty("propagation.style.inject", strE0);
            return properties;
        }

        @NotNull
        /* renamed from: e */
        public final b m28649e(boolean enabled) {
            this.bundleWithRumEnabled = enabled;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final b m28650f(double sampleRate) {
            this.sampleRate = sampleRate;
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final b m28651g(@NotNull Set<? extends EnumC6596d> headerTypes) {
            Intrinsics.checkNotNullParameter(headerTypes, "headerTypes");
            this.tracingHeaderTypes = headerTypes;
            return this;
        }

        public /* synthetic */ b(InterfaceC6449b interfaceC6449b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C0755b.m2488b(null, 1, null) : interfaceC6449b);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public b(@NotNull InterfaceC6449b sdkCore) {
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            InterfaceC21725e interfaceC21725e = (InterfaceC21725e) sdkCore;
            this(interfaceC21725e, new C32110a(interfaceC21725e));
        }
    }
}
