package com.expedia.util;

import android.content.Context;
import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.hotel.HotelInfositeSharePreviewHelper;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.BranchConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.C35122c;
import io.branch.referral.util.LinkProperties;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: AppShareableLink.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010#R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/util/AppShareableLink;", "", "Lxt3/a;", "Lio/branch/referral/util/LinkProperties;", "linkPropertiesProvider", "Lio/branch/indexing/BranchUniversalObject;", "branchUniversalObjectProvider", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelper;", "hotelInfositeSharePreviewHelper", "Lcom/expedia/util/BranchUtil;", "branchUtil", "<init>", "(Lxt3/a;Lxt3/a;Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelper;Lcom/expedia/util/BranchUtil;)V", "Lcom/expedia/bookings/data/ShareResponse;", "shareResponse", "Lio/branch/referral/c$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "isShareableLink", "(Lcom/expedia/bookings/data/ShareResponse;Lio/branch/referral/c$d;)Z", "", "branchUrl", "deeplinkUrl", "shouldReturnDeeplinkUrl", "(Ljava/lang/String;Ljava/lang/String;)Z", "input", "removeFirstUrl", "(Ljava/lang/String;)Ljava/lang/String;", "Lxt3/a;", "Landroid/content/Context;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/hotel/HotelInfositeSharePreviewHelper;", "Lcom/expedia/util/BranchUtil;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AppShareableLink {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;

    @NotNull
    private final BranchUtil branchUtil;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final HotelInfositeSharePreviewHelper hotelInfositeSharePreviewHelper;

    @NotNull
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;

    public AppShareableLink(@NotNull InterfaceC83974a<LinkProperties> linkPropertiesProvider, @NotNull InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider, @NotNull Context context, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull HotelInfositeSharePreviewHelper hotelInfositeSharePreviewHelper, @NotNull BranchUtil branchUtil) {
        Intrinsics.checkNotNullParameter(linkPropertiesProvider, "linkPropertiesProvider");
        Intrinsics.checkNotNullParameter(branchUniversalObjectProvider, "branchUniversalObjectProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(hotelInfositeSharePreviewHelper, "hotelInfositeSharePreviewHelper");
        Intrinsics.checkNotNullParameter(branchUtil, "branchUtil");
        this.linkPropertiesProvider = linkPropertiesProvider;
        this.branchUniversalObjectProvider = branchUniversalObjectProvider;
        this.context = context;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.hotelInfositeSharePreviewHelper = hotelInfositeSharePreviewHelper;
        this.branchUtil = branchUtil;
    }

    public final boolean isShareableLink(@NotNull ShareResponse shareResponse, @NotNull C35122c.d listener) {
        Intrinsics.checkNotNullParameter(shareResponse, "shareResponse");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.hotelInfositeSharePreviewHelper.isPreviewHeaderAndImageHotelPDPVrbexEnabled() && !this.hotelInfositeSharePreviewHelper.isPreviewHeaderAndImageHotelPDPBexHcomEnabled()) {
            BranchUniversalObject branchUniversalObject = this.branchUniversalObjectProvider.get();
            branchUniversalObject.m104765j(shareResponse.getDeeplinkURL());
            LinkProperties linkProperties = this.linkPropertiesProvider.get();
            for (Map.Entry<String, String> entry : shareResponse.getControlParameters().entrySet()) {
                linkProperties.m105239a(entry.getKey(), entry.getValue());
            }
            linkProperties.m105239a(BranchConstants.CUSTOM_WEB_ATTRIBUTE_LABEL, this.deviceUserAgentIdProvider.getGuid());
            branchUniversalObject.m104757b(this.context, linkProperties, listener);
            return true;
        }
        BranchUniversalObject branchUniversalObjectM104768o = this.branchUniversalObjectProvider.get().m104767n(removeFirstUrl(shareResponse.getImageURL())).m104768o(shareResponse.getTitle());
        branchUniversalObjectM104768o.m104765j(shareResponse.getDeeplinkURL());
        LinkProperties linkProperties2 = this.linkPropertiesProvider.get();
        for (Map.Entry<String, String> entry2 : shareResponse.getControlParameters().entrySet()) {
            linkProperties2.m105239a(entry2.getKey(), entry2.getValue());
        }
        linkProperties2.m105239a(BranchConstants.CUSTOM_WEB_ATTRIBUTE_LABEL, this.deviceUserAgentIdProvider.getGuid());
        branchUniversalObjectM104768o.m104757b(this.context, linkProperties2, listener);
        return true;
    }

    @NotNull
    public final String removeFirstUrl(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        int iL0 = StringsKt.m130335l0(input, com.expedia.bookings.utils.Constants.HTTPS_PREFIX, 0, false, 6, null);
        if (iL0 == -1) {
            return input;
        }
        int iL02 = StringsKt.m130335l0(input, com.expedia.bookings.utils.Constants.HTTPS_PREFIX, iL0 + 8, false, 4, null);
        if (iL02 == -1) {
            return input;
        }
        String strSubstring = input.substring(0, iL0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = input.substring(iL02);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + strSubstring2;
    }

    public final boolean shouldReturnDeeplinkUrl(@NotNull String branchUrl, @NotNull String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(branchUrl, "branchUrl");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        return this.branchUtil.shouldReturnDeeplinkUrl(branchUrl, deeplinkUrl);
    }
}
