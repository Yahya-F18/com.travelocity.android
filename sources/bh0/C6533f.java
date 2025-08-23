package bh0;

import android.app.ApplicationExitInfo;
import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import ch0.C8195b;
import com.datadog.android.rum.internal.anr.ANRException;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import df0.InterfaceC21724d;
import eh0.C24751b;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import hf0.InterfaceC32015a;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75585j;
import vh0.ErrorEvent;
import vh0.ViewEvent;

/* compiled from: DatadogLateCrashReporter.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000 G2\u00020\u0001:\u0001\u0011B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\u00102\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0017¢\u0006\u0004\b\u0016\u0010\u0017Ji\u0010+\u001a\u00020*2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001e2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020(2\u0006\u0010/\u001a\u00020(H\u0002¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\u00020\u001a*\u0002022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00105R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u000209*\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u00020=*\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R \u0010C\u001a\u0004\u0018\u00010&*\b\u0012\u0004\u0012\u00020&0%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001a\u0010F\u001a\u0004\u0018\u00010\u001e*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006H"}, m122960d2 = {"Lbh0/f;", "Lbh0/h;", "Lhf0/a;", "sdkCore", "Luf0/j;", "Lcom/google/gson/m;", "", "rumEventDeserializer", "Lch0/b;", "androidTraceParser", "<init>", "(Lhf0/a;Luf0/j;Lch0/b;)V", "", "event", "Lff0/a;", "rumWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;Lff0/a;)V", "Landroid/app/ApplicationExitInfo;", "anrExitInfo", "lastRumViewEventJson", "b", "(Landroid/app/ApplicationExitInfo;Lcom/google/gson/m;Lff0/a;)V", "Lcf0/a;", "datadogContext", "Lvh0/b$n0;", "sourceType", "Lvh0/b$e;", "category", "", "errorLogMessage", "", "timestamp", "timeSinceAppStartMs", "stacktrace", "errorType", "", "Lkf0/b;", "threadDumps", "Lvh0/e;", "viewEvent", "Lvh0/b;", "p", "(Lcf0/a;Lvh0/b$n0;Lvh0/b$e;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lvh0/e;)Lvh0/b;", "o", "(Landroid/app/ApplicationExitInfo;)Ljava/util/List;", "lastViewEvent", "r", "(Lvh0/e;)Lvh0/e;", "Lvh0/b$n0$a;", "q", "(Lvh0/b$n0$a;Ljava/lang/String;)Lvh0/b$n0;", "Lhf0/a;", "Luf0/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lch0/b;", "", "m", "(Lvh0/e;)F", "sampleRate", "", "n", "(Lvh0/e;)Z", "isWithinSessionAvailability", "k", "(Ljava/util/List;)Lkf0/b;", "mainThread", "l", "(Lcf0/a;)Ljava/lang/String;", "rumSessionId", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bh0.f */
/* loaded from: classes17.dex */
public final class C6533f implements InterfaceC6535h {

