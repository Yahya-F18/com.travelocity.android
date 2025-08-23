package vh0;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.JsonParseException;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActionEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bb\b\u0086\b\u0018\u0000 \u0085\u00012\u00020\u0001:=.<@C,FHLPTW[_cgkoswz~\u0082\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001Bë\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u0080\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010(\u001a\u00020'HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bC\u0010A\u001a\u0004\bD\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010A\u001a\u0004\bE\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u00101R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bC\u0010VR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\b@\u0010yR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u0019\u0010(\u001a\u00020'8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0084\u0001\u001a\u00020\u00068\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010A\u001a\u0005\b\u0083\u0001\u00101¨\u0006\u0098\u0001"}, m122960d2 = {"Lvh0/a;", "", "", "date", "Lvh0/a$i;", "application", "", "service", "version", "buildVersion", "buildId", "Lvh0/a$e;", "session", "Lvh0/a$g;", "source", "Lvh0/a$h;", "view", "Lvh0/a$n0;", "usr", "Lvh0/a$a;", ClickstreamConstants.ACCOUNT_CATEGORY, "Lvh0/a$n;", "connectivity", "Lvh0/a$y;", LayoutGridElement.JSON_PROPERTY_DISPLAY, "Lvh0/a$l0;", "synthetics", "Lvh0/a$k;", "ciTest", "Lvh0/a$f0;", "os", "Lvh0/a$w;", "device", "Lvh0/a$s;", "dd", "Lvh0/a$q;", "context", "Lvh0/a$o;", "container", "Lvh0/a$b;", "action", "<init>", "(JLvh0/a$i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvh0/a$e;Lvh0/a$g;Lvh0/a$h;Lvh0/a$n0;Lvh0/a$a;Lvh0/a$n;Lvh0/a$y;Lvh0/a$l0;Lvh0/a$k;Lvh0/a$f0;Lvh0/a$w;Lvh0/a$s;Lvh0/a$q;Lvh0/a$o;Lvh0/a$b;)V", "Lcom/google/gson/k;", "e", "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLvh0/a$i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvh0/a$e;Lvh0/a$g;Lvh0/a$h;Lvh0/a$n0;Lvh0/a$a;Lvh0/a$n;Lvh0/a$y;Lvh0/a$l0;Lvh0/a$k;Lvh0/a$f0;Lvh0/a$w;Lvh0/a$s;Lvh0/a$q;Lvh0/a$o;Lvh0/a$b;)Lvh0/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDate", "()J", "b", "Lvh0/a$i;", "getApplication", "()Lvh0/a$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getService", "d", "getVersion", "getBuildVersion", PhoneLaunchActivity.TAG, "getBuildId", "g", "Lvh0/a$e;", "getSession", "()Lvh0/a$e;", "h", "Lvh0/a$g;", "getSource", "()Lvh0/a$g;", "i", "Lvh0/a$h;", "getView", "()Lvh0/a$h;", "j", "Lvh0/a$n0;", "()Lvh0/a$n0;", "k", "Lvh0/a$a;", "getAccount", "()Lvh0/a$a;", "l", "Lvh0/a$n;", "getConnectivity", "()Lvh0/a$n;", "m", "Lvh0/a$y;", "getDisplay", "()Lvh0/a$y;", "n", "Lvh0/a$l0;", "getSynthetics", "()Lvh0/a$l0;", "o", "Lvh0/a$k;", "getCiTest", "()Lvh0/a$k;", "p", "Lvh0/a$f0;", "getOs", "()Lvh0/a$f0;", "q", "Lvh0/a$w;", "getDevice", "()Lvh0/a$w;", "r", "Lvh0/a$s;", "getDd", "()Lvh0/a$s;", "s", "Lvh0/a$q;", "()Lvh0/a$q;", "t", "Lvh0/a$o;", "getContainer", "()Lvh0/a$o;", "u", "Lvh0/a$b;", "getAction", "()Lvh0/a$b;", Defaults.ABLY_VERSION_PARAM, "getType", "type", "w", "x", "y", "z", "a0", "b0", "c0", "d0", "e0", "f0", "g0", "h0", "i0", "j0", "k0", "l0", "m0", "n0", "o0", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vh0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ActionEvent {

    /* renamed from: w, reason: from kotlin metadata */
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
    public final ActionEventSession session;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final g source;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActionEventView view;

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
    @NotNull
    public final ActionEventAction action;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final String type;

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0018\u0010\rR%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lvh0/a$a;", "", "", "id", "name", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "getAdditionalProperties", "()Ljava/util/Map;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.a$a, reason: from toString */
    public static final /* data */ class Account {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: e */
        @NotNull
        public static final String[] f317327e = {"id", "name"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/a$a$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$a;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Account m243935a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("name");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        if (!ArraysKt___ArraysKt.m123221O(m243936b(), entry.getKey())) {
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
            public final String[] m243936b() {
                return Account.f317327e;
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
        public final AbstractC19433k m243934b() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            String str = this.name;
            if (str != null) {
                c19435m.m53962A("name", str);
            }
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f317327e, key)) {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/a$a0;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$a0, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$a0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$a0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$a0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Error m243938a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243937a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\bB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lvh0/a$b0;", "", "", "Lvh0/a$m0;", "type", "<init>", "(Ljava/util/List;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getType", "()Ljava/util/List;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.a$b0, reason: from toString */
    public static final /* data */ class Frustration {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<m0> type;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$b0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$b0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$b0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Frustration m243942a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    C19430h jsonArray = jsonObject.m53965D("type").m53955j();
                    ArrayList arrayList = new ArrayList(jsonArray.size());
                    Intrinsics.checkNotNullExpressionValue(jsonArray, "jsonArray");
                    for (AbstractC19433k abstractC19433k : jsonArray) {
                        m0.Companion companion = m0.INSTANCE;
                        String strMo53949o = abstractC19433k.mo53949o();
                        Intrinsics.checkNotNullExpressionValue(strMo53949o, "it.asString");
                        arrayList.add(companion.m244003a(strMo53949o));
                    }
                    return new Frustration(arrayList);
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

        /* JADX WARN: Multi-variable type inference failed */
        public Frustration(@NotNull List<? extends m0> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243941a() {
            C19435m c19435m = new C19435m();
            C19430h c19430h = new C19430h(this.type.size());
            Iterator<T> it = this.type.iterator();
            while (it.hasNext()) {
                c19430h.m53950u(((m0) it.next()).m244002i());
            }
            c19435m.m53972u("type", c19430h);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Frustration) && Intrinsics.m123810e(this.type, ((Frustration) other).type);
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "Frustration(type=" + this.type + ")";
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0005¨\u0006\u0016"}, m122960d2 = {"Lvh0/a$c;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "setName", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$c, reason: from toString */
    public static final /* data */ class ActionEventActionTarget {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public String name;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$c$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ActionEventActionTarget m243944a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String name = jsonObject.m53965D("name").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    return new ActionEventActionTarget(name);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ActionEventActionTarget", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ActionEventActionTarget", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ActionEventActionTarget", e16);
                }
            }

            public Companion() {
            }
        }

        public ActionEventActionTarget(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243943a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("name", this.name);
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionEventActionTarget) && Intrinsics.m123810e(this.name, ((ActionEventActionTarget) other).name);
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionEventActionTarget(name=" + this.name + ")";
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lvh0/a$c0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$c0 */
    public enum c0 {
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$c0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$c0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$c0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final c0 m243948a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (c0 c0Var : c0.values()) {
                    if (Intrinsics.m123810e(c0Var.jsonValue, jsonString)) {
                        return c0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        c0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243947i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/a$d;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$d */
    public enum d {
        CUSTOM(C20312i.a.f69510m),
        CLICK("click"),
        TAP("tap"),
        SCROLL("scroll"),
        SWIPE("swipe"),
        APPLICATION_START("application_start"),
        BACK(PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK);


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$d$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final d m243952a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (d dVar : d.values()) {
                    if (Intrinsics.m123810e(dVar.jsonValue, jsonString)) {
                        return dVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        d(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243951i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/a$d0;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$d0, reason: from toString */
    public static final /* data */ class LongTask {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$d0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$d0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$d0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final LongTask m243954a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243953a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lvh0/a$e;", "", "", "id", "Lvh0/a$f;", "type", "", "hasReplay", "<init>", "(Ljava/lang/String;Lvh0/a$f;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "Lvh0/a$f;", "getType", "()Lvh0/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getHasReplay", "()Ljava/lang/Boolean;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$e, reason: from toString */
    public static final /* data */ class ActionEventSession {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final f type;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean hasReplay;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$e$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$e;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$e$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ActionEventSession m243956a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    f.Companion companion = f.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    f fVarM243964a = companion.m243964a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("has_replay");
                    Boolean boolValueOf = abstractC19433kM53965D != null ? Boolean.valueOf(abstractC19433kM53965D.mo53945b()) : null;
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new ActionEventSession(id4, fVarM243964a, boolValueOf);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ActionEventSession", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ActionEventSession", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ActionEventSession", e16);
                }
            }

            public Companion() {
            }
        }

        public ActionEventSession(@NotNull String id4, @NotNull f type, Boolean bool) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            this.id = id4;
            this.type = type;
            this.hasReplay = bool;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243955a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            c19435m.m53972u("type", this.type.m243963i());
            Boolean bool = this.hasReplay;
            if (bool != null) {
                c19435m.m53973v("has_replay", bool);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionEventSession)) {
                return false;
            }
            ActionEventSession actionEventSession = (ActionEventSession) other;
            return Intrinsics.m123810e(this.id, actionEventSession.id) && this.type == actionEventSession.type && Intrinsics.m123810e(this.hasReplay, actionEventSession.hasReplay);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
            Boolean bool = this.hasReplay;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "ActionEventSession(id=" + this.id + ", type=" + this.type + ", hasReplay=" + this.hasReplay + ")";
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lvh0/a$e0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$e0 */
    public enum e0 {
        CUSTOM_ATTRIBUTE("custom_attribute"),
        MASK_PLACEHOLDER("mask_placeholder"),
        STANDARD_ATTRIBUTE("standard_attribute"),
        TEXT_CONTENT("text_content"),
        MASK_DISALLOWED("mask_disallowed"),
        BLANK("blank");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$e0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$e0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$e0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final e0 m243960a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (e0 e0Var : e0.values()) {
                    if (Intrinsics.m123810e(e0Var.jsonValue, jsonString)) {
                        return e0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        e0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243959i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/a$f;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$f */
    public enum f {
        USER(RewardsTrackingProviderFactoryKt.USER),
        SYNTHETICS("synthetics"),
        CI_TEST("ci_test");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$f$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$f;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$f$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final f m243964a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (f fVar : f.values()) {
                    if (Intrinsics.m123810e(fVar.jsonValue, jsonString)) {
                        return fVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        f(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243963i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lvh0/a$g;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$g */
    public enum g {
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$g$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$g;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$g$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final g m243970a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (g gVar : g.values()) {
                    if (Intrinsics.m123810e(gVar.jsonValue, jsonString)) {
                        return gVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        g(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243969i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/a$g0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/Number;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/Number;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$g0 */
    public enum g0 {
        PLAN_1(1),
        PLAN_2(2);


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Number jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$g0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$g0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$g0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final g0 m243974a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (g0 g0Var : g0.values()) {
                    if (Intrinsics.m123810e(g0Var.jsonValue.toString(), jsonString)) {
                        return g0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        g0(Number number) {
            this.jsonValue = number;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243973i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/a$h0;", "", "", "x", "y", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getX", "()J", "b", "getY", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$h0, reason: from toString */
    public static final /* data */ class Position {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long x;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long y;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$h0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$h0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$h0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Position m243978a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Position(jsonObject.m53965D("x").mo53947m(), jsonObject.m53965D("y").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Position", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Position", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Position", e16);
                }
            }

            public Companion() {
            }
        }

        public Position(long j14, long j15) {
            this.x = j14;
            this.y = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243977a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("x", Long.valueOf(this.x));
            c19435m.m53975y("y", Long.valueOf(this.y));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Position)) {
                return false;
            }
            Position position = (Position) other;
            return this.x == position.x && this.y == position.y;
        }

        public int hashCode() {
            return (Long.hashCode(this.x) * 31) + Long.hashCode(this.y);
        }

        @NotNull
        public String toString() {
            return "Position(x=" + this.x + ", y=" + this.y + ")";
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/a$i;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$i, reason: from toString */
    public static final /* data */ class Application {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$i$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$i;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$i$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Application m243980a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243979a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/a$i0;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$i0, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$i0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$i0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$i0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Resource m243982a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243981a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\bB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lvh0/a$j;", "", "", "technology", "carrierName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTechnology", "b", "getCarrierName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$j, reason: from toString */
    public static final /* data */ class Cellular {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String technology;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String carrierName;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$j$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$j;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$j$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Cellular m243984a(@NotNull C19435m jsonObject) throws JsonParseException {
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

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243983a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/a$j0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$j0 */
    public enum j0 {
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$j0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$j0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$j0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final j0 m243988a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (j0 j0Var : j0.values()) {
                    if (Intrinsics.m123810e(j0Var.jsonValue, jsonString)) {
                        return j0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        j0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243987i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/a$k;", "", "", "testExecutionId", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTestExecutionId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$k, reason: from toString */
    public static final /* data */ class CiTest {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String testExecutionId;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$k$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$k;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$k$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final CiTest m243990a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243989a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/a$k0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$k0 */
    public enum k0 {
        CONNECTED("connected"),
        NOT_CONNECTED("not_connected"),
        MAYBE("maybe");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$k0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$k0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$k0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final k0 m243994a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (k0 k0Var : k0.values()) {
                    if (Intrinsics.m123810e(k0Var.jsonValue, jsonString)) {
                        return k0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        k0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m243993i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$l;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$l, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final ActionEvent m243995a(@NotNull C19435m jsonObject) throws JsonParseException {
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
            String strMo53949o;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                long jMo53947m = jsonObject.m53965D("date").mo53947m();
                C19435m it = jsonObject.m53965D("application").m53956k();
                Application.Companion companion = Application.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Application applicationM243980a = companion.m243980a(it);
                AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("service");
                String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("version");
                String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("build_version");
                String strMo53949o4 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("build_id");
                String strMo53949o5 = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null;
                C19435m it4 = jsonObject.m53965D("session").m53956k();
                ActionEventSession.Companion companion2 = ActionEventSession.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it4, "it");
                ActionEventSession actionEventSessionM243956a = companion2.m243956a(it4);
                AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("source");
                g gVarM243970a = (abstractC19433kM53965D5 == null || (strMo53949o = abstractC19433kM53965D5.mo53949o()) == null) ? null : g.INSTANCE.m243970a(strMo53949o);
                C19435m it5 = jsonObject.m53965D("view").m53956k();
                ActionEventView.Companion companion3 = ActionEventView.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it5, "it");
                ActionEventView actionEventViewM243976a = companion3.m243976a(it5);
                AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("usr");
                Usr usrM244011a = (abstractC19433kM53965D6 == null || (c19435mM53956k10 = abstractC19433kM53965D6.m53956k()) == null) ? null : Usr.INSTANCE.m244011a(c19435mM53956k10);
                AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D(ClickstreamConstants.ACCOUNT_CATEGORY);
                Account accountM243935a = (abstractC19433kM53965D7 == null || (c19435mM53956k9 = abstractC19433kM53965D7.m53956k()) == null) ? null : Account.INSTANCE.m243935a(c19435mM53956k9);
                AbstractC19433k abstractC19433kM53965D8 = jsonObject.m53965D("connectivity");
                Connectivity connectivityM244005a = (abstractC19433kM53965D8 == null || (c19435mM53956k8 = abstractC19433kM53965D8.m53956k()) == null) ? null : Connectivity.INSTANCE.m244005a(c19435mM53956k8);
                AbstractC19433k abstractC19433kM53965D9 = jsonObject.m53965D(LayoutGridElement.JSON_PROPERTY_DISPLAY);
                Display displayM244040a = (abstractC19433kM53965D9 == null || (c19435mM53956k7 = abstractC19433kM53965D9.m53956k()) == null) ? null : Display.INSTANCE.m244040a(c19435mM53956k7);
                AbstractC19433k abstractC19433kM53965D10 = jsonObject.m53965D("synthetics");
                Synthetics syntheticsM243997a = (abstractC19433kM53965D10 == null || (c19435mM53956k6 = abstractC19433kM53965D10.m53956k()) == null) ? null : Synthetics.INSTANCE.m243997a(c19435mM53956k6);
                AbstractC19433k abstractC19433kM53965D11 = jsonObject.m53965D("ci_test");
                CiTest ciTestM243990a = (abstractC19433kM53965D11 == null || (c19435mM53956k5 = abstractC19433kM53965D11.m53956k()) == null) ? null : CiTest.INSTANCE.m243990a(c19435mM53956k5);
                AbstractC19433k abstractC19433kM53965D12 = jsonObject.m53965D("os");
                Os osM243966a = (abstractC19433kM53965D12 == null || (c19435mM53956k4 = abstractC19433kM53965D12.m53956k()) == null) ? null : Os.INSTANCE.m243966a(c19435mM53956k4);
                AbstractC19433k abstractC19433kM53965D13 = jsonObject.m53965D("device");
                Device deviceM244034a = (abstractC19433kM53965D13 == null || (c19435mM53956k3 = abstractC19433kM53965D13.m53956k()) == null) ? null : Device.INSTANCE.m244034a(c19435mM53956k3);
                C19435m it6 = jsonObject.m53965D("_dd").m53956k();
                Dd.Companion companion4 = Dd.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it6, "it");
                Dd ddM244026a = companion4.m244026a(it6);
                AbstractC19433k abstractC19433kM53965D14 = jsonObject.m53965D("context");
                Context contextM244022a = (abstractC19433kM53965D14 == null || (c19435mM53956k2 = abstractC19433kM53965D14.m53956k()) == null) ? null : Context.INSTANCE.m244022a(c19435mM53956k2);
                AbstractC19433k abstractC19433kM53965D15 = jsonObject.m53965D("container");
                Container containerM244014a = (abstractC19433kM53965D15 == null || (c19435mM53956k = abstractC19433kM53965D15.m53956k()) == null) ? null : Container.INSTANCE.m244014a(c19435mM53956k);
                String strMo53949o6 = jsonObject.m53965D("type").mo53949o();
                C19435m it7 = jsonObject.m53965D("action").m53956k();
                ActionEventAction.Companion companion5 = ActionEventAction.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it7, "it");
                ActionEventAction actionEventActionM243940a = companion5.m243940a(it7);
                if (Intrinsics.m123810e(strMo53949o6, "action")) {
                    return new ActionEvent(jMo53947m, applicationM243980a, strMo53949o2, strMo53949o3, strMo53949o4, strMo53949o5, actionEventSessionM243956a, gVarM243970a, actionEventViewM243976a, usrM244011a, accountM243935a, connectivityM244005a, displayM244040a, syntheticsM243997a, ciTestM243990a, osM243966a, deviceM244034a, ddM244026a, contextM244022a, containerM244014a, actionEventActionM243940a);
                }
                throw new IllegalStateException("Check failed.");
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type ActionEvent", e14);
            } catch (NullPointerException e15) {
                throw new JsonParseException("Unable to parse json into type ActionEvent", e15);
            } catch (NumberFormatException e16) {
                throw new JsonParseException("Unable to parse json into type ActionEvent", e16);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lvh0/a$m0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$m0 */
    public enum m0 {
        RAGE_CLICK("rage_click"),
        DEAD_CLICK("dead_click"),
        ERROR_CLICK("error_click"),
        RAGE_TAP("rage_tap"),
        ERROR_TAP("error_tap");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$m0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$m0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$m0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final m0 m244003a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (m0 m0Var : m0.values()) {
                    if (Intrinsics.m123810e(m0Var.jsonValue, jsonString)) {
                        return m0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        m0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244002i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\u0019BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJX\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0011R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\u001f\u0010\"¨\u0006$"}, m122960d2 = {"Lvh0/a$n0;", "", "", "id", "name", "email", "anonymousId", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "e", "()Lcom/google/gson/k;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvh0/a$n0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEmail", "d", "getAnonymousId", "Ljava/util/Map;", "()Ljava/util/Map;", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.a$n0, reason: from toString */
    public static final /* data */ class Usr {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: g */
        @NotNull
        public static final String[] f317466g = {"id", "name", "email", "anonymous_id"};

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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/a$n0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$n0;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$n0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Usr m244011a(@NotNull C19435m jsonObject) throws JsonParseException {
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
                        if (!ArraysKt___ArraysKt.m123221O(m244012b(), entry.getKey())) {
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
            public final String[] m244012b() {
                return Usr.f317466g;
            }

            public Companion() {
            }
        }

        public Usr() {
            this(null, null, null, null, null, 31, null);
        }

        /* renamed from: c */
        public static /* synthetic */ Usr m244007c(Usr usr, String str, String str2, String str3, String str4, Map map, int i14, Object obj) {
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
            return usr.m244008b(str, str2, str5, str4, map2);
        }

        @NotNull
        /* renamed from: b */
        public final Usr m244008b(String id4, String name, String email, String anonymousId, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new Usr(id4, name, email, anonymousId, additionalProperties);
        }

        @NotNull
        /* renamed from: d */
        public final Map<String, Object> m244009d() {
            return this.additionalProperties;
        }

        @NotNull
        /* renamed from: e */
        public final AbstractC19433k m244010e() {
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
                if (!ArraysKt___ArraysKt.m123221O(f317466g, key)) {
                    c19435m.m53972u(key, C29925c.f111649a.m89291b(value));
                }
            }
            return c19435m;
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/a$o;", "", "Lvh0/a$p;", "view", "Lvh0/a$g;", "source", "<init>", "(Lvh0/a$p;Lvh0/a$g;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$p;", "getView", "()Lvh0/a$p;", "b", "Lvh0/a$g;", "getSource", "()Lvh0/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$o, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContainerView view;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final g source;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$o$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$o;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$o$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Container m244014a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    C19435m it = jsonObject.m53965D("view").m53956k();
                    ContainerView.Companion companion = ContainerView.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    ContainerView containerViewM244018a = companion.m244018a(it);
                    g.Companion companion2 = g.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("source").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"source\").asString");
                    return new Container(containerViewM244018a, companion2.m243970a(strMo53949o));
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

        public Container(@NotNull ContainerView view, @NotNull g source) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(source, "source");
            this.view = view;
            this.source = source;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244013a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("view", this.view.m244017a());
            c19435m.m53972u("source", this.source.m243969i());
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/a$o0;", "", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getWidth", "()Ljava/lang/Number;", "b", "getHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$o0, reason: from toString */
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$o0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$o0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$o0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Viewport m244016a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244015a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/a$p;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$p, reason: from toString */
    public static final /* data */ class ContainerView {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$p$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$p;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$p$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ContainerView m244018a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244017a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\nB\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvh0/a$q;", "", "", "", "additionalProperties", "<init>", "(Ljava/util/Map;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Lvh0/a$q;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.a$q, reason: from toString */
    public static final /* data */ class Context {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$q$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$q;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$q$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Context m244022a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final Context m244019a(@NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new Context(additionalProperties);
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m244020b() {
            return this.additionalProperties;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244021c() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/a$r;", "", "", "count", "<init>", "(J)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getCount", "()J", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$r, reason: from toString */
    public static final /* data */ class Crash {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long count;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$r$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$r;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$r$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Crash m244024a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244023a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001\rB7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006-"}, m122960d2 = {"Lvh0/a$s;", "", "Lvh0/a$v;", "session", "Lvh0/a$m;", "configuration", "", "browserSdkVersion", "Lvh0/a$t;", "action", "<init>", "(Lvh0/a$v;Lvh0/a$m;Ljava/lang/String;Lvh0/a$t;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$v;", "getSession", "()Lvh0/a$v;", "b", "Lvh0/a$m;", "getConfiguration", "()Lvh0/a$m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getBrowserSdkVersion", "d", "Lvh0/a$t;", "getAction", "()Lvh0/a$t;", "", "e", "J", "getFormatVersion", "()J", "formatVersion", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$s, reason: from toString */
    public static final /* data */ class Dd {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DdSession session;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Configuration configuration;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String browserSdkVersion;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DdAction action;

        /* renamed from: e, reason: from kotlin metadata */
        public final long formatVersion;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$s$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$s;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$s$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Dd m244026a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                C19435m c19435mM53956k3;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    long jMo53947m = jsonObject.m53965D("format_version").mo53947m();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("session");
                    DdAction ddActionM244028a = null;
                    DdSession ddSessionM244032a = (abstractC19433kM53965D == null || (c19435mM53956k3 = abstractC19433kM53965D.m53956k()) == null) ? null : DdSession.INSTANCE.m244032a(c19435mM53956k3);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("configuration");
                    Configuration configurationM243999a = (abstractC19433kM53965D2 == null || (c19435mM53956k2 = abstractC19433kM53965D2.m53956k()) == null) ? null : Configuration.INSTANCE.m243999a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("browser_sdk_version");
                    String strMo53949o = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("action");
                    if (abstractC19433kM53965D4 != null && (c19435mM53956k = abstractC19433kM53965D4.m53956k()) != null) {
                        ddActionM244028a = DdAction.INSTANCE.m244028a(c19435mM53956k);
                    }
                    if (jMo53947m == 2) {
                        return new Dd(ddSessionM244032a, configurationM243999a, strMo53949o, ddActionM244028a);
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

        public Dd() {
            this(null, null, null, null, 15, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244025a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("format_version", Long.valueOf(this.formatVersion));
            DdSession ddSession = this.session;
            if (ddSession != null) {
                c19435m.m53972u("session", ddSession.m244031a());
            }
            Configuration configuration = this.configuration;
            if (configuration != null) {
                c19435m.m53972u("configuration", configuration.m243998a());
            }
            String str = this.browserSdkVersion;
            if (str != null) {
                c19435m.m53962A("browser_sdk_version", str);
            }
            DdAction ddAction = this.action;
            if (ddAction != null) {
                c19435m.m53972u("action", ddAction.m244027a());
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
            return Intrinsics.m123810e(this.session, dd4.session) && Intrinsics.m123810e(this.configuration, dd4.configuration) && Intrinsics.m123810e(this.browserSdkVersion, dd4.browserSdkVersion) && Intrinsics.m123810e(this.action, dd4.action);
        }

        public int hashCode() {
            DdSession ddSession = this.session;
            int iHashCode = (ddSession == null ? 0 : ddSession.hashCode()) * 31;
            Configuration configuration = this.configuration;
            int iHashCode2 = (iHashCode + (configuration == null ? 0 : configuration.hashCode())) * 31;
            String str = this.browserSdkVersion;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            DdAction ddAction = this.action;
            return iHashCode3 + (ddAction != null ? ddAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Dd(session=" + this.session + ", configuration=" + this.configuration + ", browserSdkVersion=" + this.browserSdkVersion + ", action=" + this.action + ")";
        }

        public Dd(DdSession ddSession, Configuration configuration, String str, DdAction ddAction) {
            this.session = ddSession;
            this.configuration = configuration;
            this.browserSdkVersion = str;
            this.action = ddAction;
            this.formatVersion = 2L;
        }

        public /* synthetic */ Dd(DdSession ddSession, Configuration configuration, String str, DdAction ddAction, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : ddSession, (i14 & 2) != 0 ? null : configuration, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : ddAction);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001\u000bB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lvh0/a$t;", "", "Lvh0/a$h0;", "position", "Lvh0/a$u;", "target", "Lvh0/a$e0;", "nameSource", "<init>", "(Lvh0/a$h0;Lvh0/a$u;Lvh0/a$e0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$h0;", "getPosition", "()Lvh0/a$h0;", "b", "Lvh0/a$u;", "getTarget", "()Lvh0/a$u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/a$e0;", "getNameSource", "()Lvh0/a$e0;", "setNameSource", "(Lvh0/a$e0;)V", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$t, reason: from toString */
    public static final /* data */ class DdAction {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Position position;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DdActionTarget target;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public e0 nameSource;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$t$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$t;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$t$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final DdAction m244028a(@NotNull C19435m jsonObject) throws JsonParseException {
                String strMo53949o;
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("position");
                    e0 e0VarM243960a = null;
                    Position positionM243978a = (abstractC19433kM53965D == null || (c19435mM53956k2 = abstractC19433kM53965D.m53956k()) == null) ? null : Position.INSTANCE.m243978a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("target");
                    DdActionTarget ddActionTargetM244030a = (abstractC19433kM53965D2 == null || (c19435mM53956k = abstractC19433kM53965D2.m53956k()) == null) ? null : DdActionTarget.INSTANCE.m244030a(c19435mM53956k);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("name_source");
                    if (abstractC19433kM53965D3 != null && (strMo53949o = abstractC19433kM53965D3.mo53949o()) != null) {
                        e0VarM243960a = e0.INSTANCE.m243960a(strMo53949o);
                    }
                    return new DdAction(positionM243978a, ddActionTargetM244030a, e0VarM243960a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type DdAction", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type DdAction", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type DdAction", e16);
                }
            }

            public Companion() {
            }
        }

        public DdAction() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244027a() {
            C19435m c19435m = new C19435m();
            Position position = this.position;
            if (position != null) {
                c19435m.m53972u("position", position.m243977a());
            }
            DdActionTarget ddActionTarget = this.target;
            if (ddActionTarget != null) {
                c19435m.m53972u("target", ddActionTarget.m244029a());
            }
            e0 e0Var = this.nameSource;
            if (e0Var != null) {
                c19435m.m53972u("name_source", e0Var.m243959i());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DdAction)) {
                return false;
            }
            DdAction ddAction = (DdAction) other;
            return Intrinsics.m123810e(this.position, ddAction.position) && Intrinsics.m123810e(this.target, ddAction.target) && this.nameSource == ddAction.nameSource;
        }

        public int hashCode() {
            Position position = this.position;
            int iHashCode = (position == null ? 0 : position.hashCode()) * 31;
            DdActionTarget ddActionTarget = this.target;
            int iHashCode2 = (iHashCode + (ddActionTarget == null ? 0 : ddActionTarget.hashCode())) * 31;
            e0 e0Var = this.nameSource;
            return iHashCode2 + (e0Var != null ? e0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DdAction(position=" + this.position + ", target=" + this.target + ", nameSource=" + this.nameSource + ")";
        }

        public DdAction(Position position, DdActionTarget ddActionTarget, e0 e0Var) {
            this.position = position;
            this.target = ddActionTarget;
            this.nameSource = e0Var;
        }

        public /* synthetic */ DdAction(Position position, DdActionTarget ddActionTarget, e0 e0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : position, (i14 & 2) != 0 ? null : ddActionTarget, (i14 & 4) != 0 ? null : e0Var);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lvh0/a$u;", "", "", "selector", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSelector", "b", "Ljava/lang/Long;", "getWidth", "()Ljava/lang/Long;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getHeight", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$u, reason: from toString */
    public static final /* data */ class DdActionTarget {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String selector;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Long width;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Long height;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$u$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$u;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$u$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final DdActionTarget m244030a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("selector");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D(OTUXParamsKeys.OT_UX_WIDTH);
                    Long lValueOf = abstractC19433kM53965D2 != null ? Long.valueOf(abstractC19433kM53965D2.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D(OTUXParamsKeys.OT_UX_HEIGHT);
                    return new DdActionTarget(strMo53949o, lValueOf, abstractC19433kM53965D3 != null ? Long.valueOf(abstractC19433kM53965D3.mo53947m()) : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type DdActionTarget", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type DdActionTarget", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type DdActionTarget", e16);
                }
            }

            public Companion() {
            }
        }

        public DdActionTarget() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244029a() {
            C19435m c19435m = new C19435m();
            String str = this.selector;
            if (str != null) {
                c19435m.m53962A("selector", str);
            }
            Long l14 = this.width;
            if (l14 != null) {
                c19435m.m53975y(OTUXParamsKeys.OT_UX_WIDTH, Long.valueOf(l14.longValue()));
            }
            Long l15 = this.height;
            if (l15 != null) {
                c19435m.m53975y(OTUXParamsKeys.OT_UX_HEIGHT, Long.valueOf(l15.longValue()));
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DdActionTarget)) {
                return false;
            }
            DdActionTarget ddActionTarget = (DdActionTarget) other;
            return Intrinsics.m123810e(this.selector, ddActionTarget.selector) && Intrinsics.m123810e(this.width, ddActionTarget.width) && Intrinsics.m123810e(this.height, ddActionTarget.height);
        }

        public int hashCode() {
            String str = this.selector;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l14 = this.width;
            int iHashCode2 = (iHashCode + (l14 == null ? 0 : l14.hashCode())) * 31;
            Long l15 = this.height;
            return iHashCode2 + (l15 != null ? l15.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DdActionTarget(selector=" + this.selector + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public DdActionTarget(String str, Long l14, Long l15) {
            this.selector = str;
            this.width = l14;
            this.height = l15;
        }

        public /* synthetic */ DdActionTarget(String str, Long l14, Long l15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : l14, (i14 & 4) != 0 ? null : l15);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/a$v;", "", "Lvh0/a$g0;", "plan", "Lvh0/a$j0;", "sessionPrecondition", "<init>", "(Lvh0/a$g0;Lvh0/a$j0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$g0;", "getPlan", "()Lvh0/a$g0;", "b", "Lvh0/a$j0;", "getSessionPrecondition", "()Lvh0/a$j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$v, reason: from toString */
    public static final /* data */ class DdSession {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final g0 plan;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final j0 sessionPrecondition;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$v$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$v;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$v$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final DdSession m244032a(@NotNull C19435m jsonObject) throws JsonParseException {
                String strMo53949o;
                String strMo53949o2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("plan");
                    j0 j0VarM243988a = null;
                    g0 g0VarM243974a = (abstractC19433kM53965D == null || (strMo53949o2 = abstractC19433kM53965D.mo53949o()) == null) ? null : g0.INSTANCE.m243974a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("session_precondition");
                    if (abstractC19433kM53965D2 != null && (strMo53949o = abstractC19433kM53965D2.mo53949o()) != null) {
                        j0VarM243988a = j0.INSTANCE.m243988a(strMo53949o);
                    }
                    return new DdSession(g0VarM243974a, j0VarM243988a);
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
        public final AbstractC19433k m244031a() {
            C19435m c19435m = new C19435m();
            g0 g0Var = this.plan;
            if (g0Var != null) {
                c19435m.m53972u("plan", g0Var.m243973i());
            }
            j0 j0Var = this.sessionPrecondition;
            if (j0Var != null) {
                c19435m.m53972u("session_precondition", j0Var.m243987i());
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
            g0 g0Var = this.plan;
            int iHashCode = (g0Var == null ? 0 : g0Var.hashCode()) * 31;
            j0 j0Var = this.sessionPrecondition;
            return iHashCode + (j0Var != null ? j0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DdSession(plan=" + this.plan + ", sessionPrecondition=" + this.sessionPrecondition + ")";
        }

        public DdSession(g0 g0Var, j0 j0Var) {
            this.plan = g0Var;
            this.sessionPrecondition = j0Var;
        }

        public /* synthetic */ DdSession(g0 g0Var, j0 j0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : g0Var, (i14 & 2) != 0 ? null : j0Var);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, m122960d2 = {"Lvh0/a$w;", "", "Lvh0/a$x;", "type", "", "name", "model", "brand", "architecture", "<init>", "(Lvh0/a$x;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$x;", "getType", "()Lvh0/a$x;", "b", "Ljava/lang/String;", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getModel", "d", "getBrand", "e", "getArchitecture", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$w, reason: from toString */
    public static final /* data */ class Device {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final x type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String model;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String brand;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String architecture;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$w$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$w;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$w$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Device m244034a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    x.Companion companion = x.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    x xVarM244038a = companion.m244038a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("model");
                    String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("brand");
                    String strMo53949o4 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("architecture");
                    return new Device(xVarM244038a, strMo53949o2, strMo53949o3, strMo53949o4, abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null);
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

        public Device(@NotNull x type, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.name = str;
            this.model = str2;
            this.brand = str3;
            this.architecture = str4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244033a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("type", this.type.m244037i());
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/a$x;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$x */
    public enum x {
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$x$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$x;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$x$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final x m244038a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (x xVar : x.values()) {
                    if (Intrinsics.m123810e(xVar.jsonValue, jsonString)) {
                        return xVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        x(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244037i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/a$y;", "", "Lvh0/a$o0;", "viewport", "<init>", "(Lvh0/a$o0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$o0;", "getViewport", "()Lvh0/a$o0;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$y, reason: from toString */
    public static final /* data */ class Display {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Viewport viewport;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$y$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$y;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$y$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Display m244040a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("viewport");
                    return new Display((abstractC19433kM53965D == null || (c19435mM53956k = abstractC19433kM53965D.m53956k()) == null) ? null : Viewport.INSTANCE.m244016a(c19435mM53956k));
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
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244039a() {
            C19435m c19435m = new C19435m();
            Viewport viewport = this.viewport;
            if (viewport != null) {
                c19435m.m53972u("viewport", viewport.m244015a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Display) && Intrinsics.m123810e(this.viewport, ((Display) other).viewport);
        }

        public int hashCode() {
            Viewport viewport = this.viewport;
            if (viewport == null) {
                return 0;
            }
            return viewport.hashCode();
        }

        @NotNull
        public String toString() {
            return "Display(viewport=" + this.viewport + ")";
        }

        public Display(Viewport viewport) {
            this.viewport = viewport;
        }

        public /* synthetic */ Display(Viewport viewport, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : viewport);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007¨\u0006\u0010"}, m122960d2 = {"Lvh0/a$z;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$z */
    public enum z {
        SLOW_2G("slow-2g"),
        f317521g("2g"),
        f317522h("3g"),
        f317523i("4g");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$z$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/a$z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/a$z;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$z$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final z m244044a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (z zVar : z.values()) {
                    if (Intrinsics.m123810e(zVar.jsonValue, jsonString)) {
                        return zVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        z(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244043i() {
            return new C19437o(this.jsonValue);
        }
    }

    public ActionEvent(long j14, @NotNull Application application, String str, String str2, String str3, String str4, @NotNull ActionEventSession session, g gVar, @NotNull ActionEventView view, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, @NotNull Dd dd4, Context context, Container container, @NotNull ActionEventAction action) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dd4, "dd");
        Intrinsics.checkNotNullParameter(action, "action");
        this.date = j14;
        this.application = application;
        this.service = str;
        this.version = str2;
        this.buildVersion = str3;
        this.buildId = str4;
        this.session = session;
        this.source = gVar;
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
        this.action = action;
        this.type = "action";
    }

    /* renamed from: b */
    public static /* synthetic */ ActionEvent m243928b(ActionEvent actionEvent, long j14, Application application, String str, String str2, String str3, String str4, ActionEventSession actionEventSession, g gVar, ActionEventView actionEventView, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, Dd dd4, Context context, Container container, ActionEventAction actionEventAction, int i14, Object obj) {
        ActionEventAction actionEventAction2;
        Container container2;
        long j15 = (i14 & 1) != 0 ? actionEvent.date : j14;
        Application application2 = (i14 & 2) != 0 ? actionEvent.application : application;
        String str5 = (i14 & 4) != 0 ? actionEvent.service : str;
        String str6 = (i14 & 8) != 0 ? actionEvent.version : str2;
        String str7 = (i14 & 16) != 0 ? actionEvent.buildVersion : str3;
        String str8 = (i14 & 32) != 0 ? actionEvent.buildId : str4;
        ActionEventSession actionEventSession2 = (i14 & 64) != 0 ? actionEvent.session : actionEventSession;
        g gVar2 = (i14 & 128) != 0 ? actionEvent.source : gVar;
        ActionEventView actionEventView2 = (i14 & 256) != 0 ? actionEvent.view : actionEventView;
        Usr usr2 = (i14 & 512) != 0 ? actionEvent.usr : usr;
        Account account2 = (i14 & 1024) != 0 ? actionEvent.account : account;
        Connectivity connectivity2 = (i14 & 2048) != 0 ? actionEvent.connectivity : connectivity;
        Display display2 = (i14 & 4096) != 0 ? actionEvent.display : display;
        long j16 = j15;
        Synthetics synthetics2 = (i14 & Segment.SIZE) != 0 ? actionEvent.synthetics : synthetics;
        CiTest ciTest2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? actionEvent.ciTest : ciTest;
        Os os5 = (i14 & 32768) != 0 ? actionEvent.os : os4;
        Device device2 = (i14 & 65536) != 0 ? actionEvent.device : device;
        Dd dd5 = (i14 & 131072) != 0 ? actionEvent.dd : dd4;
        Context context2 = (i14 & 262144) != 0 ? actionEvent.context : context;
        Container container3 = (i14 & 524288) != 0 ? actionEvent.container : container;
        if ((i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0) {
            container2 = container3;
            actionEventAction2 = actionEvent.action;
        } else {
            actionEventAction2 = actionEventAction;
            container2 = container3;
        }
        return actionEvent.m243929a(j16, application2, str5, str6, str7, str8, actionEventSession2, gVar2, actionEventView2, usr2, account2, connectivity2, display2, synthetics2, ciTest2, os5, device2, dd5, context2, container2, actionEventAction2);
    }

    @NotNull
    /* renamed from: a */
    public final ActionEvent m243929a(long date, @NotNull Application application, String service, String version, String buildVersion, String buildId, @NotNull ActionEventSession session, g source, @NotNull ActionEventView view, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, @NotNull Dd dd4, Context context, Container container, @NotNull ActionEventAction action) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dd4, "dd");
        Intrinsics.checkNotNullParameter(action, "action");
        return new ActionEvent(date, application, service, version, buildVersion, buildId, session, source, view, usr, account, connectivity, display, synthetics, ciTest, os4, device, dd4, context, container, action);
    }

    /* renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* renamed from: d, reason: from getter */
    public final Usr getUsr() {
        return this.usr;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC19433k m243932e() {
        C19435m c19435m = new C19435m();
        c19435m.m53975y("date", Long.valueOf(this.date));
        c19435m.m53972u("application", this.application.m243979a());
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
        c19435m.m53972u("session", this.session.m243955a());
        g gVar = this.source;
        if (gVar != null) {
            c19435m.m53972u("source", gVar.m243969i());
        }
        c19435m.m53972u("view", this.view.m243975a());
        Usr usr = this.usr;
        if (usr != null) {
            c19435m.m53972u("usr", usr.m244010e());
        }
        Account account = this.account;
        if (account != null) {
            c19435m.m53972u(ClickstreamConstants.ACCOUNT_CATEGORY, account.m243934b());
        }
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            c19435m.m53972u("connectivity", connectivity.m244004a());
        }
        Display display = this.display;
        if (display != null) {
            c19435m.m53972u(LayoutGridElement.JSON_PROPERTY_DISPLAY, display.m244039a());
        }
        Synthetics synthetics = this.synthetics;
        if (synthetics != null) {
            c19435m.m53972u("synthetics", synthetics.m243996a());
        }
        CiTest ciTest = this.ciTest;
        if (ciTest != null) {
            c19435m.m53972u("ci_test", ciTest.m243989a());
        }
        Os os4 = this.os;
        if (os4 != null) {
            c19435m.m53972u("os", os4.m243965a());
        }
        Device device = this.device;
        if (device != null) {
            c19435m.m53972u("device", device.m244033a());
        }
        c19435m.m53972u("_dd", this.dd.m244025a());
        Context context = this.context;
        if (context != null) {
            c19435m.m53972u("context", context.m244021c());
        }
        Container container = this.container;
        if (container != null) {
            c19435m.m53972u("container", container.m244013a());
        }
        c19435m.m53962A("type", this.type);
        c19435m.m53972u("action", this.action.m243939a());
        return c19435m;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionEvent)) {
            return false;
        }
        ActionEvent actionEvent = (ActionEvent) other;
        return this.date == actionEvent.date && Intrinsics.m123810e(this.application, actionEvent.application) && Intrinsics.m123810e(this.service, actionEvent.service) && Intrinsics.m123810e(this.version, actionEvent.version) && Intrinsics.m123810e(this.buildVersion, actionEvent.buildVersion) && Intrinsics.m123810e(this.buildId, actionEvent.buildId) && Intrinsics.m123810e(this.session, actionEvent.session) && this.source == actionEvent.source && Intrinsics.m123810e(this.view, actionEvent.view) && Intrinsics.m123810e(this.usr, actionEvent.usr) && Intrinsics.m123810e(this.account, actionEvent.account) && Intrinsics.m123810e(this.connectivity, actionEvent.connectivity) && Intrinsics.m123810e(this.display, actionEvent.display) && Intrinsics.m123810e(this.synthetics, actionEvent.synthetics) && Intrinsics.m123810e(this.ciTest, actionEvent.ciTest) && Intrinsics.m123810e(this.os, actionEvent.os) && Intrinsics.m123810e(this.device, actionEvent.device) && Intrinsics.m123810e(this.dd, actionEvent.dd) && Intrinsics.m123810e(this.context, actionEvent.context) && Intrinsics.m123810e(this.container, actionEvent.container) && Intrinsics.m123810e(this.action, actionEvent.action);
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
        g gVar = this.source;
        int iHashCode6 = (((iHashCode5 + (gVar == null ? 0 : gVar.hashCode())) * 31) + this.view.hashCode()) * 31;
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
        return ((iHashCode15 + (container != null ? container.hashCode() : 0)) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActionEvent(date=" + this.date + ", application=" + this.application + ", service=" + this.service + ", version=" + this.version + ", buildVersion=" + this.buildVersion + ", buildId=" + this.buildId + ", session=" + this.session + ", source=" + this.source + ", view=" + this.view + ", usr=" + this.usr + ", account=" + this.account + ", connectivity=" + this.connectivity + ", display=" + this.display + ", synthetics=" + this.synthetics + ", ciTest=" + this.ciTest + ", os=" + this.os + ", device=" + this.device + ", dd=" + this.dd + ", context=" + this.context + ", container=" + this.container + ", action=" + this.action + ")";
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/a$m;", "", "", "sessionSampleRate", "sessionReplaySampleRate", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getSessionSampleRate", "()Ljava/lang/Number;", "b", "getSessionReplaySampleRate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$m, reason: from toString */
    public static final /* data */ class Configuration {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number sessionSampleRate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Number sessionReplaySampleRate;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$m$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$m;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$m$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Configuration m243999a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    Number sessionSampleRate = jsonObject.m53965D("session_sample_rate").mo53948n();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("session_replay_sample_rate");
                    Number numberMo53948n = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53948n() : null;
                    Intrinsics.checkNotNullExpressionValue(sessionSampleRate, "sessionSampleRate");
                    return new Configuration(sessionSampleRate, numberMo53948n);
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

        public Configuration(@NotNull Number sessionSampleRate, Number number) {
            Intrinsics.checkNotNullParameter(sessionSampleRate, "sessionSampleRate");
            this.sessionSampleRate = sessionSampleRate;
            this.sessionReplaySampleRate = number;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243998a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("session_sample_rate", this.sessionSampleRate);
            Number number = this.sessionReplaySampleRate;
            if (number != null) {
                c19435m.m53975y("session_replay_sample_rate", number);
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
            return Intrinsics.m123810e(this.sessionSampleRate, configuration.sessionSampleRate) && Intrinsics.m123810e(this.sessionReplaySampleRate, configuration.sessionReplaySampleRate);
        }

        public int hashCode() {
            int iHashCode = this.sessionSampleRate.hashCode() * 31;
            Number number = this.sessionReplaySampleRate;
            return iHashCode + (number == null ? 0 : number.hashCode());
        }

        @NotNull
        public String toString() {
            return "Configuration(sessionSampleRate=" + this.sessionSampleRate + ", sessionReplaySampleRate=" + this.sessionReplaySampleRate + ")";
        }

        public /* synthetic */ Configuration(Number number, Number number2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(number, (i14 & 2) != 0 ? null : number2);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\nB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/a$l0;", "", "", "testId", "resultId", "", "injected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTestId", "b", "getResultId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getInjected", "()Ljava/lang/Boolean;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$l0, reason: from toString */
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$l0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$l0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$l0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Synthetics m243997a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243996a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lvh0/a$f0;", "", "", "name", "version", "build", "versionMajor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "b", "getVersion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getBuild", "d", "getVersionMajor", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$f0, reason: from toString */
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

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$f0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$f0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$f0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Os m243966a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m243965a() {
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

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001\u000eB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lvh0/a$n;", "", "Lvh0/a$k0;", "status", "", "Lvh0/a$c0;", "interfaces", "Lvh0/a$z;", "effectiveType", "Lvh0/a$j;", "cellular", "<init>", "(Lvh0/a$k0;Ljava/util/List;Lvh0/a$z;Lvh0/a$j;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$k0;", "getStatus", "()Lvh0/a$k0;", "b", "Ljava/util/List;", "getInterfaces", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/a$z;", "getEffectiveType", "()Lvh0/a$z;", "d", "Lvh0/a$j;", "getCellular", "()Lvh0/a$j;", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.a$n, reason: from toString */
    public static final /* data */ class Connectivity {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final k0 status;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<c0> interfaces;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final z effectiveType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Cellular cellular;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$n$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$n;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.a$n$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Connectivity m244005a(@NotNull C19435m jsonObject) throws JsonParseException {
                ArrayList arrayList;
                C19435m c19435mM53956k;
                String strMo53949o;
                C19430h c19430hM53955j;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    k0.Companion companion = k0.INSTANCE;
                    String strMo53949o2 = jsonObject.m53965D("status").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o2, "jsonObject.get(\"status\").asString");
                    k0 k0VarM243994a = companion.m243994a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("interfaces");
                    Cellular cellularM243984a = null;
                    if (abstractC19433kM53965D == null || (c19430hM53955j = abstractC19433kM53965D.m53955j()) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c19430hM53955j.size());
                        for (AbstractC19433k abstractC19433k : c19430hM53955j) {
                            c0.Companion companion2 = c0.INSTANCE;
                            String strMo53949o3 = abstractC19433k.mo53949o();
                            Intrinsics.checkNotNullExpressionValue(strMo53949o3, "it.asString");
                            arrayList.add(companion2.m243948a(strMo53949o3));
                        }
                    }
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("effective_type");
                    z zVarM244044a = (abstractC19433kM53965D2 == null || (strMo53949o = abstractC19433kM53965D2.mo53949o()) == null) ? null : z.INSTANCE.m244044a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("cellular");
                    if (abstractC19433kM53965D3 != null && (c19435mM53956k = abstractC19433kM53965D3.m53956k()) != null) {
                        cellularM243984a = Cellular.INSTANCE.m243984a(c19435mM53956k);
                    }
                    return new Connectivity(k0VarM243994a, arrayList, zVarM244044a, cellularM243984a);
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
        public Connectivity(@NotNull k0 status, List<? extends c0> list, z zVar, Cellular cellular) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.interfaces = list;
            this.effectiveType = zVar;
            this.cellular = cellular;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244004a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("status", this.status.m243993i());
            List<c0> list = this.interfaces;
            if (list != null) {
                C19430h c19430h = new C19430h(list.size());
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(((c0) it.next()).m243947i());
                }
                c19435m.m53972u("interfaces", c19430h);
            }
            z zVar = this.effectiveType;
            if (zVar != null) {
                c19435m.m53972u("effective_type", zVar.m244043i());
            }
            Cellular cellular = this.cellular;
            if (cellular != null) {
                c19435m.m53972u("cellular", cellular.m243983a());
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
            List<c0> list = this.interfaces;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            z zVar = this.effectiveType;
            int iHashCode3 = (iHashCode2 + (zVar == null ? 0 : zVar.hashCode())) * 31;
            Cellular cellular = this.cellular;
            return iHashCode3 + (cellular != null ? cellular.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Connectivity(status=" + this.status + ", interfaces=" + this.interfaces + ", effectiveType=" + this.effectiveType + ", cellular=" + this.cellular + ")";
        }

        public /* synthetic */ Connectivity(k0 k0Var, List list, z zVar, Cellular cellular, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(k0Var, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : zVar, (i14 & 8) != 0 ? null : cellular);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001\fB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lvh0/a$h;", "", "", "id", "referrer", "url", "name", "", "inForeground", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "getReferrer", "setReferrer", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getUrl", "setUrl", "d", "getName", "setName", "e", "Ljava/lang/Boolean;", "getInForeground", "()Ljava/lang/Boolean;", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$h, reason: from toString */
    public static final /* data */ class ActionEventView {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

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
        public final Boolean inForeground;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$h$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$h;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$h$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ActionEventView m243976a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("referrer");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    String url = jsonObject.m53965D("url").mo53949o();
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("in_foreground");
                    Boolean boolValueOf = abstractC19433kM53965D3 != null ? Boolean.valueOf(abstractC19433kM53965D3.mo53945b()) : null;
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    Intrinsics.checkNotNullExpressionValue(url, "url");
                    return new ActionEventView(id4, strMo53949o, url, strMo53949o2, boolValueOf);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ActionEventView", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ActionEventView", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ActionEventView", e16);
                }
            }

            public Companion() {
            }
        }

        public ActionEventView(@NotNull String id4, String str, @NotNull String url, String str2, Boolean bool) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            this.id = id4;
            this.referrer = str;
            this.url = url;
            this.name = str2;
            this.inForeground = bool;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243975a() {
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
            Boolean bool = this.inForeground;
            if (bool != null) {
                c19435m.m53973v("in_foreground", bool);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionEventView)) {
                return false;
            }
            ActionEventView actionEventView = (ActionEventView) other;
            return Intrinsics.m123810e(this.id, actionEventView.id) && Intrinsics.m123810e(this.referrer, actionEventView.referrer) && Intrinsics.m123810e(this.url, actionEventView.url) && Intrinsics.m123810e(this.name, actionEventView.name) && Intrinsics.m123810e(this.inForeground, actionEventView.inForeground);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.referrer;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.inForeground;
            return iHashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActionEventView(id=" + this.id + ", referrer=" + this.referrer + ", url=" + this.url + ", name=" + this.name + ", inForeground=" + this.inForeground + ")";
        }

        public /* synthetic */ ActionEventView(String str, String str2, String str3, String str4, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : bool);
        }
    }

    /* compiled from: ActionEvent.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0086\b\u0018\u0000 D2\u00020\u0001:\u0001\u0017Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C¨\u0006E"}, m122960d2 = {"Lvh0/a$b;", "", "Lvh0/a$d;", "type", "", "id", "", "loadingTime", "Lvh0/a$c;", "target", "Lvh0/a$b0;", "frustration", "Lvh0/a$a0;", "error", "Lvh0/a$r;", AppMeasurement.CRASH_ORIGIN, "Lvh0/a$d0;", "longTask", "Lvh0/a$i0;", "resource", "<init>", "(Lvh0/a$d;Ljava/lang/String;Ljava/lang/Long;Lvh0/a$c;Lvh0/a$b0;Lvh0/a$a0;Lvh0/a$r;Lvh0/a$d0;Lvh0/a$i0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/a$d;", "getType", "()Lvh0/a$d;", "b", "Ljava/lang/String;", "getId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Long;", "getLoadingTime", "()Ljava/lang/Long;", "d", "Lvh0/a$c;", "getTarget", "()Lvh0/a$c;", "e", "Lvh0/a$b0;", "getFrustration", "()Lvh0/a$b0;", PhoneLaunchActivity.TAG, "Lvh0/a$a0;", "getError", "()Lvh0/a$a0;", "g", "Lvh0/a$r;", "getCrash", "()Lvh0/a$r;", "h", "Lvh0/a$d0;", "getLongTask", "()Lvh0/a$d0;", "i", "Lvh0/a$i0;", "getResource", "()Lvh0/a$i0;", "j", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.a$b, reason: from toString */
    public static final /* data */ class ActionEventAction {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final d type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Long loadingTime;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ActionEventActionTarget target;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Frustration frustration;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Error error;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Crash crash;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final LongTask longTask;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final Resource resource;

        /* compiled from: ActionEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/a$b$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/a$b;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.a$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ActionEventAction m243940a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                C19435m c19435mM53956k3;
                C19435m c19435mM53956k4;
                C19435m c19435mM53956k5;
                C19435m c19435mM53956k6;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    d.Companion companion = d.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    d dVarM243952a = companion.m243952a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("id");
                    Resource resourceM243982a = null;
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("loading_time");
                    Long lValueOf = abstractC19433kM53965D2 != null ? Long.valueOf(abstractC19433kM53965D2.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("target");
                    ActionEventActionTarget actionEventActionTargetM243944a = (abstractC19433kM53965D3 == null || (c19435mM53956k6 = abstractC19433kM53965D3.m53956k()) == null) ? null : ActionEventActionTarget.INSTANCE.m243944a(c19435mM53956k6);
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("frustration");
                    Frustration frustrationM243942a = (abstractC19433kM53965D4 == null || (c19435mM53956k5 = abstractC19433kM53965D4.m53956k()) == null) ? null : Frustration.INSTANCE.m243942a(c19435mM53956k5);
                    AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("error");
                    Error errorM243938a = (abstractC19433kM53965D5 == null || (c19435mM53956k4 = abstractC19433kM53965D5.m53956k()) == null) ? null : Error.INSTANCE.m243938a(c19435mM53956k4);
                    AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D(AppMeasurement.CRASH_ORIGIN);
                    Crash crashM244024a = (abstractC19433kM53965D6 == null || (c19435mM53956k3 = abstractC19433kM53965D6.m53956k()) == null) ? null : Crash.INSTANCE.m244024a(c19435mM53956k3);
                    AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D("long_task");
                    LongTask longTaskM243954a = (abstractC19433kM53965D7 == null || (c19435mM53956k2 = abstractC19433kM53965D7.m53956k()) == null) ? null : LongTask.INSTANCE.m243954a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D8 = jsonObject.m53965D("resource");
                    if (abstractC19433kM53965D8 != null && (c19435mM53956k = abstractC19433kM53965D8.m53956k()) != null) {
                        resourceM243982a = Resource.INSTANCE.m243982a(c19435mM53956k);
                    }
                    return new ActionEventAction(dVarM243952a, strMo53949o2, lValueOf, actionEventActionTargetM243944a, frustrationM243942a, errorM243938a, crashM244024a, longTaskM243954a, resourceM243982a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ActionEventAction", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ActionEventAction", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ActionEventAction", e16);
                }
            }

            public Companion() {
            }
        }

        public ActionEventAction(@NotNull d type, String str, Long l14, ActionEventActionTarget actionEventActionTarget, Frustration frustration, Error error, Crash crash, LongTask longTask, Resource resource) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.id = str;
            this.loadingTime = l14;
            this.target = actionEventActionTarget;
            this.frustration = frustration;
            this.error = error;
            this.crash = crash;
            this.longTask = longTask;
            this.resource = resource;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m243939a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("type", this.type.m243951i());
            String str = this.id;
            if (str != null) {
                c19435m.m53962A("id", str);
            }
            Long l14 = this.loadingTime;
            if (l14 != null) {
                c19435m.m53975y("loading_time", Long.valueOf(l14.longValue()));
            }
            ActionEventActionTarget actionEventActionTarget = this.target;
            if (actionEventActionTarget != null) {
                c19435m.m53972u("target", actionEventActionTarget.m243943a());
            }
            Frustration frustration = this.frustration;
            if (frustration != null) {
                c19435m.m53972u("frustration", frustration.m243941a());
            }
            Error error = this.error;
            if (error != null) {
                c19435m.m53972u("error", error.m243937a());
            }
            Crash crash = this.crash;
            if (crash != null) {
                c19435m.m53972u(AppMeasurement.CRASH_ORIGIN, crash.m244023a());
            }
            LongTask longTask = this.longTask;
            if (longTask != null) {
                c19435m.m53972u("long_task", longTask.m243953a());
            }
            Resource resource = this.resource;
            if (resource != null) {
                c19435m.m53972u("resource", resource.m243981a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionEventAction)) {
                return false;
            }
            ActionEventAction actionEventAction = (ActionEventAction) other;
            return this.type == actionEventAction.type && Intrinsics.m123810e(this.id, actionEventAction.id) && Intrinsics.m123810e(this.loadingTime, actionEventAction.loadingTime) && Intrinsics.m123810e(this.target, actionEventAction.target) && Intrinsics.m123810e(this.frustration, actionEventAction.frustration) && Intrinsics.m123810e(this.error, actionEventAction.error) && Intrinsics.m123810e(this.crash, actionEventAction.crash) && Intrinsics.m123810e(this.longTask, actionEventAction.longTask) && Intrinsics.m123810e(this.resource, actionEventAction.resource);
        }

        public int hashCode() {
            int iHashCode = this.type.hashCode() * 31;
            String str = this.id;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l14 = this.loadingTime;
            int iHashCode3 = (iHashCode2 + (l14 == null ? 0 : l14.hashCode())) * 31;
            ActionEventActionTarget actionEventActionTarget = this.target;
            int iHashCode4 = (iHashCode3 + (actionEventActionTarget == null ? 0 : actionEventActionTarget.hashCode())) * 31;
            Frustration frustration = this.frustration;
            int iHashCode5 = (iHashCode4 + (frustration == null ? 0 : frustration.hashCode())) * 31;
            Error error = this.error;
            int iHashCode6 = (iHashCode5 + (error == null ? 0 : error.hashCode())) * 31;
            Crash crash = this.crash;
            int iHashCode7 = (iHashCode6 + (crash == null ? 0 : crash.hashCode())) * 31;
            LongTask longTask = this.longTask;
            int iHashCode8 = (iHashCode7 + (longTask == null ? 0 : longTask.hashCode())) * 31;
            Resource resource = this.resource;
            return iHashCode8 + (resource != null ? resource.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActionEventAction(type=" + this.type + ", id=" + this.id + ", loadingTime=" + this.loadingTime + ", target=" + this.target + ", frustration=" + this.frustration + ", error=" + this.error + ", crash=" + this.crash + ", longTask=" + this.longTask + ", resource=" + this.resource + ")";
        }

        public /* synthetic */ ActionEventAction(d dVar, String str, Long l14, ActionEventActionTarget actionEventActionTarget, Frustration frustration, Error error, Crash crash, LongTask longTask, Resource resource, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : l14, (i14 & 8) != 0 ? null : actionEventActionTarget, (i14 & 16) != 0 ? null : frustration, (i14 & 32) != 0 ? null : error, (i14 & 64) != 0 ? null : crash, (i14 & 128) != 0 ? null : longTask, (i14 & 256) != 0 ? null : resource);
        }
    }

    public /* synthetic */ ActionEvent(long j14, Application application, String str, String str2, String str3, String str4, ActionEventSession actionEventSession, g gVar, ActionEventView actionEventView, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, Dd dd4, Context context, Container container, ActionEventAction actionEventAction, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, application, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? null : str4, actionEventSession, (i14 & 128) != 0 ? null : gVar, actionEventView, (i14 & 512) != 0 ? null : usr, (i14 & 1024) != 0 ? null : account, (i14 & 2048) != 0 ? null : connectivity, (i14 & 4096) != 0 ? null : display, (i14 & Segment.SIZE) != 0 ? null : synthetics, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : ciTest, (32768 & i14) != 0 ? null : os4, (65536 & i14) != 0 ? null : device, dd4, (262144 & i14) != 0 ? null : context, (i14 & 524288) != 0 ? null : container, actionEventAction);
    }
}
