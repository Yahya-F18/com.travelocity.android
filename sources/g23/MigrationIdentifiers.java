package g23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.EnumC71299a;

/* compiled from: MigrationIdentifiers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lg23/a;", "", "Lt03/a;", "authStepIdentifier", "", "cmsToken", ULScreensKt.SCENARIO, "authStepVariant", "redirectURL", "<init>", "(Lt03/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt03/a;", "()Lt03/a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "getRedirectURL", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: g23.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class MigrationIdentifiers {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC71299a authStepIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String cmsToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String scenario;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String authStepVariant;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String redirectURL;

    public MigrationIdentifiers(EnumC71299a enumC71299a, String str, String str2, String str3, String str4) {
        this.authStepIdentifier = enumC71299a;
        this.cmsToken = str;
        this.scenario = str2;
        this.authStepVariant = str3;
        this.redirectURL = str4;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC71299a getAuthStepIdentifier() {
        return this.authStepIdentifier;
    }

    /* renamed from: b, reason: from getter */
    public final String getAuthStepVariant() {
        return this.authStepVariant;
    }

    /* renamed from: c, reason: from getter */
    public final String getCmsToken() {
        return this.cmsToken;
    }

    /* renamed from: d, reason: from getter */
    public final String getScenario() {
        return this.scenario;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationIdentifiers)) {
            return false;
        }
        MigrationIdentifiers migrationIdentifiers = (MigrationIdentifiers) other;
        return this.authStepIdentifier == migrationIdentifiers.authStepIdentifier && Intrinsics.m123810e(this.cmsToken, migrationIdentifiers.cmsToken) && Intrinsics.m123810e(this.scenario, migrationIdentifiers.scenario) && Intrinsics.m123810e(this.authStepVariant, migrationIdentifiers.authStepVariant) && Intrinsics.m123810e(this.redirectURL, migrationIdentifiers.redirectURL);
    }

    public int hashCode() {
        EnumC71299a enumC71299a = this.authStepIdentifier;
        int iHashCode = (enumC71299a == null ? 0 : enumC71299a.hashCode()) * 31;
        String str = this.cmsToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.scenario;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authStepVariant;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.redirectURL;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MigrationIdentifiers(authStepIdentifier=" + this.authStepIdentifier + ", cmsToken=" + this.cmsToken + ", scenario=" + this.scenario + ", authStepVariant=" + this.authStepVariant + ", redirectURL=" + this.redirectURL + ")";
    }

    public /* synthetic */ MigrationIdentifiers(EnumC71299a enumC71299a, String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC71299a, str, str2, str3, (i14 & 16) != 0 ? null : str4);
    }
}
