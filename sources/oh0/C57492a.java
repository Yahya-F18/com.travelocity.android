package oh0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ef0.InterfaceC24677c;
import ef0.Request;
import ef0.RequestExecutionContext;
import eh0.C24757h;
import ff0.RawBatchEvent;
import gg0.C29923a;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import qg0.C62320a;

/* compiled from: RumRequestFactory.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0012\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0014B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010\"\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b%\u0010&R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010+¨\u0006,"}, m122960d2 = {"Loh0/a;", "Lef0/c;", "", "customEndpointUrl", "Leh0/h;", "viewEventFilter", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/lang/String;Leh0/h;Lbf0/a;)V", "Lcf0/a;", "context", "Lef0/b;", "executionContext", "", "Lff0/f;", "batchData", "", "batchMetadata", "Lef0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lef0/b;Ljava/util/List;[B)Lef0/a;", "d", "(Lcf0/a;Lef0/b;)Ljava/lang/String;", "requestId", "idempotencyKey", "", "b", "(Ljava/lang/String;Ljava/lang/String;Lcf0/a;)Ljava/util/Map;", "serviceName", "version", "sdkVersion", "env", "variant", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lef0/b;)Ljava/lang/String;", "byteArray", "e", "([B)Ljava/lang/String;", "Ljava/lang/String;", "getCustomEndpointUrl$dd_sdk_android_rum_release", "()Ljava/lang/String;", "Leh0/h;", "Lbf0/a;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oh0.a */
/* loaded from: classes17.dex */
public final class C57492a implements InterfaceC24677c {

    /* renamed from: e */
    @NotNull
    public static final byte[] f228490e;

    /* renamed from: a, reason: from kotlin metadata */
    public final String customEndpointUrl;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C24757h viewEventFilter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: RumRequestFactory.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oh0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f228494d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot generate SHA-1 hash for rum request idempotency key.";
        }
    }

    /* compiled from: RumRequestFactory.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oh0.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f228495d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot generate SHA-1 hash for rum request idempotency key.";
        }
    }

    /* compiled from: RumRequestFactory.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oh0.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f228496d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "SHA-1 algorithm could not be found in MessageDigest.";
        }
    }

    /* compiled from: RumRequestFactory.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: oh0.a$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final e f228497d = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot generate SHA-1 hash for rum request idempotency key.";
        }
    }

    static {
        byte[] bytes = "\n".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        f228490e = bytes;
    }

    public C57492a(String str, @NotNull C24757h viewEventFilter, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(viewEventFilter, "viewEventFilter");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.customEndpointUrl = str;
        this.viewEventFilter = viewEventFilter;
        this.internalLogger = internalLogger;
    }

    @Override // ef0.InterfaceC24677c
    @NotNull
    /* renamed from: a */
    public Request mo72982a(@NotNull DatadogContext context, @NotNull RequestExecutionContext executionContext, @NotNull List<RawBatchEvent> batchData, byte[] batchMetadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        Intrinsics.checkNotNullParameter(batchData, "batchData");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        List<RawBatchEvent> listM73458a = this.viewEventFilter.m73458a(batchData);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM73458a, 10));
        Iterator<T> it = listM73458a.iterator();
        while (it.hasNext()) {
            arrayList.add(((RawBatchEvent) it.next()).getData());
        }
        byte[] bArrM89285d = C29923a.m89285d(arrayList, f228490e, null, null, this.internalLogger, 6, null);
        return new Request(string, "RUM Request", m179608d(context, executionContext), m179606b(string, m179609e(bArrM89285d), context), bArrM89285d, "text/plain;charset=UTF-8");
    }

    /* renamed from: b */
    public final Map<String, String> m179606b(String requestId, String idempotencyKey, DatadogContext context) {
        Map<String, String> mapM123595o = C41077t.m123595o(TuplesKt.m122991a("DD-API-KEY", context.getClientToken()), TuplesKt.m122991a("DD-EVP-ORIGIN", context.getSource()), TuplesKt.m122991a("DD-EVP-ORIGIN-VERSION", context.getSdkVersion()), TuplesKt.m122991a("DD-REQUEST-ID", requestId));
        if (idempotencyKey != null) {
            mapM123595o.put("DD-IDEMPOTENCY-KEY", idempotencyKey);
        }
        return mapM123595o;
    }

    /* renamed from: c */
    public final String m179607c(String serviceName, String version, String sdkVersion, String env, String variant, RequestExecutionContext executionContext) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("service:" + serviceName);
        sb4.append(",");
        sb4.append("version:" + version);
        sb4.append(",");
        sb4.append("sdk_version:" + sdkVersion);
        sb4.append(",");
        sb4.append("env:" + env);
        if (variant.length() > 0) {
            sb4.append(",");
            sb4.append("variant:" + variant);
        }
        if (executionContext.getPreviousResponseCode() != null) {
            sb4.append(",");
            sb4.append("retry_count:" + executionContext.getAttemptNumber());
            sb4.append(",");
            sb4.append("last_failure_status:" + executionContext.getPreviousResponseCode());
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: d */
    public final String m179608d(DatadogContext context, RequestExecutionContext executionContext) {
        Map mapM123594n = C41077t.m123594n(TuplesKt.m122991a("ddsource", context.getSource()), TuplesKt.m122991a("ddtags", m179607c(context.getService(), context.getVersion(), context.getSdkVersion(), context.getEnv(), context.getVariant(), executionContext)));
        Locale locale = Locale.US;
        String intakeEndpoint = this.customEndpointUrl;
        if (intakeEndpoint == null) {
            intakeEndpoint = context.getSite().getIntakeEndpoint();
        }
        String str = String.format(locale, "%s/api/v2/rum", Arrays.copyOf(new Object[]{intakeEndpoint}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ArrayList arrayList = new ArrayList(mapM123594n.size());
        for (Map.Entry entry : mapM123594n.entrySet()) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        return str + CollectionsKt.m123302E0(arrayList, "&", "?", null, 0, null, null, 60, null);
    }

    /* renamed from: e */
    public final String m179609e(byte[] byteArray) {
        try {
            byte[] hashBytes = MessageDigest.getInstance("SHA-1").digest(byteArray);
            Intrinsics.checkNotNullExpressionValue(hashBytes, "hashBytes");
            return C62320a.m194183a(hashBytes);
        } catch (IllegalArgumentException e14) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, c.f228495d, e14, false, null, 48, null);
            return null;
        } catch (NullPointerException e15) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, e.f228497d, e15, false, null, 48, null);
            return null;
        } catch (DigestException e16) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, b.f228494d, e16, false, null, 48, null);
            return null;
        } catch (NoSuchAlgorithmException e17) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, d.f228496d, e17, false, null, 48, null);
            return null;
        }
    }
}
