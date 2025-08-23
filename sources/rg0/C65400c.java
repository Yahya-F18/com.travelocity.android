package rg0;

import bf0.InterfaceC6448a;
import cf0.NetworkInfo;
import cf0.UserInfo;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import gg0.C29924b;
import gu3.C30752e;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import rg0.InterfaceC65401d;
import uf0.InterfaceC75585j;
import wf0.C79365b;
import wf0.InterfaceC79369f;

/* compiled from: DatadogNdkCrashHandler.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b.\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000 42\u00020\u0001:\u0001 B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\"\u0010\u001bJ'\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010#\u001a\u00020\u00022\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0003¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b(\u0010\u001bJG\u0010-\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\u00142\b\u0010+\u001a\u0004\u0018\u00010\f2\b\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b-\u0010.J-\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007002\b\u0010/\u001a\u0004\u0018\u00010\u00142\u0006\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u00102J/\u00104\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0014H\u0003¢\u0006\u0004\b4\u00105JO\u00107\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u00072\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007002\u0006\u0010)\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\n2\b\u0010+\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0019H\u0002¢\u0006\u0004\b9\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010:R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010;R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010>R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010?R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010@R\u001a\u0010\u0016\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bD\u0010FR$\u0010/\u001a\u0004\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010+\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010,\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010^\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010e\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010h\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010`\u001a\u0004\bf\u0010b\"\u0004\bg\u0010d¨\u0006i"}, m122960d2 = {"Lrg0/c;", "Lrg0/d;", "Ljava/io/File;", "storageDir", "Ljava/util/concurrent/ExecutorService;", "dataPersistenceExecutorService", "Luf0/j;", "", "Lrg0/e;", "ndkCrashLogDeserializer", "Lcf0/d;", "networkInfoDeserializer", "Lcf0/g;", "userInfoDeserializer", "Lbf0/a;", "internalLogger", "Lwf0/f;", "", "envFileReader", "Lkotlin/Function0;", "Lcom/google/gson/m;", "lastRumViewEventProvider", "nativeCrashSourceType", "<init>", "(Ljava/io/File;Ljava/util/concurrent/ExecutorService;Luf0/j;Luf0/j;Luf0/j;Lbf0/a;Lwf0/f;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "", "b", "()V", "Ldf0/e;", "sdkCore", "Lrg0/d$a;", "reportTarget", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;Lrg0/d$a;)V", "m", "file", "fileReader", "n", "(Ljava/io/File;Lwf0/f;)Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "ndkCrashLog", "lastViewEvent", "lastUserInfo", "lastNetworkInfo", "k", "(Ldf0/e;Lrg0/e;Lcom/google/gson/m;Lcf0/g;Lcf0/d;Lrg0/d$a;)V", "lastRumViewEvent", "", "h", "(Lcom/google/gson/m;Lrg0/e;)Ljava/util/Map;", "errorLogMessage", "p", "(Ldf0/e;Ljava/lang/String;Lrg0/e;Lcom/google/gson/m;)V", "logAttributes", "o", "(Ldf0/e;Ljava/lang/String;Ljava/util/Map;Lrg0/e;Lcf0/d;Lcf0/g;)V", "g", "Ljava/util/concurrent/ExecutorService;", "Luf0/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lbf0/a;", "Lwf0/f;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "getNativeCrashSourceType$dd_sdk_android_core_release", "()Ljava/lang/String;", "i", "Ljava/io/File;", "()Ljava/io/File;", "ndkCrashDataDirectory", "j", "Lcom/google/gson/m;", "getLastRumViewEvent$dd_sdk_android_core_release", "()Lcom/google/gson/m;", "setLastRumViewEvent$dd_sdk_android_core_release", "(Lcom/google/gson/m;)V", "Lcf0/g;", "getLastUserInfo$dd_sdk_android_core_release", "()Lcf0/g;", "setLastUserInfo$dd_sdk_android_core_release", "(Lcf0/g;)V", "l", "Lcf0/d;", "getLastNetworkInfo$dd_sdk_android_core_release", "()Lcf0/d;", "setLastNetworkInfo$dd_sdk_android_core_release", "(Lcf0/d;)V", "Lrg0/e;", "getLastNdkCrashLog$dd_sdk_android_core_release", "()Lrg0/e;", "setLastNdkCrashLog$dd_sdk_android_core_release", "(Lrg0/e;)V", "lastNdkCrashLog", "", "Z", "getProcessedForLogs$dd_sdk_android_core_release", "()Z", "setProcessedForLogs$dd_sdk_android_core_release", "(Z)V", "processedForLogs", "getProcessedForRum$dd_sdk_android_core_release", "setProcessedForRum$dd_sdk_android_core_release", "processedForRum", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rg0.c */
/* loaded from: classes17.dex */
public final class C65400c implements InterfaceC65401d {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService dataPersistenceExecutorService;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75585j<String, NdkCrashLog> ndkCrashLogDeserializer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75585j<String, NetworkInfo> networkInfoDeserializer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75585j<String, UserInfo> userInfoDeserializer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79369f<byte[]> envFileReader;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<C19435m> lastRumViewEventProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String nativeCrashSourceType;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final File ndkCrashDataDirectory;

