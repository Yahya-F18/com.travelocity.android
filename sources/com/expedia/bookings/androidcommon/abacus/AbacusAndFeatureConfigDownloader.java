package com.expedia.bookings.androidcommon.abacus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbacusAndFeatureConfigDownloader.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\b\u0010\u0002\u001a\u00020\u0003H&J(\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader;", "", "downloadTestBucketingWithLongTimeoutToResetDebugSettings", "", "downloadTestBucketingWithShortTimeout", "completion", "Lkotlin/Function0;", "timeoutHandler", "reloadAbacusTestsIfAvailable", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AbacusAndFeatureConfigDownloader {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: AbacusAndFeatureConfigDownloader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void downloadTestBucketingWithShortTimeout$default(AbacusAndFeatureConfigDownloader abacusAndFeatureConfigDownloader, Function0 function0, Function0 function02, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadTestBucketingWithShortTimeout");
            }
            if ((i14 & 2) != 0) {
                function02 = null;
            }
            abacusAndFeatureConfigDownloader.downloadTestBucketingWithShortTimeout(function0, function02);
        }
    }

    static int getABACUS_DOWNLOAD_SUCCEED() {
        return INSTANCE.getABACUS_DOWNLOAD_SUCCEED();
    }

    void downloadTestBucketingWithLongTimeoutToResetDebugSettings();

    void downloadTestBucketingWithShortTimeout(@NotNull Function0<Unit> completion, Function0<Unit> timeoutHandler);

    void reloadAbacusTestsIfAvailable();

    /* compiled from: AbacusAndFeatureConfigDownloader.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/abacus/AbacusAndFeatureConfigDownloader$Companion;", "", "<init>", "()V", "ABACUS_DOWNLOAD_SUCCEED", "", "getABACUS_DOWNLOAD_SUCCEED$annotations", "getABACUS_DOWNLOAD_SUCCEED", "()I", "ABACUS_DOWNLOAD_ERROR", "getABACUS_DOWNLOAD_ERROR", "ABACUS_DOWNLOAD_TIMEOUT", "getABACUS_DOWNLOAD_TIMEOUT", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private static final int ABACUS_DOWNLOAD_SUCCEED = 0;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int ABACUS_DOWNLOAD_ERROR = 1;
        private static final int ABACUS_DOWNLOAD_TIMEOUT = 2;

        private Companion() {
        }

        public final int getABACUS_DOWNLOAD_ERROR() {
            return ABACUS_DOWNLOAD_ERROR;
        }

        public final int getABACUS_DOWNLOAD_SUCCEED() {
            return ABACUS_DOWNLOAD_SUCCEED;
        }

        public final int getABACUS_DOWNLOAD_TIMEOUT() {
            return ABACUS_DOWNLOAD_TIMEOUT;
        }

        @JvmStatic
        public static /* synthetic */ void getABACUS_DOWNLOAD_SUCCEED$annotations() {
        }
    }
}
