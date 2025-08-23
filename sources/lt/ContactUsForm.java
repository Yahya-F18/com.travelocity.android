package lt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicSelect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsButtonFragment;
import re.EgdsTextInputField;

/* compiled from: ContactUsForm.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u0017\u0019\u0018\u0015\u001b\u001fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Llt/v0;", "Lma/m0;", "", "heading", "subheading", "Llt/v0$b;", "customerFormContent", "Llt/v0$f;", "seeContactUsOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Llt/v0$b;Llt/v0$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PhoneLaunchActivity.TAG, "Llt/v0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llt/v0$b;", "g", "Llt/v0$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llt/v0$f;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.v0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ContactUsForm implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subheading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CustomerFormContent customerFormContent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final SeeContactUsOptions seeContactUsOptions;

    /* compiled from: ContactUsForm.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Llt/v0$a;", "", "", "__typename", "", "required", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lge/v0;", "()Lge/v0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.v0$a, reason: from toString */
    public static final /* data */ class CategorySelect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean required;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicSelect egdsBasicSelect;

        public CategorySelect(@NotNull String __typename, Boolean bool, @NotNull EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicSelect, "egdsBasicSelect");
            this.__typename = __typename;
            this.required = bool;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getRequired() {
            return this.required;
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
            if (!(other instanceof CategorySelect)) {
                return false;
            }
            CategorySelect categorySelect = (CategorySelect) other;
            return Intrinsics.m123810e(this.__typename, categorySelect.__typename) && Intrinsics.m123810e(this.required, categorySelect.required) && Intrinsics.m123810e(this.egdsBasicSelect, categorySelect.egdsBasicSelect);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Boolean bool = this.required;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.egdsBasicSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "CategorySelect(__typename=" + this.__typename + ", required=" + this.required + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    /* compiled from: ContactUsForm.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Llt/v0$b;", "", "Llt/v0$e;", "phoneNumber", "Llt/v0$d;", "itineraryNumber", "Llt/v0$a;", "categorySelect", "Llt/v0$c;", "intentSelect", "<init>", "(Llt/v0$e;Llt/v0$d;Llt/v0$a;Llt/v0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llt/v0$e;", "d", "()Llt/v0$e;", "b", "Llt/v0$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llt/v0$d;", "Llt/v0$a;", "()Llt/v0$a;", "Llt/v0$c;", "()Llt/v0$c;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.v0$b, reason: from toString */
    public static final /* data */ class CustomerFormContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PhoneNumber phoneNumber;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ItineraryNumber itineraryNumber;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CategorySelect categorySelect;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IntentSelect intentSelect;

        public CustomerFormContent(@NotNull PhoneNumber phoneNumber, @NotNull ItineraryNumber itineraryNumber, @NotNull CategorySelect categorySelect, @NotNull IntentSelect intentSelect) {
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
            Intrinsics.checkNotNullParameter(categorySelect, "categorySelect");
            Intrinsics.checkNotNullParameter(intentSelect, "intentSelect");
            this.phoneNumber = phoneNumber;
            this.itineraryNumber = itineraryNumber;
            this.categorySelect = categorySelect;
            this.intentSelect = intentSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CategorySelect getCategorySelect() {
            return this.categorySelect;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final IntentSelect getIntentSelect() {
            return this.intentSelect;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ItineraryNumber getItineraryNumber() {
            return this.itineraryNumber;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PhoneNumber getPhoneNumber() {
            return this.phoneNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomerFormContent)) {
                return false;
            }
            CustomerFormContent customerFormContent = (CustomerFormContent) other;
            return Intrinsics.m123810e(this.phoneNumber, customerFormContent.phoneNumber) && Intrinsics.m123810e(this.itineraryNumber, customerFormContent.itineraryNumber) && Intrinsics.m123810e(this.categorySelect, customerFormContent.categorySelect) && Intrinsics.m123810e(this.intentSelect, customerFormContent.intentSelect);
        }

        public int hashCode() {
            return (((((this.phoneNumber.hashCode() * 31) + this.itineraryNumber.hashCode()) * 31) + this.categorySelect.hashCode()) * 31) + this.intentSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomerFormContent(phoneNumber=" + this.phoneNumber + ", itineraryNumber=" + this.itineraryNumber + ", categorySelect=" + this.categorySelect + ", intentSelect=" + this.intentSelect + ")";
        }
    }

    /* compiled from: ContactUsForm.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Llt/v0$c;", "", "", "__typename", "", "required", "Lge/v0;", "egdsBasicSelect", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lge/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lge/v0;", "()Lge/v0;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.v0$c, reason: from toString */
    public static final /* data */ class IntentSelect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean required;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicSelect egdsBasicSelect;

        public IntentSelect(@NotNull String __typename, Boolean bool, @NotNull EgdsBasicSelect egdsBasicSelect) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicSelect, "egdsBasicSelect");
            this.__typename = __typename;
            this.required = bool;
            this.egdsBasicSelect = egdsBasicSelect;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicSelect getEgdsBasicSelect() {
            return this.egdsBasicSelect;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getRequired() {
            return this.required;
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
            if (!(other instanceof IntentSelect)) {
                return false;
            }
            IntentSelect intentSelect = (IntentSelect) other;
            return Intrinsics.m123810e(this.__typename, intentSelect.__typename) && Intrinsics.m123810e(this.required, intentSelect.required) && Intrinsics.m123810e(this.egdsBasicSelect, intentSelect.egdsBasicSelect);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Boolean bool = this.required;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.egdsBasicSelect.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntentSelect(__typename=" + this.__typename + ", required=" + this.required + ", egdsBasicSelect=" + this.egdsBasicSelect + ")";
        }
    }

    /* compiled from: ContactUsForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/v0$d;", "", "", "__typename", "Lre/tu;", "egdsTextInputField", "<init>", "(Ljava/lang/String;Lre/tu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/tu;", "()Lre/tu;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.v0$d, reason: from toString */
    public static final /* data */ class ItineraryNumber {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextInputField egdsTextInputField;

        public ItineraryNumber(@NotNull String __typename, @NotNull EgdsTextInputField egdsTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextInputField, "egdsTextInputField");
            this.__typename = __typename;
            this.egdsTextInputField = egdsTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextInputField getEgdsTextInputField() {
            return this.egdsTextInputField;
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
            if (!(other instanceof ItineraryNumber)) {
                return false;
            }
            ItineraryNumber itineraryNumber = (ItineraryNumber) other;
            return Intrinsics.m123810e(this.__typename, itineraryNumber.__typename) && Intrinsics.m123810e(this.egdsTextInputField, itineraryNumber.egdsTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "ItineraryNumber(__typename=" + this.__typename + ", egdsTextInputField=" + this.egdsTextInputField + ")";
        }
    }

    /* compiled from: ContactUsForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/v0$e;", "", "", "__typename", "Lre/tu;", "egdsTextInputField", "<init>", "(Ljava/lang/String;Lre/tu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/tu;", "()Lre/tu;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.v0$e, reason: from toString */
    public static final /* data */ class PhoneNumber {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextInputField egdsTextInputField;

        public PhoneNumber(@NotNull String __typename, @NotNull EgdsTextInputField egdsTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextInputField, "egdsTextInputField");
            this.__typename = __typename;
            this.egdsTextInputField = egdsTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextInputField getEgdsTextInputField() {
            return this.egdsTextInputField;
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
            if (!(other instanceof PhoneNumber)) {
                return false;
            }
            PhoneNumber phoneNumber = (PhoneNumber) other;
            return Intrinsics.m123810e(this.__typename, phoneNumber.__typename) && Intrinsics.m123810e(this.egdsTextInputField, phoneNumber.egdsTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "PhoneNumber(__typename=" + this.__typename + ", egdsTextInputField=" + this.egdsTextInputField + ")";
        }
    }

    /* compiled from: ContactUsForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/v0$f;", "", "", "__typename", "Lre/os;", "egdsButtonFragment", "<init>", "(Ljava/lang/String;Lre/os;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/os;", "()Lre/os;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.v0$f, reason: from toString */
    public static final /* data */ class SeeContactUsOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButtonFragment egdsButtonFragment;

        public SeeContactUsOptions(@NotNull String __typename, @NotNull EgdsButtonFragment egdsButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButtonFragment, "egdsButtonFragment");
            this.__typename = __typename;
            this.egdsButtonFragment = egdsButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButtonFragment getEgdsButtonFragment() {
            return this.egdsButtonFragment;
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
            if (!(other instanceof SeeContactUsOptions)) {
                return false;
            }
            SeeContactUsOptions seeContactUsOptions = (SeeContactUsOptions) other;
            return Intrinsics.m123810e(this.__typename, seeContactUsOptions.__typename) && Intrinsics.m123810e(this.egdsButtonFragment, seeContactUsOptions.egdsButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeeContactUsOptions(__typename=" + this.__typename + ", egdsButtonFragment=" + this.egdsButtonFragment + ")";
        }
    }

    public ContactUsForm(@NotNull String heading, @NotNull String subheading, @NotNull CustomerFormContent customerFormContent, @NotNull SeeContactUsOptions seeContactUsOptions) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subheading, "subheading");
        Intrinsics.checkNotNullParameter(customerFormContent, "customerFormContent");
        Intrinsics.checkNotNullParameter(seeContactUsOptions, "seeContactUsOptions");
        this.heading = heading;
        this.subheading = subheading;
        this.customerFormContent = customerFormContent;
        this.seeContactUsOptions = seeContactUsOptions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CustomerFormContent getCustomerFormContent() {
        return this.customerFormContent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SeeContactUsOptions getSeeContactUsOptions() {
        return this.seeContactUsOptions;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactUsForm)) {
            return false;
        }
        ContactUsForm contactUsForm = (ContactUsForm) other;
        return Intrinsics.m123810e(this.heading, contactUsForm.heading) && Intrinsics.m123810e(this.subheading, contactUsForm.subheading) && Intrinsics.m123810e(this.customerFormContent, contactUsForm.customerFormContent) && Intrinsics.m123810e(this.seeContactUsOptions, contactUsForm.seeContactUsOptions);
    }

    public int hashCode() {
        return (((((this.heading.hashCode() * 31) + this.subheading.hashCode()) * 31) + this.customerFormContent.hashCode()) * 31) + this.seeContactUsOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContactUsForm(heading=" + this.heading + ", subheading=" + this.subheading + ", customerFormContent=" + this.customerFormContent + ", seeContactUsOptions=" + this.seeContactUsOptions + ")";
    }
}
