package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileAddressField.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0007 \u001e&*.$(BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b\u001e\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b$\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b,\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b(\u0010\u0015¨\u00068"}, m122960d2 = {"Ltm/j1;", "Lma/m0;", "Ltm/j1$e;", "heading", "Ltm/j1$d;", "country", "Ltm/j1$a;", "addressLine1", "Ltm/j1$b;", "addressLine2", "Ltm/j1$c;", "city", "Ltm/j1$f;", "state", "Ltm/j1$g;", "zipCode", "", "universalProfileIdentifier", "<init>", "(Ltm/j1$e;Ltm/j1$d;Ltm/j1$a;Ltm/j1$b;Ltm/j1$c;Ltm/j1$f;Ltm/j1$g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltm/j1$e;", "e", "()Ltm/j1$e;", "Ltm/j1$d;", "()Ltm/j1$d;", PhoneLaunchActivity.TAG, "Ltm/j1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/j1$a;", "g", "Ltm/j1$b;", "b", "()Ltm/j1$b;", "h", "Ltm/j1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltm/j1$c;", "i", "Ltm/j1$f;", "()Ltm/j1$f;", "j", "Ltm/j1$g;", "()Ltm/j1$g;", "k", "Ljava/lang/String;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.j1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileAddressField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Country country;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AddressLine1 addressLine1;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AddressLine2 addressLine2;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final City city;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final State state;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ZipCode zipCode;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String universalProfileIdentifier;

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$a;", "", "", "__typename", "Ltm/ud;", "universalProfileTextInputField", "<init>", "(Ljava/lang/String;Ltm/ud;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/ud;", "()Ltm/ud;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$a, reason: from toString */
    public static final /* data */ class AddressLine1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileTextInputField universalProfileTextInputField;

        public AddressLine1(@NotNull String __typename, @NotNull UniversalProfileTextInputField universalProfileTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileTextInputField, "universalProfileTextInputField");
            this.__typename = __typename;
            this.universalProfileTextInputField = universalProfileTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileTextInputField getUniversalProfileTextInputField() {
            return this.universalProfileTextInputField;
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
            if (!(other instanceof AddressLine1)) {
                return false;
            }
            AddressLine1 addressLine1 = (AddressLine1) other;
            return Intrinsics.m123810e(this.__typename, addressLine1.__typename) && Intrinsics.m123810e(this.universalProfileTextInputField, addressLine1.universalProfileTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddressLine1(__typename=" + this.__typename + ", universalProfileTextInputField=" + this.universalProfileTextInputField + ")";
        }
    }

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$b;", "", "", "__typename", "Ltm/ud;", "universalProfileTextInputField", "<init>", "(Ljava/lang/String;Ltm/ud;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/ud;", "()Ltm/ud;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$b, reason: from toString */
    public static final /* data */ class AddressLine2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileTextInputField universalProfileTextInputField;

        public AddressLine2(@NotNull String __typename, @NotNull UniversalProfileTextInputField universalProfileTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileTextInputField, "universalProfileTextInputField");
            this.__typename = __typename;
            this.universalProfileTextInputField = universalProfileTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileTextInputField getUniversalProfileTextInputField() {
            return this.universalProfileTextInputField;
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
            if (!(other instanceof AddressLine2)) {
                return false;
            }
            AddressLine2 addressLine2 = (AddressLine2) other;
            return Intrinsics.m123810e(this.__typename, addressLine2.__typename) && Intrinsics.m123810e(this.universalProfileTextInputField, addressLine2.universalProfileTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddressLine2(__typename=" + this.__typename + ", universalProfileTextInputField=" + this.universalProfileTextInputField + ")";
        }
    }

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$c;", "", "", "__typename", "Ltm/ud;", "universalProfileTextInputField", "<init>", "(Ljava/lang/String;Ltm/ud;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/ud;", "()Ltm/ud;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$c, reason: from toString */
    public static final /* data */ class City {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileTextInputField universalProfileTextInputField;

        public City(@NotNull String __typename, @NotNull UniversalProfileTextInputField universalProfileTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileTextInputField, "universalProfileTextInputField");
            this.__typename = __typename;
            this.universalProfileTextInputField = universalProfileTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileTextInputField getUniversalProfileTextInputField() {
            return this.universalProfileTextInputField;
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
            if (!(other instanceof City)) {
                return false;
            }
            City city = (City) other;
            return Intrinsics.m123810e(this.__typename, city.__typename) && Intrinsics.m123810e(this.universalProfileTextInputField, city.universalProfileTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "City(__typename=" + this.__typename + ", universalProfileTextInputField=" + this.universalProfileTextInputField + ")";
        }
    }

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$d;", "", "", "__typename", "Ltm/b3;", "universalProfileBasicSelect", "<init>", "(Ljava/lang/String;Ltm/b3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/b3;", "()Ltm/b3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$d, reason: from toString */
    public static final /* data */ class Country {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileBasicSelect universalProfileBasicSelect;

        public Country(@NotNull String __typename, @NotNull UniversalProfileBasicSelect universalProfileBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileBasicSelect, "universalProfileBasicSelect");
            this.__typename = __typename;
            this.universalProfileBasicSelect = universalProfileBasicSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileBasicSelect getUniversalProfileBasicSelect() {
            return this.universalProfileBasicSelect;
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
            if (!(other instanceof Country)) {
                return false;
            }
            Country country = (Country) other;
            return Intrinsics.m123810e(this.__typename, country.__typename) && Intrinsics.m123810e(this.universalProfileBasicSelect, country.universalProfileBasicSelect);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileBasicSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "Country(__typename=" + this.__typename + ", universalProfileBasicSelect=" + this.universalProfileBasicSelect + ")";
        }
    }

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$e;", "", "", "__typename", "Ltm/s4;", "universalProfileContentHeading", "<init>", "(Ljava/lang/String;Ltm/s4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/s4;", "()Ltm/s4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$e, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileContentHeading universalProfileContentHeading;

        public Heading(@NotNull String __typename, @NotNull UniversalProfileContentHeading universalProfileContentHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileContentHeading, "universalProfileContentHeading");
            this.__typename = __typename;
            this.universalProfileContentHeading = universalProfileContentHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileContentHeading getUniversalProfileContentHeading() {
            return this.universalProfileContentHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.universalProfileContentHeading, heading.universalProfileContentHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileContentHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", universalProfileContentHeading=" + this.universalProfileContentHeading + ")";
        }
    }

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$f;", "", "", "__typename", "Ltm/u4;", "universalProfileCountryStateFieldFragment", "<init>", "(Ljava/lang/String;Ltm/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/u4;", "()Ltm/u4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$f, reason: from toString */
    public static final /* data */ class State {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileCountryStateFieldFragment universalProfileCountryStateFieldFragment;

        public State(@NotNull String __typename, @NotNull UniversalProfileCountryStateFieldFragment universalProfileCountryStateFieldFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileCountryStateFieldFragment, "universalProfileCountryStateFieldFragment");
            this.__typename = __typename;
            this.universalProfileCountryStateFieldFragment = universalProfileCountryStateFieldFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileCountryStateFieldFragment getUniversalProfileCountryStateFieldFragment() {
            return this.universalProfileCountryStateFieldFragment;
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
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.m123810e(this.__typename, state.__typename) && Intrinsics.m123810e(this.universalProfileCountryStateFieldFragment, state.universalProfileCountryStateFieldFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileCountryStateFieldFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "State(__typename=" + this.__typename + ", universalProfileCountryStateFieldFragment=" + this.universalProfileCountryStateFieldFragment + ")";
        }
    }

    /* compiled from: UniversalProfileAddressField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/j1$g;", "", "", "__typename", "Ltm/ud;", "universalProfileTextInputField", "<init>", "(Ljava/lang/String;Ltm/ud;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/ud;", "()Ltm/ud;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.j1$g, reason: from toString */
    public static final /* data */ class ZipCode {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileTextInputField universalProfileTextInputField;

        public ZipCode(@NotNull String __typename, @NotNull UniversalProfileTextInputField universalProfileTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileTextInputField, "universalProfileTextInputField");
            this.__typename = __typename;
            this.universalProfileTextInputField = universalProfileTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileTextInputField getUniversalProfileTextInputField() {
            return this.universalProfileTextInputField;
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
            if (!(other instanceof ZipCode)) {
                return false;
            }
            ZipCode zipCode = (ZipCode) other;
            return Intrinsics.m123810e(this.__typename, zipCode.__typename) && Intrinsics.m123810e(this.universalProfileTextInputField, zipCode.universalProfileTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "ZipCode(__typename=" + this.__typename + ", universalProfileTextInputField=" + this.universalProfileTextInputField + ")";
        }
    }

    public UniversalProfileAddressField(@NotNull Heading heading, @NotNull Country country, @NotNull AddressLine1 addressLine1, @NotNull AddressLine2 addressLine2, @NotNull City city, @NotNull State state, @NotNull ZipCode zipCode, String str) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(addressLine1, "addressLine1");
        Intrinsics.checkNotNullParameter(addressLine2, "addressLine2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zipCode, "zipCode");
        this.heading = heading;
        this.country = country;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.universalProfileIdentifier = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AddressLine1 getAddressLine1() {
        return this.addressLine1;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AddressLine2 getAddressLine2() {
        return this.addressLine2;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final City getCity() {
        return this.city;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Country getCountry() {
        return this.country;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileAddressField)) {
            return false;
        }
        UniversalProfileAddressField universalProfileAddressField = (UniversalProfileAddressField) other;
        return Intrinsics.m123810e(this.heading, universalProfileAddressField.heading) && Intrinsics.m123810e(this.country, universalProfileAddressField.country) && Intrinsics.m123810e(this.addressLine1, universalProfileAddressField.addressLine1) && Intrinsics.m123810e(this.addressLine2, universalProfileAddressField.addressLine2) && Intrinsics.m123810e(this.city, universalProfileAddressField.city) && Intrinsics.m123810e(this.state, universalProfileAddressField.state) && Intrinsics.m123810e(this.zipCode, universalProfileAddressField.zipCode) && Intrinsics.m123810e(this.universalProfileIdentifier, universalProfileAddressField.universalProfileIdentifier);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* renamed from: g, reason: from getter */
    public final String getUniversalProfileIdentifier() {
        return this.universalProfileIdentifier;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ZipCode getZipCode() {
        return this.zipCode;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.heading.hashCode() * 31) + this.country.hashCode()) * 31) + this.addressLine1.hashCode()) * 31) + this.addressLine2.hashCode()) * 31) + this.city.hashCode()) * 31) + this.state.hashCode()) * 31) + this.zipCode.hashCode()) * 31;
        String str = this.universalProfileIdentifier;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "UniversalProfileAddressField(heading=" + this.heading + ", country=" + this.country + ", addressLine1=" + this.addressLine1 + ", addressLine2=" + this.addressLine2 + ", city=" + this.city + ", state=" + this.state + ", zipCode=" + this.zipCode + ", universalProfileIdentifier=" + this.universalProfileIdentifier + ")";
    }
}
