package jm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.jt4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileSwitchChangeCriteria.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljm/g2;", "Lma/m0;", "", "__typename", "fieldIdentifier", "Lmd0/jt4;", "operator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/jt4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/jt4;", "b", "()Lmd0/jt4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.g2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileSwitchChangeCriteria implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String fieldIdentifier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final jt4 operator;

    public UniversalProfileSwitchChangeCriteria(@NotNull String __typename, String str, @NotNull jt4 operator) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.__typename = __typename;
        this.fieldIdentifier = str;
        this.operator = operator;
    }

    /* renamed from: a, reason: from getter */
    public final String getFieldIdentifier() {
        return this.fieldIdentifier;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final jt4 getOperator() {
        return this.operator;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileSwitchChangeCriteria)) {
            return false;
        }
        UniversalProfileSwitchChangeCriteria universalProfileSwitchChangeCriteria = (UniversalProfileSwitchChangeCriteria) other;
        return Intrinsics.m123810e(this.__typename, universalProfileSwitchChangeCriteria.__typename) && Intrinsics.m123810e(this.fieldIdentifier, universalProfileSwitchChangeCriteria.fieldIdentifier) && this.operator == universalProfileSwitchChangeCriteria.operator;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.fieldIdentifier;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.operator.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileSwitchChangeCriteria(__typename=" + this.__typename + ", fieldIdentifier=" + this.fieldIdentifier + ", operator=" + this.operator + ")";
    }
}
