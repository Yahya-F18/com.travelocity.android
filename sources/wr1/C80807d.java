package wr1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.k30;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterSendMessageMutation;

/* compiled from: SendMessageExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lwb/k$d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwb/k$d;)Z", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwb/k$d;)Lke/l;", "Lge/m1;", "", "b", "(Lge/m1;)Ljava/lang/String;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr1.d */
/* loaded from: classes18.dex */
public final class C80807d {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m255701a(@NotNull CommunicationCenterSendMessageMutation.SendCommunicationCenterMessage sendCommunicationCenterMessage) {
        Intrinsics.checkNotNullParameter(sendCommunicationCenterMessage, "<this>");
        return sendCommunicationCenterMessage.getClickAnalytics().getClientSideAnalytics();
    }

    /* renamed from: b */
    public static final String m255702b(@NotNull EgdsButton egdsButton) {
        Icon icon;
        Intrinsics.checkNotNullParameter(egdsButton, "<this>");
        EgdsButton.Icon icon2 = egdsButton.getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null) {
            return null;
        }
        return icon.getToken();
    }

    /* renamed from: c */
    public static final boolean m255703c(@NotNull CommunicationCenterSendMessageMutation.SendCommunicationCenterMessage sendCommunicationCenterMessage) {
        Intrinsics.checkNotNullParameter(sendCommunicationCenterMessage, "<this>");
        return sendCommunicationCenterMessage.getOperationStatus() == k30.f194106j;
    }
}
