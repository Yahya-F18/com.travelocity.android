package com.expedia.util;

import android.util.Patterns;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import io.branch.referral.C35122c;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: BranchUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001:\u0002'(B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001c\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u001b\u0010&\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, m122960d2 = {"Lcom/expedia/util/BranchUtil;", "", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lio/branch/referral/c;", "branch", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;Lio/branch/referral/c;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "", "urlToCheck", "", "acceptableLength", "", "branchShortLinkPathIsInvalid", "(Ljava/lang/String;I)Z", "branchURL", "deeplinkURL", "", "logMalformedBranchLinkEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "url", "isValidCanonicalURL", "(Ljava/lang/String;)Z", "host", "matches", "shouldReturnDeeplinkUrl", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "Lio/branch/referral/c;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "shouldValidateBranchLink$delegate", "Lkotlin/Lazy;", "getShouldValidateBranchLink", "()Z", "shouldValidateBranchLink", "MalformedBranchLinkSeenEvent", "MalformedBranchURLEvent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class BranchUtil {
    public static final int $stable = 8;

    @NotNull
    private final C35122c branch;

    @NotNull
    private final BaseFeatureConfiguration featureConfig;

    /* renamed from: shouldValidateBranchLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldValidateBranchLink;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    /* compiled from: BranchUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/util/BranchUtil$MalformedBranchLinkSeenEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MalformedBranchLinkSeenEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.INFO;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    /* compiled from: BranchUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/util/BranchUtil$MalformedBranchURLEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MalformedBranchURLEvent implements SystemEvent {
        public static final int $stable = 0;

        @NotNull
        private final SystemEventLogLevel level = SystemEventLogLevel.ERROR;

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public SystemEventLogLevel getLevel() {
            return this.level;
        }

        @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
        @NotNull
        public String getName() {
            return SystemEvent.DefaultImpls.getName(this);
        }
    }

    public BranchUtil(@NotNull BaseFeatureConfiguration featureConfig, @NotNull C35122c branch, @NotNull final TnLEvaluator tnLEvaluator, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.featureConfig = featureConfig;
        this.branch = branch;
        this.systemEventLogger = systemEventLogger;
        this.shouldValidateBranchLink = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.util.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BranchUtil.shouldValidateBranchLink_delegate$lambda$0(tnLEvaluator));
            }
        });
    }

    private final boolean branchShortLinkPathIsInvalid(String urlToCheck, int acceptableLength) {
        try {
            String path = new URL(urlToCheck).getPath();
            Intrinsics.m123812g(path);
            if (path.length() != 0) {
                if (path.length() <= acceptableLength) {
                    return false;
                }
            }
            return true;
        } catch (MalformedURLException e14) {
            SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new MalformedBranchURLEvent(), C41076s.m123584f(TuplesKt.m122991a("error", e14.toString())), null, 4, null);
            return true;
        }
    }

    public static /* synthetic */ boolean branchShortLinkPathIsInvalid$default(BranchUtil branchUtil, String str, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 20;
        }
        return branchUtil.branchShortLinkPathIsInvalid(str, i14);
    }

    private final boolean getShouldValidateBranchLink() {
        return ((Boolean) this.shouldValidateBranchLink.getValue()).booleanValue();
    }

    private final void logMalformedBranchLinkEvent(String branchURL, String deeplinkURL) {
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new MalformedBranchLinkSeenEvent(), C41077t.m123594n(TuplesKt.m122991a("branchUrl", branchURL), TuplesKt.m122991a("deeplinkUrl", deeplinkURL), TuplesKt.m122991a("trackingDisabled", String.valueOf(this.branch.m104935l0()))), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldValidateBranchLink_delegate$lambda$0(TnLEvaluator tnLEvaluator) {
        return tnLEvaluator.isVariant(TnLMVTValue.ANDROID_USE_ORIGINAL_LINK_IF_BRANCH_IS_MISTAKE, true);
    }

    public final boolean isValidCanonicalURL(String url) {
        if (url == null) {
            return false;
        }
        return Patterns.WEB_URL.matcher(url.subSequence(0, url.length())).matches();
    }

    public final boolean matches(String host) {
        return host != null && !StringsKt.m130339n0(host) && host.length() > 0 && this.featureConfig.getSupportedBranchHostList().contains(host);
    }

    public final boolean shouldReturnDeeplinkUrl(@NotNull String branchURL, @NotNull String deeplinkURL) {
        Intrinsics.checkNotNullParameter(branchURL, "branchURL");
        Intrinsics.checkNotNullParameter(deeplinkURL, "deeplinkURL");
        boolean z14 = false;
        if (getShouldValidateBranchLink() && (this.branch.m104935l0() || branchShortLinkPathIsInvalid$default(this, branchURL, 0, 2, null))) {
            z14 = true;
        }
        if (z14) {
            logMalformedBranchLinkEvent(branchURL, deeplinkURL);
        }
        return z14;
    }
}
