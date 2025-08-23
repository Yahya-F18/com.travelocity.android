package vh0;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.JsonParseException;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import gg0.C29925c;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bh\b\u0086\b\u0018\u0000 \u007f2\u00020\u0001:V/=?CE;HBJMSDP-`dhlorvx|\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001Bû\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u008e\u0002\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b?\u0010A\u001a\u0004\bB\u00102R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bC\u0010A\u001a\u0004\bD\u00102R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u00102R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b;\u0010A\u001a\u0004\bG\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bB\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bJ\u0010O\u001a\u0004\bP\u0010QR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bM\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bS\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bD\u0010X\u001a\u0004\bC\u0010YR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bP\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b-\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bH\u0010nR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bE\u0010qR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0019\u0010'\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bv\u0010p\u001a\u0004\bw\u0010qR\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001a\u0010~\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b|\u0010A\u001a\u0004\b}\u00102¨\u0006\u009f\u0001"}, m122960d2 = {"Lvh0/e;", "", "", "date", "Lvh0/e$c;", "application", "", "service", "version", "buildVersion", "buildId", "Lvh0/e$y0;", "session", "Lvh0/e$a1;", "source", "Lvh0/e$b1;", "view", "Lvh0/e$x0;", "usr", "Lvh0/e$a;", ClickstreamConstants.ACCOUNT_CATEGORY, "Lvh0/e$h;", "connectivity", "Lvh0/e$s;", LayoutGridElement.JSON_PROPERTY_DISPLAY, "Lvh0/e$w0;", "synthetics", "Lvh0/e$e;", "ciTest", "Lvh0/e$h0;", "os", "Lvh0/e$q;", "device", "Lvh0/e$n;", "dd", "Lvh0/e$k;", "context", "Lvh0/e$i;", "container", "featureFlags", "Lvh0/e$n0;", "privacy", "<init>", "(JLvh0/e$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvh0/e$y0;Lvh0/e$a1;Lvh0/e$b1;Lvh0/e$x0;Lvh0/e$a;Lvh0/e$h;Lvh0/e$s;Lvh0/e$w0;Lvh0/e$e;Lvh0/e$h0;Lvh0/e$q;Lvh0/e$n;Lvh0/e$k;Lvh0/e$i;Lvh0/e$k;Lvh0/e$n0;)V", "Lcom/google/gson/k;", "n", "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLvh0/e$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvh0/e$y0;Lvh0/e$a1;Lvh0/e$b1;Lvh0/e$x0;Lvh0/e$a;Lvh0/e$h;Lvh0/e$s;Lvh0/e$w0;Lvh0/e$e;Lvh0/e$h0;Lvh0/e$q;Lvh0/e$n;Lvh0/e$k;Lvh0/e$i;Lvh0/e$k;Lvh0/e$n0;)Lvh0/e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", PhoneLaunchActivity.TAG, "()J", "b", "Lvh0/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lvh0/e$c;", "Ljava/lang/String;", "h", "d", "l", "e", "getBuildVersion", "getBuildId", "g", "Lvh0/e$y0;", "i", "()Lvh0/e$y0;", "Lvh0/e$a1;", "j", "()Lvh0/e$a1;", "Lvh0/e$b1;", "m", "()Lvh0/e$b1;", "Lvh0/e$x0;", "k", "()Lvh0/e$x0;", "Lvh0/e$a;", "getAccount", "()Lvh0/e$a;", "Lvh0/e$h;", "()Lvh0/e$h;", "Lvh0/e$s;", "getDisplay", "()Lvh0/e$s;", "Lvh0/e$w0;", "getSynthetics", "()Lvh0/e$w0;", "o", "Lvh0/e$e;", "getCiTest", "()Lvh0/e$e;", "p", "Lvh0/e$h0;", "getOs", "()Lvh0/e$h0;", "q", "Lvh0/e$q;", "getDevice", "()Lvh0/e$q;", "r", "Lvh0/e$n;", "()Lvh0/e$n;", "s", "Lvh0/e$k;", "()Lvh0/e$k;", "t", "Lvh0/e$i;", "getContainer", "()Lvh0/e$i;", "u", "getFeatureFlags", Defaults.ABLY_VERSION_PARAM, "Lvh0/e$n0;", "getPrivacy", "()Lvh0/e$n0;", "w", "getType", "type", "x", "y", "z", "a0", "b0", "c0", "d0", "e0", "f0", "g0", "h0", "i0", "j0", "k0", "l0", "m0", "n0", "o0", "p0", "q0", "r0", "s0", "t0", "u0", "v0", "w0", "x0", "y0", "z0", "a1", "b1", "c1", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vh0.e, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ViewEvent {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long date;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Application application;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String service;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String version;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String buildVersion;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String buildId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewEventSession session;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final a1 source;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewEventView view;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Usr usr;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Account account;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Connectivity connectivity;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Display display;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Synthetics synthetics;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final CiTest ciTest;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Os os;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final Device device;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final Dd dd;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final Context context;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final Container container;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final Context featureFlags;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final Privacy privacy;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final String type;

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0018\u0010\rR%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lvh0/e$a;", "", "", "id", "name", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "getAdditionalProperties", "()Ljava/util/Map;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$a, reason: from toString */
    public static final /* data */ class Account {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: e */
        @NotNull
        public static final String[] f318329e = {"id", "name"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/e$a$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$a;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Account m244426a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("name");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        if (!ArraysKt___ArraysKt.m123221O(m244427b(), entry.getKey())) {
                            String key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                            linkedHashMap.put(key, entry.getValue());
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new Account(id4, strMo53949o, linkedHashMap);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Account", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Account", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Account", e16);
                }
            }

            @NotNull
            /* renamed from: b */
            public final String[] m244427b() {
                return Account.f318329e;
            }

            public Companion() {
            }
        }

        public Account(@NotNull String id4, String str, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            this.id = id4;
            this.name = str;
            this.additionalProperties = additionalProperties;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m244425b() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            String str = this.name;
            if (str != null) {
                c19435m.m53962A("name", str);
            }
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f318329e, key)) {
                    c19435m.m53972u(key, C29925c.f111649a.m89291b(value));
                }
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Account)) {
                return false;
            }
            Account account = (Account) other;
            return Intrinsics.m123810e(this.id, account.id) && Intrinsics.m123810e(this.name, account.name) && Intrinsics.m123810e(this.additionalProperties, account.additionalProperties);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.name;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.additionalProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Account(id=" + this.id + ", name=" + this.name + ", additionalProperties=" + this.additionalProperties + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$a0;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$a0, reason: from toString */
    public static final /* data */ class Frustration {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$a0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$a0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$a0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Frustration m244429a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Frustration(jsonObject.m53965D("count").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Frustration", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Frustration", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Frustration", e16);
                }
            }

            public Companion() {
            }
        }

        public Frustration(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244428a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Frustration) && this.count == ((Frustration) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "Frustration(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lvh0/e$a1;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$a1 */
    public enum a1 {
        ANDROID("android"),
        IOS("ios"),
        BROWSER("browser"),
        FLUTTER("flutter"),
        REACT_NATIVE("react-native"),
        ROKU("roku"),
        UNITY("unity"),
        KOTLIN_MULTIPLATFORM("kotlin-multiplatform");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$a1$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$a1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$a1;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$a1$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final a1 m244433a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (a1 a1Var : a1.values()) {
                    if (Intrinsics.m123810e(a1Var.jsonValue, jsonString)) {
                        return a1Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        a1(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244432i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$b;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$b$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$b;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Action m244435a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Action(jsonObject.m53965D("count").mo53947m());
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

        public Action(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244434a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Action) && this.count == ((Action) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "Action(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/e$b0;", "", "", "start", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getStart", "()J", "b", "getDuration", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$b0, reason: from toString */
    public static final /* data */ class InForegroundPeriod {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long duration;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$b0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$b0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$b0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final InForegroundPeriod m244437a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new InForegroundPeriod(jsonObject.m53965D("start").mo53947m(), jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type InForegroundPeriod", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type InForegroundPeriod", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type InForegroundPeriod", e16);
                }
            }

            public Companion() {
            }
        }

        public InForegroundPeriod(long j14, long j15) {
            this.start = j14;
            this.duration = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244436a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("start", Long.valueOf(this.start));
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InForegroundPeriod)) {
                return false;
            }
            InForegroundPeriod inForegroundPeriod = (InForegroundPeriod) other;
            return this.start == inForegroundPeriod.start && this.duration == inForegroundPeriod.duration;
        }

        public int hashCode() {
            return (Long.hashCode(this.start) * 31) + Long.hashCode(this.duration);
        }

        @NotNull
        public String toString() {
            return "InForegroundPeriod(start=" + this.start + ", duration=" + this.duration + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00072\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lvh0/e$c;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$c, reason: from toString */
    public static final /* data */ class Application {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$c$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Application m244451a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m244450b() {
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

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\r¨\u0006 "}, m122960d2 = {"Lvh0/e$c0;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "timestamp", "", "targetSelector", "<init>", "(JLjava/lang/Long;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getTargetSelector", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$c0, reason: from toString */
    public static final /* data */ class Inp {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long timestamp;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String targetSelector;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$c0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$c0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$c0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Inp m244453a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    long jMo53947m = jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("timestamp");
                    Long lValueOf = abstractC19433kM53965D != null ? Long.valueOf(abstractC19433kM53965D.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("target_selector");
                    return new Inp(jMo53947m, lValueOf, abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Inp", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Inp", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Inp", e16);
                }
            }

            public Companion() {
            }
        }

        public Inp(long j14, Long l14, String str) {
            this.duration = j14;
            this.timestamp = l14;
            this.targetSelector = str;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244452a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            Long l14 = this.timestamp;
            if (l14 != null) {
                c19435m.m53975y("timestamp", Long.valueOf(l14.longValue()));
            }
            String str = this.targetSelector;
            if (str != null) {
                c19435m.m53962A("target_selector", str);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Inp)) {
                return false;
            }
            Inp inp = (Inp) other;
            return this.duration == inp.duration && Intrinsics.m123810e(this.timestamp, inp.timestamp) && Intrinsics.m123810e(this.targetSelector, inp.targetSelector);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.duration) * 31;
            Long l14 = this.timestamp;
            int iHashCode2 = (iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31;
            String str = this.targetSelector;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Inp(duration=" + this.duration + ", timestamp=" + this.timestamp + ", targetSelector=" + this.targetSelector + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/e$c1;", "", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getWidth", "()Ljava/lang/Number;", "b", "getHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$c1, reason: from toString */
    public static final /* data */ class Viewport {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number width;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number height;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$c1$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$c1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$c1;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$c1$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Viewport m244455a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number width = jsonObject.m53965D(OTUXParamsKeys.OT_UX_WIDTH).mo53948n();
                    Number height = jsonObject.m53965D(OTUXParamsKeys.OT_UX_HEIGHT).mo53948n();
                    Intrinsics.checkNotNullExpressionValue(width, "width");
                    Intrinsics.checkNotNullExpressionValue(height, "height");
                    return new Viewport(width, height);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Viewport", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Viewport", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Viewport", e16);
                }
            }

            public Companion() {
            }
        }

        public Viewport(@NotNull Number width, @NotNull Number height) {
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(height, "height");
            this.width = width;
            this.height = height;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244454a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(OTUXParamsKeys.OT_UX_WIDTH, this.width);
            c19435m.m53975y(OTUXParamsKeys.OT_UX_HEIGHT, this.height);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Viewport)) {
                return false;
            }
            Viewport viewport = (Viewport) other;
            return Intrinsics.m123810e(this.width, viewport.width) && Intrinsics.m123810e(this.height, viewport.height);
        }

        public int hashCode() {
            return (this.width.hashCode() * 31) + this.height.hashCode();
        }

        @NotNull
        public String toString() {
            return "Viewport(width=" + this.width + ", height=" + this.height + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \b2\u00020\u0001:\u0001\u0013B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lvh0/e$d;", "", "", "technology", "carrierName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$d, reason: from toString */
    public static final /* data */ class Cellular {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String technology;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String carrierName;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$d$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Cellular m244459a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("technology");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("carrier_name");
                    return new Cellular(strMo53949o, abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Cellular", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Cellular", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Cellular", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Cellular() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final String getCarrierName() {
            return this.carrierName;
        }

        /* renamed from: b, reason: from getter */
        public final String getTechnology() {
            return this.technology;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244458c() {
            C19435m c19435m = new C19435m();
            String str = this.technology;
            if (str != null) {
                c19435m.m53962A("technology", str);
            }
            String str2 = this.carrierName;
            if (str2 != null) {
                c19435m.m53962A("carrier_name", str2);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cellular)) {
                return false;
            }
            Cellular cellular = (Cellular) other;
            return Intrinsics.m123810e(this.technology, cellular.technology) && Intrinsics.m123810e(this.carrierName, cellular.carrierName);
        }

        public int hashCode() {
            String str = this.technology;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.carrierName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Cellular(technology=" + this.technology + ", carrierName=" + this.carrierName + ")";
        }

        public Cellular(String str, String str2) {
            this.technology = str;
            this.carrierName = str2;
        }

        public /* synthetic */ Cellular(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lvh0/e$d0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$d0 */
    public enum d0 {
        BLUETOOTH("bluetooth"),
        CELLULAR("cellular"),
        ETHERNET("ethernet"),
        WIFI("wifi"),
        WIMAX("wimax"),
        MIXED("mixed"),
        OTHER("other"),
        UNKNOWN("unknown"),
        NONE(DevicePublicKeyStringDef.NONE);


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$d0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$d0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$d0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final d0 m244463a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (d0 d0Var : d0.values()) {
                    if (Intrinsics.m123810e(d0Var.jsonValue, jsonString)) {
                        return d0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        d0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244462i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/e$e;", "", "", "testExecutionId", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTestExecutionId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$e, reason: from toString */
    public static final /* data */ class CiTest {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String testExecutionId;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$e$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$e;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$e$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final CiTest m244465a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String testExecutionId = jsonObject.m53965D("test_execution_id").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(testExecutionId, "testExecutionId");
                    return new CiTest(testExecutionId);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type CiTest", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type CiTest", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type CiTest", e16);
                }
            }

            public Companion() {
            }
        }

        public CiTest(@NotNull String testExecutionId) {
            Intrinsics.checkNotNullParameter(testExecutionId, "testExecutionId");
            this.testExecutionId = testExecutionId;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244464a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("test_execution_id", this.testExecutionId);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CiTest) && Intrinsics.m123810e(this.testExecutionId, ((CiTest) other).testExecutionId);
        }

        public int hashCode() {
            return this.testExecutionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "CiTest(testExecutionId=" + this.testExecutionId + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lvh0/e$e0;", "", "", "timestamp", "", "targetSelector", "resourceUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTimestamp", "()J", "b", "Ljava/lang/String;", "getTargetSelector", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getResourceUrl", "setResourceUrl", "(Ljava/lang/String;)V", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$e0, reason: from toString */
    public static final /* data */ class Lcp {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timestamp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String targetSelector;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public String resourceUrl;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$e0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$e0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$e0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Lcp m244467a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    long jMo53947m = jsonObject.m53965D("timestamp").mo53947m();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("target_selector");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("resource_url");
                    return new Lcp(jMo53947m, strMo53949o, abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Lcp", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Lcp", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Lcp", e16);
                }
            }

            public Companion() {
            }
        }

        public Lcp(long j14, String str, String str2) {
            this.timestamp = j14;
            this.targetSelector = str;
            this.resourceUrl = str2;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244466a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("timestamp", Long.valueOf(this.timestamp));
            String str = this.targetSelector;
            if (str != null) {
                c19435m.m53962A("target_selector", str);
            }
            String str2 = this.resourceUrl;
            if (str2 != null) {
                c19435m.m53962A("resource_url", str2);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lcp)) {
                return false;
            }
            Lcp lcp = (Lcp) other;
            return this.timestamp == lcp.timestamp && Intrinsics.m123810e(this.targetSelector, lcp.targetSelector) && Intrinsics.m123810e(this.resourceUrl, lcp.resourceUrl);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.timestamp) * 31;
            String str = this.targetSelector;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.resourceUrl;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Lcp(timestamp=" + this.timestamp + ", targetSelector=" + this.targetSelector + ", resourceUrl=" + this.resourceUrl + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$f;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$f, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final ViewEvent m244468a(@NotNull C19435m jsonObject) throws JsonParseException {
            C19435m c19435mM53956k;
            C19435m c19435mM53956k2;
            C19435m c19435mM53956k3;
            C19435m c19435mM53956k4;
            C19435m c19435mM53956k5;
            C19435m c19435mM53956k6;
            C19435m c19435mM53956k7;
            C19435m c19435mM53956k8;
            C19435m c19435mM53956k9;
            C19435m c19435mM53956k10;
            C19435m c19435mM53956k11;
            C19435m c19435mM53956k12;
            String strMo53949o;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                long jMo53947m = jsonObject.m53965D("date").mo53947m();
                C19435m it = jsonObject.m53965D("application").m53956k();
                Application.Companion companion = Application.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Application applicationM244451a = companion.m244451a(it);
                AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("service");
                String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("version");
                String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("build_version");
                String strMo53949o4 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("build_id");
                String strMo53949o5 = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null;
                C19435m it4 = jsonObject.m53965D("session").m53956k();
                ViewEventSession.Companion companion2 = ViewEventSession.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it4, "it");
                ViewEventSession viewEventSessionM244587a = companion2.m244587a(it4);
                AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("source");
                a1 a1VarM244433a = (abstractC19433kM53965D5 == null || (strMo53949o = abstractC19433kM53965D5.mo53949o()) == null) ? null : a1.INSTANCE.m244433a(strMo53949o);
                C19435m it5 = jsonObject.m53965D("view").m53956k();
                ViewEventView.Companion companion3 = ViewEventView.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it5, "it");
                ViewEventView viewEventViewM244448a = companion3.m244448a(it5);
                AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("usr");
                Usr usrM244580a = (abstractC19433kM53965D6 == null || (c19435mM53956k12 = abstractC19433kM53965D6.m53956k()) == null) ? null : Usr.INSTANCE.m244580a(c19435mM53956k12);
                AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D(ClickstreamConstants.ACCOUNT_CATEGORY);
                Account accountM244426a = (abstractC19433kM53965D7 == null || (c19435mM53956k11 = abstractC19433kM53965D7.m53956k()) == null) ? null : Account.INSTANCE.m244426a(c19435mM53956k11);
                AbstractC19433k abstractC19433kM53965D8 = jsonObject.m53965D("connectivity");
                Connectivity connectivityM244482a = (abstractC19433kM53965D8 == null || (c19435mM53956k10 = abstractC19433kM53965D8.m53956k()) == null) ? null : Connectivity.INSTANCE.m244482a(c19435mM53956k10);
                AbstractC19433k abstractC19433kM53965D9 = jsonObject.m53965D(LayoutGridElement.JSON_PROPERTY_DISPLAY);
                Display displayM244542a = (abstractC19433kM53965D9 == null || (c19435mM53956k9 = abstractC19433kM53965D9.m53956k()) == null) ? null : Display.INSTANCE.m244542a(c19435mM53956k9);
                AbstractC19433k abstractC19433kM53965D10 = jsonObject.m53965D("synthetics");
                Synthetics syntheticsM244568a = (abstractC19433kM53965D10 == null || (c19435mM53956k8 = abstractC19433kM53965D10.m53956k()) == null) ? null : Synthetics.INSTANCE.m244568a(c19435mM53956k8);
                AbstractC19433k abstractC19433kM53965D11 = jsonObject.m53965D("ci_test");
                CiTest ciTestM244465a = (abstractC19433kM53965D11 == null || (c19435mM53956k7 = abstractC19433kM53965D11.m53956k()) == null) ? null : CiTest.INSTANCE.m244465a(c19435mM53956k7);
                AbstractC19433k abstractC19433kM53965D12 = jsonObject.m53965D("os");
                Os osM244484a = (abstractC19433kM53965D12 == null || (c19435mM53956k6 = abstractC19433kM53965D12.m53956k()) == null) ? null : Os.INSTANCE.m244484a(c19435mM53956k6);
                AbstractC19433k abstractC19433kM53965D13 = jsonObject.m53965D("device");
                Device deviceM244532a = (abstractC19433kM53965D13 == null || (c19435mM53956k5 = abstractC19433kM53965D13.m53956k()) == null) ? null : Device.INSTANCE.m244532a(c19435mM53956k5);
                C19435m it6 = jsonObject.m53965D("_dd").m53956k();
                Dd.Companion companion4 = Dd.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it6, "it");
                Dd ddM244518a = companion4.m244518a(it6);
                AbstractC19433k abstractC19433kM53965D14 = jsonObject.m53965D("context");
                Context contextM244496a = (abstractC19433kM53965D14 == null || (c19435mM53956k4 = abstractC19433kM53965D14.m53956k()) == null) ? null : Context.INSTANCE.m244496a(c19435mM53956k4);
                AbstractC19433k abstractC19433kM53965D15 = jsonObject.m53965D("container");
                Container containerM244486a = (abstractC19433kM53965D15 == null || (c19435mM53956k3 = abstractC19433kM53965D15.m53956k()) == null) ? null : Container.INSTANCE.m244486a(c19435mM53956k3);
                String strMo53949o6 = jsonObject.m53965D("type").mo53949o();
                AbstractC19433k abstractC19433kM53965D16 = jsonObject.m53965D("feature_flags");
                Context contextM244496a2 = (abstractC19433kM53965D16 == null || (c19435mM53956k2 = abstractC19433kM53965D16.m53956k()) == null) ? null : Context.INSTANCE.m244496a(c19435mM53956k2);
                AbstractC19433k abstractC19433kM53965D17 = jsonObject.m53965D("privacy");
                Privacy privacyM244520a = (abstractC19433kM53965D17 == null || (c19435mM53956k = abstractC19433kM53965D17.m53956k()) == null) ? null : Privacy.INSTANCE.m244520a(c19435mM53956k);
                if (Intrinsics.m123810e(strMo53949o6, "view")) {
                    return new ViewEvent(jMo53947m, applicationM244451a, strMo53949o2, strMo53949o3, strMo53949o4, strMo53949o5, viewEventSessionM244587a, a1VarM244433a, viewEventViewM244448a, usrM244580a, accountM244426a, connectivityM244482a, displayM244542a, syntheticsM244568a, ciTestM244465a, osM244484a, deviceM244532a, ddM244518a, contextM244496a, containerM244486a, contextM244496a2, privacyM244520a);
                }
                throw new IllegalStateException("Check failed.");
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type ViewEvent", e14);
            } catch (NullPointerException e15) {
                throw new JsonParseException("Unable to parse json into type ViewEvent", e15);
            } catch (NumberFormatException e16) {
                throw new JsonParseException("Unable to parse json into type ViewEvent", e16);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lvh0/e$f0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$f0 */
    public enum f0 {
        INITIAL_LOAD("initial_load"),
        ROUTE_CHANGE("route_change"),
        ACTIVITY_DISPLAY("activity_display"),
        ACTIVITY_REDISPLAY("activity_redisplay"),
        FRAGMENT_DISPLAY("fragment_display"),
        FRAGMENT_REDISPLAY("fragment_redisplay"),
        VIEW_CONTROLLER_DISPLAY("view_controller_display"),
        VIEW_CONTROLLER_REDISPLAY("view_controller_redisplay");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$f0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$f0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$f0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final f0 m244472a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (f0 f0Var : f0.values()) {
                    if (Intrinsics.m123810e(f0Var.jsonValue, jsonString)) {
                        return f0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        f0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244471i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$g0;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$g0, reason: from toString */
    public static final /* data */ class LongTask {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$g0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$g0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$g0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final LongTask m244477a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new LongTask(jsonObject.m53965D("count").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type LongTask", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type LongTask", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type LongTask", e16);
                }
            }

            public Companion() {
            }
        }

        public LongTask(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244476a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LongTask) && this.count == ((LongTask) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "LongTask(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/e$i;", "", "Lvh0/e$j;", "view", "Lvh0/e$a1;", "source", "<init>", "(Lvh0/e$j;Lvh0/e$a1;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$j;", "getView", "()Lvh0/e$j;", "b", "Lvh0/e$a1;", "getSource", "()Lvh0/e$a1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$i, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContainerView view;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final a1 source;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$i$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$i;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$i$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Container m244486a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    C19435m it = jsonObject.m53965D("view").m53956k();
                    ContainerView.Companion companion = ContainerView.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    ContainerView containerViewM244490a = companion.m244490a(it);
                    a1.Companion companion2 = a1.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("source").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"source\").asString");
                    return new Container(containerViewM244490a, companion2.m244433a(strMo53949o));
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Container", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Container", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Container", e16);
                }
            }

            public Companion() {
            }
        }

        public Container(@NotNull ContainerView view, @NotNull a1 source) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(source, "source");
            this.view = view;
            this.source = source;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244485a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("view", this.view.m244489a());
            c19435m.m53972u("source", this.source.m244432i());
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Container)) {
                return false;
            }
            Container container = (Container) other;
            return Intrinsics.m123810e(this.view, container.view) && this.source == container.source;
        }

        public int hashCode() {
            return (this.view.hashCode() * 31) + this.source.hashCode();
        }

        @NotNull
        public String toString() {
            return "Container(view=" + this.view + ", source=" + this.source + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/e$i0;", "", "Lvh0/e$u0;", "state", "", "start", "<init>", "(Lvh0/e$u0;J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$u0;", "getState", "()Lvh0/e$u0;", "b", "J", "getStart", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$i0, reason: from toString */
    public static final /* data */ class PageState {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final u0 state;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$i0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$i0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$i0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final PageState m244488a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    u0.Companion companion = u0.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("state").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"state\").asString");
                    return new PageState(companion.m244558a(strMo53949o), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type PageState", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type PageState", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type PageState", e16);
                }
            }

            public Companion() {
            }
        }

        public PageState(@NotNull u0 state, long j14) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.start = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244487a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("state", this.state.m244557i());
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageState)) {
                return false;
            }
            PageState pageState = (PageState) other;
            return this.state == pageState.state && this.start == pageState.start;
        }

        public int hashCode() {
            return (this.state.hashCode() * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "PageState(state=" + this.state + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/e$j;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$j, reason: from toString */
    public static final /* data */ class ContainerView {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$j$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$j;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$j$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ContainerView m244490a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new ContainerView(id4);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ContainerView", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ContainerView", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ContainerView", e16);
                }
            }

            public Companion() {
            }
        }

        public ContainerView(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244489a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContainerView) && Intrinsics.m123810e(this.id, ((ContainerView) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContainerView(id=" + this.id + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u0000 42\u00020\u0001:\u0001\u0011BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lvh0/e$j0;", "", "Lvh0/e$k0;", "cls", "Lvh0/e$w;", "fcp", "Lvh0/e$x;", "fid", "Lvh0/e$c0;", "inp", "Lvh0/e$e0;", "lcp", "Lvh0/e$v;", "fbc", "<init>", "(Lvh0/e$k0;Lvh0/e$w;Lvh0/e$x;Lvh0/e$c0;Lvh0/e$e0;Lvh0/e$v;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$k0;", "getCls", "()Lvh0/e$k0;", "b", "Lvh0/e$w;", "getFcp", "()Lvh0/e$w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/e$x;", "getFid", "()Lvh0/e$x;", "d", "Lvh0/e$c0;", "getInp", "()Lvh0/e$c0;", "e", "Lvh0/e$e0;", "getLcp", "()Lvh0/e$e0;", PhoneLaunchActivity.TAG, "Lvh0/e$v;", "getFbc", "()Lvh0/e$v;", "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$j0, reason: from toString */
    public static final /* data */ class Performance {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PerformanceCls cls;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Fcp fcp;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Fid fid;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Inp inp;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Lcp lcp;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Fbc fbc;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$j0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$j0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$j0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Performance m244492a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                C19435m c19435mM53956k3;
                C19435m c19435mM53956k4;
                C19435m c19435mM53956k5;
                C19435m c19435mM53956k6;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("cls");
                    Fbc fbcM244560a = null;
                    PerformanceCls performanceClsM244498a = (abstractC19433kM53965D == null || (c19435mM53956k6 = abstractC19433kM53965D.m53956k()) == null) ? null : PerformanceCls.INSTANCE.m244498a(c19435mM53956k6);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("fcp");
                    Fcp fcpM244566a = (abstractC19433kM53965D2 == null || (c19435mM53956k5 = abstractC19433kM53965D2.m53956k()) == null) ? null : Fcp.INSTANCE.m244566a(c19435mM53956k5);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("fid");
                    Fid fidM244570a = (abstractC19433kM53965D3 == null || (c19435mM53956k4 = abstractC19433kM53965D3.m53956k()) == null) ? null : Fid.INSTANCE.m244570a(c19435mM53956k4);
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("inp");
                    Inp inpM244453a = (abstractC19433kM53965D4 == null || (c19435mM53956k3 = abstractC19433kM53965D4.m53956k()) == null) ? null : Inp.INSTANCE.m244453a(c19435mM53956k3);
                    AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("lcp");
                    Lcp lcpM244467a = (abstractC19433kM53965D5 == null || (c19435mM53956k2 = abstractC19433kM53965D5.m53956k()) == null) ? null : Lcp.INSTANCE.m244467a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("fbc");
                    if (abstractC19433kM53965D6 != null && (c19435mM53956k = abstractC19433kM53965D6.m53956k()) != null) {
                        fbcM244560a = Fbc.INSTANCE.m244560a(c19435mM53956k);
                    }
                    return new Performance(performanceClsM244498a, fcpM244566a, fidM244570a, inpM244453a, lcpM244467a, fbcM244560a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Performance", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Performance", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Performance", e16);
                }
            }

            public Companion() {
            }
        }

        public Performance() {
            this(null, null, null, null, null, null, 63, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244491a() {
            C19435m c19435m = new C19435m();
            PerformanceCls performanceCls = this.cls;
            if (performanceCls != null) {
                c19435m.m53972u("cls", performanceCls.m244497a());
            }
            Fcp fcp = this.fcp;
            if (fcp != null) {
                c19435m.m53972u("fcp", fcp.m244565a());
            }
            Fid fid = this.fid;
            if (fid != null) {
                c19435m.m53972u("fid", fid.m244569a());
            }
            Inp inp = this.inp;
            if (inp != null) {
                c19435m.m53972u("inp", inp.m244452a());
            }
            Lcp lcp = this.lcp;
            if (lcp != null) {
                c19435m.m53972u("lcp", lcp.m244466a());
            }
            Fbc fbc = this.fbc;
            if (fbc != null) {
                c19435m.m53972u("fbc", fbc.m244559a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Performance)) {
                return false;
            }
            Performance performance = (Performance) other;
            return Intrinsics.m123810e(this.cls, performance.cls) && Intrinsics.m123810e(this.fcp, performance.fcp) && Intrinsics.m123810e(this.fid, performance.fid) && Intrinsics.m123810e(this.inp, performance.inp) && Intrinsics.m123810e(this.lcp, performance.lcp) && Intrinsics.m123810e(this.fbc, performance.fbc);
        }

        public int hashCode() {
            PerformanceCls performanceCls = this.cls;
            int iHashCode = (performanceCls == null ? 0 : performanceCls.hashCode()) * 31;
            Fcp fcp = this.fcp;
            int iHashCode2 = (iHashCode + (fcp == null ? 0 : fcp.hashCode())) * 31;
            Fid fid = this.fid;
            int iHashCode3 = (iHashCode2 + (fid == null ? 0 : fid.hashCode())) * 31;
            Inp inp = this.inp;
            int iHashCode4 = (iHashCode3 + (inp == null ? 0 : inp.hashCode())) * 31;
            Lcp lcp = this.lcp;
            int iHashCode5 = (iHashCode4 + (lcp == null ? 0 : lcp.hashCode())) * 31;
            Fbc fbc = this.fbc;
            return iHashCode5 + (fbc != null ? fbc.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Performance(cls=" + this.cls + ", fcp=" + this.fcp + ", fid=" + this.fid + ", inp=" + this.inp + ", lcp=" + this.lcp + ", fbc=" + this.fbc + ")";
        }

        public Performance(PerformanceCls performanceCls, Fcp fcp, Fid fid, Inp inp, Lcp lcp, Fbc fbc) {
            this.cls = performanceCls;
            this.fcp = fcp;
            this.fid = fid;
            this.inp = inp;
            this.lcp = lcp;
            this.fbc = fbc;
        }

        public /* synthetic */ Performance(PerformanceCls performanceCls, Fcp fcp, Fid fid, Inp inp, Lcp lcp, Fbc fbc, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : performanceCls, (i14 & 2) != 0 ? null : fcp, (i14 & 4) != 0 ? null : fid, (i14 & 8) != 0 ? null : inp, (i14 & 16) != 0 ? null : lcp, (i14 & 32) != 0 ? null : fbc);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\nB\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvh0/e$k;", "", "", "", "additionalProperties", "<init>", "(Ljava/util/Map;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Lvh0/e$k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$k, reason: from toString */
    public static final /* data */ class Context {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$k$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$k;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$k$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Context m244496a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                        linkedHashMap.put(key, entry.getValue());
                    }
                    return new Context(linkedHashMap);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Context", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Context", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Context", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Context() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final Context m244493a(@NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new Context(additionalProperties);
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m244494b() {
            return this.additionalProperties;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244495c() {
            C19435m c19435m = new C19435m();
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                c19435m.m53972u(entry.getKey(), C29925c.f111649a.m89291b(entry.getValue()));
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Context) && Intrinsics.m123810e(this.additionalProperties, ((Context) other).additionalProperties);
        }

        public int hashCode() {
            return this.additionalProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "Context(additionalProperties=" + this.additionalProperties + ")";
        }

        public Context(@NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            this.additionalProperties = additionalProperties;
        }

        public /* synthetic */ Context(Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new LinkedHashMap() : map);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001\u000eB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&¨\u0006*"}, m122960d2 = {"Lvh0/e$k0;", "", "", "score", "", "timestamp", "", "targetSelector", "Lvh0/e$m0;", "previousRect", "currentRect", "<init>", "(Ljava/lang/Number;Ljava/lang/Long;Ljava/lang/String;Lvh0/e$m0;Lvh0/e$m0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getScore", "()Ljava/lang/Number;", "b", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getTargetSelector", "d", "Lvh0/e$m0;", "getPreviousRect", "()Lvh0/e$m0;", "e", "getCurrentRect", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$k0, reason: from toString */
    public static final /* data */ class PerformanceCls {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number score;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long timestamp;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String targetSelector;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PreviousRect previousRect;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final PreviousRect currentRect;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$k0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$k0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$k0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final PerformanceCls m244498a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number score = jsonObject.m53965D("score").mo53948n();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("timestamp");
                    PreviousRect previousRectM244512a = null;
                    Long lValueOf = abstractC19433kM53965D != null ? Long.valueOf(abstractC19433kM53965D.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("target_selector");
                    String strMo53949o = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("previous_rect");
                    PreviousRect previousRectM244512a2 = (abstractC19433kM53965D3 == null || (c19435mM53956k2 = abstractC19433kM53965D3.m53956k()) == null) ? null : PreviousRect.INSTANCE.m244512a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("current_rect");
                    if (abstractC19433kM53965D4 != null && (c19435mM53956k = abstractC19433kM53965D4.m53956k()) != null) {
                        previousRectM244512a = PreviousRect.INSTANCE.m244512a(c19435mM53956k);
                    }
                    Intrinsics.checkNotNullExpressionValue(score, "score");
                    return new PerformanceCls(score, lValueOf, strMo53949o, previousRectM244512a2, previousRectM244512a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type PerformanceCls", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type PerformanceCls", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type PerformanceCls", e16);
                }
            }

            public Companion() {
            }
        }

        public PerformanceCls(@NotNull Number score, Long l14, String str, PreviousRect previousRect, PreviousRect previousRect2) {
            Intrinsics.checkNotNullParameter(score, "score");
            this.score = score;
            this.timestamp = l14;
            this.targetSelector = str;
            this.previousRect = previousRect;
            this.currentRect = previousRect2;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244497a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("score", this.score);
            Long l14 = this.timestamp;
            if (l14 != null) {
                c19435m.m53975y("timestamp", Long.valueOf(l14.longValue()));
            }
            String str = this.targetSelector;
            if (str != null) {
                c19435m.m53962A("target_selector", str);
            }
            PreviousRect previousRect = this.previousRect;
            if (previousRect != null) {
                c19435m.m53972u("previous_rect", previousRect.m244511a());
            }
            PreviousRect previousRect2 = this.currentRect;
            if (previousRect2 != null) {
                c19435m.m53972u("current_rect", previousRect2.m244511a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PerformanceCls)) {
                return false;
            }
            PerformanceCls performanceCls = (PerformanceCls) other;
            return Intrinsics.m123810e(this.score, performanceCls.score) && Intrinsics.m123810e(this.timestamp, performanceCls.timestamp) && Intrinsics.m123810e(this.targetSelector, performanceCls.targetSelector) && Intrinsics.m123810e(this.previousRect, performanceCls.previousRect) && Intrinsics.m123810e(this.currentRect, performanceCls.currentRect);
        }

        public int hashCode() {
            int iHashCode = this.score.hashCode() * 31;
            Long l14 = this.timestamp;
            int iHashCode2 = (iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31;
            String str = this.targetSelector;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            PreviousRect previousRect = this.previousRect;
            int iHashCode4 = (iHashCode3 + (previousRect == null ? 0 : previousRect.hashCode())) * 31;
            PreviousRect previousRect2 = this.currentRect;
            return iHashCode4 + (previousRect2 != null ? previousRect2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PerformanceCls(score=" + this.score + ", timestamp=" + this.timestamp + ", targetSelector=" + this.targetSelector + ", previousRect=" + this.previousRect + ", currentRect=" + this.currentRect + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvh0/e$l;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lvh0/e$l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "b", "()J", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$l, reason: from toString */
    public static final /* data */ class Crash {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$l$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$l;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$l$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Crash m244502a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Crash(jsonObject.m53965D("count").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Crash", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Crash", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Crash", e16);
                }
            }

            public Companion() {
            }
        }

        public Crash(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final Crash m244499a(long count) {
            return new Crash(count);
        }

        /* renamed from: b, reason: from getter */
        public final long getCount() {
            return this.count;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244501c() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Crash) && this.count == ((Crash) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "Crash(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/e$l0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/Number;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/Number;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$l0 */
    public enum l0 {
        PLAN_1(1),
        PLAN_2(2);


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Number jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$l0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$l0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$l0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final l0 m244506a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (l0 l0Var : l0.values()) {
                    if (Intrinsics.m123810e(l0Var.jsonValue.toString(), jsonString)) {
                        return l0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        l0(Number number) {
            this.jsonValue = number;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244505i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u000bB\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lvh0/e$m;", "", "", "", "", "additionalProperties", "<init>", "(Ljava/util/Map;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Lvh0/e$m;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$m, reason: from toString */
    public static final /* data */ class CustomTimings {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Long> additionalProperties;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$m$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$m;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$m$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final CustomTimings m244510a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        String key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                        linkedHashMap.put(key, Long.valueOf(entry.getValue().mo53947m()));
                    }
                    return new CustomTimings(linkedHashMap);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type CustomTimings", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type CustomTimings", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type CustomTimings", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CustomTimings() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final CustomTimings m244507a(@NotNull Map<String, Long> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new CustomTimings(additionalProperties);
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Long> m244508b() {
            return this.additionalProperties;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244509c() {
            C19435m c19435m = new C19435m();
            for (Map.Entry<String, Long> entry : this.additionalProperties.entrySet()) {
                c19435m.m53975y(entry.getKey(), Long.valueOf(entry.getValue().longValue()));
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomTimings) && Intrinsics.m123810e(this.additionalProperties, ((CustomTimings) other).additionalProperties);
        }

        public int hashCode() {
            return this.additionalProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomTimings(additionalProperties=" + this.additionalProperties + ")";
        }

        public CustomTimings(@NotNull Map<String, Long> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            this.additionalProperties = additionalProperties;
        }

        public /* synthetic */ CustomTimings(Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C41077t.m123590j() : map);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006 "}, m122960d2 = {"Lvh0/e$m0;", "", "", "x", "y", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getX", "()Ljava/lang/Number;", "b", "getY", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getWidth", "d", "getHeight", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$m0, reason: from toString */
    public static final /* data */ class PreviousRect {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number x;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number y;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number width;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number height;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$m0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$m0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$m0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final PreviousRect m244512a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number x14 = jsonObject.m53965D("x").mo53948n();
                    Number y14 = jsonObject.m53965D("y").mo53948n();
                    Number width = jsonObject.m53965D(OTUXParamsKeys.OT_UX_WIDTH).mo53948n();
                    Number height = jsonObject.m53965D(OTUXParamsKeys.OT_UX_HEIGHT).mo53948n();
                    Intrinsics.checkNotNullExpressionValue(x14, "x");
                    Intrinsics.checkNotNullExpressionValue(y14, "y");
                    Intrinsics.checkNotNullExpressionValue(width, "width");
                    Intrinsics.checkNotNullExpressionValue(height, "height");
                    return new PreviousRect(x14, y14, width, height);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type PreviousRect", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type PreviousRect", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type PreviousRect", e16);
                }
            }

            public Companion() {
            }
        }

        public PreviousRect(@NotNull Number x14, @NotNull Number y14, @NotNull Number width, @NotNull Number height) {
            Intrinsics.checkNotNullParameter(x14, "x");
            Intrinsics.checkNotNullParameter(y14, "y");
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(height, "height");
            this.x = x14;
            this.y = y14;
            this.width = width;
            this.height = height;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244511a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("x", this.x);
            c19435m.m53975y("y", this.y);
            c19435m.m53975y(OTUXParamsKeys.OT_UX_WIDTH, this.width);
            c19435m.m53975y(OTUXParamsKeys.OT_UX_HEIGHT, this.height);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreviousRect)) {
                return false;
            }
            PreviousRect previousRect = (PreviousRect) other;
            return Intrinsics.m123810e(this.x, previousRect.x) && Intrinsics.m123810e(this.y, previousRect.y) && Intrinsics.m123810e(this.width, previousRect.width) && Intrinsics.m123810e(this.height, previousRect.height);
        }

        public int hashCode() {
            return (((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + this.width.hashCode()) * 31) + this.height.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreviousRect(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$n0;", "", "Lvh0/e$o0;", "replayLevel", "<init>", "(Lvh0/e$o0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$o0;", "getReplayLevel", "()Lvh0/e$o0;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$n0, reason: from toString */
    public static final /* data */ class Privacy {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final o0 replayLevel;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$n0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$n0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$n0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Privacy m244520a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    o0.Companion companion = o0.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("replay_level").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"replay_level\").asString");
                    return new Privacy(companion.m244526a(strMo53949o));
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Privacy", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Privacy", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Privacy", e16);
                }
            }

            public Companion() {
            }
        }

        public Privacy(@NotNull o0 replayLevel) {
            Intrinsics.checkNotNullParameter(replayLevel, "replayLevel");
            this.replayLevel = replayLevel;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244519a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("replay_level", this.replayLevel.m244525i());
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Privacy) && this.replayLevel == ((Privacy) other).replayLevel;
        }

        public int hashCode() {
            return this.replayLevel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Privacy(replayLevel=" + this.replayLevel + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$o;", "", "", "devicePixelRatio", "<init>", "(Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getDevicePixelRatio", "()Ljava/lang/Number;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$o, reason: from toString */
    public static final /* data */ class DdCls {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Number devicePixelRatio;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$o$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$o;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$o$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final DdCls m244522a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("device_pixel_ratio");
                    return new DdCls(abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53948n() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type DdCls", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type DdCls", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type DdCls", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DdCls() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244521a() {
            C19435m c19435m = new C19435m();
            Number number = this.devicePixelRatio;
            if (number != null) {
                c19435m.m53975y("device_pixel_ratio", number);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DdCls) && Intrinsics.m123810e(this.devicePixelRatio, ((DdCls) other).devicePixelRatio);
        }

        public int hashCode() {
            Number number = this.devicePixelRatio;
            if (number == null) {
                return 0;
            }
            return number.hashCode();
        }

        @NotNull
        public String toString() {
            return "DdCls(devicePixelRatio=" + this.devicePixelRatio + ")";
        }

        public DdCls(Number number) {
            this.devicePixelRatio = number;
        }

        public /* synthetic */ DdCls(Number number, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : number);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/e$o0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$o0 */
    public enum o0 {
        ALLOW("allow"),
        MASK("mask"),
        MASK_USER_INPUT("mask-user-input");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$o0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$o0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$o0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final o0 m244526a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (o0 o0Var : o0.values()) {
                    if (Intrinsics.m123810e(o0Var.jsonValue, jsonString)) {
                        return o0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        o0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244525i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/e$p;", "", "Lvh0/e$l0;", "plan", "Lvh0/e$s0;", "sessionPrecondition", "<init>", "(Lvh0/e$l0;Lvh0/e$s0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$l0;", "getPlan", "()Lvh0/e$l0;", "b", "Lvh0/e$s0;", "getSessionPrecondition", "()Lvh0/e$s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$p, reason: from toString */
    public static final /* data */ class DdSession {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final l0 plan;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final s0 sessionPrecondition;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$p$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$p;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$p$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final DdSession m244528a(@NotNull C19435m jsonObject) throws JsonParseException {
                String strMo53949o;
                String strMo53949o2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("plan");
                    s0 s0VarM244546a = null;
                    l0 l0VarM244506a = (abstractC19433kM53965D == null || (strMo53949o2 = abstractC19433kM53965D.mo53949o()) == null) ? null : l0.INSTANCE.m244506a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("session_precondition");
                    if (abstractC19433kM53965D2 != null && (strMo53949o = abstractC19433kM53965D2.mo53949o()) != null) {
                        s0VarM244546a = s0.INSTANCE.m244546a(strMo53949o);
                    }
                    return new DdSession(l0VarM244506a, s0VarM244546a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type DdSession", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type DdSession", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type DdSession", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DdSession() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244527a() {
            C19435m c19435m = new C19435m();
            l0 l0Var = this.plan;
            if (l0Var != null) {
                c19435m.m53972u("plan", l0Var.m244505i());
            }
            s0 s0Var = this.sessionPrecondition;
            if (s0Var != null) {
                c19435m.m53972u("session_precondition", s0Var.m244545i());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DdSession)) {
                return false;
            }
            DdSession ddSession = (DdSession) other;
            return this.plan == ddSession.plan && this.sessionPrecondition == ddSession.sessionPrecondition;
        }

        public int hashCode() {
            l0 l0Var = this.plan;
            int iHashCode = (l0Var == null ? 0 : l0Var.hashCode()) * 31;
            s0 s0Var = this.sessionPrecondition;
            return iHashCode + (s0Var != null ? s0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DdSession(plan=" + this.plan + ", sessionPrecondition=" + this.sessionPrecondition + ")";
        }

        public DdSession(l0 l0Var, s0 s0Var) {
            this.plan = l0Var;
            this.sessionPrecondition = s0Var;
        }

        public /* synthetic */ DdSession(l0 l0Var, s0 s0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : l0Var, (i14 & 2) != 0 ? null : s0Var);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Lvh0/e$p0;", "", "", "recordsCount", "segmentsCount", "segmentsTotalRawSize", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getRecordsCount", "()Ljava/lang/Long;", "b", "getSegmentsCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSegmentsTotalRawSize", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$p0, reason: from toString */
    public static final /* data */ class ReplayStats {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Long recordsCount;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long segmentsCount;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Long segmentsTotalRawSize;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$p0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$p0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$p0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$p0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ReplayStats m244530a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("records_count");
                    Long lValueOf = abstractC19433kM53965D != null ? Long.valueOf(abstractC19433kM53965D.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("segments_count");
                    Long lValueOf2 = abstractC19433kM53965D2 != null ? Long.valueOf(abstractC19433kM53965D2.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("segments_total_raw_size");
                    return new ReplayStats(lValueOf, lValueOf2, abstractC19433kM53965D3 != null ? Long.valueOf(abstractC19433kM53965D3.mo53947m()) : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ReplayStats", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ReplayStats", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ReplayStats", e16);
                }
            }

            public Companion() {
            }
        }

        public ReplayStats() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244529a() {
            C19435m c19435m = new C19435m();
            Long l14 = this.recordsCount;
            if (l14 != null) {
                c19435m.m53975y("records_count", Long.valueOf(l14.longValue()));
            }
            Long l15 = this.segmentsCount;
            if (l15 != null) {
                c19435m.m53975y("segments_count", Long.valueOf(l15.longValue()));
            }
            Long l16 = this.segmentsTotalRawSize;
            if (l16 != null) {
                c19435m.m53975y("segments_total_raw_size", Long.valueOf(l16.longValue()));
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReplayStats)) {
                return false;
            }
            ReplayStats replayStats = (ReplayStats) other;
            return Intrinsics.m123810e(this.recordsCount, replayStats.recordsCount) && Intrinsics.m123810e(this.segmentsCount, replayStats.segmentsCount) && Intrinsics.m123810e(this.segmentsTotalRawSize, replayStats.segmentsTotalRawSize);
        }

        public int hashCode() {
            Long l14 = this.recordsCount;
            int iHashCode = (l14 == null ? 0 : l14.hashCode()) * 31;
            Long l15 = this.segmentsCount;
            int iHashCode2 = (iHashCode + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.segmentsTotalRawSize;
            return iHashCode2 + (l16 != null ? l16.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReplayStats(recordsCount=" + this.recordsCount + ", segmentsCount=" + this.segmentsCount + ", segmentsTotalRawSize=" + this.segmentsTotalRawSize + ")";
        }

        public ReplayStats(Long l14, Long l15, Long l16) {
            this.recordsCount = l14;
            this.segmentsCount = l15;
            this.segmentsTotalRawSize = l16;
        }

        public /* synthetic */ ReplayStats(Long l14, Long l15, Long l16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? 0L : l14, (i14 & 2) != 0 ? 0L : l15, (i14 & 4) != 0 ? 0L : l16);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, m122960d2 = {"Lvh0/e$q;", "", "Lvh0/e$r;", "type", "", "name", "model", "brand", "architecture", "<init>", "(Lvh0/e$r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$r;", "getType", "()Lvh0/e$r;", "b", "Ljava/lang/String;", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getModel", "d", "getBrand", "e", "getArchitecture", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$q, reason: from toString */
    public static final /* data */ class Device {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final r type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String model;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String brand;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String architecture;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$q$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$q;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$q$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Device m244532a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    r.Companion companion = r.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    r rVarM244538a = companion.m244538a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("model");
                    String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("brand");
                    String strMo53949o4 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("architecture");
                    return new Device(rVarM244538a, strMo53949o2, strMo53949o3, strMo53949o4, abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null);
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

        public Device(@NotNull r type, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.name = str;
            this.model = str2;
            this.brand = str3;
            this.architecture = str4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244531a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("type", this.type.m244537i());
            String str = this.name;
            if (str != null) {
                c19435m.m53962A("name", str);
            }
            String str2 = this.model;
            if (str2 != null) {
                c19435m.m53962A("model", str2);
            }
            String str3 = this.brand;
            if (str3 != null) {
                c19435m.m53962A("brand", str3);
            }
            String str4 = this.architecture;
            if (str4 != null) {
                c19435m.m53962A("architecture", str4);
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
            return this.type == device.type && Intrinsics.m123810e(this.name, device.name) && Intrinsics.m123810e(this.model, device.model) && Intrinsics.m123810e(this.brand, device.brand) && Intrinsics.m123810e(this.architecture, device.architecture);
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.model;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.brand;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.architecture;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Device(type=" + this.type + ", name=" + this.name + ", model=" + this.model + ", brand=" + this.brand + ", architecture=" + this.architecture + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$q0;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$q0, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$q0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$q0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$q0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Resource m244534a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Resource(jsonObject.m53965D("count").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Resource", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Resource", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Resource", e16);
                }
            }

            public Companion() {
            }
        }

        public Resource(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244533a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Resource) && this.count == ((Resource) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "Resource(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/e$r;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$r */
    public enum r {
        MOBILE("mobile"),
        DESKTOP("desktop"),
        TABLET("tablet"),
        TV("tv"),
        GAMING_CONSOLE("gaming_console"),
        BOT("bot"),
        OTHER("other");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$r$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$r;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$r$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final r m244538a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (r rVar : r.values()) {
                    if (Intrinsics.m123810e(rVar.jsonValue, jsonString)) {
                        return rVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        r(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244537i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006 "}, m122960d2 = {"Lvh0/e$r0;", "", "", "maxDepth", "maxDepthScrollTop", "maxScrollHeight", "maxScrollHeightTime", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getMaxDepth", "()Ljava/lang/Number;", "b", "getMaxDepthScrollTop", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMaxScrollHeight", "d", "getMaxScrollHeightTime", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$r0, reason: from toString */
    public static final /* data */ class Scroll {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number maxDepth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number maxDepthScrollTop;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number maxScrollHeight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number maxScrollHeightTime;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$r0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$r0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$r0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Scroll m244540a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number maxDepth = jsonObject.m53965D("max_depth").mo53948n();
                    Number maxDepthScrollTop = jsonObject.m53965D("max_depth_scroll_top").mo53948n();
                    Number maxScrollHeight = jsonObject.m53965D("max_scroll_height").mo53948n();
                    Number maxScrollHeightTime = jsonObject.m53965D("max_scroll_height_time").mo53948n();
                    Intrinsics.checkNotNullExpressionValue(maxDepth, "maxDepth");
                    Intrinsics.checkNotNullExpressionValue(maxDepthScrollTop, "maxDepthScrollTop");
                    Intrinsics.checkNotNullExpressionValue(maxScrollHeight, "maxScrollHeight");
                    Intrinsics.checkNotNullExpressionValue(maxScrollHeightTime, "maxScrollHeightTime");
                    return new Scroll(maxDepth, maxDepthScrollTop, maxScrollHeight, maxScrollHeightTime);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Scroll", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Scroll", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Scroll", e16);
                }
            }

            public Companion() {
            }
        }

        public Scroll(@NotNull Number maxDepth, @NotNull Number maxDepthScrollTop, @NotNull Number maxScrollHeight, @NotNull Number maxScrollHeightTime) {
            Intrinsics.checkNotNullParameter(maxDepth, "maxDepth");
            Intrinsics.checkNotNullParameter(maxDepthScrollTop, "maxDepthScrollTop");
            Intrinsics.checkNotNullParameter(maxScrollHeight, "maxScrollHeight");
            Intrinsics.checkNotNullParameter(maxScrollHeightTime, "maxScrollHeightTime");
            this.maxDepth = maxDepth;
            this.maxDepthScrollTop = maxDepthScrollTop;
            this.maxScrollHeight = maxScrollHeight;
            this.maxScrollHeightTime = maxScrollHeightTime;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244539a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("max_depth", this.maxDepth);
            c19435m.m53975y("max_depth_scroll_top", this.maxDepthScrollTop);
            c19435m.m53975y("max_scroll_height", this.maxScrollHeight);
            c19435m.m53975y("max_scroll_height_time", this.maxScrollHeightTime);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scroll)) {
                return false;
            }
            Scroll scroll = (Scroll) other;
            return Intrinsics.m123810e(this.maxDepth, scroll.maxDepth) && Intrinsics.m123810e(this.maxDepthScrollTop, scroll.maxDepthScrollTop) && Intrinsics.m123810e(this.maxScrollHeight, scroll.maxScrollHeight) && Intrinsics.m123810e(this.maxScrollHeightTime, scroll.maxScrollHeightTime);
        }

        public int hashCode() {
            return (((((this.maxDepth.hashCode() * 31) + this.maxDepthScrollTop.hashCode()) * 31) + this.maxScrollHeight.hashCode()) * 31) + this.maxScrollHeightTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "Scroll(maxDepth=" + this.maxDepth + ", maxDepthScrollTop=" + this.maxDepthScrollTop + ", maxScrollHeight=" + this.maxScrollHeight + ", maxScrollHeightTime=" + this.maxScrollHeightTime + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/e$s;", "", "Lvh0/e$c1;", "viewport", "Lvh0/e$r0;", "scroll", "<init>", "(Lvh0/e$c1;Lvh0/e$r0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$c1;", "getViewport", "()Lvh0/e$c1;", "b", "Lvh0/e$r0;", "getScroll", "()Lvh0/e$r0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$s, reason: from toString */
    public static final /* data */ class Display {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Viewport viewport;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Scroll scroll;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$s$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$s;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$s$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Display m244542a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("viewport");
                    Scroll scrollM244540a = null;
                    Viewport viewportM244455a = (abstractC19433kM53965D == null || (c19435mM53956k2 = abstractC19433kM53965D.m53956k()) == null) ? null : Viewport.INSTANCE.m244455a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("scroll");
                    if (abstractC19433kM53965D2 != null && (c19435mM53956k = abstractC19433kM53965D2.m53956k()) != null) {
                        scrollM244540a = Scroll.INSTANCE.m244540a(c19435mM53956k);
                    }
                    return new Display(viewportM244455a, scrollM244540a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Display", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Display", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Display", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Display() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244541a() {
            C19435m c19435m = new C19435m();
            Viewport viewport = this.viewport;
            if (viewport != null) {
                c19435m.m53972u("viewport", viewport.m244454a());
            }
            Scroll scroll = this.scroll;
            if (scroll != null) {
                c19435m.m53972u("scroll", scroll.m244539a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Display)) {
                return false;
            }
            Display display = (Display) other;
            return Intrinsics.m123810e(this.viewport, display.viewport) && Intrinsics.m123810e(this.scroll, display.scroll);
        }

        public int hashCode() {
            Viewport viewport = this.viewport;
            int iHashCode = (viewport == null ? 0 : viewport.hashCode()) * 31;
            Scroll scroll = this.scroll;
            return iHashCode + (scroll != null ? scroll.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Display(viewport=" + this.viewport + ", scroll=" + this.scroll + ")";
        }

        public Display(Viewport viewport, Scroll scroll) {
            this.viewport = viewport;
            this.scroll = scroll;
        }

        public /* synthetic */ Display(Viewport viewport, Scroll scroll, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : viewport, (i14 & 2) != 0 ? null : scroll);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/e$s0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$s0 */
    public enum s0 {
        USER_APP_LAUNCH("user_app_launch"),
        INACTIVITY_TIMEOUT("inactivity_timeout"),
        MAX_DURATION("max_duration"),
        BACKGROUND_LAUNCH("background_launch"),
        PREWARM("prewarm"),
        FROM_NON_INTERACTIVE_SESSION("from_non_interactive_session"),
        EXPLICIT_STOP("explicit_stop");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$s0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$s0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$s0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final s0 m244546a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (s0 s0Var : s0.values()) {
                    if (Intrinsics.m123810e(s0Var.jsonValue, jsonString)) {
                        return s0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        s0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244545i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007¨\u0006\u0010"}, m122960d2 = {"Lvh0/e$t;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$t */
    public enum t {
        SLOW_2G("slow-2g"),
        f318560g("2g"),
        f318561h("3g"),
        f318562i("4g");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$t$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$t;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$t$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final t m244550a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (t tVar : t.values()) {
                    if (Intrinsics.m123810e(tVar.jsonValue, jsonString)) {
                        return tVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        t(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244549i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/e$t0;", "", "", "start", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getStart", "()J", "b", "getDuration", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$t0, reason: from toString */
    public static final /* data */ class SlowFrame {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long duration;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$t0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$t0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$t0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final SlowFrame m244552a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new SlowFrame(jsonObject.m53965D("start").mo53947m(), jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type SlowFrame", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type SlowFrame", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type SlowFrame", e16);
                }
            }

            public Companion() {
            }
        }

        public SlowFrame(long j14, long j15) {
            this.start = j14;
            this.duration = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244551a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("start", Long.valueOf(this.start));
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlowFrame)) {
                return false;
            }
            SlowFrame slowFrame = (SlowFrame) other;
            return this.start == slowFrame.start && this.duration == slowFrame.duration;
        }

        public int hashCode() {
            return (Long.hashCode(this.start) * 31) + Long.hashCode(this.duration);
        }

        @NotNull
        public String toString() {
            return "SlowFrame(start=" + this.start + ", duration=" + this.duration + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$u;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$u, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$u$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$u;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$u$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Error m244554a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Error(jsonObject.m53965D("count").mo53947m());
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

        public Error(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244553a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.count == ((Error) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "Error(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lvh0/e$u0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$u0 */
    public enum u0 {
        ACTIVE(AppMeasurementSdk.ConditionalUserProperty.ACTIVE),
        PASSIVE("passive"),
        HIDDEN("hidden"),
        FROZEN("frozen"),
        TERMINATED("terminated");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$u0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$u0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$u0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$u0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final u0 m244558a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (u0 u0Var : u0.values()) {
                    if (Intrinsics.m123810e(u0Var.jsonValue, jsonString)) {
                        return u0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        u0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244557i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$v;", "", "", "timestamp", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTimestamp", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$v, reason: from toString */
    public static final /* data */ class Fbc {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timestamp;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$v$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$v;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$v$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Fbc m244560a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Fbc(jsonObject.m53965D("timestamp").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Fbc", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Fbc", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Fbc", e16);
                }
            }

            public Companion() {
            }
        }

        public Fbc(long j14) {
            this.timestamp = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244559a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("timestamp", Long.valueOf(this.timestamp));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fbc) && this.timestamp == ((Fbc) other).timestamp;
        }

        public int hashCode() {
            return Long.hashCode(this.timestamp);
        }

        @NotNull
        public String toString() {
            return "Fbc(timestamp=" + this.timestamp + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/e$v0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$v0 */
    public enum v0 {
        CONNECTED("connected"),
        NOT_CONNECTED("not_connected"),
        MAYBE("maybe");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$v0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$v0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$v0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final v0 m244564a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (v0 v0Var : v0.values()) {
                    if (Intrinsics.m123810e(v0Var.jsonValue, jsonString)) {
                        return v0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        v0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244563i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$w;", "", "", "timestamp", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTimestamp", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$w, reason: from toString */
    public static final /* data */ class Fcp {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timestamp;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$w$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$w;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$w$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Fcp m244566a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Fcp(jsonObject.m53965D("timestamp").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Fcp", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Fcp", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Fcp", e16);
                }
            }

            public Companion() {
            }
        }

        public Fcp(long j14) {
            this.timestamp = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244565a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("timestamp", Long.valueOf(this.timestamp));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Fcp) && this.timestamp == ((Fcp) other).timestamp;
        }

        public int hashCode() {
            return Long.hashCode(this.timestamp);
        }

        @NotNull
        public String toString() {
            return "Fcp(timestamp=" + this.timestamp + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lvh0/e$x;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "timestamp", "", "targetSelector", "<init>", "(JJLjava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getTimestamp", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getTargetSelector", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$x, reason: from toString */
    public static final /* data */ class Fid {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long timestamp;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String targetSelector;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$x$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$x;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$x$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Fid m244570a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    long jMo53947m = jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m();
                    long jMo53947m2 = jsonObject.m53965D("timestamp").mo53947m();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("target_selector");
                    return new Fid(jMo53947m, jMo53947m2, abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Fid", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Fid", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Fid", e16);
                }
            }

            public Companion() {
            }
        }

        public Fid(long j14, long j15, String str) {
            this.duration = j14;
            this.timestamp = j15;
            this.targetSelector = str;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244569a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("timestamp", Long.valueOf(this.timestamp));
            String str = this.targetSelector;
            if (str != null) {
                c19435m.m53962A("target_selector", str);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fid)) {
                return false;
            }
            Fid fid = (Fid) other;
            return this.duration == fid.duration && this.timestamp == fid.timestamp && Intrinsics.m123810e(this.targetSelector, fid.targetSelector);
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.duration) * 31) + Long.hashCode(this.timestamp)) * 31;
            String str = this.targetSelector;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Fid(duration=" + this.duration + ", timestamp=" + this.timestamp + ", targetSelector=" + this.targetSelector + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0019BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJX\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0011R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\"¨\u0006#"}, m122960d2 = {"Lvh0/e$x0;", "", "", "id", "name", "email", "anonymousId", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvh0/e$x0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "e", "Ljava/util/Map;", "()Ljava/util/Map;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$x0, reason: from toString */
    public static final /* data */ class Usr {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: g */
        @NotNull
        public static final String[] f318597g = {"id", "name", "email", "anonymous_id"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String email;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String anonymousId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/e$x0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$x0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$x0;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$x0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Usr m244580a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("id");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("email");
                    String strMo53949o3 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("anonymous_id");
                    String strMo53949o4 = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        if (!ArraysKt___ArraysKt.m123221O(m244581b(), entry.getKey())) {
                            String key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                            linkedHashMap.put(key, entry.getValue());
                        }
                    }
                    return new Usr(strMo53949o, strMo53949o2, strMo53949o3, strMo53949o4, linkedHashMap);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Usr", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Usr", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Usr", e16);
                }
            }

            @NotNull
            /* renamed from: b */
            public final String[] m244581b() {
                return Usr.f318597g;
            }

            public Companion() {
            }
        }

        public Usr() {
            this(null, null, null, null, null, 31, null);
        }

        /* renamed from: c */
        public static /* synthetic */ Usr m244572c(Usr usr, String str, String str2, String str3, String str4, Map map, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = usr.id;
            }
            if ((i14 & 2) != 0) {
                str2 = usr.name;
            }
            if ((i14 & 4) != 0) {
                str3 = usr.email;
            }
            if ((i14 & 8) != 0) {
                str4 = usr.anonymousId;
            }
            if ((i14 & 16) != 0) {
                map = usr.additionalProperties;
            }
            Map map2 = map;
            String str5 = str3;
            return usr.m244573b(str, str2, str5, str4, map2);
        }

        @NotNull
        /* renamed from: b */
        public final Usr m244573b(String id4, String name, String email, String anonymousId, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new Usr(id4, name, email, anonymousId, additionalProperties);
        }

        @NotNull
        /* renamed from: d */
        public final Map<String, Object> m244574d() {
            return this.additionalProperties;
        }

        /* renamed from: e, reason: from getter */
        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Usr)) {
                return false;
            }
            Usr usr = (Usr) other;
            return Intrinsics.m123810e(this.id, usr.id) && Intrinsics.m123810e(this.name, usr.name) && Intrinsics.m123810e(this.email, usr.email) && Intrinsics.m123810e(this.anonymousId, usr.anonymousId) && Intrinsics.m123810e(this.additionalProperties, usr.additionalProperties);
        }

        /* renamed from: f, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* renamed from: g, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: h, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.email;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.anonymousId;
            return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.additionalProperties.hashCode();
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244579i() {
            C19435m c19435m = new C19435m();
            String str = this.id;
            if (str != null) {
                c19435m.m53962A("id", str);
            }
            String str2 = this.name;
            if (str2 != null) {
                c19435m.m53962A("name", str2);
            }
            String str3 = this.email;
            if (str3 != null) {
                c19435m.m53962A("email", str3);
            }
            String str4 = this.anonymousId;
            if (str4 != null) {
                c19435m.m53962A("anonymous_id", str4);
            }
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f318597g, key)) {
                    c19435m.m53972u(key, C29925c.f111649a.m89291b(value));
                }
            }
            return c19435m;
        }

        @NotNull
        public String toString() {
            return "Usr(id=" + this.id + ", name=" + this.name + ", email=" + this.email + ", anonymousId=" + this.anonymousId + ", additionalProperties=" + this.additionalProperties + ")";
        }

        public Usr(String str, String str2, String str3, String str4, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            this.id = str;
            this.name = str2;
            this.email = str3;
            this.anonymousId = str4;
            this.additionalProperties = additionalProperties;
        }

        public /* synthetic */ Usr(String str, String str2, String str3, String str4, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? new LinkedHashMap() : map);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/e$z;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$z, reason: from toString */
    public static final /* data */ class FrozenFrame {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$z$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$z;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$z$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final FrozenFrame m244589a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new FrozenFrame(jsonObject.m53965D("count").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type FrozenFrame", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type FrozenFrame", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type FrozenFrame", e16);
                }
            }

            public Companion() {
            }
        }

        public FrozenFrame(long j14) {
            this.count = j14;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244588a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("count", Long.valueOf(this.count));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FrozenFrame) && this.count == ((FrozenFrame) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        @NotNull
        public String toString() {
            return "FrozenFrame(count=" + this.count + ")";
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/e$z0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$z0 */
    public enum z0 {
        USER(RewardsTrackingProviderFactoryKt.USER),
        SYNTHETICS("synthetics"),
        CI_TEST("ci_test");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$z0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/e$z0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/e$z0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$z0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final z0 m244593a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (z0 z0Var : z0.values()) {
                    if (Intrinsics.m123810e(z0Var.jsonValue, jsonString)) {
                        return z0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        z0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244592i() {
            return new C19437o(this.jsonValue);
        }
    }

    public ViewEvent(long j14, @NotNull Application application, String str, String str2, String str3, String str4, @NotNull ViewEventSession session, a1 a1Var, @NotNull ViewEventView view, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, @NotNull Dd dd4, Context context, Container container, Context context2, Privacy privacy) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dd4, "dd");
        this.date = j14;
        this.application = application;
        this.service = str;
        this.version = str2;
        this.buildVersion = str3;
        this.buildId = str4;
        this.session = session;
        this.source = a1Var;
        this.view = view;
        this.usr = usr;
        this.account = account;
        this.connectivity = connectivity;
        this.display = display;
        this.synthetics = synthetics;
        this.ciTest = ciTest;
        this.os = os4;
        this.device = device;
        this.dd = dd4;
        this.context = context;
        this.container = container;
        this.featureFlags = context2;
        this.privacy = privacy;
        this.type = "view";
    }

    /* renamed from: b */
    public static /* synthetic */ ViewEvent m244410b(ViewEvent viewEvent, long j14, Application application, String str, String str2, String str3, String str4, ViewEventSession viewEventSession, a1 a1Var, ViewEventView viewEventView, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, Dd dd4, Context context, Container container, Context context2, Privacy privacy, int i14, Object obj) {
        Privacy privacy2;
        Context context3;
        long j15 = (i14 & 1) != 0 ? viewEvent.date : j14;
        Application application2 = (i14 & 2) != 0 ? viewEvent.application : application;
        String str5 = (i14 & 4) != 0 ? viewEvent.service : str;
        String str6 = (i14 & 8) != 0 ? viewEvent.version : str2;
        String str7 = (i14 & 16) != 0 ? viewEvent.buildVersion : str3;
        String str8 = (i14 & 32) != 0 ? viewEvent.buildId : str4;
        ViewEventSession viewEventSession2 = (i14 & 64) != 0 ? viewEvent.session : viewEventSession;
        a1 a1Var2 = (i14 & 128) != 0 ? viewEvent.source : a1Var;
        ViewEventView viewEventView2 = (i14 & 256) != 0 ? viewEvent.view : viewEventView;
        Usr usr2 = (i14 & 512) != 0 ? viewEvent.usr : usr;
        Account account2 = (i14 & 1024) != 0 ? viewEvent.account : account;
        Connectivity connectivity2 = (i14 & 2048) != 0 ? viewEvent.connectivity : connectivity;
        Display display2 = (i14 & 4096) != 0 ? viewEvent.display : display;
        long j16 = j15;
        Synthetics synthetics2 = (i14 & Segment.SIZE) != 0 ? viewEvent.synthetics : synthetics;
        CiTest ciTest2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? viewEvent.ciTest : ciTest;
        Os os5 = (i14 & 32768) != 0 ? viewEvent.os : os4;
        Device device2 = (i14 & 65536) != 0 ? viewEvent.device : device;
        Dd dd5 = (i14 & 131072) != 0 ? viewEvent.dd : dd4;
        Context context4 = (i14 & 262144) != 0 ? viewEvent.context : context;
        Container container2 = (i14 & 524288) != 0 ? viewEvent.container : container;
        Context context5 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? viewEvent.featureFlags : context2;
        if ((i14 & 2097152) != 0) {
            context3 = context5;
            privacy2 = viewEvent.privacy;
        } else {
            privacy2 = privacy;
            context3 = context5;
        }
        return viewEvent.m244411a(j16, application2, str5, str6, str7, str8, viewEventSession2, a1Var2, viewEventView2, usr2, account2, connectivity2, display2, synthetics2, ciTest2, os5, device2, dd5, context4, container2, context3, privacy2);
    }

    @NotNull
    /* renamed from: a */
    public final ViewEvent m244411a(long date, @NotNull Application application, String service, String version, String buildVersion, String buildId, @NotNull ViewEventSession session, a1 source, @NotNull ViewEventView view, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, @NotNull Dd dd4, Context context, Container container, Context featureFlags, Privacy privacy) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dd4, "dd");
        return new ViewEvent(date, application, service, version, buildVersion, buildId, session, source, view, usr, account, connectivity, display, synthetics, ciTest, os4, device, dd4, context, container, featureFlags, privacy);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }

    /* renamed from: d, reason: from getter */
    public final Connectivity getConnectivity() {
        return this.connectivity;
    }

    /* renamed from: e, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewEvent)) {
            return false;
        }
        ViewEvent viewEvent = (ViewEvent) other;
        return this.date == viewEvent.date && Intrinsics.m123810e(this.application, viewEvent.application) && Intrinsics.m123810e(this.service, viewEvent.service) && Intrinsics.m123810e(this.version, viewEvent.version) && Intrinsics.m123810e(this.buildVersion, viewEvent.buildVersion) && Intrinsics.m123810e(this.buildId, viewEvent.buildId) && Intrinsics.m123810e(this.session, viewEvent.session) && this.source == viewEvent.source && Intrinsics.m123810e(this.view, viewEvent.view) && Intrinsics.m123810e(this.usr, viewEvent.usr) && Intrinsics.m123810e(this.account, viewEvent.account) && Intrinsics.m123810e(this.connectivity, viewEvent.connectivity) && Intrinsics.m123810e(this.display, viewEvent.display) && Intrinsics.m123810e(this.synthetics, viewEvent.synthetics) && Intrinsics.m123810e(this.ciTest, viewEvent.ciTest) && Intrinsics.m123810e(this.os, viewEvent.os) && Intrinsics.m123810e(this.device, viewEvent.device) && Intrinsics.m123810e(this.dd, viewEvent.dd) && Intrinsics.m123810e(this.context, viewEvent.context) && Intrinsics.m123810e(this.container, viewEvent.container) && Intrinsics.m123810e(this.featureFlags, viewEvent.featureFlags) && Intrinsics.m123810e(this.privacy, viewEvent.privacy);
    }

    /* renamed from: f, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Dd getDd() {
        return this.dd;
    }

    /* renamed from: h, reason: from getter */
    public final String getService() {
        return this.service;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.date) * 31) + this.application.hashCode()) * 31;
        String str = this.service;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.version;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buildVersion;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buildId;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.session.hashCode()) * 31;
        a1 a1Var = this.source;
        int iHashCode6 = (((iHashCode5 + (a1Var == null ? 0 : a1Var.hashCode())) * 31) + this.view.hashCode()) * 31;
        Usr usr = this.usr;
        int iHashCode7 = (iHashCode6 + (usr == null ? 0 : usr.hashCode())) * 31;
        Account account = this.account;
        int iHashCode8 = (iHashCode7 + (account == null ? 0 : account.hashCode())) * 31;
        Connectivity connectivity = this.connectivity;
        int iHashCode9 = (iHashCode8 + (connectivity == null ? 0 : connectivity.hashCode())) * 31;
        Display display = this.display;
        int iHashCode10 = (iHashCode9 + (display == null ? 0 : display.hashCode())) * 31;
        Synthetics synthetics = this.synthetics;
        int iHashCode11 = (iHashCode10 + (synthetics == null ? 0 : synthetics.hashCode())) * 31;
        CiTest ciTest = this.ciTest;
        int iHashCode12 = (iHashCode11 + (ciTest == null ? 0 : ciTest.hashCode())) * 31;
        Os os4 = this.os;
        int iHashCode13 = (iHashCode12 + (os4 == null ? 0 : os4.hashCode())) * 31;
        Device device = this.device;
        int iHashCode14 = (((iHashCode13 + (device == null ? 0 : device.hashCode())) * 31) + this.dd.hashCode()) * 31;
        Context context = this.context;
        int iHashCode15 = (iHashCode14 + (context == null ? 0 : context.hashCode())) * 31;
        Container container = this.container;
        int iHashCode16 = (iHashCode15 + (container == null ? 0 : container.hashCode())) * 31;
        Context context2 = this.featureFlags;
        int iHashCode17 = (iHashCode16 + (context2 == null ? 0 : context2.hashCode())) * 31;
        Privacy privacy = this.privacy;
        return iHashCode17 + (privacy != null ? privacy.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final ViewEventSession getSession() {
        return this.session;
    }

    /* renamed from: j, reason: from getter */
    public final a1 getSource() {
        return this.source;
    }

    /* renamed from: k, reason: from getter */
    public final Usr getUsr() {
        return this.usr;
    }

    /* renamed from: l, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final ViewEventView getView() {
        return this.view;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC19433k m244423n() {
        C19435m c19435m = new C19435m();
        c19435m.m53975y("date", Long.valueOf(this.date));
        c19435m.m53972u("application", this.application.m244450b());
        String str = this.service;
        if (str != null) {
            c19435m.m53962A("service", str);
        }
        String str2 = this.version;
        if (str2 != null) {
            c19435m.m53962A("version", str2);
        }
        String str3 = this.buildVersion;
        if (str3 != null) {
            c19435m.m53962A("build_version", str3);
        }
        String str4 = this.buildId;
        if (str4 != null) {
            c19435m.m53962A("build_id", str4);
        }
        c19435m.m53972u("session", this.session.m244586c());
        a1 a1Var = this.source;
        if (a1Var != null) {
            c19435m.m53972u("source", a1Var.m244432i());
        }
        c19435m.m53972u("view", this.view.m244447j());
        Usr usr = this.usr;
        if (usr != null) {
            c19435m.m53972u("usr", usr.m244579i());
        }
        Account account = this.account;
        if (account != null) {
            c19435m.m53972u(ClickstreamConstants.ACCOUNT_CATEGORY, account.m244425b());
        }
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            c19435m.m53972u("connectivity", connectivity.m244481d());
        }
        Display display = this.display;
        if (display != null) {
            c19435m.m53972u(LayoutGridElement.JSON_PROPERTY_DISPLAY, display.m244541a());
        }
        Synthetics synthetics = this.synthetics;
        if (synthetics != null) {
            c19435m.m53972u("synthetics", synthetics.m244567a());
        }
        CiTest ciTest = this.ciTest;
        if (ciTest != null) {
            c19435m.m53972u("ci_test", ciTest.m244464a());
        }
        Os os4 = this.os;
        if (os4 != null) {
            c19435m.m53972u("os", os4.m244483a());
        }
        Device device = this.device;
        if (device != null) {
            c19435m.m53972u("device", device.m244531a());
        }
        c19435m.m53972u("_dd", this.dd.m244517e());
        Context context = this.context;
        if (context != null) {
            c19435m.m53972u("context", context.m244495c());
        }
        Container container = this.container;
        if (container != null) {
            c19435m.m53972u("container", container.m244485a());
        }
        c19435m.m53962A("type", this.type);
        Context context2 = this.featureFlags;
        if (context2 != null) {
            c19435m.m53972u("feature_flags", context2.m244495c());
        }
        Privacy privacy = this.privacy;
        if (privacy != null) {
            c19435m.m53972u("privacy", privacy.m244519a());
        }
        return c19435m;
    }

    @NotNull
    public String toString() {
        return "ViewEvent(date=" + this.date + ", application=" + this.application + ", service=" + this.service + ", version=" + this.version + ", buildVersion=" + this.buildVersion + ", buildId=" + this.buildId + ", session=" + this.session + ", source=" + this.source + ", view=" + this.view + ", usr=" + this.usr + ", account=" + this.account + ", connectivity=" + this.connectivity + ", display=" + this.display + ", synthetics=" + this.synthetics + ", ciTest=" + this.ciTest + ", os=" + this.os + ", device=" + this.device + ", dd=" + this.dd + ", context=" + this.context + ", container=" + this.container + ", featureFlags=" + this.featureFlags + ", privacy=" + this.privacy + ")";
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lvh0/e$g;", "", "", "sessionSampleRate", "sessionReplaySampleRate", "", "startSessionReplayRecordingManually", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Number;", "()Ljava/lang/Number;", "getSessionReplaySampleRate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getStartSessionReplayRecordingManually", "()Ljava/lang/Boolean;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$g, reason: from toString */
    public static final /* data */ class Configuration {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number sessionSampleRate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Number sessionReplaySampleRate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean startSessionReplayRecordingManually;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$g$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$g;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$g$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Configuration m244475a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number sessionSampleRate = jsonObject.m53965D("session_sample_rate").mo53948n();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("session_replay_sample_rate");
                    Number numberMo53948n = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("start_session_replay_recording_manually");
                    Boolean boolValueOf = abstractC19433kM53965D2 != null ? Boolean.valueOf(abstractC19433kM53965D2.mo53945b()) : null;
                    Intrinsics.checkNotNullExpressionValue(sessionSampleRate, "sessionSampleRate");
                    return new Configuration(sessionSampleRate, numberMo53948n, boolValueOf);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Configuration", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Configuration", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Configuration", e16);
                }
            }

            public Companion() {
            }
        }

        public Configuration(@NotNull Number sessionSampleRate, Number number, Boolean bool) {
            Intrinsics.checkNotNullParameter(sessionSampleRate, "sessionSampleRate");
            this.sessionSampleRate = sessionSampleRate;
            this.sessionReplaySampleRate = number;
            this.startSessionReplayRecordingManually = bool;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Number getSessionSampleRate() {
            return this.sessionSampleRate;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC19433k m244474b() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("session_sample_rate", this.sessionSampleRate);
            Number number = this.sessionReplaySampleRate;
            if (number != null) {
                c19435m.m53975y("session_replay_sample_rate", number);
            }
            Boolean bool = this.startSessionReplayRecordingManually;
            if (bool != null) {
                c19435m.m53973v("start_session_replay_recording_manually", bool);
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
            return Intrinsics.m123810e(this.sessionSampleRate, configuration.sessionSampleRate) && Intrinsics.m123810e(this.sessionReplaySampleRate, configuration.sessionReplaySampleRate) && Intrinsics.m123810e(this.startSessionReplayRecordingManually, configuration.startSessionReplayRecordingManually);
        }

        public int hashCode() {
            int iHashCode = this.sessionSampleRate.hashCode() * 31;
            Number number = this.sessionReplaySampleRate;
            int iHashCode2 = (iHashCode + (number == null ? 0 : number.hashCode())) * 31;
            Boolean bool = this.startSessionReplayRecordingManually;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Configuration(sessionSampleRate=" + this.sessionSampleRate + ", sessionReplaySampleRate=" + this.sessionReplaySampleRate + ", startSessionReplayRecordingManually=" + this.startSessionReplayRecordingManually + ")";
        }

        public /* synthetic */ Configuration(Number number, Number number2, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(number, (i14 & 2) != 0 ? null : number2, (i14 & 4) != 0 ? null : bool);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\nB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/e$w0;", "", "", "testId", "resultId", "", "injected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTestId", "b", "getResultId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getInjected", "()Ljava/lang/Boolean;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$w0, reason: from toString */
    public static final /* data */ class Synthetics {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String testId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String resultId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean injected;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$w0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$w0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$w0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Synthetics m244568a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String testId = jsonObject.m53965D("test_id").mo53949o();
                    String resultId = jsonObject.m53965D("result_id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("injected");
                    Boolean boolValueOf = abstractC19433kM53965D != null ? Boolean.valueOf(abstractC19433kM53965D.mo53945b()) : null;
                    Intrinsics.checkNotNullExpressionValue(testId, "testId");
                    Intrinsics.checkNotNullExpressionValue(resultId, "resultId");
                    return new Synthetics(testId, resultId, boolValueOf);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Synthetics", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Synthetics", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Synthetics", e16);
                }
            }

            public Companion() {
            }
        }

        public Synthetics(@NotNull String testId, @NotNull String resultId, Boolean bool) {
            Intrinsics.checkNotNullParameter(testId, "testId");
            Intrinsics.checkNotNullParameter(resultId, "resultId");
            this.testId = testId;
            this.resultId = resultId;
            this.injected = bool;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244567a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("test_id", this.testId);
            c19435m.m53962A("result_id", this.resultId);
            Boolean bool = this.injected;
            if (bool != null) {
                c19435m.m53973v("injected", bool);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Synthetics)) {
                return false;
            }
            Synthetics synthetics = (Synthetics) other;
            return Intrinsics.m123810e(this.testId, synthetics.testId) && Intrinsics.m123810e(this.resultId, synthetics.resultId) && Intrinsics.m123810e(this.injected, synthetics.injected);
        }

        public int hashCode() {
            int iHashCode = ((this.testId.hashCode() * 31) + this.resultId.hashCode()) * 31;
            Boolean bool = this.injected;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "Synthetics(testId=" + this.testId + ", resultId=" + this.resultId + ", injected=" + this.injected + ")";
        }

        public /* synthetic */ Synthetics(String str, String str2, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : bool);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001\u001aB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006'"}, m122960d2 = {"Lvh0/e$h;", "", "Lvh0/e$v0;", "status", "", "Lvh0/e$d0;", "interfaces", "Lvh0/e$t;", "effectiveType", "Lvh0/e$d;", "cellular", "<init>", "(Lvh0/e$v0;Ljava/util/List;Lvh0/e$t;Lvh0/e$d;)V", "Lcom/google/gson/k;", "d", "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvh0/e$v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lvh0/e$v0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "Lvh0/e$t;", "getEffectiveType", "()Lvh0/e$t;", "Lvh0/e$d;", "()Lvh0/e$d;", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$h, reason: from toString */
    public static final /* data */ class Connectivity {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final v0 status;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<d0> interfaces;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final t effectiveType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Cellular cellular;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$h$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$h;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$h$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Connectivity m244482a(@NotNull C19435m jsonObject) throws JsonParseException {
                ArrayList arrayList;
                C19435m c19435mM53956k;
                String strMo53949o;
                C19430h c19430hM53955j;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    v0.Companion companion = v0.INSTANCE;
                    String strMo53949o2 = jsonObject.m53965D("status").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o2, "jsonObject.get(\"status\").asString");
                    v0 v0VarM244564a = companion.m244564a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("interfaces");
                    Cellular cellularM244459a = null;
                    if (abstractC19433kM53965D == null || (c19430hM53955j = abstractC19433kM53965D.m53955j()) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c19430hM53955j.size());
                        for (AbstractC19433k abstractC19433k : c19430hM53955j) {
                            d0.Companion companion2 = d0.INSTANCE;
                            String strMo53949o3 = abstractC19433k.mo53949o();
                            Intrinsics.checkNotNullExpressionValue(strMo53949o3, "it.asString");
                            arrayList.add(companion2.m244463a(strMo53949o3));
                        }
                    }
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("effective_type");
                    t tVarM244550a = (abstractC19433kM53965D2 == null || (strMo53949o = abstractC19433kM53965D2.mo53949o()) == null) ? null : t.INSTANCE.m244550a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("cellular");
                    if (abstractC19433kM53965D3 != null && (c19435mM53956k = abstractC19433kM53965D3.m53956k()) != null) {
                        cellularM244459a = Cellular.INSTANCE.m244459a(c19435mM53956k);
                    }
                    return new Connectivity(v0VarM244564a, arrayList, tVarM244550a, cellularM244459a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Connectivity", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Connectivity", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Connectivity", e16);
                }
            }

            public Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Connectivity(@NotNull v0 status, List<? extends d0> list, t tVar, Cellular cellular) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.interfaces = list;
            this.effectiveType = tVar;
            this.cellular = cellular;
        }

        /* renamed from: a, reason: from getter */
        public final Cellular getCellular() {
            return this.cellular;
        }

        /* renamed from: b */
        public final List<d0> m244479b() {
            return this.interfaces;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final v0 getStatus() {
            return this.status;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC19433k m244481d() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("status", this.status.m244563i());
            List<d0> list = this.interfaces;
            if (list != null) {
                C19430h c19430h = new C19430h(list.size());
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(((d0) it.next()).m244462i());
                }
                c19435m.m53972u("interfaces", c19430h);
            }
            t tVar = this.effectiveType;
            if (tVar != null) {
                c19435m.m53972u("effective_type", tVar.m244549i());
            }
            Cellular cellular = this.cellular;
            if (cellular != null) {
                c19435m.m53972u("cellular", cellular.m244458c());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connectivity)) {
                return false;
            }
            Connectivity connectivity = (Connectivity) other;
            return this.status == connectivity.status && Intrinsics.m123810e(this.interfaces, connectivity.interfaces) && this.effectiveType == connectivity.effectiveType && Intrinsics.m123810e(this.cellular, connectivity.cellular);
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            List<d0> list = this.interfaces;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            t tVar = this.effectiveType;
            int iHashCode3 = (iHashCode2 + (tVar == null ? 0 : tVar.hashCode())) * 31;
            Cellular cellular = this.cellular;
            return iHashCode3 + (cellular != null ? cellular.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Connectivity(status=" + this.status + ", interfaces=" + this.interfaces + ", effectiveType=" + this.effectiveType + ", cellular=" + this.cellular + ")";
        }

        public /* synthetic */ Connectivity(v0 v0Var, List list, t tVar, Cellular cellular, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(v0Var, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : tVar, (i14 & 8) != 0 ? null : cellular);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lvh0/e$h0;", "", "", "name", "version", "build", "versionMajor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "b", "getVersion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getBuild", "d", "getVersionMajor", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$h0, reason: from toString */
    public static final /* data */ class Os {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String version;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String build;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String versionMajor;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$h0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$h0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$h0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Os m244484a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String name = jsonObject.m53965D("name").mo53949o();
                    String version = jsonObject.m53965D("version").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("build");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    String versionMajor = jsonObject.m53965D("version_major").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Intrinsics.checkNotNullExpressionValue(version, "version");
                    Intrinsics.checkNotNullExpressionValue(versionMajor, "versionMajor");
                    return new Os(name, version, strMo53949o, versionMajor);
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

        public Os(@NotNull String name, @NotNull String version, String str, @NotNull String versionMajor) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(versionMajor, "versionMajor");
            this.name = name;
            this.version = version;
            this.build = str;
            this.versionMajor = versionMajor;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244483a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("name", this.name);
            c19435m.m53962A("version", this.version);
            String str = this.build;
            if (str != null) {
                c19435m.m53962A("build", str);
            }
            c19435m.m53962A("version_major", this.versionMajor);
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
            return Intrinsics.m123810e(this.name, os4.name) && Intrinsics.m123810e(this.version, os4.version) && Intrinsics.m123810e(this.build, os4.build) && Intrinsics.m123810e(this.versionMajor, os4.versionMajor);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.version.hashCode()) * 31;
            String str = this.build;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.versionMajor.hashCode();
        }

        @NotNull
        public String toString() {
            return "Os(name=" + this.name + ", version=" + this.version + ", build=" + this.build + ", versionMajor=" + this.versionMajor + ")";
        }

        public /* synthetic */ Os(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? null : str3, str4);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006 "}, m122960d2 = {"Lvh0/e$y;", "", "", "min", "max", "average", "metricMax", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getMin", "()Ljava/lang/Number;", "b", "getMax", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAverage", "d", "getMetricMax", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$y, reason: from toString */
    public static final /* data */ class FlutterBuildTime {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number min;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number max;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number average;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Number metricMax;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$y$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$y;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$y$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final FlutterBuildTime m244583a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number min = jsonObject.m53965D("min").mo53948n();
                    Number max = jsonObject.m53965D("max").mo53948n();
                    Number average = jsonObject.m53965D("average").mo53948n();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("metric_max");
                    Number numberMo53948n = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53948n() : null;
                    Intrinsics.checkNotNullExpressionValue(min, "min");
                    Intrinsics.checkNotNullExpressionValue(max, "max");
                    Intrinsics.checkNotNullExpressionValue(average, "average");
                    return new FlutterBuildTime(min, max, average, numberMo53948n);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type FlutterBuildTime", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type FlutterBuildTime", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type FlutterBuildTime", e16);
                }
            }

            public Companion() {
            }
        }

        public FlutterBuildTime(@NotNull Number min, @NotNull Number max, @NotNull Number average, Number number) {
            Intrinsics.checkNotNullParameter(min, "min");
            Intrinsics.checkNotNullParameter(max, "max");
            Intrinsics.checkNotNullParameter(average, "average");
            this.min = min;
            this.max = max;
            this.average = average;
            this.metricMax = number;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244582a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("min", this.min);
            c19435m.m53975y("max", this.max);
            c19435m.m53975y("average", this.average);
            Number number = this.metricMax;
            if (number != null) {
                c19435m.m53975y("metric_max", number);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlutterBuildTime)) {
                return false;
            }
            FlutterBuildTime flutterBuildTime = (FlutterBuildTime) other;
            return Intrinsics.m123810e(this.min, flutterBuildTime.min) && Intrinsics.m123810e(this.max, flutterBuildTime.max) && Intrinsics.m123810e(this.average, flutterBuildTime.average) && Intrinsics.m123810e(this.metricMax, flutterBuildTime.metricMax);
        }

        public int hashCode() {
            int iHashCode = ((((this.min.hashCode() * 31) + this.max.hashCode()) * 31) + this.average.hashCode()) * 31;
            Number number = this.metricMax;
            return iHashCode + (number == null ? 0 : number.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlutterBuildTime(min=" + this.min + ", max=" + this.max + ", average=" + this.average + ", metricMax=" + this.metricMax + ")";
        }

        public /* synthetic */ FlutterBuildTime(Number number, Number number2, Number number3, Number number4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(number, number2, number3, (i14 & 8) != 0 ? null : number4);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\u0017B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\b\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001e¨\u0006#"}, m122960d2 = {"Lvh0/e$y0;", "", "", "id", "Lvh0/e$z0;", "type", "", "hasReplay", "isActive", "sampledForReplay", "<init>", "(Ljava/lang/String;Lvh0/e$z0;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lvh0/e$z0;", "getType", "()Lvh0/e$z0;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "d", "e", "getSampledForReplay", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.e$y0, reason: from toString */
    public static final /* data */ class ViewEventSession {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final z0 type;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean hasReplay;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean isActive;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Boolean sampledForReplay;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$y0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$y0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$y0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.e$y0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ViewEventSession m244587a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    z0.Companion companion = z0.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    z0 z0VarM244593a = companion.m244593a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("has_replay");
                    Boolean boolValueOf = abstractC19433kM53965D != null ? Boolean.valueOf(abstractC19433kM53965D.mo53945b()) : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("is_active");
                    Boolean boolValueOf2 = abstractC19433kM53965D2 != null ? Boolean.valueOf(abstractC19433kM53965D2.mo53945b()) : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("sampled_for_replay");
                    Boolean boolValueOf3 = abstractC19433kM53965D3 != null ? Boolean.valueOf(abstractC19433kM53965D3.mo53945b()) : null;
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new ViewEventSession(id4, z0VarM244593a, boolValueOf, boolValueOf2, boolValueOf3);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ViewEventSession", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ViewEventSession", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ViewEventSession", e16);
                }
            }

            public Companion() {
            }
        }

        public ViewEventSession(@NotNull String id4, @NotNull z0 type, Boolean bool, Boolean bool2, Boolean bool3) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            this.id = id4;
            this.type = type;
            this.hasReplay = bool;
            this.isActive = bool2;
            this.sampledForReplay = bool3;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getHasReplay() {
            return this.hasReplay;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244586c() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            c19435m.m53972u("type", this.type.m244592i());
            Boolean bool = this.hasReplay;
            if (bool != null) {
                c19435m.m53973v("has_replay", bool);
            }
            Boolean bool2 = this.isActive;
            if (bool2 != null) {
                c19435m.m53973v("is_active", bool2);
            }
            Boolean bool3 = this.sampledForReplay;
            if (bool3 != null) {
                c19435m.m53973v("sampled_for_replay", bool3);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewEventSession)) {
                return false;
            }
            ViewEventSession viewEventSession = (ViewEventSession) other;
            return Intrinsics.m123810e(this.id, viewEventSession.id) && this.type == viewEventSession.type && Intrinsics.m123810e(this.hasReplay, viewEventSession.hasReplay) && Intrinsics.m123810e(this.isActive, viewEventSession.isActive) && Intrinsics.m123810e(this.sampledForReplay, viewEventSession.sampledForReplay);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
            Boolean bool = this.hasReplay;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isActive;
            int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.sampledForReplay;
            return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ViewEventSession(id=" + this.id + ", type=" + this.type + ", hasReplay=" + this.hasReplay + ", isActive=" + this.isActive + ", sampledForReplay=" + this.sampledForReplay + ")";
        }

        public /* synthetic */ ViewEventSession(String str, z0 z0Var, Boolean bool, Boolean bool2, Boolean bool3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z0Var, (i14 & 4) != 0 ? null : bool, (i14 & 8) != 0 ? Boolean.TRUE : bool2, (i14 & 16) != 0 ? null : bool3);
        }
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u0000 ;2\u00020\u0001:\u0001\u0016B]\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015Jh\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010:\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b8\u0010+\u001a\u0004\b9\u0010,¨\u0006<"}, m122960d2 = {"Lvh0/e$n;", "", "Lvh0/e$p;", "session", "Lvh0/e$g;", "configuration", "", "browserSdkVersion", "", "documentVersion", "", "Lvh0/e$i0;", "pageStates", "Lvh0/e$p0;", "replayStats", "Lvh0/e$o;", "cls", "<init>", "(Lvh0/e$p;Lvh0/e$g;Ljava/lang/String;JLjava/util/List;Lvh0/e$p0;Lvh0/e$o;)V", "Lcom/google/gson/k;", "e", "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvh0/e$p;Lvh0/e$g;Ljava/lang/String;JLjava/util/List;Lvh0/e$p0;Lvh0/e$o;)Lvh0/e$n;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/e$p;", "getSession", "()Lvh0/e$p;", "b", "Lvh0/e$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lvh0/e$g;", "Ljava/lang/String;", "getBrowserSdkVersion", "d", "J", "()J", "Ljava/util/List;", "getPageStates", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lvh0/e$p0;", "getReplayStats", "()Lvh0/e$p0;", "g", "Lvh0/e$o;", "getCls", "()Lvh0/e$o;", "h", "getFormatVersion", "formatVersion", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$n, reason: from toString */
    public static final /* data */ class Dd {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DdSession session;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Configuration configuration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String browserSdkVersion;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final long documentVersion;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<PageState> pageStates;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ReplayStats replayStats;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final DdCls cls;

        /* renamed from: h, reason: from kotlin metadata */
        public final long formatVersion;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$n$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$n;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$n$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Dd m244518a(@NotNull C19435m jsonObject) throws JsonParseException {
                ArrayList arrayList;
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                C19430h c19430hM53955j;
                C19435m c19435mM53956k3;
                C19435m c19435mM53956k4;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    long jMo53947m = jsonObject.m53965D("format_version").mo53947m();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("session");
                    DdCls ddClsM244522a = null;
                    DdSession ddSessionM244528a = (abstractC19433kM53965D == null || (c19435mM53956k4 = abstractC19433kM53965D.m53956k()) == null) ? null : DdSession.INSTANCE.m244528a(c19435mM53956k4);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("configuration");
                    Configuration configurationM244475a = (abstractC19433kM53965D2 == null || (c19435mM53956k3 = abstractC19433kM53965D2.m53956k()) == null) ? null : Configuration.INSTANCE.m244475a(c19435mM53956k3);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("browser_sdk_version");
                    String strMo53949o = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    long jMo53947m2 = jsonObject.m53965D("document_version").mo53947m();
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("page_states");
                    if (abstractC19433kM53965D4 == null || (c19430hM53955j = abstractC19433kM53965D4.m53955j()) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c19430hM53955j.size());
                        for (AbstractC19433k abstractC19433k : c19430hM53955j) {
                            PageState.Companion companion = PageState.INSTANCE;
                            C19435m c19435mM53956k5 = abstractC19433k.m53956k();
                            Intrinsics.checkNotNullExpressionValue(c19435mM53956k5, "it.asJsonObject");
                            arrayList.add(companion.m244488a(c19435mM53956k5));
                        }
                    }
                    AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("replay_stats");
                    ReplayStats replayStatsM244530a = (abstractC19433kM53965D5 == null || (c19435mM53956k2 = abstractC19433kM53965D5.m53956k()) == null) ? null : ReplayStats.INSTANCE.m244530a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("cls");
                    if (abstractC19433kM53965D6 != null && (c19435mM53956k = abstractC19433kM53965D6.m53956k()) != null) {
                        ddClsM244522a = DdCls.INSTANCE.m244522a(c19435mM53956k);
                    }
                    if (jMo53947m == 2) {
                        return new Dd(ddSessionM244528a, configurationM244475a, strMo53949o, jMo53947m2, arrayList, replayStatsM244530a, ddClsM244522a);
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

        public Dd(DdSession ddSession, Configuration configuration, String str, long j14, List<PageState> list, ReplayStats replayStats, DdCls ddCls) {
            this.session = ddSession;
            this.configuration = configuration;
            this.browserSdkVersion = str;
            this.documentVersion = j14;
            this.pageStates = list;
            this.replayStats = replayStats;
            this.cls = ddCls;
            this.formatVersion = 2L;
        }

        /* renamed from: b */
        public static /* synthetic */ Dd m244513b(Dd dd4, DdSession ddSession, Configuration configuration, String str, long j14, List list, ReplayStats replayStats, DdCls ddCls, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                ddSession = dd4.session;
            }
            if ((i14 & 2) != 0) {
                configuration = dd4.configuration;
            }
            if ((i14 & 4) != 0) {
                str = dd4.browserSdkVersion;
            }
            if ((i14 & 8) != 0) {
                j14 = dd4.documentVersion;
            }
            if ((i14 & 16) != 0) {
                list = dd4.pageStates;
            }
            if ((i14 & 32) != 0) {
                replayStats = dd4.replayStats;
            }
            if ((i14 & 64) != 0) {
                ddCls = dd4.cls;
            }
            DdCls ddCls2 = ddCls;
            List list2 = list;
            long j15 = j14;
            String str2 = str;
            return dd4.m244514a(ddSession, configuration, str2, j15, list2, replayStats, ddCls2);
        }

        @NotNull
        /* renamed from: a */
        public final Dd m244514a(DdSession session, Configuration configuration, String browserSdkVersion, long documentVersion, List<PageState> pageStates, ReplayStats replayStats, DdCls cls) {
            return new Dd(session, configuration, browserSdkVersion, documentVersion, pageStates, replayStats, cls);
        }

        /* renamed from: c, reason: from getter */
        public final Configuration getConfiguration() {
            return this.configuration;
        }

        /* renamed from: d, reason: from getter */
        public final long getDocumentVersion() {
            return this.documentVersion;
        }

        @NotNull
        /* renamed from: e */
        public final AbstractC19433k m244517e() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("format_version", Long.valueOf(this.formatVersion));
            DdSession ddSession = this.session;
            if (ddSession != null) {
                c19435m.m53972u("session", ddSession.m244527a());
            }
            Configuration configuration = this.configuration;
            if (configuration != null) {
                c19435m.m53972u("configuration", configuration.m244474b());
            }
            String str = this.browserSdkVersion;
            if (str != null) {
                c19435m.m53962A("browser_sdk_version", str);
            }
            c19435m.m53975y("document_version", Long.valueOf(this.documentVersion));
            List<PageState> list = this.pageStates;
            if (list != null) {
                C19430h c19430h = new C19430h(list.size());
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(((PageState) it.next()).m244487a());
                }
                c19435m.m53972u("page_states", c19430h);
            }
            ReplayStats replayStats = this.replayStats;
            if (replayStats != null) {
                c19435m.m53972u("replay_stats", replayStats.m244529a());
            }
            DdCls ddCls = this.cls;
            if (ddCls != null) {
                c19435m.m53972u("cls", ddCls.m244521a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dd)) {
                return false;
            }
            Dd dd4 = (Dd) other;
            return Intrinsics.m123810e(this.session, dd4.session) && Intrinsics.m123810e(this.configuration, dd4.configuration) && Intrinsics.m123810e(this.browserSdkVersion, dd4.browserSdkVersion) && this.documentVersion == dd4.documentVersion && Intrinsics.m123810e(this.pageStates, dd4.pageStates) && Intrinsics.m123810e(this.replayStats, dd4.replayStats) && Intrinsics.m123810e(this.cls, dd4.cls);
        }

        public int hashCode() {
            DdSession ddSession = this.session;
            int iHashCode = (ddSession == null ? 0 : ddSession.hashCode()) * 31;
            Configuration configuration = this.configuration;
            int iHashCode2 = (iHashCode + (configuration == null ? 0 : configuration.hashCode())) * 31;
            String str = this.browserSdkVersion;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.documentVersion)) * 31;
            List<PageState> list = this.pageStates;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            ReplayStats replayStats = this.replayStats;
            int iHashCode5 = (iHashCode4 + (replayStats == null ? 0 : replayStats.hashCode())) * 31;
            DdCls ddCls = this.cls;
            return iHashCode5 + (ddCls != null ? ddCls.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Dd(session=" + this.session + ", configuration=" + this.configuration + ", browserSdkVersion=" + this.browserSdkVersion + ", documentVersion=" + this.documentVersion + ", pageStates=" + this.pageStates + ", replayStats=" + this.replayStats + ", cls=" + this.cls + ")";
        }

        public /* synthetic */ Dd(DdSession ddSession, Configuration configuration, String str, long j14, List list, ReplayStats replayStats, DdCls ddCls, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : ddSession, (i14 & 2) != 0 ? null : configuration, (i14 & 4) != 0 ? null : str, j14, (i14 & 16) != 0 ? null : list, (i14 & 32) != 0 ? null : replayStats, (i14 & 64) != 0 ? null : ddCls);
        }
    }

    public /* synthetic */ ViewEvent(long j14, Application application, String str, String str2, String str3, String str4, ViewEventSession viewEventSession, a1 a1Var, ViewEventView viewEventView, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, Dd dd4, Context context, Container container, Context context2, Privacy privacy, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, application, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? null : str4, viewEventSession, (i14 & 128) != 0 ? null : a1Var, viewEventView, (i14 & 512) != 0 ? null : usr, (i14 & 1024) != 0 ? null : account, (i14 & 2048) != 0 ? null : connectivity, (i14 & 4096) != 0 ? null : display, (i14 & Segment.SIZE) != 0 ? null : synthetics, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : ciTest, (32768 & i14) != 0 ? null : os4, (65536 & i14) != 0 ? null : device, dd4, (262144 & i14) != 0 ? null : context, (524288 & i14) != 0 ? null : container, (1048576 & i14) != 0 ? null : context2, (i14 & 2097152) != 0 ? null : privacy);
    }

    /* compiled from: ViewEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0004\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0003\b\u0084\u0001\b\u0086\b\u0018\u0000 Ò\u00012\u00020\u0001:\u0001KBÓ\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/\u0012\u0006\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010/\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\r\u0010I\u001a\u00020H¢\u0006\u0004\bI\u0010JJè\u0004\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/2\b\b\u0002\u00103\u001a\u0002022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010/2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010DHÆ\u0001¢\u0006\u0004\bK\u0010LJ\u0010\u0010M\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bM\u0010NJ\u0010\u0010P\u001a\u00020OHÖ\u0001¢\u0006\u0004\bP\u0010QJ\u001a\u0010S\u001a\u00020\"2\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bS\u0010TR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010U\u001a\u0004\bV\u0010NR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010U\u001a\u0004\bX\u0010N\"\u0004\bY\u0010ZR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010N\"\u0004\b]\u0010ZR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010U\u001a\u0004\b_\u0010N\"\u0004\b`\u0010ZR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bV\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b_\u0010a\u001a\u0004\bd\u0010cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bX\u0010a\u001a\u0004\be\u0010cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\\\u0010j\u001a\u0004\bf\u0010kR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bI\u0010a\u001a\u0004\bl\u0010cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bm\u0010a\u001a\u0004\bn\u0010cR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bo\u0010U\u001a\u0004\bp\u0010NR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bq\u0010a\u001a\u0004\br\u0010cR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bs\u0010a\u001a\u0004\bt\u0010cR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bu\u0010U\u001a\u0004\bv\u0010NR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bw\u0010a\u001a\u0004\bx\u0010cR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\by\u0010a\u001a\u0004\bz\u0010cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b{\u0010U\u001a\u0004\b|\u0010NR\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010a\u001a\u0005\b\u0082\u0001\u0010cR\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010U\u001a\u0005\b\u0084\u0001\u0010NR\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010a\u001a\u0005\b\u0086\u0001\u0010cR\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010a\u001a\u0005\b\u0088\u0001\u0010cR\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010a\u001a\u0005\b\u008a\u0001\u0010cR\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010a\u001a\u0005\b\u008c\u0001\u0010cR\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010a\u001a\u0005\b\u008e\u0001\u0010cR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b^\u0010\u0091\u0001R\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b#\u0010\u0094\u0001R\u001c\u0010$\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0093\u0001\u001a\u0005\b$\u0010\u0094\u0001R\u001b\u0010&\u001a\u00020%8\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010(\u001a\u00020'8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006¢\u0006\u000f\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0005\b[\u0010 \u0001R\u001d\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u001d\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R#\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/8\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u001a\u00103\u001a\u0002028\u0006¢\u0006\u000f\n\u0005\bj\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001R\u001d\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\u0010\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001R#\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010/8\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010ª\u0001\u001a\u0006\bµ\u0001\u0010¬\u0001R\u001c\u00108\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\b¶\u0001\u0010~\u001a\u0006\b·\u0001\u0010\u0080\u0001R\u001c\u00109\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\b¸\u0001\u0010~\u001a\u0006\b¹\u0001\u0010\u0080\u0001R\u001c\u0010:\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\bº\u0001\u0010~\u001a\u0006\b»\u0001\u0010\u0080\u0001R\u001c\u0010;\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\b¼\u0001\u0010~\u001a\u0006\b½\u0001\u0010\u0080\u0001R\u001c\u0010<\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\b¾\u0001\u0010~\u001a\u0006\b¿\u0001\u0010\u0080\u0001R\u001c\u0010=\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\bÀ\u0001\u0010~\u001a\u0006\bÁ\u0001\u0010\u0080\u0001R\u001c\u0010>\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\bÂ\u0001\u0010~\u001a\u0006\bÃ\u0001\u0010\u0080\u0001R\u001c\u0010?\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\u000f\n\u0005\bÄ\u0001\u0010~\u001a\u0006\bÅ\u0001\u0010\u0080\u0001R\u001d\u0010A\u001a\u0004\u0018\u00010@8\u0006¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001d\u0010B\u001a\u0004\u0018\u00010@8\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ç\u0001\u001a\u0006\bË\u0001\u0010É\u0001R\u001d\u0010C\u001a\u0004\u0018\u00010@8\u0006¢\u0006\u0010\n\u0006\bÌ\u0001\u0010Ç\u0001\u001a\u0006\bÍ\u0001\u0010É\u0001R\u001d\u0010E\u001a\u0004\u0018\u00010D8\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Ó\u0001"}, m122960d2 = {"Lvh0/e$b1;", "", "", "id", "referrer", "url", "name", "", "loadingTime", "networkSettledTime", "interactionToNextViewTime", "Lvh0/e$f0;", "loadingType", "timeSpent", "firstContentfulPaint", "largestContentfulPaint", "largestContentfulPaintTargetSelector", "firstInputDelay", "firstInputTime", "firstInputTargetSelector", "interactionToNextPaint", "interactionToNextPaintTime", "interactionToNextPaintTargetSelector", "", "cumulativeLayoutShift", "cumulativeLayoutShiftTime", "cumulativeLayoutShiftTargetSelector", "domComplete", "domContentLoaded", "domInteractive", "loadEvent", "firstByte", "Lvh0/e$m;", "customTimings", "", "isActive", "isSlowRendered", "Lvh0/e$b;", "action", "Lvh0/e$u;", "error", "Lvh0/e$l;", AppMeasurement.CRASH_ORIGIN, "Lvh0/e$g0;", "longTask", "Lvh0/e$z;", "frozenFrame", "", "Lvh0/e$t0;", "slowFrames", "Lvh0/e$q0;", "resource", "Lvh0/e$a0;", "frustration", "Lvh0/e$b0;", "inForegroundPeriods", "memoryAverage", "memoryMax", "cpuTicksCount", "cpuTicksPerSecond", "refreshRateAverage", "refreshRateMin", "slowFramesRate", "freezeRate", "Lvh0/e$y;", "flutterBuildTime", "flutterRasterTime", "jsRefreshRate", "Lvh0/e$j0;", "performance", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lvh0/e$f0;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lvh0/e$m;Ljava/lang/Boolean;Ljava/lang/Boolean;Lvh0/e$b;Lvh0/e$u;Lvh0/e$l;Lvh0/e$g0;Lvh0/e$z;Ljava/util/List;Lvh0/e$q0;Lvh0/e$a0;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lvh0/e$y;Lvh0/e$y;Lvh0/e$y;Lvh0/e$j0;)V", "Lcom/google/gson/k;", "j", "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lvh0/e$f0;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lvh0/e$m;Ljava/lang/Boolean;Ljava/lang/Boolean;Lvh0/e$b;Lvh0/e$u;Lvh0/e$l;Lvh0/e$g0;Lvh0/e$z;Ljava/util/List;Lvh0/e$q0;Lvh0/e$a0;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lvh0/e$y;Lvh0/e$y;Lvh0/e$y;Lvh0/e$j0;)Lvh0/e$b1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "g", "setReferrer", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "setUrl", "d", PhoneLaunchActivity.TAG, "setName", "Ljava/lang/Long;", "getLoadingTime", "()Ljava/lang/Long;", "getNetworkSettledTime", "getInteractionToNextViewTime", "h", "Lvh0/e$f0;", "getLoadingType", "()Lvh0/e$f0;", "J", "()J", "getFirstContentfulPaint", "k", "getLargestContentfulPaint", "l", "getLargestContentfulPaintTargetSelector", "m", "getFirstInputDelay", "n", "getFirstInputTime", "o", "getFirstInputTargetSelector", "p", "getInteractionToNextPaint", "q", "getInteractionToNextPaintTime", "r", "getInteractionToNextPaintTargetSelector", "s", "Ljava/lang/Number;", "getCumulativeLayoutShift", "()Ljava/lang/Number;", "t", "getCumulativeLayoutShiftTime", "u", "getCumulativeLayoutShiftTargetSelector", Defaults.ABLY_VERSION_PARAM, "getDomComplete", "w", "getDomContentLoaded", "x", "getDomInteractive", "y", "getLoadEvent", "z", "getFirstByte", "A", "Lvh0/e$m;", "()Lvh0/e$m;", "B", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "C", "D", "Lvh0/e$b;", "getAction", "()Lvh0/e$b;", "E", "Lvh0/e$u;", "getError", "()Lvh0/e$u;", "F", "Lvh0/e$l;", "()Lvh0/e$l;", "G", "Lvh0/e$g0;", "getLongTask", "()Lvh0/e$g0;", "H", "Lvh0/e$z;", "getFrozenFrame", "()Lvh0/e$z;", "I", "Ljava/util/List;", "getSlowFrames", "()Ljava/util/List;", "Lvh0/e$q0;", "getResource", "()Lvh0/e$q0;", "K", "Lvh0/e$a0;", "getFrustration", "()Lvh0/e$a0;", "L", "getInForegroundPeriods", "M", "getMemoryAverage", "N", "getMemoryMax", "O", "getCpuTicksCount", "P", "getCpuTicksPerSecond", "Q", "getRefreshRateAverage", "R", "getRefreshRateMin", "S", "getSlowFramesRate", "T", "getFreezeRate", "U", "Lvh0/e$y;", "getFlutterBuildTime", "()Lvh0/e$y;", "V", "getFlutterRasterTime", "W", "getJsRefreshRate", "X", "Lvh0/e$j0;", "getPerformance", "()Lvh0/e$j0;", "Y", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.e$b1, reason: from toString */
    public static final /* data */ class ViewEventView {

        /* renamed from: Y, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: A, reason: from kotlin metadata and from toString */
        public final CustomTimings customTimings;

        /* renamed from: B, reason: from kotlin metadata and from toString */
        public final Boolean isActive;

        /* renamed from: C, reason: from kotlin metadata and from toString */
        public final Boolean isSlowRendered;

        /* renamed from: D, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: E, reason: from kotlin metadata and from toString */
        @NotNull
        public final Error error;

        /* renamed from: F, reason: from kotlin metadata and from toString */
        public final Crash crash;

        /* renamed from: G, reason: from kotlin metadata and from toString */
        public final LongTask longTask;

        /* renamed from: H, reason: from kotlin metadata and from toString */
        public final FrozenFrame frozenFrame;

        /* renamed from: I, reason: from kotlin metadata and from toString */
        public final List<SlowFrame> slowFrames;

        /* renamed from: J, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource resource;

        /* renamed from: K, reason: from kotlin metadata and from toString */
        public final Frustration frustration;

        /* renamed from: L, reason: from kotlin metadata and from toString */
        public final List<InForegroundPeriod> inForegroundPeriods;

        /* renamed from: M, reason: from kotlin metadata and from toString */
        public final Number memoryAverage;

        /* renamed from: N, reason: from kotlin metadata and from toString */
        public final Number memoryMax;

        /* renamed from: O, reason: from kotlin metadata and from toString */
        public final Number cpuTicksCount;

        /* renamed from: P, reason: from kotlin metadata and from toString */
        public final Number cpuTicksPerSecond;

        /* renamed from: Q, reason: from kotlin metadata and from toString */
        public final Number refreshRateAverage;

        /* renamed from: R, reason: from kotlin metadata and from toString */
        public final Number refreshRateMin;

        /* renamed from: S, reason: from kotlin metadata and from toString */
        public final Number slowFramesRate;

        /* renamed from: T, reason: from kotlin metadata and from toString */
        public final Number freezeRate;

        /* renamed from: U, reason: from kotlin metadata and from toString */
        public final FlutterBuildTime flutterBuildTime;

        /* renamed from: V, reason: from kotlin metadata and from toString */
        public final FlutterBuildTime flutterRasterTime;

        /* renamed from: W, reason: from kotlin metadata and from toString */
        public final FlutterBuildTime jsRefreshRate;

        /* renamed from: X, reason: from kotlin metadata and from toString */
        public final Performance performance;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public String referrer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public String url;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public String name;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Long loadingTime;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Long networkSettledTime;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Long interactionToNextViewTime;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final f0 loadingType;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final long timeSpent;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final Long firstContentfulPaint;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final Long largestContentfulPaint;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final String largestContentfulPaintTargetSelector;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final Long firstInputDelay;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final Long firstInputTime;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final String firstInputTargetSelector;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final Long interactionToNextPaint;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final Long interactionToNextPaintTime;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final String interactionToNextPaintTargetSelector;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final Number cumulativeLayoutShift;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final Long cumulativeLayoutShiftTime;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final String cumulativeLayoutShiftTargetSelector;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final Long domComplete;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        public final Long domContentLoaded;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        public final Long domInteractive;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        public final Long loadEvent;

        /* renamed from: z, reason: from kotlin metadata and from toString */
        public final Long firstByte;

        /* compiled from: ViewEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/e$b1$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/e$b1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/e$b1;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.e$b1$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ViewEventView m244448a(@NotNull C19435m jsonObject) throws JsonParseException {
                String str;
                String str2;
                ArrayList arrayList;
                Resource resource;
                ArrayList arrayList2;
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                C19435m c19435mM53956k3;
                C19435m c19435mM53956k4;
                C19430h c19430hM53955j;
                C19435m c19435mM53956k5;
                C19430h c19430hM53955j2;
                C19435m c19435mM53956k6;
                C19435m c19435mM53956k7;
                C19435m c19435mM53956k8;
                C19435m c19435mM53956k9;
                String strMo53949o;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("referrer");
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    String url = jsonObject.m53965D("url").mo53949o();
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("name");
                    String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("loading_time");
                    Long lValueOf = abstractC19433kM53965D3 != null ? Long.valueOf(abstractC19433kM53965D3.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("network_settled_time");
                    Long lValueOf2 = abstractC19433kM53965D4 != null ? Long.valueOf(abstractC19433kM53965D4.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("interaction_to_next_view_time");
                    Long lValueOf3 = abstractC19433kM53965D5 != null ? Long.valueOf(abstractC19433kM53965D5.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("loading_type");
                    f0 f0VarM244472a = (abstractC19433kM53965D6 == null || (strMo53949o = abstractC19433kM53965D6.mo53949o()) == null) ? null : f0.INSTANCE.m244472a(strMo53949o);
                    long jMo53947m = jsonObject.m53965D("time_spent").mo53947m();
                    AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D("first_contentful_paint");
                    Long lValueOf4 = abstractC19433kM53965D7 != null ? Long.valueOf(abstractC19433kM53965D7.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D8 = jsonObject.m53965D("largest_contentful_paint");
                    Long lValueOf5 = abstractC19433kM53965D8 != null ? Long.valueOf(abstractC19433kM53965D8.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D9 = jsonObject.m53965D("largest_contentful_paint_target_selector");
                    String strMo53949o4 = abstractC19433kM53965D9 != null ? abstractC19433kM53965D9.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D10 = jsonObject.m53965D("first_input_delay");
                    Long lValueOf6 = abstractC19433kM53965D10 != null ? Long.valueOf(abstractC19433kM53965D10.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D11 = jsonObject.m53965D("first_input_time");
                    Long lValueOf7 = abstractC19433kM53965D11 != null ? Long.valueOf(abstractC19433kM53965D11.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D12 = jsonObject.m53965D("first_input_target_selector");
                    String strMo53949o5 = abstractC19433kM53965D12 != null ? abstractC19433kM53965D12.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D13 = jsonObject.m53965D("interaction_to_next_paint");
                    Long lValueOf8 = abstractC19433kM53965D13 != null ? Long.valueOf(abstractC19433kM53965D13.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D14 = jsonObject.m53965D("interaction_to_next_paint_time");
                    Long lValueOf9 = abstractC19433kM53965D14 != null ? Long.valueOf(abstractC19433kM53965D14.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D15 = jsonObject.m53965D("interaction_to_next_paint_target_selector");
                    String strMo53949o6 = abstractC19433kM53965D15 != null ? abstractC19433kM53965D15.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D16 = jsonObject.m53965D("cumulative_layout_shift");
                    Number numberMo53948n = abstractC19433kM53965D16 != null ? abstractC19433kM53965D16.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D17 = jsonObject.m53965D("cumulative_layout_shift_time");
                    Long lValueOf10 = abstractC19433kM53965D17 != null ? Long.valueOf(abstractC19433kM53965D17.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D18 = jsonObject.m53965D("cumulative_layout_shift_target_selector");
                    String strMo53949o7 = abstractC19433kM53965D18 != null ? abstractC19433kM53965D18.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D19 = jsonObject.m53965D("dom_complete");
                    Long lValueOf11 = abstractC19433kM53965D19 != null ? Long.valueOf(abstractC19433kM53965D19.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D20 = jsonObject.m53965D("dom_content_loaded");
                    Long lValueOf12 = abstractC19433kM53965D20 != null ? Long.valueOf(abstractC19433kM53965D20.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D21 = jsonObject.m53965D("dom_interactive");
                    Long lValueOf13 = abstractC19433kM53965D21 != null ? Long.valueOf(abstractC19433kM53965D21.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D22 = jsonObject.m53965D("load_event");
                    Long lValueOf14 = abstractC19433kM53965D22 != null ? Long.valueOf(abstractC19433kM53965D22.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D23 = jsonObject.m53965D("first_byte");
                    Long lValueOf15 = abstractC19433kM53965D23 != null ? Long.valueOf(abstractC19433kM53965D23.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D24 = jsonObject.m53965D("custom_timings");
                    CustomTimings customTimingsM244510a = (abstractC19433kM53965D24 == null || (c19435mM53956k9 = abstractC19433kM53965D24.m53956k()) == null) ? null : CustomTimings.INSTANCE.m244510a(c19435mM53956k9);
                    AbstractC19433k abstractC19433kM53965D25 = jsonObject.m53965D("is_active");
                    Boolean boolValueOf = abstractC19433kM53965D25 != null ? Boolean.valueOf(abstractC19433kM53965D25.mo53945b()) : null;
                    AbstractC19433k abstractC19433kM53965D26 = jsonObject.m53965D("is_slow_rendered");
                    Boolean boolValueOf2 = abstractC19433kM53965D26 != null ? Boolean.valueOf(abstractC19433kM53965D26.mo53945b()) : null;
                    C19435m it = jsonObject.m53965D("action").m53956k();
                    Action.Companion companion = Action.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    Action actionM244435a = companion.m244435a(it);
                    C19435m it4 = jsonObject.m53965D("error").m53956k();
                    Error.Companion companion2 = Error.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    Error errorM244554a = companion2.m244554a(it4);
                    AbstractC19433k abstractC19433kM53965D27 = jsonObject.m53965D(AppMeasurement.CRASH_ORIGIN);
                    Crash crashM244502a = (abstractC19433kM53965D27 == null || (c19435mM53956k8 = abstractC19433kM53965D27.m53956k()) == null) ? null : Crash.INSTANCE.m244502a(c19435mM53956k8);
                    AbstractC19433k abstractC19433kM53965D28 = jsonObject.m53965D("long_task");
                    LongTask longTaskM244477a = (abstractC19433kM53965D28 == null || (c19435mM53956k7 = abstractC19433kM53965D28.m53956k()) == null) ? null : LongTask.INSTANCE.m244477a(c19435mM53956k7);
                    AbstractC19433k abstractC19433kM53965D29 = jsonObject.m53965D("frozen_frame");
                    FrozenFrame frozenFrameM244589a = (abstractC19433kM53965D29 == null || (c19435mM53956k6 = abstractC19433kM53965D29.m53956k()) == null) ? null : FrozenFrame.INSTANCE.m244589a(c19435mM53956k6);
                    AbstractC19433k abstractC19433kM53965D30 = jsonObject.m53965D("slow_frames");
                    if (abstractC19433kM53965D30 == null || (c19430hM53955j2 = abstractC19433kM53965D30.m53955j()) == null) {
                        str = strMo53949o2;
                        str2 = strMo53949o3;
                        arrayList = null;
                    } else {
                        str = strMo53949o2;
                        ArrayList arrayList3 = new ArrayList(c19430hM53955j2.size());
                        Iterator<AbstractC19433k> it5 = c19430hM53955j2.iterator();
                        while (it5.hasNext()) {
                            AbstractC19433k next = it5.next();
                            Iterator<AbstractC19433k> it6 = it5;
                            SlowFrame.Companion companion3 = SlowFrame.INSTANCE;
                            String str3 = strMo53949o3;
                            C19435m c19435mM53956k10 = next.m53956k();
                            Intrinsics.checkNotNullExpressionValue(c19435mM53956k10, "it.asJsonObject");
                            arrayList3.add(companion3.m244552a(c19435mM53956k10));
                            it5 = it6;
                            strMo53949o3 = str3;
                        }
                        str2 = strMo53949o3;
                        arrayList = arrayList3;
                    }
                    C19435m it7 = jsonObject.m53965D("resource").m53956k();
                    Resource.Companion companion4 = Resource.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it7, "it");
                    Resource resourceM244534a = companion4.m244534a(it7);
                    AbstractC19433k abstractC19433kM53965D31 = jsonObject.m53965D("frustration");
                    Frustration frustrationM244429a = (abstractC19433kM53965D31 == null || (c19435mM53956k5 = abstractC19433kM53965D31.m53956k()) == null) ? null : Frustration.INSTANCE.m244429a(c19435mM53956k5);
                    AbstractC19433k abstractC19433kM53965D32 = jsonObject.m53965D("in_foreground_periods");
                    if (abstractC19433kM53965D32 == null || (c19430hM53955j = abstractC19433kM53965D32.m53955j()) == null) {
                        resource = resourceM244534a;
                        arrayList2 = null;
                    } else {
                        arrayList2 = new ArrayList(c19430hM53955j.size());
                        for (AbstractC19433k abstractC19433k : c19430hM53955j) {
                            Resource resource2 = resourceM244534a;
                            InForegroundPeriod.Companion companion5 = InForegroundPeriod.INSTANCE;
                            C19435m c19435mM53956k11 = abstractC19433k.m53956k();
                            Intrinsics.checkNotNullExpressionValue(c19435mM53956k11, "it.asJsonObject");
                            arrayList2.add(companion5.m244437a(c19435mM53956k11));
                            resourceM244534a = resource2;
                        }
                        resource = resourceM244534a;
                    }
                    AbstractC19433k abstractC19433kM53965D33 = jsonObject.m53965D("memory_average");
                    Number numberMo53948n2 = abstractC19433kM53965D33 != null ? abstractC19433kM53965D33.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D34 = jsonObject.m53965D("memory_max");
                    Number numberMo53948n3 = abstractC19433kM53965D34 != null ? abstractC19433kM53965D34.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D35 = jsonObject.m53965D("cpu_ticks_count");
                    Number numberMo53948n4 = abstractC19433kM53965D35 != null ? abstractC19433kM53965D35.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D36 = jsonObject.m53965D("cpu_ticks_per_second");
                    Number numberMo53948n5 = abstractC19433kM53965D36 != null ? abstractC19433kM53965D36.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D37 = jsonObject.m53965D("refresh_rate_average");
                    Number numberMo53948n6 = abstractC19433kM53965D37 != null ? abstractC19433kM53965D37.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D38 = jsonObject.m53965D("refresh_rate_min");
                    Number numberMo53948n7 = abstractC19433kM53965D38 != null ? abstractC19433kM53965D38.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D39 = jsonObject.m53965D("slow_frames_rate");
                    Number numberMo53948n8 = abstractC19433kM53965D39 != null ? abstractC19433kM53965D39.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D40 = jsonObject.m53965D("freeze_rate");
                    Number numberMo53948n9 = abstractC19433kM53965D40 != null ? abstractC19433kM53965D40.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D41 = jsonObject.m53965D("flutter_build_time");
                    FlutterBuildTime flutterBuildTimeM244583a = (abstractC19433kM53965D41 == null || (c19435mM53956k4 = abstractC19433kM53965D41.m53956k()) == null) ? null : FlutterBuildTime.INSTANCE.m244583a(c19435mM53956k4);
                    AbstractC19433k abstractC19433kM53965D42 = jsonObject.m53965D("flutter_raster_time");
                    FlutterBuildTime flutterBuildTimeM244583a2 = (abstractC19433kM53965D42 == null || (c19435mM53956k3 = abstractC19433kM53965D42.m53956k()) == null) ? null : FlutterBuildTime.INSTANCE.m244583a(c19435mM53956k3);
                    AbstractC19433k abstractC19433kM53965D43 = jsonObject.m53965D("js_refresh_rate");
                    FlutterBuildTime flutterBuildTimeM244583a3 = (abstractC19433kM53965D43 == null || (c19435mM53956k2 = abstractC19433kM53965D43.m53956k()) == null) ? null : FlutterBuildTime.INSTANCE.m244583a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D44 = jsonObject.m53965D("performance");
                    Performance performanceM244492a = (abstractC19433kM53965D44 == null || (c19435mM53956k = abstractC19433kM53965D44.m53956k()) == null) ? null : Performance.INSTANCE.m244492a(c19435mM53956k);
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    Intrinsics.checkNotNullExpressionValue(url, "url");
                    return new ViewEventView(id4, str, url, str2, lValueOf, lValueOf2, lValueOf3, f0VarM244472a, jMo53947m, lValueOf4, lValueOf5, strMo53949o4, lValueOf6, lValueOf7, strMo53949o5, lValueOf8, lValueOf9, strMo53949o6, numberMo53948n, lValueOf10, strMo53949o7, lValueOf11, lValueOf12, lValueOf13, lValueOf14, lValueOf15, customTimingsM244510a, boolValueOf, boolValueOf2, actionM244435a, errorM244554a, crashM244502a, longTaskM244477a, frozenFrameM244589a, arrayList, resource, frustrationM244429a, arrayList2, numberMo53948n2, numberMo53948n3, numberMo53948n4, numberMo53948n5, numberMo53948n6, numberMo53948n7, numberMo53948n8, numberMo53948n9, flutterBuildTimeM244583a, flutterBuildTimeM244583a2, flutterBuildTimeM244583a3, performanceM244492a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ViewEventView", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ViewEventView", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ViewEventView", e16);
                }
            }

            public Companion() {
            }
        }

        public ViewEventView(@NotNull String id4, String str, @NotNull String url, String str2, Long l14, Long l15, Long l16, f0 f0Var, long j14, Long l17, Long l18, String str3, Long l19, Long l24, String str4, Long l25, Long l26, String str5, Number number, Long l27, String str6, Long l28, Long l29, Long l34, Long l35, Long l36, CustomTimings customTimings, Boolean bool, Boolean bool2, @NotNull Action action, @NotNull Error error, Crash crash, LongTask longTask, FrozenFrame frozenFrame, List<SlowFrame> list, @NotNull Resource resource, Frustration frustration, List<InForegroundPeriod> list2, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, FlutterBuildTime flutterBuildTime, FlutterBuildTime flutterBuildTime2, FlutterBuildTime flutterBuildTime3, Performance performance) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.id = id4;
            this.referrer = str;
            this.url = url;
            this.name = str2;
            this.loadingTime = l14;
            this.networkSettledTime = l15;
            this.interactionToNextViewTime = l16;
            this.loadingType = f0Var;
            this.timeSpent = j14;
            this.firstContentfulPaint = l17;
            this.largestContentfulPaint = l18;
            this.largestContentfulPaintTargetSelector = str3;
            this.firstInputDelay = l19;
            this.firstInputTime = l24;
            this.firstInputTargetSelector = str4;
            this.interactionToNextPaint = l25;
            this.interactionToNextPaintTime = l26;
            this.interactionToNextPaintTargetSelector = str5;
            this.cumulativeLayoutShift = number;
            this.cumulativeLayoutShiftTime = l27;
            this.cumulativeLayoutShiftTargetSelector = str6;
            this.domComplete = l28;
            this.domContentLoaded = l29;
            this.domInteractive = l34;
            this.loadEvent = l35;
            this.firstByte = l36;
            this.customTimings = customTimings;
            this.isActive = bool;
            this.isSlowRendered = bool2;
            this.action = action;
            this.error = error;
            this.crash = crash;
            this.longTask = longTask;
            this.frozenFrame = frozenFrame;
            this.slowFrames = list;
            this.resource = resource;
            this.frustration = frustration;
            this.inForegroundPeriods = list2;
            this.memoryAverage = number2;
            this.memoryMax = number3;
            this.cpuTicksCount = number4;
            this.cpuTicksPerSecond = number5;
            this.refreshRateAverage = number6;
            this.refreshRateMin = number7;
            this.slowFramesRate = number8;
            this.freezeRate = number9;
            this.flutterBuildTime = flutterBuildTime;
            this.flutterRasterTime = flutterBuildTime2;
            this.jsRefreshRate = flutterBuildTime3;
            this.performance = performance;
        }

        @NotNull
        /* renamed from: a */
        public final ViewEventView m244439a(@NotNull String id4, String referrer, @NotNull String url, String name, Long loadingTime, Long networkSettledTime, Long interactionToNextViewTime, f0 loadingType, long timeSpent, Long firstContentfulPaint, Long largestContentfulPaint, String largestContentfulPaintTargetSelector, Long firstInputDelay, Long firstInputTime, String firstInputTargetSelector, Long interactionToNextPaint, Long interactionToNextPaintTime, String interactionToNextPaintTargetSelector, Number cumulativeLayoutShift, Long cumulativeLayoutShiftTime, String cumulativeLayoutShiftTargetSelector, Long domComplete, Long domContentLoaded, Long domInteractive, Long loadEvent, Long firstByte, CustomTimings customTimings, Boolean isActive, Boolean isSlowRendered, @NotNull Action action, @NotNull Error error, Crash crash, LongTask longTask, FrozenFrame frozenFrame, List<SlowFrame> slowFrames, @NotNull Resource resource, Frustration frustration, List<InForegroundPeriod> inForegroundPeriods, Number memoryAverage, Number memoryMax, Number cpuTicksCount, Number cpuTicksPerSecond, Number refreshRateAverage, Number refreshRateMin, Number slowFramesRate, Number freezeRate, FlutterBuildTime flutterBuildTime, FlutterBuildTime flutterRasterTime, FlutterBuildTime jsRefreshRate, Performance performance) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(resource, "resource");
            return new ViewEventView(id4, referrer, url, name, loadingTime, networkSettledTime, interactionToNextViewTime, loadingType, timeSpent, firstContentfulPaint, largestContentfulPaint, largestContentfulPaintTargetSelector, firstInputDelay, firstInputTime, firstInputTargetSelector, interactionToNextPaint, interactionToNextPaintTime, interactionToNextPaintTargetSelector, cumulativeLayoutShift, cumulativeLayoutShiftTime, cumulativeLayoutShiftTargetSelector, domComplete, domContentLoaded, domInteractive, loadEvent, firstByte, customTimings, isActive, isSlowRendered, action, error, crash, longTask, frozenFrame, slowFrames, resource, frustration, inForegroundPeriods, memoryAverage, memoryMax, cpuTicksCount, cpuTicksPerSecond, refreshRateAverage, refreshRateMin, slowFramesRate, freezeRate, flutterBuildTime, flutterRasterTime, jsRefreshRate, performance);
        }

        /* renamed from: c, reason: from getter */
        public final Crash getCrash() {
            return this.crash;
        }

        /* renamed from: d, reason: from getter */
        public final CustomTimings getCustomTimings() {
            return this.customTimings;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewEventView)) {
                return false;
            }
            ViewEventView viewEventView = (ViewEventView) other;
            return Intrinsics.m123810e(this.id, viewEventView.id) && Intrinsics.m123810e(this.referrer, viewEventView.referrer) && Intrinsics.m123810e(this.url, viewEventView.url) && Intrinsics.m123810e(this.name, viewEventView.name) && Intrinsics.m123810e(this.loadingTime, viewEventView.loadingTime) && Intrinsics.m123810e(this.networkSettledTime, viewEventView.networkSettledTime) && Intrinsics.m123810e(this.interactionToNextViewTime, viewEventView.interactionToNextViewTime) && this.loadingType == viewEventView.loadingType && this.timeSpent == viewEventView.timeSpent && Intrinsics.m123810e(this.firstContentfulPaint, viewEventView.firstContentfulPaint) && Intrinsics.m123810e(this.largestContentfulPaint, viewEventView.largestContentfulPaint) && Intrinsics.m123810e(this.largestContentfulPaintTargetSelector, viewEventView.largestContentfulPaintTargetSelector) && Intrinsics.m123810e(this.firstInputDelay, viewEventView.firstInputDelay) && Intrinsics.m123810e(this.firstInputTime, viewEventView.firstInputTime) && Intrinsics.m123810e(this.firstInputTargetSelector, viewEventView.firstInputTargetSelector) && Intrinsics.m123810e(this.interactionToNextPaint, viewEventView.interactionToNextPaint) && Intrinsics.m123810e(this.interactionToNextPaintTime, viewEventView.interactionToNextPaintTime) && Intrinsics.m123810e(this.interactionToNextPaintTargetSelector, viewEventView.interactionToNextPaintTargetSelector) && Intrinsics.m123810e(this.cumulativeLayoutShift, viewEventView.cumulativeLayoutShift) && Intrinsics.m123810e(this.cumulativeLayoutShiftTime, viewEventView.cumulativeLayoutShiftTime) && Intrinsics.m123810e(this.cumulativeLayoutShiftTargetSelector, viewEventView.cumulativeLayoutShiftTargetSelector) && Intrinsics.m123810e(this.domComplete, viewEventView.domComplete) && Intrinsics.m123810e(this.domContentLoaded, viewEventView.domContentLoaded) && Intrinsics.m123810e(this.domInteractive, viewEventView.domInteractive) && Intrinsics.m123810e(this.loadEvent, viewEventView.loadEvent) && Intrinsics.m123810e(this.firstByte, viewEventView.firstByte) && Intrinsics.m123810e(this.customTimings, viewEventView.customTimings) && Intrinsics.m123810e(this.isActive, viewEventView.isActive) && Intrinsics.m123810e(this.isSlowRendered, viewEventView.isSlowRendered) && Intrinsics.m123810e(this.action, viewEventView.action) && Intrinsics.m123810e(this.error, viewEventView.error) && Intrinsics.m123810e(this.crash, viewEventView.crash) && Intrinsics.m123810e(this.longTask, viewEventView.longTask) && Intrinsics.m123810e(this.frozenFrame, viewEventView.frozenFrame) && Intrinsics.m123810e(this.slowFrames, viewEventView.slowFrames) && Intrinsics.m123810e(this.resource, viewEventView.resource) && Intrinsics.m123810e(this.frustration, viewEventView.frustration) && Intrinsics.m123810e(this.inForegroundPeriods, viewEventView.inForegroundPeriods) && Intrinsics.m123810e(this.memoryAverage, viewEventView.memoryAverage) && Intrinsics.m123810e(this.memoryMax, viewEventView.memoryMax) && Intrinsics.m123810e(this.cpuTicksCount, viewEventView.cpuTicksCount) && Intrinsics.m123810e(this.cpuTicksPerSecond, viewEventView.cpuTicksPerSecond) && Intrinsics.m123810e(this.refreshRateAverage, viewEventView.refreshRateAverage) && Intrinsics.m123810e(this.refreshRateMin, viewEventView.refreshRateMin) && Intrinsics.m123810e(this.slowFramesRate, viewEventView.slowFramesRate) && Intrinsics.m123810e(this.freezeRate, viewEventView.freezeRate) && Intrinsics.m123810e(this.flutterBuildTime, viewEventView.flutterBuildTime) && Intrinsics.m123810e(this.flutterRasterTime, viewEventView.flutterRasterTime) && Intrinsics.m123810e(this.jsRefreshRate, viewEventView.jsRefreshRate) && Intrinsics.m123810e(this.performance, viewEventView.performance);
        }

        /* renamed from: f, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: g, reason: from getter */
        public final String getReferrer() {
            return this.referrer;
        }

        /* renamed from: h, reason: from getter */
        public final long getTimeSpent() {
            return this.timeSpent;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.referrer;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l14 = this.loadingTime;
            int iHashCode4 = (iHashCode3 + (l14 == null ? 0 : l14.hashCode())) * 31;
            Long l15 = this.networkSettledTime;
            int iHashCode5 = (iHashCode4 + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.interactionToNextViewTime;
            int iHashCode6 = (iHashCode5 + (l16 == null ? 0 : l16.hashCode())) * 31;
            f0 f0Var = this.loadingType;
            int iHashCode7 = (((iHashCode6 + (f0Var == null ? 0 : f0Var.hashCode())) * 31) + Long.hashCode(this.timeSpent)) * 31;
            Long l17 = this.firstContentfulPaint;
            int iHashCode8 = (iHashCode7 + (l17 == null ? 0 : l17.hashCode())) * 31;
            Long l18 = this.largestContentfulPaint;
            int iHashCode9 = (iHashCode8 + (l18 == null ? 0 : l18.hashCode())) * 31;
            String str3 = this.largestContentfulPaintTargetSelector;
            int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l19 = this.firstInputDelay;
            int iHashCode11 = (iHashCode10 + (l19 == null ? 0 : l19.hashCode())) * 31;
            Long l24 = this.firstInputTime;
            int iHashCode12 = (iHashCode11 + (l24 == null ? 0 : l24.hashCode())) * 31;
            String str4 = this.firstInputTargetSelector;
            int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Long l25 = this.interactionToNextPaint;
            int iHashCode14 = (iHashCode13 + (l25 == null ? 0 : l25.hashCode())) * 31;
            Long l26 = this.interactionToNextPaintTime;
            int iHashCode15 = (iHashCode14 + (l26 == null ? 0 : l26.hashCode())) * 31;
            String str5 = this.interactionToNextPaintTargetSelector;
            int iHashCode16 = (iHashCode15 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Number number = this.cumulativeLayoutShift;
            int iHashCode17 = (iHashCode16 + (number == null ? 0 : number.hashCode())) * 31;
            Long l27 = this.cumulativeLayoutShiftTime;
            int iHashCode18 = (iHashCode17 + (l27 == null ? 0 : l27.hashCode())) * 31;
            String str6 = this.cumulativeLayoutShiftTargetSelector;
            int iHashCode19 = (iHashCode18 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Long l28 = this.domComplete;
            int iHashCode20 = (iHashCode19 + (l28 == null ? 0 : l28.hashCode())) * 31;
            Long l29 = this.domContentLoaded;
            int iHashCode21 = (iHashCode20 + (l29 == null ? 0 : l29.hashCode())) * 31;
            Long l34 = this.domInteractive;
            int iHashCode22 = (iHashCode21 + (l34 == null ? 0 : l34.hashCode())) * 31;
            Long l35 = this.loadEvent;
            int iHashCode23 = (iHashCode22 + (l35 == null ? 0 : l35.hashCode())) * 31;
            Long l36 = this.firstByte;
            int iHashCode24 = (iHashCode23 + (l36 == null ? 0 : l36.hashCode())) * 31;
            CustomTimings customTimings = this.customTimings;
            int iHashCode25 = (iHashCode24 + (customTimings == null ? 0 : customTimings.hashCode())) * 31;
            Boolean bool = this.isActive;
            int iHashCode26 = (iHashCode25 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.isSlowRendered;
            int iHashCode27 = (((((iHashCode26 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.action.hashCode()) * 31) + this.error.hashCode()) * 31;
            Crash crash = this.crash;
            int iHashCode28 = (iHashCode27 + (crash == null ? 0 : crash.hashCode())) * 31;
            LongTask longTask = this.longTask;
            int iHashCode29 = (iHashCode28 + (longTask == null ? 0 : longTask.hashCode())) * 31;
            FrozenFrame frozenFrame = this.frozenFrame;
            int iHashCode30 = (iHashCode29 + (frozenFrame == null ? 0 : frozenFrame.hashCode())) * 31;
            List<SlowFrame> list = this.slowFrames;
            int iHashCode31 = (((iHashCode30 + (list == null ? 0 : list.hashCode())) * 31) + this.resource.hashCode()) * 31;
            Frustration frustration = this.frustration;
            int iHashCode32 = (iHashCode31 + (frustration == null ? 0 : frustration.hashCode())) * 31;
            List<InForegroundPeriod> list2 = this.inForegroundPeriods;
            int iHashCode33 = (iHashCode32 + (list2 == null ? 0 : list2.hashCode())) * 31;
            Number number2 = this.memoryAverage;
            int iHashCode34 = (iHashCode33 + (number2 == null ? 0 : number2.hashCode())) * 31;
            Number number3 = this.memoryMax;
            int iHashCode35 = (iHashCode34 + (number3 == null ? 0 : number3.hashCode())) * 31;
            Number number4 = this.cpuTicksCount;
            int iHashCode36 = (iHashCode35 + (number4 == null ? 0 : number4.hashCode())) * 31;
            Number number5 = this.cpuTicksPerSecond;
            int iHashCode37 = (iHashCode36 + (number5 == null ? 0 : number5.hashCode())) * 31;
            Number number6 = this.refreshRateAverage;
            int iHashCode38 = (iHashCode37 + (number6 == null ? 0 : number6.hashCode())) * 31;
            Number number7 = this.refreshRateMin;
            int iHashCode39 = (iHashCode38 + (number7 == null ? 0 : number7.hashCode())) * 31;
            Number number8 = this.slowFramesRate;
            int iHashCode40 = (iHashCode39 + (number8 == null ? 0 : number8.hashCode())) * 31;
            Number number9 = this.freezeRate;
            int iHashCode41 = (iHashCode40 + (number9 == null ? 0 : number9.hashCode())) * 31;
            FlutterBuildTime flutterBuildTime = this.flutterBuildTime;
            int iHashCode42 = (iHashCode41 + (flutterBuildTime == null ? 0 : flutterBuildTime.hashCode())) * 31;
            FlutterBuildTime flutterBuildTime2 = this.flutterRasterTime;
            int iHashCode43 = (iHashCode42 + (flutterBuildTime2 == null ? 0 : flutterBuildTime2.hashCode())) * 31;
            FlutterBuildTime flutterBuildTime3 = this.jsRefreshRate;
            int iHashCode44 = (iHashCode43 + (flutterBuildTime3 == null ? 0 : flutterBuildTime3.hashCode())) * 31;
            Performance performance = this.performance;
            return iHashCode44 + (performance != null ? performance.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* renamed from: j */
        public final AbstractC19433k m244447j() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            String str = this.referrer;
            if (str != null) {
                c19435m.m53962A("referrer", str);
            }
            c19435m.m53962A("url", this.url);
            String str2 = this.name;
            if (str2 != null) {
                c19435m.m53962A("name", str2);
            }
            Long l14 = this.loadingTime;
            if (l14 != null) {
                c19435m.m53975y("loading_time", Long.valueOf(l14.longValue()));
            }
            Long l15 = this.networkSettledTime;
            if (l15 != null) {
                c19435m.m53975y("network_settled_time", Long.valueOf(l15.longValue()));
            }
            Long l16 = this.interactionToNextViewTime;
            if (l16 != null) {
                c19435m.m53975y("interaction_to_next_view_time", Long.valueOf(l16.longValue()));
            }
            f0 f0Var = this.loadingType;
            if (f0Var != null) {
                c19435m.m53972u("loading_type", f0Var.m244471i());
            }
            c19435m.m53975y("time_spent", Long.valueOf(this.timeSpent));
            Long l17 = this.firstContentfulPaint;
            if (l17 != null) {
                c19435m.m53975y("first_contentful_paint", Long.valueOf(l17.longValue()));
            }
            Long l18 = this.largestContentfulPaint;
            if (l18 != null) {
                c19435m.m53975y("largest_contentful_paint", Long.valueOf(l18.longValue()));
            }
            String str3 = this.largestContentfulPaintTargetSelector;
            if (str3 != null) {
                c19435m.m53962A("largest_contentful_paint_target_selector", str3);
            }
            Long l19 = this.firstInputDelay;
            if (l19 != null) {
                c19435m.m53975y("first_input_delay", Long.valueOf(l19.longValue()));
            }
            Long l24 = this.firstInputTime;
            if (l24 != null) {
                c19435m.m53975y("first_input_time", Long.valueOf(l24.longValue()));
            }
            String str4 = this.firstInputTargetSelector;
            if (str4 != null) {
                c19435m.m53962A("first_input_target_selector", str4);
            }
            Long l25 = this.interactionToNextPaint;
            if (l25 != null) {
                c19435m.m53975y("interaction_to_next_paint", Long.valueOf(l25.longValue()));
            }
            Long l26 = this.interactionToNextPaintTime;
            if (l26 != null) {
                c19435m.m53975y("interaction_to_next_paint_time", Long.valueOf(l26.longValue()));
            }
            String str5 = this.interactionToNextPaintTargetSelector;
            if (str5 != null) {
                c19435m.m53962A("interaction_to_next_paint_target_selector", str5);
            }
            Number number = this.cumulativeLayoutShift;
            if (number != null) {
                c19435m.m53975y("cumulative_layout_shift", number);
            }
            Long l27 = this.cumulativeLayoutShiftTime;
            if (l27 != null) {
                c19435m.m53975y("cumulative_layout_shift_time", Long.valueOf(l27.longValue()));
            }
            String str6 = this.cumulativeLayoutShiftTargetSelector;
            if (str6 != null) {
                c19435m.m53962A("cumulative_layout_shift_target_selector", str6);
            }
            Long l28 = this.domComplete;
            if (l28 != null) {
                c19435m.m53975y("dom_complete", Long.valueOf(l28.longValue()));
            }
            Long l29 = this.domContentLoaded;
            if (l29 != null) {
                c19435m.m53975y("dom_content_loaded", Long.valueOf(l29.longValue()));
            }
            Long l34 = this.domInteractive;
            if (l34 != null) {
                c19435m.m53975y("dom_interactive", Long.valueOf(l34.longValue()));
            }
            Long l35 = this.loadEvent;
            if (l35 != null) {
                c19435m.m53975y("load_event", Long.valueOf(l35.longValue()));
            }
            Long l36 = this.firstByte;
            if (l36 != null) {
                c19435m.m53975y("first_byte", Long.valueOf(l36.longValue()));
            }
            CustomTimings customTimings = this.customTimings;
            if (customTimings != null) {
                c19435m.m53972u("custom_timings", customTimings.m244509c());
            }
            Boolean bool = this.isActive;
            if (bool != null) {
                c19435m.m53973v("is_active", bool);
            }
            Boolean bool2 = this.isSlowRendered;
            if (bool2 != null) {
                c19435m.m53973v("is_slow_rendered", bool2);
            }
            c19435m.m53972u("action", this.action.m244434a());
            c19435m.m53972u("error", this.error.m244553a());
            Crash crash = this.crash;
            if (crash != null) {
                c19435m.m53972u(AppMeasurement.CRASH_ORIGIN, crash.m244501c());
            }
            LongTask longTask = this.longTask;
            if (longTask != null) {
                c19435m.m53972u("long_task", longTask.m244476a());
            }
            FrozenFrame frozenFrame = this.frozenFrame;
            if (frozenFrame != null) {
                c19435m.m53972u("frozen_frame", frozenFrame.m244588a());
            }
            List<SlowFrame> list = this.slowFrames;
            if (list != null) {
                C19430h c19430h = new C19430h(list.size());
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(((SlowFrame) it.next()).m244551a());
                }
                c19435m.m53972u("slow_frames", c19430h);
            }
            c19435m.m53972u("resource", this.resource.m244533a());
            Frustration frustration = this.frustration;
            if (frustration != null) {
                c19435m.m53972u("frustration", frustration.m244428a());
            }
            List<InForegroundPeriod> list2 = this.inForegroundPeriods;
            if (list2 != null) {
                C19430h c19430h2 = new C19430h(list2.size());
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    c19430h2.m53950u(((InForegroundPeriod) it4.next()).m244436a());
                }
                c19435m.m53972u("in_foreground_periods", c19430h2);
            }
            Number number2 = this.memoryAverage;
            if (number2 != null) {
                c19435m.m53975y("memory_average", number2);
            }
            Number number3 = this.memoryMax;
            if (number3 != null) {
                c19435m.m53975y("memory_max", number3);
            }
            Number number4 = this.cpuTicksCount;
            if (number4 != null) {
                c19435m.m53975y("cpu_ticks_count", number4);
            }
            Number number5 = this.cpuTicksPerSecond;
            if (number5 != null) {
                c19435m.m53975y("cpu_ticks_per_second", number5);
            }
            Number number6 = this.refreshRateAverage;
            if (number6 != null) {
                c19435m.m53975y("refresh_rate_average", number6);
            }
            Number number7 = this.refreshRateMin;
            if (number7 != null) {
                c19435m.m53975y("refresh_rate_min", number7);
            }
            Number number8 = this.slowFramesRate;
            if (number8 != null) {
                c19435m.m53975y("slow_frames_rate", number8);
            }
            Number number9 = this.freezeRate;
            if (number9 != null) {
                c19435m.m53975y("freeze_rate", number9);
            }
            FlutterBuildTime flutterBuildTime = this.flutterBuildTime;
            if (flutterBuildTime != null) {
                c19435m.m53972u("flutter_build_time", flutterBuildTime.m244582a());
            }
            FlutterBuildTime flutterBuildTime2 = this.flutterRasterTime;
            if (flutterBuildTime2 != null) {
                c19435m.m53972u("flutter_raster_time", flutterBuildTime2.m244582a());
            }
            FlutterBuildTime flutterBuildTime3 = this.jsRefreshRate;
            if (flutterBuildTime3 != null) {
                c19435m.m53972u("js_refresh_rate", flutterBuildTime3.m244582a());
            }
            Performance performance = this.performance;
            if (performance != null) {
                c19435m.m53972u("performance", performance.m244491a());
            }
            return c19435m;
        }

        @NotNull
        public String toString() {
            return "ViewEventView(id=" + this.id + ", referrer=" + this.referrer + ", url=" + this.url + ", name=" + this.name + ", loadingTime=" + this.loadingTime + ", networkSettledTime=" + this.networkSettledTime + ", interactionToNextViewTime=" + this.interactionToNextViewTime + ", loadingType=" + this.loadingType + ", timeSpent=" + this.timeSpent + ", firstContentfulPaint=" + this.firstContentfulPaint + ", largestContentfulPaint=" + this.largestContentfulPaint + ", largestContentfulPaintTargetSelector=" + this.largestContentfulPaintTargetSelector + ", firstInputDelay=" + this.firstInputDelay + ", firstInputTime=" + this.firstInputTime + ", firstInputTargetSelector=" + this.firstInputTargetSelector + ", interactionToNextPaint=" + this.interactionToNextPaint + ", interactionToNextPaintTime=" + this.interactionToNextPaintTime + ", interactionToNextPaintTargetSelector=" + this.interactionToNextPaintTargetSelector + ", cumulativeLayoutShift=" + this.cumulativeLayoutShift + ", cumulativeLayoutShiftTime=" + this.cumulativeLayoutShiftTime + ", cumulativeLayoutShiftTargetSelector=" + this.cumulativeLayoutShiftTargetSelector + ", domComplete=" + this.domComplete + ", domContentLoaded=" + this.domContentLoaded + ", domInteractive=" + this.domInteractive + ", loadEvent=" + this.loadEvent + ", firstByte=" + this.firstByte + ", customTimings=" + this.customTimings + ", isActive=" + this.isActive + ", isSlowRendered=" + this.isSlowRendered + ", action=" + this.action + ", error=" + this.error + ", crash=" + this.crash + ", longTask=" + this.longTask + ", frozenFrame=" + this.frozenFrame + ", slowFrames=" + this.slowFrames + ", resource=" + this.resource + ", frustration=" + this.frustration + ", inForegroundPeriods=" + this.inForegroundPeriods + ", memoryAverage=" + this.memoryAverage + ", memoryMax=" + this.memoryMax + ", cpuTicksCount=" + this.cpuTicksCount + ", cpuTicksPerSecond=" + this.cpuTicksPerSecond + ", refreshRateAverage=" + this.refreshRateAverage + ", refreshRateMin=" + this.refreshRateMin + ", slowFramesRate=" + this.slowFramesRate + ", freezeRate=" + this.freezeRate + ", flutterBuildTime=" + this.flutterBuildTime + ", flutterRasterTime=" + this.flutterRasterTime + ", jsRefreshRate=" + this.jsRefreshRate + ", performance=" + this.performance + ")";
        }

        public /* synthetic */ ViewEventView(String str, String str2, String str3, String str4, Long l14, Long l15, Long l16, f0 f0Var, long j14, Long l17, Long l18, String str5, Long l19, Long l24, String str6, Long l25, Long l26, String str7, Number number, Long l27, String str8, Long l28, Long l29, Long l34, Long l35, Long l36, CustomTimings customTimings, Boolean bool, Boolean bool2, Action action, Error error, Crash crash, LongTask longTask, FrozenFrame frozenFrame, List list, Resource resource, Frustration frustration, List list2, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, FlutterBuildTime flutterBuildTime, FlutterBuildTime flutterBuildTime2, FlutterBuildTime flutterBuildTime3, Performance performance, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : l14, (i14 & 32) != 0 ? null : l15, (i14 & 64) != 0 ? null : l16, (i14 & 128) != 0 ? null : f0Var, j14, (i14 & 512) != 0 ? null : l17, (i14 & 1024) != 0 ? null : l18, (i14 & 2048) != 0 ? null : str5, (i14 & 4096) != 0 ? null : l19, (i14 & Segment.SIZE) != 0 ? null : l24, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str6, (i14 & 32768) != 0 ? null : l25, (i14 & 65536) != 0 ? null : l26, (i14 & 131072) != 0 ? null : str7, (262144 & i14) != 0 ? null : number, (524288 & i14) != 0 ? null : l27, (1048576 & i14) != 0 ? null : str8, (2097152 & i14) != 0 ? null : l28, (4194304 & i14) != 0 ? null : l29, (8388608 & i14) != 0 ? null : l34, (16777216 & i14) != 0 ? null : l35, (33554432 & i14) != 0 ? null : l36, (67108864 & i14) != 0 ? null : customTimings, (134217728 & i14) != 0 ? null : bool, (268435456 & i14) != 0 ? null : bool2, action, error, (i14 & Integer.MIN_VALUE) != 0 ? null : crash, (i15 & 1) != 0 ? null : longTask, (i15 & 2) != 0 ? null : frozenFrame, (i15 & 4) != 0 ? null : list, resource, (i15 & 16) != 0 ? null : frustration, (i15 & 32) != 0 ? null : list2, (i15 & 64) != 0 ? null : number2, (i15 & 128) != 0 ? null : number3, (i15 & 256) != 0 ? null : number4, (i15 & 512) != 0 ? null : number5, (i15 & 1024) != 0 ? null : number6, (i15 & 2048) != 0 ? null : number7, (i15 & 4096) != 0 ? null : number8, (i15 & Segment.SIZE) != 0 ? null : number9, (i15 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : flutterBuildTime, (i15 & 32768) != 0 ? null : flutterBuildTime2, (i15 & 65536) != 0 ? null : flutterBuildTime3, (i15 & 131072) != 0 ? null : performance);
        }
    }
}
