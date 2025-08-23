package ax1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsParagraph;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zw1.DealsInformationSheetData;

/* compiled from: DealsHeaderData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010$\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b#\u0010\u000fR\u001a\u0010)\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006*"}, m122960d2 = {"Lax1/q;", "Lax1/j;", "", "heading", "", "Lge/i6;", "description", "moreInfoTriggerLabel", "Lzw1/a;", "sheet", "Lke/l;", "headerAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lzw1/a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lzw1/a;", PhoneLaunchActivity.TAG, "()Lzw1/a;", "getId", "id", "Lax1/m;", "g", "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.q, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsHeaderData implements InterfaceC5661j {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EgdsParagraph> description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String moreInfoTriggerLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DealsInformationSheetData sheet;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> headerAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    public DealsHeaderData(String str, List<EgdsParagraph> list, String str2, DealsInformationSheetData dealsInformationSheetData, @NotNull List<ClientSideAnalytics> headerAnalytics) {
        Intrinsics.checkNotNullParameter(headerAnalytics, "headerAnalytics");
        this.heading = str;
        this.description = list;
        this.moreInfoTriggerLabel = str2;
        this.sheet = dealsInformationSheetData;
        this.headerAnalytics = headerAnalytics;
        this.id = "deal_listing_header";
        this.itemType = EnumC5664m.f30170g;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    /* renamed from: b */
    public final List<EgdsParagraph> m25876b() {
        return this.description;
    }

    @NotNull
    /* renamed from: c */
    public final List<ClientSideAnalytics> m25877c() {
        return this.headerAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: e, reason: from getter */
    public final String getMoreInfoTriggerLabel() {
        return this.moreInfoTriggerLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsHeaderData)) {
            return false;
        }
        DealsHeaderData dealsHeaderData = (DealsHeaderData) other;
        return Intrinsics.m123810e(this.heading, dealsHeaderData.heading) && Intrinsics.m123810e(this.description, dealsHeaderData.description) && Intrinsics.m123810e(this.moreInfoTriggerLabel, dealsHeaderData.moreInfoTriggerLabel) && Intrinsics.m123810e(this.sheet, dealsHeaderData.sheet) && Intrinsics.m123810e(this.headerAnalytics, dealsHeaderData.headerAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final DealsInformationSheetData getSheet() {
        return this.sheet;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EgdsParagraph> list = this.description;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.moreInfoTriggerLabel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DealsInformationSheetData dealsInformationSheetData = this.sheet;
        return ((iHashCode3 + (dealsInformationSheetData != null ? dealsInformationSheetData.hashCode() : 0)) * 31) + this.headerAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsHeaderData(heading=" + this.heading + ", description=" + this.description + ", moreInfoTriggerLabel=" + this.moreInfoTriggerLabel + ", sheet=" + this.sheet + ", headerAnalytics=" + this.headerAnalytics + ")";
    }
}
