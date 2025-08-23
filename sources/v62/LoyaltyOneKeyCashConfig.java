package v62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardBadge;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyOneKeyCashConfig.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012<\u0010\u000f\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b\u001e\u0010$RM\u0010\u000f\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b \u0010&¨\u0006'"}, m122960d2 = {"Lv62/a;", "", "", "loyaltySubTitle", "loyaltyUrl", "Lge/r7;", "egdsStandardBadge", "Lke/l;", "loyalItemClickedAnalytic", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "url", "clientSideAnalytics", "", "loyaltyClicked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lge/r7;Lke/l;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/r7;", "()Lge/r7;", "Lke/l;", "()Lke/l;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v62.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LoyaltyOneKeyCashConfig {

    /* renamed from: f */
    public static final int f314159f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String loyaltySubTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String loyaltyUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStandardBadge egdsStandardBadge;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics loyalItemClickedAnalytic;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Function2<String, ClientSideAnalytics, Unit> loyaltyClicked;

    /* JADX WARN: Multi-variable type inference failed */
    public LoyaltyOneKeyCashConfig(String str, String str2, EgdsStandardBadge egdsStandardBadge, ClientSideAnalytics clientSideAnalytics, Function2<? super String, ? super ClientSideAnalytics, Unit> function2) {
        this.loyaltySubTitle = str;
        this.loyaltyUrl = str2;
        this.egdsStandardBadge = egdsStandardBadge;
        this.loyalItemClickedAnalytic = clientSideAnalytics;
        this.loyaltyClicked = function2;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStandardBadge getEgdsStandardBadge() {
        return this.egdsStandardBadge;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getLoyalItemClickedAnalytic() {
        return this.loyalItemClickedAnalytic;
    }

    /* renamed from: c */
    public final Function2<String, ClientSideAnalytics, Unit> m242625c() {
        return this.loyaltyClicked;
    }

    /* renamed from: d, reason: from getter */
    public final String getLoyaltySubTitle() {
        return this.loyaltySubTitle;
    }

    /* renamed from: e, reason: from getter */
    public final String getLoyaltyUrl() {
        return this.loyaltyUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyOneKeyCashConfig)) {
            return false;
        }
        LoyaltyOneKeyCashConfig loyaltyOneKeyCashConfig = (LoyaltyOneKeyCashConfig) other;
        return Intrinsics.m123810e(this.loyaltySubTitle, loyaltyOneKeyCashConfig.loyaltySubTitle) && Intrinsics.m123810e(this.loyaltyUrl, loyaltyOneKeyCashConfig.loyaltyUrl) && Intrinsics.m123810e(this.egdsStandardBadge, loyaltyOneKeyCashConfig.egdsStandardBadge) && Intrinsics.m123810e(this.loyalItemClickedAnalytic, loyaltyOneKeyCashConfig.loyalItemClickedAnalytic) && Intrinsics.m123810e(this.loyaltyClicked, loyaltyOneKeyCashConfig.loyaltyClicked);
    }

    public int hashCode() {
        String str = this.loyaltySubTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loyaltyUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        EgdsStandardBadge egdsStandardBadge = this.egdsStandardBadge;
        int iHashCode3 = (iHashCode2 + (egdsStandardBadge == null ? 0 : egdsStandardBadge.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.loyalItemClickedAnalytic;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        Function2<String, ClientSideAnalytics, Unit> function2 = this.loyaltyClicked;
        return iHashCode4 + (function2 != null ? function2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LoyaltyOneKeyCashConfig(loyaltySubTitle=" + this.loyaltySubTitle + ", loyaltyUrl=" + this.loyaltyUrl + ", egdsStandardBadge=" + this.egdsStandardBadge + ", loyalItemClickedAnalytic=" + this.loyalItemClickedAnalytic + ", loyaltyClicked=" + this.loyaltyClicked + ")";
    }
}
