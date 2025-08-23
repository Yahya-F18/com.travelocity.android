package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsNumberInputField;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileNumberInputField.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0019\"\u001fB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000e¨\u0006#"}, m122960d2 = {"Ltm/ua;", "Lma/m0;", "Ltm/ua$a;", "input", "", "Ltm/ua$c;", "validation", "Ltm/ua$b;", "inputAnalytics", "", "universalProfileIdentifier", "<init>", "(Ltm/ua$a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltm/ua$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/ua$a;", "e", "Ljava/util/List;", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.ua, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileNumberInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Input input;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Validation> validation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<InputAnalytic> inputAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String universalProfileIdentifier;

    /* compiled from: UniversalProfileNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/ua$a;", "", "", "__typename", "Lge/w5;", "egdsNumberInputField", "<init>", "(Ljava/lang/String;Lge/w5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/w5;", "()Lge/w5;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.ua$a, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsNumberInputField egdsNumberInputField;

        public Input(@NotNull String __typename, @NotNull EgdsNumberInputField egdsNumberInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsNumberInputField, "egdsNumberInputField");
            this.__typename = __typename;
            this.egdsNumberInputField = egdsNumberInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsNumberInputField getEgdsNumberInputField() {
            return this.egdsNumberInputField;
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
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m123810e(this.__typename, input.__typename) && Intrinsics.m123810e(this.egdsNumberInputField, input.egdsNumberInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsNumberInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Input(__typename=" + this.__typename + ", egdsNumberInputField=" + this.egdsNumberInputField + ")";
        }
    }

    /* compiled from: UniversalProfileNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/ua$b;", "", "", "__typename", "Ltm/o9;", "universalProfileInteractionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/o9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/o9;", "()Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.ua$b, reason: from toString */
    public static final /* data */ class InputAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent;

        public InputAnalytic(@NotNull String __typename, UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileInteractionAnalyticEvent = universalProfileInteractionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileInteractionAnalyticEvent getUniversalProfileInteractionAnalyticEvent() {
            return this.universalProfileInteractionAnalyticEvent;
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
            if (!(other instanceof InputAnalytic)) {
                return false;
            }
            InputAnalytic inputAnalytic = (InputAnalytic) other;
            return Intrinsics.m123810e(this.__typename, inputAnalytic.__typename) && Intrinsics.m123810e(this.universalProfileInteractionAnalyticEvent, inputAnalytic.universalProfileInteractionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileInteractionAnalyticEvent universalProfileInteractionAnalyticEvent = this.universalProfileInteractionAnalyticEvent;
            return iHashCode + (universalProfileInteractionAnalyticEvent == null ? 0 : universalProfileInteractionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "InputAnalytic(__typename=" + this.__typename + ", universalProfileInteractionAnalyticEvent=" + this.universalProfileInteractionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileNumberInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/ua$c;", "", "", "__typename", "Ltm/se;", "universalProfileValidationRule", "<init>", "(Ljava/lang/String;Ltm/se;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/se;", "()Ltm/se;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.ua$c, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileValidationRule universalProfileValidationRule;

        public Validation(@NotNull String __typename, @NotNull UniversalProfileValidationRule universalProfileValidationRule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileValidationRule, "universalProfileValidationRule");
            this.__typename = __typename;
            this.universalProfileValidationRule = universalProfileValidationRule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileValidationRule getUniversalProfileValidationRule() {
            return this.universalProfileValidationRule;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.universalProfileValidationRule, validation.universalProfileValidationRule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileValidationRule.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", universalProfileValidationRule=" + this.universalProfileValidationRule + ")";
        }
    }

    public UniversalProfileNumberInputField(@NotNull Input input, List<Validation> list, List<InputAnalytic> list2, String str) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.input = input;
        this.validation = list;
        this.inputAnalytics = list2;
        this.universalProfileIdentifier = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Input getInput() {
        return this.input;
    }

    /* renamed from: b */
    public final List<InputAnalytic> m231961b() {
        return this.inputAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getUniversalProfileIdentifier() {
        return this.universalProfileIdentifier;
    }

    /* renamed from: d */
    public final List<Validation> m231963d() {
        return this.validation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileNumberInputField)) {
            return false;
        }
        UniversalProfileNumberInputField universalProfileNumberInputField = (UniversalProfileNumberInputField) other;
        return Intrinsics.m123810e(this.input, universalProfileNumberInputField.input) && Intrinsics.m123810e(this.validation, universalProfileNumberInputField.validation) && Intrinsics.m123810e(this.inputAnalytics, universalProfileNumberInputField.inputAnalytics) && Intrinsics.m123810e(this.universalProfileIdentifier, universalProfileNumberInputField.universalProfileIdentifier);
    }

    public int hashCode() {
        int iHashCode = this.input.hashCode() * 31;
        List<Validation> list = this.validation;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<InputAnalytic> list2 = this.inputAnalytics;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.universalProfileIdentifier;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileNumberInputField(input=" + this.input + ", validation=" + this.validation + ", inputAnalytics=" + this.inputAnalytics + ", universalProfileIdentifier=" + this.universalProfileIdentifier + ")";
    }
}
