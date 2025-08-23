package uf0;

import bf0.InterfaceC6448a;
import bg0.InterfaceC6504a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ff0.InterfaceC27077b;
import gg0.C29924b;
import hg0.EnumC32068a;
import hg0.EnumC32070c;
import hg0.InterfaceC32069b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;
import rf0.C65343c;
import rf0.InterfaceC65345e;
import wf0.C79365b;
import wf0.C79366c;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79367d;
import wf0.InterfaceC79370g;
import yf0.InterfaceC85329c;
import yg0.EnumC85379a;

/* compiled from: ConsentAwareStorage.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000 _2\u00020\u00012\u00020\u0002:\u00022.Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010$\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0017¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0017¢\u0006\u0004\b'\u0010(J'\u0010.\u001a\u00020\"2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u001eH\u0017¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\"2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b4\u00105J\u001f\u00109\u001a\u00020\"2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020+H\u0003¢\u0006\u0004\b9\u0010:J)\u0010>\u001a\u00020\"2\u0006\u0010<\u001a\u00020;2\b\u0010=\u001a\u0004\u0018\u00010;2\u0006\u00108\u001a\u00020+H\u0003¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\"2\u0006\u0010<\u001a\u00020;2\u0006\u00108\u001a\u00020+H\u0003¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\"2\u0006\u0010B\u001a\u00020;H\u0003¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010ER\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010F\u001a\u0004\bG\u00105R\u001a\u0010\u0007\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010F\u001a\u0004\bH\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010IR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010LR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010MR\u001a\u0010\u0011\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010QR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010RR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u0002060W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006`"}, m122960d2 = {"Luf0/h;", "Luf0/o;", "Luf0/f;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lwf0/d;", "grantedOrchestrator", "pendingOrchestrator", "Lyf0/c;", "batchEventsReaderWriter", "Lwf0/g;", "batchMetadataReaderWriter", "Lwf0/c;", "fileMover", "Lbf0/a;", "internalLogger", "Lwf0/e;", "filePersistenceConfig", "Lrf0/e;", "metricsDispatcher", "Lbg0/a;", "consentProvider", "", "featureName", "Lrf0/c;", "benchmarkUploads", "<init>", "(Ljava/util/concurrent/ExecutorService;Lwf0/d;Lwf0/d;Lyf0/c;Lwf0/g;Lwf0/c;Lbf0/a;Lwf0/e;Lrf0/e;Lbg0/a;Ljava/lang/String;Lrf0/c;)V", "Lcf0/a;", "datadogContext", "", "forceNewBatch", "Lkotlin/Function1;", "Lff0/b;", "", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/a;ZLkotlin/jvm/functions/Function1;)V", "Luf0/d;", "d", "()Luf0/d;", "Luf0/e;", "batchId", "Lrf0/g;", "removalReason", "deleteBatch", "b", "(Luf0/e;Lrf0/g;Z)V", "", "bytes", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "j", "()Lwf0/d;", "Luf0/h$a;", "batch", "reason", "g", "(Luf0/h$a;Lrf0/g;)V", "Ljava/io/File;", "batchFile", "metaFile", PhoneLaunchActivity.TAG, "(Ljava/io/File;Ljava/io/File;Lrf0/g;)V", "h", "(Ljava/io/File;Lrf0/g;)V", "metadataFile", "i", "(Ljava/io/File;)V", "Ljava/util/concurrent/ExecutorService;", "Lwf0/d;", "getGrantedOrchestrator$dd_sdk_android_core_release", "getPendingOrchestrator$dd_sdk_android_core_release", "Lyf0/c;", "e", "Lwf0/g;", "Lwf0/c;", "Lbf0/a;", "Lwf0/e;", "getFilePersistenceConfig$dd_sdk_android_core_release", "()Lwf0/e;", "Lrf0/e;", "Lbg0/a;", "k", "Ljava/lang/String;", "l", "Lrf0/c;", "", "m", "Ljava/util/Set;", "lockedBatches", "", "n", "Ljava/lang/Object;", "writeLock", "o", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uf0.h */
/* loaded from: classes17.dex */
public final class C75583h implements InterfaceC75590o, InterfaceC75581f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService executorService;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79367d grantedOrchestrator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79367d pendingOrchestrator;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC85329c batchEventsReaderWriter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79370g batchMetadataReaderWriter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C79366c fileMover;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final FilePersistenceConfig filePersistenceConfig;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65345e metricsDispatcher;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6504a consentProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C65343c benchmarkUploads;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Set<Batch> lockedBatches;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Object writeLock;

    /* compiled from: ConsentAwareStorage.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Luf0/h$a;", "", "Ljava/io/File;", "file", "metaFile", "<init>", "(Ljava/io/File;Ljava/io/File;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/io/File;", "()Ljava/io/File;", "b", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.h$a, reason: from toString */
    public static final /* data */ class Batch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File file;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final File metaFile;

        public Batch(@NotNull File file, File file2) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
            this.metaFile = file2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* renamed from: b, reason: from getter */
        public final File getMetaFile() {
            return this.metaFile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Batch)) {
                return false;
            }
            Batch batch = (Batch) other;
            return Intrinsics.m123810e(this.file, batch.file) && Intrinsics.m123810e(this.metaFile, batch.metaFile);
        }

        public int hashCode() {
            int iHashCode = this.file.hashCode() * 31;
            File file = this.metaFile;
            return iHashCode + (file == null ? 0 : file.hashCode());
        }

        @NotNull
        public String toString() {
            return "Batch(file=" + this.file + ", metaFile=" + this.metaFile + ")";
        }
    }

    /* compiled from: ConsentAwareStorage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.h$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f306223a;

        static {
            int[] iArr = new int[EnumC85379a.values().length];
            try {
                iArr[EnumC85379a.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC85379a.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC85379a.NOT_GRANTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f306223a = iArr;
        }
    }

    /* compiled from: ConsentAwareStorage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.h$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f306224d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file) {
            super(0);
            this.f306224d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to delete file: %s", Arrays.copyOf(new Object[]{this.f306224d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: ConsentAwareStorage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.h$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f306225d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(File file) {
            super(0);
            this.f306225d = file;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Unable to delete file: %s", Arrays.copyOf(new Object[]{this.f306225d.getPath()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C75583h(@NotNull ExecutorService executorService, @NotNull InterfaceC79367d grantedOrchestrator, @NotNull InterfaceC79367d pendingOrchestrator, @NotNull InterfaceC85329c batchEventsReaderWriter, @NotNull InterfaceC79370g batchMetadataReaderWriter, @NotNull C79366c fileMover, @NotNull InterfaceC6448a internalLogger, @NotNull FilePersistenceConfig filePersistenceConfig, @NotNull InterfaceC65345e metricsDispatcher, @NotNull InterfaceC6504a consentProvider, @NotNull String featureName, @NotNull C65343c benchmarkUploads) {
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(grantedOrchestrator, "grantedOrchestrator");
        Intrinsics.checkNotNullParameter(pendingOrchestrator, "pendingOrchestrator");
        Intrinsics.checkNotNullParameter(batchEventsReaderWriter, "batchEventsReaderWriter");
        Intrinsics.checkNotNullParameter(batchMetadataReaderWriter, "batchMetadataReaderWriter");
        Intrinsics.checkNotNullParameter(fileMover, "fileMover");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(filePersistenceConfig, "filePersistenceConfig");
        Intrinsics.checkNotNullParameter(metricsDispatcher, "metricsDispatcher");
        Intrinsics.checkNotNullParameter(consentProvider, "consentProvider");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(benchmarkUploads, "benchmarkUploads");
        this.executorService = executorService;
        this.grantedOrchestrator = grantedOrchestrator;
        this.pendingOrchestrator = pendingOrchestrator;
        this.batchEventsReaderWriter = batchEventsReaderWriter;
        this.batchMetadataReaderWriter = batchMetadataReaderWriter;
        this.fileMover = fileMover;
        this.internalLogger = internalLogger;
        this.filePersistenceConfig = filePersistenceConfig;
        this.metricsDispatcher = metricsDispatcher;
        this.consentProvider = consentProvider;
        this.featureName = featureName;
        this.benchmarkUploads = benchmarkUploads;
        this.lockedBatches = new LinkedHashSet();
        this.writeLock = new Object();
    }

    /* renamed from: k */
    public static final void m236862k(C75583h this$0, Function1 callback, InterfaceC32069b interfaceC32069b, boolean z14) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        InterfaceC79367d interfaceC79367dM236867j = this$0.m236867j();
        if (interfaceC79367dM236867j == null) {
            callback.invoke(new C75588m());
            if (interfaceC32069b != null) {
                interfaceC32069b.mo94953a(false);
                return;
            }
            return;
        }
        synchronized (this$0.writeLock) {
            try {
                File fileMo250208c = interfaceC79367dM236867j.mo250208c(z14);
                callback.invoke(fileMo250208c == null ? new C75588m() : new C75586k(fileMo250208c, fileMo250208c != null ? interfaceC79367dM236867j.mo250207b(fileMo250208c) : null, this$0.batchEventsReaderWriter, this$0.batchMetadataReaderWriter, this$0.filePersistenceConfig, this$0, this$0.internalLogger));
                if (interfaceC32069b != null) {
                    interfaceC32069b.mo94953a(!(r10 instanceof C75588m));
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // uf0.InterfaceC75581f
    /* renamed from: a */
    public void mo236860a(long bytes) {
        this.benchmarkUploads.m204460d(this.featureName, bytes);
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: b */
    public void mo236840b(@NotNull BatchId batchId, @NotNull AbstractC65347g removalReason, boolean deleteBatch) {
        Object next;
        Batch batch;
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        Intrinsics.checkNotNullParameter(removalReason, "removalReason");
        synchronized (this.lockedBatches) {
            try {
                Iterator<T> it = this.lockedBatches.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (batchId.m236856b(((Batch) next).getFile())) {
                            break;
                        }
                    }
                }
                batch = (Batch) next;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (batch == null) {
            return;
        }
        if (deleteBatch) {
            m236864g(batch, removalReason);
        }
        synchronized (this.lockedBatches) {
            this.lockedBatches.remove(batch);
        }
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: c */
    public void mo236841c(@NotNull DatadogContext datadogContext, final boolean forceNewBatch, @NotNull final Function1<? super InterfaceC27077b, Unit> callback) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC6448a interfaceC6448a = this.internalLogger;
        String name = C75583h.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "ConsentAwareStorage::class.java.name");
        final InterfaceC32069b interfaceC32069bMo28021c = interfaceC6448a.mo28021c(name, EnumC32070c.MethodCalled, EnumC32068a.RARE.getRate(), "writeCurrentBatch[" + this.featureName + "]");
        C29924b.m89288a(this.executorService, "Data write", this.internalLogger, new Runnable() { // from class: uf0.g
            @Override // java.lang.Runnable
            public final void run() {
                C75583h.m236862k(this.f306202d, callback, interfaceC32069bMo28021c, forceNewBatch);
            }
        });
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: d */
    public BatchData mo236842d() {
        synchronized (this.lockedBatches) {
            try {
                InterfaceC79367d interfaceC79367d = this.grantedOrchestrator;
                Set<Batch> set = this.lockedBatches;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(set, 10));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Batch) it.next()).getFile());
                }
                File fileMo250211g = interfaceC79367d.mo250211g(CollectionsKt.m123362v1(arrayList));
                byte[] bArrMo250170a = null;
                if (fileMo250211g == null) {
                    return null;
                }
                File fileMo250207b = this.grantedOrchestrator.mo250207b(fileMo250211g);
                this.lockedBatches.add(new Batch(fileMo250211g, fileMo250207b));
                Pair pairM122991a = TuplesKt.m122991a(fileMo250211g, fileMo250207b);
                File file = (File) pairM122991a.m122967a();
                File file2 = (File) pairM122991a.m122968b();
                BatchId batchIdM236859c = BatchId.INSTANCE.m236859c(file);
                if (file2 != null && C79365b.m250177d(file2, this.internalLogger)) {
                    bArrMo250170a = this.batchMetadataReaderWriter.mo250170a(file2);
                }
                return new BatchData(batchIdM236859c, this.batchEventsReaderWriter.mo268142a(file), bArrMo250170a);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public final void m236863f(File batchFile, File metaFile, AbstractC65347g reason) {
        m236865h(batchFile, reason);
        if (metaFile == null || !C79365b.m250177d(metaFile, this.internalLogger)) {
            return;
        }
        m236866i(metaFile);
    }

    /* renamed from: g */
    public final void m236864g(Batch batch, AbstractC65347g reason) {
        m236863f(batch.getFile(), batch.getMetaFile(), reason);
    }

    /* renamed from: h */
    public final void m236865h(File batchFile, AbstractC65347g reason) {
        long jM250179f = C79365b.m250179f(batchFile, this.internalLogger);
        if (!this.fileMover.m250203a(batchFile)) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, new d(batchFile), null, false, null, 56, null);
            return;
        }
        this.metricsDispatcher.mo204450c(batchFile, reason, this.grantedOrchestrator.mo250209d());
        if (!Intrinsics.m123810e(reason, new AbstractC65347g.a(202)) || jM250179f <= 0) {
            return;
        }
        this.benchmarkUploads.m204458b(this.featureName, jM250179f);
    }

    /* renamed from: i */
    public final void m236866i(File metadataFile) {
        if (this.fileMover.m250203a(metadataFile)) {
            return;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, new e(metadataFile), null, false, null, 56, null);
    }

    /* renamed from: j */
    public final InterfaceC79367d m236867j() {
        int i14 = c.f306223a[this.consentProvider.getCom.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.CONSENT_TYPE java.lang.String().ordinal()];
        if (i14 == 1) {
            return this.grantedOrchestrator;
        }
        if (i14 == 2) {
            return this.pendingOrchestrator;
        }
        if (i14 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ C75583h(ExecutorService executorService, InterfaceC79367d interfaceC79367d, InterfaceC79367d interfaceC79367d2, InterfaceC85329c interfaceC85329c, InterfaceC79370g interfaceC79370g, C79366c c79366c, InterfaceC6448a interfaceC6448a, FilePersistenceConfig filePersistenceConfig, InterfaceC65345e interfaceC65345e, InterfaceC6504a interfaceC6504a, String str, C65343c c65343c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(executorService, interfaceC79367d, interfaceC79367d2, interfaceC85329c, interfaceC79370g, c79366c, interfaceC6448a, filePersistenceConfig, interfaceC65345e, interfaceC6504a, str, (i14 & 2048) != 0 ? new C65343c(null, 1, null) : c65343c);
    }
}
