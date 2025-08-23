package ai0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.JsonParseException;
import gg0.C29925c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TelemetryErrorEvent.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b3\b\u0086\b\u0018\u0000 V2\u00020\u0001:\u000b\u001c*.157;?CGKB\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b6\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010U\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\bS\u0010/\u001a\u0004\bT\u0010\u001f¨\u0006W"}, m122960d2 = {"Lai0/c;", "", "Lai0/c$d;", "dd", "", "date", "", "service", "Lai0/c$i;", "source", "version", "Lai0/c$b;", "application", "Lai0/c$h;", "session", "Lai0/c$k;", "view", "Lai0/c$a;", "action", "", "effectiveSampleRate", "", "experimentalFeatures", "Lai0/c$j;", "telemetry", "<init>", "(Lai0/c$d;JLjava/lang/String;Lai0/c$i;Ljava/lang/String;Lai0/c$b;Lai0/c$h;Lai0/c$k;Lai0/c$a;Ljava/lang/Number;Ljava/util/List;Lai0/c$j;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lai0/c$d;", "getDd", "()Lai0/c$d;", "b", "J", "getDate", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getService", "d", "Lai0/c$i;", "getSource", "()Lai0/c$i;", "e", "getVersion", PhoneLaunchActivity.TAG, "Lai0/c$b;", "getApplication", "()Lai0/c$b;", "g", "Lai0/c$h;", "getSession", "()Lai0/c$h;", "h", "Lai0/c$k;", "getView", "()Lai0/c$k;", "i", "Lai0/c$a;", "getAction", "()Lai0/c$a;", "j", "Ljava/lang/Number;", "getEffectiveSampleRate", "()Ljava/lang/Number;", "k", "Ljava/util/List;", "getExperimentalFeatures", "()Ljava/util/List;", "l", "Lai0/c$j;", "getTelemetry", "()Lai0/c$j;", "m", "getType", "type", "n", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ai0.c, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TelemetryErrorEvent {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final d dd;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long date;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String service;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final i source;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String version;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Application application;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Session session;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final View view;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Number effectiveSampleRate;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<String> experimentalFeatures;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final Telemetry telemetry;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String type;

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/c$a;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$a$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Action m3277a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new Action(id4);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Action", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Action", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Action", e16);
                }
            }

            public Companion() {
            }
        }

        public Action(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3276a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && Intrinsics.m123810e(this.id, ((Action) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(id=" + this.id + ")";
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/c$b;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$b, reason: from toString */
    public static final /* data */ class Application {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$b$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$b;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Application m3279a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new Application(id4);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Application", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Application", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Application", e16);
                }
            }

            public Companion() {
            }
        }

        public Application(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3278a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Application) && Intrinsics.m123810e(this.id, ((Application) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Application(id=" + this.id + ")";
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$c;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ai0.c$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final TelemetryErrorEvent m3280a(@NotNull C19435m jsonObject) throws JsonParseException {
            ArrayList arrayList;
            C19430h c19430hM53955j;
            C19435m c19435mM53956k;
            C19435m c19435mM53956k2;
            C19435m c19435mM53956k3;
            C19435m c19435mM53956k4;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                C19435m it = jsonObject.m53965D("_dd").m53956k();
                d.Companion companion = d.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                d dVarM3282a = companion.m3282a(it);
                String strMo53949o = jsonObject.m53965D("type").mo53949o();
                long jMo53947m = jsonObject.m53965D("date").mo53947m();
                String service = jsonObject.m53965D("service").mo53949o();
                i.Companion companion2 = i.INSTANCE;
                String strMo53949o2 = jsonObject.m53965D("source").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o2, "jsonObject.get(\"source\").asString");
                i iVarM3294a = companion2.m3294a(strMo53949o2);
                String version = jsonObject.m53965D("version").mo53949o();
                AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("application");
                Application applicationM3279a = (abstractC19433kM53965D == null || (c19435mM53956k4 = abstractC19433kM53965D.m53956k()) == null) ? null : Application.INSTANCE.m3279a(c19435mM53956k4);
                AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("session");
                Session sessionM3290a = (abstractC19433kM53965D2 == null || (c19435mM53956k3 = abstractC19433kM53965D2.m53956k()) == null) ? null : Session.INSTANCE.m3290a(c19435mM53956k3);
                AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("view");
                View viewM3300a = (abstractC19433kM53965D3 == null || (c19435mM53956k2 = abstractC19433kM53965D3.m53956k()) == null) ? null : View.INSTANCE.m3300a(c19435mM53956k2);
                AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("action");
                Action actionM3277a = (abstractC19433kM53965D4 == null || (c19435mM53956k = abstractC19433kM53965D4.m53956k()) == null) ? null : Action.INSTANCE.m3277a(c19435mM53956k);
                AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("effective_sample_rate");
                Number numberMo53948n = abstractC19433kM53965D5 != null ? abstractC19433kM53965D5.mo53948n() : null;
                AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("experimental_features");
                if (abstractC19433kM53965D6 == null || (c19430hM53955j = abstractC19433kM53965D6.m53955j()) == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(c19430hM53955j.size());
                    for (Iterator<AbstractC19433k> it4 = c19430hM53955j.iterator(); it4.hasNext(); it4 = it4) {
                        arrayList2.add(it4.next().mo53949o());
                    }
                    arrayList = arrayList2;
                }
                C19435m it5 = jsonObject.m53965D("telemetry").m53956k();
                Telemetry.Companion companion3 = Telemetry.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it5, "it");
                Telemetry telemetryM3297a = companion3.m3297a(it5);
                if (!Intrinsics.m123810e(strMo53949o, "telemetry")) {
                    throw new IllegalStateException("Check failed.");
                }
                Intrinsics.checkNotNullExpressionValue(service, "service");
                Intrinsics.checkNotNullExpressionValue(version, "version");
                return new TelemetryErrorEvent(dVarM3282a, jMo53947m, service, iVarM3294a, version, applicationM3279a, sessionM3290a, viewM3300a, actionM3277a, numberMo53948n, arrayList, telemetryM3297a);
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type TelemetryErrorEvent", e14);
            } catch (NullPointerException e15) {
                throw new JsonParseException("Unable to parse json into type TelemetryErrorEvent", e15);
            } catch (NumberFormatException e16) {
                throw new JsonParseException("Unable to parse json into type TelemetryErrorEvent", e16);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m122960d2 = {"Lai0/c$d;", "", "<init>", "()V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "J", "getFormatVersion", "()J", "formatVersion", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$d */
    public static final class d {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        public final long formatVersion = 2;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$d$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final d m3282a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    if (jsonObject.m53965D("format_version").mo53947m() == 2) {
                        return new d();
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Dd", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Dd", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Dd", e16);
                }
            }

            public Companion() {
            }
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3281a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("format_version", Long.valueOf(this.formatVersion));
            return c19435m;
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lai0/c$e;", "", "", "architecture", "brand", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getArchitecture", "b", "getBrand", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getModel", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$e, reason: from toString */
    public static final /* data */ class Device {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String architecture;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String brand;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String model;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$e$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$e;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$e$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Device m3284a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("architecture");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("brand");
                    String strMo53949o2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("model");
                    return new Device(strMo53949o, strMo53949o2, abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Device", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Device", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Device", e16);
                }
            }

            public Companion() {
            }
        }

        public Device() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3283a() {
            C19435m c19435m = new C19435m();
            String str = this.architecture;
            if (str != null) {
                c19435m.m53962A("architecture", str);
            }
            String str2 = this.brand;
            if (str2 != null) {
                c19435m.m53962A("brand", str2);
            }
            String str3 = this.model;
            if (str3 != null) {
                c19435m.m53962A("model", str3);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Device)) {
                return false;
            }
            Device device = (Device) other;
            return Intrinsics.m123810e(this.architecture, device.architecture) && Intrinsics.m123810e(this.brand, device.brand) && Intrinsics.m123810e(this.model, device.model);
        }

        public int hashCode() {
            String str = this.architecture;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.brand;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.model;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Device(architecture=" + this.architecture + ", brand=" + this.brand + ", model=" + this.model + ")";
        }

        public Device(String str, String str2, String str3) {
            this.architecture = str;
            this.brand = str2;
            this.model = str3;
        }

        public /* synthetic */ Device(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\bB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lai0/c$f;", "", "", "stack", "kind", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStack", "b", "getKind", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$f, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String stack;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String kind;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$f$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$f;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$f$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Error m3286a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("stack");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("kind");
                    return new Error(strMo53949o, abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Error", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Error", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Error", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Error() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3285a() {
            C19435m c19435m = new C19435m();
            String str = this.stack;
            if (str != null) {
                c19435m.m53962A("stack", str);
            }
            String str2 = this.kind;
            if (str2 != null) {
                c19435m.m53962A("kind", str2);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.stack, error.stack) && Intrinsics.m123810e(this.kind, error.kind);
        }

        public int hashCode() {
            String str = this.stack;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.kind;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Error(stack=" + this.stack + ", kind=" + this.kind + ")";
        }

        public Error(String str, String str2) {
            this.stack = str;
            this.kind = str2;
        }

        public /* synthetic */ Error(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lai0/c$g;", "", "", "build", "name", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBuild", "b", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getVersion", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$g, reason: from toString */
    public static final /* data */ class Os {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String build;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String version;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$g$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$g;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$g$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Os m3288a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("build");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("version");
                    return new Os(strMo53949o, strMo53949o2, abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Os", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Os", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Os", e16);
                }
            }

            public Companion() {
            }
        }

        public Os() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3287a() {
            C19435m c19435m = new C19435m();
            String str = this.build;
            if (str != null) {
                c19435m.m53962A("build", str);
            }
            String str2 = this.name;
            if (str2 != null) {
                c19435m.m53962A("name", str2);
            }
            String str3 = this.version;
            if (str3 != null) {
                c19435m.m53962A("version", str3);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Os)) {
                return false;
            }
            Os os4 = (Os) other;
            return Intrinsics.m123810e(this.build, os4.build) && Intrinsics.m123810e(this.name, os4.name) && Intrinsics.m123810e(this.version, os4.version);
        }

        public int hashCode() {
            String str = this.build;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.version;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Os(build=" + this.build + ", name=" + this.name + ", version=" + this.version + ")";
        }

        public Os(String str, String str2, String str3) {
            this.build = str;
            this.name = str2;
            this.version = str3;
        }

        public /* synthetic */ Os(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/c$h;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$h, reason: from toString */
    public static final /* data */ class Session {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$h$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$h;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$h$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Session m3290a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new Session(id4);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Session", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Session", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Session", e16);
                }
            }

            public Companion() {
            }
        }

        public Session(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3289a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Session) && Intrinsics.m123810e(this.id, ((Session) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Session(id=" + this.id + ")";
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lai0/c$i;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$i */
    public enum i {
        ANDROID("android"),
        IOS("ios"),
        BROWSER("browser"),
        FLUTTER("flutter"),
        REACT_NATIVE("react-native"),
        UNITY("unity"),
        KOTLIN_MULTIPLATFORM("kotlin-multiplatform");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$i$a;", "", "<init>", "()V", "", "jsonString", "Lai0/c$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lai0/c$i;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ai0.c$i$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final i m3294a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (i iVar : i.values()) {
                    if (Intrinsics.m123810e(iVar.jsonValue, jsonString)) {
                        return iVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        i(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m3293i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u0000 22\u00020\u0001:\u0001\u001aBK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u0012R\u001a\u00101\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b0\u0010\u0012¨\u00063"}, m122960d2 = {"Lai0/c$j;", "", "Lai0/c$e;", "device", "Lai0/c$g;", "os", "", GrowthMobileProviderImpl.MESSAGE, "Lai0/c$f;", "error", "", "additionalProperties", "<init>", "(Lai0/c$e;Lai0/c$g;Ljava/lang/String;Lai0/c$f;Ljava/util/Map;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lai0/c$e;", "getDevice", "()Lai0/c$e;", "Lai0/c$g;", "getOs", "()Lai0/c$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getMessage", "d", "Lai0/c$f;", "getError", "()Lai0/c$f;", "e", "Ljava/util/Map;", "getAdditionalProperties", "()Ljava/util/Map;", PhoneLaunchActivity.TAG, "getType", "type", "g", "getStatus", "status", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ai0.c$j, reason: from toString */
    public static final /* data */ class Telemetry {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: i */
        @NotNull
        public static final String[] f5310i = {"device", "os", "type", "status", GrowthMobileProviderImpl.MESSAGE, "error"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Device device;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Os os;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String message;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Error error;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final String type;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final String status;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lai0/c$j$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$j;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$j$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Telemetry m3297a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                C19435m c19435mM53956k3;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("device");
                    Error errorM3286a = null;
                    Device deviceM3284a = (abstractC19433kM53965D == null || (c19435mM53956k3 = abstractC19433kM53965D.m53956k()) == null) ? null : Device.INSTANCE.m3284a(c19435mM53956k3);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("os");
                    Os osM3288a = (abstractC19433kM53965D2 == null || (c19435mM53956k2 = abstractC19433kM53965D2.m53956k()) == null) ? null : Os.INSTANCE.m3288a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("type");
                    String strMo53949o = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    String strMo53949o2 = jsonObject.m53965D("status").mo53949o();
                    String message = jsonObject.m53965D(GrowthMobileProviderImpl.MESSAGE).mo53949o();
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("error");
                    if (abstractC19433kM53965D4 != null && (c19435mM53956k = abstractC19433kM53965D4.m53956k()) != null) {
                        errorM3286a = Error.INSTANCE.m3286a(c19435mM53956k);
                    }
                    String str = strMo53949o;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        if (!ArraysKt___ArraysKt.m123221O(m3298b(), entry.getKey())) {
                            String key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                            linkedHashMap.put(key, entry.getValue());
                        }
                    }
                    if (str != null && !Intrinsics.m123810e(str, "log")) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!Intrinsics.m123810e(strMo53949o2, "error")) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Error error = errorM3286a;
                    Intrinsics.checkNotNullExpressionValue(message, "message");
                    return new Telemetry(deviceM3284a, osM3288a, message, error, linkedHashMap);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Telemetry", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Telemetry", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Telemetry", e16);
                }
            }

            @NotNull
            /* renamed from: b */
            public final String[] m3298b() {
                return Telemetry.f5310i;
            }

            public Companion() {
            }
        }

        public Telemetry(Device device, Os os4, @NotNull String message, Error error, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            this.device = device;
            this.os = os4;
            this.message = message;
            this.error = error;
            this.additionalProperties = additionalProperties;
            this.type = "log";
            this.status = "error";
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3296b() {
            C19435m c19435m = new C19435m();
            Device device = this.device;
            if (device != null) {
                c19435m.m53972u("device", device.m3283a());
            }
            Os os4 = this.os;
            if (os4 != null) {
                c19435m.m53972u("os", os4.m3287a());
            }
            c19435m.m53962A("type", this.type);
            c19435m.m53962A("status", this.status);
            c19435m.m53962A(GrowthMobileProviderImpl.MESSAGE, this.message);
            Error error = this.error;
            if (error != null) {
                c19435m.m53972u("error", error.m3285a());
            }
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f5310i, key)) {
                    c19435m.m53972u(key, C29925c.f111649a.m89291b(value));
                }
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Telemetry)) {
                return false;
            }
            Telemetry telemetry = (Telemetry) other;
            return Intrinsics.m123810e(this.device, telemetry.device) && Intrinsics.m123810e(this.os, telemetry.os) && Intrinsics.m123810e(this.message, telemetry.message) && Intrinsics.m123810e(this.error, telemetry.error) && Intrinsics.m123810e(this.additionalProperties, telemetry.additionalProperties);
        }

        public int hashCode() {
            Device device = this.device;
            int iHashCode = (device == null ? 0 : device.hashCode()) * 31;
            Os os4 = this.os;
            int iHashCode2 = (((iHashCode + (os4 == null ? 0 : os4.hashCode())) * 31) + this.message.hashCode()) * 31;
            Error error = this.error;
            return ((iHashCode2 + (error != null ? error.hashCode() : 0)) * 31) + this.additionalProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Telemetry(device=" + this.device + ", os=" + this.os + ", message=" + this.message + ", error=" + this.error + ", additionalProperties=" + this.additionalProperties + ")";
        }
    }

    /* compiled from: TelemetryErrorEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/c$k;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.c$k, reason: from toString */
    public static final /* data */ class View {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: TelemetryErrorEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/c$k$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lai0/c$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lai0/c$k;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: ai0.c$k$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final View m3300a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new View(id4);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type View", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type View", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type View", e16);
                }
            }

            public Companion() {
            }
        }

        public View(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3299a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof View) && Intrinsics.m123810e(this.id, ((View) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "View(id=" + this.id + ")";
        }
    }

    public TelemetryErrorEvent(@NotNull d dd4, long j14, @NotNull String service, @NotNull i source, @NotNull String version, Application application, Session session, View view, Action action, Number number, List<String> list, @NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(dd4, "dd");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.dd = dd4;
        this.date = j14;
        this.service = service;
        this.source = source;
        this.version = version;
        this.application = application;
        this.session = session;
        this.view = view;
        this.action = action;
        this.effectiveSampleRate = number;
        this.experimentalFeatures = list;
        this.telemetry = telemetry;
        this.type = "telemetry";
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC19433k m3275a() {
        C19435m c19435m = new C19435m();
        c19435m.m53972u("_dd", this.dd.m3281a());
        c19435m.m53962A("type", this.type);
        c19435m.m53975y("date", Long.valueOf(this.date));
        c19435m.m53962A("service", this.service);
        c19435m.m53972u("source", this.source.m3293i());
        c19435m.m53962A("version", this.version);
        Application application = this.application;
        if (application != null) {
            c19435m.m53972u("application", application.m3278a());
        }
        Session session = this.session;
        if (session != null) {
            c19435m.m53972u("session", session.m3289a());
        }
        View view = this.view;
        if (view != null) {
            c19435m.m53972u("view", view.m3299a());
        }
        Action action = this.action;
        if (action != null) {
            c19435m.m53972u("action", action.m3276a());
        }
        Number number = this.effectiveSampleRate;
        if (number != null) {
            c19435m.m53975y("effective_sample_rate", number);
        }
        List<String> list = this.experimentalFeatures;
        if (list != null) {
            C19430h c19430h = new C19430h(list.size());
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                c19430h.m53952w((String) it.next());
            }
            c19435m.m53972u("experimental_features", c19430h);
        }
        c19435m.m53972u("telemetry", this.telemetry.m3296b());
        return c19435m;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryErrorEvent)) {
            return false;
        }
        TelemetryErrorEvent telemetryErrorEvent = (TelemetryErrorEvent) other;
        return Intrinsics.m123810e(this.dd, telemetryErrorEvent.dd) && this.date == telemetryErrorEvent.date && Intrinsics.m123810e(this.service, telemetryErrorEvent.service) && this.source == telemetryErrorEvent.source && Intrinsics.m123810e(this.version, telemetryErrorEvent.version) && Intrinsics.m123810e(this.application, telemetryErrorEvent.application) && Intrinsics.m123810e(this.session, telemetryErrorEvent.session) && Intrinsics.m123810e(this.view, telemetryErrorEvent.view) && Intrinsics.m123810e(this.action, telemetryErrorEvent.action) && Intrinsics.m123810e(this.effectiveSampleRate, telemetryErrorEvent.effectiveSampleRate) && Intrinsics.m123810e(this.experimentalFeatures, telemetryErrorEvent.experimentalFeatures) && Intrinsics.m123810e(this.telemetry, telemetryErrorEvent.telemetry);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.dd.hashCode() * 31) + Long.hashCode(this.date)) * 31) + this.service.hashCode()) * 31) + this.source.hashCode()) * 31) + this.version.hashCode()) * 31;
        Application application = this.application;
        int iHashCode2 = (iHashCode + (application == null ? 0 : application.hashCode())) * 31;
        Session session = this.session;
        int iHashCode3 = (iHashCode2 + (session == null ? 0 : session.hashCode())) * 31;
        View view = this.view;
        int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
        Action action = this.action;
        int iHashCode5 = (iHashCode4 + (action == null ? 0 : action.hashCode())) * 31;
        Number number = this.effectiveSampleRate;
        int iHashCode6 = (iHashCode5 + (number == null ? 0 : number.hashCode())) * 31;
        List<String> list = this.experimentalFeatures;
        return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.telemetry.hashCode();
    }

    @NotNull
    public String toString() {
        return "TelemetryErrorEvent(dd=" + this.dd + ", date=" + this.date + ", service=" + this.service + ", source=" + this.source + ", version=" + this.version + ", application=" + this.application + ", session=" + this.session + ", view=" + this.view + ", action=" + this.action + ", effectiveSampleRate=" + this.effectiveSampleRate + ", experimentalFeatures=" + this.experimentalFeatures + ", telemetry=" + this.telemetry + ")";
    }

    public /* synthetic */ TelemetryErrorEvent(d dVar, long j14, String str, i iVar, String str2, Application application, Session session, View view, Action action, Number number, List list, Telemetry telemetry, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, j14, str, iVar, str2, (i14 & 32) != 0 ? null : application, (i14 & 64) != 0 ? null : session, (i14 & 128) != 0 ? null : view, (i14 & 256) != 0 ? null : action, (i14 & 512) != 0 ? null : number, (i14 & 1024) != 0 ? null : list, telemetry);
    }
}
