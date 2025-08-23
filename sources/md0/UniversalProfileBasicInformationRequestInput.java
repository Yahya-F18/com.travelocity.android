package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileBasicInformationRequestInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lmd0/et4;", "", "Lma/w0;", "", "accessibilityNeeds", "bio", "Lmd0/bt4;", "dateOfBirth", "gender", "Lmd0/dt4;", "name", "<init>", "(Lma/w0;Lma/w0;Lmd0/bt4;Lma/w0;Lmd0/dt4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bt4;", "()Lmd0/bt4;", "d", "e", "Lmd0/dt4;", "()Lmd0/dt4;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.et4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileBasicInformationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> accessibilityNeeds;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> bio;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileBasicInformationDateOfBirthInput dateOfBirth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> gender;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileBasicInformationNameInput name;

    public UniversalProfileBasicInformationRequestInput(@NotNull AbstractC46506w0<String> accessibilityNeeds, @NotNull AbstractC46506w0<String> bio, @NotNull UniversalProfileBasicInformationDateOfBirthInput dateOfBirth, @NotNull AbstractC46506w0<String> gender, @NotNull UniversalProfileBasicInformationNameInput name) {
        Intrinsics.checkNotNullParameter(accessibilityNeeds, "accessibilityNeeds");
        Intrinsics.checkNotNullParameter(bio, "bio");
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(name, "name");
        this.accessibilityNeeds = accessibilityNeeds;
        this.bio = bio;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.name = name;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m149605a() {
        return this.accessibilityNeeds;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m149606b() {
        return this.bio;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfileBasicInformationDateOfBirthInput getDateOfBirth() {
        return this.dateOfBirth;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m149608d() {
        return this.gender;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final UniversalProfileBasicInformationNameInput getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileBasicInformationRequestInput)) {
            return false;
        }
        UniversalProfileBasicInformationRequestInput universalProfileBasicInformationRequestInput = (UniversalProfileBasicInformationRequestInput) other;
        return Intrinsics.m123810e(this.accessibilityNeeds, universalProfileBasicInformationRequestInput.accessibilityNeeds) && Intrinsics.m123810e(this.bio, universalProfileBasicInformationRequestInput.bio) && Intrinsics.m123810e(this.dateOfBirth, universalProfileBasicInformationRequestInput.dateOfBirth) && Intrinsics.m123810e(this.gender, universalProfileBasicInformationRequestInput.gender) && Intrinsics.m123810e(this.name, universalProfileBasicInformationRequestInput.name);
    }

    public int hashCode() {
        return (((((((this.accessibilityNeeds.hashCode() * 31) + this.bio.hashCode()) * 31) + this.dateOfBirth.hashCode()) * 31) + this.gender.hashCode()) * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileBasicInformationRequestInput(accessibilityNeeds=" + this.accessibilityNeeds + ", bio=" + this.bio + ", dateOfBirth=" + this.dateOfBirth + ", gender=" + this.gender + ", name=" + this.name + ")";
    }
}