    /* renamed from: e */
    public static final long f34433e = TimeUnit.HOURS.toMillis(4);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75585j<C19435m, Object> rumEventDeserializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C8195b androidTraceParser;

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.f$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f34437d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature is not registered, won't report NDK crash info as RUM error.";
        }
    }

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: bh0.f$c */
    public static final class c extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ViewEvent f34438d;

        /* renamed from: e */
        public final /* synthetic */ C6533f f34439e;

        /* renamed from: f */
        public final /* synthetic */ ApplicationExitInfo f34440f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC27076a<Object> f34441g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewEvent viewEvent, C6533f c6533f, ApplicationExitInfo applicationExitInfo, InterfaceC27076a<Object> interfaceC27076a) {
            super(2);
            this.f34438d = viewEvent;
            this.f34439e = c6533f;
            this.f34440f = applicationExitInfo;
            this.f34441g = interfaceC27076a;
        }

        /* renamed from: a */
        public final void m28451a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) throws IOException {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            if (Intrinsics.m123810e(this.f34438d.getSession().getId(), this.f34439e.m28444l(datadogContext))) {
                return;
            }
            Long lMo94794l = this.f34439e.sdkCore.mo94794l();
            long timestamp = this.f34440f.getTimestamp();
            if (lMo94794l != null && timestamp == lMo94794l.longValue()) {
                return;
            }
            List listM28447o = this.f34439e.m28447o(this.f34440f);
            if (listM28447o.isEmpty()) {
                return;
            }
            C6533f c6533f = this.f34439e;
            ErrorEvent.n0 n0Var = ErrorEvent.n0.ANDROID;
            ErrorEvent.e eVar = ErrorEvent.e.ANR;
            long timestamp2 = this.f34440f.getTimestamp();
            ThreadDump threadDumpM28443k = this.f34439e.m28443k(listM28447o);
            String stack = threadDumpM28443k != null ? threadDumpM28443k.getStack() : null;
            String str = stack == null ? "" : stack;
            String canonicalName = ANRException.class.getCanonicalName();
            ErrorEvent errorEventM28448p = c6533f.m28448p(datadogContext, n0Var, eVar, "Application Not Responding", timestamp2, null, str, canonicalName == null ? "" : canonicalName, listM28447o, this.f34438d);
            InterfaceC27076a<Object> interfaceC27076a = this.f34441g;
            EnumC27078c enumC27078c = EnumC27078c.CRASH;
            interfaceC27076a.mo64080a(eventBatchWriter, errorEventM28448p, enumC27078c);
            if (this.f34439e.m28446n(this.f34438d)) {
                this.f34441g.mo64080a(eventBatchWriter, this.f34439e.m28450r(this.f34438d), enumC27078c);
            }
            this.f34439e.sdkCore.mo94792f(this.f34440f.getTimestamp());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) throws IOException {
            m28451a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.f$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f34442d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature is not registered, won't report NDK crash info as RUM error.";
        }
    }

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.f$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f34443d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature received a NDK crash event where one or more mandatory (timestamp, signalName, stacktrace, message, lastViewEvent) fields are either missing or have wrong type.";
        }
    }

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: bh0.f$f */
    public static final class f extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* renamed from: e */
        public final /* synthetic */ String f34445e;

        /* renamed from: f */
        public final /* synthetic */ String f34446f;

        /* renamed from: g */
        public final /* synthetic */ Long f34447g;

        /* renamed from: h */
        public final /* synthetic */ Long f34448h;

        /* renamed from: i */
        public final /* synthetic */ String f34449i;

        /* renamed from: j */
        public final /* synthetic */ String f34450j;

        /* renamed from: k */
        public final /* synthetic */ ViewEvent f34451k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC27076a<Object> f34452l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, Long l14, Long l15, String str3, String str4, ViewEvent viewEvent, InterfaceC27076a<Object> interfaceC27076a) {
            super(2);
            this.f34445e = str;
            this.f34446f = str2;
            this.f34447g = l14;
            this.f34448h = l15;
            this.f34449i = str3;
            this.f34450j = str4;
            this.f34451k = viewEvent;
            this.f34452l = interfaceC27076a;
        }

        /* renamed from: a */
        public final void m28452a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            C6533f c6533f = C6533f.this;
            ErrorEvent errorEventM28448p = c6533f.m28448p(datadogContext, c6533f.m28449q(ErrorEvent.n0.INSTANCE, this.f34445e), ErrorEvent.e.EXCEPTION, this.f34446f, this.f34447g.longValue(), this.f34448h, this.f34449i, this.f34450j, null, this.f34451k);
            InterfaceC27076a<Object> interfaceC27076a = this.f34452l;
            EnumC27078c enumC27078c = EnumC27078c.CRASH;
            interfaceC27076a.mo64080a(eventBatchWriter, errorEventM28448p, enumC27078c);
            if (C6533f.this.m28446n(this.f34451k)) {
                this.f34452l.mo64080a(eventBatchWriter, C6533f.this.m28450r(this.f34451k), enumC27078c);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m28452a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.f$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final g f34453d = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Last known exit reason has no trace information attached, cannot report fatal ANR.";
        }
    }

    /* compiled from: DatadogLateCrashReporter.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: bh0.f$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f34454d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f34454d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error parsing source type from NDK crash event: " + this.f34454d;
        }
    }

    public C6533f(@NotNull InterfaceC32015a sdkCore, @NotNull InterfaceC75585j<C19435m, Object> rumEventDeserializer, @NotNull C8195b androidTraceParser) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(rumEventDeserializer, "rumEventDeserializer");
        Intrinsics.checkNotNullParameter(androidTraceParser, "androidTraceParser");
        this.sdkCore = sdkCore;
        this.rumEventDeserializer = rumEventDeserializer;
        this.androidTraceParser = androidTraceParser;
    }

    @Override // bh0.InterfaceC6535h
    /* renamed from: a */
    public void mo28441a(@NotNull Map<?, ?> event, @NotNull InterfaceC27076a<Object> rumWriter) {
        ViewEvent viewEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(rumWriter, "rumWriter");
        InterfaceC21724d feature = this.sdkCore.getFeature("rum");
        if (feature == null) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, d.f34442d, null, false, null, 56, null);
            return;
        }
        Object obj = event.get("sourceType");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = event.get("timestamp");
        Long l14 = obj2 instanceof Long ? (Long) obj2 : null;
        Object obj3 = event.get("timeSinceAppStartMs");
        Long l15 = obj3 instanceof Long ? (Long) obj3 : null;
        Object obj4 = event.get("signalName");
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = event.get("stacktrace");
        String str3 = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = event.get(GrowthMobileProviderImpl.MESSAGE);
        String str4 = obj6 instanceof String ? (String) obj6 : null;
        Object obj7 = event.get("lastViewEvent");
        C19435m c19435m = obj7 instanceof C19435m ? (C19435m) obj7 : null;
        if (c19435m != null) {
            Object objMo28426a = this.rumEventDeserializer.mo28426a(c19435m);
            viewEvent = objMo28426a instanceof ViewEvent ? (ViewEvent) objMo28426a : null;
        } else {
            viewEvent = null;
        }
        if (l14 == null || str2 == null || str3 == null || str4 == null || viewEvent == null) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, e.f34443d, null, false, null, 56, null);
        } else {
            InterfaceC21724d.a.m63809a(feature, false, new f(str, str4, l14, l15, str3, str2, viewEvent, rumWriter), 1, null);
        }
    }

    @Override // bh0.InterfaceC6535h
    /* renamed from: b */
    public void mo28442b(@NotNull ApplicationExitInfo anrExitInfo, @NotNull C19435m lastRumViewEventJson, @NotNull InterfaceC27076a<Object> rumWriter) {
        Intrinsics.checkNotNullParameter(anrExitInfo, "anrExitInfo");
        Intrinsics.checkNotNullParameter(lastRumViewEventJson, "lastRumViewEventJson");
        Intrinsics.checkNotNullParameter(rumWriter, "rumWriter");
        Object objMo28426a = this.rumEventDeserializer.mo28426a(lastRumViewEventJson);
        ViewEvent viewEvent = objMo28426a instanceof ViewEvent ? (ViewEvent) objMo28426a : null;
        if (viewEvent == null) {
            return;
        }
        if (anrExitInfo.getTimestamp() > viewEvent.getDate()) {
            InterfaceC21724d feature = this.sdkCore.getFeature("rum");
            if (feature == null) {
                InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, b.f34437d, null, false, null, 56, null);
            } else {
                InterfaceC21724d.a.m63809a(feature, false, new c(viewEvent, this, anrExitInfo, rumWriter), 1, null);
            }
        }
    }

    /* renamed from: k */
    public final ThreadDump m28443k(List<ThreadDump> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ThreadDump) next).getName(), CommunicationCenterScreenKt.MAIN_DESTINATION)) {
                break;
            }
        }
        return (ThreadDump) next;
    }

    /* renamed from: l */
    public final String m28444l(DatadogContext datadogContext) {
        Map<String, Object> mapM123590j = datadogContext.m33341e().get("rum");
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        Object obj = mapM123590j.get("session_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: m */
    public final float m28445m(ViewEvent viewEvent) {
        Number sessionSampleRate;
        ViewEvent.Configuration configuration = viewEvent.getDd().getConfiguration();
        if (configuration == null || (sessionSampleRate = configuration.getSessionSampleRate()) == null) {
            return 0.0f;
        }
        return sessionSampleRate.floatValue();
    }

    /* renamed from: n */
    public final boolean m28446n(ViewEvent viewEvent) {
        return System.currentTimeMillis() - viewEvent.getDate() < f34433e;
    }

    /* renamed from: o */
    public final List<ThreadDump> m28447o(ApplicationExitInfo anrExitInfo) throws IOException {
        InputStream traceInputStream = anrExitInfo.getTraceInputStream();
        if (traceInputStream != null) {
            return this.androidTraceParser.m33553c(traceInputStream);
        }
        InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, g.f34453d, null, false, null, 56, null);
        return C41063f.m123527n();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final vh0.ErrorEvent m28448p(cf0.DatadogContext r47, vh0.ErrorEvent.n0 r48, vh0.ErrorEvent.e r49, java.lang.String r50, long r51, java.lang.Long r53, java.lang.String r54, java.lang.String r55, java.util.List<kf0.ThreadDump> r56, vh0.ViewEvent r57) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bh0.C6533f.m28448p(cf0.a, vh0.b$n0, vh0.b$e, java.lang.String, long, java.lang.Long, java.lang.String, java.lang.String, java.util.List, vh0.e):vh0.b");
    }

    /* renamed from: q */
    public final ErrorEvent.n0 m28449q(ErrorEvent.n0.Companion companion, String str) {
        if (str == null) {
            return ErrorEvent.n0.NDK;
        }
        try {
            return ErrorEvent.n0.INSTANCE.m244127a(str);
        } catch (NoSuchElementException e14) {
            InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, new h(str), e14, false, null, 48, null);
            return ErrorEvent.n0.NDK;
        }
    }

    /* renamed from: r */
    public final ViewEvent m28450r(ViewEvent lastViewEvent) {
        ViewEvent.Crash crash;
        ViewEvent.Crash crash2 = lastViewEvent.getView().getCrash();
        if (crash2 == null || (crash = crash2.m244499a(crash2.getCount() + 1)) == null) {
            crash = new ViewEvent.Crash(1L);
        }
        ViewEvent.Crash crash3 = crash;
        ViewEvent.ViewEventView view = lastViewEvent.getView();
        return ViewEvent.m244410b(lastViewEvent, 0L, null, null, null, null, null, null, null, view.m244439a((2013265919 & 1) != 0 ? view.id : null, (2013265919 & 2) != 0 ? view.referrer : null, (2013265919 & 4) != 0 ? view.url : null, (2013265919 & 8) != 0 ? view.name : null, (2013265919 & 16) != 0 ? view.loadingTime : null, (2013265919 & 32) != 0 ? view.networkSettledTime : null, (2013265919 & 64) != 0 ? view.interactionToNextViewTime : null, (2013265919 & 128) != 0 ? view.loadingType : null, (2013265919 & 256) != 0 ? view.timeSpent : 0L, (2013265919 & 512) != 0 ? view.firstContentfulPaint : null, (2013265919 & 1024) != 0 ? view.largestContentfulPaint : null, (2013265919 & 2048) != 0 ? view.largestContentfulPaintTargetSelector : null, (2013265919 & 4096) != 0 ? view.firstInputDelay : null, (2013265919 & Segment.SIZE) != 0 ? view.firstInputTime : null, (2013265919 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? view.firstInputTargetSelector : null, (2013265919 & 32768) != 0 ? view.interactionToNextPaint : null, (2013265919 & 65536) != 0 ? view.interactionToNextPaintTime : null, (2013265919 & 131072) != 0 ? view.interactionToNextPaintTargetSelector : null, (2013265919 & 262144) != 0 ? view.cumulativeLayoutShift : null, (2013265919 & 524288) != 0 ? view.cumulativeLayoutShiftTime : null, (2013265919 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? view.cumulativeLayoutShiftTargetSelector : null, (2013265919 & 2097152) != 0 ? view.domComplete : null, (2013265919 & 4194304) != 0 ? view.domContentLoaded : null, (2013265919 & 8388608) != 0 ? view.domInteractive : null, (2013265919 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? view.loadEvent : null, (2013265919 & 33554432) != 0 ? view.firstByte : null, (2013265919 & 67108864) != 0 ? view.customTimings : null, (2013265919 & 134217728) != 0 ? view.isActive : Boolean.FALSE, (2013265919 & 268435456) != 0 ? view.isSlowRendered : null, (2013265919 & 536870912) != 0 ? view.action : null, (2013265919 & 1073741824) != 0 ? view.error : null, (2013265919 & Integer.MIN_VALUE) != 0 ? view.crash : crash3, (262143 & 1) != 0 ? view.longTask : null, (262143 & 2) != 0 ? view.frozenFrame : null, (262143 & 4) != 0 ? view.slowFrames : null, (262143 & 8) != 0 ? view.resource : null, (262143 & 16) != 0 ? view.frustration : null, (262143 & 32) != 0 ? view.inForegroundPeriods : null, (262143 & 64) != 0 ? view.memoryAverage : null, (262143 & 128) != 0 ? view.memoryMax : null, (262143 & 256) != 0 ? view.cpuTicksCount : null, (262143 & 512) != 0 ? view.cpuTicksPerSecond : null, (262143 & 1024) != 0 ? view.refreshRateAverage : null, (262143 & 2048) != 0 ? view.refreshRateMin : null, (262143 & 4096) != 0 ? view.slowFramesRate : null, (262143 & Segment.SIZE) != 0 ? view.freezeRate : null, (262143 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? view.flutterBuildTime : null, (262143 & 32768) != 0 ? view.flutterRasterTime : null, (262143 & 65536) != 0 ? view.jsRefreshRate : null, (262143 & 131072) != 0 ? view.performance : null), null, null, null, null, null, null, null, null, ViewEvent.Dd.m244513b(lastViewEvent.getDd(), null, null, null, lastViewEvent.getDd().getDocumentVersion() + 1, null, null, null, 119, null), null, null, null, null, 4062975, null);
    }

    public /* synthetic */ C6533f(InterfaceC32015a interfaceC32015a, InterfaceC75585j interfaceC75585j, C8195b c8195b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC32015a, (i14 & 2) != 0 ? new C24751b(interfaceC32015a.getInternalLogger()) : interfaceC75585j, (i14 & 4) != 0 ? new C8195b(interfaceC32015a.getInternalLogger()) : c8195b);
    }
}
