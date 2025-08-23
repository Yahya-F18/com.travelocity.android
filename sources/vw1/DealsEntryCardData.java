package vw1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: DealsEntryCard.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Lvw1/a;", "", "", "heading", "Llq/fi;", "graphic", "buttonLabel", "deeplinkUrl", "Lke/l;", "clickAnalytics", "", "impressionAnalytics", "<init>", "(Ljava/lang/String;Llq/fi;Ljava/lang/String;Ljava/lang/String;Lke/l;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Llq/fi;", "d", "()Llq/fi;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "()Lke/l;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vw1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsEntryCardData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UIGraphicFragment graphic;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deeplinkUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> impressionAnalytics;

    public DealsEntryCardData(@NotNull String heading, @NotNull UIGraphicFragment graphic, @NotNull String buttonLabel, @NotNull String deeplinkUrl, ClientSideAnalytics clientSideAnalytics, @NotNull List<ClientSideAnalytics> impressionAnalytics) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.heading = heading;
        this.graphic = graphic;
        this.buttonLabel = buttonLabel;
        this.deeplinkUrl = deeplinkUrl;
        this.clickAnalytics = clientSideAnalytics;
        this.impressionAnalytics = impressionAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final UIGraphicFragment getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsEntryCardData)) {
            return false;
        }
        DealsEntryCardData dealsEntryCardData = (DealsEntryCardData) other;
        return Intrinsics.m123810e(this.heading, dealsEntryCardData.heading) && Intrinsics.m123810e(this.graphic, dealsEntryCardData.graphic) && Intrinsics.m123810e(this.buttonLabel, dealsEntryCardData.buttonLabel) && Intrinsics.m123810e(this.deeplinkUrl, dealsEntryCardData.deeplinkUrl) && Intrinsics.m123810e(this.clickAnalytics, dealsEntryCardData.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, dealsEntryCardData.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<ClientSideAnalytics> m246354f() {
        return this.impressionAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((((((this.heading.hashCode() * 31) + this.graphic.hashCode()) * 31) + this.buttonLabel.hashCode()) * 31) + this.deeplinkUrl.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clickAnalytics;
        return ((iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.impressionAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealsEntryCardData(heading=" + this.heading + ", graphic=" + this.graphic + ", buttonLabel=" + this.buttonLabel + ", deeplinkUrl=" + this.deeplinkUrl + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
