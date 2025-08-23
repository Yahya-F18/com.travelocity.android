package e20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j10.EgdsSearchFormDatePickerField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;

/* compiled from: SearchFormPartialStayFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u001aB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000b¨\u0006\u001f"}, m122960d2 = {"Le20/u;", "Lma/m0;", "Le20/u$a;", "addPartialStay", "Le20/u$b;", "dates", "", "errorMessage", "<init>", "(Le20/u$a;Le20/u$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le20/u$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le20/u$a;", "e", "Le20/u$b;", "b", "()Le20/u$b;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e20.u, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchFormPartialStayFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AddPartialStay addPartialStay;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Dates dates;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* compiled from: SearchFormPartialStayFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/u$a;", "", "", "__typename", "Lq10/a;", "eGDSBasicCheckBoxFragment", "<init>", "(Ljava/lang/String;Lq10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq10/a;", "()Lq10/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.u$a, reason: from toString */
    public static final /* data */ class AddPartialStay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;

        public AddPartialStay(@NotNull String __typename, @NotNull EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSBasicCheckBoxFragment, "eGDSBasicCheckBoxFragment");
            this.__typename = __typename;
            this.eGDSBasicCheckBoxFragment = eGDSBasicCheckBoxFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicCheckBoxFragment getEGDSBasicCheckBoxFragment() {
            return this.eGDSBasicCheckBoxFragment;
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
            if (!(other instanceof AddPartialStay)) {
                return false;
            }
            AddPartialStay addPartialStay = (AddPartialStay) other;
            return Intrinsics.m123810e(this.__typename, addPartialStay.__typename) && Intrinsics.m123810e(this.eGDSBasicCheckBoxFragment, addPartialStay.eGDSBasicCheckBoxFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSBasicCheckBoxFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddPartialStay(__typename=" + this.__typename + ", eGDSBasicCheckBoxFragment=" + this.eGDSBasicCheckBoxFragment + ")";
        }
    }

    /* compiled from: SearchFormPartialStayFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/u$b;", "", "", "__typename", "Lj10/f0;", "egdsSearchFormDatePickerField", "<init>", "(Ljava/lang/String;Lj10/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lj10/f0;", "()Lj10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.u$b, reason: from toString */
    public static final /* data */ class Dates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormDatePickerField egdsSearchFormDatePickerField;

        public Dates(@NotNull String __typename, @NotNull EgdsSearchFormDatePickerField egdsSearchFormDatePickerField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormDatePickerField, "egdsSearchFormDatePickerField");
            this.__typename = __typename;
            this.egdsSearchFormDatePickerField = egdsSearchFormDatePickerField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSearchFormDatePickerField getEgdsSearchFormDatePickerField() {
            return this.egdsSearchFormDatePickerField;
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
            if (!(other instanceof Dates)) {
                return false;
            }
            Dates dates = (Dates) other;
            return Intrinsics.m123810e(this.__typename, dates.__typename) && Intrinsics.m123810e(this.egdsSearchFormDatePickerField, dates.egdsSearchFormDatePickerField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormDatePickerField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dates(__typename=" + this.__typename + ", egdsSearchFormDatePickerField=" + this.egdsSearchFormDatePickerField + ")";
        }
    }

    public SearchFormPartialStayFragment(AddPartialStay addPartialStay, Dates dates, String str) {
        this.addPartialStay = addPartialStay;
        this.dates = dates;
        this.errorMessage = str;
    }

    /* renamed from: a, reason: from getter */
    public final AddPartialStay getAddPartialStay() {
        return this.addPartialStay;
    }

    /* renamed from: b, reason: from getter */
    public final Dates getDates() {
        return this.dates;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFormPartialStayFragment)) {
            return false;
        }
        SearchFormPartialStayFragment searchFormPartialStayFragment = (SearchFormPartialStayFragment) other;
        return Intrinsics.m123810e(this.addPartialStay, searchFormPartialStayFragment.addPartialStay) && Intrinsics.m123810e(this.dates, searchFormPartialStayFragment.dates) && Intrinsics.m123810e(this.errorMessage, searchFormPartialStayFragment.errorMessage);
    }

    public int hashCode() {
        AddPartialStay addPartialStay = this.addPartialStay;
        int iHashCode = (addPartialStay == null ? 0 : addPartialStay.hashCode()) * 31;
        Dates dates = this.dates;
        int iHashCode2 = (iHashCode + (dates == null ? 0 : dates.hashCode())) * 31;
        String str = this.errorMessage;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchFormPartialStayFragment(addPartialStay=" + this.addPartialStay + ", dates=" + this.dates + ", errorMessage=" + this.errorMessage + ")";
    }
}
