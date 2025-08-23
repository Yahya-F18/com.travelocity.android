package tr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterAnalyticsGenerator.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J+\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ltr1/d;", "", "Ltr1/b;", "d", "()Ltr1/b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/n;", "analytics", "", "withCampaignId", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/n;Z)Ljava/util/Map;", "Lke/l;", "e", "(Lke/l;Z)Ljava/util/Map;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tr1.d */
/* loaded from: classes18.dex */
public interface InterfaceC74046d {
    @NotNull
    /* renamed from: a */
    Map<String, String> mo233506a(@NotNull ClientSideImpressionEventAnalytics analytics, boolean withCampaignId);

    @NotNull
    /* renamed from: b */
    CommunicationCenterAnalyticsData mo233507b();

    @NotNull
    /* renamed from: c */
    CommunicationCenterAnalyticsData mo233508c();

    @NotNull
    /* renamed from: d */
    CommunicationCenterAnalyticsData mo233509d();

    @NotNull
    /* renamed from: e */
    Map<String, String> mo233510e(@NotNull ClientSideAnalytics analytics, boolean withCampaignId);
}
