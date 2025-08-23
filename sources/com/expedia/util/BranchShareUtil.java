package com.expedia.util;

import android.content.Context;
import com.expedia.bookings.data.ShareResponse;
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
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: BranchShareUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/util/BranchShareUtil;", "", "Lxt3/a;", "Lio/branch/referral/util/LinkProperties;", "linkPropertiesProvider", "Lio/branch/indexing/BranchUniversalObject;", "branchUniversalObjectProvider", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "<init>", "(Lxt3/a;Lxt3/a;Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "Lcom/expedia/bookings/data/ShareResponse;", "shareResponse", "Lio/branch/referral/c$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "makeBranchCall", "(Lcom/expedia/bookings/data/ShareResponse;Lio/branch/referral/c$d;)V", "makeBranchCallScreenShot", "Lxt3/a;", "Landroid/content/Context;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class BranchShareUtil {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;

    public BranchShareUtil(@NotNull InterfaceC83974a<LinkProperties> linkPropertiesProvider, @NotNull InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider, @NotNull Context context, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        Intrinsics.checkNotNullParameter(linkPropertiesProvider, "linkPropertiesProvider");
        Intrinsics.checkNotNullParameter(branchUniversalObjectProvider, "branchUniversalObjectProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        this.linkPropertiesProvider = linkPropertiesProvider;
        this.branchUniversalObjectProvider = branchUniversalObjectProvider;
        this.context = context;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
    }

    public final void makeBranchCall(@NotNull ShareResponse shareResponse, @NotNull C35122c.d listener) {
        Intrinsics.checkNotNullParameter(shareResponse, "shareResponse");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BranchUniversalObject branchUniversalObject = this.branchUniversalObjectProvider.get();
        branchUniversalObject.m104765j(shareResponse.getDeeplinkURL());
        LinkProperties linkProperties = this.linkPropertiesProvider.get();
        for (Map.Entry<String, String> entry : shareResponse.getControlParameters().entrySet()) {
            linkProperties.m105239a(entry.getKey(), entry.getValue());
        }
        linkProperties.m105239a(BranchConstants.CUSTOM_WEB_ATTRIBUTE_LABEL, this.deviceUserAgentIdProvider.getGuid());
        branchUniversalObject.m104757b(this.context, linkProperties, listener);
    }

    public final void makeBranchCallScreenShot(@NotNull ShareResponse shareResponse, @NotNull C35122c.d listener) {
        Intrinsics.checkNotNullParameter(shareResponse, "shareResponse");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BranchUniversalObject branchUniversalObjectM104768o = this.branchUniversalObjectProvider.get().m104767n(shareResponse.getImageURL()).m104768o(shareResponse.getTitle());
        branchUniversalObjectM104768o.m104765j(shareResponse.getDeeplinkURL());
        LinkProperties linkProperties = this.linkPropertiesProvider.get();
        for (Map.Entry<String, String> entry : shareResponse.getControlParameters().entrySet()) {
            linkProperties.m105239a(entry.getKey(), entry.getValue());
        }
        linkProperties.m105239a(BranchConstants.CUSTOM_WEB_ATTRIBUTE_LABEL, this.deviceUserAgentIdProvider.getGuid());
        branchUniversalObjectM104768o.m104757b(this.context, linkProperties, listener);
    }
}
