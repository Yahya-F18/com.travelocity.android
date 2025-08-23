package h10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicTabs;
import ge.EgdsCardinalLocalizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSDatePickerFlexibilityContentFragment.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0019\u001d\u0017$B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lh10/e;", "Lma/m0;", "Lh10/e$a;", "calendarContent", "Lh10/e$b;", "contentSelector", "Lh10/e$d;", "flexibleDatesContent", "Lh10/e$c;", "flexibilityLabel", "<init>", "(Lh10/e$a;Lh10/e$b;Lh10/e$d;Lh10/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lh10/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lh10/e$a;", "e", "Lh10/e$b;", "b", "()Lh10/e$b;", PhoneLaunchActivity.TAG, "Lh10/e$d;", "()Lh10/e$d;", "g", "Lh10/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lh10/e$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h10.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSDatePickerFlexibilityContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CalendarContent calendarContent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ContentSelector contentSelector;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlexibleDatesContent flexibleDatesContent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final FlexibilityLabel flexibilityLabel;

    /* compiled from: EGDSDatePickerFlexibilityContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh10/e$a;", "", "", "__typename", "Lh10/a;", "eGDSDatePickerFlexibilityCalendarContentFragment", "<init>", "(Ljava/lang/String;Lh10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lh10/a;", "()Lh10/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h10.e$a, reason: from toString */
    public static final /* data */ class CalendarContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragment;

        public CalendarContent(@NotNull String __typename, @NotNull EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSDatePickerFlexibilityCalendarContentFragment, "eGDSDatePickerFlexibilityCalendarContentFragment");
            this.__typename = __typename;
            this.eGDSDatePickerFlexibilityCalendarContentFragment = eGDSDatePickerFlexibilityCalendarContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSDatePickerFlexibilityCalendarContentFragment getEGDSDatePickerFlexibilityCalendarContentFragment() {
            return this.eGDSDatePickerFlexibilityCalendarContentFragment;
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
            if (!(other instanceof CalendarContent)) {
                return false;
            }
            CalendarContent calendarContent = (CalendarContent) other;
            return Intrinsics.m123810e(this.__typename, calendarContent.__typename) && Intrinsics.m123810e(this.eGDSDatePickerFlexibilityCalendarContentFragment, calendarContent.eGDSDatePickerFlexibilityCalendarContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSDatePickerFlexibilityCalendarContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CalendarContent(__typename=" + this.__typename + ", eGDSDatePickerFlexibilityCalendarContentFragment=" + this.eGDSDatePickerFlexibilityCalendarContentFragment + ")";
        }
    }

    /* compiled from: EGDSDatePickerFlexibilityContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh10/e$b;", "", "", "__typename", "Lge/d1;", "egdsBasicTabs", "<init>", "(Ljava/lang/String;Lge/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d1;", "()Lge/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h10.e$b, reason: from toString */
    public static final /* data */ class ContentSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicTabs egdsBasicTabs;

        public ContentSelector(@NotNull String __typename, EgdsBasicTabs egdsBasicTabs) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicTabs = egdsBasicTabs;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicTabs getEgdsBasicTabs() {
            return this.egdsBasicTabs;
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
            if (!(other instanceof ContentSelector)) {
                return false;
            }
            ContentSelector contentSelector = (ContentSelector) other;
            return Intrinsics.m123810e(this.__typename, contentSelector.__typename) && Intrinsics.m123810e(this.egdsBasicTabs, contentSelector.egdsBasicTabs);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicTabs egdsBasicTabs = this.egdsBasicTabs;
            return iHashCode + (egdsBasicTabs == null ? 0 : egdsBasicTabs.hashCode());
        }

        @NotNull
        public String toString() {
            return "ContentSelector(__typename=" + this.__typename + ", egdsBasicTabs=" + this.egdsBasicTabs + ")";
        }
    }

    /* compiled from: EGDSDatePickerFlexibilityContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh10/e$c;", "", "", "__typename", "Lge/t1;", "egdsCardinalLocalizedText", "<init>", "(Ljava/lang/String;Lge/t1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/t1;", "()Lge/t1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h10.e$c, reason: from toString */
    public static final /* data */ class FlexibilityLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCardinalLocalizedText egdsCardinalLocalizedText;

        public FlexibilityLabel(@NotNull String __typename, @NotNull EgdsCardinalLocalizedText egdsCardinalLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCardinalLocalizedText, "egdsCardinalLocalizedText");
            this.__typename = __typename;
            this.egdsCardinalLocalizedText = egdsCardinalLocalizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCardinalLocalizedText getEgdsCardinalLocalizedText() {
            return this.egdsCardinalLocalizedText;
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
            if (!(other instanceof FlexibilityLabel)) {
                return false;
            }
            FlexibilityLabel flexibilityLabel = (FlexibilityLabel) other;
            return Intrinsics.m123810e(this.__typename, flexibilityLabel.__typename) && Intrinsics.m123810e(this.egdsCardinalLocalizedText, flexibilityLabel.egdsCardinalLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCardinalLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexibilityLabel(__typename=" + this.__typename + ", egdsCardinalLocalizedText=" + this.egdsCardinalLocalizedText + ")";
        }
    }

    /* compiled from: EGDSDatePickerFlexibilityContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lh10/e$d;", "", "", "__typename", "Lh10/k;", "eGDSDatePickerFlexibilityDatesContentFragment", "<init>", "(Ljava/lang/String;Lh10/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lh10/k;", "()Lh10/k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h10.e$d, reason: from toString */
    public static final /* data */ class FlexibleDatesContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment;

        public FlexibleDatesContent(@NotNull String __typename, @NotNull EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSDatePickerFlexibilityDatesContentFragment, "eGDSDatePickerFlexibilityDatesContentFragment");
            this.__typename = __typename;
            this.eGDSDatePickerFlexibilityDatesContentFragment = eGDSDatePickerFlexibilityDatesContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSDatePickerFlexibilityDatesContentFragment getEGDSDatePickerFlexibilityDatesContentFragment() {
            return this.eGDSDatePickerFlexibilityDatesContentFragment;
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
            if (!(other instanceof FlexibleDatesContent)) {
                return false;
            }
            FlexibleDatesContent flexibleDatesContent = (FlexibleDatesContent) other;
            return Intrinsics.m123810e(this.__typename, flexibleDatesContent.__typename) && Intrinsics.m123810e(this.eGDSDatePickerFlexibilityDatesContentFragment, flexibleDatesContent.eGDSDatePickerFlexibilityDatesContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSDatePickerFlexibilityDatesContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlexibleDatesContent(__typename=" + this.__typename + ", eGDSDatePickerFlexibilityDatesContentFragment=" + this.eGDSDatePickerFlexibilityDatesContentFragment + ")";
        }
    }

    public EGDSDatePickerFlexibilityContentFragment(CalendarContent calendarContent, ContentSelector contentSelector, FlexibleDatesContent flexibleDatesContent, FlexibilityLabel flexibilityLabel) {
        this.calendarContent = calendarContent;
        this.contentSelector = contentSelector;
        this.flexibleDatesContent = flexibleDatesContent;
        this.flexibilityLabel = flexibilityLabel;
    }

    /* renamed from: a, reason: from getter */
    public final CalendarContent getCalendarContent() {
        return this.calendarContent;
    }

    /* renamed from: b, reason: from getter */
    public final ContentSelector getContentSelector() {
        return this.contentSelector;
    }

    /* renamed from: c, reason: from getter */
    public final FlexibilityLabel getFlexibilityLabel() {
        return this.flexibilityLabel;
    }

    /* renamed from: d, reason: from getter */
    public final FlexibleDatesContent getFlexibleDatesContent() {
        return this.flexibleDatesContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSDatePickerFlexibilityContentFragment)) {
            return false;
        }
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragment = (EGDSDatePickerFlexibilityContentFragment) other;
        return Intrinsics.m123810e(this.calendarContent, eGDSDatePickerFlexibilityContentFragment.calendarContent) && Intrinsics.m123810e(this.contentSelector, eGDSDatePickerFlexibilityContentFragment.contentSelector) && Intrinsics.m123810e(this.flexibleDatesContent, eGDSDatePickerFlexibilityContentFragment.flexibleDatesContent) && Intrinsics.m123810e(this.flexibilityLabel, eGDSDatePickerFlexibilityContentFragment.flexibilityLabel);
    }

    public int hashCode() {
        CalendarContent calendarContent = this.calendarContent;
        int iHashCode = (calendarContent == null ? 0 : calendarContent.hashCode()) * 31;
        ContentSelector contentSelector = this.contentSelector;
        int iHashCode2 = (iHashCode + (contentSelector == null ? 0 : contentSelector.hashCode())) * 31;
        FlexibleDatesContent flexibleDatesContent = this.flexibleDatesContent;
        int iHashCode3 = (iHashCode2 + (flexibleDatesContent == null ? 0 : flexibleDatesContent.hashCode())) * 31;
        FlexibilityLabel flexibilityLabel = this.flexibilityLabel;
        return iHashCode3 + (flexibilityLabel != null ? flexibilityLabel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSDatePickerFlexibilityContentFragment(calendarContent=" + this.calendarContent + ", contentSelector=" + this.contentSelector + ", flexibleDatesContent=" + this.flexibleDatesContent + ", flexibilityLabel=" + this.flexibilityLabel + ")";
    }
}
