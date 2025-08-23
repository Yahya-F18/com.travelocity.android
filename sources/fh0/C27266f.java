package fh0;

import bf0.InterfaceC6448a;
import bh0.C6534g;
import cf0.DatadogContext;
import cf0.NetworkInfo;
import cf0.UserInfo;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dh0.RumContext;
import dh0.Time;
import eh0.ResourceTiming;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import hf0.InterfaceC32015a;
import io.ably.lib.transport.Defaults;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lh0.C43982b;
import lh0.InternalResourceContext;
import nh0.AbstractC55134h;
import nh0.InterfaceC55128b;
import org.jetbrains.annotations.NotNull;
import qg0.C62323d;
import rh0.C65438c;
import rh0.C65439d;
import sf0.InterfaceC68649b;
import vh0.ErrorEvent;
import vh0.ResourceEvent;
import zg0.C87222a;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;

/* compiled from: RumResourceScope.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 42\u00020\u0001:\u0001SBu\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0003¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\"2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0003¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020%2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0003¢\u0006\u0004\b&\u0010'J%\u0010)\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020(2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0003¢\u0006\u0004\b)\u0010*JA\u0010/\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b4\u00105J]\u0010>\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u00052\u0006\u00108\u001a\u0002072\b\u0010-\u001a\u0004\u0018\u00010\u000f2\b\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u00052\b\u0010<\u001a\u0004\u0018\u00010;2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001d2\u0006\u0010=\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\bC\u0010DJ9\u0010J\u001a\u0004\u0018\u00010I2\b\u0010E\u001a\u0004\u0018\u00010\u00052\b\u0010F\u001a\u0004\u0018\u00010\u00052\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010M\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020L2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001dH\u0017¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TR\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010\u0016\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010\u0018\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001a\u0010u\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010\\\u001a\u0004\bt\u0010^R(\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0v8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010w\u001a\u0004\bx\u0010yR\u0018\u0010}\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010|R\u0014\u0010\u007f\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010~R\u001d\u0010\u0082\u0001\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b]\u0010\u0080\u0001\u001a\u0005\bp\u0010\u0081\u0001R\u0016\u0010\u0083\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u0080\u0001R\u0017\u0010\u0086\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b&\u0010\u0087\u0001R\u0018\u0010\u0089\u0001\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b)\u0010\u0087\u0001R'\u0010\u008d\u0001\u001a\u00020R8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bC\u0010\u0087\u0001\u001a\u0005\b\u008a\u0001\u0010T\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bA\u0010\u008e\u0001R\u0019\u0010-\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bJ\u0010\u008f\u0001R\u0019\u0010.\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b1\u0010\u008f\u0001¨\u0006\u0090\u0001"}, m122960d2 = {"Lfh0/f;", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "", "url", "Lzg0/j;", "method", "", Element.JSON_PROPERTY_KEY, "Ldh0/d;", "eventTime", "", "initialAttributes", "", "serverTimeOffsetInMs", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lbh0/g;", "featuresContextResolver", "", "sampleRate", "Llh0/b;", "networkSettledMetricResolver", "<init>", "(Lfh0/g;Lhf0/a;Ljava/lang/String;Lzg0/j;Ljava/lang/Object;Ldh0/d;Ljava/util/Map;JLsf0/b;Lbh0/g;FLlh0/b;)V", "Lfh0/e$a0;", "event", "Lff0/a;", "writer", "", "p", "(Lfh0/e$a0;Lff0/a;)V", "Lfh0/e$h;", "o", "(Lfh0/e$h;Lff0/a;)V", "Lfh0/e$b0;", "q", "(Lfh0/e$b0;Lff0/a;)V", "Lfh0/e$c0;", "r", "(Lfh0/e$c0;Lff0/a;)V", "Lzg0/i;", "kind", "statusCode", "size", "y", "(Lzg0/i;Ljava/lang/Long;Ljava/lang/Long;Ldh0/d;Lff0/a;)V", Defaults.ABLY_VERSION_PARAM, "(Ldh0/d;)J", "Lvh0/d$c0;", "w", "()Lvh0/d$c0;", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "stackTrace", "errorType", "Lvh0/b$e;", "errorCategory", "resourceStopTimestampInNanos", "x", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lvh0/b$e;Lff0/a;J)V", "Lvh0/b$j0;", "t", "()Lvh0/b$j0;", "s", "(Ljava/lang/String;)Ljava/lang/String;", "operationType", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "payload", GraphQLAction.JSON_PROPERTY_VARIABLES, "Lvh0/d$w;", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lvh0/d$w;", "Lfh0/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfh0/e;Lff0/a;)Lfh0/g;", "Ldh0/b;", "d", "()Ldh0/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "Lfh0/g;", "getParentScope$dd_sdk_android_rum_release", "()Lfh0/g;", "b", "Lhf0/a;", "m", "()Lhf0/a;", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "Lzg0/j;", "j", "()Lzg0/j;", "e", "Ljava/lang/Object;", "getKey$dd_sdk_android_rum_release", "()Ljava/lang/Object;", PhoneLaunchActivity.TAG, "Lsf0/b;", "getFirstPartyHostHeaderTypeResolver$dd_sdk_android_rum_release", "()Lsf0/b;", "g", "Lbh0/g;", "h", "F", "l", "()F", "i", "Llh0/b;", "getNetworkSettledMetricResolver$dd_sdk_android_rum_release", "()Llh0/b;", "k", "resourceId", "", "Ljava/util/Map;", "getAttributes$dd_sdk_android_rum_release", "()Ljava/util/Map;", C20314k.a.f69536h, "Leh0/a;", "Leh0/a;", "timing", "Ldh0/b;", "initialContext", "J", "()J", "eventTimestamp", "startedNanos", "Lcf0/d;", "Lcf0/d;", "networkInfo", "Z", "sent", "waitForTiming", "getStopped$dd_sdk_android_rum_release", "setStopped$dd_sdk_android_rum_release", "(Z)V", "stopped", "Lzg0/i;", "Ljava/lang/Long;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fh0.f */
/* loaded from: classes17.dex */
public final class C27266f implements InterfaceC27267g {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27267g parentScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC87231j method;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object key;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68649b firstPartyHostHeaderTypeResolver;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6534g featuresContextResolver;

