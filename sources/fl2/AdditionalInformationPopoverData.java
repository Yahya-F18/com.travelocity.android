package fl2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopover;
import p587rx.PricePresentationAdditionalInformationPopover;

/* compiled from: AdditionalInformationPopoverData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u0019\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001e\u0010&R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\u001c\u0010&¨\u0006("}, m122960d2 = {"Lfl2/a;", "", "", "primary", "closeLabel", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/l;", "analytics", "", "Lrx/q6$b;", "enrichedSecondariesDeprecated", "Lrx/cd$b;", "enrichedSecondaries", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/l;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPrimary", "b", "getCloseLabel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "d", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lke/l;", "()Lke/l;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fl2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class AdditionalInformationPopoverData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String closeLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AdditionalInformationPopover.EnrichedSecondary> enrichedSecondariesDeprecated;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PricePresentationAdditionalInformationPopover.EnrichedSecondary> enrichedSecondaries;

    public AdditionalInformationPopoverData(String str, String str2, Icon icon, ClientSideAnalytics clientSideAnalytics, @NotNull List<AdditionalInformationPopover.EnrichedSecondary> enrichedSecondariesDeprecated, @NotNull List<PricePresentationAdditionalInformationPopover.EnrichedSecondary> enrichedSecondaries) {
        Intrinsics.checkNotNullParameter(enrichedSecondariesDeprecated, "enrichedSecondariesDeprecated");
        Intrinsics.checkNotNullParameter(enrichedSecondaries, "enrichedSecondaries");
        this.primary = str;
        this.closeLabel = str2;
        this.icon = icon;
        this.analytics = clientSideAnalytics;
        this.enrichedSecondariesDeprecated = enrichedSecondariesDeprecated;
        this.enrichedSecondaries = enrichedSecondaries;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<PricePresentationAdditionalInformationPopover.EnrichedSecondary> m81832b() {
        return this.enrichedSecondaries;
    }

    @NotNull
    /* renamed from: c */
    public final List<AdditionalInformationPopover.EnrichedSecondary> m81833c() {
        return this.enrichedSecondariesDeprecated;
    }

    /* renamed from: d, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalInformationPopoverData)) {
            return false;
        }
        AdditionalInformationPopoverData additionalInformationPopoverData = (AdditionalInformationPopoverData) other;
        return Intrinsics.m123810e(this.primary, additionalInformationPopoverData.primary) && Intrinsics.m123810e(this.closeLabel, additionalInformationPopoverData.closeLabel) && Intrinsics.m123810e(this.icon, additionalInformationPopoverData.icon) && Intrinsics.m123810e(this.analytics, additionalInformationPopoverData.analytics) && Intrinsics.m123810e(this.enrichedSecondariesDeprecated, additionalInformationPopoverData.enrichedSecondariesDeprecated) && Intrinsics.m123810e(this.enrichedSecondaries, additionalInformationPopoverData.enrichedSecondaries);
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.closeLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return ((((iHashCode3 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0)) * 31) + this.enrichedSecondariesDeprecated.hashCode()) * 31) + this.enrichedSecondaries.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdditionalInformationPopoverData(primary=" + this.primary + ", closeLabel=" + this.closeLabel + ", icon=" + this.icon + ", analytics=" + this.analytics + ", enrichedSecondariesDeprecated=" + this.enrichedSecondariesDeprecated + ", enrichedSecondaries=" + this.enrichedSecondaries + ")";
    }
}
