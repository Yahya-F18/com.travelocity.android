package jx1;

import ck.DealsShoppingProductJoinListContainer;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EgdsSearchFormTravelersField;
import tj.DealsLink;

/* compiled from: DealsSearchFormData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u000eB9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJL\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b \u0010'¨\u0006("}, m122960d2 = {"Ljx1/b;", "", "Ln10/a;", "locationField", "Lq10/k1;", "travelersField", "", "searchButtonText", "Ljx1/b$a;", "searchFormLink", "Lke/m4;", "impressionAnalytics", "<init>", "(Ln10/a;Lq10/k1;Ljava/lang/String;Ljx1/b$a;Lke/m4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln10/a;Lq10/k1;Ljava/lang/String;Ljx1/b$a;Lke/m4;)Ljx1/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ln10/a;", "d", "()Ln10/a;", "b", "Lq10/k1;", "g", "()Lq10/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "Ljx1/b$a;", PhoneLaunchActivity.TAG, "()Ljx1/b$a;", "Lke/m4;", "()Lke/m4;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jx1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsSearchFormData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField locationField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormTravelersField travelersField;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String searchButtonText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DealsSearchFormLink searchFormLink;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UisPrimeClientSideAnalytics impressionAnalytics;

    /* compiled from: DealsSearchFormData.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ljx1/b$a;", "", "", "Ltj/d;", "searchFormLinkData", "Lck/p$b;", "searchFormAction", "<init>", "(Ljava/util/List;Lck/p$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lck/p$b;", "()Lck/p$b;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jx1.b$a, reason: from toString */
    public static final /* data */ class DealsSearchFormLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DealsLink> searchFormLinkData;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay searchFormAction;

        public DealsSearchFormLink(@NotNull List<DealsLink> searchFormLinkData, DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay) {
            Intrinsics.checkNotNullParameter(searchFormLinkData, "searchFormLinkData");
            this.searchFormLinkData = searchFormLinkData;
            this.searchFormAction = onShoppingNavigateToOverlay;
        }

        /* renamed from: a, reason: from getter */
        public final DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay getSearchFormAction() {
            return this.searchFormAction;
        }

        @NotNull
        /* renamed from: b */
        public final List<DealsLink> m114911b() {
            return this.searchFormLinkData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DealsSearchFormLink)) {
                return false;
            }
            DealsSearchFormLink dealsSearchFormLink = (DealsSearchFormLink) other;
            return Intrinsics.m123810e(this.searchFormLinkData, dealsSearchFormLink.searchFormLinkData) && Intrinsics.m123810e(this.searchFormAction, dealsSearchFormLink.searchFormAction);
        }

        public int hashCode() {
            int iHashCode = this.searchFormLinkData.hashCode() * 31;
            DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = this.searchFormAction;
            return iHashCode + (onShoppingNavigateToOverlay == null ? 0 : onShoppingNavigateToOverlay.hashCode());
        }

        @NotNull
        public String toString() {
            return "DealsSearchFormLink(searchFormLinkData=" + this.searchFormLinkData + ", searchFormAction=" + this.searchFormAction + ")";
        }
    }

    public DealsSearchFormData(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormTravelersField egdsSearchFormTravelersField, String str, DealsSearchFormLink dealsSearchFormLink, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        this.locationField = egdsSearchFormLocationField;
        this.travelersField = egdsSearchFormTravelersField;
        this.searchButtonText = str;
        this.searchFormLink = dealsSearchFormLink;
        this.impressionAnalytics = uisPrimeClientSideAnalytics;
    }

    /* renamed from: b */
    public static /* synthetic */ DealsSearchFormData m114903b(DealsSearchFormData dealsSearchFormData, EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormTravelersField egdsSearchFormTravelersField, String str, DealsSearchFormLink dealsSearchFormLink, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormLocationField = dealsSearchFormData.locationField;
        }
        if ((i14 & 2) != 0) {
            egdsSearchFormTravelersField = dealsSearchFormData.travelersField;
        }
        if ((i14 & 4) != 0) {
            str = dealsSearchFormData.searchButtonText;
        }
        if ((i14 & 8) != 0) {
            dealsSearchFormLink = dealsSearchFormData.searchFormLink;
        }
        if ((i14 & 16) != 0) {
            uisPrimeClientSideAnalytics = dealsSearchFormData.impressionAnalytics;
        }
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics2 = uisPrimeClientSideAnalytics;
        String str2 = str;
        return dealsSearchFormData.m114904a(egdsSearchFormLocationField, egdsSearchFormTravelersField, str2, dealsSearchFormLink, uisPrimeClientSideAnalytics2);
    }

    @NotNull
    /* renamed from: a */
    public final DealsSearchFormData m114904a(EgdsSearchFormLocationField locationField, EgdsSearchFormTravelersField travelersField, String searchButtonText, DealsSearchFormLink searchFormLink, UisPrimeClientSideAnalytics impressionAnalytics) {
        return new DealsSearchFormData(locationField, travelersField, searchButtonText, searchFormLink, impressionAnalytics);
    }

    /* renamed from: c, reason: from getter */
    public final UisPrimeClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsSearchFormLocationField getLocationField() {
        return this.locationField;
    }

    /* renamed from: e, reason: from getter */
    public final String getSearchButtonText() {
        return this.searchButtonText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsSearchFormData)) {
            return false;
        }
        DealsSearchFormData dealsSearchFormData = (DealsSearchFormData) other;
        return Intrinsics.m123810e(this.locationField, dealsSearchFormData.locationField) && Intrinsics.m123810e(this.travelersField, dealsSearchFormData.travelersField) && Intrinsics.m123810e(this.searchButtonText, dealsSearchFormData.searchButtonText) && Intrinsics.m123810e(this.searchFormLink, dealsSearchFormData.searchFormLink) && Intrinsics.m123810e(this.impressionAnalytics, dealsSearchFormData.impressionAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final DealsSearchFormLink getSearchFormLink() {
        return this.searchFormLink;
    }

    /* renamed from: g, reason: from getter */
    public final EgdsSearchFormTravelersField getTravelersField() {
        return this.travelersField;
    }

    public int hashCode() {
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.locationField;
        int iHashCode = (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode()) * 31;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.travelersField;
        int iHashCode2 = (iHashCode + (egdsSearchFormTravelersField == null ? 0 : egdsSearchFormTravelersField.hashCode())) * 31;
        String str = this.searchButtonText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        DealsSearchFormLink dealsSearchFormLink = this.searchFormLink;
        int iHashCode4 = (iHashCode3 + (dealsSearchFormLink == null ? 0 : dealsSearchFormLink.hashCode())) * 31;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.impressionAnalytics;
        return iHashCode4 + (uisPrimeClientSideAnalytics != null ? uisPrimeClientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DealsSearchFormData(locationField=" + this.locationField + ", travelersField=" + this.travelersField + ", searchButtonText=" + this.searchButtonText + ", searchFormLink=" + this.searchFormLink + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
