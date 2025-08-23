package com.expedia.packages.common.udp.handler;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingCardInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "referrerID", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lke/l;", "getAnalyticsData", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)Lke/l;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LodgingCardInteractionHandlerKt {
    @NotNull
    public static final ClientSideAnalytics getAnalyticsData(@NotNull String linkName, @NotNull String referrerID, vr0 vr0Var) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerID, "referrerID");
        if (vr0Var == null) {
            vr0Var = vr0.f205000g;
        }
        return new ClientSideAnalytics(linkName, referrerID, vr0Var);
    }
}
