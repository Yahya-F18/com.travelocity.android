package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.List;
import ke.PackageClientsideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ldh1/l;", "Ljava/io/Serializable;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/q2;", "analytics", "", "Lkotlin/Pair;", "adaptExEvent", "Ldh1/s;", "action", "<init>", "(Ljava/lang/String;Lke/q2;Ljava/util/List;Ldh1/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "getAccessibility", "e", "Lke/q2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/q2;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "b", "()Ljava/util/List;", "g", "Ldh1/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldh1/s;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackageSearchCardAction implements Serializable {

    /* renamed from: h */
    public static final int f75529h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PackageClientsideAnalytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Pair<String, String>> adaptExEvent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PackageSearchCardMultiItemShoppingAction action;

    public PackageSearchCardAction(@NotNull String accessibility, PackageClientsideAnalytics packageClientsideAnalytics, @NotNull List<Pair<String, String>> adaptExEvent, PackageSearchCardMultiItemShoppingAction packageSearchCardMultiItemShoppingAction) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(adaptExEvent, "adaptExEvent");
        this.accessibility = accessibility;
        this.analytics = packageClientsideAnalytics;
        this.adaptExEvent = adaptExEvent;
        this.action = packageSearchCardMultiItemShoppingAction;
    }

    /* renamed from: a, reason: from getter */
    public final PackageSearchCardMultiItemShoppingAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b */
    public final List<Pair<String, String>> m64109b() {
        return this.adaptExEvent;
    }

    /* renamed from: c, reason: from getter */
    public final PackageClientsideAnalytics getAnalytics() {
        return this.analytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchCardAction)) {
            return false;
        }
        PackageSearchCardAction packageSearchCardAction = (PackageSearchCardAction) other;
        return Intrinsics.m123810e(this.accessibility, packageSearchCardAction.accessibility) && Intrinsics.m123810e(this.analytics, packageSearchCardAction.analytics) && Intrinsics.m123810e(this.adaptExEvent, packageSearchCardAction.adaptExEvent) && Intrinsics.m123810e(this.action, packageSearchCardAction.action);
    }

    public int hashCode() {
        int iHashCode = this.accessibility.hashCode() * 31;
        PackageClientsideAnalytics packageClientsideAnalytics = this.analytics;
        int iHashCode2 = (((iHashCode + (packageClientsideAnalytics == null ? 0 : packageClientsideAnalytics.hashCode())) * 31) + this.adaptExEvent.hashCode()) * 31;
        PackageSearchCardMultiItemShoppingAction packageSearchCardMultiItemShoppingAction = this.action;
        return iHashCode2 + (packageSearchCardMultiItemShoppingAction != null ? packageSearchCardMultiItemShoppingAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackageSearchCardAction(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", adaptExEvent=" + this.adaptExEvent + ", action=" + this.action + ")";
    }
}
