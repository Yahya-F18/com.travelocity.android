package xf0;

import bf0.InterfaceC6448a;
import bg0.InterfaceC6504a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import rf0.InterfaceC65345e;
import wf0.C79366c;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79367d;
import yf0.C85327a;
import yg0.EnumC85379a;

/* compiled from: FeatureFileOrchestrator.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u000e\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lxf0/f;", "Lxf0/c;", "Lbg0/a;", "consentProvider", "Lwf0/d;", "pendingOrchestrator", "grantedOrchestrator", "Lxf0/e;", "Lyg0/a;", "dataMigrator", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lbf0/a;", "internalLogger", "<init>", "(Lbg0/a;Lwf0/d;Lwf0/d;Lxf0/e;Ljava/util/concurrent/ExecutorService;Lbf0/a;)V", "Ljava/io/File;", "storageDir", "", "featureName", "Lwf0/e;", "filePersistenceConfig", "Lrf0/e;", "metricsDispatcher", "(Lbg0/a;Ljava/io/File;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;Lwf0/e;Lbf0/a;Lrf0/e;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xf0.f */
/* loaded from: classes17.dex */
public final class C82663f extends C82660c {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    @NotNull
    public static final Regex f341291j = new Regex("([a-z]+-)+v[0-9]+");

    /* renamed from: k */
    @NotNull
    public static final Regex f341292k = new Regex("([a-z]+-)+pending-v[0-9]+");

    /* compiled from: FeatureFileOrchestrator.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxf0/f$a;", "", "<init>", "()V", "Lkotlin/text/Regex;", "IS_GRANTED_DIR_REG_EX", "Lkotlin/text/Regex;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/text/Regex;", "IS_PENDING_DIR_REG_EX", "b", "", "BASE_DIR_NAME_REG_EX", "Ljava/lang/String;", "GRANTED_DIR", "PENDING_DIR", "", "VERSION", "I", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xf0.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Regex m261134a() {
            return C82663f.f341291j;
        }

        @NotNull
        /* renamed from: b */
        public final Regex m261135b() {
            return C82663f.f341292k;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C82663f(@NotNull InterfaceC6504a consentProvider, @NotNull InterfaceC79367d pendingOrchestrator, @NotNull InterfaceC79367d grantedOrchestrator, @NotNull InterfaceC82662e<EnumC85379a> dataMigrator, @NotNull ExecutorService executorService, @NotNull InterfaceC6448a internalLogger) {
        super(consentProvider, pendingOrchestrator, grantedOrchestrator, dataMigrator, executorService, internalLogger);
        Intrinsics.checkNotNullParameter(consentProvider, "consentProvider");
        Intrinsics.checkNotNullParameter(pendingOrchestrator, "pendingOrchestrator");
        Intrinsics.checkNotNullParameter(grantedOrchestrator, "grantedOrchestrator");
        Intrinsics.checkNotNullParameter(dataMigrator, "dataMigrator");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
    }

    public C82663f(@NotNull InterfaceC6504a consentProvider, @NotNull File storageDir, @NotNull String featureName, @NotNull ExecutorService executorService, @NotNull FilePersistenceConfig filePersistenceConfig, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC65345e metricsDispatcher) {
        Intrinsics.checkNotNullParameter(consentProvider, "consentProvider");
        Intrinsics.checkNotNullParameter(storageDir, "storageDir");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(filePersistenceConfig, "filePersistenceConfig");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(metricsDispatcher, "metricsDispatcher");
        Locale locale = Locale.US;
        String str = String.format(locale, "%s-pending-v2", Arrays.copyOf(new Object[]{featureName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        C85327a c85327a = new C85327a(new File(storageDir, str), filePersistenceConfig, internalLogger, metricsDispatcher, null, 16, null);
        String str2 = String.format(locale, "%s-v2", Arrays.copyOf(new Object[]{featureName}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this(consentProvider, c85327a, new C85327a(new File(storageDir, str2), filePersistenceConfig, internalLogger, metricsDispatcher, null, 16, null), new C82658a(new C79366c(internalLogger), internalLogger), executorService, internalLogger);
    }
}
