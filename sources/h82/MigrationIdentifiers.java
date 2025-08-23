package h82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47821fm;
import md0.d73;
import org.jetbrains.annotations.NotNull;

/* compiled from: MigrationIdentifiers.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lh82/a;", "", "Lmd0/fm;", "authStepIdentifier", "", "authStepVariant", "cmsToken", "Lmd0/d73;", ULScreensKt.SCENARIO, "<init>", "(Lmd0/fm;Ljava/lang/String;Ljava/lang/String;Lmd0/d73;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fm;", "()Lmd0/fm;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/d73;", "()Lmd0/d73;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h82.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MigrationIdentifiers {

    /* renamed from: e */
    public static final int f118498e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC47821fm authStepIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String authStepVariant;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String cmsToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final d73 scenario;

    public MigrationIdentifiers(EnumC47821fm enumC47821fm, String str, String str2, d73 d73Var) {
        this.authStepIdentifier = enumC47821fm;
        this.authStepVariant = str;
        this.cmsToken = str2;
        this.scenario = d73Var;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC47821fm getAuthStepIdentifier() {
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
    public final d73 getScenario() {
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
        return this.authStepIdentifier == migrationIdentifiers.authStepIdentifier && Intrinsics.m123810e(this.authStepVariant, migrationIdentifiers.authStepVariant) && Intrinsics.m123810e(this.cmsToken, migrationIdentifiers.cmsToken) && this.scenario == migrationIdentifiers.scenario;
    }

    public int hashCode() {
        EnumC47821fm enumC47821fm = this.authStepIdentifier;
        int iHashCode = (enumC47821fm == null ? 0 : enumC47821fm.hashCode()) * 31;
        String str = this.authStepVariant;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cmsToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        d73 d73Var = this.scenario;
        return iHashCode3 + (d73Var != null ? d73Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MigrationIdentifiers(authStepIdentifier=" + this.authStepIdentifier + ", authStepVariant=" + this.authStepVariant + ", cmsToken=" + this.cmsToken + ", scenario=" + this.scenario + ")";
    }
}
