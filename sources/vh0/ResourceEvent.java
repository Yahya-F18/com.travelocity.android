package vh0;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.JsonParseException;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import gg0.C29925c;
import io.ably.lib.http.HttpConstants;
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

/* compiled from: ResourceEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bi\b\u0086\b\u0018\u0000 \u008b\u00012\u00020\u0001:F0>BE.HJNRVY]aeimquy|\u0080\u0001\u0084\u0001\u0088\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001 \u0001B÷\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u008c\u0002\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010*\u001a\u00020)HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u00103R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bF\u00103R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010C\u001a\u0004\bG\u00103R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bI\u00103R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bE\u0010XR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\bB\u0010{R\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001d\u0010(\u001a\u0004\u0018\u00010'8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010*\u001a\u00020)8\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001d\u0010\u008a\u0001\u001a\u00020\u00068\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010C\u001a\u0005\b\u0089\u0001\u00103¨\u0006¡\u0001"}, m122960d2 = {"Lvh0/d;", "", "", "date", "Lvh0/d$c;", "application", "", "service", "version", "buildVersion", "buildId", "Lvh0/d$h0;", "session", "Lvh0/d$j0;", "source", "Lvh0/d$k0;", "view", "Lvh0/d$q0;", "usr", "Lvh0/d$a;", ClickstreamConstants.ACCOUNT_CATEGORY, "Lvh0/d$i;", "connectivity", "Lvh0/d$r;", LayoutGridElement.JSON_PROPERTY_DISPLAY, "Lvh0/d$p0;", "synthetics", "Lvh0/d$e;", "ciTest", "Lvh0/d$a0;", "os", "Lvh0/d$p;", "device", "Lvh0/d$m;", "dd", "Lvh0/d$l;", "context", "Lvh0/d$b;", "action", "Lvh0/d$j;", "container", "Lvh0/d$g0;", "resource", "<init>", "(JLvh0/d$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvh0/d$h0;Lvh0/d$j0;Lvh0/d$k0;Lvh0/d$q0;Lvh0/d$a;Lvh0/d$i;Lvh0/d$r;Lvh0/d$p0;Lvh0/d$e;Lvh0/d$a0;Lvh0/d$p;Lvh0/d$m;Lvh0/d$l;Lvh0/d$b;Lvh0/d$j;Lvh0/d$g0;)V", "Lcom/google/gson/k;", "e", "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLvh0/d$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvh0/d$h0;Lvh0/d$j0;Lvh0/d$k0;Lvh0/d$q0;Lvh0/d$a;Lvh0/d$i;Lvh0/d$r;Lvh0/d$p0;Lvh0/d$e;Lvh0/d$a0;Lvh0/d$p;Lvh0/d$m;Lvh0/d$l;Lvh0/d$b;Lvh0/d$j;Lvh0/d$g0;)Lvh0/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDate", "()J", "b", "Lvh0/d$c;", "getApplication", "()Lvh0/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getService", "d", "getVersion", "getBuildVersion", PhoneLaunchActivity.TAG, "getBuildId", "g", "Lvh0/d$h0;", "getSession", "()Lvh0/d$h0;", "h", "Lvh0/d$j0;", "getSource", "()Lvh0/d$j0;", "i", "Lvh0/d$k0;", "getView", "()Lvh0/d$k0;", "j", "Lvh0/d$q0;", "()Lvh0/d$q0;", "k", "Lvh0/d$a;", "getAccount", "()Lvh0/d$a;", "l", "Lvh0/d$i;", "getConnectivity", "()Lvh0/d$i;", "m", "Lvh0/d$r;", "getDisplay", "()Lvh0/d$r;", "n", "Lvh0/d$p0;", "getSynthetics", "()Lvh0/d$p0;", "o", "Lvh0/d$e;", "getCiTest", "()Lvh0/d$e;", "p", "Lvh0/d$a0;", "getOs", "()Lvh0/d$a0;", "q", "Lvh0/d$p;", "getDevice", "()Lvh0/d$p;", "r", "Lvh0/d$m;", "getDd", "()Lvh0/d$m;", "s", "Lvh0/d$l;", "()Lvh0/d$l;", "t", "Lvh0/d$b;", "getAction", "()Lvh0/d$b;", "u", "Lvh0/d$j;", "getContainer", "()Lvh0/d$j;", Defaults.ABLY_VERSION_PARAM, "Lvh0/d$g0;", "getResource", "()Lvh0/d$g0;", "w", "getType", "type", "x", "y", "z", "a0", "b0", "c0", "d0", "e0", "f0", "g0", "h0", "i0", "j0", "k0", "l0", "m0", "n0", "o0", "p0", "q0", "r0", "s0", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: vh0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ResourceEvent {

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
    public final ResourceEventSession session;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final j0 source;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ResourceEventView view;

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
    public final Action action;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final Container container;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final Resource resource;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final String type;

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0018\u0010\rR%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lvh0/d$a;", "", "", "id", "name", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "b", "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "getAdditionalProperties", "()Ljava/util/Map;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.d$a, reason: from toString */
    public static final /* data */ class Account {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: e */
        @NotNull
        public static final String[] f318048e = {"id", "name"};

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/d$a$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$a;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Account m244286a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("name");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, AbstractC19433k> entry : jsonObject.m53964C()) {
                        if (!ArraysKt___ArraysKt.m123221O(m244287b(), entry.getKey())) {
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
            public final String[] m244287b() {
                return Account.f318048e;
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
        public final AbstractC19433k m244285b() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            String str = this.name;
            if (str != null) {
                c19435m.m53962A("name", str);
            }
            for (Map.Entry<String, Object> entry : this.additionalProperties.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!ArraysKt___ArraysKt.m123221O(f318048e, key)) {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\bB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/d$b;", "", "", "", "id", "<init>", "(Ljava/util/List;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getId", "()Ljava/util/List;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.d$b, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> id;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$b$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$b;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Action m244291a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    C19430h jsonArray = jsonObject.m53965D("id").m53955j();
                    ArrayList arrayList = new ArrayList(jsonArray.size());
                    Intrinsics.checkNotNullExpressionValue(jsonArray, "jsonArray");
                    Iterator<AbstractC19433k> it = jsonArray.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().mo53949o());
                    }
                    return new Action(arrayList);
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

        public Action(@NotNull List<String> id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244290a() {
            C19435m c19435m = new C19435m();
            C19430h c19430h = new C19430h(this.id.size());
            Iterator<T> it = this.id.iterator();
            while (it.hasNext()) {
                c19430h.m53952w((String) it.next());
            }
            c19435m.m53972u("id", c19430h);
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/d$b0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/Number;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/Number;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$b0 */
    public enum b0 {
        PLAN_1(1),
        PLAN_2(2);


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Number jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$b0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$b0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$b0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final b0 m244295a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (b0 b0Var : b0.values()) {
                    if (Intrinsics.m123810e(b0Var.jsonValue.toString(), jsonString)) {
                        return b0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        b0(Number number) {
            this.jsonValue = number;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244294i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/d$c;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$c, reason: from toString */
    public static final /* data */ class Application {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$c$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Application m244297a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244296a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lvh0/d$c0;", "", "", "domain", "name", "Lvh0/d$d0;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lvh0/d$d0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDomain", "b", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/d$d0;", "getType", "()Lvh0/d$d0;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$c0, reason: from toString */
    public static final /* data */ class Provider {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String domain;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final d0 type;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$c0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$c0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$c0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Provider m244299a(@NotNull C19435m jsonObject) throws JsonParseException {
                String strMo53949o;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("domain");
                    d0 d0VarM244305a = null;
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("name");
                    String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("type");
                    if (abstractC19433kM53965D3 != null && (strMo53949o = abstractC19433kM53965D3.mo53949o()) != null) {
                        d0VarM244305a = d0.INSTANCE.m244305a(strMo53949o);
                    }
                    return new Provider(strMo53949o2, strMo53949o3, d0VarM244305a);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Provider", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Provider", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Provider", e16);
                }
            }

            public Companion() {
            }
        }

        public Provider() {
            this(null, null, null, 7, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244298a() {
            C19435m c19435m = new C19435m();
            String str = this.domain;
            if (str != null) {
                c19435m.m53962A("domain", str);
            }
            String str2 = this.name;
            if (str2 != null) {
                c19435m.m53962A("name", str2);
            }
            d0 d0Var = this.type;
            if (d0Var != null) {
                c19435m.m53972u("type", d0Var.m244304i());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) other;
            return Intrinsics.m123810e(this.domain, provider.domain) && Intrinsics.m123810e(this.name, provider.name) && this.type == provider.type;
        }

        public int hashCode() {
            String str = this.domain;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            d0 d0Var = this.type;
            return iHashCode2 + (d0Var != null ? d0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Provider(domain=" + this.domain + ", name=" + this.name + ", type=" + this.type + ")";
        }

        public Provider(String str, String str2, d0 d0Var) {
            this.domain = str;
            this.name = str2;
            this.type = d0Var;
        }

        public /* synthetic */ Provider(String str, String str2, d0 d0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : d0Var);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\bB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lvh0/d$d;", "", "", "technology", "carrierName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTechnology", "b", "getCarrierName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$d, reason: from toString */
    public static final /* data */ class Cellular {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String technology;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String carrierName;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$d$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Cellular m244301a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244300a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$d0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$d0 */
    public enum d0 {
        AD("ad"),
        ADVERTISING("advertising"),
        ANALYTICS("analytics"),
        CDN("cdn"),
        CONTENT("content"),
        CUSTOMER_SUCCESS("customer-success"),
        FIRST_PARTY("first party"),
        HOSTING("hosting"),
        MARKETING("marketing"),
        OTHER("other"),
        SOCIAL("social"),
        TAG_MANAGER("tag-manager"),
        UTILITY("utility"),
        VIDEO("video");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$d0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$d0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$d0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$d0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final d0 m244305a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244304i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/d$e;", "", "", "testExecutionId", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTestExecutionId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$e, reason: from toString */
    public static final /* data */ class CiTest {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String testExecutionId;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$e$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$e;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$e$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final CiTest m244307a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244306a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$e0;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$e0, reason: from toString */
    public static final /* data */ class Redirect {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$e0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$e0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$e0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Redirect m244309a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Redirect(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Redirect", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Redirect", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Redirect", e16);
                }
            }

            public Companion() {
            }
        }

        public Redirect(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244308a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Redirect)) {
                return false;
            }
            Redirect redirect = (Redirect) other;
            return this.duration == redirect.duration && this.start == redirect.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "Redirect(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$f;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$f, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final ResourceEvent m244310a(@NotNull C19435m jsonObject) throws JsonParseException {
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
            String strMo53949o;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            try {
                long jMo53947m = jsonObject.m53965D("date").mo53947m();
                C19435m it = jsonObject.m53965D("application").m53956k();
                Application.Companion companion = Application.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Application applicationM244297a = companion.m244297a(it);
                AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("service");
                String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("version");
                String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("build_version");
                String strMo53949o4 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("build_id");
                String strMo53949o5 = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null;
                C19435m it4 = jsonObject.m53965D("session").m53956k();
                ResourceEventSession.Companion companion2 = ResourceEventSession.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it4, "it");
                ResourceEventSession resourceEventSessionM244322a = companion2.m244322a(it4);
                AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("source");
                j0 j0VarM244334a = (abstractC19433kM53965D5 == null || (strMo53949o = abstractC19433kM53965D5.mo53949o()) == null) ? null : j0.INSTANCE.m244334a(strMo53949o);
                C19435m it5 = jsonObject.m53965D("view").m53956k();
                ResourceEventView.Companion companion3 = ResourceEventView.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it5, "it");
                ResourceEventView resourceEventViewM244338a = companion3.m244338a(it5);
                AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("usr");
                Usr usrM244378a = (abstractC19433kM53965D6 == null || (c19435mM53956k11 = abstractC19433kM53965D6.m53956k()) == null) ? null : Usr.INSTANCE.m244378a(c19435mM53956k11);
                AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D(ClickstreamConstants.ACCOUNT_CATEGORY);
                Account accountM244286a = (abstractC19433kM53965D7 == null || (c19435mM53956k10 = abstractC19433kM53965D7.m53956k()) == null) ? null : Account.INSTANCE.m244286a(c19435mM53956k10);
                AbstractC19433k abstractC19433kM53965D8 = jsonObject.m53965D("connectivity");
                Connectivity connectivityM244324a = (abstractC19433kM53965D8 == null || (c19435mM53956k9 = abstractC19433kM53965D8.m53956k()) == null) ? null : Connectivity.INSTANCE.m244324a(c19435mM53956k9);
                AbstractC19433k abstractC19433kM53965D9 = jsonObject.m53965D(LayoutGridElement.JSON_PROPERTY_DISPLAY);
                Display displayM244381a = (abstractC19433kM53965D9 == null || (c19435mM53956k8 = abstractC19433kM53965D9.m53956k()) == null) ? null : Display.INSTANCE.m244381a(c19435mM53956k8);
                AbstractC19433k abstractC19433kM53965D10 = jsonObject.m53965D("synthetics");
                Synthetics syntheticsM244368a = (abstractC19433kM53965D10 == null || (c19435mM53956k7 = abstractC19433kM53965D10.m53956k()) == null) ? null : Synthetics.INSTANCE.m244368a(c19435mM53956k7);
                AbstractC19433k abstractC19433kM53965D11 = jsonObject.m53965D("ci_test");
                CiTest ciTestM244307a = (abstractC19433kM53965D11 == null || (c19435mM53956k6 = abstractC19433kM53965D11.m53956k()) == null) ? null : CiTest.INSTANCE.m244307a(c19435mM53956k6);
                AbstractC19433k abstractC19433kM53965D12 = jsonObject.m53965D("os");
                Os osM244289a = (abstractC19433kM53965D12 == null || (c19435mM53956k5 = abstractC19433kM53965D12.m53956k()) == null) ? null : Os.INSTANCE.m244289a(c19435mM53956k5);
                AbstractC19433k abstractC19433kM53965D13 = jsonObject.m53965D("device");
                Device deviceM244366a = (abstractC19433kM53965D13 == null || (c19435mM53956k4 = abstractC19433kM53965D13.m53956k()) == null) ? null : Device.INSTANCE.m244366a(c19435mM53956k4);
                C19435m it6 = jsonObject.m53965D("_dd").m53956k();
                Dd.Companion companion4 = Dd.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it6, "it");
                Dd ddM244348a = companion4.m244348a(it6);
                AbstractC19433k abstractC19433kM53965D14 = jsonObject.m53965D("context");
                Context contextM244342a = (abstractC19433kM53965D14 == null || (c19435mM53956k3 = abstractC19433kM53965D14.m53956k()) == null) ? null : Context.INSTANCE.m244342a(c19435mM53956k3);
                AbstractC19433k abstractC19433kM53965D15 = jsonObject.m53965D("action");
                Action actionM244291a = (abstractC19433kM53965D15 == null || (c19435mM53956k2 = abstractC19433kM53965D15.m53956k()) == null) ? null : Action.INSTANCE.m244291a(c19435mM53956k2);
                AbstractC19433k abstractC19433kM53965D16 = jsonObject.m53965D("container");
                Container containerM244330a = (abstractC19433kM53965D16 == null || (c19435mM53956k = abstractC19433kM53965D16.m53956k()) == null) ? null : Container.INSTANCE.m244330a(c19435mM53956k);
                String strMo53949o6 = jsonObject.m53965D("type").mo53949o();
                C19435m it7 = jsonObject.m53965D("resource").m53956k();
                Resource.Companion companion5 = Resource.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(it7, "it");
                Resource resourceM244318a = companion5.m244318a(it7);
                if (Intrinsics.m123810e(strMo53949o6, "resource")) {
                    return new ResourceEvent(jMo53947m, applicationM244297a, strMo53949o2, strMo53949o3, strMo53949o4, strMo53949o5, resourceEventSessionM244322a, j0VarM244334a, resourceEventViewM244338a, usrM244378a, accountM244286a, connectivityM244324a, displayM244381a, syntheticsM244368a, ciTestM244307a, osM244289a, deviceM244366a, ddM244348a, contextM244342a, actionM244291a, containerM244330a, resourceM244318a);
                }
                throw new IllegalStateException("Check failed.");
            } catch (IllegalStateException e14) {
                throw new JsonParseException("Unable to parse json into type ResourceEvent", e14);
            } catch (NullPointerException e15) {
                throw new JsonParseException("Unable to parse json into type ResourceEvent", e15);
            } catch (NumberFormatException e16) {
                throw new JsonParseException("Unable to parse json into type ResourceEvent", e16);
            }
        }

        public Companion() {
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/d$f0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$f0 */
    public enum f0 {
        BLOCKING("blocking"),
        NON_BLOCKING("non-blocking");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$f0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$f0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$f0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final f0 m244314a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244313i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$h;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$h, reason: from toString */
    public static final /* data */ class Connect {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$h$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$h;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$h$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Connect m244320a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Connect(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Connect", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Connect", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Connect", e16);
                }
            }

            public Companion() {
            }
        }

        public Connect(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244319a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connect)) {
                return false;
            }
            Connect connect = (Connect) other;
            return this.duration == connect.duration && this.start == connect.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "Connect(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lvh0/d$h0;", "", "", "id", "Lvh0/d$i0;", "type", "", "hasReplay", "<init>", "(Ljava/lang/String;Lvh0/d$i0;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "Lvh0/d$i0;", "getType", "()Lvh0/d$i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getHasReplay", "()Ljava/lang/Boolean;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$h0, reason: from toString */
    public static final /* data */ class ResourceEventSession {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final i0 type;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean hasReplay;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$h0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$h0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$h0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ResourceEventSession m244322a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    i0.Companion companion = i0.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    i0 i0VarM244328a = companion.m244328a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("has_replay");
                    Boolean boolValueOf = abstractC19433kM53965D != null ? Boolean.valueOf(abstractC19433kM53965D.mo53945b()) : null;
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    return new ResourceEventSession(id4, i0VarM244328a, boolValueOf);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ResourceEventSession", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ResourceEventSession", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ResourceEventSession", e16);
                }
            }

            public Companion() {
            }
        }

        public ResourceEventSession(@NotNull String id4, @NotNull i0 type, Boolean bool) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            this.id = id4;
            this.type = type;
            this.hasReplay = bool;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244321a() {
            C19435m c19435m = new C19435m();
            c19435m.m53962A("id", this.id);
            c19435m.m53972u("type", this.type.m244327i());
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
            if (!(other instanceof ResourceEventSession)) {
                return false;
            }
            ResourceEventSession resourceEventSession = (ResourceEventSession) other;
            return Intrinsics.m123810e(this.id, resourceEventSession.id) && this.type == resourceEventSession.type && Intrinsics.m123810e(this.hasReplay, resourceEventSession.hasReplay);
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
            Boolean bool = this.hasReplay;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "ResourceEventSession(id=" + this.id + ", type=" + this.type + ", hasReplay=" + this.hasReplay + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/d$i0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$i0 */
    public enum i0 {
        USER(RewardsTrackingProviderFactoryKt.USER),
        SYNTHETICS("synthetics"),
        CI_TEST("ci_test");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$i0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$i0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$i0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$i0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final i0 m244328a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (i0 i0Var : i0.values()) {
                    if (Intrinsics.m123810e(i0Var.jsonValue, jsonString)) {
                        return i0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        i0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244327i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/d$j;", "", "Lvh0/d$k;", "view", "Lvh0/d$j0;", "source", "<init>", "(Lvh0/d$k;Lvh0/d$j0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$k;", "getView", "()Lvh0/d$k;", "b", "Lvh0/d$j0;", "getSource", "()Lvh0/d$j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$j, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ContainerView view;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final j0 source;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$j$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$j;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$j$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Container m244330a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    C19435m it = jsonObject.m53965D("view").m53956k();
                    ContainerView.Companion companion = ContainerView.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    ContainerView containerViewM244336a = companion.m244336a(it);
                    j0.Companion companion2 = j0.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("source").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"source\").asString");
                    return new Container(containerViewM244336a, companion2.m244334a(strMo53949o));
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

        public Container(@NotNull ContainerView view, @NotNull j0 source) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(source, "source");
            this.view = view;
            this.source = source;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244329a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("view", this.view.m244335a());
            c19435m.m53972u("source", this.source.m244333i());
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lvh0/d$j0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$j0 */
    public enum j0 {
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$j0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$j0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$j0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$j0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final j0 m244334a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244333i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0015"}, m122960d2 = {"Lvh0/d$k;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$k, reason: from toString */
    public static final /* data */ class ContainerView {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$k$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$k;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$k$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ContainerView m244336a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244335a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\nB\u001f\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvh0/d$l;", "", "", "", "additionalProperties", "<init>", "(Ljava/util/Map;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Lvh0/d$l;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.d$l, reason: from toString */
    public static final /* data */ class Context {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, Object> additionalProperties;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$l$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$l;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$l$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Context m244342a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final Context m244339a(@NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new Context(additionalProperties);
        }

        @NotNull
        /* renamed from: b */
        public final Map<String, Object> m244340b() {
            return this.additionalProperties;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC19433k m244341c() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m122960d2 = {"Lvh0/d$l0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "o", "p", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$l0 */
    public enum l0 {
        DOCUMENT(GraphQLAction.JSON_PROPERTY_DOCUMENT),
        XHR("xhr"),
        BEACON("beacon"),
        FETCH("fetch"),
        CSS("css"),
        JS("js"),
        IMAGE(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG),
        FONT("font"),
        MEDIA("media"),
        OTHER("other"),
        NATIVE("native");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$l0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$l0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$l0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final l0 m244346a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (l0 l0Var : l0.values()) {
                    if (Intrinsics.m123810e(l0Var.jsonValue, jsonString)) {
                        return l0Var;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        l0(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244345i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u0000 72\u00020\u0001:\u0001\u0011B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00106\u001a\u0002018\u0006X\u0086D¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00068"}, m122960d2 = {"Lvh0/d$m;", "", "Lvh0/d$n;", "session", "Lvh0/d$g;", "configuration", "", "browserSdkVersion", "spanId", ReqResponseLog.KEY_TRACE_ID, "", "rulePsr", "", "discarded", "<init>", "(Lvh0/d$n;Lvh0/d$g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$n;", "getSession", "()Lvh0/d$n;", "b", "Lvh0/d$g;", "getConfiguration", "()Lvh0/d$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getBrowserSdkVersion", "d", "getSpanId", "e", "getTraceId", PhoneLaunchActivity.TAG, "Ljava/lang/Number;", "getRulePsr", "()Ljava/lang/Number;", "g", "Ljava/lang/Boolean;", "getDiscarded", "()Ljava/lang/Boolean;", "", "h", "J", "getFormatVersion", "()J", "formatVersion", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$m, reason: from toString */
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
        public final String spanId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String traceId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Number rulePsr;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Boolean discarded;

        /* renamed from: h, reason: from kotlin metadata */
        public final long formatVersion;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$m$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$m;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$m$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Dd m244348a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    long jMo53947m = jsonObject.m53965D("format_version").mo53947m();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("session");
                    DdSession ddSessionM244354a = (abstractC19433kM53965D == null || (c19435mM53956k2 = abstractC19433kM53965D.m53956k()) == null) ? null : DdSession.INSTANCE.m244354a(c19435mM53956k2);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("configuration");
                    Configuration configurationM244316a = (abstractC19433kM53965D2 == null || (c19435mM53956k = abstractC19433kM53965D2.m53956k()) == null) ? null : Configuration.INSTANCE.m244316a(c19435mM53956k);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("browser_sdk_version");
                    String strMo53949o = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("span_id");
                    String strMo53949o2 = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("trace_id");
                    String strMo53949o3 = abstractC19433kM53965D5 != null ? abstractC19433kM53965D5.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("rule_psr");
                    Number numberMo53948n = abstractC19433kM53965D6 != null ? abstractC19433kM53965D6.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D("discarded");
                    Boolean boolValueOf = abstractC19433kM53965D7 != null ? Boolean.valueOf(abstractC19433kM53965D7.mo53945b()) : null;
                    if (jMo53947m == 2) {
                        return new Dd(ddSessionM244354a, configurationM244316a, strMo53949o, strMo53949o2, strMo53949o3, numberMo53948n, boolValueOf);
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
            this(null, null, null, null, null, null, null, 127, null);
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244347a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y("format_version", Long.valueOf(this.formatVersion));
            DdSession ddSession = this.session;
            if (ddSession != null) {
                c19435m.m53972u("session", ddSession.m244353a());
            }
            Configuration configuration = this.configuration;
            if (configuration != null) {
                c19435m.m53972u("configuration", configuration.m244315a());
            }
            String str = this.browserSdkVersion;
            if (str != null) {
                c19435m.m53962A("browser_sdk_version", str);
            }
            String str2 = this.spanId;
            if (str2 != null) {
                c19435m.m53962A("span_id", str2);
            }
            String str3 = this.traceId;
            if (str3 != null) {
                c19435m.m53962A("trace_id", str3);
            }
            Number number = this.rulePsr;
            if (number != null) {
                c19435m.m53975y("rule_psr", number);
            }
            Boolean bool = this.discarded;
            if (bool != null) {
                c19435m.m53973v("discarded", bool);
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
            return Intrinsics.m123810e(this.session, dd4.session) && Intrinsics.m123810e(this.configuration, dd4.configuration) && Intrinsics.m123810e(this.browserSdkVersion, dd4.browserSdkVersion) && Intrinsics.m123810e(this.spanId, dd4.spanId) && Intrinsics.m123810e(this.traceId, dd4.traceId) && Intrinsics.m123810e(this.rulePsr, dd4.rulePsr) && Intrinsics.m123810e(this.discarded, dd4.discarded);
        }

        public int hashCode() {
            DdSession ddSession = this.session;
            int iHashCode = (ddSession == null ? 0 : ddSession.hashCode()) * 31;
            Configuration configuration = this.configuration;
            int iHashCode2 = (iHashCode + (configuration == null ? 0 : configuration.hashCode())) * 31;
            String str = this.browserSdkVersion;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.spanId;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.traceId;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Number number = this.rulePsr;
            int iHashCode6 = (iHashCode5 + (number == null ? 0 : number.hashCode())) * 31;
            Boolean bool = this.discarded;
            return iHashCode6 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Dd(session=" + this.session + ", configuration=" + this.configuration + ", browserSdkVersion=" + this.browserSdkVersion + ", spanId=" + this.spanId + ", traceId=" + this.traceId + ", rulePsr=" + this.rulePsr + ", discarded=" + this.discarded + ")";
        }

        public Dd(DdSession ddSession, Configuration configuration, String str, String str2, String str3, Number number, Boolean bool) {
            this.session = ddSession;
            this.configuration = configuration;
            this.browserSdkVersion = str;
            this.spanId = str2;
            this.traceId = str3;
            this.rulePsr = number;
            this.discarded = bool;
            this.formatVersion = 2L;
        }

        public /* synthetic */ Dd(DdSession ddSession, Configuration configuration, String str, String str2, String str3, Number number, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : ddSession, (i14 & 2) != 0 ? null : configuration, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? null : number, (i14 & 64) != 0 ? null : bool);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/d$m0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$m0 */
    public enum m0 {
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$m0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$m0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$m0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final m0 m244352a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244351i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/d$n;", "", "Lvh0/d$b0;", "plan", "Lvh0/d$m0;", "sessionPrecondition", "<init>", "(Lvh0/d$b0;Lvh0/d$m0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$b0;", "getPlan", "()Lvh0/d$b0;", "b", "Lvh0/d$m0;", "getSessionPrecondition", "()Lvh0/d$m0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$n, reason: from toString */
    public static final /* data */ class DdSession {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final b0 plan;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final m0 sessionPrecondition;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$n$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$n;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$n$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final DdSession m244354a(@NotNull C19435m jsonObject) throws JsonParseException {
                String strMo53949o;
                String strMo53949o2;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("plan");
                    m0 m0VarM244352a = null;
                    b0 b0VarM244295a = (abstractC19433kM53965D == null || (strMo53949o2 = abstractC19433kM53965D.mo53949o()) == null) ? null : b0.INSTANCE.m244295a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("session_precondition");
                    if (abstractC19433kM53965D2 != null && (strMo53949o = abstractC19433kM53965D2.mo53949o()) != null) {
                        m0VarM244352a = m0.INSTANCE.m244352a(strMo53949o);
                    }
                    return new DdSession(b0VarM244295a, m0VarM244352a);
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
        public final AbstractC19433k m244353a() {
            C19435m c19435m = new C19435m();
            b0 b0Var = this.plan;
            if (b0Var != null) {
                c19435m.m53972u("plan", b0Var.m244294i());
            }
            m0 m0Var = this.sessionPrecondition;
            if (m0Var != null) {
                c19435m.m53972u("session_precondition", m0Var.m244351i());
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
            b0 b0Var = this.plan;
            int iHashCode = (b0Var == null ? 0 : b0Var.hashCode()) * 31;
            m0 m0Var = this.sessionPrecondition;
            return iHashCode + (m0Var != null ? m0Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DdSession(plan=" + this.plan + ", sessionPrecondition=" + this.sessionPrecondition + ")";
        }

        public DdSession(b0 b0Var, m0 m0Var) {
            this.plan = b0Var;
            this.sessionPrecondition = m0Var;
        }

        public /* synthetic */ DdSession(b0 b0Var, m0 m0Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : b0Var, (i14 & 2) != 0 ? null : m0Var);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$n0;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$n0, reason: from toString */
    public static final /* data */ class Ssl {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$n0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$n0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$n0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Ssl m244356a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Ssl(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Ssl", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Ssl", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Ssl", e16);
                }
            }

            public Companion() {
            }
        }

        public Ssl(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244355a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ssl)) {
                return false;
            }
            Ssl ssl = (Ssl) other;
            return this.duration == ssl.duration && this.start == ssl.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "Ssl(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/d$o;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$o */
    public enum o {
        CACHE("cache"),
        NAVIGATIONAL_PREFETCH("navigational-prefetch"),
        OTHER("other");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$o$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$o;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$o$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final o m244360a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (o oVar : o.values()) {
                    if (Intrinsics.m123810e(oVar.jsonValue, jsonString)) {
                        return oVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        o(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244359i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/d$o0;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$o0 */
    public enum o0 {
        CONNECTED("connected"),
        NOT_CONNECTED("not_connected"),
        MAYBE("maybe");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$o0$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$o0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$o0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final o0 m244364a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244363i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u000f¨\u0006$"}, m122960d2 = {"Lvh0/d$p;", "", "Lvh0/d$q;", "type", "", "name", "model", "brand", "architecture", "<init>", "(Lvh0/d$q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$q;", "getType", "()Lvh0/d$q;", "b", "Ljava/lang/String;", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getModel", "d", "getBrand", "e", "getArchitecture", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$p, reason: from toString */
    public static final /* data */ class Device {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final q type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String model;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String brand;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String architecture;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$p$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$p;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$p$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Device m244366a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    q.Companion companion = q.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"type\").asString");
                    q qVarM244372a = companion.m244372a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("model");
                    String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("brand");
                    String strMo53949o4 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D("architecture");
                    return new Device(qVarM244372a, strMo53949o2, strMo53949o3, strMo53949o4, abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53949o() : null);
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

        public Device(@NotNull q type, String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.name = str;
            this.model = str2;
            this.brand = str3;
            this.architecture = str4;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244365a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("type", this.type.m244371i());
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lvh0/d$q;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$q */
    public enum q {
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$q$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$q;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$q$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final q m244372a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (q qVar : q.values()) {
                    if (Intrinsics.m123810e(qVar.jsonValue, jsonString)) {
                        return qVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        q(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244371i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\u0019BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJX\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0011R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\u001f\u0010\"¨\u0006$"}, m122960d2 = {"Lvh0/d$q0;", "", "", "id", "name", "email", "anonymousId", "", "additionalProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/gson/k;", "e", "()Lcom/google/gson/k;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvh0/d$q0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getId", "getName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEmail", "d", "getAnonymousId", "Ljava/util/Map;", "()Ljava/util/Map;", PhoneLaunchActivity.TAG, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.d$q0, reason: from toString */
    public static final /* data */ class Usr {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: g */
        @NotNull
        public static final String[] f318239g = {"id", "name", "email", "anonymous_id"};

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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lvh0/d$q0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$q0;", "", "", "RESERVED_PROPERTIES", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$q0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Usr m244378a(@NotNull C19435m jsonObject) throws JsonParseException {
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
                        if (!ArraysKt___ArraysKt.m123221O(m244379b(), entry.getKey())) {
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
            public final String[] m244379b() {
                return Usr.f318239g;
            }

            public Companion() {
            }
        }

        public Usr() {
            this(null, null, null, null, null, 31, null);
        }

        /* renamed from: c */
        public static /* synthetic */ Usr m244374c(Usr usr, String str, String str2, String str3, String str4, Map map, int i14, Object obj) {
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
            return usr.m244375b(str, str2, str5, str4, map2);
        }

        @NotNull
        /* renamed from: b */
        public final Usr m244375b(String id4, String name, String email, String anonymousId, @NotNull Map<String, Object> additionalProperties) {
            Intrinsics.checkNotNullParameter(additionalProperties, "additionalProperties");
            return new Usr(id4, name, email, anonymousId, additionalProperties);
        }

        @NotNull
        /* renamed from: d */
        public final Map<String, Object> m244376d() {
            return this.additionalProperties;
        }

        @NotNull
        /* renamed from: e */
        public final AbstractC19433k m244377e() {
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
                if (!ArraysKt___ArraysKt.m123221O(f318239g, key)) {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0007B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lvh0/d$r;", "", "Lvh0/d$r0;", "viewport", "<init>", "(Lvh0/d$r0;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$r0;", "getViewport", "()Lvh0/d$r0;", "b", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$r, reason: from toString */
    public static final /* data */ class Display {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Viewport viewport;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$r$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$r;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$r$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Display m244381a(@NotNull C19435m jsonObject) throws JsonParseException {
                C19435m c19435mM53956k;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("viewport");
                    return new Display((abstractC19433kM53965D == null || (c19435mM53956k = abstractC19433kM53965D.m53956k()) == null) ? null : Viewport.INSTANCE.m244383a(c19435mM53956k));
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
        public final AbstractC19433k m244380a() {
            C19435m c19435m = new C19435m();
            Viewport viewport = this.viewport;
            if (viewport != null) {
                c19435m.m53972u("viewport", viewport.m244382a());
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$r0;", "", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getWidth", "()Ljava/lang/Number;", "b", "getHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$r0, reason: from toString */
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$r0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$r0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$r0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$r0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Viewport m244383a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244382a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$s;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$s, reason: from toString */
    public static final /* data */ class Dns {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$s$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$s;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$s$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Dns m244385a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Dns(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Dns", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Dns", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Dns", e16);
                }
            }

            public Companion() {
            }
        }

        public Dns(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244384a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dns)) {
                return false;
            }
            Dns dns = (Dns) other;
            return this.duration == dns.duration && this.start == dns.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "Dns(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$s0;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$s0, reason: from toString */
    public static final /* data */ class Worker {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$s0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$s0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$s0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Worker m244387a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Worker(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Worker", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Worker", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Worker", e16);
                }
            }

            public Companion() {
            }
        }

        public Worker(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244386a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Worker)) {
                return false;
            }
            Worker worker = (Worker) other;
            return this.duration == worker.duration && this.start == worker.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "Worker(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$t;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$t, reason: from toString */
    public static final /* data */ class Download {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$t$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$t;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$t$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Download m244389a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new Download(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Download", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Download", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Download", e16);
                }
            }

            public Companion() {
            }
        }

        public Download(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244388a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Download)) {
                return false;
            }
            Download download = (Download) other;
            return this.duration == download.duration && this.start == download.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "Download(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007¨\u0006\u0010"}, m122960d2 = {"Lvh0/d$u;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$u */
    public enum u {
        SLOW_2G("slow-2g"),
        f318261g("2g"),
        f318262h("3g"),
        f318263i("4g");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$u$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$u;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$u$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final u m244393a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (u uVar : u.values()) {
                    if (Intrinsics.m123810e(uVar.jsonValue, jsonString)) {
                        return uVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        u(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244392i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$v;", "", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "start", "<init>", "(JJ)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getDuration", "()J", "b", "getStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$v, reason: from toString */
    public static final /* data */ class FirstByte {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long duration;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long start;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$v$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$v;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$v$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final FirstByte m244395a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    return new FirstByte(jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY).mo53947m(), jsonObject.m53965D("start").mo53947m());
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type FirstByte", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type FirstByte", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type FirstByte", e16);
                }
            }

            public Companion() {
            }
        }

        public FirstByte(long j14, long j15) {
            this.duration = j14;
            this.start = j15;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244394a() {
            C19435m c19435m = new C19435m();
            c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(this.duration));
            c19435m.m53975y("start", Long.valueOf(this.start));
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirstByte)) {
                return false;
            }
            FirstByte firstByte = (FirstByte) other;
            return this.duration == firstByte.duration && this.start == firstByte.start;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Long.hashCode(this.start);
        }

        @NotNull
        public String toString() {
            return "FirstByte(duration=" + this.duration + ", start=" + this.start + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001\u000bB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lvh0/d$w;", "", "Lvh0/d$z;", "operationType", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "payload", GraphQLAction.JSON_PROPERTY_VARIABLES, "<init>", "(Lvh0/d$z;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$z;", "getOperationType", "()Lvh0/d$z;", "b", "Ljava/lang/String;", "getOperationName", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPayload", "setPayload", "(Ljava/lang/String;)V", "d", "getVariables", "setVariables", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$w, reason: from toString */
    public static final /* data */ class Graphql {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final z operationType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String operationName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public String payload;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public String variables;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$w$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$w;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$w$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Graphql m244397a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    z.Companion companion = z.INSTANCE;
                    String strMo53949o = jsonObject.m53965D("operationType").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o, "jsonObject.get(\"operationType\").asString");
                    z zVarM244409a = companion.m244409a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D(GraphQLAction.JSON_PROPERTY_OPERATION_NAME);
                    String strMo53949o2 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("payload");
                    String strMo53949o3 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D(GraphQLAction.JSON_PROPERTY_VARIABLES);
                    return new Graphql(zVarM244409a, strMo53949o2, strMo53949o3, abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type Graphql", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type Graphql", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type Graphql", e16);
                }
            }

            public Companion() {
            }
        }

        public Graphql(@NotNull z operationType, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(operationType, "operationType");
            this.operationType = operationType;
            this.operationName = str;
            this.payload = str2;
            this.variables = str3;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244396a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("operationType", this.operationType.m244408i());
            String str = this.operationName;
            if (str != null) {
                c19435m.m53962A(GraphQLAction.JSON_PROPERTY_OPERATION_NAME, str);
            }
            String str2 = this.payload;
            if (str2 != null) {
                c19435m.m53962A("payload", str2);
            }
            String str3 = this.variables;
            if (str3 != null) {
                c19435m.m53962A(GraphQLAction.JSON_PROPERTY_VARIABLES, str3);
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Graphql)) {
                return false;
            }
            Graphql graphql = (Graphql) other;
            return this.operationType == graphql.operationType && Intrinsics.m123810e(this.operationName, graphql.operationName) && Intrinsics.m123810e(this.payload, graphql.payload) && Intrinsics.m123810e(this.variables, graphql.variables);
        }

        public int hashCode() {
            int iHashCode = this.operationType.hashCode() * 31;
            String str = this.operationName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.payload;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.variables;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Graphql(operationType=" + this.operationType + ", operationName=" + this.operationName + ", payload=" + this.payload + ", variables=" + this.variables + ")";
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lvh0/d$x;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$x */
    public enum x {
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$x$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$x;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$x$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final x m244401a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244400i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0007j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m122960d2 = {"Lvh0/d$y;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$y */
    public enum y {
        POST("POST"),
        GET("GET"),
        HEAD("HEAD"),
        PUT("PUT"),
        DELETE(HttpConstants.Methods.DELETE),
        PATCH("PATCH"),
        TRACE("TRACE"),
        OPTIONS("OPTIONS"),
        CONNECT("CONNECT");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$y$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$y;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$y$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final y m244405a(@NotNull String jsonString) {
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                for (y yVar : y.values()) {
                    if (Intrinsics.m123810e(yVar.jsonValue, jsonString)) {
                        return yVar;
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }

            public Companion() {
            }
        }

        y(String str) {
            this.jsonValue = str;
        }

        @NotNull
        /* renamed from: i */
        public final AbstractC19433k m244404i() {
            return new C19437o(this.jsonValue);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lvh0/d$z;", "", "", "jsonValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Lcom/google/gson/k;", "i", "()Lcom/google/gson/k;", "d", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$z */
    public enum z {
        QUERY("query"),
        MUTATION("mutation"),
        SUBSCRIPTION("subscription");


        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String jsonValue;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$z$a;", "", "<init>", "()V", "", "jsonString", "Lvh0/d$z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lvh0/d$z;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$z$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final z m244409a(@NotNull String jsonString) {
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
        public final AbstractC19433k m244408i() {
            return new C19437o(this.jsonValue);
        }
    }

    public ResourceEvent(long j14, @NotNull Application application, String str, String str2, String str3, String str4, @NotNull ResourceEventSession session, j0 j0Var, @NotNull ResourceEventView view, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, @NotNull Dd dd4, Context context, Action action, Container container, @NotNull Resource resource) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dd4, "dd");
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.date = j14;
        this.application = application;
        this.service = str;
        this.version = str2;
        this.buildVersion = str3;
        this.buildId = str4;
        this.session = session;
        this.source = j0Var;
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
        this.action = action;
        this.container = container;
        this.resource = resource;
        this.type = "resource";
    }

    /* renamed from: b */
    public static /* synthetic */ ResourceEvent m244279b(ResourceEvent resourceEvent, long j14, Application application, String str, String str2, String str3, String str4, ResourceEventSession resourceEventSession, j0 j0Var, ResourceEventView resourceEventView, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, Dd dd4, Context context, Action action, Container container, Resource resource, int i14, Object obj) {
        Resource resource2;
        Container container2;
        long j15 = (i14 & 1) != 0 ? resourceEvent.date : j14;
        Application application2 = (i14 & 2) != 0 ? resourceEvent.application : application;
        String str5 = (i14 & 4) != 0 ? resourceEvent.service : str;
        String str6 = (i14 & 8) != 0 ? resourceEvent.version : str2;
        String str7 = (i14 & 16) != 0 ? resourceEvent.buildVersion : str3;
        String str8 = (i14 & 32) != 0 ? resourceEvent.buildId : str4;
        ResourceEventSession resourceEventSession2 = (i14 & 64) != 0 ? resourceEvent.session : resourceEventSession;
        j0 j0Var2 = (i14 & 128) != 0 ? resourceEvent.source : j0Var;
        ResourceEventView resourceEventView2 = (i14 & 256) != 0 ? resourceEvent.view : resourceEventView;
        Usr usr2 = (i14 & 512) != 0 ? resourceEvent.usr : usr;
        Account account2 = (i14 & 1024) != 0 ? resourceEvent.account : account;
        Connectivity connectivity2 = (i14 & 2048) != 0 ? resourceEvent.connectivity : connectivity;
        Display display2 = (i14 & 4096) != 0 ? resourceEvent.display : display;
        long j16 = j15;
        Synthetics synthetics2 = (i14 & Segment.SIZE) != 0 ? resourceEvent.synthetics : synthetics;
        CiTest ciTest2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? resourceEvent.ciTest : ciTest;
        Os os5 = (i14 & 32768) != 0 ? resourceEvent.os : os4;
        Device device2 = (i14 & 65536) != 0 ? resourceEvent.device : device;
        Dd dd5 = (i14 & 131072) != 0 ? resourceEvent.dd : dd4;
        Context context2 = (i14 & 262144) != 0 ? resourceEvent.context : context;
        Action action2 = (i14 & 524288) != 0 ? resourceEvent.action : action;
        Container container3 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? resourceEvent.container : container;
        if ((i14 & 2097152) != 0) {
            container2 = container3;
            resource2 = resourceEvent.resource;
        } else {
            resource2 = resource;
            container2 = container3;
        }
        return resourceEvent.m244280a(j16, application2, str5, str6, str7, str8, resourceEventSession2, j0Var2, resourceEventView2, usr2, account2, connectivity2, display2, synthetics2, ciTest2, os5, device2, dd5, context2, action2, container2, resource2);
    }

    @NotNull
    /* renamed from: a */
    public final ResourceEvent m244280a(long date, @NotNull Application application, String service, String version, String buildVersion, String buildId, @NotNull ResourceEventSession session, j0 source, @NotNull ResourceEventView view, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, @NotNull Dd dd4, Context context, Action action, Container container, @NotNull Resource resource) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dd4, "dd");
        Intrinsics.checkNotNullParameter(resource, "resource");
        return new ResourceEvent(date, application, service, version, buildVersion, buildId, session, source, view, usr, account, connectivity, display, synthetics, ciTest, os4, device, dd4, context, action, container, resource);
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
    public final AbstractC19433k m244283e() {
        C19435m c19435m = new C19435m();
        c19435m.m53975y("date", Long.valueOf(this.date));
        c19435m.m53972u("application", this.application.m244296a());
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
        c19435m.m53972u("session", this.session.m244321a());
        j0 j0Var = this.source;
        if (j0Var != null) {
            c19435m.m53972u("source", j0Var.m244333i());
        }
        c19435m.m53972u("view", this.view.m244337a());
        Usr usr = this.usr;
        if (usr != null) {
            c19435m.m53972u("usr", usr.m244377e());
        }
        Account account = this.account;
        if (account != null) {
            c19435m.m53972u(ClickstreamConstants.ACCOUNT_CATEGORY, account.m244285b());
        }
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            c19435m.m53972u("connectivity", connectivity.m244323a());
        }
        Display display = this.display;
        if (display != null) {
            c19435m.m53972u(LayoutGridElement.JSON_PROPERTY_DISPLAY, display.m244380a());
        }
        Synthetics synthetics = this.synthetics;
        if (synthetics != null) {
            c19435m.m53972u("synthetics", synthetics.m244367a());
        }
        CiTest ciTest = this.ciTest;
        if (ciTest != null) {
            c19435m.m53972u("ci_test", ciTest.m244306a());
        }
        Os os4 = this.os;
        if (os4 != null) {
            c19435m.m53972u("os", os4.m244288a());
        }
        Device device = this.device;
        if (device != null) {
            c19435m.m53972u("device", device.m244365a());
        }
        c19435m.m53972u("_dd", this.dd.m244347a());
        Context context = this.context;
        if (context != null) {
            c19435m.m53972u("context", context.m244341c());
        }
        Action action = this.action;
        if (action != null) {
            c19435m.m53972u("action", action.m244290a());
        }
        Container container = this.container;
        if (container != null) {
            c19435m.m53972u("container", container.m244329a());
        }
        c19435m.m53962A("type", this.type);
        c19435m.m53972u("resource", this.resource.m244317a());
        return c19435m;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceEvent)) {
            return false;
        }
        ResourceEvent resourceEvent = (ResourceEvent) other;
        return this.date == resourceEvent.date && Intrinsics.m123810e(this.application, resourceEvent.application) && Intrinsics.m123810e(this.service, resourceEvent.service) && Intrinsics.m123810e(this.version, resourceEvent.version) && Intrinsics.m123810e(this.buildVersion, resourceEvent.buildVersion) && Intrinsics.m123810e(this.buildId, resourceEvent.buildId) && Intrinsics.m123810e(this.session, resourceEvent.session) && this.source == resourceEvent.source && Intrinsics.m123810e(this.view, resourceEvent.view) && Intrinsics.m123810e(this.usr, resourceEvent.usr) && Intrinsics.m123810e(this.account, resourceEvent.account) && Intrinsics.m123810e(this.connectivity, resourceEvent.connectivity) && Intrinsics.m123810e(this.display, resourceEvent.display) && Intrinsics.m123810e(this.synthetics, resourceEvent.synthetics) && Intrinsics.m123810e(this.ciTest, resourceEvent.ciTest) && Intrinsics.m123810e(this.os, resourceEvent.os) && Intrinsics.m123810e(this.device, resourceEvent.device) && Intrinsics.m123810e(this.dd, resourceEvent.dd) && Intrinsics.m123810e(this.context, resourceEvent.context) && Intrinsics.m123810e(this.action, resourceEvent.action) && Intrinsics.m123810e(this.container, resourceEvent.container) && Intrinsics.m123810e(this.resource, resourceEvent.resource);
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
        j0 j0Var = this.source;
        int iHashCode6 = (((iHashCode5 + (j0Var == null ? 0 : j0Var.hashCode())) * 31) + this.view.hashCode()) * 31;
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
        Action action = this.action;
        int iHashCode16 = (iHashCode15 + (action == null ? 0 : action.hashCode())) * 31;
        Container container = this.container;
        return ((iHashCode16 + (container != null ? container.hashCode() : 0)) * 31) + this.resource.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceEvent(date=" + this.date + ", application=" + this.application + ", service=" + this.service + ", version=" + this.version + ", buildVersion=" + this.buildVersion + ", buildId=" + this.buildId + ", session=" + this.session + ", source=" + this.source + ", view=" + this.view + ", usr=" + this.usr + ", account=" + this.account + ", connectivity=" + this.connectivity + ", display=" + this.display + ", synthetics=" + this.synthetics + ", ciTest=" + this.ciTest + ", os=" + this.os + ", device=" + this.device + ", dd=" + this.dd + ", context=" + this.context + ", action=" + this.action + ", container=" + this.container + ", resource=" + this.resource + ")";
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lvh0/d$g;", "", "", "sessionSampleRate", "sessionReplaySampleRate", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Number;", "getSessionSampleRate", "()Ljava/lang/Number;", "b", "getSessionReplaySampleRate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$g, reason: from toString */
    public static final /* data */ class Configuration {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Number sessionSampleRate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Number sessionReplaySampleRate;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$g$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$g;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$g$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Configuration m244316a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244315a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\nB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lvh0/d$p0;", "", "", "testId", "resultId", "", "injected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTestId", "b", "getResultId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "getInjected", "()Ljava/lang/Boolean;", "d", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$p0, reason: from toString */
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$p0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$p0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$p0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$p0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Synthetics m244368a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244367a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\nB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lvh0/d$a0;", "", "", "name", "version", "build", "versionMajor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "b", "getVersion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getBuild", "d", "getVersionMajor", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$a0, reason: from toString */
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$a0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$a0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$a0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Os m244289a(@NotNull C19435m jsonObject) throws JsonParseException {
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
        public final AbstractC19433k m244288a() {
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

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001\u000eB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lvh0/d$i;", "", "Lvh0/d$o0;", "status", "", "Lvh0/d$x;", "interfaces", "Lvh0/d$u;", "effectiveType", "Lvh0/d$d;", "cellular", "<init>", "(Lvh0/d$o0;Ljava/util/List;Lvh0/d$u;Lvh0/d$d;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lvh0/d$o0;", "getStatus", "()Lvh0/d$o0;", "b", "Ljava/util/List;", "getInterfaces", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/d$u;", "getEffectiveType", "()Lvh0/d$u;", "d", "Lvh0/d$d;", "getCellular", "()Lvh0/d$d;", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vh0.d$i, reason: from toString */
    public static final /* data */ class Connectivity {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final o0 status;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<x> interfaces;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final u effectiveType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Cellular cellular;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$i$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$i;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vh0.d$i$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Connectivity m244324a(@NotNull C19435m jsonObject) throws JsonParseException {
                ArrayList arrayList;
                C19435m c19435mM53956k;
                String strMo53949o;
                C19430h c19430hM53955j;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    o0.Companion companion = o0.INSTANCE;
                    String strMo53949o2 = jsonObject.m53965D("status").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o2, "jsonObject.get(\"status\").asString");
                    o0 o0VarM244364a = companion.m244364a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("interfaces");
                    Cellular cellularM244301a = null;
                    if (abstractC19433kM53965D == null || (c19430hM53955j = abstractC19433kM53965D.m53955j()) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(c19430hM53955j.size());
                        for (AbstractC19433k abstractC19433k : c19430hM53955j) {
                            x.Companion companion2 = x.INSTANCE;
                            String strMo53949o3 = abstractC19433k.mo53949o();
                            Intrinsics.checkNotNullExpressionValue(strMo53949o3, "it.asString");
                            arrayList.add(companion2.m244401a(strMo53949o3));
                        }
                    }
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("effective_type");
                    u uVarM244393a = (abstractC19433kM53965D2 == null || (strMo53949o = abstractC19433kM53965D2.mo53949o()) == null) ? null : u.INSTANCE.m244393a(strMo53949o);
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("cellular");
                    if (abstractC19433kM53965D3 != null && (c19435mM53956k = abstractC19433kM53965D3.m53956k()) != null) {
                        cellularM244301a = Cellular.INSTANCE.m244301a(c19435mM53956k);
                    }
                    return new Connectivity(o0VarM244364a, arrayList, uVarM244393a, cellularM244301a);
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
        public Connectivity(@NotNull o0 status, List<? extends x> list, u uVar, Cellular cellular) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.interfaces = list;
            this.effectiveType = uVar;
            this.cellular = cellular;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244323a() {
            C19435m c19435m = new C19435m();
            c19435m.m53972u("status", this.status.m244363i());
            List<x> list = this.interfaces;
            if (list != null) {
                C19430h c19430h = new C19430h(list.size());
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    c19430h.m53950u(((x) it.next()).m244400i());
                }
                c19435m.m53972u("interfaces", c19430h);
            }
            u uVar = this.effectiveType;
            if (uVar != null) {
                c19435m.m53972u("effective_type", uVar.m244392i());
            }
            Cellular cellular = this.cellular;
            if (cellular != null) {
                c19435m.m53972u("cellular", cellular.m244300a());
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
            List<x> list = this.interfaces;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            u uVar = this.effectiveType;
            int iHashCode3 = (iHashCode2 + (uVar == null ? 0 : uVar.hashCode())) * 31;
            Cellular cellular = this.cellular;
            return iHashCode3 + (cellular != null ? cellular.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Connectivity(status=" + this.status + ", interfaces=" + this.interfaces + ", effectiveType=" + this.effectiveType + ", cellular=" + this.cellular + ")";
        }

        public /* synthetic */ Connectivity(o0 o0Var, List list, u uVar, Cellular cellular, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(o0Var, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : uVar, (i14 & 8) != 0 ? null : cellular);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\nB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001a¨\u0006\""}, m122960d2 = {"Lvh0/d$k0;", "", "", "id", "referrer", "url", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "getReferrer", "setReferrer", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getUrl", "setUrl", "d", "getName", "setName", "e", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$k0, reason: from toString */
    public static final /* data */ class ResourceEventView {

        /* renamed from: e, reason: from kotlin metadata */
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

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$k0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$k0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$k0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final ResourceEventView m244338a(@NotNull C19435m jsonObject) throws JsonParseException {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    String id4 = jsonObject.m53965D("id").mo53949o();
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("referrer");
                    String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    String url = jsonObject.m53965D("url").mo53949o();
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("name");
                    String strMo53949o2 = abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null;
                    Intrinsics.checkNotNullExpressionValue(id4, "id");
                    Intrinsics.checkNotNullExpressionValue(url, "url");
                    return new ResourceEventView(id4, strMo53949o, url, strMo53949o2);
                } catch (IllegalStateException e14) {
                    throw new JsonParseException("Unable to parse json into type ResourceEventView", e14);
                } catch (NullPointerException e15) {
                    throw new JsonParseException("Unable to parse json into type ResourceEventView", e15);
                } catch (NumberFormatException e16) {
                    throw new JsonParseException("Unable to parse json into type ResourceEventView", e16);
                }
            }

            public Companion() {
            }
        }

        public ResourceEventView(@NotNull String id4, String str, @NotNull String url, String str2) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(url, "url");
            this.id = id4;
            this.referrer = str;
            this.url = url;
            this.name = str2;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244337a() {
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
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourceEventView)) {
                return false;
            }
            ResourceEventView resourceEventView = (ResourceEventView) other;
            return Intrinsics.m123810e(this.id, resourceEventView.id) && Intrinsics.m123810e(this.referrer, resourceEventView.referrer) && Intrinsics.m123810e(this.url, resourceEventView.url) && Intrinsics.m123810e(this.name, resourceEventView.name);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.referrer;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.url.hashCode()) * 31;
            String str2 = this.name;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ResourceEventView(id=" + this.id + ", referrer=" + this.referrer + ", url=" + this.url + ", name=" + this.name + ")";
        }

        public /* synthetic */ ResourceEventView(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2, str3, (i14 & 8) != 0 ? null : str4);
        }
    }

    /* compiled from: ResourceEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bN\b\u0086\b\u0018\u0000 \u007f2\u00020\u0001:\u0001*B\u0087\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b6\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u0010-\"\u0004\bA\u0010BR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\bH\u0010FR\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010FR\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010FR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bM\u0010D\u001a\u0004\bN\u0010FR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bO\u0010D\u001a\u0004\bP\u0010FR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u00105\u001a\u0004\br\u0010-R\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~¨\u0006\u0080\u0001"}, m122960d2 = {"Lvh0/d$g0;", "", "", "id", "Lvh0/d$l0;", "type", "Lvh0/d$y;", "method", "url", "", "statusCode", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "size", "encodedBodySize", "decodedBodySize", "transferSize", "Lvh0/d$f0;", "renderBlockingStatus", "Lvh0/d$s0;", "worker", "Lvh0/d$e0;", "redirect", "Lvh0/d$s;", "dns", "Lvh0/d$h;", "connect", "Lvh0/d$n0;", "ssl", "Lvh0/d$v;", "firstByte", "Lvh0/d$t;", "download", "protocol", "Lvh0/d$o;", "deliveryType", "Lvh0/d$c0;", "provider", "Lvh0/d$w;", "graphql", "<init>", "(Ljava/lang/String;Lvh0/d$l0;Lvh0/d$y;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lvh0/d$f0;Lvh0/d$s0;Lvh0/d$e0;Lvh0/d$s;Lvh0/d$h;Lvh0/d$n0;Lvh0/d$v;Lvh0/d$t;Ljava/lang/String;Lvh0/d$o;Lvh0/d$c0;Lvh0/d$w;)V", "Lcom/google/gson/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/gson/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "b", "Lvh0/d$l0;", "getType", "()Lvh0/d$l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvh0/d$y;", "getMethod", "()Lvh0/d$y;", "d", "getUrl", "setUrl", "(Ljava/lang/String;)V", "e", "Ljava/lang/Long;", "getStatusCode", "()Ljava/lang/Long;", PhoneLaunchActivity.TAG, "getDuration", "g", "getSize", "h", "getEncodedBodySize", "i", "getDecodedBodySize", "j", "getTransferSize", "k", "Lvh0/d$f0;", "getRenderBlockingStatus", "()Lvh0/d$f0;", "l", "Lvh0/d$s0;", "getWorker", "()Lvh0/d$s0;", "m", "Lvh0/d$e0;", "getRedirect", "()Lvh0/d$e0;", "n", "Lvh0/d$s;", "getDns", "()Lvh0/d$s;", "o", "Lvh0/d$h;", "getConnect", "()Lvh0/d$h;", "p", "Lvh0/d$n0;", "getSsl", "()Lvh0/d$n0;", "q", "Lvh0/d$v;", "getFirstByte", "()Lvh0/d$v;", "r", "Lvh0/d$t;", "getDownload", "()Lvh0/d$t;", "s", "getProtocol", "t", "Lvh0/d$o;", "getDeliveryType", "()Lvh0/d$o;", "u", "Lvh0/d$c0;", "getProvider", "()Lvh0/d$c0;", Defaults.ABLY_VERSION_PARAM, "Lvh0/d$w;", "getGraphql", "()Lvh0/d$w;", "w", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: vh0.d$g0, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: w, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final l0 type;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final y method;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public String url;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Long statusCode;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Long duration;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Long size;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final Long encodedBodySize;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final Long decodedBodySize;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final Long transferSize;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final f0 renderBlockingStatus;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final Worker worker;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final Redirect redirect;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final Dns dns;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final Connect connect;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final Ssl ssl;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final FirstByte firstByte;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final Download download;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final String protocol;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final o deliveryType;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final Provider provider;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final Graphql graphql;

        /* compiled from: ResourceEvent.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvh0/d$g0$a;", "", "<init>", "()V", "Lcom/google/gson/m;", "jsonObject", "Lvh0/d$g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/m;)Lvh0/d$g0;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: vh0.d$g0$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final Resource m244318a(@NotNull C19435m jsonObject) throws JsonParseException {
                String str;
                Redirect redirectM244309a;
                Redirect redirect;
                Dns dnsM244385a;
                Dns dns;
                Connect connectM244320a;
                Connect connect;
                Ssl sslM244356a;
                Ssl ssl;
                FirstByte firstByteM244395a;
                FirstByte firstByte;
                Download downloadM244389a;
                Download download;
                o oVarM244360a;
                o oVar;
                Provider providerM244299a;
                C19435m c19435mM53956k;
                C19435m c19435mM53956k2;
                String strMo53949o;
                C19435m c19435mM53956k3;
                C19435m c19435mM53956k4;
                C19435m c19435mM53956k5;
                C19435m c19435mM53956k6;
                C19435m c19435mM53956k7;
                C19435m c19435mM53956k8;
                C19435m c19435mM53956k9;
                String strMo53949o2;
                String strMo53949o3;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                try {
                    AbstractC19433k abstractC19433kM53965D = jsonObject.m53965D("id");
                    String strMo53949o4 = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                    l0.Companion companion = l0.INSTANCE;
                    String strMo53949o5 = jsonObject.m53965D("type").mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o5, "jsonObject.get(\"type\").asString");
                    l0 l0VarM244346a = companion.m244346a(strMo53949o5);
                    AbstractC19433k abstractC19433kM53965D2 = jsonObject.m53965D("method");
                    y yVarM244405a = (abstractC19433kM53965D2 == null || (strMo53949o3 = abstractC19433kM53965D2.mo53949o()) == null) ? null : y.INSTANCE.m244405a(strMo53949o3);
                    String url = jsonObject.m53965D("url").mo53949o();
                    AbstractC19433k abstractC19433kM53965D3 = jsonObject.m53965D("status_code");
                    Long lValueOf = abstractC19433kM53965D3 != null ? Long.valueOf(abstractC19433kM53965D3.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D4 = jsonObject.m53965D(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
                    Long lValueOf2 = abstractC19433kM53965D4 != null ? Long.valueOf(abstractC19433kM53965D4.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D5 = jsonObject.m53965D("size");
                    Long lValueOf3 = abstractC19433kM53965D5 != null ? Long.valueOf(abstractC19433kM53965D5.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D6 = jsonObject.m53965D("encoded_body_size");
                    Long lValueOf4 = abstractC19433kM53965D6 != null ? Long.valueOf(abstractC19433kM53965D6.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D7 = jsonObject.m53965D("decoded_body_size");
                    Long lValueOf5 = abstractC19433kM53965D7 != null ? Long.valueOf(abstractC19433kM53965D7.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D8 = jsonObject.m53965D("transfer_size");
                    Long lValueOf6 = abstractC19433kM53965D8 != null ? Long.valueOf(abstractC19433kM53965D8.mo53947m()) : null;
                    AbstractC19433k abstractC19433kM53965D9 = jsonObject.m53965D("render_blocking_status");
                    f0 f0VarM244314a = (abstractC19433kM53965D9 == null || (strMo53949o2 = abstractC19433kM53965D9.mo53949o()) == null) ? null : f0.INSTANCE.m244314a(strMo53949o2);
                    AbstractC19433k abstractC19433kM53965D10 = jsonObject.m53965D("worker");
                    Worker workerM244387a = (abstractC19433kM53965D10 == null || (c19435mM53956k9 = abstractC19433kM53965D10.m53956k()) == null) ? null : Worker.INSTANCE.m244387a(c19435mM53956k9);
                    AbstractC19433k abstractC19433kM53965D11 = jsonObject.m53965D("redirect");
                    if (abstractC19433kM53965D11 == null || (c19435mM53956k8 = abstractC19433kM53965D11.m53956k()) == null) {
                        str = strMo53949o4;
                        redirectM244309a = null;
                    } else {
                        str = strMo53949o4;
                        redirectM244309a = Redirect.INSTANCE.m244309a(c19435mM53956k8);
                    }
                    AbstractC19433k abstractC19433kM53965D12 = jsonObject.m53965D("dns");
                    if (abstractC19433kM53965D12 == null || (c19435mM53956k7 = abstractC19433kM53965D12.m53956k()) == null) {
                        redirect = redirectM244309a;
                        dnsM244385a = null;
                    } else {
                        redirect = redirectM244309a;
                        dnsM244385a = Dns.INSTANCE.m244385a(c19435mM53956k7);
                    }
                    AbstractC19433k abstractC19433kM53965D13 = jsonObject.m53965D("connect");
                    if (abstractC19433kM53965D13 == null || (c19435mM53956k6 = abstractC19433kM53965D13.m53956k()) == null) {
                        dns = dnsM244385a;
                        connectM244320a = null;
                    } else {
                        dns = dnsM244385a;
                        connectM244320a = Connect.INSTANCE.m244320a(c19435mM53956k6);
                    }
                    AbstractC19433k abstractC19433kM53965D14 = jsonObject.m53965D("ssl");
                    if (abstractC19433kM53965D14 == null || (c19435mM53956k5 = abstractC19433kM53965D14.m53956k()) == null) {
                        connect = connectM244320a;
                        sslM244356a = null;
                    } else {
                        connect = connectM244320a;
                        sslM244356a = Ssl.INSTANCE.m244356a(c19435mM53956k5);
                    }
                    AbstractC19433k abstractC19433kM53965D15 = jsonObject.m53965D("first_byte");
                    if (abstractC19433kM53965D15 == null || (c19435mM53956k4 = abstractC19433kM53965D15.m53956k()) == null) {
                        ssl = sslM244356a;
                        firstByteM244395a = null;
                    } else {
                        ssl = sslM244356a;
                        firstByteM244395a = FirstByte.INSTANCE.m244395a(c19435mM53956k4);
                    }
                    AbstractC19433k abstractC19433kM53965D16 = jsonObject.m53965D("download");
                    if (abstractC19433kM53965D16 == null || (c19435mM53956k3 = abstractC19433kM53965D16.m53956k()) == null) {
                        firstByte = firstByteM244395a;
                        downloadM244389a = null;
                    } else {
                        firstByte = firstByteM244395a;
                        downloadM244389a = Download.INSTANCE.m244389a(c19435mM53956k3);
                    }
                    AbstractC19433k abstractC19433kM53965D17 = jsonObject.m53965D("protocol");
                    String strMo53949o6 = abstractC19433kM53965D17 != null ? abstractC19433kM53965D17.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D18 = jsonObject.m53965D("delivery_type");
                    if (abstractC19433kM53965D18 == null || (strMo53949o = abstractC19433kM53965D18.mo53949o()) == null) {
                        download = downloadM244389a;
                        oVarM244360a = null;
                    } else {
                        download = downloadM244389a;
                        oVarM244360a = o.INSTANCE.m244360a(strMo53949o);
                    }
                    AbstractC19433k abstractC19433kM53965D19 = jsonObject.m53965D("provider");
                    if (abstractC19433kM53965D19 == null || (c19435mM53956k2 = abstractC19433kM53965D19.m53956k()) == null) {
                        oVar = oVarM244360a;
                        providerM244299a = null;
                    } else {
                        oVar = oVarM244360a;
                        providerM244299a = Provider.INSTANCE.m244299a(c19435mM53956k2);
                    }
                    AbstractC19433k abstractC19433kM53965D20 = jsonObject.m53965D("graphql");
                    Graphql graphqlM244397a = (abstractC19433kM53965D20 == null || (c19435mM53956k = abstractC19433kM53965D20.m53956k()) == null) ? null : Graphql.INSTANCE.m244397a(c19435mM53956k);
                    String str2 = str;
                    Redirect redirect2 = redirect;
                    Dns dns2 = dns;
                    Connect connect2 = connect;
                    Ssl ssl2 = ssl;
                    FirstByte firstByte2 = firstByte;
                    Download download2 = download;
                    o oVar2 = oVar;
                    Provider provider = providerM244299a;
                    Intrinsics.checkNotNullExpressionValue(url, "url");
                    return new Resource(str2, l0VarM244346a, yVarM244405a, url, lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, lValueOf6, f0VarM244314a, workerM244387a, redirect2, dns2, connect2, ssl2, firstByte2, download2, strMo53949o6, oVar2, provider, graphqlM244397a);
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

        public Resource(String str, @NotNull l0 type, y yVar, @NotNull String url, Long l14, Long l15, Long l16, Long l17, Long l18, Long l19, f0 f0Var, Worker worker, Redirect redirect, Dns dns, Connect connect, Ssl ssl, FirstByte firstByte, Download download, String str2, o oVar, Provider provider, Graphql graphql) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(url, "url");
            this.id = str;
            this.type = type;
            this.method = yVar;
            this.url = url;
            this.statusCode = l14;
            this.duration = l15;
            this.size = l16;
            this.encodedBodySize = l17;
            this.decodedBodySize = l18;
            this.transferSize = l19;
            this.renderBlockingStatus = f0Var;
            this.worker = worker;
            this.redirect = redirect;
            this.dns = dns;
            this.connect = connect;
            this.ssl = ssl;
            this.firstByte = firstByte;
            this.download = download;
            this.protocol = str2;
            this.deliveryType = oVar;
            this.provider = provider;
            this.graphql = graphql;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC19433k m244317a() {
            C19435m c19435m = new C19435m();
            String str = this.id;
            if (str != null) {
                c19435m.m53962A("id", str);
            }
            c19435m.m53972u("type", this.type.m244345i());
            y yVar = this.method;
            if (yVar != null) {
                c19435m.m53972u("method", yVar.m244404i());
            }
            c19435m.m53962A("url", this.url);
            Long l14 = this.statusCode;
            if (l14 != null) {
                c19435m.m53975y("status_code", Long.valueOf(l14.longValue()));
            }
            Long l15 = this.duration;
            if (l15 != null) {
                c19435m.m53975y(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, Long.valueOf(l15.longValue()));
            }
            Long l16 = this.size;
            if (l16 != null) {
                c19435m.m53975y("size", Long.valueOf(l16.longValue()));
            }
            Long l17 = this.encodedBodySize;
            if (l17 != null) {
                c19435m.m53975y("encoded_body_size", Long.valueOf(l17.longValue()));
            }
            Long l18 = this.decodedBodySize;
            if (l18 != null) {
                c19435m.m53975y("decoded_body_size", Long.valueOf(l18.longValue()));
            }
            Long l19 = this.transferSize;
            if (l19 != null) {
                c19435m.m53975y("transfer_size", Long.valueOf(l19.longValue()));
            }
            f0 f0Var = this.renderBlockingStatus;
            if (f0Var != null) {
                c19435m.m53972u("render_blocking_status", f0Var.m244313i());
            }
            Worker worker = this.worker;
            if (worker != null) {
                c19435m.m53972u("worker", worker.m244386a());
            }
            Redirect redirect = this.redirect;
            if (redirect != null) {
                c19435m.m53972u("redirect", redirect.m244308a());
            }
            Dns dns = this.dns;
            if (dns != null) {
                c19435m.m53972u("dns", dns.m244384a());
            }
            Connect connect = this.connect;
            if (connect != null) {
                c19435m.m53972u("connect", connect.m244319a());
            }
            Ssl ssl = this.ssl;
            if (ssl != null) {
                c19435m.m53972u("ssl", ssl.m244355a());
            }
            FirstByte firstByte = this.firstByte;
            if (firstByte != null) {
                c19435m.m53972u("first_byte", firstByte.m244394a());
            }
            Download download = this.download;
            if (download != null) {
                c19435m.m53972u("download", download.m244388a());
            }
            String str2 = this.protocol;
            if (str2 != null) {
                c19435m.m53962A("protocol", str2);
            }
            o oVar = this.deliveryType;
            if (oVar != null) {
                c19435m.m53972u("delivery_type", oVar.m244359i());
            }
            Provider provider = this.provider;
            if (provider != null) {
                c19435m.m53972u("provider", provider.m244298a());
            }
            Graphql graphql = this.graphql;
            if (graphql != null) {
                c19435m.m53972u("graphql", graphql.m244396a());
            }
            return c19435m;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resource)) {
                return false;
            }
            Resource resource = (Resource) other;
            return Intrinsics.m123810e(this.id, resource.id) && this.type == resource.type && this.method == resource.method && Intrinsics.m123810e(this.url, resource.url) && Intrinsics.m123810e(this.statusCode, resource.statusCode) && Intrinsics.m123810e(this.duration, resource.duration) && Intrinsics.m123810e(this.size, resource.size) && Intrinsics.m123810e(this.encodedBodySize, resource.encodedBodySize) && Intrinsics.m123810e(this.decodedBodySize, resource.decodedBodySize) && Intrinsics.m123810e(this.transferSize, resource.transferSize) && this.renderBlockingStatus == resource.renderBlockingStatus && Intrinsics.m123810e(this.worker, resource.worker) && Intrinsics.m123810e(this.redirect, resource.redirect) && Intrinsics.m123810e(this.dns, resource.dns) && Intrinsics.m123810e(this.connect, resource.connect) && Intrinsics.m123810e(this.ssl, resource.ssl) && Intrinsics.m123810e(this.firstByte, resource.firstByte) && Intrinsics.m123810e(this.download, resource.download) && Intrinsics.m123810e(this.protocol, resource.protocol) && this.deliveryType == resource.deliveryType && Intrinsics.m123810e(this.provider, resource.provider) && Intrinsics.m123810e(this.graphql, resource.graphql);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type.hashCode()) * 31;
            y yVar = this.method;
            int iHashCode2 = (((iHashCode + (yVar == null ? 0 : yVar.hashCode())) * 31) + this.url.hashCode()) * 31;
            Long l14 = this.statusCode;
            int iHashCode3 = (iHashCode2 + (l14 == null ? 0 : l14.hashCode())) * 31;
            Long l15 = this.duration;
            int iHashCode4 = (iHashCode3 + (l15 == null ? 0 : l15.hashCode())) * 31;
            Long l16 = this.size;
            int iHashCode5 = (iHashCode4 + (l16 == null ? 0 : l16.hashCode())) * 31;
            Long l17 = this.encodedBodySize;
            int iHashCode6 = (iHashCode5 + (l17 == null ? 0 : l17.hashCode())) * 31;
            Long l18 = this.decodedBodySize;
            int iHashCode7 = (iHashCode6 + (l18 == null ? 0 : l18.hashCode())) * 31;
            Long l19 = this.transferSize;
            int iHashCode8 = (iHashCode7 + (l19 == null ? 0 : l19.hashCode())) * 31;
            f0 f0Var = this.renderBlockingStatus;
            int iHashCode9 = (iHashCode8 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
            Worker worker = this.worker;
            int iHashCode10 = (iHashCode9 + (worker == null ? 0 : worker.hashCode())) * 31;
            Redirect redirect = this.redirect;
            int iHashCode11 = (iHashCode10 + (redirect == null ? 0 : redirect.hashCode())) * 31;
            Dns dns = this.dns;
            int iHashCode12 = (iHashCode11 + (dns == null ? 0 : dns.hashCode())) * 31;
            Connect connect = this.connect;
            int iHashCode13 = (iHashCode12 + (connect == null ? 0 : connect.hashCode())) * 31;
            Ssl ssl = this.ssl;
            int iHashCode14 = (iHashCode13 + (ssl == null ? 0 : ssl.hashCode())) * 31;
            FirstByte firstByte = this.firstByte;
            int iHashCode15 = (iHashCode14 + (firstByte == null ? 0 : firstByte.hashCode())) * 31;
            Download download = this.download;
            int iHashCode16 = (iHashCode15 + (download == null ? 0 : download.hashCode())) * 31;
            String str2 = this.protocol;
            int iHashCode17 = (iHashCode16 + (str2 == null ? 0 : str2.hashCode())) * 31;
            o oVar = this.deliveryType;
            int iHashCode18 = (iHashCode17 + (oVar == null ? 0 : oVar.hashCode())) * 31;
            Provider provider = this.provider;
            int iHashCode19 = (iHashCode18 + (provider == null ? 0 : provider.hashCode())) * 31;
            Graphql graphql = this.graphql;
            return iHashCode19 + (graphql != null ? graphql.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Resource(id=" + this.id + ", type=" + this.type + ", method=" + this.method + ", url=" + this.url + ", statusCode=" + this.statusCode + ", duration=" + this.duration + ", size=" + this.size + ", encodedBodySize=" + this.encodedBodySize + ", decodedBodySize=" + this.decodedBodySize + ", transferSize=" + this.transferSize + ", renderBlockingStatus=" + this.renderBlockingStatus + ", worker=" + this.worker + ", redirect=" + this.redirect + ", dns=" + this.dns + ", connect=" + this.connect + ", ssl=" + this.ssl + ", firstByte=" + this.firstByte + ", download=" + this.download + ", protocol=" + this.protocol + ", deliveryType=" + this.deliveryType + ", provider=" + this.provider + ", graphql=" + this.graphql + ")";
        }

        public /* synthetic */ Resource(String str, l0 l0Var, y yVar, String str2, Long l14, Long l15, Long l16, Long l17, Long l18, Long l19, f0 f0Var, Worker worker, Redirect redirect, Dns dns, Connect connect, Ssl ssl, FirstByte firstByte, Download download, String str3, o oVar, Provider provider, Graphql graphql, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, l0Var, (i14 & 4) != 0 ? null : yVar, str2, (i14 & 16) != 0 ? null : l14, (i14 & 32) != 0 ? null : l15, (i14 & 64) != 0 ? null : l16, (i14 & 128) != 0 ? null : l17, (i14 & 256) != 0 ? null : l18, (i14 & 512) != 0 ? null : l19, (i14 & 1024) != 0 ? null : f0Var, (i14 & 2048) != 0 ? null : worker, (i14 & 4096) != 0 ? null : redirect, (i14 & Segment.SIZE) != 0 ? null : dns, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : connect, (32768 & i14) != 0 ? null : ssl, (65536 & i14) != 0 ? null : firstByte, (131072 & i14) != 0 ? null : download, (262144 & i14) != 0 ? null : str3, (524288 & i14) != 0 ? null : oVar, (1048576 & i14) != 0 ? null : provider, (i14 & 2097152) != 0 ? null : graphql);
        }
    }

    public /* synthetic */ ResourceEvent(long j14, Application application, String str, String str2, String str3, String str4, ResourceEventSession resourceEventSession, j0 j0Var, ResourceEventView resourceEventView, Usr usr, Account account, Connectivity connectivity, Display display, Synthetics synthetics, CiTest ciTest, Os os4, Device device, Dd dd4, Context context, Action action, Container container, Resource resource, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, application, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? null : str4, resourceEventSession, (i14 & 128) != 0 ? null : j0Var, resourceEventView, (i14 & 512) != 0 ? null : usr, (i14 & 1024) != 0 ? null : account, (i14 & 2048) != 0 ? null : connectivity, (i14 & 4096) != 0 ? null : display, (i14 & Segment.SIZE) != 0 ? null : synthetics, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : ciTest, (32768 & i14) != 0 ? null : os4, (65536 & i14) != 0 ? null : device, dd4, (262144 & i14) != 0 ? null : context, (524288 & i14) != 0 ? null : action, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? null : container, resource);
    }
}
