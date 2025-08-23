package fr2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ke.ClientSideAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachMarketingCoachMarkContent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lfr2/a;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Lke/w3;", "button", "Lke/l;", "overlayAnalytics", "closeAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/w3;Lke/l;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/w3;", "()Lke/w3;", "Lke/l;", "()Lke/l;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fr2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class AttachMarketingCoachMarkContent {

    /* renamed from: f */
    public static final int f103356f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final UiPrimaryButton button;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics overlayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    public AttachMarketingCoachMarkContent(@NotNull String title, String str, UiPrimaryButton uiPrimaryButton, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.subtitle = str;
        this.button = uiPrimaryButton;
        this.overlayAnalytics = clientSideAnalytics;
        this.closeAnalytics = clientSideAnalytics2;
    }

    /* renamed from: a, reason: from getter */
    public final UiPrimaryButton getButton() {
        return this.button;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getOverlayAnalytics() {
        return this.overlayAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachMarketingCoachMarkContent)) {
            return false;
        }
        AttachMarketingCoachMarkContent attachMarketingCoachMarkContent = (AttachMarketingCoachMarkContent) other;
        return Intrinsics.m123810e(this.title, attachMarketingCoachMarkContent.title) && Intrinsics.m123810e(this.subtitle, attachMarketingCoachMarkContent.subtitle) && Intrinsics.m123810e(this.button, attachMarketingCoachMarkContent.button) && Intrinsics.m123810e(this.overlayAnalytics, attachMarketingCoachMarkContent.overlayAnalytics) && Intrinsics.m123810e(this.closeAnalytics, attachMarketingCoachMarkContent.closeAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UiPrimaryButton uiPrimaryButton = this.button;
        int iHashCode3 = (iHashCode2 + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.overlayAnalytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.closeAnalytics;
        return iHashCode4 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AttachMarketingCoachMarkContent(title=" + this.title + ", subtitle=" + this.subtitle + ", button=" + this.button + ", overlayAnalytics=" + this.overlayAnalytics + ", closeAnalytics=" + this.closeAnalytics + ")";
    }
}
