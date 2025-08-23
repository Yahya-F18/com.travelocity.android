package ez1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lez1/i;", "", "Ldn/k2;", "deleteDotsAnalytics", "", "deleteIcon", "", "Lez1/h;", "bottomMenu", "<init>", "(Ldn/k2;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldn/k2;", "b", "()Ldn/k2;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.i, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class UserCardAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final DestinationRecommendationAnalytics deleteDotsAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String deleteIcon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<UserActionItem> bottomMenu;

    public UserCardAction(DestinationRecommendationAnalytics destinationRecommendationAnalytics, String str, List<UserActionItem> list) {
        this.deleteDotsAnalytics = destinationRecommendationAnalytics;
        this.deleteIcon = str;
        this.bottomMenu = list;
    }

    /* renamed from: a */
    public final List<UserActionItem> m77456a() {
        return this.bottomMenu;
    }

    /* renamed from: b, reason: from getter */
    public final DestinationRecommendationAnalytics getDeleteDotsAnalytics() {
        return this.deleteDotsAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getDeleteIcon() {
        return this.deleteIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserCardAction)) {
            return false;
        }
        UserCardAction userCardAction = (UserCardAction) other;
        return Intrinsics.m123810e(this.deleteDotsAnalytics, userCardAction.deleteDotsAnalytics) && Intrinsics.m123810e(this.deleteIcon, userCardAction.deleteIcon) && Intrinsics.m123810e(this.bottomMenu, userCardAction.bottomMenu);
    }

    public int hashCode() {
        DestinationRecommendationAnalytics destinationRecommendationAnalytics = this.deleteDotsAnalytics;
        int iHashCode = (destinationRecommendationAnalytics == null ? 0 : destinationRecommendationAnalytics.hashCode()) * 31;
        String str = this.deleteIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<UserActionItem> list = this.bottomMenu;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserCardAction(deleteDotsAnalytics=" + this.deleteDotsAnalytics + ", deleteIcon=" + this.deleteIcon + ", bottomMenu=" + this.bottomMenu + ")";
    }
}
