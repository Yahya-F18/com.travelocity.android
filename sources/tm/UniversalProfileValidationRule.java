package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileValidationRule.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0019)\u001d%B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ltm/se;", "Lma/m0;", "", "__typename", "errorMessage", "Ltm/se$d;", "onUniversalProfileRegexValidationRule", "Ltm/se$c;", "onUniversalProfileIntegerRangeValidationRule", "Ltm/se$a;", "onUniversalProfileAgeRangeValidationRule", "Ltm/se$b;", "onUniversalProfileDependsOnValidationRule", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ltm/se$d;Ltm/se$c;Ltm/se$a;Ltm/se$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltm/se$d;", "()Ltm/se$d;", "g", "Ltm/se$c;", "()Ltm/se$c;", "h", "Ltm/se$a;", "b", "()Ltm/se$a;", "i", "Ltm/se$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltm/se$b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.se, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileValidationRule implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnUniversalProfileRegexValidationRule onUniversalProfileRegexValidationRule;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnUniversalProfileIntegerRangeValidationRule onUniversalProfileIntegerRangeValidationRule;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnUniversalProfileAgeRangeValidationRule onUniversalProfileAgeRangeValidationRule;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRule;

    /* compiled from: UniversalProfileValidationRule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/se$a;", "", "", "__typename", "Ltm/s1;", "universalProfileAgeRangeValidationRule", "<init>", "(Ljava/lang/String;Ltm/s1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/s1;", "()Ltm/s1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.se$a, reason: from toString */
    public static final /* data */ class OnUniversalProfileAgeRangeValidationRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileAgeRangeValidationRule universalProfileAgeRangeValidationRule;

        public OnUniversalProfileAgeRangeValidationRule(@NotNull String __typename, @NotNull UniversalProfileAgeRangeValidationRule universalProfileAgeRangeValidationRule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileAgeRangeValidationRule, "universalProfileAgeRangeValidationRule");
            this.__typename = __typename;
            this.universalProfileAgeRangeValidationRule = universalProfileAgeRangeValidationRule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileAgeRangeValidationRule getUniversalProfileAgeRangeValidationRule() {
            return this.universalProfileAgeRangeValidationRule;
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
            if (!(other instanceof OnUniversalProfileAgeRangeValidationRule)) {
                return false;
            }
            OnUniversalProfileAgeRangeValidationRule onUniversalProfileAgeRangeValidationRule = (OnUniversalProfileAgeRangeValidationRule) other;
            return Intrinsics.m123810e(this.__typename, onUniversalProfileAgeRangeValidationRule.__typename) && Intrinsics.m123810e(this.universalProfileAgeRangeValidationRule, onUniversalProfileAgeRangeValidationRule.universalProfileAgeRangeValidationRule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileAgeRangeValidationRule.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUniversalProfileAgeRangeValidationRule(__typename=" + this.__typename + ", universalProfileAgeRangeValidationRule=" + this.universalProfileAgeRangeValidationRule + ")";
        }
    }

    /* compiled from: UniversalProfileValidationRule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/se$b;", "", "", "__typename", "Ltm/w6;", "universalProfileDependsOnValidationRule", "<init>", "(Ljava/lang/String;Ltm/w6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/w6;", "()Ltm/w6;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.se$b, reason: from toString */
    public static final /* data */ class OnUniversalProfileDependsOnValidationRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDependsOnValidationRule universalProfileDependsOnValidationRule;

        public OnUniversalProfileDependsOnValidationRule(@NotNull String __typename, @NotNull UniversalProfileDependsOnValidationRule universalProfileDependsOnValidationRule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileDependsOnValidationRule, "universalProfileDependsOnValidationRule");
            this.__typename = __typename;
            this.universalProfileDependsOnValidationRule = universalProfileDependsOnValidationRule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileDependsOnValidationRule getUniversalProfileDependsOnValidationRule() {
            return this.universalProfileDependsOnValidationRule;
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
            if (!(other instanceof OnUniversalProfileDependsOnValidationRule)) {
                return false;
            }
            OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRule = (OnUniversalProfileDependsOnValidationRule) other;
            return Intrinsics.m123810e(this.__typename, onUniversalProfileDependsOnValidationRule.__typename) && Intrinsics.m123810e(this.universalProfileDependsOnValidationRule, onUniversalProfileDependsOnValidationRule.universalProfileDependsOnValidationRule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDependsOnValidationRule.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUniversalProfileDependsOnValidationRule(__typename=" + this.__typename + ", universalProfileDependsOnValidationRule=" + this.universalProfileDependsOnValidationRule + ")";
        }
    }

    /* compiled from: UniversalProfileValidationRule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/se$c;", "", "", "__typename", "Ltm/m9;", "universalProfileIntegerRangeValidationRule", "<init>", "(Ljava/lang/String;Ltm/m9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/m9;", "()Ltm/m9;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.se$c, reason: from toString */
    public static final /* data */ class OnUniversalProfileIntegerRangeValidationRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileIntegerRangeValidationRule universalProfileIntegerRangeValidationRule;

        public OnUniversalProfileIntegerRangeValidationRule(@NotNull String __typename, @NotNull UniversalProfileIntegerRangeValidationRule universalProfileIntegerRangeValidationRule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileIntegerRangeValidationRule, "universalProfileIntegerRangeValidationRule");
            this.__typename = __typename;
            this.universalProfileIntegerRangeValidationRule = universalProfileIntegerRangeValidationRule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileIntegerRangeValidationRule getUniversalProfileIntegerRangeValidationRule() {
            return this.universalProfileIntegerRangeValidationRule;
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
            if (!(other instanceof OnUniversalProfileIntegerRangeValidationRule)) {
                return false;
            }
            OnUniversalProfileIntegerRangeValidationRule onUniversalProfileIntegerRangeValidationRule = (OnUniversalProfileIntegerRangeValidationRule) other;
            return Intrinsics.m123810e(this.__typename, onUniversalProfileIntegerRangeValidationRule.__typename) && Intrinsics.m123810e(this.universalProfileIntegerRangeValidationRule, onUniversalProfileIntegerRangeValidationRule.universalProfileIntegerRangeValidationRule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileIntegerRangeValidationRule.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUniversalProfileIntegerRangeValidationRule(__typename=" + this.__typename + ", universalProfileIntegerRangeValidationRule=" + this.universalProfileIntegerRangeValidationRule + ")";
        }
    }

    /* compiled from: UniversalProfileValidationRule.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/se$d;", "", "", "__typename", "Ltm/wb;", "universalProfileRegexValidationRule", "<init>", "(Ljava/lang/String;Ltm/wb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/wb;", "()Ltm/wb;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.se$d, reason: from toString */
    public static final /* data */ class OnUniversalProfileRegexValidationRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileRegexValidationRule universalProfileRegexValidationRule;

        public OnUniversalProfileRegexValidationRule(@NotNull String __typename, @NotNull UniversalProfileRegexValidationRule universalProfileRegexValidationRule) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileRegexValidationRule, "universalProfileRegexValidationRule");
            this.__typename = __typename;
            this.universalProfileRegexValidationRule = universalProfileRegexValidationRule;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileRegexValidationRule getUniversalProfileRegexValidationRule() {
            return this.universalProfileRegexValidationRule;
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
            if (!(other instanceof OnUniversalProfileRegexValidationRule)) {
                return false;
            }
            OnUniversalProfileRegexValidationRule onUniversalProfileRegexValidationRule = (OnUniversalProfileRegexValidationRule) other;
            return Intrinsics.m123810e(this.__typename, onUniversalProfileRegexValidationRule.__typename) && Intrinsics.m123810e(this.universalProfileRegexValidationRule, onUniversalProfileRegexValidationRule.universalProfileRegexValidationRule);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileRegexValidationRule.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnUniversalProfileRegexValidationRule(__typename=" + this.__typename + ", universalProfileRegexValidationRule=" + this.universalProfileRegexValidationRule + ")";
        }
    }

    public UniversalProfileValidationRule(@NotNull String __typename, @NotNull String errorMessage, OnUniversalProfileRegexValidationRule onUniversalProfileRegexValidationRule, OnUniversalProfileIntegerRangeValidationRule onUniversalProfileIntegerRangeValidationRule, OnUniversalProfileAgeRangeValidationRule onUniversalProfileAgeRangeValidationRule, OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRule) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.__typename = __typename;
        this.errorMessage = errorMessage;
        this.onUniversalProfileRegexValidationRule = onUniversalProfileRegexValidationRule;
        this.onUniversalProfileIntegerRangeValidationRule = onUniversalProfileIntegerRangeValidationRule;
        this.onUniversalProfileAgeRangeValidationRule = onUniversalProfileAgeRangeValidationRule;
        this.onUniversalProfileDependsOnValidationRule = onUniversalProfileDependsOnValidationRule;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: b, reason: from getter */
    public final OnUniversalProfileAgeRangeValidationRule getOnUniversalProfileAgeRangeValidationRule() {
        return this.onUniversalProfileAgeRangeValidationRule;
    }

    /* renamed from: c, reason: from getter */
    public final OnUniversalProfileDependsOnValidationRule getOnUniversalProfileDependsOnValidationRule() {
        return this.onUniversalProfileDependsOnValidationRule;
    }

    /* renamed from: d, reason: from getter */
    public final OnUniversalProfileIntegerRangeValidationRule getOnUniversalProfileIntegerRangeValidationRule() {
        return this.onUniversalProfileIntegerRangeValidationRule;
    }

    /* renamed from: e, reason: from getter */
    public final OnUniversalProfileRegexValidationRule getOnUniversalProfileRegexValidationRule() {
        return this.onUniversalProfileRegexValidationRule;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileValidationRule)) {
            return false;
        }
        UniversalProfileValidationRule universalProfileValidationRule = (UniversalProfileValidationRule) other;
        return Intrinsics.m123810e(this.__typename, universalProfileValidationRule.__typename) && Intrinsics.m123810e(this.errorMessage, universalProfileValidationRule.errorMessage) && Intrinsics.m123810e(this.onUniversalProfileRegexValidationRule, universalProfileValidationRule.onUniversalProfileRegexValidationRule) && Intrinsics.m123810e(this.onUniversalProfileIntegerRangeValidationRule, universalProfileValidationRule.onUniversalProfileIntegerRangeValidationRule) && Intrinsics.m123810e(this.onUniversalProfileAgeRangeValidationRule, universalProfileValidationRule.onUniversalProfileAgeRangeValidationRule) && Intrinsics.m123810e(this.onUniversalProfileDependsOnValidationRule, universalProfileValidationRule.onUniversalProfileDependsOnValidationRule);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        OnUniversalProfileRegexValidationRule onUniversalProfileRegexValidationRule = this.onUniversalProfileRegexValidationRule;
        int iHashCode2 = (iHashCode + (onUniversalProfileRegexValidationRule == null ? 0 : onUniversalProfileRegexValidationRule.hashCode())) * 31;
        OnUniversalProfileIntegerRangeValidationRule onUniversalProfileIntegerRangeValidationRule = this.onUniversalProfileIntegerRangeValidationRule;
        int iHashCode3 = (iHashCode2 + (onUniversalProfileIntegerRangeValidationRule == null ? 0 : onUniversalProfileIntegerRangeValidationRule.hashCode())) * 31;
        OnUniversalProfileAgeRangeValidationRule onUniversalProfileAgeRangeValidationRule = this.onUniversalProfileAgeRangeValidationRule;
        int iHashCode4 = (iHashCode3 + (onUniversalProfileAgeRangeValidationRule == null ? 0 : onUniversalProfileAgeRangeValidationRule.hashCode())) * 31;
        OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRule = this.onUniversalProfileDependsOnValidationRule;
        return iHashCode4 + (onUniversalProfileDependsOnValidationRule != null ? onUniversalProfileDependsOnValidationRule.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileValidationRule(__typename=" + this.__typename + ", errorMessage=" + this.errorMessage + ", onUniversalProfileRegexValidationRule=" + this.onUniversalProfileRegexValidationRule + ", onUniversalProfileIntegerRangeValidationRule=" + this.onUniversalProfileIntegerRangeValidationRule + ", onUniversalProfileAgeRangeValidationRule=" + this.onUniversalProfileAgeRangeValidationRule + ", onUniversalProfileDependsOnValidationRule=" + this.onUniversalProfileDependsOnValidationRule + ")";
    }
}
