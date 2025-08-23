package ue2;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.LodgingDialogTriggerMessage;

/* compiled from: ContainerHeadingData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lue2/c;", "", "", "header", "", "texts", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lsy/y5$a;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lsy/y5$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/y5$a;", "()Lsy/y5$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ue2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DisclaimerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> texts;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LodgingDialogTriggerMessage.ClientSideAnalytics impressionAnalytics;

    public DisclaimerData(String str, @NotNull List<String> texts, String str2, LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.header = str;
        this.texts = texts;
        this.buttonText = str2;
        this.impressionAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingDialogTriggerMessage.ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m236793d() {
        return this.texts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisclaimerData)) {
            return false;
        }
        DisclaimerData disclaimerData = (DisclaimerData) other;
        return Intrinsics.m123810e(this.header, disclaimerData.header) && Intrinsics.m123810e(this.texts, disclaimerData.texts) && Intrinsics.m123810e(this.buttonText, disclaimerData.buttonText) && Intrinsics.m123810e(this.impressionAnalytics, disclaimerData.impressionAnalytics);
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.texts.hashCode()) * 31;
        String str2 = this.buttonText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics = this.impressionAnalytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DisclaimerData(header=" + this.header + ", texts=" + this.texts + ", buttonText=" + this.buttonText + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
