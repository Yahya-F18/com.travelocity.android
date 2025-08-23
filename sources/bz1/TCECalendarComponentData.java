package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lbz1/e;", "", "", "closeAnalytics", "toolbarTitle", "Lbz1/g0;", "textInputSection", "Lbz1/f;", "contentData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbz1/g0;Lbz1/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbz1/g0;", "()Lbz1/g0;", "Lbz1/f;", "()Lbz1/f;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCECalendarComponentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeAnalytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toolbarTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TCETextInputFieldData textInputSection;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TCECalendarContentData contentData;

    public TCECalendarComponentData(@NotNull String closeAnalytics, @NotNull String toolbarTitle, TCETextInputFieldData tCETextInputFieldData, TCECalendarContentData tCECalendarContentData) {
        Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        this.closeAnalytics = closeAnalytics;
        this.toolbarTitle = toolbarTitle;
        this.textInputSection = tCETextInputFieldData;
        this.contentData = tCECalendarContentData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCloseAnalytics() {
        return this.closeAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final TCECalendarContentData getContentData() {
        return this.contentData;
    }

    /* renamed from: c, reason: from getter */
    public final TCETextInputFieldData getTextInputSection() {
        return this.textInputSection;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCECalendarComponentData)) {
            return false;
        }
        TCECalendarComponentData tCECalendarComponentData = (TCECalendarComponentData) other;
        return Intrinsics.m123810e(this.closeAnalytics, tCECalendarComponentData.closeAnalytics) && Intrinsics.m123810e(this.toolbarTitle, tCECalendarComponentData.toolbarTitle) && Intrinsics.m123810e(this.textInputSection, tCECalendarComponentData.textInputSection) && Intrinsics.m123810e(this.contentData, tCECalendarComponentData.contentData);
    }

    public int hashCode() {
        int iHashCode = ((this.closeAnalytics.hashCode() * 31) + this.toolbarTitle.hashCode()) * 31;
        TCETextInputFieldData tCETextInputFieldData = this.textInputSection;
        int iHashCode2 = (iHashCode + (tCETextInputFieldData == null ? 0 : tCETextInputFieldData.hashCode())) * 31;
        TCECalendarContentData tCECalendarContentData = this.contentData;
        return iHashCode2 + (tCECalendarContentData != null ? tCECalendarContentData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TCECalendarComponentData(closeAnalytics=" + this.closeAnalytics + ", toolbarTitle=" + this.toolbarTitle + ", textInputSection=" + this.textInputSection + ", contentData=" + this.contentData + ")";
    }
}
