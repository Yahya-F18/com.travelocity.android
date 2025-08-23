package com.expedia.analytics.platformentry;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.communications.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: PlatformEntryDataCollector.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\rJ\u001d\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0017J-\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010\u0017J\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\u0017J\u0017\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b#\u0010\rJ\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0017J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\u0017J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\t¢\u0006\u0004\b(\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntryDataCollector;", "", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "shouldNotWaitForInterceptors", "()Z", "", "host", "", "updateHost", "(Ljava/lang/String;)V", PlatformEntrySystemEvent.DATA_INCOMING_URL, "updateIncomingUrl", "target", "updateTargetUrl", "marketingString", Constants.INBOX_MARKETING_CODE_DETAIL, "updatePushData", "(Ljava/lang/String;Ljava/lang/String;)V", "dataCollectionFinished", "()V", "reset", "branchReferral", "posBackUrl", "", "clickTimeStamp", "firstLaunch", "updateBranchData", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "updateButtonData", "updateShortCut", "referrer", "updateReferrer", "updateInternalNavigation", "updateFacebook", "redirectStarted", "url", "redirectFinished", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Law3/e0;", "Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;", "internalData", "Law3/e0;", "platformEntryDeeplinkData", "Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;", "Law3/s0;", "data", "Law3/s0;", "getData", "()Law3/s0;", "", "redirectInProgress", "I", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PlatformEntryDataCollector {

    @NotNull
    private final InterfaceC5625s0<PlatformEntryDeeplinkData> data;

    @NotNull
    private final InterfaceC5597e0<PlatformEntryDeeplinkData> internalData;

    @NotNull
    private final SystemEventLogger logger;

    @NotNull
    private PlatformEntryDeeplinkData platformEntryDeeplinkData;
    private int redirectInProgress;

    public PlatformEntryDataCollector(@NotNull SystemEventLogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        InterfaceC5597e0<PlatformEntryDeeplinkData> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.internalData = interfaceC5597e0M25784a;
        this.platformEntryDeeplinkData = new PlatformEntryDeeplinkData(null, null, null, null, null, null, null, false, 0L, null, null, null, 4095, null);
        this.data = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    public static /* synthetic */ void redirectFinished$default(PlatformEntryDataCollector platformEntryDataCollector, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "";
        }
        platformEntryDataCollector.redirectFinished(str);
    }

    private final boolean shouldNotWaitForInterceptors() {
        return GenericExtensionKt.isNotNull(this.platformEntryDeeplinkData.getResolvedUrl()) || GenericExtensionKt.isNotNull(this.platformEntryDeeplinkData.getTargetUrl()) || this.redirectInProgress == 0;
    }

    public final void dataCollectionFinished() {
        C78546a.INSTANCE.mo246636a("MATCH LOG Setting process finished", new Object[0]);
        if (this.platformEntryDeeplinkData.getIncomingUrl().length() <= 0 || !shouldNotWaitForInterceptors()) {
            return;
        }
        this.internalData.setValue(this.platformEntryDeeplinkData);
    }

    @NotNull
    public final InterfaceC5625s0<PlatformEntryDeeplinkData> getData() {
        return this.data;
    }

    public final void redirectFinished(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() > 0 && !Intrinsics.m123810e(this.platformEntryDeeplinkData.getIncomingUrl(), url)) {
            this.platformEntryDeeplinkData.setResolvedUrl(url);
        }
        this.redirectInProgress--;
        dataCollectionFinished();
    }

    public final void redirectStarted() {
        this.redirectInProgress++;
    }

    public final void reset() {
        this.internalData.setValue(null);
        this.platformEntryDeeplinkData = new PlatformEntryDeeplinkData(null, null, null, null, null, null, null, false, 0L, null, null, null, 4095, null);
    }

    public final void updateBranchData(@NotNull String branchReferral, @NotNull String posBackUrl, long clickTimeStamp, boolean firstLaunch) {
        Intrinsics.checkNotNullParameter(branchReferral, "branchReferral");
        Intrinsics.checkNotNullParameter(posBackUrl, "posBackUrl");
        this.platformEntryDeeplinkData.setType(PlatformEntryDeeplinkType.BRANCH);
        this.platformEntryDeeplinkData.setBranchReferrer(branchReferral);
        this.platformEntryDeeplinkData.setBranchPosbackUrl(posBackUrl);
        this.platformEntryDeeplinkData.setBranchClickTimestamp(clickTimeStamp);
        this.platformEntryDeeplinkData.setBranchFirstLaunch(firstLaunch);
    }

    public final void updateButtonData() {
        this.platformEntryDeeplinkData.setType(PlatformEntryDeeplinkType.BUTTON);
    }

    public final void updateFacebook() {
        this.platformEntryDeeplinkData.setType(PlatformEntryDeeplinkType.FACEBOOK);
    }

    public final void updateHost(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.platformEntryDeeplinkData.setHost(host);
    }

    public final void updateIncomingUrl(@NotNull String incomingUrl) {
        Intrinsics.checkNotNullParameter(incomingUrl, "incomingUrl");
        this.platformEntryDeeplinkData.setIncomingUrl(incomingUrl);
        this.platformEntryDeeplinkData.setResolvedUrl(null);
        this.platformEntryDeeplinkData.setTargetUrl(null);
        SystemEventLogger.DefaultImpls.log$default(this.logger, new PlatformEntrySystemEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a(PlatformEntrySystemEvent.STEP_IN_USER_JOURNEY, PlatformEntrySystemEvent.STEP_SETTING_INCOMING_URL), TuplesKt.m122991a(PlatformEntrySystemEvent.DATA_INCOMING_URL, incomingUrl)), null, 4, null);
    }

    public final void updateInternalNavigation() {
        this.platformEntryDeeplinkData.setType(PlatformEntryDeeplinkType.INTERNAL_NAVIGATION);
    }

    public final void updatePushData(@NotNull String marketingString, @NotNull String marketingCodeDetail) {
        Intrinsics.checkNotNullParameter(marketingString, "marketingString");
        Intrinsics.checkNotNullParameter(marketingCodeDetail, "marketingCodeDetail");
        PlatformEntryDeeplinkData platformEntryDeeplinkData = this.platformEntryDeeplinkData;
        platformEntryDeeplinkData.setType(PlatformEntryDeeplinkType.PUSH_NOTIFICATION);
        platformEntryDeeplinkData.setMktCode(marketingString);
        platformEntryDeeplinkData.setMktCodeDetail(marketingCodeDetail);
    }

    public final void updateReferrer(String referrer) {
        if (!StringsKt.m130339n0(this.platformEntryDeeplinkData.getReferer()) || referrer == null || StringsKt.m130339n0(referrer)) {
            return;
        }
        this.platformEntryDeeplinkData.setReferer(referrer);
    }

    public final void updateShortCut() {
        this.platformEntryDeeplinkData.setType(PlatformEntryDeeplinkType.SHORTCUT);
    }

    public final void updateTargetUrl(@NotNull String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (target.length() <= 0 || Intrinsics.m123810e(target, this.platformEntryDeeplinkData.getIncomingUrl())) {
            return;
        }
        this.platformEntryDeeplinkData.setTargetUrl(target);
        SystemEventLogger.DefaultImpls.log$default(this.logger, new PlatformEntrySystemEvent(null, 1, null), C41077t.m123594n(TuplesKt.m122991a(PlatformEntrySystemEvent.STEP_IN_USER_JOURNEY, PlatformEntrySystemEvent.STEP_SETTING_TARGET_URL), TuplesKt.m122991a(PlatformEntrySystemEvent.DATA_TARGET_URL, target)), null, 4, null);
    }
}
