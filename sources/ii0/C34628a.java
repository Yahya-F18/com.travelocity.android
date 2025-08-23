package ii0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ef0.InterfaceC24677c;
import ef0.Request;
import ef0.RequestExecutionContext;
import ff0.RawBatchEvent;
import gg0.C29923a;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: TracesRequestFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0012B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001e¨\u0006 "}, m122960d2 = {"Lii0/a;", "Lef0/c;", "", "customEndpointUrl", "Lbf0/a;", "internalLogger", "<init>", "(Ljava/lang/String;Lbf0/a;)V", "Lcf0/a;", "context", "Lef0/b;", "executionContext", "", "Lff0/f;", "batchData", "", "batchMetadata", "Lef0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lef0/b;Ljava/util/List;[B)Lef0/a;", "requestId", "clientToken", "source", "sdkVersion", "", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Ljava/lang/String;", "getCustomEndpointUrl$dd_sdk_android_trace_release", "()Ljava/lang/String;", "Lbf0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii0.a */
/* loaded from: classes17.dex */
public final class C34628a implements InterfaceC24677c {

    /* renamed from: d */
    @NotNull
    public static final byte[] f131754d;

    /* renamed from: a, reason: from kotlin metadata */
    public final String customEndpointUrl;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    static {
        byte[] bytes = "\n".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        f131754d = bytes;
    }

    public C34628a(String str, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.customEndpointUrl = str;
        this.internalLogger = internalLogger;
    }

    @Override // ef0.InterfaceC24677c
    /* renamed from: a */
    public Request mo72982a(@NotNull DatadogContext context, @NotNull RequestExecutionContext executionContext, @NotNull List<RawBatchEvent> batchData, byte[] batchMetadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        Intrinsics.checkNotNullParameter(batchData, "batchData");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        Locale locale = Locale.US;
        String intakeEndpoint = this.customEndpointUrl;
        if (intakeEndpoint == null) {
            intakeEndpoint = context.getSite().getIntakeEndpoint();
        }
        String str = String.format(locale, "%s/api/v2/spans", Arrays.copyOf(new Object[]{intakeEndpoint}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Map<String, String> mapM103236b = m103236b(string, context.getClientToken(), context.getSource(), context.getSdkVersion());
        List<RawBatchEvent> list = batchData;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RawBatchEvent) it.next()).getData());
        }
        return new Request(string, "Traces Request", str, mapM103236b, C29923a.m89285d(arrayList, f131754d, null, null, this.internalLogger, 6, null), "text/plain;charset=UTF-8");
    }

    /* renamed from: b */
    public final Map<String, String> m103236b(String requestId, String clientToken, String source, String sdkVersion) {
        return C41077t.m123594n(TuplesKt.m122991a("DD-API-KEY", clientToken), TuplesKt.m122991a("DD-EVP-ORIGIN", source), TuplesKt.m122991a("DD-EVP-ORIGIN-VERSION", sdkVersion), TuplesKt.m122991a("DD-REQUEST-ID", requestId));
    }
}
