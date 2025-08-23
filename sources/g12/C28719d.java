package g12;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p410ll.DestInfoImageSummary;
import p410ll.DestInfoSummary;
import p410ll.DestinationInfoPreviewResponse;

/* compiled from: DipExtensions.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lll/f0;", "Lg12/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lll/f0;)Lg12/b;", "", "Lg12/c;", "d", "(Lll/f0;)Ljava/util/List;", "Lll/f0$c;", "Lg12/e;", "b", "(Lll/f0$c;)Lg12/e;", "Lg12/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lll/f0$c;)Lg12/f;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g12.d */
/* loaded from: classes19.dex */
public final class C28719d {
    @NotNull
    /* renamed from: a */
    public static final DipData m85599a(@NotNull DestinationInfoPreviewResponse destinationInfoPreviewResponse) {
        Intrinsics.checkNotNullParameter(destinationInfoPreviewResponse, "<this>");
        return new DipData(destinationInfoPreviewResponse.getTitle(), destinationInfoPreviewResponse.getImpression().getClientSideAnalytics(), m85602d(destinationInfoPreviewResponse));
    }

    /* renamed from: b */
    public static final DipInfoSummaryCard m85600b(@NotNull DestinationInfoPreviewResponse.Content content) {
        Icon icon;
        Intrinsics.checkNotNullParameter(content, "<this>");
        DestInfoSummary destInfoSummary = content.getDestInfoSummary();
        String token = null;
        if (destInfoSummary == null) {
            return null;
        }
        String title = destInfoSummary.getTitle();
        DestInfoSummary.Icon icon2 = destInfoSummary.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            token = icon.getToken();
        }
        String str = token == null ? "" : token;
        String value = destInfoSummary.getAction().getUiLinkAction().getResource().getUri().getValue();
        ClientSideAnalytics clientSideAnalytics = destInfoSummary.getAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
        String rawValue = destInfoSummary.getCardType().getRawValue();
        String subTitle = destInfoSummary.getSubTitle();
        String str2 = subTitle == null ? "" : subTitle;
        String description = destInfoSummary.getDescription();
        String str3 = description == null ? "" : description;
        String accessibility = destInfoSummary.getAccessibility();
        return new DipInfoSummaryCard(title, accessibility == null ? "" : accessibility, str, value, clientSideAnalytics, rawValue, str2, str3);
    }

    /* renamed from: c */
    public static final DipPopularToDoCard m85601c(@NotNull DestinationInfoPreviewResponse.Content content) {
        Image image;
        Intrinsics.checkNotNullParameter(content, "<this>");
        DestInfoImageSummary destInfoImageSummary = content.getDestInfoImageSummary();
        String strM120543g = null;
        if (destInfoImageSummary == null) {
            return null;
        }
        String title = destInfoImageSummary.getTitle();
        DestInfoImageSummary.Image image2 = destInfoImageSummary.getImage();
        if (image2 != null && (image = image2.getImage()) != null) {
            strM120543g = image.m120543g();
        }
        String str = strM120543g == null ? "" : strM120543g;
        String value = destInfoImageSummary.getAction().getUiLinkAction().getResource().getUri().getValue();
        ClientSideAnalytics clientSideAnalytics = destInfoImageSummary.getAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
        String rawValue = destInfoImageSummary.getCardType().getRawValue();
        String subTitle = destInfoImageSummary.getSubTitle();
        String str2 = subTitle == null ? "" : subTitle;
        String description = destInfoImageSummary.getDescription();
        String str3 = description == null ? "" : description;
        String accessibility = destInfoImageSummary.getAccessibility();
        return new DipPopularToDoCard(title, accessibility == null ? "" : accessibility, str, value, clientSideAnalytics, rawValue, str2, str3);
    }

    @NotNull
    /* renamed from: d */
    public static final List<DipDestinations> m85602d(@NotNull DestinationInfoPreviewResponse destinationInfoPreviewResponse) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        Intrinsics.checkNotNullParameter(destinationInfoPreviewResponse, "<this>");
        List<DestinationInfoPreviewResponse.DestinationTab> listM139113a = destinationInfoPreviewResponse.m139113a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM139113a, 10));
        for (DestinationInfoPreviewResponse.DestinationTab destinationTab : listM139113a) {
            String name = destinationTab.getName();
            List<DestinationInfoPreviewResponse.Content> listM139124b = destinationTab.m139124b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM139124b, 10));
            for (DestinationInfoPreviewResponse.Content content : listM139124b) {
                arrayList2.add(new DipCardsTypes(m85600b(content), m85601c(content)));
            }
            String primary = destinationTab.getButton().getPrimary();
            if (primary == null) {
                primary = "";
            }
            DestinationInfoPreviewResponse.Action action = destinationTab.getButton().getAction();
            ClientSideAnalytics clientSideAnalytics = null;
            String value = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
            if (value == null) {
                value = "";
            }
            DestinationInfoPreviewResponse.Action action2 = destinationTab.getButton().getAction();
            if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            arrayList.add(new DipDestinations(name, arrayList2, primary, value, clientSideAnalytics, destinationTab.getInteraction().getClientSideAnalytics()));
        }
        return arrayList;
    }
}
