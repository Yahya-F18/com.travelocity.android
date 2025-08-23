package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileEmailView.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Ltm/e7;", "Lma/m0;", "Ltm/e7$a;", "email", "", "hint", "<init>", "(Ltm/e7$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltm/e7$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/e7$a;", "e", "Ljava/lang/String;", "b", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.e7, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileEmailView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Email email;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String hint;

    /* compiled from: UniversalProfileEmailView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/e7$a;", "", "", "__typename", "Ltm/z5;", "universalProfileDefaultAttribute", "<init>", "(Ljava/lang/String;Ltm/z5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/z5;", "()Ltm/z5;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.e7$a, reason: from toString */
    public static final /* data */ class Email {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileDefaultAttribute universalProfileDefaultAttribute;

        public Email(@NotNull String __typename, UniversalProfileDefaultAttribute universalProfileDefaultAttribute) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileDefaultAttribute = universalProfileDefaultAttribute;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileDefaultAttribute getUniversalProfileDefaultAttribute() {
            return this.universalProfileDefaultAttribute;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Email)) {
                return false;
            }
            Email email = (Email) other;
            return Intrinsics.m123810e(this.__typename, email.__typename) && Intrinsics.m123810e(this.universalProfileDefaultAttribute, email.universalProfileDefaultAttribute);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileDefaultAttribute universalProfileDefaultAttribute = this.universalProfileDefaultAttribute;
            return iHashCode + (universalProfileDefaultAttribute == null ? 0 : universalProfileDefaultAttribute.hashCode());
        }

        @NotNull
        public String toString() {
            return "Email(__typename=" + this.__typename + ", universalProfileDefaultAttribute=" + this.universalProfileDefaultAttribute + ")";
        }
    }

    public UniversalProfileEmailView(@NotNull Email email, String str) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.email = email;
        this.hint = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Email getEmail() {
        return this.email;
    }

    /* renamed from: b, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileEmailView)) {
            return false;
        }
        UniversalProfileEmailView universalProfileEmailView = (UniversalProfileEmailView) other;
        return Intrinsics.m123810e(this.email, universalProfileEmailView.email) && Intrinsics.m123810e(this.hint, universalProfileEmailView.hint);
    }

    public int hashCode() {
        int iHashCode = this.email.hashCode() * 31;
        String str = this.hint;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "UniversalProfileEmailView(email=" + this.email + ", hint=" + this.hint + ")";
    }
}
