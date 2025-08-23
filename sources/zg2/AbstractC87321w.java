package zg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import sy.RatePlan;

/* compiled from: PropertyPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lzg2/w;", "", "<init>", "()V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lzg2/w$a;", "Lzg2/w$b;", "Lzg2/w$c;", "Lzg2/w$d;", "Lzg2/w$e;", "Lzg2/w$f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zg2.w */
/* loaded from: classes19.dex */
public abstract class AbstractC87321w {

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lzg2/w$a;", "Lzg2/w;", "Lmd0/lc0;", "input", "<init>", "(Lmd0/lc0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lc0;", "()Lmd0/lc0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.w$a, reason: from toString */
    public static final /* data */ class DatesChanged extends AbstractC87321w {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DateRangeInput input;

        public DatesChanged(DateRangeInput dateRangeInput) {
            super(null);
            this.input = dateRangeInput;
        }

        /* renamed from: a, reason: from getter */
        public final DateRangeInput getInput() {
            return this.input;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DatesChanged) && Intrinsics.m123810e(this.input, ((DatesChanged) other).input);
        }

        public int hashCode() {
            DateRangeInput dateRangeInput = this.input;
            if (dateRangeInput == null) {
                return 0;
            }
            return dateRangeInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "DatesChanged(input=" + this.input + ")";
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lzg2/w$b;", "Lzg2/w;", "Lmd0/lr2;", "points", "<init>", "(Lmd0/lr2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lr2;", "()Lmd0/lr2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.w$b, reason: from toString */
    public static final /* data */ class LoyaltyPointsSwitchChanged extends AbstractC87321w {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final lr2 points;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoyaltyPointsSwitchChanged(@NotNull lr2 points) {
            super(null);
            Intrinsics.checkNotNullParameter(points, "points");
            this.points = points;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lr2 getPoints() {
            return this.points;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoyaltyPointsSwitchChanged) && this.points == ((LoyaltyPointsSwitchChanged) other).points;
        }

        public int hashCode() {
            return this.points.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyPointsSwitchChanged(points=" + this.points + ")";
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzg2/w$c;", "Lzg2/w;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.w$c */
    public static final class c extends AbstractC87321w {

        /* renamed from: a */
        @NotNull
        public static final c f361490a = new c();

        public c() {
            super(null);
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lzg2/w$d;", "Lzg2/w;", "Lsy/qt;", "ratePlan", "<init>", "(Lsy/qt;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/qt;", "()Lsy/qt;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.w$d, reason: from toString */
    public static final /* data */ class ReserveButtonPressed extends AbstractC87321w {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RatePlan ratePlan;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReserveButtonPressed(@NotNull RatePlan ratePlan) {
            super(null);
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.ratePlan = ratePlan;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RatePlan getRatePlan() {
            return this.ratePlan;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReserveButtonPressed) && Intrinsics.m123810e(this.ratePlan, ((ReserveButtonPressed) other).ratePlan);
        }

        public int hashCode() {
            return this.ratePlan.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReserveButtonPressed(ratePlan=" + this.ratePlan + ")";
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzg2/w$e;", "Lzg2/w;", "", "adults", "", "children", "", "pets", "<init>", "(ILjava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.w$e, reason: from toString */
    public static final /* data */ class TravelersSelected extends AbstractC87321w {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int adults;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Integer> children;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean pets;

        public TravelersSelected(int i14, List<Integer> list, boolean z14) {
            super(null);
            this.adults = i14;
            this.children = list;
            this.pets = z14;
        }

        /* renamed from: a, reason: from getter */
        public final int getAdults() {
            return this.adults;
        }

        /* renamed from: b */
        public final List<Integer> m274300b() {
            return this.children;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getPets() {
            return this.pets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelersSelected)) {
                return false;
            }
            TravelersSelected travelersSelected = (TravelersSelected) other;
            return this.adults == travelersSelected.adults && Intrinsics.m123810e(this.children, travelersSelected.children) && this.pets == travelersSelected.pets;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.adults) * 31;
            List<Integer> list = this.children;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.pets);
        }

        @NotNull
        public String toString() {
            return "TravelersSelected(adults=" + this.adults + ", children=" + this.children + ", pets=" + this.pets + ")";
        }
    }

    /* compiled from: PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lzg2/w$f;", "Lzg2/w;", "", "daysToAdd", "", "toastMessage", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.w$f, reason: from toString */
    public static final /* data */ class UpsellBannerNewEndDate extends AbstractC87321w {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int daysToAdd;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String toastMessage;

        public UpsellBannerNewEndDate(int i14, String str) {
            super(null);
            this.daysToAdd = i14;
            this.toastMessage = str;
        }

        /* renamed from: a, reason: from getter */
        public final int getDaysToAdd() {
            return this.daysToAdd;
        }

        /* renamed from: b, reason: from getter */
        public final String getToastMessage() {
            return this.toastMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpsellBannerNewEndDate)) {
                return false;
            }
            UpsellBannerNewEndDate upsellBannerNewEndDate = (UpsellBannerNewEndDate) other;
            return this.daysToAdd == upsellBannerNewEndDate.daysToAdd && Intrinsics.m123810e(this.toastMessage, upsellBannerNewEndDate.toastMessage);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.daysToAdd) * 31;
            String str = this.toastMessage;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "UpsellBannerNewEndDate(daysToAdd=" + this.daysToAdd + ", toastMessage=" + this.toastMessage + ")";
        }
    }

    public /* synthetic */ AbstractC87321w(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC87321w() {
    }
}