    /* renamed from: j, reason: from kotlin metadata */
    public C19435m lastRumViewEvent;

    /* renamed from: k, reason: from kotlin metadata */
    public UserInfo lastUserInfo;

    /* renamed from: l, reason: from kotlin metadata */
    public NetworkInfo lastNetworkInfo;

    /* renamed from: m, reason: from kotlin metadata */
    public NdkCrashLog lastNdkCrashLog;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean processedForLogs;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean processedForRum;

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001e\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, m122960d2 = {"Lrg0/c$a;", "", "<init>", "()V", "Ljava/io/File;", "storageDir", "d", "(Ljava/io/File;)Ljava/io/File;", "g", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "", "CRASH_DATA_FILE_NAME", "Ljava/lang/String;", "ERROR_READ_NDK_DIR", "INFO_LOGS_FEATURE_NOT_REGISTERED", "INFO_RUM_FEATURE_NOT_REGISTERED", "LOGGER_NAME", "LOG_CRASH_MSG", "NDK_CRASH_REPORTS_FOLDER_NAME", "NDK_CRASH_REPORTS_PENDING_FOLDER_NAME", "NETWORK_INFO_FILE_NAME", "RUM_VIEW_EVENT_FILE_NAME", "", "STORAGE_VERSION", "I", "USER_INFO_FILE_NAME", "WARN_CANNOT_READ_VIEW_INFO_DATA", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: b */
        public final File m204615b(@NotNull File storageDir) {
            Intrinsics.checkNotNullParameter(storageDir, "storageDir");
            return new File(m204618e(storageDir), "network_information");
        }

        @NotNull
        /* renamed from: c */
        public final File m204616c(@NotNull File storageDir) {
            Intrinsics.checkNotNullParameter(storageDir, "storageDir");
            return new File(m204618e(storageDir), "user_information");
        }

        @Deprecated
        @NotNull
        /* renamed from: d */
        public final File m204617d(@NotNull File storageDir) {
            Intrinsics.checkNotNullParameter(storageDir, "storageDir");
            return new File(m204618e(storageDir), "last_view_event");
        }

        /* renamed from: e */
        public final File m204618e(File storageDir) {
            return new File(storageDir, "ndk_crash_reports_v2");
        }

        /* renamed from: f */
        public final File m204619f(File storageDir) {
            return new File(storageDir, "ndk_crash_reports_intermediary_v2");
        }

        @NotNull
        /* renamed from: g */
        public final File m204620g(@NotNull File storageDir) {
            Intrinsics.checkNotNullParameter(storageDir, "storageDir");
            return new File(m204619f(storageDir), "network_information");
        }

        @NotNull
        /* renamed from: h */
        public final File m204621h(@NotNull File storageDir) {
            Intrinsics.checkNotNullParameter(storageDir, "storageDir");
            return new File(m204619f(storageDir), "user_information");
        }

        public Companion() {
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f262100a;

        static {
            int[] iArr = new int[InterfaceC65401d.a.values().length];
            try {
                iArr[InterfaceC65401d.a.RUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC65401d.a.LOGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f262100a = iArr;
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$c */
    public static final class c extends Lambda implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to clear the NDK crash report file: " + C65400c.this.getNdkCrashDataDirectory().getAbsolutePath();
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f262102d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot read application, session, view IDs data from view event.";
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00000\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "property", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: rg0.c$e */
    public static final class e extends Lambda implements Function1<String, String> {

        /* renamed from: d */
        public final /* synthetic */ C19435m f262103d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C19435m c19435m) {
            super(1);
            this.f262103d = c19435m;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull String property) {
            Intrinsics.checkNotNullParameter(property, "property");
            return this.f262103d.m53967F(property).m53968G("id").mo53949o();
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final f f262104d = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error while trying to read the NDK crash directory";
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ File f262105d;

        /* renamed from: e */
        public final /* synthetic */ String f262106e;

        /* renamed from: f */
        public final /* synthetic */ byte[] f262107f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(File file, String str, byte[] bArr) {
            super(0);
            this.f262105d = file;
            this.f262106e = str;
            this.f262107f = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Decoded file (" + this.f262105d.getName() + ") content contains NULL character, file content={" + this.f262106e + "}, raw_bytes=" + ArraysKt___ArraysKt.m123283u0(this.f262107f, ",", null, null, 0, null, null, 62, null);
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final h f262108d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Logs feature is not registered, won't report NDK crash info as log.";
        }
    }

    /* compiled from: DatadogNdkCrashHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rg0.c$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f262109d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "RUM feature is not registered, won't report NDK crash info as RUM error.";
        }
    }

    public C65400c(@NotNull File storageDir, @NotNull ExecutorService dataPersistenceExecutorService, @NotNull InterfaceC75585j<String, NdkCrashLog> ndkCrashLogDeserializer, @NotNull InterfaceC75585j<String, NetworkInfo> networkInfoDeserializer, @NotNull InterfaceC75585j<String, UserInfo> userInfoDeserializer, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC79369f<byte[]> envFileReader, @NotNull Function0<C19435m> lastRumViewEventProvider, @NotNull String nativeCrashSourceType) {
        Intrinsics.checkNotNullParameter(storageDir, "storageDir");
        Intrinsics.checkNotNullParameter(dataPersistenceExecutorService, "dataPersistenceExecutorService");
        Intrinsics.checkNotNullParameter(ndkCrashLogDeserializer, "ndkCrashLogDeserializer");
        Intrinsics.checkNotNullParameter(networkInfoDeserializer, "networkInfoDeserializer");
        Intrinsics.checkNotNullParameter(userInfoDeserializer, "userInfoDeserializer");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(envFileReader, "envFileReader");
        Intrinsics.checkNotNullParameter(lastRumViewEventProvider, "lastRumViewEventProvider");
        Intrinsics.checkNotNullParameter(nativeCrashSourceType, "nativeCrashSourceType");
        this.dataPersistenceExecutorService = dataPersistenceExecutorService;
        this.ndkCrashLogDeserializer = ndkCrashLogDeserializer;
        this.networkInfoDeserializer = networkInfoDeserializer;
        this.userInfoDeserializer = userInfoDeserializer;
        this.internalLogger = internalLogger;
        this.envFileReader = envFileReader;
        this.lastRumViewEventProvider = lastRumViewEventProvider;
        this.nativeCrashSourceType = nativeCrashSourceType;
        this.ndkCrashDataDirectory = INSTANCE.m204618e(storageDir);
    }

    /* renamed from: j */
    public static final void m204600j(C65400c this$0, InterfaceC21725e sdkCore, InterfaceC65401d.a reportTarget) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(sdkCore, "$sdkCore");
        Intrinsics.checkNotNullParameter(reportTarget, "$reportTarget");
        this$0.m204604e(sdkCore, reportTarget);
    }

    /* renamed from: l */
    public static final void m204601l(C65400c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m204610m();
    }

    @Override // rg0.InterfaceC65401d
    /* renamed from: a */
    public void mo204602a(@NotNull final InterfaceC21725e sdkCore, @NotNull final InterfaceC65401d.a reportTarget) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(reportTarget, "reportTarget");
        C29924b.m89288a(this.dataPersistenceExecutorService, "NDK crash report ", this.internalLogger, new Runnable() { // from class: rg0.a
            @Override // java.lang.Runnable
            public final void run() {
                C65400c.m204600j(this.f262080d, sdkCore, reportTarget);
            }
        });
    }

    @Override // rg0.InterfaceC65401d
    /* renamed from: b */
    public void mo204603b() {
        C29924b.m89288a(this.dataPersistenceExecutorService, "NDK crash check", this.internalLogger, new Runnable() { // from class: rg0.b
            @Override // java.lang.Runnable
            public final void run() {
                C65400c.m204601l(this.f262083d);
            }
        });
    }

    /* renamed from: e */
    public final void m204604e(InterfaceC21725e sdkCore, InterfaceC65401d.a reportTarget) {
        C65400c c65400c;
        InterfaceC65401d.a aVar;
        NdkCrashLog ndkCrashLog = this.lastNdkCrashLog;
        if (ndkCrashLog != null) {
            c65400c = this;
            aVar = reportTarget;
            c65400c.m204609k(sdkCore, ndkCrashLog, this.lastRumViewEvent, this.lastUserInfo, this.lastNetworkInfo, aVar);
        } else {
            c65400c = this;
            aVar = reportTarget;
        }
        int i14 = b.f262100a[aVar.ordinal()];
        if (i14 == 1) {
            c65400c.processedForRum = true;
        } else if (i14 == 2) {
            c65400c.processedForLogs = true;
        }
        if (c65400c.processedForRum && c65400c.processedForLogs) {
            c65400c.m204605f();
        }
    }

    /* renamed from: f */
    public final void m204605f() {
        this.lastRumViewEvent = null;
        this.lastNetworkInfo = null;
        this.lastUserInfo = null;
        this.lastNdkCrashLog = null;
    }

    /* renamed from: g */
    public final void m204606g() {
        if (C79365b.m250177d(this.ndkCrashDataDirectory, this.internalLogger)) {
            try {
                File[] fileArrM250180g = C79365b.m250180g(this.ndkCrashDataDirectory, this.internalLogger);
                if (fileArrM250180g != null) {
                    for (File file : fileArrM250180g) {
                        C30752e.m91803o(file);
                    }
                }
            } catch (Throwable th4) {
                InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new c(), th4, false, null, 48, null);
            }
        }
    }

    /* renamed from: h */
    public final Map<String, String> m204607h(C19435m lastRumViewEvent, NdkCrashLog ndkCrashLog) {
        Triple triple;
        if (lastRumViewEvent == null) {
            return C41077t.m123594n(TuplesKt.m122991a("error.stack", ndkCrashLog.getStacktrace()), TuplesKt.m122991a("error.source_type", this.nativeCrashSourceType));
        }
        try {
            e eVar = new e(lastRumViewEvent);
            triple = new Triple(eVar.invoke("application"), eVar.invoke("session"), eVar.invoke("view"));
        } catch (Exception e14) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, d.f262102d, e14, false, null, 48, null);
            triple = new Triple(null, null, null);
        }
        String str = (String) triple.m122985a();
        String str2 = (String) triple.m122986b();
        String str3 = (String) triple.m122987c();
        return (str == null || str2 == null || str3 == null) ? C41077t.m123594n(TuplesKt.m122991a("error.stack", ndkCrashLog.getStacktrace()), TuplesKt.m122991a("error.source_type", this.nativeCrashSourceType)) : C41077t.m123594n(TuplesKt.m122991a("session_id", str2), TuplesKt.m122991a("application_id", str), TuplesKt.m122991a("view.id", str3), TuplesKt.m122991a("error.stack", ndkCrashLog.getStacktrace()), TuplesKt.m122991a("error.source_type", this.nativeCrashSourceType));
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final File getNdkCrashDataDirectory() {
        return this.ndkCrashDataDirectory;
    }

    /* renamed from: k */
    public final void m204609k(InterfaceC21725e sdkCore, NdkCrashLog ndkCrashLog, C19435m lastViewEvent, UserInfo lastUserInfo, NetworkInfo lastNetworkInfo, InterfaceC65401d.a reportTarget) {
        if (ndkCrashLog == null) {
            return;
        }
        String str = String.format(Locale.US, "NDK crash detected with signal: %s", Arrays.copyOf(new Object[]{ndkCrashLog.getSignalName()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int i14 = b.f262100a[reportTarget.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                return;
            }
            m204612o(sdkCore, str, m204607h(lastViewEvent, ndkCrashLog), ndkCrashLog, lastNetworkInfo, lastUserInfo);
        } else if (lastViewEvent != null) {
            m204613p(sdkCore, str, ndkCrashLog, lastViewEvent);
        }
    }

    /* renamed from: m */
    public final void m204610m() {
        try {
            if (C79365b.m250177d(this.ndkCrashDataDirectory, this.internalLogger)) {
                try {
                    this.lastRumViewEvent = this.lastRumViewEventProvider.invoke();
                    File[] fileArrM250180g = C79365b.m250180g(this.ndkCrashDataDirectory, this.internalLogger);
                    if (fileArrM250180g != null) {
                        for (File file : fileArrM250180g) {
                            String name = file.getName();
                            if (name != null) {
                                int iHashCode = name.hashCode();
                                if (iHashCode != -528983909) {
                                    if (iHashCode != 408381112) {
                                        if (iHashCode == 1847397036 && name.equals("crash_log")) {
                                            String strM250186m = C79365b.m250186m(file, null, this.internalLogger, 1, null);
                                            this.lastNdkCrashLog = strM250186m != null ? this.ndkCrashLogDeserializer.mo28426a(strM250186m) : null;
                                        }
                                    } else if (name.equals("user_information")) {
                                        String strM204611n = m204611n(file, this.envFileReader);
                                        this.lastUserInfo = strM204611n != null ? this.userInfoDeserializer.mo28426a(strM204611n) : null;
                                    }
                                } else if (name.equals("network_information")) {
                                    String strM204611n2 = m204611n(file, this.envFileReader);
                                    this.lastNetworkInfo = strM204611n2 != null ? this.networkInfoDeserializer.mo28426a(strM204611n2) : null;
                                }
                            }
                        }
                    }
                    m204606g();
                } catch (SecurityException e14) {
                    InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), f.f262104d, e14, false, null, 48, null);
                    m204606g();
                }
            }
        } catch (Throwable th4) {
            m204606g();
            throw th4;
        }
    }

    /* renamed from: n */
    public final String m204611n(File file, InterfaceC79369f<byte[]> fileReader) {
        byte[] bArrMo250170a = fileReader.mo250170a(file);
        if (bArrMo250170a.length == 0) {
            return null;
        }
        String str = new String(bArrMo250170a, Charsets.UTF_8);
        if (!StringsKt.m130301U(str, "\\u0000", false, 2, null) && !StringsKt.m130301U(str, "\u0000", false, 2, null)) {
            return str;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.TELEMETRY, new g(file, str, bArrMo250170a), null, false, null, 56, null);
        return str;
    }

    /* renamed from: o */
    public final void m204612o(InterfaceC21725e sdkCore, String errorLogMessage, Map<String, String> logAttributes, NdkCrashLog ndkCrashLog, NetworkInfo lastNetworkInfo, UserInfo lastUserInfo) {
        InterfaceC21724d feature = sdkCore.getFeature("logs");
        if (feature != null) {
            feature.mo63805a(C41077t.m123594n(TuplesKt.m122991a("loggerName", "ndk_crash"), TuplesKt.m122991a("type", "ndk_crash"), TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, errorLogMessage), TuplesKt.m122991a(C20314k.a.f69536h, logAttributes), TuplesKt.m122991a("timestamp", Long.valueOf(ndkCrashLog.getTimestamp())), TuplesKt.m122991a("networkInfo", lastNetworkInfo), TuplesKt.m122991a("userInfo", lastUserInfo)));
        } else {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, h.f262108d, null, false, null, 56, null);
        }
    }

    /* renamed from: p */
    public final void m204613p(InterfaceC21725e sdkCore, String errorLogMessage, NdkCrashLog ndkCrashLog, C19435m lastViewEvent) {
        InterfaceC21724d feature = sdkCore.getFeature("rum");
        if (feature != null) {
            feature.mo63805a(C41077t.m123594n(TuplesKt.m122991a("type", "ndk_crash"), TuplesKt.m122991a("sourceType", this.nativeCrashSourceType), TuplesKt.m122991a("timestamp", Long.valueOf(ndkCrashLog.getTimestamp())), TuplesKt.m122991a("timeSinceAppStartMs", ndkCrashLog.getTimeSinceAppStartMs()), TuplesKt.m122991a("signalName", ndkCrashLog.getSignalName()), TuplesKt.m122991a("stacktrace", ndkCrashLog.getStacktrace()), TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, errorLogMessage), TuplesKt.m122991a("lastViewEvent", lastViewEvent)));
        } else {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, i.f262109d, null, false, null, 56, null);
        }
    }
}
