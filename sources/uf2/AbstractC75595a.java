package uf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateTravelerSelectorAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Luf2/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Luf2/a$a;", "Luf2/a$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uf2.a */
/* loaded from: classes19.dex */
public abstract class AbstractC75595a {

    /* compiled from: DateTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luf2/a$a;", "Luf2/a;", "Lmd0/lc0;", "dates", "<init>", "(Lmd0/lc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lc0;", "()Lmd0/lc0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uf2.a$a, reason: from toString */
    public static final /* data */ class DateSelected extends AbstractC75595a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DateRangeInput dates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateSelected(@NotNull DateRangeInput dates) {
            super(null);
            Intrinsics.checkNotNullParameter(dates, "dates");
            this.dates = dates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateRangeInput getDates() {
            return this.dates;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DateSelected) && Intrinsics.m123810e(this.dates, ((DateSelected) other).dates);
        }

        public int hashCode() {
            return this.dates.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateSelected(dates=" + this.dates + ")";
        }
    }

    /* compiled from: DateTravelerSelectorAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luf2/a$b;", "Luf2/a;", "Lmd0/w23;", "searchCriteriaInput", "<init>", "(Lmd0/w23;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/w23;", "()Lmd0/w23;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uf2.a$b, reason: from toString */
    public static final /* data */ class TravelersChanged extends AbstractC75595a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySearchCriteriaInput searchCriteriaInput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TravelersChanged(@NotNull PropertySearchCriteriaInput searchCriteriaInput) {
            super(null);
            Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
            this.searchCriteriaInput = searchCriteriaInput;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchCriteriaInput getSearchCriteriaInput() {
            return this.searchCriteriaInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TravelersChanged) && Intrinsics.m123810e(this.searchCriteriaInput, ((TravelersChanged) other).searchCriteriaInput);
        }

        public int hashCode() {
            return this.searchCriteriaInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelersChanged(searchCriteriaInput=" + this.searchCriteriaInput + ")";
        }
    }

    public /* synthetic */ AbstractC75595a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC75595a() {
    }
}
