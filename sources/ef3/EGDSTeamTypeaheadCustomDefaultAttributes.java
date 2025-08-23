package ef3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamTypeaheadCustomDefaultAttributes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lef3/b;", "", "", "inputPlaceholder", "myLocationLabel", "announcementLabel", "googleAttributeDescription", "Lef3/i;", "emptyResultAttributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lef3/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lef3/i;", "()Lef3/i;", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ef3.b, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class EGDSTeamTypeaheadCustomDefaultAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputPlaceholder;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String myLocationLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String announcementLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String googleAttributeDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EmptyResultAttributes emptyResultAttributes;

    public EGDSTeamTypeaheadCustomDefaultAttributes(@NotNull String inputPlaceholder, @NotNull String myLocationLabel, @NotNull String announcementLabel, String str, EmptyResultAttributes emptyResultAttributes) {
        Intrinsics.checkNotNullParameter(inputPlaceholder, "inputPlaceholder");
        Intrinsics.checkNotNullParameter(myLocationLabel, "myLocationLabel");
        Intrinsics.checkNotNullParameter(announcementLabel, "announcementLabel");
        this.inputPlaceholder = inputPlaceholder;
        this.myLocationLabel = myLocationLabel;
        this.announcementLabel = announcementLabel;
        this.googleAttributeDescription = str;
        this.emptyResultAttributes = emptyResultAttributes;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnnouncementLabel() {
        return this.announcementLabel;
    }

    /* renamed from: b, reason: from getter */
    public final EmptyResultAttributes getEmptyResultAttributes() {
        return this.emptyResultAttributes;
    }

    /* renamed from: c, reason: from getter */
    public final String getGoogleAttributeDescription() {
        return this.googleAttributeDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getInputPlaceholder() {
        return this.inputPlaceholder;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMyLocationLabel() {
        return this.myLocationLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamTypeaheadCustomDefaultAttributes)) {
            return false;
        }
        EGDSTeamTypeaheadCustomDefaultAttributes eGDSTeamTypeaheadCustomDefaultAttributes = (EGDSTeamTypeaheadCustomDefaultAttributes) other;
        return Intrinsics.m123810e(this.inputPlaceholder, eGDSTeamTypeaheadCustomDefaultAttributes.inputPlaceholder) && Intrinsics.m123810e(this.myLocationLabel, eGDSTeamTypeaheadCustomDefaultAttributes.myLocationLabel) && Intrinsics.m123810e(this.announcementLabel, eGDSTeamTypeaheadCustomDefaultAttributes.announcementLabel) && Intrinsics.m123810e(this.googleAttributeDescription, eGDSTeamTypeaheadCustomDefaultAttributes.googleAttributeDescription) && Intrinsics.m123810e(this.emptyResultAttributes, eGDSTeamTypeaheadCustomDefaultAttributes.emptyResultAttributes);
    }

    public int hashCode() {
        int iHashCode = ((((this.inputPlaceholder.hashCode() * 31) + this.myLocationLabel.hashCode()) * 31) + this.announcementLabel.hashCode()) * 31;
        String str = this.googleAttributeDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EmptyResultAttributes emptyResultAttributes = this.emptyResultAttributes;
        return iHashCode2 + (emptyResultAttributes != null ? emptyResultAttributes.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamTypeaheadCustomDefaultAttributes(inputPlaceholder=" + this.inputPlaceholder + ", myLocationLabel=" + this.myLocationLabel + ", announcementLabel=" + this.announcementLabel + ", googleAttributeDescription=" + this.googleAttributeDescription + ", emptyResultAttributes=" + this.emptyResultAttributes + ")";
    }

    public /* synthetic */ EGDSTeamTypeaheadCustomDefaultAttributes(String str, String str2, String str3, String str4, EmptyResultAttributes emptyResultAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : emptyResultAttributes);
    }
}
