package ai0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import gg0.C29925c;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TelemetryConfigurationEvent.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b7\b\u0086\b\u0018\u0000 V2\u00020\u0001:\u0012\u001c*.157;?CGKOSVWXYZB\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b6\u0010\u001fR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010U\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\bS\u0010/\u001a\u0004\bT\u0010\u001f¨\u0006["}, m122960d2 = {"Lai0/a;", "", "Lai0/a$e;", "dd", "", "date", "", "service", "Lai0/a$l;", "source", "version", "Lai0/a$b;", "application", "Lai0/a$j;", "session", "Lai0/a$q;", "view", "Lai0/a$a;", "action", "", "effectiveSampleRate", "", "experimentalFeatures", "Lai0/a$m;", "telemetry", "<init>", "(Lai0/a$e;JLjava/lang/String;Lai0/a$l;Ljava/lang/String;Lai0/a$b;Lai0/a$j;Lai0/a$q;Lai0/a$a;Ljava/lang/Number;Ljava/util/List;Lai0/a$m;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lai0/a$e;", "getDd", "()Lai0/a$e;", "b", "J", "getDate", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getService", "d", "Lai0/a$l;", "getSource", "()Lai0/a$l;", "e", "getVersion", PhoneLaunchActivity.TAG, "Lai0/a$b;", "getApplication", "()Lai0/a$b;", "g", "Lai0/a$j;", "getSession", "()Lai0/a$j;", "h", "Lai0/a$q;", "getView", "()Lai0/a$q;", "i", "Lai0/a$a;", "getAction", "()Lai0/a$a;", "j", "Ljava/lang/Number;", "getEffectiveSampleRate", "()Ljava/lang/Number;", "k", "Ljava/util/List;", "getExperimentalFeatures", "()Ljava/util/List;", "l", "Lai0/a$m;", "getTelemetry", "()Lai0/a$m;", "m", "getType", "type", "n", "o", "p", "q", "r", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ai0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TelemetryConfigurationEvent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final e dd;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long date;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String service;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final l source;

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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/a$a;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Action(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3225a() {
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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/a$b;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$b, reason: from toString */
    public static final /* data */ class Application {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Application(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3226a() {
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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0003\bØ\u0001\b\u0086\b\u0018\u0000 ¹\u00022\u00020\u0001:\u0001^BÍ\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010$\u0012\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010$\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010$\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010$\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b[\u0010\\J\r\u0010^\u001a\u00020]¢\u0006\u0004\b^\u0010_J\u0010\u0010`\u001a\u00020 HÖ\u0001¢\u0006\u0004\b`\u0010aJ\u0010\u0010c\u001a\u00020bHÖ\u0001¢\u0006\u0004\bc\u0010dJ\u001a\u0010f\u001a\u00020\u000f2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bf\u0010gR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b^\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bk\u0010h\u001a\u0004\bl\u0010jR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010jR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bo\u0010h\u001a\u0004\bp\u0010jR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u0010h\u001a\u0004\br\u0010jR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\by\u0010h\u001a\u0004\bz\u0010jR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b{\u0010h\u001a\u0004\b|\u0010jR%\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b}\u0010h\u001a\u0004\b~\u0010j\"\u0005\b\u007f\u0010\u0080\u0001R\u001d\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u0086\u0001\u001a\u0006\b\u008c\u0001\u0010\u0088\u0001\"\u0006\b\u008d\u0001\u0010\u008a\u0001R*\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u0086\u0001\u001a\u0006\b\u008f\u0001\u0010\u0088\u0001\"\u0006\b\u0090\u0001\u0010\u008a\u0001R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0086\u0001\u001a\u0006\b\u0092\u0001\u0010\u0088\u0001R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0086\u0001\u001a\u0006\b\u0094\u0001\u0010\u0088\u0001R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0086\u0001\u001a\u0006\b\u0096\u0001\u0010\u0088\u0001R*\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0086\u0001\u001a\u0006\b\u0098\u0001\u0010\u0088\u0001\"\u0006\b\u0099\u0001\u0010\u008a\u0001R*\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0086\u0001\u001a\u0006\b\u009b\u0001\u0010\u0088\u0001\"\u0006\b\u009c\u0001\u0010\u008a\u0001R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0086\u0001\u001a\u0006\b\u009e\u0001\u0010\u0088\u0001R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0086\u0001\u001a\u0006\b \u0001\u0010\u0088\u0001R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u0086\u0001\u001a\u0006\b¢\u0001\u0010\u0088\u0001R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010\u0086\u0001\u001a\u0006\b¤\u0001\u0010\u0088\u0001R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0086\u0001\u001a\u0006\bª\u0001\u0010\u0088\u0001R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b«\u0001\u0010\u0086\u0001\u001a\u0006\b¬\u0001\u0010\u0088\u0001R\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\u000f\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0005\b¯\u0001\u0010aR\u001d\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b°\u0001\u0010\u0086\u0001\u001a\u0006\b±\u0001\u0010\u0088\u0001R\u001d\u0010#\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010\u0086\u0001\u001a\u0006\b³\u0001\u0010\u0088\u0001R#\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R)\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¸\u0001\u0010®\u0001\u001a\u0005\b¹\u0001\u0010a\"\u0006\bº\u0001\u0010»\u0001R)\u0010(\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¼\u0001\u0010®\u0001\u001a\u0005\b½\u0001\u0010a\"\u0006\b¾\u0001\u0010»\u0001R)\u0010)\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¿\u0001\u0010®\u0001\u001a\u0005\bÀ\u0001\u0010a\"\u0006\bÁ\u0001\u0010»\u0001R)\u0010*\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÂ\u0001\u0010®\u0001\u001a\u0005\bÃ\u0001\u0010a\"\u0006\bÄ\u0001\u0010»\u0001R*\u0010+\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÅ\u0001\u0010\u0086\u0001\u001a\u0006\bÆ\u0001\u0010\u0088\u0001\"\u0006\bÇ\u0001\u0010\u008a\u0001R\u001d\u0010,\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010\u0086\u0001\u001a\u0006\bÉ\u0001\u0010\u0088\u0001R\u001d\u0010-\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010\u0086\u0001\u001a\u0006\bË\u0001\u0010\u0088\u0001R\u001d\u0010.\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bÌ\u0001\u0010\u0086\u0001\u001a\u0006\bÍ\u0001\u0010\u0088\u0001R*\u0010/\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010\u0086\u0001\u001a\u0006\bÏ\u0001\u0010\u0088\u0001\"\u0006\bÐ\u0001\u0010\u008a\u0001R*\u00100\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010\u0086\u0001\u001a\u0006\bÒ\u0001\u0010\u0088\u0001\"\u0006\bÓ\u0001\u0010\u008a\u0001R*\u00101\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010\u0086\u0001\u001a\u0006\bÕ\u0001\u0010\u0088\u0001\"\u0006\bÖ\u0001\u0010\u008a\u0001R*\u00102\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010\u0086\u0001\u001a\u0006\bØ\u0001\u0010\u0088\u0001\"\u0006\bÙ\u0001\u0010\u008a\u0001R\u001d\u00103\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bÚ\u0001\u0010\u0086\u0001\u001a\u0006\bÛ\u0001\u0010\u0088\u0001R\u001b\u00104\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bÜ\u0001\u0010h\u001a\u0005\bÝ\u0001\u0010jR#\u00105\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010$8\u0006¢\u0006\u0010\n\u0006\bÞ\u0001\u0010µ\u0001\u001a\u0006\bß\u0001\u0010·\u0001R#\u00106\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010$8\u0006¢\u0006\u0010\n\u0006\bà\u0001\u0010µ\u0001\u001a\u0006\bá\u0001\u0010·\u0001R\u001d\u00107\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bâ\u0001\u0010\u0086\u0001\u001a\u0006\bã\u0001\u0010\u0088\u0001R\u001d\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\u0010\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R*\u0010:\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bè\u0001\u0010\u0086\u0001\u001a\u0006\bé\u0001\u0010\u0088\u0001\"\u0006\bê\u0001\u0010\u008a\u0001R(\u0010;\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bë\u0001\u0010h\u001a\u0005\bì\u0001\u0010j\"\u0006\bí\u0001\u0010\u0080\u0001R*\u0010<\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010\u0086\u0001\u001a\u0006\bï\u0001\u0010\u0088\u0001\"\u0006\bð\u0001\u0010\u008a\u0001R*\u0010=\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bñ\u0001\u0010\u0086\u0001\u001a\u0006\bò\u0001\u0010\u0088\u0001\"\u0006\bó\u0001\u0010\u008a\u0001R\u001d\u0010>\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\bô\u0001\u0010\u0086\u0001\u001a\u0006\bõ\u0001\u0010\u0088\u0001R*\u0010?\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bö\u0001\u0010\u0086\u0001\u001a\u0006\b÷\u0001\u0010\u0088\u0001\"\u0006\bø\u0001\u0010\u008a\u0001R*\u0010@\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bù\u0001\u0010\u0086\u0001\u001a\u0006\bú\u0001\u0010\u0088\u0001\"\u0006\bû\u0001\u0010\u008a\u0001R*\u0010A\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bü\u0001\u0010\u0086\u0001\u001a\u0006\bý\u0001\u0010\u0088\u0001\"\u0006\bþ\u0001\u0010\u008a\u0001R*\u0010B\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÿ\u0001\u0010\u0086\u0001\u001a\u0006\b\u0080\u0002\u0010\u0088\u0001\"\u0006\b\u0081\u0002\u0010\u008a\u0001R*\u0010C\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010\u0086\u0001\u001a\u0006\b\u0083\u0002\u0010\u0088\u0001\"\u0006\b\u0084\u0002\u0010\u008a\u0001R)\u0010D\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0085\u0002\u0010®\u0001\u001a\u0005\b\u0086\u0002\u0010a\"\u0006\b\u0087\u0002\u0010»\u0001R*\u0010E\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0002\u0010\u0086\u0001\u001a\u0006\b\u0089\u0002\u0010\u0088\u0001\"\u0006\b\u008a\u0002\u0010\u008a\u0001R\u001b\u0010F\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0002\u0010h\u001a\u0005\b\u008c\u0002\u0010jR\u001b\u0010G\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u008d\u0002\u0010h\u001a\u0005\b\u008e\u0002\u0010jR\u001b\u0010H\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u008f\u0002\u0010h\u001a\u0005\b\u0090\u0002\u0010jR\u001d\u0010I\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0010\n\u0006\b\u0091\u0002\u0010\u0086\u0001\u001a\u0006\b\u0092\u0002\u0010\u0088\u0001R)\u0010J\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0093\u0002\u0010®\u0001\u001a\u0005\b\u0094\u0002\u0010a\"\u0006\b\u0095\u0002\u0010»\u0001R)\u0010K\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0096\u0002\u0010®\u0001\u001a\u0005\b\u0097\u0002\u0010a\"\u0006\b\u0098\u0002\u0010»\u0001R)\u0010L\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0099\u0002\u0010®\u0001\u001a\u0005\b\u009a\u0002\u0010a\"\u0006\b\u009b\u0002\u0010»\u0001R)\u0010M\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009c\u0002\u0010®\u0001\u001a\u0005\b\u009d\u0002\u0010a\"\u0006\b\u009e\u0002\u0010»\u0001R\u001b\u0010N\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u009f\u0002\u0010h\u001a\u0005\b \u0002\u0010jR*\u0010O\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0002\u0010\u0086\u0001\u001a\u0006\b¢\u0002\u0010\u0088\u0001\"\u0006\b£\u0002\u0010\u008a\u0001R)\u0010P\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¤\u0002\u0010®\u0001\u001a\u0005\b¥\u0002\u0010a\"\u0006\b¦\u0002\u0010»\u0001R)\u0010Q\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b§\u0002\u0010®\u0001\u001a\u0005\b¨\u0002\u0010a\"\u0006\b©\u0002\u0010»\u0001R*\u0010R\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0002\u0010\u0086\u0001\u001a\u0006\b«\u0002\u0010\u0088\u0001\"\u0006\b¬\u0002\u0010\u008a\u0001R#\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010$8\u0006¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010µ\u0001\u001a\u0006\b®\u0002\u0010·\u0001R\u001c\u0010U\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000f\n\u0006\b¯\u0002\u0010\u0086\u0001\u001a\u0005\bU\u0010\u0088\u0001R\u001b\u0010V\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b°\u0002\u0010h\u001a\u0005\b±\u0002\u0010jR\u001b\u0010W\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b²\u0002\u0010h\u001a\u0005\b³\u0002\u0010jR#\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010$8\u0006¢\u0006\u0010\n\u0006\b´\u0002\u0010µ\u0001\u001a\u0006\bµ\u0002\u0010·\u0001R*\u0010Z\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¶\u0002\u0010\u0086\u0001\u001a\u0006\b·\u0002\u0010\u0088\u0001\"\u0006\b¸\u0002\u0010\u008a\u0001¨\u0006º\u0002"}, m122960d2 = {"Lai0/a$d;", "", "", "sessionSampleRate", "telemetrySampleRate", "telemetryConfigurationSampleRate", "telemetryUsageSampleRate", "traceSampleRate", "Lai0/a$n;", "traceContextInjection", "premiumSampleRate", "replaySampleRate", "sessionReplaySampleRate", "Lai0/a$p;", "trackingConsent", "", "startSessionReplayRecordingManually", "startRecordingImmediately", "useProxy", "useBeforeSend", "silentMultipleInit", "trackSessionAcrossSubdomains", "trackResources", "trackLongTask", "useCrossSiteSessionCookie", "usePartitionedCrossSiteSessionCookie", "useSecureSessionCookie", "allowFallbackToLocalStorage", "Lai0/a$k;", "sessionPersistence", "storeContextsAcrossPages", "allowUntrustedEvents", "", "actionNameAttribute", "useAllowedTracingOrigins", "useAllowedTracingUrls", "", "Lai0/a$i;", "selectedTracingPropagators", "defaultPrivacyLevel", "textAndInputPrivacyLevel", "imagePrivacyLevel", "touchPrivacyLevel", "enablePrivacyForActionName", "useExcludedActivityUrls", "useWorkerUrl", "compressIntakeRequests", "trackFrustrations", "trackViewsManually", "trackInteractions", "trackUserInteractions", "forwardErrorsToLogs", "numberOfDisplays", "forwardConsoleLogs", "forwardReports", "useLocalEncryption", "Lai0/a$r;", "viewTrackingStrategy", "trackBackgroundEvents", "mobileVitalsUpdatePeriod", "trackErrors", "trackNetworkRequests", "useTracing", "trackNativeViews", "trackNativeErrors", "trackNativeLongTasks", "trackCrossPlatformLongTasks", "useFirstPartyHosts", "initializationType", "trackFlutterPerformance", "batchSize", "batchUploadFrequency", "batchProcessingLevel", "backgroundTasksEnabled", "reactVersion", "reactNativeVersion", "dartVersion", "unityVersion", "appHangThreshold", "usePciIntake", "tracerApi", "tracerApiVersion", "sendLogsAfterSessionExpiration", "Lai0/a$h;", "plugins", "isMainProcess", "invTimeThresholdMs", "tnsTimeThresholdMs", "Lai0/a$o;", "trackFeatureFlagsForEvents", "trackAnonymousUser", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lai0/a$n;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lai0/a$p;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lai0/a$k;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lai0/a$r;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getSessionSampleRate", "()Ljava/lang/Long;", "b", "getTelemetrySampleRate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTelemetryConfigurationSampleRate", "d", "getTelemetryUsageSampleRate", "e", "getTraceSampleRate", PhoneLaunchActivity.TAG, "Lai0/a$n;", "getTraceContextInjection", "()Lai0/a$n;", "setTraceContextInjection", "(Lai0/a$n;)V", "g", "getPremiumSampleRate", "h", "getReplaySampleRate", "i", "getSessionReplaySampleRate", "setSessionReplaySampleRate", "(Ljava/lang/Long;)V", "j", "Lai0/a$p;", "getTrackingConsent", "()Lai0/a$p;", "k", "Ljava/lang/Boolean;", "getStartSessionReplayRecordingManually", "()Ljava/lang/Boolean;", "setStartSessionReplayRecordingManually", "(Ljava/lang/Boolean;)V", "l", "getStartRecordingImmediately", "setStartRecordingImmediately", "m", "getUseProxy", "setUseProxy", "n", "getUseBeforeSend", "o", "getSilentMultipleInit", "p", "getTrackSessionAcrossSubdomains", "q", "getTrackResources", "setTrackResources", "r", "getTrackLongTask", "setTrackLongTask", "s", "getUseCrossSiteSessionCookie", "t", "getUsePartitionedCrossSiteSessionCookie", "u", "getUseSecureSessionCookie", Defaults.ABLY_VERSION_PARAM, "getAllowFallbackToLocalStorage", "w", "Lai0/a$k;", "getSessionPersistence", "()Lai0/a$k;", "x", "getStoreContextsAcrossPages", "y", "getAllowUntrustedEvents", "z", "Ljava/lang/String;", "getActionNameAttribute", "A", "getUseAllowedTracingOrigins", "B", "getUseAllowedTracingUrls", "C", "Ljava/util/List;", "getSelectedTracingPropagators", "()Ljava/util/List;", "D", "getDefaultPrivacyLevel", "setDefaultPrivacyLevel", "(Ljava/lang/String;)V", "E", "getTextAndInputPrivacyLevel", "setTextAndInputPrivacyLevel", "F", "getImagePrivacyLevel", "setImagePrivacyLevel", "G", "getTouchPrivacyLevel", "setTouchPrivacyLevel", "H", "getEnablePrivacyForActionName", "setEnablePrivacyForActionName", "I", "getUseExcludedActivityUrls", "J", "getUseWorkerUrl", "K", "getCompressIntakeRequests", "L", "getTrackFrustrations", "setTrackFrustrations", "M", "getTrackViewsManually", "setTrackViewsManually", "N", "getTrackInteractions", "setTrackInteractions", "O", "getTrackUserInteractions", "setTrackUserInteractions", "P", "getForwardErrorsToLogs", "Q", "getNumberOfDisplays", "R", "getForwardConsoleLogs", "S", "getForwardReports", "T", "getUseLocalEncryption", "U", "Lai0/a$r;", "getViewTrackingStrategy", "()Lai0/a$r;", "V", "getTrackBackgroundEvents", "setTrackBackgroundEvents", "W", "getMobileVitalsUpdatePeriod", "setMobileVitalsUpdatePeriod", "X", "getTrackErrors", "setTrackErrors", "Y", "getTrackNetworkRequests", "setTrackNetworkRequests", "Z", "getUseTracing", "a0", "getTrackNativeViews", "setTrackNativeViews", "b0", "getTrackNativeErrors", "setTrackNativeErrors", "c0", "getTrackNativeLongTasks", "setTrackNativeLongTasks", "d0", "getTrackCrossPlatformLongTasks", "setTrackCrossPlatformLongTasks", "e0", "getUseFirstPartyHosts", "setUseFirstPartyHosts", "f0", "getInitializationType", "setInitializationType", "g0", "getTrackFlutterPerformance", "setTrackFlutterPerformance", "h0", "getBatchSize", "i0", "getBatchUploadFrequency", "j0", "getBatchProcessingLevel", "k0", "getBackgroundTasksEnabled", "l0", "getReactVersion", "setReactVersion", "m0", "getReactNativeVersion", "setReactNativeVersion", "n0", "getDartVersion", "setDartVersion", "o0", "getUnityVersion", "setUnityVersion", "p0", "getAppHangThreshold", "q0", "getUsePciIntake", "setUsePciIntake", "r0", "getTracerApi", "setTracerApi", "s0", "getTracerApiVersion", "setTracerApiVersion", "t0", "getSendLogsAfterSessionExpiration", "setSendLogsAfterSessionExpiration", "u0", "getPlugins", "v0", "w0", "getInvTimeThresholdMs", "x0", "getTnsTimeThresholdMs", "y0", "getTrackFeatureFlagsForEvents", "z0", "getTrackAnonymousUser", "setTrackAnonymousUser", "A0", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ai0.a$d, reason: from toString */
    public static final /* data */ class Configuration {

        /* renamed from: A, reason: from kotlin metadata and from toString */
        public final Boolean useAllowedTracingOrigins;

        /* renamed from: B, reason: from kotlin metadata and from toString */
        public final Boolean useAllowedTracingUrls;

        /* renamed from: C, reason: from kotlin metadata and from toString */
        public final List<i> selectedTracingPropagators;

        /* renamed from: D, reason: from kotlin metadata and from toString */
        public String defaultPrivacyLevel;

        /* renamed from: E, reason: from kotlin metadata and from toString */
        public String textAndInputPrivacyLevel;

        /* renamed from: F, reason: from kotlin metadata and from toString */
        public String imagePrivacyLevel;

        /* renamed from: G, reason: from kotlin metadata and from toString */
        public String touchPrivacyLevel;

        /* renamed from: H, reason: from kotlin metadata and from toString */
        public Boolean enablePrivacyForActionName;

        /* renamed from: I, reason: from kotlin metadata and from toString */
        public final Boolean useExcludedActivityUrls;

        /* renamed from: J, reason: from kotlin metadata and from toString */
        public final Boolean useWorkerUrl;

        /* renamed from: K, reason: from kotlin metadata and from toString */
        public final Boolean compressIntakeRequests;

        /* renamed from: L, reason: from kotlin metadata and from toString */
        public Boolean trackFrustrations;

        /* renamed from: M, reason: from kotlin metadata and from toString */
        public Boolean trackViewsManually;

        /* renamed from: N, reason: from kotlin metadata and from toString */
        public Boolean trackInteractions;

        /* renamed from: O, reason: from kotlin metadata and from toString */
        public Boolean trackUserInteractions;

        /* renamed from: P, reason: from kotlin metadata and from toString */
        public final Boolean forwardErrorsToLogs;

        /* renamed from: Q, reason: from kotlin metadata and from toString */
        public final Long numberOfDisplays;

        /* renamed from: R, reason: from kotlin metadata and from toString */
        public final List<String> forwardConsoleLogs;

        /* renamed from: S, reason: from kotlin metadata and from toString */
        public final List<String> forwardReports;

        /* renamed from: T, reason: from kotlin metadata and from toString */
        public final Boolean useLocalEncryption;

        /* renamed from: U, reason: from kotlin metadata and from toString */
        public final r viewTrackingStrategy;

        /* renamed from: V, reason: from kotlin metadata and from toString */
        public Boolean trackBackgroundEvents;

        /* renamed from: W, reason: from kotlin metadata and from toString */
        public Long mobileVitalsUpdatePeriod;

        /* renamed from: X, reason: from kotlin metadata and from toString */
        public Boolean trackErrors;

        /* renamed from: Y, reason: from kotlin metadata and from toString */
        public Boolean trackNetworkRequests;

        /* renamed from: Z, reason: from kotlin metadata and from toString */
        public final Boolean useTracing;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Long sessionSampleRate;

        /* renamed from: a0, reason: from kotlin metadata and from toString */
        public Boolean trackNativeViews;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long telemetrySampleRate;

        /* renamed from: b0, reason: from kotlin metadata and from toString */
        public Boolean trackNativeErrors;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Long telemetryConfigurationSampleRate;

        /* renamed from: c0, reason: from kotlin metadata and from toString */
        public Boolean trackNativeLongTasks;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Long telemetryUsageSampleRate;

        /* renamed from: d0, reason: from kotlin metadata and from toString */
        public Boolean trackCrossPlatformLongTasks;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Long traceSampleRate;

        /* renamed from: e0, reason: from kotlin metadata and from toString */
        public Boolean useFirstPartyHosts;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public n traceContextInjection;

        /* renamed from: f0, reason: from kotlin metadata and from toString */
        public String initializationType;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Long premiumSampleRate;

        /* renamed from: g0, reason: from kotlin metadata and from toString */
        public Boolean trackFlutterPerformance;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Long replaySampleRate;

        /* renamed from: h0, reason: from kotlin metadata and from toString */
        public final Long batchSize;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public Long sessionReplaySampleRate;

        /* renamed from: i0, reason: from kotlin metadata and from toString */
        public final Long batchUploadFrequency;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final p trackingConsent;

        /* renamed from: j0, reason: from kotlin metadata and from toString */
        public final Long batchProcessingLevel;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public Boolean startSessionReplayRecordingManually;

        /* renamed from: k0, reason: from kotlin metadata and from toString */
        public final Boolean backgroundTasksEnabled;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public Boolean startRecordingImmediately;

        /* renamed from: l0, reason: from kotlin metadata and from toString */
        public String reactVersion;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public Boolean useProxy;

        /* renamed from: m0, reason: from kotlin metadata and from toString */
        public String reactNativeVersion;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final Boolean useBeforeSend;

        /* renamed from: n0, reason: from kotlin metadata and from toString */
        public String dartVersion;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final Boolean silentMultipleInit;

        /* renamed from: o0, reason: from kotlin metadata and from toString */
        public String unityVersion;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final Boolean trackSessionAcrossSubdomains;

        /* renamed from: p0, reason: from kotlin metadata and from toString */
        public final Long appHangThreshold;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public Boolean trackResources;

        /* renamed from: q0, reason: from kotlin metadata and from toString */
        public Boolean usePciIntake;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public Boolean trackLongTask;

        /* renamed from: r0, reason: from kotlin metadata and from toString */
        public String tracerApi;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final Boolean useCrossSiteSessionCookie;

        /* renamed from: s0, reason: from kotlin metadata and from toString */
        public String tracerApiVersion;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final Boolean usePartitionedCrossSiteSessionCookie;

        /* renamed from: t0, reason: from kotlin metadata and from toString */
        public Boolean sendLogsAfterSessionExpiration;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final Boolean useSecureSessionCookie;

        /* renamed from: u0, reason: from kotlin metadata and from toString */
        public final List<Plugin> plugins;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final Boolean allowFallbackToLocalStorage;

        /* renamed from: v0, reason: from kotlin metadata and from toString */
        public final Boolean isMainProcess;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        public final k sessionPersistence;

        /* renamed from: w0, reason: from kotlin metadata and from toString */
        public final Long invTimeThresholdMs;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        public final Boolean storeContextsAcrossPages;

        /* renamed from: x0, reason: from kotlin metadata and from toString */
        public final Long tnsTimeThresholdMs;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        public final Boolean allowUntrustedEvents;

        /* renamed from: y0, reason: from kotlin metadata and from toString */
        public final List<o> trackFeatureFlagsForEvents;

        /* renamed from: z, reason: from kotlin metadata and from toString */
        public final String actionNameAttribute;

        /* renamed from: z0, reason: from kotlin metadata and from toString */
        public Boolean trackAnonymousUser;

        public Configuration() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, 16383, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3227a() {
            C19435m c19435m = new C19435m();
            Long l14 = this.sessionSampleRate;
            if (l14 != null) {
                c19435m.m53975y("session_sample_rate", Long.valueOf(l14.longValue()));
                Unit unit = Unit.f159932a;
            }
            Long l15 = this.telemetrySampleRate;
            if (l15 != null) {
                c19435m.m53975y("telemetry_sample_rate", Long.valueOf(l15.longValue()));
                Unit unit2 = Unit.f159932a;
            }
            Long l16 = this.telemetryConfigurationSampleRate;
            if (l16 != null) {
                c19435m.m53975y("telemetry_configuration_sample_rate", Long.valueOf(l16.longValue()));
                Unit unit3 = Unit.f159932a;
            }
            Long l17 = this.telemetryUsageSampleRate;
            if (l17 != null) {
                c19435m.m53975y("telemetry_usage_sample_rate", Long.valueOf(l17.longValue()));
                Unit unit4 = Unit.f159932a;
            }
            Long l18 = this.traceSampleRate;
            if (l18 != null) {
                c19435m.m53975y("trace_sample_rate", Long.valueOf(l18.longValue()));
                Unit unit5 = Unit.f159932a;
            }
            n nVar = this.traceContextInjection;
            if (nVar != null) {
                c19435m.m53972u("trace_context_injection", nVar.m3243b());
                Unit unit6 = Unit.f159932a;
            }
            Long l19 = this.premiumSampleRate;
            if (l19 != null) {
                c19435m.m53975y("premium_sample_rate", Long.valueOf(l19.longValue()));
                Unit unit7 = Unit.f159932a;
            }
            Long l24 = this.replaySampleRate;
            if (l24 != null) {
                c19435m.m53975y("replay_sample_rate", Long.valueOf(l24.longValue()));
                Unit unit8 = Unit.f159932a;
            }
            Long l25 = this.sessionReplaySampleRate;
            if (l25 != null) {
                c19435m.m53975y("session_replay_sample_rate", Long.valueOf(l25.longValue()));
                Unit unit9 = Unit.f159932a;
            }
            p pVar = this.trackingConsent;
            if (pVar != null) {
                c19435m.m53972u("tracking_consent", pVar.m3247b());
                Unit unit10 = Unit.f159932a;
            }
            Boolean bool = this.startSessionReplayRecordingManually;
            if (bool != null) {
                c19435m.m53973v("start_session_replay_recording_manually", bool);
                Unit unit11 = Unit.f159932a;
            }
            Boolean bool2 = this.startRecordingImmediately;
            if (bool2 != null) {
                c19435m.m53973v("start_recording_immediately", bool2);
                Unit unit12 = Unit.f159932a;
            }
            Boolean bool3 = this.useProxy;
            if (bool3 != null) {
                c19435m.m53973v("use_proxy", bool3);
                Unit unit13 = Unit.f159932a;
            }
            Boolean bool4 = this.useBeforeSend;
            if (bool4 != null) {
                c19435m.m53973v("use_before_send", bool4);
                Unit unit14 = Unit.f159932a;
            }
            Boolean bool5 = this.silentMultipleInit;
            if (bool5 != null) {
                c19435m.m53973v("silent_multiple_init", bool5);
                Unit unit15 = Unit.f159932a;
            }
            Boolean bool6 = this.trackSessionAcrossSubdomains;
            if (bool6 != null) {
                c19435m.m53973v("track_session_across_subdomains", bool6);
                Unit unit16 = Unit.f159932a;
            }
            Boolean bool7 = this.trackResources;
            if (bool7 != null) {
                c19435m.m53973v("track_resources", bool7);
                Unit unit17 = Unit.f159932a;
            }
            Boolean bool8 = this.trackLongTask;
            if (bool8 != null) {
                c19435m.m53973v("track_long_task", bool8);
                Unit unit18 = Unit.f159932a;
            }
            Boolean bool9 = this.useCrossSiteSessionCookie;
            if (bool9 != null) {
                c19435m.m53973v("use_cross_site_session_cookie", bool9);
                Unit unit19 = Unit.f159932a;
            }
            Boolean bool10 = this.usePartitionedCrossSiteSessionCookie;
            if (bool10 != null) {
                c19435m.m53973v("use_partitioned_cross_site_session_cookie", bool10);
                Unit unit20 = Unit.f159932a;
            }
            Boolean bool11 = this.useSecureSessionCookie;
            if (bool11 != null) {
                c19435m.m53973v("use_secure_session_cookie", bool11);
                Unit unit21 = Unit.f159932a;
            }
            Boolean bool12 = this.allowFallbackToLocalStorage;
            if (bool12 != null) {
                c19435m.m53973v("allow_fallback_to_local_storage", bool12);
                Unit unit22 = Unit.f159932a;
            }
            k kVar = this.sessionPersistence;
            if (kVar != null) {
                c19435m.m53972u("session_persistence", kVar.m3236b());
                Unit unit23 = Unit.f159932a;
            }
            Boolean bool13 = this.storeContextsAcrossPages;
            if (bool13 != null) {
                c19435m.m53973v("store_contexts_across_pages", bool13);
                Unit unit24 = Unit.f159932a;
            }
            Boolean bool14 = this.allowUntrustedEvents;
            if (bool14 != null) {
                c19435m.m53973v("allow_untrusted_events", bool14);
                Unit unit25 = Unit.f159932a;
            }
            String str = this.actionNameAttribute;
            if (str != null) {
                c19435m.m53962A("action_name_attribute", str);
                Unit unit26 = Unit.f159932a;
            }
            Boolean bool15 = this.useAllowedTracingOrigins;
            if (bool15 != null) {
                c19435m.m53973v("use_allowed_tracing_origins", bool15);
                Unit unit27 = Unit.f159932a;
            }
            Boolean bool16 = this.useAllowedTracingUrls;
            if (bool16 != null) {
                c19435m.m53973v("use_allowed_tracing_urls", bool16);
                Unit unit28 = Unit.f159932a;
            }
            List<i> list = this.selectedTracingPropagators;
            if (list != null) {
                C19430h c19430h = new C19430h(list.size());
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(((i) it.next()).m3233b());
                }
                c19435m.m53972u("selected_tracing_propagators", c19430h);
                Unit unit29 = Unit.f159932a;
            }
            String str2 = this.defaultPrivacyLevel;
            if (str2 != null) {
                c19435m.m53962A("default_privacy_level", str2);
                Unit unit30 = Unit.f159932a;
            }
            String str3 = this.textAndInputPrivacyLevel;
            if (str3 != null) {
                c19435m.m53962A("text_and_input_privacy_level", str3);
                Unit unit31 = Unit.f159932a;
            }
            String str4 = this.imagePrivacyLevel;
            if (str4 != null) {
                c19435m.m53962A("image_privacy_level", str4);
                Unit unit32 = Unit.f159932a;
            }
            String str5 = this.touchPrivacyLevel;
            if (str5 != null) {
                c19435m.m53962A("touch_privacy_level", str5);
                Unit unit33 = Unit.f159932a;
            }
            Boolean bool17 = this.enablePrivacyForActionName;
            if (bool17 != null) {
                c19435m.m53973v("enable_privacy_for_action_name", bool17);
                Unit unit34 = Unit.f159932a;
            }
            Boolean bool18 = this.useExcludedActivityUrls;
            if (bool18 != null) {
                c19435m.m53973v("use_excluded_activity_urls", bool18);
                Unit unit35 = Unit.f159932a;
            }
            Boolean bool19 = this.useWorkerUrl;
            if (bool19 != null) {
                c19435m.m53973v("use_worker_url", bool19);
                Unit unit36 = Unit.f159932a;
            }
            Boolean bool20 = this.compressIntakeRequests;
            if (bool20 != null) {
                c19435m.m53973v("compress_intake_requests", bool20);
                Unit unit37 = Unit.f159932a;
            }
            Boolean bool21 = this.trackFrustrations;
            if (bool21 != null) {
                c19435m.m53973v("track_frustrations", bool21);
                Unit unit38 = Unit.f159932a;
            }
            Boolean bool22 = this.trackViewsManually;
            if (bool22 != null) {
                c19435m.m53973v("track_views_manually", bool22);
                Unit unit39 = Unit.f159932a;
            }
            Boolean bool23 = this.trackInteractions;
            if (bool23 != null) {
                c19435m.m53973v("track_interactions", bool23);
                Unit unit40 = Unit.f159932a;
            }
            Boolean bool24 = this.trackUserInteractions;
            if (bool24 != null) {
                c19435m.m53973v("track_user_interactions", bool24);
                Unit unit41 = Unit.f159932a;
            }
            Boolean bool25 = this.forwardErrorsToLogs;
            if (bool25 != null) {
                c19435m.m53973v("forward_errors_to_logs", bool25);
                Unit unit42 = Unit.f159932a;
            }
            Long l26 = this.numberOfDisplays;
            if (l26 != null) {
                c19435m.m53975y("number_of_displays", Long.valueOf(l26.longValue()));
                Unit unit43 = Unit.f159932a;
            }
            List<String> list2 = this.forwardConsoleLogs;
            if (list2 != null) {
                C19430h c19430h2 = new C19430h(list2.size());
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    c19430h2.m53952w((String) it4.next());
                }
                c19435m.m53972u("forward_console_logs", c19430h2);
                Unit unit44 = Unit.f159932a;
            }
            List<String> list3 = this.forwardReports;
            if (list3 != null) {
                C19430h c19430h3 = new C19430h(list3.size());
                Iterator<T> it5 = list3.iterator();
                while (it5.hasNext()) {
                    c19430h3.m53952w((String) it5.next());
                }
                c19435m.m53972u("forward_reports", c19430h3);
                Unit unit45 = Unit.f159932a;
            }
            Boolean bool26 = this.useLocalEncryption;
            if (bool26 != null) {
                c19435m.m53973v("use_local_encryption", bool26);
                Unit unit46 = Unit.f159932a;
            }
            r rVar = this.viewTrackingStrategy;
            if (rVar != null) {
                c19435m.m53972u("view_tracking_strategy", rVar.m3250b());
                Unit unit47 = Unit.f159932a;
            }
            Boolean bool27 = this.trackBackgroundEvents;
            if (bool27 != null) {
                c19435m.m53973v("track_background_events", bool27);
                Unit unit48 = Unit.f159932a;
            }
            Long l27 = this.mobileVitalsUpdatePeriod;
            if (l27 != null) {
                c19435m.m53975y("mobile_vitals_update_period", Long.valueOf(l27.longValue()));
                Unit unit49 = Unit.f159932a;
            }
            Boolean bool28 = this.trackErrors;
            if (bool28 != null) {
                c19435m.m53973v("track_errors", bool28);
                Unit unit50 = Unit.f159932a;
            }
            Boolean bool29 = this.trackNetworkRequests;
            if (bool29 != null) {
                c19435m.m53973v("track_network_requests", bool29);
                Unit unit51 = Unit.f159932a;
            }
            Boolean bool30 = this.useTracing;
            if (bool30 != null) {
                c19435m.m53973v("use_tracing", bool30);
                Unit unit52 = Unit.f159932a;
            }
            Boolean bool31 = this.trackNativeViews;
            if (bool31 != null) {
                c19435m.m53973v("track_native_views", bool31);
                Unit unit53 = Unit.f159932a;
            }
            Boolean bool32 = this.trackNativeErrors;
            if (bool32 != null) {
                c19435m.m53973v("track_native_errors", bool32);
                Unit unit54 = Unit.f159932a;
            }
            Boolean bool33 = this.trackNativeLongTasks;
            if (bool33 != null) {
                c19435m.m53973v("track_native_long_tasks", bool33);
                Unit unit55 = Unit.f159932a;
            }
            Boolean bool34 = this.trackCrossPlatformLongTasks;
            if (bool34 != null) {
                c19435m.m53973v("track_cross_platform_long_tasks", bool34);
                Unit unit56 = Unit.f159932a;
            }
            Boolean bool35 = this.useFirstPartyHosts;
            if (bool35 != null) {
                c19435m.m53973v("use_first_party_hosts", bool35);
                Unit unit57 = Unit.f159932a;
            }
            String str6 = this.initializationType;
            if (str6 != null) {
                c19435m.m53962A("initialization_type", str6);
                Unit unit58 = Unit.f159932a;
            }
            Boolean bool36 = this.trackFlutterPerformance;
            if (bool36 != null) {
                c19435m.m53973v("track_flutter_performance", bool36);
                Unit unit59 = Unit.f159932a;
            }
            Long l28 = this.batchSize;
            if (l28 != null) {
                c19435m.m53975y("batch_size", Long.valueOf(l28.longValue()));
                Unit unit60 = Unit.f159932a;
            }
            Long l29 = this.batchUploadFrequency;
            if (l29 != null) {
                c19435m.m53975y("batch_upload_frequency", Long.valueOf(l29.longValue()));
                Unit unit61 = Unit.f159932a;
            }
            Long l34 = this.batchProcessingLevel;
            if (l34 != null) {
                c19435m.m53975y("batch_processing_level", Long.valueOf(l34.longValue()));
                Unit unit62 = Unit.f159932a;
            }
            Boolean bool37 = this.backgroundTasksEnabled;
            if (bool37 != null) {
                c19435m.m53973v("background_tasks_enabled", bool37);
                Unit unit63 = Unit.f159932a;
            }
            String str7 = this.reactVersion;
            if (str7 != null) {
                c19435m.m53962A("react_version", str7);
                Unit unit64 = Unit.f159932a;
            }
            String str8 = this.reactNativeVersion;
            if (str8 != null) {
                c19435m.m53962A("react_native_version", str8);
                Unit unit65 = Unit.f159932a;
            }
            String str9 = this.dartVersion;
            if (str9 != null) {
                c19435m.m53962A("dart_version", str9);
                Unit unit66 = Unit.f159932a;
            }
            String str10 = this.unityVersion;
            if (str10 != null) {
                c19435m.m53962A("unity_version", str10);
                Unit unit67 = Unit.f159932a;
            }
            Long l35 = this.appHangThreshold;
            if (l35 != null) {
                c19435m.m53975y("app_hang_threshold", Long.valueOf(l35.longValue()));
                Unit unit68 = Unit.f159932a;
            }
            Boolean bool38 = this.usePciIntake;
            if (bool38 != null) {
                c19435m.m53973v("use_pci_intake", bool38);
                Unit unit69 = Unit.f159932a;
            }
            String str11 = this.tracerApi;
            if (str11 != null) {
                c19435m.m53962A("tracer_api", str11);
                Unit unit70 = Unit.f159932a;
            }
            String str12 = this.tracerApiVersion;
            if (str12 != null) {
                c19435m.m53962A("tracer_api_version", str12);
                Unit unit71 = Unit.f159932a;
            }
            Boolean bool39 = this.sendLogsAfterSessionExpiration;
            if (bool39 != null) {
                c19435m.m53973v("send_logs_after_session_expiration", bool39);
                Unit unit72 = Unit.f159932a;
            }
            List<Plugin> list4 = this.plugins;
            if (list4 != null) {
                C19430h c19430h4 = new C19430h(list4.size());
                Iterator<T> it6 = list4.iterator();
                while (it6.hasNext()) {
                    c19430h4.m53950u(((Plugin) it6.next()).m3231a());
                }
                c19435m.m53972u("plugins", c19430h4);
                Unit unit73 = Unit.f159932a;
            }
            Boolean bool40 = this.isMainProcess;
            if (bool40 != null) {
                c19435m.m53973v("is_main_process", bool40);
                Unit unit74 = Unit.f159932a;
            }
            Long l36 = this.invTimeThresholdMs;
            if (l36 != null) {
                c19435m.m53975y("inv_time_threshold_ms", Long.valueOf(l36.longValue()));
                Unit unit75 = Unit.f159932a;
            }
            Long l37 = this.tnsTimeThresholdMs;
            if (l37 != null) {
                c19435m.m53975y("tns_time_threshold_ms", Long.valueOf(l37.longValue()));
                Unit unit76 = Unit.f159932a;
            }
            List<o> list5 = this.trackFeatureFlagsForEvents;
            if (list5 != null) {
                C19430h c19430h5 = new C19430h(list5.size());
                Iterator<T> it7 = list5.iterator();
                while (it7.hasNext()) {
                    c19430h5.m53950u(((o) it7.next()).m3245b());
                }
                c19435m.m53972u("track_feature_flags_for_events", c19430h5);
                Unit unit77 = Unit.f159932a;
            }
            Boolean bool41 = this.trackAnonymousUser;
            if (bool41 != null) {
                c19435m.m53973v("track_anonymous_user", bool41);
                Unit unit78 = Unit.f159932a;
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.m123810e(this.sessionSampleRate, configuration.sessionSampleRate) && Intrinsics.m123810e(this.telemetrySampleRate, configuration.telemetrySampleRate) && Intrinsics.m123810e(this.telemetryConfigurationSampleRate, configuration.telemetryConfigurationSampleRate) && Intrinsics.m123810e(this.telemetryUsageSampleRate, configuration.telemetryUsageSampleRate) && Intrinsics.m123810e(this.traceSampleRate, configuration.traceSampleRate) && this.traceContextInjection == configuration.traceContextInjection && Intrinsics.m123810e(this.premiumSampleRate, configuration.premiumSampleRate) && Intrinsics.m123810e(this.replaySampleRate, configuration.replaySampleRate) && Intrinsics.m123810e(this.sessionReplaySampleRate, configuration.sessionReplaySampleRate) && this.trackingConsent == configuration.trackingConsent && Intrinsics.m123810e(this.startSessionReplayRecordingManually, configuration.startSessionReplayRecordingManually) && Intrinsics.m123810e(this.startRecordingImmediately, configuration.startRecordingImmediately) && Intrinsics.m123810e(this.useProxy, configuration.useProxy) && Intrinsics.m123810e(this.useBeforeSend, configuration.useBeforeSend) && Intrinsics.m123810e(this.silentMultipleInit, configuration.silentMultipleInit) && Intrinsics.m123810e(this.trackSessionAcrossSubdomains, configuration.trackSessionAcrossSubdomains) && Intrinsics.m123810e(this.trackResources, configuration.trackResources) && Intrinsics.m123810e(this.trackLongTask, configuration.trackLongTask) && Intrinsics.m123810e(this.useCrossSiteSessionCookie, configuration.useCrossSiteSessionCookie) && Intrinsics.m123810e(this.usePartitionedCrossSiteSessionCookie, configuration.usePartitionedCrossSiteSessionCookie) && Intrinsics.m123810e(this.useSecureSessionCookie, configuration.useSecureSessionCookie) && Intrinsics.m123810e(this.allowFallbackToLocalStorage, configuration.allowFallbackToLocalStorage) && this.sessionPersistence == configuration.sessionPersistence && Intrinsics.m123810e(this.storeContextsAcrossPages, configuration.storeContextsAcrossPages) && Intrinsics.m123810e(this.allowUntrustedEvents, configuration.allowUntrustedEvents) && Intrinsics.m123810e(this.actionNameAttribute, configuration.actionNameAttribute) && Intrinsics.m123810e(this.useAllowedTracingOrigins, configuration.useAllowedTracingOrigins) && Intrinsics.m123810e(this.useAllowedTracingUrls, configuration.useAllowedTracingUrls) && Intrinsics.m123810e(this.selectedTracingPropagators, configuration.selectedTracingPropagators) && Intrinsics.m123810e(this.defaultPrivacyLevel, configuration.defaultPrivacyLevel) && Intrinsics.m123810e(this.textAndInputPrivacyLevel, configuration.textAndInputPrivacyLevel) && Intrinsics.m123810e(this.imagePrivacyLevel, configuration.imagePrivacyLevel) && Intrinsics.m123810e(this.touchPrivacyLevel, configuration.touchPrivacyLevel) && Intrinsics.m123810e(this.enablePrivacyForActionName, configuration.enablePrivacyForActionName) && Intrinsics.m123810e(this.useExcludedActivityUrls, configuration.useExcludedActivityUrls) && Intrinsics.m123810e(this.useWorkerUrl, configuration.useWorkerUrl) && Intrinsics.m123810e(this.compressIntakeRequests, configuration.compressIntakeRequests) && Intrinsics.m123810e(this.trackFrustrations, configuration.trackFrustrations) && Intrinsics.m123810e(this.trackViewsManually, configuration.trackViewsManually) && Intrinsics.m123810e(this.trackInteractions, configuration.trackInteractions) && Intrinsics.m123810e(this.trackUserInteractions, configuration.trackUserInteractions) && Intrinsics.m123810e(this.forwardErrorsToLogs, configuration.forwardErrorsToLogs) && Intrinsics.m123810e(this.numberOfDisplays, configuration.numberOfDisplays) && Intrinsics.m123810e(this.forwardConsoleLogs, configuration.forwardConsoleLogs) && Intrinsics.m123810e(this.forwardReports, configuration.forwardReports) && Intrinsics.m123810e(this.useLocalEncryption, configuration.useLocalEncryption) && this.viewTrackingStrategy == configuration.viewTrackingStrategy && Intrinsics.m123810e(this.trackBackgroundEvents, configuration.trackBackgroundEvents) && Intrinsics.m123810e(this.mobileVitalsUpdatePeriod, configuration.mobileVitalsUpdatePeriod) && Intrinsics.m123810e(this.trackErrors, configuration.trackErrors) && Intrinsics.m123810e(this.trackNetworkRequests, configuration.trackNetworkRequests) && Intrinsics.m123810e(this.useTracing, configuration.useTracing) && Intrinsics.m123810e(this.trackNativeViews, configuration.trackNativeViews) && Intrinsics.m123810e(this.trackNativeErrors, configuration.trackNativeErrors) && Intrinsics.m123810e(this.trackNativeLongTasks, configuration.trackNativeLongTasks) && Intrinsics.m123810e(this.trackCrossPlatformLongTasks, configuration.trackCrossPlatformLongTasks) && Intrinsics.m123810e(this.useFirstPartyHosts, configuration.useFirstPartyHosts) && Intrinsics.m123810e(this.initializationType, configuration.initializationType) && Intrinsics.m123810e(this.trackFlutterPerformance, configuration.trackFlutterPerformance) && Intrinsics.m123810e(this.batchSize, configuration.batchSize) && Intrinsics.m123810e(this.batchUploadFrequency, configuration.batchUploadFrequency) && Intrinsics.m123810e(this.batchProcessingLevel, configuration.batchProcessingLevel) && Intrinsics.m123810e(this.backgroundTasksEnabled, configuration.backgroundTasksEnabled) && Intrinsics.m123810e(this.reactVersion, configuration.reactVersion) && Intrinsics.m123810e(this.reactNativeVersion, configuration.reactNativeVersion) && Intrinsics.m123810e(this.dartVersion, configuration.dartVersion) && Intrinsics.m123810e(this.unityVersion, configuration.unityVersion) && Intrinsics.m123810e(this.appHangThreshold, configuration.appHangThreshold) && Intrinsics.m123810e(this.usePciIntake, configuration.usePciIntake) && Intrinsics.m123810e(this.tracerApi, configuration.tracerApi) && Intrinsics.m123810e(this.tracerApiVersion, configuration.tracerApiVersion) && Intrinsics.m123810e(this.sendLogsAfterSessionExpiration, configuration.sendLogsAfterSessionExpiration) && Intrinsics.m123810e(this.plugins, configuration.plugins) && Intrinsics.m123810e(this.isMainProcess, configuration.isMainProcess) && Intrinsics.m123810e(this.invTimeThresholdMs, configuration.invTimeThresholdMs) && Intrinsics.m123810e(this.tnsTimeThresholdMs, configuration.tnsTimeThresholdMs) && Intrinsics.m123810e(this.trackFeatureFlagsForEvents, configuration.trackFeatureFlagsForEvents) && Intrinsics.m123810e(this.trackAnonymousUser, configuration.trackAnonymousUser);
        }

        public int hashCode() {
            Long l14 = this.sessionSampleRate;
            int iHashCode = (l14 == null ? 0 : l14.hashCode()) * 31;
            Long l15 = this.telemetrySampleRate;
            int iHashCode2 = (iHashCode + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.telemetryConfigurationSampleRate;
            int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
            Long l17 = this.telemetryUsageSampleRate;
            int iHashCode4 = (iHashCode3 + (l17 == null ? 0 : l17.hashCode())) * 31;
            Long l18 = this.traceSampleRate;
            int iHashCode5 = (iHashCode4 + (l18 == null ? 0 : l18.hashCode())) * 31;
            n nVar = this.traceContextInjection;
            int iHashCode6 = (iHashCode5 + (nVar == null ? 0 : nVar.hashCode())) * 31;
            Long l19 = this.premiumSampleRate;
            int iHashCode7 = (iHashCode6 + (l19 == null ? 0 : l19.hashCode())) * 31;
            Long l24 = this.replaySampleRate;
            int iHashCode8 = (iHashCode7 + (l24 == null ? 0 : l24.hashCode())) * 31;
            Long l25 = this.sessionReplaySampleRate;
            int iHashCode9 = (iHashCode8 + (l25 == null ? 0 : l25.hashCode())) * 31;
            p pVar = this.trackingConsent;
            int iHashCode10 = (iHashCode9 + (pVar == null ? 0 : pVar.hashCode())) * 31;
            Boolean bool = this.startSessionReplayRecordingManually;
            int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.startRecordingImmediately;
            int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.useProxy;
            int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Boolean bool4 = this.useBeforeSend;
            int iHashCode14 = (iHashCode13 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.silentMultipleInit;
            int iHashCode15 = (iHashCode14 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            Boolean bool6 = this.trackSessionAcrossSubdomains;
            int iHashCode16 = (iHashCode15 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
            Boolean bool7 = this.trackResources;
            int iHashCode17 = (iHashCode16 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
            Boolean bool8 = this.trackLongTask;
            int iHashCode18 = (iHashCode17 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
            Boolean bool9 = this.useCrossSiteSessionCookie;
            int iHashCode19 = (iHashCode18 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
            Boolean bool10 = this.usePartitionedCrossSiteSessionCookie;
            int iHashCode20 = (iHashCode19 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
            Boolean bool11 = this.useSecureSessionCookie;
            int iHashCode21 = (iHashCode20 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
            Boolean bool12 = this.allowFallbackToLocalStorage;
            int iHashCode22 = (iHashCode21 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
            k kVar = this.sessionPersistence;
            int iHashCode23 = (iHashCode22 + (kVar == null ? 0 : kVar.hashCode())) * 31;
            Boolean bool13 = this.storeContextsAcrossPages;
            int iHashCode24 = (iHashCode23 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
            Boolean bool14 = this.allowUntrustedEvents;
            int iHashCode25 = (iHashCode24 + (bool14 == null ? 0 : bool14.hashCode())) * 31;
            String str = this.actionNameAttribute;
            int iHashCode26 = (iHashCode25 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool15 = this.useAllowedTracingOrigins;
            int iHashCode27 = (iHashCode26 + (bool15 == null ? 0 : bool15.hashCode())) * 31;
            Boolean bool16 = this.useAllowedTracingUrls;
            int iHashCode28 = (iHashCode27 + (bool16 == null ? 0 : bool16.hashCode())) * 31;
            List<i> list = this.selectedTracingPropagators;
            int iHashCode29 = (iHashCode28 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.defaultPrivacyLevel;
            int iHashCode30 = (iHashCode29 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAndInputPrivacyLevel;
            int iHashCode31 = (iHashCode30 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.imagePrivacyLevel;
            int iHashCode32 = (iHashCode31 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.touchPrivacyLevel;
            int iHashCode33 = (iHashCode32 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Boolean bool17 = this.enablePrivacyForActionName;
            int iHashCode34 = (iHashCode33 + (bool17 == null ? 0 : bool17.hashCode())) * 31;
            Boolean bool18 = this.useExcludedActivityUrls;
            int iHashCode35 = (iHashCode34 + (bool18 == null ? 0 : bool18.hashCode())) * 31;
            Boolean bool19 = this.useWorkerUrl;
            int iHashCode36 = (iHashCode35 + (bool19 == null ? 0 : bool19.hashCode())) * 31;
            Boolean bool20 = this.compressIntakeRequests;
            int iHashCode37 = (iHashCode36 + (bool20 == null ? 0 : bool20.hashCode())) * 31;
            Boolean bool21 = this.trackFrustrations;
            int iHashCode38 = (iHashCode37 + (bool21 == null ? 0 : bool21.hashCode())) * 31;
            Boolean bool22 = this.trackViewsManually;
            int iHashCode39 = (iHashCode38 + (bool22 == null ? 0 : bool22.hashCode())) * 31;
            Boolean bool23 = this.trackInteractions;
            int iHashCode40 = (iHashCode39 + (bool23 == null ? 0 : bool23.hashCode())) * 31;
            Boolean bool24 = this.trackUserInteractions;
            int iHashCode41 = (iHashCode40 + (bool24 == null ? 0 : bool24.hashCode())) * 31;
            Boolean bool25 = this.forwardErrorsToLogs;
            int iHashCode42 = (iHashCode41 + (bool25 == null ? 0 : bool25.hashCode())) * 31;
            Long l26 = this.numberOfDisplays;
            int iHashCode43 = (iHashCode42 + (l26 == null ? 0 : l26.hashCode())) * 31;
            List<String> list2 = this.forwardConsoleLogs;
            int iHashCode44 = (iHashCode43 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.forwardReports;
            int iHashCode45 = (iHashCode44 + (list3 == null ? 0 : list3.hashCode())) * 31;
            Boolean bool26 = this.useLocalEncryption;
            int iHashCode46 = (iHashCode45 + (bool26 == null ? 0 : bool26.hashCode())) * 31;
            r rVar = this.viewTrackingStrategy;
            int iHashCode47 = (iHashCode46 + (rVar == null ? 0 : rVar.hashCode())) * 31;
            Boolean bool27 = this.trackBackgroundEvents;
            int iHashCode48 = (iHashCode47 + (bool27 == null ? 0 : bool27.hashCode())) * 31;
            Long l27 = this.mobileVitalsUpdatePeriod;
            int iHashCode49 = (iHashCode48 + (l27 == null ? 0 : l27.hashCode())) * 31;
            Boolean bool28 = this.trackErrors;
            int iHashCode50 = (iHashCode49 + (bool28 == null ? 0 : bool28.hashCode())) * 31;
            Boolean bool29 = this.trackNetworkRequests;
            int iHashCode51 = (iHashCode50 + (bool29 == null ? 0 : bool29.hashCode())) * 31;
            Boolean bool30 = this.useTracing;
            int iHashCode52 = (iHashCode51 + (bool30 == null ? 0 : bool30.hashCode())) * 31;
            Boolean bool31 = this.trackNativeViews;
            int iHashCode53 = (iHashCode52 + (bool31 == null ? 0 : bool31.hashCode())) * 31;
            Boolean bool32 = this.trackNativeErrors;
            int iHashCode54 = (iHashCode53 + (bool32 == null ? 0 : bool32.hashCode())) * 31;
            Boolean bool33 = this.trackNativeLongTasks;
            int iHashCode55 = (iHashCode54 + (bool33 == null ? 0 : bool33.hashCode())) * 31;
            Boolean bool34 = this.trackCrossPlatformLongTasks;
            int iHashCode56 = (iHashCode55 + (bool34 == null ? 0 : bool34.hashCode())) * 31;
            Boolean bool35 = this.useFirstPartyHosts;
            int iHashCode57 = (iHashCode56 + (bool35 == null ? 0 : bool35.hashCode())) * 31;
            String str6 = this.initializationType;
            int iHashCode58 = (iHashCode57 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Boolean bool36 = this.trackFlutterPerformance;
            int iHashCode59 = (iHashCode58 + (bool36 == null ? 0 : bool36.hashCode())) * 31;
            Long l28 = this.batchSize;
            int iHashCode60 = (iHashCode59 + (l28 == null ? 0 : l28.hashCode())) * 31;
            Long l29 = this.batchUploadFrequency;
            int iHashCode61 = (iHashCode60 + (l29 == null ? 0 : l29.hashCode())) * 31;
            Long l34 = this.batchProcessingLevel;
            int iHashCode62 = (iHashCode61 + (l34 == null ? 0 : l34.hashCode())) * 31;
            Boolean bool37 = this.backgroundTasksEnabled;
            int iHashCode63 = (iHashCode62 + (bool37 == null ? 0 : bool37.hashCode())) * 31;
            String str7 = this.reactVersion;
            int iHashCode64 = (iHashCode63 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.reactNativeVersion;
            int iHashCode65 = (iHashCode64 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.dartVersion;
            int iHashCode66 = (iHashCode65 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.unityVersion;
            int iHashCode67 = (iHashCode66 + (str10 == null ? 0 : str10.hashCode())) * 31;
            Long l35 = this.appHangThreshold;
            int iHashCode68 = (iHashCode67 + (l35 == null ? 0 : l35.hashCode())) * 31;
            Boolean bool38 = this.usePciIntake;
            int iHashCode69 = (iHashCode68 + (bool38 == null ? 0 : bool38.hashCode())) * 31;
            String str11 = this.tracerApi;
            int iHashCode70 = (iHashCode69 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.tracerApiVersion;
            int iHashCode71 = (iHashCode70 + (str12 == null ? 0 : str12.hashCode())) * 31;
            Boolean bool39 = this.sendLogsAfterSessionExpiration;
            int iHashCode72 = (iHashCode71 + (bool39 == null ? 0 : bool39.hashCode())) * 31;
            List<Plugin> list4 = this.plugins;
            int iHashCode73 = (iHashCode72 + (list4 == null ? 0 : list4.hashCode())) * 31;
            Boolean bool40 = this.isMainProcess;
            int iHashCode74 = (iHashCode73 + (bool40 == null ? 0 : bool40.hashCode())) * 31;
            Long l36 = this.invTimeThresholdMs;
            int iHashCode75 = (iHashCode74 + (l36 == null ? 0 : l36.hashCode())) * 31;
            Long l37 = this.tnsTimeThresholdMs;
            int iHashCode76 = (iHashCode75 + (l37 == null ? 0 : l37.hashCode())) * 31;
            List<o> list5 = this.trackFeatureFlagsForEvents;
            int iHashCode77 = (iHashCode76 + (list5 == null ? 0 : list5.hashCode())) * 31;
            Boolean bool41 = this.trackAnonymousUser;
            return iHashCode77 + (bool41 != null ? bool41.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Configuration(sessionSampleRate=" + this.sessionSampleRate + ", telemetrySampleRate=" + this.telemetrySampleRate + ", telemetryConfigurationSampleRate=" + this.telemetryConfigurationSampleRate + ", telemetryUsageSampleRate=" + this.telemetryUsageSampleRate + ", traceSampleRate=" + this.traceSampleRate + ", traceContextInjection=" + this.traceContextInjection + ", premiumSampleRate=" + this.premiumSampleRate + ", replaySampleRate=" + this.replaySampleRate + ", sessionReplaySampleRate=" + this.sessionReplaySampleRate + ", trackingConsent=" + this.trackingConsent + ", startSessionReplayRecordingManually=" + this.startSessionReplayRecordingManually + ", startRecordingImmediately=" + this.startRecordingImmediately + ", useProxy=" + this.useProxy + ", useBeforeSend=" + this.useBeforeSend + ", silentMultipleInit=" + this.silentMultipleInit + ", trackSessionAcrossSubdomains=" + this.trackSessionAcrossSubdomains + ", trackResources=" + this.trackResources + ", trackLongTask=" + this.trackLongTask + ", useCrossSiteSessionCookie=" + this.useCrossSiteSessionCookie + ", usePartitionedCrossSiteSessionCookie=" + this.usePartitionedCrossSiteSessionCookie + ", useSecureSessionCookie=" + this.useSecureSessionCookie + ", allowFallbackToLocalStorage=" + this.allowFallbackToLocalStorage + ", sessionPersistence=" + this.sessionPersistence + ", storeContextsAcrossPages=" + this.storeContextsAcrossPages + ", allowUntrustedEvents=" + this.allowUntrustedEvents + ", actionNameAttribute=" + this.actionNameAttribute + ", useAllowedTracingOrigins=" + this.useAllowedTracingOrigins + ", useAllowedTracingUrls=" + this.useAllowedTracingUrls + ", selectedTracingPropagators=" + this.selectedTracingPropagators + ", defaultPrivacyLevel=" + this.defaultPrivacyLevel + ", textAndInputPrivacyLevel=" + this.textAndInputPrivacyLevel + ", imagePrivacyLevel=" + this.imagePrivacyLevel + ", touchPrivacyLevel=" + this.touchPrivacyLevel + ", enablePrivacyForActionName=" + this.enablePrivacyForActionName + ", useExcludedActivityUrls=" + this.useExcludedActivityUrls + ", useWorkerUrl=" + this.useWorkerUrl + ", compressIntakeRequests=" + this.compressIntakeRequests + ", trackFrustrations=" + this.trackFrustrations + ", trackViewsManually=" + this.trackViewsManually + ", trackInteractions=" + this.trackInteractions + ", trackUserInteractions=" + this.trackUserInteractions + ", forwardErrorsToLogs=" + this.forwardErrorsToLogs + ", numberOfDisplays=" + this.numberOfDisplays + ", forwardConsoleLogs=" + this.forwardConsoleLogs + ", forwardReports=" + this.forwardReports + ", useLocalEncryption=" + this.useLocalEncryption + ", viewTrackingStrategy=" + this.viewTrackingStrategy + ", trackBackgroundEvents=" + this.trackBackgroundEvents + ", mobileVitalsUpdatePeriod=" + this.mobileVitalsUpdatePeriod + ", trackErrors=" + this.trackErrors + ", trackNetworkRequests=" + this.trackNetworkRequests + ", useTracing=" + this.useTracing + ", trackNativeViews=" + this.trackNativeViews + ", trackNativeErrors=" + this.trackNativeErrors + ", trackNativeLongTasks=" + this.trackNativeLongTasks + ", trackCrossPlatformLongTasks=" + this.trackCrossPlatformLongTasks + ", useFirstPartyHosts=" + this.useFirstPartyHosts + ", initializationType=" + this.initializationType + ", trackFlutterPerformance=" + this.trackFlutterPerformance + ", batchSize=" + this.batchSize + ", batchUploadFrequency=" + this.batchUploadFrequency + ", batchProcessingLevel=" + this.batchProcessingLevel + ", backgroundTasksEnabled=" + this.backgroundTasksEnabled + ", reactVersion=" + this.reactVersion + ", reactNativeVersion=" + this.reactNativeVersion + ", dartVersion=" + this.dartVersion + ", unityVersion=" + this.unityVersion + ", appHangThreshold=" + this.appHangThreshold + ", usePciIntake=" + this.usePciIntake + ", tracerApi=" + this.tracerApi + ", tracerApiVersion=" + this.tracerApiVersion + ", sendLogsAfterSessionExpiration=" + this.sendLogsAfterSessionExpiration + ", plugins=" + this.plugins + ", isMainProcess=" + this.isMainProcess + ", invTimeThresholdMs=" + this.invTimeThresholdMs + ", tnsTimeThresholdMs=" + this.tnsTimeThresholdMs + ", trackFeatureFlagsForEvents=" + this.trackFeatureFlagsForEvents + ", trackAnonymousUser=" + this.trackAnonymousUser + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(Long l14, Long l15, Long l16, Long l17, Long l18, n nVar, Long l19, Long l24, Long l25, p pVar, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, k kVar, Boolean bool13, Boolean bool14, String str, Boolean bool15, Boolean bool16, List<? extends i> list, String str2, String str3, String str4, String str5, Boolean bool17, Boolean bool18, Boolean bool19, Boolean bool20, Boolean bool21, Boolean bool22, Boolean bool23, Boolean bool24, Boolean bool25, Long l26, List<String> list2, List<String> list3, Boolean bool26, r rVar, Boolean bool27, Long l27, Boolean bool28, Boolean bool29, Boolean bool30, Boolean bool31, Boolean bool32, Boolean bool33, Boolean bool34, Boolean bool35, String str6, Boolean bool36, Long l28, Long l29, Long l34, Boolean bool37, String str7, String str8, String str9, String str10, Long l35, Boolean bool38, String str11, String str12, Boolean bool39, List<Plugin> list4, Boolean bool40, Long l36, Long l37, List<? extends o> list5, Boolean bool41) {
            this.sessionSampleRate = l14;
            this.telemetrySampleRate = l15;
            this.telemetryConfigurationSampleRate = l16;
            this.telemetryUsageSampleRate = l17;
            this.traceSampleRate = l18;
            this.traceContextInjection = nVar;
            this.premiumSampleRate = l19;
            this.replaySampleRate = l24;
            this.sessionReplaySampleRate = l25;
            this.trackingConsent = pVar;
            this.startSessionReplayRecordingManually = bool;
            this.startRecordingImmediately = bool2;
            this.useProxy = bool3;
            this.useBeforeSend = bool4;
            this.silentMultipleInit = bool5;
            this.trackSessionAcrossSubdomains = bool6;
            this.trackResources = bool7;
            this.trackLongTask = bool8;
            this.useCrossSiteSessionCookie = bool9;
            this.usePartitionedCrossSiteSessionCookie = bool10;
            this.useSecureSessionCookie = bool11;
            this.allowFallbackToLocalStorage = bool12;
            this.sessionPersistence = kVar;
            this.storeContextsAcrossPages = bool13;
            this.allowUntrustedEvents = bool14;
            this.actionNameAttribute = str;
            this.useAllowedTracingOrigins = bool15;
            this.useAllowedTracingUrls = bool16;
            this.selectedTracingPropagators = list;
            this.defaultPrivacyLevel = str2;
            this.textAndInputPrivacyLevel = str3;
            this.imagePrivacyLevel = str4;
            this.touchPrivacyLevel = str5;
            this.enablePrivacyForActionName = bool17;
            this.useExcludedActivityUrls = bool18;
            this.useWorkerUrl = bool19;
            this.compressIntakeRequests = bool20;
            this.trackFrustrations = bool21;
            this.trackViewsManually = bool22;
            this.trackInteractions = bool23;
            this.trackUserInteractions = bool24;
            this.forwardErrorsToLogs = bool25;
            this.numberOfDisplays = l26;
            this.forwardConsoleLogs = list2;
            this.forwardReports = list3;
            this.useLocalEncryption = bool26;
            this.viewTrackingStrategy = rVar;
            this.trackBackgroundEvents = bool27;
            this.mobileVitalsUpdatePeriod = l27;
            this.trackErrors = bool28;
            this.trackNetworkRequests = bool29;
            this.useTracing = bool30;
            this.trackNativeViews = bool31;
            this.trackNativeErrors = bool32;
            this.trackNativeLongTasks = bool33;
            this.trackCrossPlatformLongTasks = bool34;
            this.useFirstPartyHosts = bool35;
            this.initializationType = str6;
            this.trackFlutterPerformance = bool36;
            this.batchSize = l28;
            this.batchUploadFrequency = l29;
            this.batchProcessingLevel = l34;
            this.backgroundTasksEnabled = bool37;
            this.reactVersion = str7;
            this.reactNativeVersion = str8;
            this.dartVersion = str9;
            this.unityVersion = str10;
            this.appHangThreshold = l35;
            this.usePciIntake = bool38;
            this.tracerApi = str11;
            this.tracerApiVersion = str12;
            this.sendLogsAfterSessionExpiration = bool39;
            this.plugins = list4;
            this.isMainProcess = bool40;
            this.invTimeThresholdMs = l36;
            this.tnsTimeThresholdMs = l37;
            this.trackFeatureFlagsForEvents = list5;
            this.trackAnonymousUser = bool41;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Configuration(Long l14, Long l15, Long l16, Long l17, Long l18, n nVar, Long l19, Long l24, Long l25, p pVar, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, k kVar, Boolean bool13, Boolean bool14, String str, Boolean bool15, Boolean bool16, List list, String str2, String str3, String str4, String str5, Boolean bool17, Boolean bool18, Boolean bool19, Boolean bool20, Boolean bool21, Boolean bool22, Boolean bool23, Boolean bool24, Boolean bool25, Long l26, List list2, List list3, Boolean bool26, r rVar, Boolean bool27, Long l27, Boolean bool28, Boolean bool29, Boolean bool30, Boolean bool31, Boolean bool32, Boolean bool33, Boolean bool34, Boolean bool35, String str6, Boolean bool36, Long l28, Long l29, Long l34, Boolean bool37, String str7, String str8, String str9, String str10, Long l35, Boolean bool38, String str11, String str12, Boolean bool39, List list4, Boolean bool40, Long l36, Long l37, List list5, Boolean bool41, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            Long l38 = (i14 & 1) != 0 ? null : l14;
            Long l39 = (i14 & 2) != 0 ? null : l15;
            Long l44 = (i14 & 4) != 0 ? null : l16;
            Long l45 = (i14 & 8) != 0 ? null : l17;
            Long l46 = (i14 & 16) != 0 ? null : l18;
            n nVar2 = (i14 & 32) != 0 ? null : nVar;
            Long l47 = (i14 & 64) != 0 ? null : l19;
            Long l48 = (i14 & 128) != 0 ? null : l24;
            Long l49 = (i14 & 256) != 0 ? null : l25;
            p pVar2 = (i14 & 512) != 0 ? null : pVar;
            Boolean bool42 = (i14 & 1024) != 0 ? null : bool;
            Boolean bool43 = (i14 & 2048) != 0 ? null : bool2;
            Boolean bool44 = (i14 & 4096) != 0 ? null : bool3;
            Long l54 = l38;
            Boolean bool45 = (i14 & Segment.SIZE) != 0 ? null : bool4;
            Boolean bool46 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : bool5;
            Boolean bool47 = (i14 & 32768) != 0 ? null : bool6;
            Boolean bool48 = (i14 & 65536) != 0 ? null : bool7;
            Boolean bool49 = (i14 & 131072) != 0 ? null : bool8;
            Boolean bool50 = (i14 & 262144) != 0 ? null : bool9;
            Boolean bool51 = (i14 & 524288) != 0 ? null : bool10;
            Boolean bool52 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : bool11;
            Boolean bool53 = (i14 & 2097152) != 0 ? null : bool12;
            k kVar2 = (i14 & 4194304) != 0 ? null : kVar;
            Boolean bool54 = (i14 & 8388608) != 0 ? null : bool13;
            Boolean bool55 = (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? null : bool14;
            String str13 = (i14 & 33554432) != 0 ? null : str;
            Boolean bool56 = (i14 & 67108864) != 0 ? null : bool15;
            Boolean bool57 = (i14 & 134217728) != 0 ? null : bool16;
            List list6 = (i14 & 268435456) != 0 ? null : list;
            String str14 = (i14 & 536870912) != 0 ? null : str2;
            String str15 = (i14 & 1073741824) != 0 ? null : str3;
            String str16 = (i14 & Integer.MIN_VALUE) != 0 ? null : str4;
            this(l54, l39, l44, l45, l46, nVar2, l47, l48, l49, pVar2, bool42, bool43, bool44, bool45, bool46, bool47, bool48, bool49, bool50, bool51, bool52, bool53, kVar2, bool54, bool55, str13, bool56, bool57, list6, str14, str15, str16, (i15 & 1) != 0 ? null : str5, (i15 & 2) != 0 ? null : bool17, (i15 & 4) != 0 ? null : bool18, (i15 & 8) != 0 ? null : bool19, (i15 & 16) != 0 ? null : bool20, (i15 & 32) != 0 ? null : bool21, (i15 & 64) != 0 ? null : bool22, (i15 & 128) != 0 ? null : bool23, (i15 & 256) != 0 ? null : bool24, (i15 & 512) != 0 ? null : bool25, (i15 & 1024) != 0 ? null : l26, (i15 & 2048) != 0 ? null : list2, (i15 & 4096) != 0 ? null : list3, (i15 & Segment.SIZE) != 0 ? null : bool26, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : rVar, (i15 & 32768) != 0 ? null : bool27, (i15 & 65536) != 0 ? null : l27, (i15 & 131072) != 0 ? null : bool28, (i15 & 262144) != 0 ? null : bool29, (i15 & 524288) != 0 ? null : bool30, (i15 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : bool31, (i15 & 2097152) != 0 ? null : bool32, (i15 & 4194304) != 0 ? null : bool33, (i15 & 8388608) != 0 ? null : bool34, (i15 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? null : bool35, (i15 & 33554432) != 0 ? null : str6, (i15 & 67108864) != 0 ? null : bool36, (i15 & 134217728) != 0 ? null : l28, (i15 & 268435456) != 0 ? null : l29, (i15 & 536870912) != 0 ? null : l34, (i15 & 1073741824) != 0 ? null : bool37, (i15 & Integer.MIN_VALUE) != 0 ? null : str7, (i16 & 1) != 0 ? null : str8, (i16 & 2) != 0 ? null : str9, (i16 & 4) != 0 ? null : str10, (i16 & 8) != 0 ? null : l35, (i16 & 16) != 0 ? null : bool38, (i16 & 32) != 0 ? null : str11, (i16 & 64) != 0 ? null : str12, (i16 & 128) != 0 ? null : bool39, (i16 & 256) != 0 ? null : list4, (i16 & 512) != 0 ? null : bool40, (i16 & 1024) != 0 ? null : l36, (i16 & 2048) != 0 ? null : l37, (i16 & 4096) != 0 ? null : list5, (i16 & Segment.SIZE) != 0 ? Boolean.TRUE : bool41);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m122960d2 = {"Lai0/a$e;", "", "<init>", "()V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "J", "getFormatVersion", "()J", "formatVersion", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$e */
    public static final class e {

        /* renamed from: a, reason: from kotlin metadata */
        public final long formatVersion = 2;

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3228a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("format_version", Long.valueOf(this.formatVersion));
            return c19435m;
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lai0/a$f;", "", "", "architecture", "brand", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getArchitecture", "b", "getBrand", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getModel", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$f, reason: from toString */
    public static final /* data */ class Device {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String architecture;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String brand;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String model;

        public Device() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3229a() {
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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lai0/a$g;", "", "", "build", "name", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBuild", "b", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getVersion", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$g, reason: from toString */
    public static final /* data */ class Os {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String build;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String version;

        public Os() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3230a() {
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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0003J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0007R%\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lai0/a$h;", "", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "name", "", "b", "Ljava/util/Map;", "getAdditionalProperties", "()Ljava/util/Map;", "additionalProperties", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ai0.a$h, reason: from toString */
    public static final /* data */ class Plugin {

        /* renamed from: d */
        @NotNull
        public static final String[] f5155d = {"name"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3231a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("name", this.name);
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f5155d, key)) {
                    c19435m.m53972u(key, C29925c.f111649a.m89291b(value));
                }
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plugin)) {
                return false;
            }
            Plugin plugin = (Plugin) other;
            return Intrinsics.m123810e(this.name, plugin.name) && Intrinsics.m123810e(this.additionalProperties, plugin.additionalProperties);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.additionalProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Plugin(name=" + this.name + ", additionalProperties=" + this.additionalProperties + ")";
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lai0/a$i;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$i */
    public enum i {
        DATADOG("datadog"),
        B3("b3"),
        B3MULTI("b3multi"),
        TRACECONTEXT("tracecontext");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        i(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3233b() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/a$j;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$j, reason: from toString */
    public static final /* data */ class Session {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Session(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3234a() {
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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lai0/a$k;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$k */
    public enum k {
        LOCAL_STORAGE("local-storage"),
        COOKIE("cookie");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        k(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3236b() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lai0/a$l;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$l */
    public enum l {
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

        /* compiled from: TelemetryConfigurationEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lai0/a$l$a;", "", "<init>", "()V", "", "jsonString", "Lai0/a$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lai0/a$l;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ai0.a$l$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final l m3240a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (l lVar : l.values()) {
                    if (Intrinsics.m123810e(lVar.jsonValue, jsonString)) {
                        return lVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        l(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m3239i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lai0/a$n;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$n */
    public enum n {
        ALL(OTCCPAGeolocationConstants.ALL),
        SAMPLED("sampled");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        n(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3243b() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lai0/a$o;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$o */
    public enum o {
        VITAL("vital"),
        RESOURCE("resource"),
        ACTION("action"),
        LONG_TASK("long_task");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        o(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3245b() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lai0/a$p;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$p */
    public enum p {
        GRANTED("granted"),
        NOT_GRANTED("not-granted"),
        PENDING("pending");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        p(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3247b() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lai0/a$q;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$q, reason: from toString */
    public static final /* data */ class View {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public View(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3248a() {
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

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lai0/a$r;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ai0.a$r */
    public enum r {
        ACTIVITYVIEWTRACKINGSTRATEGY("ActivityViewTrackingStrategy"),
        FRAGMENTVIEWTRACKINGSTRATEGY("FragmentViewTrackingStrategy"),
        MIXEDVIEWTRACKINGSTRATEGY("MixedViewTrackingStrategy"),
        NAVIGATIONVIEWTRACKINGSTRATEGY("NavigationViewTrackingStrategy");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        r(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m3250b() {
            return new C19437o(this.jsonValue);
        }
    }

    public TelemetryConfigurationEvent(@NotNull e dd4, long j14, @NotNull String service, @NotNull l source, @NotNull String version, Application application, Session session, View view, Action action, Number number, List<String> list, @NotNull Telemetry telemetry) {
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
    public final AbstractC19433k m3224a() {
        C19435m c19435m = new C19435m();
        c19435m.m53972u("_dd", this.dd.m3228a());
        c19435m.m53962A("type", this.type);
        c19435m.m53975y("date", Long.valueOf(this.date));
        c19435m.m53962A("service", this.service);
        c19435m.m53972u("source", this.source.m3239i());
        c19435m.m53962A("version", this.version);
        Application application = this.application;
        if (application != null) {
            c19435m.m53972u("application", application.m3226a());
        }
        Session session = this.session;
        if (session != null) {
            c19435m.m53972u("session", session.m3234a());
        }
        View view = this.view;
        if (view != null) {
            c19435m.m53972u("view", view.m3248a());
        }
        Action action = this.action;
        if (action != null) {
            c19435m.m53972u("action", action.m3225a());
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
        c19435m.m53972u("telemetry", this.telemetry.m3241a());
        return c19435m;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryConfigurationEvent)) {
            return false;
        }
        TelemetryConfigurationEvent telemetryConfigurationEvent = (TelemetryConfigurationEvent) other;
        return Intrinsics.m123810e(this.dd, telemetryConfigurationEvent.dd) && this.date == telemetryConfigurationEvent.date && Intrinsics.m123810e(this.service, telemetryConfigurationEvent.service) && this.source == telemetryConfigurationEvent.source && Intrinsics.m123810e(this.version, telemetryConfigurationEvent.version) && Intrinsics.m123810e(this.application, telemetryConfigurationEvent.application) && Intrinsics.m123810e(this.session, telemetryConfigurationEvent.session) && Intrinsics.m123810e(this.view, telemetryConfigurationEvent.view) && Intrinsics.m123810e(this.action, telemetryConfigurationEvent.action) && Intrinsics.m123810e(this.effectiveSampleRate, telemetryConfigurationEvent.effectiveSampleRate) && Intrinsics.m123810e(this.experimentalFeatures, telemetryConfigurationEvent.experimentalFeatures) && Intrinsics.m123810e(this.telemetry, telemetryConfigurationEvent.telemetry);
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
        return "TelemetryConfigurationEvent(dd=" + this.dd + ", date=" + this.date + ", service=" + this.service + ", source=" + this.source + ", version=" + this.version + ", application=" + this.application + ", session=" + this.session + ", view=" + this.view + ", action=" + this.action + ", effectiveSampleRate=" + this.effectiveSampleRate + ", experimentalFeatures=" + this.experimentalFeatures + ", telemetry=" + this.telemetry + ")";
    }

    /* compiled from: TelemetryConfigurationEvent.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001\u000eB?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010+\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0011¨\u0006-"}, m122960d2 = {"Lai0/a$m;", "", "Lai0/a$f;", "device", "Lai0/a$g;", "os", "Lai0/a$d;", "configuration", "", "", "additionalProperties", "<init>", "(Lai0/a$f;Lai0/a$g;Lai0/a$d;Ljava/util/Map;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lai0/a$f;", "getDevice", "()Lai0/a$f;", "b", "Lai0/a$g;", "getOs", "()Lai0/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lai0/a$d;", "getConfiguration", "()Lai0/a$d;", "d", "Ljava/util/Map;", "getAdditionalProperties", "()Ljava/util/Map;", "e", "Ljava/lang/String;", "getType", "type", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ai0.a$m, reason: from toString */
    public static final /* data */ class Telemetry {

        /* renamed from: g */
        @NotNull
        public static final String[] f5183g = {"device", "os", "type", "configuration"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Device device;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Os os;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Configuration configuration;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final String type;

        public Telemetry(Device device, Os os4, @NotNull Configuration configuration, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            this.device = device;
            this.os = os4;
            this.configuration = configuration;
            this.additionalProperties = additionalProperties;
            this.type = "configuration";
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m3241a() {
            C19435m c19435m = new C19435m();
            Device device = this.device;
            if (device != null) {
                c19435m.m53972u("device", device.m3229a());
            }
            Os os4 = this.os;
            if (os4 != null) {
                c19435m.m53972u("os", os4.m3230a());
            }
            c19435m.m53962A("type", this.type);
            c19435m.m53972u("configuration", this.configuration.m3227a());
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f5183g, key)) {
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
            return Intrinsics.m123810e(this.device, telemetry.device) && Intrinsics.m123810e(this.os, telemetry.os) && Intrinsics.m123810e(this.configuration, telemetry.configuration) && Intrinsics.m123810e(this.additionalProperties, telemetry.additionalProperties);
        }

        public int hashCode() {
            Device device = this.device;
            int iHashCode = (device == null ? 0 : device.hashCode()) * 31;
            Os os4 = this.os;
            return ((((iHashCode + (os4 != null ? os4.hashCode() : 0)) * 31) + this.configuration.hashCode()) * 31) + this.additionalProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Telemetry(device=" + this.device + ", os=" + this.os + ", configuration=" + this.configuration + ", additionalProperties=" + this.additionalProperties + ")";
        }

        public /* synthetic */ Telemetry(Device device, Os os4, Configuration configuration, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : device, (i14 & 2) != 0 ? null : os4, configuration, (i14 & 8) != 0 ? new LinkedHashMap() : map);
        }
    }
}
