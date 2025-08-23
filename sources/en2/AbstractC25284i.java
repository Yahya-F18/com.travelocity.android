package en2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewFilterAction.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\u000b\u000eB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Len2/i;", "", "Len2/k;", "type", "", "updatedValue", "<init>", "(Len2/k;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Len2/k;", "()Len2/k;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Len2/i$a;", "Len2/i$b;", "Len2/i$c;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en2.i */
/* loaded from: classes2.dex */
public abstract class AbstractC25284i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC25286k type;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String updatedValue;

    /* compiled from: ReviewFilterAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Len2/i$a;", "Len2/i;", "", "searchTerm", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en2.i$a, reason: from toString */
    public static final /* data */ class SEARCH extends AbstractC25284i {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String searchTerm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SEARCH(@NotNull String searchTerm) {
            super(EnumC25286k.f91158h, searchTerm, null);
            Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
            this.searchTerm = searchTerm;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSearchTerm() {
            return this.searchTerm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SEARCH) && Intrinsics.m123810e(this.searchTerm, ((SEARCH) other).searchTerm);
        }

        public int hashCode() {
            return this.searchTerm.hashCode();
        }

        @NotNull
        public String toString() {
            return "SEARCH(searchTerm=" + this.searchTerm + ")";
        }
    }

    /* compiled from: ReviewFilterAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Len2/i$b;", "Len2/i;", "", Constants.HOTEL_RECENT_REVIEWS_SORT_KEY, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en2.i$b, reason: from toString */
    public static final /* data */ class SORT extends AbstractC25284i {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sortBy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SORT(@NotNull String sortBy) {
            super(EnumC25286k.f91156f, sortBy, null);
            Intrinsics.checkNotNullParameter(sortBy, "sortBy");
            this.sortBy = sortBy;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSortBy() {
            return this.sortBy;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SORT) && Intrinsics.m123810e(this.sortBy, ((SORT) other).sortBy);
        }

        public int hashCode() {
            return this.sortBy.hashCode();
        }

        @NotNull
        public String toString() {
            return "SORT(sortBy=" + this.sortBy + ")";
        }
    }

    /* compiled from: ReviewFilterAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Len2/i$c;", "Len2/i;", "", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en2.i$c, reason: from toString */
    public static final /* data */ class TRAVELER_TYPE extends AbstractC25284i {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String travelerType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TRAVELER_TYPE(@NotNull String travelerType) {
            super(EnumC25286k.f91157g, travelerType, null);
            Intrinsics.checkNotNullParameter(travelerType, "travelerType");
            this.travelerType = travelerType;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTravelerType() {
            return this.travelerType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TRAVELER_TYPE) && Intrinsics.m123810e(this.travelerType, ((TRAVELER_TYPE) other).travelerType);
        }

        public int hashCode() {
            return this.travelerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "TRAVELER_TYPE(travelerType=" + this.travelerType + ")";
        }
    }

    public /* synthetic */ AbstractC25284i(EnumC25286k enumC25286k, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC25286k, str);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC25286k getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUpdatedValue() {
        return this.updatedValue;
    }

    public AbstractC25284i(EnumC25286k enumC25286k, String str) {
        this.type = enumC25286k;
        this.updatedValue = str;
    }
}
