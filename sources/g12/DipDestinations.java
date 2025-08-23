package g12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DipData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b!\u0010 ¨\u0006\""}, m122960d2 = {"Lg12/c;", "", "", "dipDestinationsTitle", "", "Lg12/a;", "dipDestinationsCardsContent", "dipDestinationButton", "dipDestinationButtonAction", "Lke/l;", "dipDestinationButtonAnalytics", "dipTabsAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lke/l;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "()Lke/l;", PhoneLaunchActivity.TAG, "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g12.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DipDestinations {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipDestinationsTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DipCardsTypes> dipDestinationsCardsContent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipDestinationButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipDestinationButtonAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics dipDestinationButtonAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics dipTabsAnalytics;

    public DipDestinations(@NotNull String dipDestinationsTitle, @NotNull List<DipCardsTypes> dipDestinationsCardsContent, @NotNull String dipDestinationButton, @NotNull String dipDestinationButtonAction, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        Intrinsics.checkNotNullParameter(dipDestinationsTitle, "dipDestinationsTitle");
        Intrinsics.checkNotNullParameter(dipDestinationsCardsContent, "dipDestinationsCardsContent");
        Intrinsics.checkNotNullParameter(dipDestinationButton, "dipDestinationButton");
        Intrinsics.checkNotNullParameter(dipDestinationButtonAction, "dipDestinationButtonAction");
        this.dipDestinationsTitle = dipDestinationsTitle;
        this.dipDestinationsCardsContent = dipDestinationsCardsContent;
        this.dipDestinationButton = dipDestinationButton;
        this.dipDestinationButtonAction = dipDestinationButtonAction;
        this.dipDestinationButtonAnalytics = clientSideAnalytics;
        this.dipTabsAnalytics = clientSideAnalytics2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDipDestinationButton() {
        return this.dipDestinationButton;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDipDestinationButtonAction() {
        return this.dipDestinationButtonAction;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getDipDestinationButtonAnalytics() {
        return this.dipDestinationButtonAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final List<DipCardsTypes> m85596d() {
        return this.dipDestinationsCardsContent;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDipDestinationsTitle() {
        return this.dipDestinationsTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DipDestinations)) {
            return false;
        }
        DipDestinations dipDestinations = (DipDestinations) other;
        return Intrinsics.m123810e(this.dipDestinationsTitle, dipDestinations.dipDestinationsTitle) && Intrinsics.m123810e(this.dipDestinationsCardsContent, dipDestinations.dipDestinationsCardsContent) && Intrinsics.m123810e(this.dipDestinationButton, dipDestinations.dipDestinationButton) && Intrinsics.m123810e(this.dipDestinationButtonAction, dipDestinations.dipDestinationButtonAction) && Intrinsics.m123810e(this.dipDestinationButtonAnalytics, dipDestinations.dipDestinationButtonAnalytics) && Intrinsics.m123810e(this.dipTabsAnalytics, dipDestinations.dipTabsAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final ClientSideAnalytics getDipTabsAnalytics() {
        return this.dipTabsAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((((((this.dipDestinationsTitle.hashCode() * 31) + this.dipDestinationsCardsContent.hashCode()) * 31) + this.dipDestinationButton.hashCode()) * 31) + this.dipDestinationButtonAction.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.dipDestinationButtonAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.dipTabsAnalytics;
        return iHashCode2 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DipDestinations(dipDestinationsTitle=" + this.dipDestinationsTitle + ", dipDestinationsCardsContent=" + this.dipDestinationsCardsContent + ", dipDestinationButton=" + this.dipDestinationButton + ", dipDestinationButtonAction=" + this.dipDestinationButtonAction + ", dipDestinationButtonAnalytics=" + this.dipDestinationButtonAnalytics + ", dipTabsAnalytics=" + this.dipTabsAnalytics + ")";
    }
}
