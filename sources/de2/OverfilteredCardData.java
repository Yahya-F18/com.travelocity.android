package de2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rc2.FilterData;

/* compiled from: OverfilteredCardData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b\u0019\u0010'¨\u0006("}, m122960d2 = {"Lde2/f;", "", "", "title", "description", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "", "Lrc2/a;", "filters", "Lde2/l;", "removeAllButton", "Lde2/a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/util/List;Lde2/l;Lde2/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "d", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Ljava/util/List;", "()Ljava/util/List;", "e", "Lde2/l;", "()Lde2/l;", "Lde2/a;", "()Lde2/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de2.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class OverfilteredCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<FilterData> filters;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final RemoveAllButton removeAllButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ImpressionEventAnalytics analytics;

    public OverfilteredCardData(String str, String str2, Icon icon, List<FilterData> list, RemoveAllButton removeAllButton, ImpressionEventAnalytics impressionEventAnalytics) {
        this.title = str;
        this.description = str2;
        this.icon = icon;
        this.filters = list;
        this.removeAllButton = removeAllButton;
        this.analytics = impressionEventAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ImpressionEventAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c */
    public final List<FilterData> m63734c() {
        return this.filters;
    }

    /* renamed from: d, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: e, reason: from getter */
    public final RemoveAllButton getRemoveAllButton() {
        return this.removeAllButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverfilteredCardData)) {
            return false;
        }
        OverfilteredCardData overfilteredCardData = (OverfilteredCardData) other;
        return Intrinsics.m123810e(this.title, overfilteredCardData.title) && Intrinsics.m123810e(this.description, overfilteredCardData.description) && Intrinsics.m123810e(this.icon, overfilteredCardData.icon) && Intrinsics.m123810e(this.filters, overfilteredCardData.filters) && Intrinsics.m123810e(this.removeAllButton, overfilteredCardData.removeAllButton) && Intrinsics.m123810e(this.analytics, overfilteredCardData.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        List<FilterData> list = this.filters;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        RemoveAllButton removeAllButton = this.removeAllButton;
        int iHashCode5 = (iHashCode4 + (removeAllButton == null ? 0 : removeAllButton.hashCode())) * 31;
        ImpressionEventAnalytics impressionEventAnalytics = this.analytics;
        return iHashCode5 + (impressionEventAnalytics != null ? impressionEventAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OverfilteredCardData(title=" + this.title + ", description=" + this.description + ", icon=" + this.icon + ", filters=" + this.filters + ", removeAllButton=" + this.removeAllButton + ", analytics=" + this.analytics + ")";
    }
}
