package com.expedia.bookings.growth.utils;

import com.expedia.bookings.androidcommon.growth.ShareLogHelper;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.growth.utils.ShareLinkResolver;
import com.expedia.util.BranchShareUtil;
import com.expedia.util.BranchUtil;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareLinkResolver.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/growth/utils/ShareLinkResolver;", "", "Lcom/expedia/util/BranchShareUtil;", "branchShareUtil", "Lcom/expedia/util/BranchUtil;", "branchUtil", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "shareLogHelper", "<init>", "(Lcom/expedia/util/BranchShareUtil;Lcom/expedia/util/BranchUtil;Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;)V", "", "deeplinkUrl", "absoluteLink", "Lkotlin/Function1;", "", "completion", "Lio/branch/referral/c$d;", "createListener", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/branch/referral/c$d;", "Lcom/expedia/bookings/data/ShareResponse;", "shareResponse", "resolve", "(Lcom/expedia/bookings/data/ShareResponse;Lkotlin/jvm/functions/Function1;)V", "resolveLinkScreenDetector", "Lcom/expedia/util/BranchShareUtil;", "Lcom/expedia/util/BranchUtil;", "Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ShareLinkResolver {

    @NotNull
    public static final String SCREENSHOT_SHARING_TAG = "Screenshot Sharing";

    @NotNull
    private final BranchShareUtil branchShareUtil;

    @NotNull
    private final BranchUtil branchUtil;

    @NotNull
    private final ShareLogHelper shareLogHelper;
    public static final int $stable = 8;

    public ShareLinkResolver(@NotNull BranchShareUtil branchShareUtil, @NotNull BranchUtil branchUtil, @NotNull ShareLogHelper shareLogHelper) {
        Intrinsics.checkNotNullParameter(branchShareUtil, "branchShareUtil");
        Intrinsics.checkNotNullParameter(branchUtil, "branchUtil");
        Intrinsics.checkNotNullParameter(shareLogHelper, "shareLogHelper");
        this.branchShareUtil = branchShareUtil;
        this.branchUtil = branchUtil;
        this.shareLogHelper = shareLogHelper;
    }

    private final C35122c.d createListener(final String deeplinkUrl, final String absoluteLink, final Function1<? super String, Unit> completion) {
        return new C35122c.d() { // from class: m63.a
            @Override // io.branch.referral.C35122c.d
            /* renamed from: a */
            public final void mo41029a(String str, C35128f c35128f) {
                ShareLinkResolver.createListener$lambda$0(this.f185811a, deeplinkUrl, absoluteLink, completion, str, c35128f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListener$lambda$0(ShareLinkResolver shareLinkResolver, String str, String str2, Function1 function1, String str3, C35128f c35128f) {
        boolean zShouldReturnDeeplinkUrl = (str3 == null || str3.length() == 0) ? false : shareLinkResolver.branchUtil.shouldReturnDeeplinkUrl(str3, str);
        if (c35128f != null || str3 == null || str3.length() == 0) {
            ShareLogHelper shareLogHelper = shareLinkResolver.shareLogHelper;
            String strM105031b = c35128f != null ? c35128f.m105031b() : null;
            if (strM105031b == null) {
                strM105031b = "";
            }
            String string = c35128f != null ? Integer.valueOf(c35128f.m105030a()).toString() : null;
            shareLogHelper.logBranchError(strM105031b, string != null ? string : "");
            str = str2;
        } else if (!zShouldReturnDeeplinkUrl) {
            str = str3;
        }
        function1.invoke(str);
    }

    public final void resolve(@NotNull ShareResponse shareResponse, @NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(shareResponse, "shareResponse");
        Intrinsics.checkNotNullParameter(completion, "completion");
        this.branchShareUtil.makeBranchCall(shareResponse, createListener(shareResponse.getDeeplinkURL(), shareResponse.getAbsoluteDeeplinkURL(), completion));
    }

    public final void resolveLinkScreenDetector(@NotNull ShareResponse shareResponse, @NotNull Function1<? super String, Unit> completion) {
        Intrinsics.checkNotNullParameter(shareResponse, "shareResponse");
        Intrinsics.checkNotNullParameter(completion, "completion");
        String deeplinkURL = shareResponse.getDeeplinkURL();
        String absoluteDeeplinkURL = shareResponse.getAbsoluteDeeplinkURL();
        Log.m40560i(SCREENSHOT_SHARING_TAG, "shareResponse = " + shareResponse);
        this.branchShareUtil.makeBranchCallScreenShot(shareResponse, createListener(deeplinkURL, absoluteDeeplinkURL, completion));
    }
}
