package fl2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopover;
import p587rx.PriceLineText;
import p587rx.PricePresentationAdditionalInformationPopover;

/* compiled from: AdditionalInformationPopoverData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lrx/mc$b;", "Lfl2/a;", "b", "(Lrx/mc$b;)Lfl2/a;", "Lrx/q6;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/q6;)Lfl2/a;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fl2.b */
/* loaded from: classes2.dex */
public final class C27505b {
    @NotNull
    /* renamed from: a */
    public static final AdditionalInformationPopoverData m81835a(@NotNull AdditionalInformationPopover additionalInformationPopover) {
        Intrinsics.checkNotNullParameter(additionalInformationPopover, "<this>");
        String primary = additionalInformationPopover.getPrimary();
        String closeLabel = additionalInformationPopover.getCloseLabel();
        AdditionalInformationPopover.Icon icon = additionalInformationPopover.getIcon();
        Icon icon2 = icon != null ? icon.getIcon() : null;
        AdditionalInformationPopover.Analytics analytics = additionalInformationPopover.getAnalytics();
        return new AdditionalInformationPopoverData(primary, closeLabel, icon2, analytics != null ? analytics.getClientSideAnalytics() : null, additionalInformationPopover.m208773c(), C41063f.m123527n());
    }

    /* renamed from: b */
    public static final AdditionalInformationPopoverData m81836b(@NotNull PriceLineText.AdditionalInformation additionalInformation) {
        Intrinsics.checkNotNullParameter(additionalInformation, "<this>");
        PricePresentationAdditionalInformationPopover pricePresentationAdditionalInformationPopover = additionalInformation.getPricePresentationAdditionalInformationPopover();
        if (pricePresentationAdditionalInformationPopover == null) {
            return null;
        }
        String primary = pricePresentationAdditionalInformationPopover.getPrimary();
        String closeLabel = pricePresentationAdditionalInformationPopover.getCloseLabel();
        PricePresentationAdditionalInformationPopover.Icon icon = pricePresentationAdditionalInformationPopover.getIcon();
        Icon icon2 = icon != null ? icon.getIcon() : null;
        PricePresentationAdditionalInformationPopover.Analytics analytics = pricePresentationAdditionalInformationPopover.getAnalytics();
        return new AdditionalInformationPopoverData(primary, closeLabel, icon2, analytics != null ? analytics.getClientSideAnalytics() : null, C41063f.m123527n(), pricePresentationAdditionalInformationPopover.m208042c());
    }
}
