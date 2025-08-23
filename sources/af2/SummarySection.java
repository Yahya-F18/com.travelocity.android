package af2;

import cd2.LodgingCancellationInfo;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardProductSummarySection;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B±\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b(\u0010-R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b.\u0010:R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b*\u0010;\u001a\u0004\b0\u0010<R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b8\u0010?R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b4\u0010-R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bB\u0010D\u001a\u0004\b=\u0010ER\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b@\u0010HR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b+\u0010K¨\u0006L"}, m122960d2 = {"Laf2/b0;", "", "", "heading", "", "Laf2/y;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Loy/c1$d0;", C20312i.f69494e, "Laf2/a;", "changeActionDialog", "Laf2/b;", "changeActionSheet", "Laf2/z;", "detailsAction", "Laf2/a0;", "detailsLink", "Laf2/h;", "guestRatingSection", "Laf2/f;", "footerMessages", "Laf2/v0;", "vendorIcon", "Loy/m5$j;", "highlightMessages", "Loy/m5$t;", "topRatedSentiment", "Lcd2/i;", "cancellationInfo", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Laf2/a;Laf2/b;Laf2/z;Laf2/a0;Laf2/h;Ljava/util/List;Laf2/v0;Loy/m5$j;Loy/m5$t;Lcd2/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "d", "Laf2/a;", "getChangeActionDialog", "()Laf2/a;", "e", "Laf2/b;", "getChangeActionSheet", "()Laf2/b;", PhoneLaunchActivity.TAG, "Laf2/z;", "()Laf2/z;", "Laf2/a0;", "()Laf2/a0;", "h", "Laf2/h;", "()Laf2/h;", "j", "Laf2/v0;", "k", "()Laf2/v0;", "Loy/m5$j;", "()Loy/m5$j;", "l", "Loy/m5$t;", "()Loy/m5$t;", "m", "Lcd2/i;", "()Lcd2/i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.b0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SummarySection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ProductAmenity> amenities;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<LodgingCard.Message> messages;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ChangeActionDialog changeActionDialog;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ChangeActionSheet changeActionSheet;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PropertyDialogAction detailsAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PropertyLink detailsLink;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final GuestRatingSection guestRatingSection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FooterMessageData> footerMessages;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final VendorIcon vendorIcon;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final LodgingCardProductSummarySection.HighlightMessages highlightMessages;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final LodgingCardProductSummarySection.TopRatedSentimentV2 topRatedSentiment;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final LodgingCancellationInfo cancellationInfo;

    public SummarySection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    @NotNull
    /* renamed from: a */
    public final List<ProductAmenity> m2504a() {
        return this.amenities;
    }

    /* renamed from: b, reason: from getter */
    public final LodgingCancellationInfo getCancellationInfo() {
        return this.cancellationInfo;
    }

    /* renamed from: c, reason: from getter */
    public final PropertyDialogAction getDetailsAction() {
        return this.detailsAction;
    }

    /* renamed from: d, reason: from getter */
    public final PropertyLink getDetailsLink() {
        return this.detailsLink;
    }

    @NotNull
    /* renamed from: e */
    public final List<FooterMessageData> m2508e() {
        return this.footerMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummarySection)) {
            return false;
        }
        SummarySection summarySection = (SummarySection) other;
        return Intrinsics.m123810e(this.heading, summarySection.heading) && Intrinsics.m123810e(this.amenities, summarySection.amenities) && Intrinsics.m123810e(this.messages, summarySection.messages) && Intrinsics.m123810e(this.changeActionDialog, summarySection.changeActionDialog) && Intrinsics.m123810e(this.changeActionSheet, summarySection.changeActionSheet) && Intrinsics.m123810e(this.detailsAction, summarySection.detailsAction) && Intrinsics.m123810e(this.detailsLink, summarySection.detailsLink) && Intrinsics.m123810e(this.guestRatingSection, summarySection.guestRatingSection) && Intrinsics.m123810e(this.footerMessages, summarySection.footerMessages) && Intrinsics.m123810e(this.vendorIcon, summarySection.vendorIcon) && Intrinsics.m123810e(this.highlightMessages, summarySection.highlightMessages) && Intrinsics.m123810e(this.topRatedSentiment, summarySection.topRatedSentiment) && Intrinsics.m123810e(this.cancellationInfo, summarySection.cancellationInfo);
    }

    /* renamed from: f, reason: from getter */
    public final GuestRatingSection getGuestRatingSection() {
        return this.guestRatingSection;
    }

    /* renamed from: g, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: h, reason: from getter */
    public final LodgingCardProductSummarySection.HighlightMessages getHighlightMessages() {
        return this.highlightMessages;
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.amenities.hashCode()) * 31;
        List<LodgingCard.Message> list = this.messages;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ChangeActionDialog changeActionDialog = this.changeActionDialog;
        int iHashCode3 = (iHashCode2 + (changeActionDialog == null ? 0 : changeActionDialog.hashCode())) * 31;
        ChangeActionSheet changeActionSheet = this.changeActionSheet;
        int iHashCode4 = (iHashCode3 + (changeActionSheet == null ? 0 : changeActionSheet.hashCode())) * 31;
        PropertyDialogAction propertyDialogAction = this.detailsAction;
        int iHashCode5 = (iHashCode4 + (propertyDialogAction == null ? 0 : propertyDialogAction.hashCode())) * 31;
        PropertyLink propertyLink = this.detailsLink;
        int iHashCode6 = (iHashCode5 + (propertyLink == null ? 0 : propertyLink.hashCode())) * 31;
        GuestRatingSection guestRatingSection = this.guestRatingSection;
        int iHashCode7 = (((iHashCode6 + (guestRatingSection == null ? 0 : guestRatingSection.hashCode())) * 31) + this.footerMessages.hashCode()) * 31;
        VendorIcon vendorIcon = this.vendorIcon;
        int iHashCode8 = (iHashCode7 + (vendorIcon == null ? 0 : vendorIcon.hashCode())) * 31;
        LodgingCardProductSummarySection.HighlightMessages jVar = this.highlightMessages;
        int iHashCode9 = (iHashCode8 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        LodgingCardProductSummarySection.TopRatedSentimentV2 tVar = this.topRatedSentiment;
        int iHashCode10 = (iHashCode9 + (tVar == null ? 0 : tVar.hashCode())) * 31;
        LodgingCancellationInfo lodgingCancellationInfo = this.cancellationInfo;
        return iHashCode10 + (lodgingCancellationInfo != null ? lodgingCancellationInfo.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<LodgingCard.Message> m2512i() {
        return this.messages;
    }

    /* renamed from: j, reason: from getter */
    public final LodgingCardProductSummarySection.TopRatedSentimentV2 getTopRatedSentiment() {
        return this.topRatedSentiment;
    }

    /* renamed from: k, reason: from getter */
    public final VendorIcon getVendorIcon() {
        return this.vendorIcon;
    }

    @NotNull
    public String toString() {
        return "SummarySection(heading=" + this.heading + ", amenities=" + this.amenities + ", messages=" + this.messages + ", changeActionDialog=" + this.changeActionDialog + ", changeActionSheet=" + this.changeActionSheet + ", detailsAction=" + this.detailsAction + ", detailsLink=" + this.detailsLink + ", guestRatingSection=" + this.guestRatingSection + ", footerMessages=" + this.footerMessages + ", vendorIcon=" + this.vendorIcon + ", highlightMessages=" + this.highlightMessages + ", topRatedSentiment=" + this.topRatedSentiment + ", cancellationInfo=" + this.cancellationInfo + ")";
    }

    public SummarySection(String str, @NotNull List<ProductAmenity> amenities, List<LodgingCard.Message> list, ChangeActionDialog changeActionDialog, ChangeActionSheet changeActionSheet, PropertyDialogAction propertyDialogAction, PropertyLink propertyLink, GuestRatingSection guestRatingSection, @NotNull List<FooterMessageData> footerMessages, VendorIcon vendorIcon, LodgingCardProductSummarySection.HighlightMessages jVar, LodgingCardProductSummarySection.TopRatedSentimentV2 tVar, LodgingCancellationInfo lodgingCancellationInfo) {
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        Intrinsics.checkNotNullParameter(footerMessages, "footerMessages");
        this.heading = str;
        this.amenities = amenities;
        this.messages = list;
        this.changeActionDialog = changeActionDialog;
        this.changeActionSheet = changeActionSheet;
        this.detailsAction = propertyDialogAction;
        this.detailsLink = propertyLink;
        this.guestRatingSection = guestRatingSection;
        this.footerMessages = footerMessages;
        this.vendorIcon = vendorIcon;
        this.highlightMessages = jVar;
        this.topRatedSentiment = tVar;
        this.cancellationInfo = lodgingCancellationInfo;
    }

    public /* synthetic */ SummarySection(String str, List list, List list2, ChangeActionDialog changeActionDialog, ChangeActionSheet changeActionSheet, PropertyDialogAction propertyDialogAction, PropertyLink propertyLink, GuestRatingSection guestRatingSection, List list3, VendorIcon vendorIcon, LodgingCardProductSummarySection.HighlightMessages jVar, LodgingCardProductSummarySection.TopRatedSentimentV2 tVar, LodgingCancellationInfo lodgingCancellationInfo, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? C41063f.m123527n() : list, (i14 & 4) != 0 ? null : list2, (i14 & 8) != 0 ? null : changeActionDialog, (i14 & 16) != 0 ? null : changeActionSheet, (i14 & 32) != 0 ? null : propertyDialogAction, (i14 & 64) != 0 ? null : propertyLink, (i14 & 128) != 0 ? null : guestRatingSection, (i14 & 256) != 0 ? C41063f.m123527n() : list3, (i14 & 512) != 0 ? null : vendorIcon, (i14 & 1024) != 0 ? null : jVar, (i14 & 2048) != 0 ? null : tVar, (i14 & 4096) != 0 ? null : lodgingCancellationInfo);
    }
}
