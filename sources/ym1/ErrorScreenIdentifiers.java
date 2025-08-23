package ym1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UnrecoverableErrorTracking.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lym1/a;", "", "", "token", "module", "description", "reasonUrn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ym1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ErrorScreenIdentifiers {

    /* renamed from: e */
    public static final int f353588e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String token;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String module;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String reasonUrn;

    public ErrorScreenIdentifiers() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getModule() {
        return this.module;
    }

    /* renamed from: c, reason: from getter */
    public final String getReasonUrn() {
        return this.reasonUrn;
    }

    /* renamed from: d, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorScreenIdentifiers)) {
            return false;
        }
        ErrorScreenIdentifiers errorScreenIdentifiers = (ErrorScreenIdentifiers) other;
        return Intrinsics.m123810e(this.token, errorScreenIdentifiers.token) && Intrinsics.m123810e(this.module, errorScreenIdentifiers.module) && Intrinsics.m123810e(this.description, errorScreenIdentifiers.description) && Intrinsics.m123810e(this.reasonUrn, errorScreenIdentifiers.reasonUrn);
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.module.hashCode()) * 31) + this.description.hashCode()) * 31;
        String str2 = this.reasonUrn;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorScreenIdentifiers(token=" + this.token + ", module=" + this.module + ", description=" + this.description + ", reasonUrn=" + this.reasonUrn + ")";
    }

    public ErrorScreenIdentifiers(String str, @NotNull String module, @NotNull String description, String str2) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(description, "description");
        this.token = str;
        this.module = module;
        this.description = description;
        this.reasonUrn = str2;
    }

    public /* synthetic */ ErrorScreenIdentifiers(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "UNRECOVERABLE_ERROR" : str3, (i14 & 8) != 0 ? null : str4);
    }
}
