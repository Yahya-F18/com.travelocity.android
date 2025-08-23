package sq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialShareButtonData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lsq2/h;", "", "Lsq2/f;", "socialShareButtonAnalyticsData", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lsq2/f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsq2/f;", "getSocialShareButtonAnalyticsData", "()Lsq2/f;", "b", "Ljava/lang/String;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sq2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SocialShareButtonErrorAnalyticsData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialShareButtonAnalyticsData socialShareButtonAnalyticsData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    public SocialShareButtonErrorAnalyticsData(@NotNull SocialShareButtonAnalyticsData socialShareButtonAnalyticsData, @NotNull String text) {
        Intrinsics.checkNotNullParameter(socialShareButtonAnalyticsData, "socialShareButtonAnalyticsData");
        Intrinsics.checkNotNullParameter(text, "text");
        this.socialShareButtonAnalyticsData = socialShareButtonAnalyticsData;
        this.text = text;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareButtonErrorAnalyticsData)) {
            return false;
        }
        SocialShareButtonErrorAnalyticsData socialShareButtonErrorAnalyticsData = (SocialShareButtonErrorAnalyticsData) other;
        return Intrinsics.m123810e(this.socialShareButtonAnalyticsData, socialShareButtonErrorAnalyticsData.socialShareButtonAnalyticsData) && Intrinsics.m123810e(this.text, socialShareButtonErrorAnalyticsData.text);
    }

    public int hashCode() {
        return (this.socialShareButtonAnalyticsData.hashCode() * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialShareButtonErrorAnalyticsData(socialShareButtonAnalyticsData=" + this.socialShareButtonAnalyticsData + ", text=" + this.text + ")";
    }
}
