package ie;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsButton;
import ge.EgdsRadioGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.nr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsRoomsTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0007 $(\u001e&*\"B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001e\u0010\u0016R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b/\u00100\u001a\u0004\b\"\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b*\u00106R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b,\u00106¨\u00068"}, m122960d2 = {"Lie/r;", "Lma/m0;", "Lie/r$a;", "addAnotherRoomButton", "Lie/r$c;", "doneButton", "Lie/r$b;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "", "egdsElementId", "Lie/r$d;", "infantSeatSelection", "", "maxRoomCount", "", "Lie/r$f;", ShareLogConstants.ROOMS, "Lie/r$g;", "validations", "<init>", "(Lie/r$a;Lie/r$c;Lie/r$b;Ljava/lang/String;Lie/r$d;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lie/r$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lie/r$a;", "e", "Lie/r$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lie/r$c;", PhoneLaunchActivity.TAG, "Lie/r$b;", "b", "()Lie/r$b;", "g", "Ljava/lang/String;", "h", "Lie/r$d;", "()Lie/r$d;", "getInfantSeatSelection$annotations", "()V", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.r, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsRoomsTravelerSelector implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AddAnotherRoomButton addAnotherRoomButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DoneButton doneButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseButton closeButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final InfantSeatSelection infantSeatSelection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer maxRoomCount;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Room> rooms;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/r$a;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$a, reason: from toString */
    public static final /* data */ class AddAnotherRoomButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public AddAnotherRoomButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof AddAnotherRoomButton)) {
                return false;
            }
            AddAnotherRoomButton addAnotherRoomButton = (AddAnotherRoomButton) other;
            return Intrinsics.m123810e(this.__typename, addAnotherRoomButton.__typename) && Intrinsics.m123810e(this.egdsButton, addAnotherRoomButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddAnotherRoomButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/r$b;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$b, reason: from toString */
    public static final /* data */ class CloseButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public CloseButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof CloseButton)) {
                return false;
            }
            CloseButton closeButton = (CloseButton) other;
            return Intrinsics.m123810e(this.__typename, closeButton.__typename) && Intrinsics.m123810e(this.egdsButton, closeButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/r$c;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$c, reason: from toString */
    public static final /* data */ class DoneButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public DoneButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof DoneButton)) {
                return false;
            }
            DoneButton doneButton = (DoneButton) other;
            return Intrinsics.m123810e(this.__typename, doneButton.__typename) && Intrinsics.m123810e(this.egdsButton, doneButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DoneButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lie/r$d;", "", "", "__typename", "Lie/e0;", "egdsTravelerInfantSeatSelection", "Lge/v6;", "egdsRadioGroup", "<init>", "(Ljava/lang/String;Lie/e0;Lge/v6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lie/e0;", "()Lie/e0;", "Lge/v6;", "()Lge/v6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$d, reason: from toString */
    public static final /* data */ class InfantSeatSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTravelerInfantSeatSelection egdsTravelerInfantSeatSelection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsRadioGroup egdsRadioGroup;

        public InfantSeatSelection(@NotNull String __typename, @NotNull EgdsTravelerInfantSeatSelection egdsTravelerInfantSeatSelection, @NotNull EgdsRadioGroup egdsRadioGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTravelerInfantSeatSelection, "egdsTravelerInfantSeatSelection");
            Intrinsics.checkNotNullParameter(egdsRadioGroup, "egdsRadioGroup");
            this.__typename = __typename;
            this.egdsTravelerInfantSeatSelection = egdsTravelerInfantSeatSelection;
            this.egdsRadioGroup = egdsRadioGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsRadioGroup getEgdsRadioGroup() {
            return this.egdsRadioGroup;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EgdsTravelerInfantSeatSelection getEgdsTravelerInfantSeatSelection() {
            return this.egdsTravelerInfantSeatSelection;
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
            if (!(other instanceof InfantSeatSelection)) {
                return false;
            }
            InfantSeatSelection infantSeatSelection = (InfantSeatSelection) other;
            return Intrinsics.m123810e(this.__typename, infantSeatSelection.__typename) && Intrinsics.m123810e(this.egdsTravelerInfantSeatSelection, infantSeatSelection.egdsTravelerInfantSeatSelection) && Intrinsics.m123810e(this.egdsRadioGroup, infantSeatSelection.egdsRadioGroup);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.egdsTravelerInfantSeatSelection.hashCode()) * 31) + this.egdsRadioGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfantSeatSelection(__typename=" + this.__typename + ", egdsTravelerInfantSeatSelection=" + this.egdsTravelerInfantSeatSelection + ", egdsRadioGroup=" + this.egdsRadioGroup + ")";
        }
    }

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lie/r$e;", "", "Lmd0/nr0;", "type", "<init>", "(Lmd0/nr0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/nr0;", "()Lmd0/nr0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$e, reason: from toString */
    public static final /* data */ class OnEGDSTravelersInputValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final nr0 type;

        public OnEGDSTravelersInputValidation(@NotNull nr0 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final nr0 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSTravelersInputValidation) && this.type == ((OnEGDSTravelersInputValidation) other).type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTravelersInputValidation(type=" + this.type + ")";
        }
    }

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/r$f;", "", "", "__typename", "Lie/l0;", "egdsTravelerSelectorRoom", "<init>", "(Ljava/lang/String;Lie/l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/l0;", "()Lie/l0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$f, reason: from toString */
    public static final /* data */ class Room {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTravelerSelectorRoom egdsTravelerSelectorRoom;

        public Room(@NotNull String __typename, @NotNull EgdsTravelerSelectorRoom egdsTravelerSelectorRoom) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTravelerSelectorRoom, "egdsTravelerSelectorRoom");
            this.__typename = __typename;
            this.egdsTravelerSelectorRoom = egdsTravelerSelectorRoom;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTravelerSelectorRoom getEgdsTravelerSelectorRoom() {
            return this.egdsTravelerSelectorRoom;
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
            if (!(other instanceof Room)) {
                return false;
            }
            Room room = (Room) other;
            return Intrinsics.m123810e(this.__typename, room.__typename) && Intrinsics.m123810e(this.egdsTravelerSelectorRoom, room.egdsTravelerSelectorRoom);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTravelerSelectorRoom.hashCode();
        }

        @NotNull
        public String toString() {
            return "Room(__typename=" + this.__typename + ", egdsTravelerSelectorRoom=" + this.egdsTravelerSelectorRoom + ")";
        }
    }

    /* compiled from: EgdsRoomsTravelerSelector.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lie/r$g;", "", "", "__typename", "errorMessage", "Lie/r$e;", "onEGDSTravelersInputValidation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lie/r$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lie/r$e;", "()Lie/r$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.r$g, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String errorMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSTravelersInputValidation onEGDSTravelersInputValidation;

        public Validation(@NotNull String __typename, @NotNull String errorMessage, OnEGDSTravelersInputValidation onEGDSTravelersInputValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.__typename = __typename;
            this.errorMessage = errorMessage;
            this.onEGDSTravelersInputValidation = onEGDSTravelersInputValidation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSTravelersInputValidation getOnEGDSTravelersInputValidation() {
            return this.onEGDSTravelersInputValidation;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.errorMessage, validation.errorMessage) && Intrinsics.m123810e(this.onEGDSTravelersInputValidation, validation.onEGDSTravelersInputValidation);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
            OnEGDSTravelersInputValidation onEGDSTravelersInputValidation = this.onEGDSTravelersInputValidation;
            return iHashCode + (onEGDSTravelersInputValidation == null ? 0 : onEGDSTravelersInputValidation.hashCode());
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", errorMessage=" + this.errorMessage + ", onEGDSTravelersInputValidation=" + this.onEGDSTravelersInputValidation + ")";
        }
    }

    public EgdsRoomsTravelerSelector(@NotNull AddAnotherRoomButton addAnotherRoomButton, @NotNull DoneButton doneButton, @NotNull CloseButton closeButton, String str, InfantSeatSelection infantSeatSelection, Integer num, @NotNull List<Room> rooms, List<Validation> list) {
        Intrinsics.checkNotNullParameter(addAnotherRoomButton, "addAnotherRoomButton");
        Intrinsics.checkNotNullParameter(doneButton, "doneButton");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.addAnotherRoomButton = addAnotherRoomButton;
        this.doneButton = doneButton;
        this.closeButton = closeButton;
        this.egdsElementId = str;
        this.infantSeatSelection = infantSeatSelection;
        this.maxRoomCount = num;
        this.rooms = rooms;
        this.validations = list;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AddAnotherRoomButton getAddAnotherRoomButton() {
        return this.addAnotherRoomButton;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CloseButton getCloseButton() {
        return this.closeButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DoneButton getDoneButton() {
        return this.doneButton;
    }

    /* renamed from: d, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: e, reason: from getter */
    public final InfantSeatSelection getInfantSeatSelection() {
        return this.infantSeatSelection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsRoomsTravelerSelector)) {
            return false;
        }
        EgdsRoomsTravelerSelector egdsRoomsTravelerSelector = (EgdsRoomsTravelerSelector) other;
        return Intrinsics.m123810e(this.addAnotherRoomButton, egdsRoomsTravelerSelector.addAnotherRoomButton) && Intrinsics.m123810e(this.doneButton, egdsRoomsTravelerSelector.doneButton) && Intrinsics.m123810e(this.closeButton, egdsRoomsTravelerSelector.closeButton) && Intrinsics.m123810e(this.egdsElementId, egdsRoomsTravelerSelector.egdsElementId) && Intrinsics.m123810e(this.infantSeatSelection, egdsRoomsTravelerSelector.infantSeatSelection) && Intrinsics.m123810e(this.maxRoomCount, egdsRoomsTravelerSelector.maxRoomCount) && Intrinsics.m123810e(this.rooms, egdsRoomsTravelerSelector.rooms) && Intrinsics.m123810e(this.validations, egdsRoomsTravelerSelector.validations);
    }

    /* renamed from: f, reason: from getter */
    public final Integer getMaxRoomCount() {
        return this.maxRoomCount;
    }

    @NotNull
    /* renamed from: g */
    public final List<Room> m101664g() {
        return this.rooms;
    }

    /* renamed from: h */
    public final List<Validation> m101665h() {
        return this.validations;
    }

    public int hashCode() {
        int iHashCode = ((((this.addAnotherRoomButton.hashCode() * 31) + this.doneButton.hashCode()) * 31) + this.closeButton.hashCode()) * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        InfantSeatSelection infantSeatSelection = this.infantSeatSelection;
        int iHashCode3 = (iHashCode2 + (infantSeatSelection == null ? 0 : infantSeatSelection.hashCode())) * 31;
        Integer num = this.maxRoomCount;
        int iHashCode4 = (((iHashCode3 + (num == null ? 0 : num.hashCode())) * 31) + this.rooms.hashCode()) * 31;
        List<Validation> list = this.validations;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsRoomsTravelerSelector(addAnotherRoomButton=" + this.addAnotherRoomButton + ", doneButton=" + this.doneButton + ", closeButton=" + this.closeButton + ", egdsElementId=" + this.egdsElementId + ", infantSeatSelection=" + this.infantSeatSelection + ", maxRoomCount=" + this.maxRoomCount + ", rooms=" + this.rooms + ", validations=" + this.validations + ")";
    }
}
