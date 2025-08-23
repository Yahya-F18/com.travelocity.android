package iw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lw1.AboutYouSectionValue;
import lw1.AccessibilityNeedsSectionValue;
import lw1.DobSectionValue;
import lw1.GenderSectionValue;
import lw1.NameSectionValue;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileFormValue.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b\u001d\u0010'¨\u0006("}, m122960d2 = {"Liw1/a;", "Liw1/i;", "Llw1/d0;", "name", "Llw1/b;", "aboutYou", "Llw1/j;", "dateOfBirth", "Llw1/t;", "gender", "Llw1/d;", "accessibilityNeeds", "<init>", "(Llw1/d0;Llw1/b;Llw1/j;Llw1/t;Llw1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llw1/d0;", "e", "()Llw1/d0;", "b", "Llw1/b;", "()Llw1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llw1/j;", "()Llw1/j;", "d", "Llw1/t;", "()Llw1/t;", "Llw1/d;", "()Llw1/d;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iw1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class BasicInfoProfileFormValue implements InterfaceC35685i {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final NameSectionValue name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AboutYouSectionValue aboutYou;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DobSectionValue dateOfBirth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final GenderSectionValue gender;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AccessibilityNeedsSectionValue accessibilityNeeds;

    public BasicInfoProfileFormValue(@NotNull NameSectionValue name, @NotNull AboutYouSectionValue aboutYou, @NotNull DobSectionValue dateOfBirth, @NotNull GenderSectionValue gender, @NotNull AccessibilityNeedsSectionValue accessibilityNeeds) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(aboutYou, "aboutYou");
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(accessibilityNeeds, "accessibilityNeeds");
        this.name = name;
        this.aboutYou = aboutYou;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.accessibilityNeeds = accessibilityNeeds;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AboutYouSectionValue getAboutYou() {
        return this.aboutYou;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AccessibilityNeedsSectionValue getAccessibilityNeeds() {
        return this.accessibilityNeeds;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DobSectionValue getDateOfBirth() {
        return this.dateOfBirth;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final GenderSectionValue getGender() {
        return this.gender;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final NameSectionValue getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicInfoProfileFormValue)) {
            return false;
        }
        BasicInfoProfileFormValue basicInfoProfileFormValue = (BasicInfoProfileFormValue) other;
        return Intrinsics.m123810e(this.name, basicInfoProfileFormValue.name) && Intrinsics.m123810e(this.aboutYou, basicInfoProfileFormValue.aboutYou) && Intrinsics.m123810e(this.dateOfBirth, basicInfoProfileFormValue.dateOfBirth) && Intrinsics.m123810e(this.gender, basicInfoProfileFormValue.gender) && Intrinsics.m123810e(this.accessibilityNeeds, basicInfoProfileFormValue.accessibilityNeeds);
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.aboutYou.hashCode()) * 31) + this.dateOfBirth.hashCode()) * 31) + this.gender.hashCode()) * 31) + this.accessibilityNeeds.hashCode();
    }

    @NotNull
    public String toString() {
        return "BasicInfoProfileFormValue(name=" + this.name + ", aboutYou=" + this.aboutYou + ", dateOfBirth=" + this.dateOfBirth + ", gender=" + this.gender + ", accessibilityNeeds=" + this.accessibilityNeeds + ")";
    }
}
