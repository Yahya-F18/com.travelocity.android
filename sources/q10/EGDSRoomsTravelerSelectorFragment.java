package q10;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSInputValidationFragment;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSRoomsTravelerSelectorFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0005*3\u0014\u001f\"BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013Jr\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001f\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b%\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010-\u001a\u0004\b(\u0010.R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b,\u00101R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b/\u00101¨\u00064"}, m122960d2 = {"Lq10/s;", "Lma/m0;", "", "title", "Lq10/s$c;", "doneButton", "Lq10/s$b;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lq10/s$a;", "addAnotherRoomButton", "egdsElementId", "", "maxRoomCount", "", "Lq10/s$d;", ShareLogConstants.ROOMS, "Lq10/s$e;", "validations", "<init>", "(Ljava/lang/String;Lq10/s$c;Lq10/s$b;Lq10/s$a;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/s$c;Lq10/s$b;Lq10/s$a;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lq10/s;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", "Lq10/s$c;", "()Lq10/s$c;", PhoneLaunchActivity.TAG, "Lq10/s$b;", "()Lq10/s$b;", "g", "Lq10/s$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/s$a;", "h", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSRoomsTravelerSelectorFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DoneButton doneButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloseButton closeButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AddAnotherRoomButton addAnotherRoomButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer maxRoomCount;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Room> rooms;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EGDSRoomsTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/s$a;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.s$a, reason: from toString */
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

    /* compiled from: EGDSRoomsTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/s$b;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.s$b, reason: from toString */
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

    /* compiled from: EGDSRoomsTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/s$c;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.s$c, reason: from toString */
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

    /* compiled from: EGDSRoomsTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/s$d;", "", "", "__typename", "Lq10/n0;", "eGDSTravelerSelectorRoomFragment", "<init>", "(Ljava/lang/String;Lq10/n0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/n0;)Lq10/s$d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/n0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.s$d, reason: from toString */
    public static final /* data */ class Room {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment;

        public Room(@NotNull String __typename, @NotNull EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTravelerSelectorRoomFragment, "eGDSTravelerSelectorRoomFragment");
            this.__typename = __typename;
            this.eGDSTravelerSelectorRoomFragment = eGDSTravelerSelectorRoomFragment;
        }

        /* renamed from: b */
        public static /* synthetic */ Room m192857b(Room room, String str, EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = room.__typename;
            }
            if ((i14 & 2) != 0) {
                eGDSTravelerSelectorRoomFragment = room.eGDSTravelerSelectorRoomFragment;
            }
            return room.m192858a(str, eGDSTravelerSelectorRoomFragment);
        }

        @NotNull
        /* renamed from: a */
        public final Room m192858a(@NotNull String __typename, @NotNull EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTravelerSelectorRoomFragment, "eGDSTravelerSelectorRoomFragment");
            return new Room(__typename, eGDSTravelerSelectorRoomFragment);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EGDSTravelerSelectorRoomFragment getEGDSTravelerSelectorRoomFragment() {
            return this.eGDSTravelerSelectorRoomFragment;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, room.__typename) && Intrinsics.m123810e(this.eGDSTravelerSelectorRoomFragment, room.eGDSTravelerSelectorRoomFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTravelerSelectorRoomFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Room(__typename=" + this.__typename + ", eGDSTravelerSelectorRoomFragment=" + this.eGDSTravelerSelectorRoomFragment + ")";
        }
    }

    /* compiled from: EGDSRoomsTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/s$e;", "", "", "__typename", "Ll10/o;", "eGDSInputValidationFragment", "<init>", "(Ljava/lang/String;Ll10/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/o;", "()Ll10/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.s$e, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSInputValidationFragment eGDSInputValidationFragment;

        public Validation(@NotNull String __typename, @NotNull EGDSInputValidationFragment eGDSInputValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSInputValidationFragment, "eGDSInputValidationFragment");
            this.__typename = __typename;
            this.eGDSInputValidationFragment = eGDSInputValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSInputValidationFragment getEGDSInputValidationFragment() {
            return this.eGDSInputValidationFragment;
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
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.eGDSInputValidationFragment, validation.eGDSInputValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSInputValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", eGDSInputValidationFragment=" + this.eGDSInputValidationFragment + ")";
        }
    }

    public EGDSRoomsTravelerSelectorFragment(@NotNull String title, @NotNull DoneButton doneButton, @NotNull CloseButton closeButton, @NotNull AddAnotherRoomButton addAnotherRoomButton, String str, Integer num, @NotNull List<Room> rooms, List<Validation> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(doneButton, "doneButton");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(addAnotherRoomButton, "addAnotherRoomButton");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.title = title;
        this.doneButton = doneButton;
        this.closeButton = closeButton;
        this.addAnotherRoomButton = addAnotherRoomButton;
        this.egdsElementId = str;
        this.maxRoomCount = num;
        this.rooms = rooms;
        this.validations = list;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSRoomsTravelerSelectorFragment m192841b(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, String str, DoneButton doneButton, CloseButton closeButton, AddAnotherRoomButton addAnotherRoomButton, String str2, Integer num, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGDSRoomsTravelerSelectorFragment.title;
        }
        if ((i14 & 2) != 0) {
            doneButton = eGDSRoomsTravelerSelectorFragment.doneButton;
        }
        if ((i14 & 4) != 0) {
            closeButton = eGDSRoomsTravelerSelectorFragment.closeButton;
        }
        if ((i14 & 8) != 0) {
            addAnotherRoomButton = eGDSRoomsTravelerSelectorFragment.addAnotherRoomButton;
        }
        if ((i14 & 16) != 0) {
            str2 = eGDSRoomsTravelerSelectorFragment.egdsElementId;
        }
        if ((i14 & 32) != 0) {
            num = eGDSRoomsTravelerSelectorFragment.maxRoomCount;
        }
        if ((i14 & 64) != 0) {
            list = eGDSRoomsTravelerSelectorFragment.rooms;
        }
        if ((i14 & 128) != 0) {
            list2 = eGDSRoomsTravelerSelectorFragment.validations;
        }
        List list3 = list;
        List list4 = list2;
        String str3 = str2;
        Integer num2 = num;
        return eGDSRoomsTravelerSelectorFragment.m192842a(str, doneButton, closeButton, addAnotherRoomButton, str3, num2, list3, list4);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSRoomsTravelerSelectorFragment m192842a(@NotNull String title, @NotNull DoneButton doneButton, @NotNull CloseButton closeButton, @NotNull AddAnotherRoomButton addAnotherRoomButton, String egdsElementId, Integer maxRoomCount, @NotNull List<Room> rooms, List<Validation> validations) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(doneButton, "doneButton");
        Intrinsics.checkNotNullParameter(closeButton, "closeButton");
        Intrinsics.checkNotNullParameter(addAnotherRoomButton, "addAnotherRoomButton");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        return new EGDSRoomsTravelerSelectorFragment(title, doneButton, closeButton, addAnotherRoomButton, egdsElementId, maxRoomCount, rooms, validations);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AddAnotherRoomButton getAddAnotherRoomButton() {
        return this.addAnotherRoomButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CloseButton getCloseButton() {
        return this.closeButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DoneButton getDoneButton() {
        return this.doneButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRoomsTravelerSelectorFragment)) {
            return false;
        }
        EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment = (EGDSRoomsTravelerSelectorFragment) other;
        return Intrinsics.m123810e(this.title, eGDSRoomsTravelerSelectorFragment.title) && Intrinsics.m123810e(this.doneButton, eGDSRoomsTravelerSelectorFragment.doneButton) && Intrinsics.m123810e(this.closeButton, eGDSRoomsTravelerSelectorFragment.closeButton) && Intrinsics.m123810e(this.addAnotherRoomButton, eGDSRoomsTravelerSelectorFragment.addAnotherRoomButton) && Intrinsics.m123810e(this.egdsElementId, eGDSRoomsTravelerSelectorFragment.egdsElementId) && Intrinsics.m123810e(this.maxRoomCount, eGDSRoomsTravelerSelectorFragment.maxRoomCount) && Intrinsics.m123810e(this.rooms, eGDSRoomsTravelerSelectorFragment.rooms) && Intrinsics.m123810e(this.validations, eGDSRoomsTravelerSelectorFragment.validations);
    }

    /* renamed from: f, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: g, reason: from getter */
    public final Integer getMaxRoomCount() {
        return this.maxRoomCount;
    }

    @NotNull
    /* renamed from: h */
    public final List<Room> m192848h() {
        return this.rooms;
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.doneButton.hashCode()) * 31) + this.closeButton.hashCode()) * 31) + this.addAnotherRoomButton.hashCode()) * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.maxRoomCount;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.rooms.hashCode()) * 31;
        List<Validation> list = this.validations;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: j */
    public final List<Validation> m192850j() {
        return this.validations;
    }

    @NotNull
    public String toString() {
        return "EGDSRoomsTravelerSelectorFragment(title=" + this.title + ", doneButton=" + this.doneButton + ", closeButton=" + this.closeButton + ", addAnotherRoomButton=" + this.addAnotherRoomButton + ", egdsElementId=" + this.egdsElementId + ", maxRoomCount=" + this.maxRoomCount + ", rooms=" + this.rooms + ", validations=" + this.validations + ")";
    }
}