    /* renamed from: h, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C43982b networkSettledMetricResolver;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String resourceId;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> attributes;

    /* renamed from: l, reason: from kotlin metadata */
    public ResourceTiming timing;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final RumContext initialContext;

    /* renamed from: n, reason: from kotlin metadata */
    public final long eventTimestamp;

    /* renamed from: o, reason: from kotlin metadata */
    public final long startedNanos;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final NetworkInfo networkInfo;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean sent;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean waitForTiming;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean stopped;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public EnumC87230i kind;

    /* renamed from: u, reason: from kotlin metadata */
    public Long statusCode;

    /* renamed from: v, reason: from kotlin metadata */
    public Long size;

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lfh0/f$a;", "", "<init>", "()V", "Lfh0/g;", "parentScope", "Lhf0/a;", "sdkCore", "Lfh0/e$x;", "event", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "", "timestampOffset", "Lbh0/g;", "featuresContextResolver", "", "sampleRate", "Llh0/b;", "networkSettledMetricResolver", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfh0/g;Lhf0/a;Lfh0/e$x;Lsf0/b;JLbh0/g;FLlh0/b;)Lfh0/g;", "", "NEGATIVE_DURATION_WARNING_MESSAGE", "Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC27267g m80970a(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, @NotNull AbstractC27265e.StartResource event, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, long timestampOffset, @NotNull C6534g featuresContextResolver, float sampleRate, @NotNull C43982b networkSettledMetricResolver) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
            Intrinsics.checkNotNullParameter(featuresContextResolver, "featuresContextResolver");
            Intrinsics.checkNotNullParameter(networkSettledMetricResolver, "networkSettledMetricResolver");
            return new C27266f(parentScope, sdkCore, event.getUrl(), event.getMethod(), event.getKey(), event.getEventTime(), event.m80939d(), timestampOffset, firstPartyHostHeaderTypeResolver, featuresContextResolver, sampleRate, networkSettledMetricResolver);
        }

        public Companion() {
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: fh0.f$b */
    public static final class b extends Lambda implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "The computed duration for your resource: %s was 0 or negative. In order to keep the resource event we forced it to 1ns.", Arrays.copyOf(new Object[]{C27266f.this.getUrl()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: fh0.f$c */
    public static final class c extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: e */
        public final /* synthetic */ RumContext f100014e;

        /* renamed from: f */
        public final /* synthetic */ EnumC87226e f100015f;

        /* renamed from: g */
        public final /* synthetic */ Long f100016g;

        /* renamed from: h */
        public final /* synthetic */ String f100017h;

        /* renamed from: i */
        public final /* synthetic */ String f100018i;

        /* renamed from: j */
        public final /* synthetic */ String f100019j;

        /* renamed from: k */
        public final /* synthetic */ String f100020k;

        /* renamed from: l */
        public final /* synthetic */ ErrorEvent.e f100021l;

        /* renamed from: m */
        public final /* synthetic */ ErrorEvent.y f100022m;

        /* renamed from: n */
        public final /* synthetic */ Map<String, Object> f100023n;

        /* renamed from: o */
        public final /* synthetic */ ErrorEvent.Synthetics f100024o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RumContext rumContext, EnumC87226e enumC87226e, Long l14, String str, String str2, String str3, String str4, ErrorEvent.e eVar, ErrorEvent.y yVar, Map<String, Object> map, ErrorEvent.Synthetics synthetics) {
            super(1);
            this.f100014e = rumContext;
            this.f100015f = enumC87226e;
            this.f100016g = l14;
            this.f100017h = str;
            this.f100018i = str2;
            this.f100019j = str3;
            this.f100020k = str4;
            this.f100021l = eVar;
            this.f100022m = yVar;
            this.f100023n = map;
            this.f100024o = synthetics;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            UserInfo userInfo = datadogContext.getUserInfo();
            C6534g c6534g = C27266f.this.featuresContextResolver;
            String viewId = this.f100014e.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            boolean zM28453a = c6534g.m28453a(datadogContext, viewId);
            String appBuildId = datadogContext.getAppBuildId();
            long eventTimestamp = C27266f.this.getEventTimestamp();
            ErrorEvent.b0 b0VarM80859v = C27264d.m80859v(this.f100015f);
            String url = C27266f.this.getUrl();
            ErrorEvent.g0 g0VarM80848k = C27264d.m80848k(C27266f.this.getMethod());
            Long l14 = this.f100016g;
            ErrorEvent.Error error = new ErrorEvent.Error(null, this.f100017h, b0VarM80859v, this.f100018i, null, Boolean.FALSE, this.f100019j, this.f100020k, this.f100021l, null, null, ErrorEvent.n0.ANDROID, new ErrorEvent.Resource(g0VarM80848k, l14 != null ? l14.longValue() : 0L, url, C27266f.this.m80964t()), null, null, null, null, null, null, 517649, null);
            String actionId = this.f100014e.getActionId();
            ErrorEvent.Action action = actionId != null ? new ErrorEvent.Action(C41062e.m123518e(actionId)) : null;
            String viewId2 = this.f100014e.getViewId();
            String str = viewId2 == null ? "" : viewId2;
            String viewName = this.f100014e.getViewName();
            String viewUrl = this.f100014e.getViewUrl();
            ErrorEvent.ErrorEventView errorEventView = new ErrorEvent.ErrorEventView(str, null, viewUrl == null ? "" : viewUrl, viewName, null, 18, null);
            ErrorEvent.Usr usr = C65438c.m204705a(userInfo) ? new ErrorEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null;
            ErrorEvent.Connectivity connectivityM80847j = C27264d.m80847j(C27266f.this.networkInfo);
            return new ErrorEvent(eventTimestamp, new ErrorEvent.Application(this.f100014e.getApplicationId()), datadogContext.getService(), datadogContext.getVersion(), null, appBuildId, new ErrorEvent.ErrorEventSession(this.f100014e.getSessionId(), this.f100022m, Boolean.valueOf(zM28453a)), C27264d.m80834D(ErrorEvent.z.INSTANCE, datadogContext.getSource(), C27266f.this.getSdkCore().getInternalLogger()), errorEventView, usr, null, connectivityM80847j, null, this.f100024o, null, new ErrorEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null), new ErrorEvent.Device(C27264d.m80849l(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture()), new ErrorEvent.Dd(new ErrorEvent.DdSession(null, C27264d.m80850m(this.f100014e.getSessionStartReason()), 1, null), new ErrorEvent.Configuration(Float.valueOf(C27266f.this.getSampleRate()), null, 2, null), null, 4, null), new ErrorEvent.Context(this.f100023n), action, null, error, null, null, 13653008, null);
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.f$d */
    public static final class d extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100025d;

        /* renamed from: e */
        public final /* synthetic */ C27266f f100026e;

        /* renamed from: f */
        public final /* synthetic */ long f100027f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RumContext rumContext, C27266f c27266f, long j14) {
            super(1);
            this.f100025d = rumContext;
            this.f100026e = c27266f;
            this.f100027f = j14;
        }

        /* renamed from: a */
        public final void m80972a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100025d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171541u(viewId, new AbstractC55134h.Error(this.f100026e.getResourceId(), Long.valueOf(this.f100027f)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m80972a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.f$e */
    public static final class e extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100028d;

        /* renamed from: e */
        public final /* synthetic */ C27266f f100029e;

        /* renamed from: f */
        public final /* synthetic */ long f100030f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RumContext rumContext, C27266f c27266f, long j14) {
            super(1);
            this.f100028d = rumContext;
            this.f100029e = c27266f;
            this.f100030f = j14;
        }

        /* renamed from: a */
        public final void m80973a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100028d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171540l(viewId, new AbstractC55134h.Error(this.f100029e.getResourceId(), Long.valueOf(this.f100030f)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m80973a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: fh0.f$f */
    public static final class f extends Lambda implements Function1<DatadogContext, Object> {

        /* renamed from: e */
        public final /* synthetic */ RumContext f100032e;

        /* renamed from: f */
        public final /* synthetic */ Time f100033f;

        /* renamed from: g */
        public final /* synthetic */ EnumC87230i f100034g;

        /* renamed from: h */
        public final /* synthetic */ ResourceTiming f100035h;

        /* renamed from: i */
        public final /* synthetic */ Long f100036i;

        /* renamed from: j */
        public final /* synthetic */ Long f100037j;

        /* renamed from: k */
        public final /* synthetic */ ResourceEvent.Graphql f100038k;

        /* renamed from: l */
        public final /* synthetic */ ResourceEvent.i0 f100039l;

        /* renamed from: m */
        public final /* synthetic */ Map<String, Object> f100040m;

        /* renamed from: n */
        public final /* synthetic */ String f100041n;

        /* renamed from: o */
        public final /* synthetic */ String f100042o;

        /* renamed from: p */
        public final /* synthetic */ Number f100043p;

        /* renamed from: q */
        public final /* synthetic */ ResourceEvent.Synthetics f100044q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(RumContext rumContext, Time time, EnumC87230i enumC87230i, ResourceTiming resourceTiming, Long l14, Long l15, ResourceEvent.Graphql graphql, ResourceEvent.i0 i0Var, Map<String, Object> map, String str, String str2, Number number, ResourceEvent.Synthetics synthetics) {
            super(1);
            this.f100032e = rumContext;
            this.f100033f = time;
            this.f100034g = enumC87230i;
            this.f100035h = resourceTiming;
            this.f100036i = l14;
            this.f100037j = l15;
            this.f100038k = graphql;
            this.f100039l = i0Var;
            this.f100040m = map;
            this.f100041n = str;
            this.f100042o = str2;
            this.f100043p = number;
            this.f100044q = synthetics;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull DatadogContext datadogContext) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            UserInfo userInfo = datadogContext.getUserInfo();
            C6534g c6534g = C27266f.this.featuresContextResolver;
            String viewId = this.f100032e.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            boolean zM28453a = c6534g.m28453a(datadogContext, viewId);
            long jM80966v = C27266f.this.m80966v(this.f100033f);
            long eventTimestamp = C27266f.this.getEventTimestamp();
            String resourceId = C27266f.this.getResourceId();
            ResourceEvent.l0 l0VarM80862y = C27264d.m80862y(this.f100034g);
            String url = C27266f.this.getUrl();
            ResourceEvent.y yVarM80856s = C27264d.m80856s(C27266f.this.getMethod());
            ResourceTiming resourceTiming = this.f100035h;
            ResourceEvent.Dns dnsM80839b = resourceTiming != null ? C27264d.m80839b(resourceTiming) : null;
            ResourceTiming resourceTiming2 = this.f100035h;
            ResourceEvent.Connect connectM80838a = resourceTiming2 != null ? C27264d.m80838a(resourceTiming2) : null;
            ResourceTiming resourceTiming3 = this.f100035h;
            ResourceEvent.Ssl sslM80843f = resourceTiming3 != null ? C27264d.m80843f(resourceTiming3) : null;
            ResourceTiming resourceTiming4 = this.f100035h;
            ResourceEvent.FirstByte firstByteM80841d = resourceTiming4 != null ? C27264d.m80841d(resourceTiming4) : null;
            ResourceTiming resourceTiming5 = this.f100035h;
            ResourceEvent.Resource resource = new ResourceEvent.Resource(resourceId, l0VarM80862y, yVarM80856s, url, this.f100036i, Long.valueOf(jM80966v), this.f100037j, null, null, null, null, null, null, dnsM80839b, connectM80838a, sslM80843f, firstByteM80841d, resourceTiming5 != null ? C27264d.m80840c(resourceTiming5) : null, null, null, C27266f.this.m80967w(), this.f100038k, 794496, null);
            String actionId = this.f100032e.getActionId();
            ResourceEvent.Action action = actionId != null ? new ResourceEvent.Action(C41062e.m123518e(actionId)) : null;
            String viewId2 = this.f100032e.getViewId();
            String str = viewId2 == null ? "" : viewId2;
            String viewName = this.f100032e.getViewName();
            String viewUrl = this.f100032e.getViewUrl();
            ResourceEvent.ResourceEventView resourceEventView = new ResourceEvent.ResourceEventView(str, null, viewUrl == null ? "" : viewUrl, viewName, 2, null);
            ResourceEvent.Usr usr = C65438c.m204705a(userInfo) ? new ResourceEvent.Usr(userInfo.getId(), userInfo.getName(), userInfo.getEmail(), userInfo.getAnonymousId(), C41077t.m123589B(userInfo.m33384d())) : null;
            ResourceEvent.Connectivity connectivityM80855r = C27264d.m80855r(C27266f.this.networkInfo);
            return new ResourceEvent(eventTimestamp, new ResourceEvent.Application(this.f100032e.getApplicationId()), datadogContext.getService(), datadogContext.getVersion(), null, null, new ResourceEvent.ResourceEventSession(this.f100032e.getSessionId(), this.f100039l, Boolean.valueOf(zM28453a)), C27264d.m80836F(ResourceEvent.j0.INSTANCE, datadogContext.getSource(), C27266f.this.getSdkCore().getInternalLogger()), resourceEventView, usr, null, connectivityM80855r, null, this.f100044q, null, new ResourceEvent.Os(datadogContext.getDeviceInfo().getOsName(), datadogContext.getDeviceInfo().getOsVersion(), null, datadogContext.getDeviceInfo().getOsMajorVersion(), 4, null), new ResourceEvent.Device(C27264d.m80857t(datadogContext.getDeviceInfo().getDeviceType()), datadogContext.getDeviceInfo().getDeviceName(), datadogContext.getDeviceInfo().getDeviceModel(), datadogContext.getDeviceInfo().getDeviceBrand(), datadogContext.getDeviceInfo().getArchitecture()), new ResourceEvent.Dd(new ResourceEvent.DdSession(null, C27264d.m80858u(this.f100032e.getSessionStartReason()), 1, null), new ResourceEvent.Configuration(Float.valueOf(C27266f.this.getSampleRate()), null, 2, null), null, this.f100041n, this.f100042o, this.f100043p, null, 68, null), new ResourceEvent.Context(this.f100040m), action, null, resource, 1070128, null);
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.f$g */
    public static final class g extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100045d;

        /* renamed from: e */
        public final /* synthetic */ C27266f f100046e;

        /* renamed from: f */
        public final /* synthetic */ Time f100047f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(RumContext rumContext, C27266f c27266f, Time time) {
            super(1);
            this.f100045d = rumContext;
            this.f100046e = c27266f;
            this.f100047f = time;
        }

        /* renamed from: a */
        public final void m80975a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100045d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171541u(viewId, new AbstractC55134h.Resource(this.f100046e.getResourceId(), this.f100047f.getNanoTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m80975a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: RumResourceScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: fh0.f$h */
    public static final class h extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RumContext f100048d;

        /* renamed from: e */
        public final /* synthetic */ C27266f f100049e;

        /* renamed from: f */
        public final /* synthetic */ Time f100050f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RumContext rumContext, C27266f c27266f, Time time) {
            super(1);
            this.f100048d = rumContext;
            this.f100049e = c27266f;
            this.f100050f = time;
        }

        /* renamed from: a */
        public final void m80976a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String viewId = this.f100048d.getViewId();
            if (viewId == null) {
                viewId = "";
            }
            it.mo171540l(viewId, new AbstractC55134h.Resource(this.f100049e.getResourceId(), this.f100050f.getNanoTime()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m80976a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    public C27266f(@NotNull InterfaceC27267g parentScope, @NotNull InterfaceC32015a sdkCore, @NotNull String url, @NotNull EnumC87231j method, @NotNull Object key, @NotNull Time eventTime, @NotNull Map<String, ? extends Object> initialAttributes, long j14, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull C6534g featuresContextResolver, float f14, @NotNull C43982b networkSettledMetricResolver) {
        Intrinsics.checkNotNullParameter(parentScope, "parentScope");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(initialAttributes, "initialAttributes");
        Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
        Intrinsics.checkNotNullParameter(featuresContextResolver, "featuresContextResolver");
        Intrinsics.checkNotNullParameter(networkSettledMetricResolver, "networkSettledMetricResolver");
        this.parentScope = parentScope;
        this.sdkCore = sdkCore;
        this.url = url;
        this.method = method;
        this.key = key;
        this.firstPartyHostHeaderTypeResolver = firstPartyHostHeaderTypeResolver;
        this.featuresContextResolver = featuresContextResolver;
        this.sampleRate = f14;
        this.networkSettledMetricResolver = networkSettledMetricResolver;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.resourceId = string;
        Map<String, Object> mapM123589B = C41077t.m123589B(initialAttributes);
        mapM123589B.putAll(C87222a.m274015a(sdkCore).getAttributes());
        this.attributes = mapM123589B;
        this.initialContext = parentScope.getInitialContext();
        this.eventTimestamp = eventTime.getTimestamp() + j14;
        this.startedNanos = eventTime.getNanoTime();
        this.networkInfo = sdkCore.mo94795t();
        this.kind = EnumC87230i.UNKNOWN;
        networkSettledMetricResolver.m138320e(new InternalResourceContext(string, eventTime.getNanoTime()));
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: a */
    public boolean getIsActive() {
        return !this.stopped;
    }

    @Override // fh0.InterfaceC27267g
    /* renamed from: c */
    public InterfaceC27267g mo80805c(@NotNull AbstractC27265e event, @NotNull InterfaceC27076a<Object> writer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (event instanceof AbstractC27265e.WaitForResourceTiming) {
            if (Intrinsics.m123810e(this.key, ((AbstractC27265e.WaitForResourceTiming) event).getKey())) {
                this.waitForTiming = true;
            }
        } else if (event instanceof AbstractC27265e.AddResourceTiming) {
            m80959o((AbstractC27265e.AddResourceTiming) event, writer);
        } else if (event instanceof AbstractC27265e.StopResource) {
            m80960p((AbstractC27265e.StopResource) event, writer);
        } else if (event instanceof AbstractC27265e.StopResourceWithError) {
            m80961q((AbstractC27265e.StopResourceWithError) event, writer);
        } else if (event instanceof AbstractC27265e.StopResourceWithStackTrace) {
            m80962r((AbstractC27265e.StopResourceWithStackTrace) event, writer);
        }
        if (this.sent) {
            return null;
        }
        return this;
    }

    @Override // fh0.InterfaceC27267g
    @NotNull
    /* renamed from: d, reason: from getter */
    public RumContext getInitialContext() {
        return this.initialContext;
    }

    /* renamed from: i, reason: from getter */
    public final long getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final EnumC87231j getMethod() {
        return this.method;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* renamed from: l, reason: from getter */
    public final float getSampleRate() {
        return this.sampleRate;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final InterfaceC32015a getSdkCore() {
        return this.sdkCore;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: o */
    public final void m80959o(AbstractC27265e.AddResourceTiming event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(this.key, event.getKey())) {
            this.timing = event.getTiming();
            if (!this.stopped || this.sent) {
                return;
            }
            m80969y(this.kind, this.statusCode, this.size, event.getEventTime(), writer);
        }
    }

    /* renamed from: p */
    public final void m80960p(AbstractC27265e.StopResource event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(this.key, event.getKey())) {
            this.stopped = true;
            this.attributes.putAll(event.m80866b());
            this.kind = event.getKind();
            this.statusCode = event.getStatusCode();
            this.size = event.getSize();
            if (this.waitForTiming && this.timing == null) {
                return;
            }
            m80969y(this.kind, event.getStatusCode(), event.getSize(), event.getEventTime(), writer);
        }
    }

    /* renamed from: q */
    public final void m80961q(AbstractC27265e.StopResourceWithError event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(this.key, event.getKey())) {
            this.attributes.putAll(event.m80875b());
            m80968x(event.getMessage(), event.getSource(), event.getStatusCode(), C62323d.m194186a(event.getThrowable()), event.getThrowable().getClass().getCanonicalName(), ErrorEvent.e.EXCEPTION, writer, event.getEventTime().getNanoTime());
        }
    }

    /* renamed from: r */
    public final void m80962r(AbstractC27265e.StopResourceWithStackTrace event, InterfaceC27076a<Object> writer) {
        if (Intrinsics.m123810e(this.key, event.getKey())) {
            this.attributes.putAll(event.m80882b());
            m80968x(event.getMessage(), event.getSource(), event.getStatusCode(), event.getStackTrace(), event.getErrorType(), event.getStackTrace().length() > 0 ? ErrorEvent.e.EXCEPTION : null, writer, event.getEventTime().getNanoTime());
        }
    }

    /* renamed from: s */
    public final String m80963s(String url) {
        try {
            String host = new URL(url).getHost();
            Intrinsics.checkNotNullExpressionValue(host, "{\n            URL(url).host\n        }");
            return host;
        } catch (MalformedURLException unused) {
            return url;
        }
    }

    /* renamed from: t */
    public final ErrorEvent.Provider m80964t() {
        if (this.firstPartyHostHeaderTypeResolver.mo214615c(this.url)) {
            return new ErrorEvent.Provider(m80963s(this.url), null, ErrorEvent.k0.FIRST_PARTY, 2, null);
        }
        return null;
    }

    /* renamed from: u */
    public final ResourceEvent.Graphql m80965u(String operationType, String operationName, String payload, String variables) {
        ResourceEvent.z zVarM80854q;
        if (operationType == null || (zVarM80854q = C27264d.m80854q(operationType, this.sdkCore.getInternalLogger())) == null) {
            return null;
        }
        return new ResourceEvent.Graphql(zVarM80854q, operationName, payload, variables);
    }

    /* renamed from: v */
    public final long m80966v(Time eventTime) {
        long nanoTime = eventTime.getNanoTime() - this.startedNanos;
        if (nanoTime > 0) {
            return nanoTime;
        }
        InterfaceC6448a.b.m28025a(this.sdkCore.getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new b(), null, false, null, 56, null);
        return 1L;
    }

    /* renamed from: w */
    public final ResourceEvent.Provider m80967w() {
        if (this.firstPartyHostHeaderTypeResolver.mo214615c(this.url)) {
            return new ResourceEvent.Provider(m80963s(this.url), null, ResourceEvent.d0.FIRST_PARTY, 2, null);
        }
        return null;
    }

    /* renamed from: x */
    public final void m80968x(String message, EnumC87226e source, Long statusCode, String stackTrace, String errorType, ErrorEvent.e errorCategory, InterfaceC27076a<Object> writer, long resourceStopTimestampInNanos) {
        String syntheticsResultId;
        this.attributes.putAll(C87222a.m274015a(this.sdkCore).getAttributes());
        Object objRemove = this.attributes.remove("_dd.error.fingerprint");
        String str = objRemove instanceof String ? (String) objRemove : null;
        RumContext initialContext = getInitialContext();
        Map mapM123589B = C41077t.m123589B(this.attributes);
        String syntheticsTestId = initialContext.getSyntheticsTestId();
        ErrorEvent.Synthetics synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = initialContext.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? null : new ErrorEvent.Synthetics(initialContext.getSyntheticsTestId(), initialContext.getSyntheticsResultId(), null, 4, null);
        C65439d.m204707b(this.sdkCore, writer, null, new c(initialContext, source, statusCode, message, stackTrace, str, errorType, errorCategory, synthetics == null ? ErrorEvent.y.USER : ErrorEvent.y.SYNTHETICS, mapM123589B, synthetics), 2, null).m204720k(new d(initialContext, this, resourceStopTimestampInNanos)).m204721l(new e(initialContext, this, resourceStopTimestampInNanos)).m204722m();
        this.sent = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [vh0.d$p0] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* renamed from: y */
    public final void m80969y(EnumC87230i kind, Long statusCode, Long size, Time eventTime, InterfaceC27076a<Object> writer) {
        String str;
        Number number;
        String syntheticsResultId;
        this.attributes.putAll(C87222a.m274015a(this.sdkCore).getAttributes());
        Object objRemove = this.attributes.remove("_dd.trace_id");
        String string = objRemove != null ? objRemove.toString() : null;
        Object objRemove2 = this.attributes.remove("_dd.span_id");
        String string2 = objRemove2 != null ? objRemove2.toString() : null;
        Object objRemove3 = this.attributes.remove("_dd.rule_psr");
        if (objRemove3 instanceof Number) {
            number = (Number) objRemove3;
            str = null;
        } else {
            str = null;
            number = null;
        }
        RumContext initialContext = getInitialContext();
        String syntheticsTestId = initialContext.getSyntheticsTestId();
        ?? synthetics = (syntheticsTestId == null || StringsKt.m130339n0(syntheticsTestId) || (syntheticsResultId = initialContext.getSyntheticsResultId()) == null || StringsKt.m130339n0(syntheticsResultId)) ? str : new ResourceEvent.Synthetics(initialContext.getSyntheticsTestId(), initialContext.getSyntheticsResultId(), null, 4, null);
        ResourceEvent.i0 i0Var = synthetics == 0 ? ResourceEvent.i0.USER : ResourceEvent.i0.SYNTHETICS;
        ResourceTiming resourceTimingM80799b = this.timing;
        if (resourceTimingM80799b == null) {
            Object objRemove4 = this.attributes.remove("_dd.resource_timings");
            resourceTimingM80799b = C27261a.m80799b(objRemove4 instanceof Map ? (Map) objRemove4 : str);
        }
        ResourceTiming resourceTiming = resourceTimingM80799b;
        Object objRemove5 = this.attributes.remove("_dd.graphql.operation_type");
        String str2 = objRemove5 instanceof String ? (String) objRemove5 : str;
        Object objRemove6 = this.attributes.remove("_dd.graphql.operation_name");
        String str3 = objRemove6 instanceof String ? (String) objRemove6 : str;
        Object objRemove7 = this.attributes.remove("_dd.graphql.payload");
        String str4 = objRemove7 instanceof String ? (String) objRemove7 : str;
        Object objRemove8 = this.attributes.remove("_dd.graphql.variables");
        if (objRemove8 instanceof String) {
            str = (String) objRemove8;
        }
        C65439d.m204707b(this.sdkCore, writer, null, new f(initialContext, eventTime, kind, resourceTiming, statusCode, size, m80965u(str2, str3, str4, str), i0Var, C41077t.m123589B(this.attributes), string2, string, number, synthetics), 2, null).m204720k(new g(initialContext, this, eventTime)).m204721l(new h(initialContext, this, eventTime)).m204722m();
        this.sent = true;
    }
}
