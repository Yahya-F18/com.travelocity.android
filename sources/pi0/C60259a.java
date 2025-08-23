package pi0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: TimestampOffsetProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R6\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0011j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n`\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lpi0/a;", "", "Lbf0/a;", "internalLogger", "<init>", "(Lbf0/a;)V", "", "viewId", "Lcf0/a;", "datadogContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lcf0/a;)J", "", "b", "()V", "Lbf0/a;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "getOffsets$dd_sdk_android_webview_release", "()Ljava/util/LinkedHashMap;", "offsets", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: pi0.a */
/* loaded from: classes17.dex */
public final class C60259a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Long> offsets;

    /* compiled from: TimestampOffsetProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: pi0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f239522d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Trying to remove offset from an empty map.";
        }
    }

    public C60259a(@NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.internalLogger = internalLogger;
        this.offsets = new LinkedHashMap<>();
    }

    /* renamed from: a */
    public final synchronized long m188150a(@NotNull String viewId, @NotNull DatadogContext datadogContext) {
        Long lValueOf;
        try {
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            lValueOf = this.offsets.get(viewId);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(datadogContext.getTime().getServerTimeOffsetMs());
                this.offsets.put(viewId, lValueOf);
            }
            m188151b();
        } catch (Throwable th4) {
            throw th4;
        }
        return lValueOf.longValue();
    }

    /* renamed from: b */
    public final void m188151b() {
        while (this.offsets.entrySet().size() > 3) {
            try {
                Set<Map.Entry<String, Long>> setEntrySet = this.offsets.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "offsets.entries");
                Object objU0 = CollectionsKt.m123359u0(setEntrySet);
                Intrinsics.checkNotNullExpressionValue(objU0, "offsets.entries.first()");
                this.offsets.remove(((Map.Entry) objU0).getKey());
            } catch (NoSuchElementException e14) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), b.f239522d, e14, false, null, 48, null);
                return;
            }
        }
    }
}
