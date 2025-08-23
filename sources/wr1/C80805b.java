package wr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg1.Banner;
import lg1.EmptyState;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterConversationViewQuery;
import re.CommunicationCenterButton;
import re.CommunicationCenterConversationMetadataFragment;
import re.CommunicationCenterMessageInputFragment;
import uz2.AbstractC76863d;

/* compiled from: ConversationExtension.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\b\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lwb/h$b;", "", "Lwb/h$e;", "e", "(Lwb/h$b;)Ljava/util/List;", "Luz2/d;", "Lwb/h$g;", "Llg1/h;", "d", "(Luz2/d;)Llg1/h;", "Lre/mh;", PhoneLaunchActivity.TAG, "(Lwb/h$b;)Lre/mh;", "Lre/vg;", "b", "(Lwb/h$b;)Lre/vg;", "Lke/l;", "g", "(Lre/mh;)Lke/l;", "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwb/h$b;)Lke/n;", "Llg1/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;)Llg1/s3;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr1.b */
/* loaded from: classes18.dex */
public final class C80805b {
    /* renamed from: a */
    public static final ClientSideImpressionEventAnalytics m255690a(@NotNull CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter) {
        Intrinsics.checkNotNullParameter(communicationCenter, "<this>");
        CommunicationCenterConversationViewQuery.ImpressionAnalytics impressionAnalytics = communicationCenter.getCommunicationCenterConversationView().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final CommunicationCenterConversationMetadataFragment m255691b(@NotNull CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter) {
        Intrinsics.checkNotNullParameter(communicationCenter, "<this>");
        return communicationCenter.getCommunicationCenterConversationView().getConversationMetadata().getCommunicationCenterConversationMetadataFragment();
    }

    /* renamed from: c */
    public static final EmptyState m255692c(@NotNull AbstractC76863d<CommunicationCenterConversationViewQuery.Data> abstractC76863d) {
        CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter;
        CommunicationCenterConversationViewQuery.CommunicationCenterConversationView communicationCenterConversationView;
        CommunicationCenterConversationViewQuery.EmptyState emptyState;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        CommunicationCenterConversationViewQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null || (communicationCenterConversationView = communicationCenter.getCommunicationCenterConversationView()) == null || (emptyState = communicationCenterConversationView.getEmptyState()) == null) {
            return null;
        }
        return emptyState.getEmptyState();
    }

    /* renamed from: d */
    public static final Banner m255693d(@NotNull AbstractC76863d<CommunicationCenterConversationViewQuery.Data> abstractC76863d) {
        CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter;
        CommunicationCenterConversationViewQuery.CommunicationCenterConversationView communicationCenterConversationView;
        CommunicationCenterConversationViewQuery.Banner banner;
        Intrinsics.checkNotNullParameter(abstractC76863d, "<this>");
        CommunicationCenterConversationViewQuery.Data dataMo240752a = abstractC76863d.mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null || (communicationCenterConversationView = communicationCenter.getCommunicationCenterConversationView()) == null || (banner = communicationCenterConversationView.getBanner()) == null) {
            return null;
        }
        return banner.getBanner();
    }

    @NotNull
    /* renamed from: e */
    public static final List<CommunicationCenterConversationViewQuery.Conversation> m255694e(@NotNull CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter) {
        Intrinsics.checkNotNullParameter(communicationCenter, "<this>");
        return communicationCenter.getCommunicationCenterConversationView().m248459b();
    }

    @NotNull
    /* renamed from: f */
    public static final CommunicationCenterMessageInputFragment m255695f(@NotNull CommunicationCenterConversationViewQuery.CommunicationCenter communicationCenter) {
        Intrinsics.checkNotNullParameter(communicationCenter, "<this>");
        return communicationCenter.getCommunicationCenterConversationView().getMessageInput().getCommunicationCenterMessageInputFragment();
    }

    /* renamed from: g */
    public static final ClientSideAnalytics m255696g(@NotNull CommunicationCenterMessageInputFragment communicationCenterMessageInputFragment) {
        EgdsButton egdsButton;
        EgdsButton.Analytics analytics;
        Intrinsics.checkNotNullParameter(communicationCenterMessageInputFragment, "<this>");
        CommunicationCenterButton.Button button = communicationCenterMessageInputFragment.getSendMessageButton().getCommunicationCenterButton().getButton();
        if (button == null || (egdsButton = button.getEgdsButton()) == null || (analytics = egdsButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }
}
