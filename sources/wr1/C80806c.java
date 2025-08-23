package wr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ge.EgdsGraphicText;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.CommunicationCenterButton;
import re.CommunicationCenterConversationMetadataFragment;

/* compiled from: ConversationMetadataFragmentExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lre/vg;", "Lge/c4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lre/vg;)Lge/c4;", "Lke/l;", "d", "(Lre/vg;)Lke/l;", "", "b", "(Lre/vg;)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/vg;)Ljava/lang/Boolean;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr1.c */
/* loaded from: classes18.dex */
public final class C80806c {
    /* renamed from: a */
    public static final Boolean m255697a(@NotNull CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment) {
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(communicationCenterConversationMetadataFragment, "<this>");
        CommunicationCenterButton.Button button = communicationCenterConversationMetadataFragment.getRetry().getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return Boolean.valueOf(egdsButton.getDisabled());
    }

    /* renamed from: b */
    public static final String m255698b(@NotNull CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment) {
        EgdsButton egdsButton;
        Intrinsics.checkNotNullParameter(communicationCenterConversationMetadataFragment, "<this>");
        CommunicationCenterButton.Button button = communicationCenterConversationMetadataFragment.getRetry().getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null) {
            return null;
        }
        return egdsButton.getPrimary();
    }

    @NotNull
    /* renamed from: c */
    public static final EgdsGraphicText m255699c(@NotNull CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment) {
        Intrinsics.checkNotNullParameter(communicationCenterConversationMetadataFragment, "<this>");
        return communicationCenterConversationMetadataFragment.getFailedMessageText().getEgdsGraphicText();
    }

    /* renamed from: d */
    public static final ClientSideAnalytics m255700d(@NotNull CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(communicationCenterConversationMetadataFragment, "<this>");
        CommunicationCenterButton.Button button = communicationCenterConversationMetadataFragment.getRetry().getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }
}
