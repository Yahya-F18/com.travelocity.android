package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import eb2.InterfaceC24461s;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import s30.TripsChangeSaveItemState;
import s30.TripsSaveActionSheet;
import s30.TripsView;
import st2.C69680f0;
import tv2.C74237f0;
import tv2.C74245j0;
import tz2.InterfaceC74590v;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsSaveCohesionSheetViewData.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00150\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010!\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00150\u001b¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010&\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u0010)R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b4\u0010)R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00107R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b5\u0010:R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b8\u0010=R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b;\u0010:R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b!\u0010?\u001a\u0004\b>\u0010@R$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00102\u001a\u0004\bA\u0010)\"\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Lkb2/m1;", "", "", "description", "heading", "Lza2/c;", "impressionAnalytics", "Lkb2/k;", "primaryButton", "Lkb2/b0;", "savedTripSummarySection", "secondaryButton", "Lkb2/l;", "toolbar", "subscriberId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lza2/c;Lkb2/k;Lkb2/b0;Lkb2/k;Lkb2/l;Ljava/lang/String;)V", "Leb2/p;", "action", "Leb2/s;", "tripsAction", "", "i", "(Leb2/p;Leb2/s;)V", "itemId", "Ls30/ip$i;", "sideEffect", "Lkotlin/Function1;", "Ltv2/j0;", "publishSignal", "h", "(Ljava/lang/String;Ls30/ip$i;Lkotlin/jvm/functions/Function1;)V", "Ltv2/f0;", "g", "Ltz2/v;", "tracking", "Lke/m4;", "analytics", "j", "(Ltz2/v;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getHeading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/c;", "()Lza2/c;", "d", "Lkb2/k;", "()Lkb2/k;", "e", "Lkb2/b0;", "()Lkb2/b0;", PhoneLaunchActivity.TAG, "Lkb2/l;", "()Lkb2/l;", "getSubscriberId", "setSubscriberId", "(Ljava/lang/String;)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.m1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsSaveCohesionSheetViewData {

    /* renamed from: i */
    public static final int f151584i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionAnalytics impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DescriptiveSheetButton primaryButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SavedTripSummarySectionViewData savedTripSummarySection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final DescriptiveSheetButton secondaryButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DescriptiveSheetToolbar toolbar;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public String subscriberId;

    public TripsSaveCohesionSheetViewData(String str, String str2, ClientSideImpressionAnalytics clientSideImpressionAnalytics, DescriptiveSheetButton descriptiveSheetButton, SavedTripSummarySectionViewData savedTripSummarySectionViewData, DescriptiveSheetButton descriptiveSheetButton2, DescriptiveSheetToolbar descriptiveSheetToolbar, String str3) {
        this.description = str;
        this.heading = str2;
        this.impressionAnalytics = clientSideImpressionAnalytics;
        this.primaryButton = descriptiveSheetButton;
        this.savedTripSummarySection = savedTripSummarySectionViewData;
        this.secondaryButton = descriptiveSheetButton2;
        this.toolbar = descriptiveSheetToolbar;
        this.subscriberId = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final DescriptiveSheetButton getPrimaryButton() {
        return this.primaryButton;
    }

    /* renamed from: d, reason: from getter */
    public final SavedTripSummarySectionViewData getSavedTripSummarySection() {
        return this.savedTripSummarySection;
    }

    /* renamed from: e, reason: from getter */
    public final DescriptiveSheetButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveCohesionSheetViewData)) {
            return false;
        }
        TripsSaveCohesionSheetViewData tripsSaveCohesionSheetViewData = (TripsSaveCohesionSheetViewData) other;
        return Intrinsics.m123810e(this.description, tripsSaveCohesionSheetViewData.description) && Intrinsics.m123810e(this.heading, tripsSaveCohesionSheetViewData.heading) && Intrinsics.m123810e(this.impressionAnalytics, tripsSaveCohesionSheetViewData.impressionAnalytics) && Intrinsics.m123810e(this.primaryButton, tripsSaveCohesionSheetViewData.primaryButton) && Intrinsics.m123810e(this.savedTripSummarySection, tripsSaveCohesionSheetViewData.savedTripSummarySection) && Intrinsics.m123810e(this.secondaryButton, tripsSaveCohesionSheetViewData.secondaryButton) && Intrinsics.m123810e(this.toolbar, tripsSaveCohesionSheetViewData.toolbar) && Intrinsics.m123810e(this.subscriberId, tripsSaveCohesionSheetViewData.subscriberId);
    }

    /* renamed from: f, reason: from getter */
    public final DescriptiveSheetToolbar getToolbar() {
        return this.toolbar;
    }

    /* renamed from: g */
    public final void m116765g(@NotNull String itemId, @NotNull TripsView.TripsSideEffect sideEffect, @NotNull Function1<? super C74237f0, Unit> publishSignal) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        Intrinsics.checkNotNullParameter(publishSignal, "publishSignal");
        TripsSaveActionSheet tripsSaveActionSheet = sideEffect.getTripsSaveActionSheet();
        if (tripsSaveActionSheet != null) {
            publishSignal.invoke(new C74237f0(new C74237f0.Payload(C39096n1.m116779e(tripsSaveActionSheet), itemId, this.subscriberId)));
        }
    }

    /* renamed from: h */
    public final void m116766h(@NotNull String itemId, @NotNull TripsView.TripsSideEffect sideEffect, @NotNull Function1<? super C74245j0, Unit> publishSignal) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        Intrinsics.checkNotNullParameter(publishSignal, "publishSignal");
        if (sideEffect.getTripsChangeSaveItemState() != null) {
            TripsChangeSaveItemState tripsChangeSaveItemState = sideEffect.getTripsChangeSaveItemState();
            publishSignal.invoke(new C74245j0(new C74245j0.Payload(tripsChangeSaveItemState != null ? tripsChangeSaveItemState.getToggleState() : false, itemId)));
        }
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideImpressionAnalytics == null ? 0 : clientSideImpressionAnalytics.hashCode())) * 31;
        DescriptiveSheetButton descriptiveSheetButton = this.primaryButton;
        int iHashCode4 = (iHashCode3 + (descriptiveSheetButton == null ? 0 : descriptiveSheetButton.hashCode())) * 31;
        SavedTripSummarySectionViewData savedTripSummarySectionViewData = this.savedTripSummarySection;
        int iHashCode5 = (iHashCode4 + (savedTripSummarySectionViewData == null ? 0 : savedTripSummarySectionViewData.hashCode())) * 31;
        DescriptiveSheetButton descriptiveSheetButton2 = this.secondaryButton;
        int iHashCode6 = (iHashCode5 + (descriptiveSheetButton2 == null ? 0 : descriptiveSheetButton2.hashCode())) * 31;
        DescriptiveSheetToolbar descriptiveSheetToolbar = this.toolbar;
        int iHashCode7 = (iHashCode6 + (descriptiveSheetToolbar == null ? 0 : descriptiveSheetToolbar.hashCode())) * 31;
        String str3 = this.subscriberId;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m116767i(@NotNull AbstractC24458p action, @NotNull InterfaceC24461s tripsAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(tripsAction, "tripsAction");
        tripsAction.mo72259a(action);
    }

    /* renamed from: j */
    public final void m116768j(@NotNull InterfaceC74590v tracking, UisPrimeClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (analytics != null) {
            tracking.trackEvent(analytics.getReferrerId(), analytics.getLinkName(), vr0.f205000g.getRawValue(), C69680f0.m217567D0(analytics.m120756c()));
        }
    }

    @NotNull
    public String toString() {
        return "TripsSaveCohesionSheetViewData(description=" + this.description + ", heading=" + this.heading + ", impressionAnalytics=" + this.impressionAnalytics + ", primaryButton=" + this.primaryButton + ", savedTripSummarySection=" + this.savedTripSummarySection + ", secondaryButton=" + this.secondaryButton + ", toolbar=" + this.toolbar + ", subscriberId=" + this.subscriberId + ")";
    }

    public /* synthetic */ TripsSaveCohesionSheetViewData(String str, String str2, ClientSideImpressionAnalytics clientSideImpressionAnalytics, DescriptiveSheetButton descriptiveSheetButton, SavedTripSummarySectionViewData savedTripSummarySectionViewData, DescriptiveSheetButton descriptiveSheetButton2, DescriptiveSheetToolbar descriptiveSheetToolbar, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, clientSideImpressionAnalytics, descriptiveSheetButton, savedTripSummarySectionViewData, descriptiveSheetButton2, descriptiveSheetToolbar, (i14 & 128) != 0 ? null : str3);
    }
}
