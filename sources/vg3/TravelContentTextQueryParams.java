package vg3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrvavelContentTextRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lvg3/c;", "", "", "contentTopic", "experienceType", "campaignName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vg3.c, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class TravelContentTextQueryParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentTopic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String experienceType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String campaignName;

    public TravelContentTextQueryParams(@NotNull String contentTopic, @NotNull String experienceType, String str) {
        Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        this.contentTopic = contentTopic;
        this.experienceType = experienceType;
        this.campaignName = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getCampaignName() {
        return this.campaignName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getContentTopic() {
        return this.contentTopic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getExperienceType() {
        return this.experienceType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelContentTextQueryParams)) {
            return false;
        }
        TravelContentTextQueryParams travelContentTextQueryParams = (TravelContentTextQueryParams) other;
        return Intrinsics.m123810e(this.contentTopic, travelContentTextQueryParams.contentTopic) && Intrinsics.m123810e(this.experienceType, travelContentTextQueryParams.experienceType) && Intrinsics.m123810e(this.campaignName, travelContentTextQueryParams.campaignName);
    }

    public int hashCode() {
        int iHashCode = ((this.contentTopic.hashCode() * 31) + this.experienceType.hashCode()) * 31;
        String str = this.campaignName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "TravelContentTextQueryParams(contentTopic=" + this.contentTopic + ", experienceType=" + this.experienceType + ", campaignName=" + this.campaignName + ")";
    }
}
