package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSInputValidationFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b#\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001c\u0010+R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001f\u0010.R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Ll10/o;", "Lma/m0;", "", "__typename", "Ll10/s;", "eGDSMinLengthInputValidationFragment", "Ll10/q;", "eGDSMaxLengthInputValidationFragment", "Ll10/n1;", "eGDSTravelersInputValidationFragment", "Ll10/y;", "eGDSRequiredInputValidationFragment", "Ll10/a0;", "eGDSSameValueInputValidationFragment", "Ll10/w;", "eGDSRangeInputValidationFragment", "<init>", "(Ljava/lang/String;Ll10/s;Ll10/q;Ll10/n1;Ll10/y;Ll10/a0;Ll10/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ll10/s;", "b", "()Ll10/s;", PhoneLaunchActivity.TAG, "Ll10/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll10/q;", "Ll10/n1;", "()Ll10/n1;", "h", "Ll10/y;", "()Ll10/y;", "i", "Ll10/a0;", "()Ll10/a0;", "j", "Ll10/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/w;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.o, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSInputValidationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment;

    public EGDSInputValidationFragment(@NotNull String __typename, EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment, EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment, EGDSTravelersInputValidationFragment c42685n1, EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment, EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment, EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.eGDSMinLengthInputValidationFragment = eGDSMinLengthInputValidationFragment;
        this.eGDSMaxLengthInputValidationFragment = eGDSMaxLengthInputValidationFragment;
        this.eGDSTravelersInputValidationFragment = c42685n1;
        this.eGDSRequiredInputValidationFragment = eGDSRequiredInputValidationFragment;
        this.eGDSSameValueInputValidationFragment = eGDSSameValueInputValidationFragment;
        this.eGDSRangeInputValidationFragment = eGDSRangeInputValidationFragment;
    }

    /* renamed from: a, reason: from getter */
    public final EGDSMaxLengthInputValidationFragment getEGDSMaxLengthInputValidationFragment() {
        return this.eGDSMaxLengthInputValidationFragment;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSMinLengthInputValidationFragment getEGDSMinLengthInputValidationFragment() {
        return this.eGDSMinLengthInputValidationFragment;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSRangeInputValidationFragment getEGDSRangeInputValidationFragment() {
        return this.eGDSRangeInputValidationFragment;
    }

    /* renamed from: d, reason: from getter */
    public final EGDSRequiredInputValidationFragment getEGDSRequiredInputValidationFragment() {
        return this.eGDSRequiredInputValidationFragment;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSSameValueInputValidationFragment getEGDSSameValueInputValidationFragment() {
        return this.eGDSSameValueInputValidationFragment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSInputValidationFragment)) {
            return false;
        }
        EGDSInputValidationFragment eGDSInputValidationFragment = (EGDSInputValidationFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSInputValidationFragment.__typename) && Intrinsics.m123810e(this.eGDSMinLengthInputValidationFragment, eGDSInputValidationFragment.eGDSMinLengthInputValidationFragment) && Intrinsics.m123810e(this.eGDSMaxLengthInputValidationFragment, eGDSInputValidationFragment.eGDSMaxLengthInputValidationFragment) && Intrinsics.m123810e(this.eGDSTravelersInputValidationFragment, eGDSInputValidationFragment.eGDSTravelersInputValidationFragment) && Intrinsics.m123810e(this.eGDSRequiredInputValidationFragment, eGDSInputValidationFragment.eGDSRequiredInputValidationFragment) && Intrinsics.m123810e(this.eGDSSameValueInputValidationFragment, eGDSInputValidationFragment.eGDSSameValueInputValidationFragment) && Intrinsics.m123810e(this.eGDSRangeInputValidationFragment, eGDSInputValidationFragment.eGDSRangeInputValidationFragment);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSTravelersInputValidationFragment getEGDSTravelersInputValidationFragment() {
        return this.eGDSTravelersInputValidationFragment;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragment = this.eGDSMinLengthInputValidationFragment;
        int iHashCode2 = (iHashCode + (eGDSMinLengthInputValidationFragment == null ? 0 : eGDSMinLengthInputValidationFragment.hashCode())) * 31;
        EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragment = this.eGDSMaxLengthInputValidationFragment;
        int iHashCode3 = (iHashCode2 + (eGDSMaxLengthInputValidationFragment == null ? 0 : eGDSMaxLengthInputValidationFragment.hashCode())) * 31;
        EGDSTravelersInputValidationFragment c42685n1 = this.eGDSTravelersInputValidationFragment;
        int iHashCode4 = (iHashCode3 + (c42685n1 == null ? 0 : c42685n1.hashCode())) * 31;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragment = this.eGDSRequiredInputValidationFragment;
        int iHashCode5 = (iHashCode4 + (eGDSRequiredInputValidationFragment == null ? 0 : eGDSRequiredInputValidationFragment.hashCode())) * 31;
        EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragment = this.eGDSSameValueInputValidationFragment;
        int iHashCode6 = (iHashCode5 + (eGDSSameValueInputValidationFragment == null ? 0 : eGDSSameValueInputValidationFragment.hashCode())) * 31;
        EGDSRangeInputValidationFragment eGDSRangeInputValidationFragment = this.eGDSRangeInputValidationFragment;
        return iHashCode6 + (eGDSRangeInputValidationFragment != null ? eGDSRangeInputValidationFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSInputValidationFragment(__typename=" + this.__typename + ", eGDSMinLengthInputValidationFragment=" + this.eGDSMinLengthInputValidationFragment + ", eGDSMaxLengthInputValidationFragment=" + this.eGDSMaxLengthInputValidationFragment + ", eGDSTravelersInputValidationFragment=" + this.eGDSTravelersInputValidationFragment + ", eGDSRequiredInputValidationFragment=" + this.eGDSRequiredInputValidationFragment + ", eGDSSameValueInputValidationFragment=" + this.eGDSSameValueInputValidationFragment + ", eGDSRangeInputValidationFragment=" + this.eGDSRangeInputValidationFragment + ")";
    }
}
