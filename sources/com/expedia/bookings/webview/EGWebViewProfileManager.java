package com.expedia.bookings.webview;

import androidx.webkit.InterfaceC4871b;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieManagementLogger;
import com.expedia.bookings.androidcommon.cookiemanagement.webview.WebkitProfileStoreInstanceWrapper;
import com.expedia.bookings.utils.DateTimeSource;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGWebViewProfileManager.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0011*\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u0018*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001b*\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/webview/EGWebViewProfileManager;", "", "Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/WebkitProfileStoreInstanceWrapper;", "profileStore", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lxv3/o0;", "ioScope", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "cookieLogger", "<init>", "(Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/WebkitProfileStoreInstanceWrapper;Lcom/expedia/bookings/utils/DateTimeSource;Lxv3/o0;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;)V", "", "currentEpochSeconds", "()J", "", "", "", "mapNotDeletedProfiles", "(Ljava/util/List;)Ljava/util/Map;", "it", "Lkotlin/Pair;", "attemptToDeleteProfile", "(Ljava/lang/String;)Lkotlin/Pair;", "", "logNotDeletedProfiles", "(Ljava/util/Map;)V", "", "isOlderThanOneDay", "(Ljava/lang/String;)Z", "isWebviewProfile", "Landroidx/webkit/b;", "createUniqueProfile", "()Landroidx/webkit/b;", "cleanupStaleProfiles", "()V", "Lcom/expedia/bookings/androidcommon/cookiemanagement/webview/WebkitProfileStoreInstanceWrapper;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class EGWebViewProfileManager {

    @NotNull
    public static final String DELETION_FAILED_EVENT = "DELETION_FAILED_EVENT";

    @NotNull
    public static final String WEBVIEW_PROFILE_NAME_PREFIX = "WebViewProfile";

    @NotNull
    private final EGCookieManagementLogger cookieLogger;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final WebkitProfileStoreInstanceWrapper profileStore;
    public static final int $stable = 8;

    /* compiled from: EGWebViewProfileManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.webview.EGWebViewProfileManager$logNotDeletedProfiles$1", m123675f = "EGWebViewProfileManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.webview.EGWebViewProfileManager$logNotDeletedProfiles$1 */
    public static final class C129671 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $this_logNotDeletedProfiles;
        int label;
        final /* synthetic */ EGWebViewProfileManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C129671(Map<String, String> map, EGWebViewProfileManager eGWebViewProfileManager, Continuation<? super C129671> continuation) {
            super(2, continuation);
            this.$this_logNotDeletedProfiles = map;
            this.this$0 = eGWebViewProfileManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C129671(this.$this_logNotDeletedProfiles, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.$this_logNotDeletedProfiles.isEmpty()) {
                EGCookieManagementLogger.logErrorEvent$default(this.this$0.cookieLogger, EGWebViewProfileManager.DELETION_FAILED_EVENT, this.$this_logNotDeletedProfiles, null, 4, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C129671) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public EGWebViewProfileManager(@NotNull WebkitProfileStoreInstanceWrapper profileStore, @NotNull DateTimeSource dateTimeSource, @NotNull InterfaceC84103o0 ioScope, @NotNull EGCookieManagementLogger cookieLogger) {
        Intrinsics.checkNotNullParameter(profileStore, "profileStore");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(cookieLogger, "cookieLogger");
        this.profileStore = profileStore;
        this.dateTimeSource = dateTimeSource;
        this.ioScope = ioScope;
        this.cookieLogger = cookieLogger;
    }

    private final Pair<String, String> attemptToDeleteProfile(String it) {
        if (this.profileStore.deleteProfile(it)) {
            return null;
        }
        return TuplesKt.m122991a(it, "");
    }

    private final long currentEpochSeconds() {
        return this.dateTimeSource.instant().getEpochSecond();
    }

    private final boolean isOlderThanOneDay(String str) {
        Integer intOrNull;
        String str2 = (String) CollectionsKt.m123365x0(StringsKt.split$default(str, new String[]{"_"}, false, 0, 6, null), 1);
        if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            long jCurrentEpochSeconds = currentEpochSeconds() - intOrNull.intValue();
            Duration.Companion companion = Duration.INSTANCE;
            if (jCurrentEpochSeconds > Duration.m130445C(DurationKt.m130508s(1, DurationUnit.f164537k))) {
                return true;
            }
        }
        return false;
    }

    private final boolean isWebviewProfile(String str) {
        return StringsKt.m130301U(str, "WebViewProfile_", false, 2, null);
    }

    private final void logNotDeletedProfiles(Map<String, String> map) {
        C84086k.m264625d(this.ioScope, null, null, new C129671(map, this, null), 3, null);
    }

    private final Map<String, String> mapNotDeletedProfiles(List<String> list) {
        Pair<String, String> pairM122991a;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                pairM122991a = attemptToDeleteProfile(str);
            } catch (Throwable th4) {
                String message = th4.getMessage();
                if (message == null) {
                    message = "";
                }
                pairM122991a = TuplesKt.m122991a(str, message);
            }
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        return C41077t.m123602v(arrayList);
    }

    public final void cleanupStaleProfiles() {
        List<String> allProfileNames = this.profileStore.getAllProfileNames();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allProfileNames) {
            String str = (String) obj;
            if (isWebviewProfile(str) && isOlderThanOneDay(str)) {
                arrayList.add(obj);
            }
        }
        logNotDeletedProfiles(mapNotDeletedProfiles(arrayList));
    }

    @NotNull
    public final InterfaceC4871b createUniqueProfile() {
        return this.profileStore.getOrCreateProfile("WebViewProfile_" + currentEpochSeconds());
    }
}
