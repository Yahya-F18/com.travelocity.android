package rf0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Extensions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import eg0.InterfaceC24719g;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import nf0.DataUploadConfiguration;
import org.jetbrains.annotations.NotNull;
import pf0.C59974b;
import wf0.C79365b;
import wf0.FilePersistenceConfig;
import xf0.C82663f;
import yg0.EnumC85379a;

/* compiled from: BatchMetricsDispatcher.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001\u001cB1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b \u0010\u001dJ7\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J/\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u0004\u0018\u00010**\u00020\u000f2\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u0004\u0018\u00010\u0003*\u00020\u000fH\u0002¢\u0006\u0004\b/\u00100R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00104R\u0016\u00106\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00108¨\u0006:"}, m122960d2 = {"Lrf0/b;", "Lrf0/e;", "Lpf0/b$a;", "", "featureName", "Lnf0/a;", "uploadConfiguration", "Lwf0/e;", "filePersistenceConfig", "Lbf0/a;", "internalLogger", "Leg0/g;", "dateTimeProvider", "<init>", "(Ljava/lang/String;Lnf0/a;Lwf0/e;Lbf0/a;Leg0/g;)V", "Ljava/io/File;", "batchFile", "Lrf0/g;", "removalReason", "", "numPendingBatches", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/io/File;Lrf0/g;I)V", "Lrf0/a;", "batchMetadata", "e", "(Ljava/io/File;Lrf0/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "d", "b", PhoneLaunchActivity.TAG, "file", "deletionReason", "", "", "i", "(Ljava/io/File;Lrf0/g;I)Ljava/util/Map;", "h", "(Ljava/io/File;Lrf0/a;)Ljava/util/Map;", "logger", "", "g", "(Ljava/io/File;Lbf0/a;)Ljava/lang/Long;", "k", "(Ljava/lang/String;)Ljava/lang/String;", "j", "(Ljava/io/File;)Ljava/lang/String;", "Lnf0/a;", "Lwf0/e;", "Lbf0/a;", "Leg0/g;", "Ljava/lang/String;", "trackName", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInBackground", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rf0.b */
/* loaded from: classes17.dex */
public final class C65342b implements InterfaceC65345e, C59974b.a {

    /* renamed from: a, reason: from kotlin metadata */
    public final DataUploadConfiguration uploadConfiguration;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FilePersistenceConfig filePersistenceConfig;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24719g dateTimeProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public final String trackName;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isInBackground;

    /* compiled from: BatchMetricsDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rf0.b$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f261843d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(File file) {
            super(0);
            this.f261843d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.ENGLISH, "Unable to parse the file name as a timestamp: %s", Arrays.copyOf(new Object[]{this.f261843d.getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: BatchMetricsDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rf0.b$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f261844d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[Mobile Metric] Batch Closed";
        }
    }

    /* compiled from: BatchMetricsDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rf0.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f261845d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "[Mobile Metric] Batch Deleted";
        }
    }

    public C65342b(@NotNull String featureName, DataUploadConfiguration dataUploadConfiguration, @NotNull FilePersistenceConfig filePersistenceConfig, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC24719g dateTimeProvider) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(filePersistenceConfig, "filePersistenceConfig");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(dateTimeProvider, "dateTimeProvider");
        this.uploadConfiguration = dataUploadConfiguration;
        this.filePersistenceConfig = filePersistenceConfig;
        this.internalLogger = internalLogger;
        this.dateTimeProvider = dateTimeProvider;
        this.trackName = m204456k(featureName);
        this.isInBackground = new AtomicBoolean(true);
    }

    @Override // rf0.InterfaceC65345e
    /* renamed from: c */
    public void mo204450c(@NotNull File batchFile, @NotNull AbstractC65347g removalReason, int numPendingBatches) {
        Map<String, Object> mapM204454i;
        Intrinsics.checkNotNullParameter(batchFile, "batchFile");
        Intrinsics.checkNotNullParameter(removalReason, "removalReason");
        if (!removalReason.m204462a() || this.trackName == null || (mapM204454i = m204454i(batchFile, removalReason, numPendingBatches)) == null) {
            return;
        }
        InterfaceC6448a.b.m28028d(this.internalLogger, d.f261845d, mapM204454i, 1.5f, null, 8, null);
    }

    @Override // pf0.C59974b.a
    /* renamed from: d */
    public void mo187356d() {
        this.isInBackground.set(false);
    }

    @Override // rf0.InterfaceC65345e
    /* renamed from: e */
    public void mo204451e(@NotNull File batchFile, @NotNull BatchClosedMetadata batchMetadata) {
        Map<String, Object> mapM204453h;
        Intrinsics.checkNotNullParameter(batchFile, "batchFile");
        Intrinsics.checkNotNullParameter(batchMetadata, "batchMetadata");
        if (this.trackName == null || !C79365b.m250177d(batchFile, this.internalLogger) || (mapM204453h = m204453h(batchFile, batchMetadata)) == null) {
            return;
        }
        InterfaceC6448a.b.m28028d(this.internalLogger, c.f261844d, mapM204453h, 1.5f, null, 8, null);
    }

    @Override // pf0.C59974b.a
    /* renamed from: f */
    public void mo187357f() {
        this.isInBackground.set(true);
    }

