package g23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MigrationParams.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lg23/b;", "", "", "migrationStepIdentifier", "migrationContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: g23.b, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class MigrationParams {

    /* renamed from: c */
    public static final int f106963c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String migrationStepIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String migrationContext;

    /* JADX WARN: Multi-variable type inference failed */
    public MigrationParams() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMigrationContext() {
        return this.migrationContext;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMigrationStepIdentifier() {
        return this.migrationStepIdentifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationParams)) {
            return false;
        }
        MigrationParams migrationParams = (MigrationParams) other;
        return Intrinsics.m123810e(this.migrationStepIdentifier, migrationParams.migrationStepIdentifier) && Intrinsics.m123810e(this.migrationContext, migrationParams.migrationContext);
    }

    public int hashCode() {
        return (this.migrationStepIdentifier.hashCode() * 31) + this.migrationContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "MigrationParams(migrationStepIdentifier=" + this.migrationStepIdentifier + ", migrationContext=" + this.migrationContext + ")";
    }

    public MigrationParams(@NotNull String migrationStepIdentifier, @NotNull String migrationContext) {
        Intrinsics.checkNotNullParameter(migrationStepIdentifier, "migrationStepIdentifier");
        Intrinsics.checkNotNullParameter(migrationContext, "migrationContext");
        this.migrationStepIdentifier = migrationStepIdentifier;
        this.migrationContext = migrationContext;
    }

    public /* synthetic */ MigrationParams(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2);
    }
}
