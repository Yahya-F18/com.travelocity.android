package ez1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WishlistErrorDialog.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lez1/n;", "", "", "heading", "paragraph", PillElement.JSON_PROPERTY_LABEL, "Lke/l;", "analyticsClick", "analyticsImpression", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lke/l;", "getAnalyticsClick", "()Lke/l;", "e", "getAnalyticsImpression", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.n, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class WishlistErrorDialog {

    /* renamed from: f */
    public static final int f94725f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paragraph;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analyticsClick;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analyticsImpression;

    public WishlistErrorDialog(@NotNull String heading, @NotNull String paragraph, @NotNull String label, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(label, "label");
        this.heading = heading;
        this.paragraph = paragraph;
        this.label = label;
        this.analyticsClick = clientSideAnalytics;
        this.analyticsImpression = clientSideAnalytics2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistErrorDialog)) {
            return false;
        }
        WishlistErrorDialog wishlistErrorDialog = (WishlistErrorDialog) other;
        return Intrinsics.m123810e(this.heading, wishlistErrorDialog.heading) && Intrinsics.m123810e(this.paragraph, wishlistErrorDialog.paragraph) && Intrinsics.m123810e(this.label, wishlistErrorDialog.label) && Intrinsics.m123810e(this.analyticsClick, wishlistErrorDialog.analyticsClick) && Intrinsics.m123810e(this.analyticsImpression, wishlistErrorDialog.analyticsImpression);
    }

    public int hashCode() {
        int iHashCode = ((((this.heading.hashCode() * 31) + this.paragraph.hashCode()) * 31) + this.label.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analyticsClick;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.analyticsImpression;
        return iHashCode2 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WishlistErrorDialog(heading=" + this.heading + ", paragraph=" + this.paragraph + ", label=" + this.label + ", analyticsClick=" + this.analyticsClick + ", analyticsImpression=" + this.analyticsImpression + ")";
    }

    public /* synthetic */ WishlistErrorDialog(String str, String str2, String str3, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? null : clientSideAnalytics, (i14 & 16) != 0 ? null : clientSideAnalytics2);
    }
}