    /* renamed from: g */
    public final Long m204452g(File file, InterfaceC6448a interfaceC6448a) {
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "this.name");
        Long lQ = StringsKt.m130275q(name);
        if (lQ == null) {
            InterfaceC6448a.b.m28025a(interfaceC6448a, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, new b(file), null, false, null, 56, null);
        }
        return lQ;
    }

    /* renamed from: h */
    public final Map<String, Object> m204453h(File file, BatchClosedMetadata batchMetadata) {
        Long lM204452g = m204452g(file, this.internalLogger);
        if (lM204452g == null) {
            return null;
        }
        long lastTimeWasUsedInMs = batchMetadata.getLastTimeWasUsedInMs() - lM204452g.longValue();
        if (lastTimeWasUsedInMs < 0) {
            return null;
        }
        return C41077t.m123594n(TuplesKt.m122991a("track", this.trackName), TuplesKt.m122991a("metric_type", "batch closed"), TuplesKt.m122991a("batch_duration", Long.valueOf(lastTimeWasUsedInMs)), TuplesKt.m122991a("uploader_window", Long.valueOf(this.filePersistenceConfig.getRecentDelayMs())), TuplesKt.m122991a("batch_size", Long.valueOf(C79365b.m250179f(file, this.internalLogger))), TuplesKt.m122991a("batch_events_count", Long.valueOf(batchMetadata.getEventsCount())), TuplesKt.m122991a("forced_new", Boolean.valueOf(batchMetadata.getForcedNew())), TuplesKt.m122991a(OTVendorUtils.CONSENT_TYPE, m204455j(file)), TuplesKt.m122991a("filename", file.getName()), TuplesKt.m122991a("thread", Thread.currentThread().getName()));
    }

    /* renamed from: i */
    public final Map<String, Object> m204454i(File file, AbstractC65347g deletionReason, int numPendingBatches) {
        Long lM204452g = m204452g(file, this.internalLogger);
        if (lM204452g == null) {
            return null;
        }
        long jMo73368b = this.dateTimeProvider.mo73368b() - lM204452g.longValue();
        if (jMo73368b < 0) {
            return null;
        }
        Pair pairM122991a = TuplesKt.m122991a("track", this.trackName);
        Pair pairM122991a2 = TuplesKt.m122991a("metric_type", "batch deleted");
        Pair pairM122991a3 = TuplesKt.m122991a("batch_age", Long.valueOf(jMo73368b));
        DataUploadConfiguration dataUploadConfiguration = this.uploadConfiguration;
        Pair pairM122991a4 = TuplesKt.m122991a("min", dataUploadConfiguration != null ? Long.valueOf(dataUploadConfiguration.getMinDelayMs()) : null);
        DataUploadConfiguration dataUploadConfiguration2 = this.uploadConfiguration;
        return C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("uploader_delay", C41077t.m123594n(pairM122991a4, TuplesKt.m122991a("max", dataUploadConfiguration2 != null ? Long.valueOf(dataUploadConfiguration2.getMaxDelayMs()) : null))), TuplesKt.m122991a("uploader_window", Long.valueOf(this.filePersistenceConfig.getRecentDelayMs())), TuplesKt.m122991a("batch_removal_reason", deletionReason.toString()), TuplesKt.m122991a("in_background", Boolean.valueOf(this.isInBackground.get())), TuplesKt.m122991a(OTVendorUtils.CONSENT_TYPE, m204455j(file)), TuplesKt.m122991a("filename", file.getName()), TuplesKt.m122991a("pending_batches", Integer.valueOf(numPendingBatches)), TuplesKt.m122991a("thread", Thread.currentThread().getName()));
    }

    /* renamed from: j */
    public final String m204455j(File file) {
        File parentFile = file.getParentFile();
        String name = parentFile != null ? parentFile.getName() : null;
        if (name == null) {
            return null;
        }
        C82663f.Companion companion = C82663f.INSTANCE;
        if (companion.m261135b().m130253h(name)) {
            String string = EnumC85379a.PENDING.toString();
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = string.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        if (!companion.m261134a().m130253h(name)) {
            return null;
        }
        String string2 = EnumC85379a.GRANTED.toString();
        Locale US2 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US2, "US");
        String lowerCase2 = string2.toLowerCase(US2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    /* renamed from: k */
    public final String m204456k(String featureName) {
        switch (featureName.hashCode()) {
            case -1067396926:
                if (featureName.equals("tracing")) {
                    return Extensions.KEY_TRACE;
                }
                return null;
            case 113290:
                if (featureName.equals("rum")) {
                    return "rum";
                }
                return null;
            case 3327407:
                if (featureName.equals("logs")) {
                    return "logs";
                }
                return null;
            case 456014590:
                if (featureName.equals("session-replay")) {
                    return "sr";
                }
                return null;
            case 2144122390:
                if (featureName.equals("session-replay-resources")) {
                    return "sr-resources";
                }
                return null;
            default:
                return null;
        }
    }

    @Override // pf0.C59974b.a
    /* renamed from: a */
    public void mo187354a() {
    }

    @Override // pf0.C59974b.a
    /* renamed from: b */
    public void mo187355b() {
    }
}
