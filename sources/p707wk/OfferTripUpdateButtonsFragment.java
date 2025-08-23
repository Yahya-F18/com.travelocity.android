package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferTripUpdateButtonsFragment.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u001d!\u001f(\u001b#BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001b\u0010,R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b#\u0010/¨\u00060"}, m122960d2 = {"Lwk/ua;", "Lma/m0;", "Lwk/ua$a;", "addToTrip", "Lwk/ua$c;", "removeFromTrip", "Lwk/ua$e;", "updateTrip", "Lwk/ua$b;", "addToTripAction", "Lwk/ua$d;", "removeFromTripAction", "Lwk/ua$f;", "updateTripAction", "<init>", "(Lwk/ua$a;Lwk/ua$c;Lwk/ua$e;Lwk/ua$b;Lwk/ua$d;Lwk/ua$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwk/ua$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/ua$a;", "e", "Lwk/ua$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/ua$c;", PhoneLaunchActivity.TAG, "Lwk/ua$e;", "()Lwk/ua$e;", "g", "Lwk/ua$b;", "b", "()Lwk/ua$b;", "h", "Lwk/ua$d;", "()Lwk/ua$d;", "i", "Lwk/ua$f;", "()Lwk/ua$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.ua, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OfferTripUpdateButtonsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AddToTrip addToTrip;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final RemoveFromTrip removeFromTrip;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final UpdateTrip updateTrip;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AddToTripAction addToTripAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final RemoveFromTripAction removeFromTripAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final UpdateTripAction updateTripAction;

    /* compiled from: OfferTripUpdateButtonsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ua$a;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ua$a, reason: from toString */
    public static final /* data */ class AddToTrip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        public AddToTrip(@NotNull String __typename, UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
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
            if (!(other instanceof AddToTrip)) {
                return false;
            }
            AddToTrip addToTrip = (AddToTrip) other;
            return Intrinsics.m123810e(this.__typename, addToTrip.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, addToTrip.uiPrimaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            return iHashCode + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "AddToTrip(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: OfferTripUpdateButtonsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ua$b;", "", "", "__typename", "Lwk/d;", "activityAddToTripActionFragment", "<init>", "(Ljava/lang/String;Lwk/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/d;", "()Lwk/d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ua$b, reason: from toString */
    public static final /* data */ class AddToTripAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityAddToTripActionFragment activityAddToTripActionFragment;

        public AddToTripAction(@NotNull String __typename, @NotNull ActivityAddToTripActionFragment activityAddToTripActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityAddToTripActionFragment, "activityAddToTripActionFragment");
            this.__typename = __typename;
            this.activityAddToTripActionFragment = activityAddToTripActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityAddToTripActionFragment getActivityAddToTripActionFragment() {
            return this.activityAddToTripActionFragment;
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
            if (!(other instanceof AddToTripAction)) {
                return false;
            }
            AddToTripAction addToTripAction = (AddToTripAction) other;
            return Intrinsics.m123810e(this.__typename, addToTripAction.__typename) && Intrinsics.m123810e(this.activityAddToTripActionFragment, addToTripAction.activityAddToTripActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityAddToTripActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddToTripAction(__typename=" + this.__typename + ", activityAddToTripActionFragment=" + this.activityAddToTripActionFragment + ")";
        }
    }

    /* compiled from: OfferTripUpdateButtonsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ua$c;", "", "", "__typename", "Lke/d3;", "uITertiaryButton", "<init>", "(Ljava/lang/String;Lke/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d3;", "()Lke/d3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ua$c, reason: from toString */
    public static final /* data */ class RemoveFromTrip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UITertiaryButton uITertiaryButton;

        public RemoveFromTrip(@NotNull String __typename, UITertiaryButton uITertiaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uITertiaryButton = uITertiaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final UITertiaryButton getUITertiaryButton() {
            return this.uITertiaryButton;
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
            if (!(other instanceof RemoveFromTrip)) {
                return false;
            }
            RemoveFromTrip removeFromTrip = (RemoveFromTrip) other;
            return Intrinsics.m123810e(this.__typename, removeFromTrip.__typename) && Intrinsics.m123810e(this.uITertiaryButton, removeFromTrip.uITertiaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UITertiaryButton uITertiaryButton = this.uITertiaryButton;
            return iHashCode + (uITertiaryButton == null ? 0 : uITertiaryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "RemoveFromTrip(__typename=" + this.__typename + ", uITertiaryButton=" + this.uITertiaryButton + ")";
        }
    }

    /* compiled from: OfferTripUpdateButtonsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ua$d;", "", "", "__typename", "Lwk/o6;", "activityRemoveTripActionFragment", "<init>", "(Ljava/lang/String;Lwk/o6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/o6;", "()Lwk/o6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ua$d, reason: from toString */
    public static final /* data */ class RemoveFromTripAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityRemoveTripActionFragment activityRemoveTripActionFragment;

        public RemoveFromTripAction(@NotNull String __typename, @NotNull ActivityRemoveTripActionFragment activityRemoveTripActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityRemoveTripActionFragment, "activityRemoveTripActionFragment");
            this.__typename = __typename;
            this.activityRemoveTripActionFragment = activityRemoveTripActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityRemoveTripActionFragment getActivityRemoveTripActionFragment() {
            return this.activityRemoveTripActionFragment;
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
            if (!(other instanceof RemoveFromTripAction)) {
                return false;
            }
            RemoveFromTripAction removeFromTripAction = (RemoveFromTripAction) other;
            return Intrinsics.m123810e(this.__typename, removeFromTripAction.__typename) && Intrinsics.m123810e(this.activityRemoveTripActionFragment, removeFromTripAction.activityRemoveTripActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityRemoveTripActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveFromTripAction(__typename=" + this.__typename + ", activityRemoveTripActionFragment=" + this.activityRemoveTripActionFragment + ")";
        }
    }

    /* compiled from: OfferTripUpdateButtonsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ua$e;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ua$e, reason: from toString */
    public static final /* data */ class UpdateTrip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        public UpdateTrip(@NotNull String __typename, UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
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
            if (!(other instanceof UpdateTrip)) {
                return false;
            }
            UpdateTrip updateTrip = (UpdateTrip) other;
            return Intrinsics.m123810e(this.__typename, updateTrip.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, updateTrip.uiPrimaryButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            return iHashCode + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "UpdateTrip(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    /* compiled from: OfferTripUpdateButtonsFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/ua$f;", "", "", "__typename", "Lwk/ha;", "activityUpdateTripActionFragment", "<init>", "(Ljava/lang/String;Lwk/ha;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/ha;", "()Lwk/ha;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.ua$f, reason: from toString */
    public static final /* data */ class UpdateTripAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityUpdateTripActionFragment activityUpdateTripActionFragment;

        public UpdateTripAction(@NotNull String __typename, @NotNull ActivityUpdateTripActionFragment activityUpdateTripActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityUpdateTripActionFragment, "activityUpdateTripActionFragment");
            this.__typename = __typename;
            this.activityUpdateTripActionFragment = activityUpdateTripActionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityUpdateTripActionFragment getActivityUpdateTripActionFragment() {
            return this.activityUpdateTripActionFragment;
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
            if (!(other instanceof UpdateTripAction)) {
                return false;
            }
            UpdateTripAction updateTripAction = (UpdateTripAction) other;
            return Intrinsics.m123810e(this.__typename, updateTripAction.__typename) && Intrinsics.m123810e(this.activityUpdateTripActionFragment, updateTripAction.activityUpdateTripActionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityUpdateTripActionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateTripAction(__typename=" + this.__typename + ", activityUpdateTripActionFragment=" + this.activityUpdateTripActionFragment + ")";
        }
    }

    public OfferTripUpdateButtonsFragment(AddToTrip addToTrip, RemoveFromTrip removeFromTrip, UpdateTrip updateTrip, AddToTripAction addToTripAction, RemoveFromTripAction removeFromTripAction, UpdateTripAction updateTripAction) {
        this.addToTrip = addToTrip;
        this.removeFromTrip = removeFromTrip;
        this.updateTrip = updateTrip;
        this.addToTripAction = addToTripAction;
        this.removeFromTripAction = removeFromTripAction;
        this.updateTripAction = updateTripAction;
    }

    /* renamed from: a, reason: from getter */
    public final AddToTrip getAddToTrip() {
        return this.addToTrip;
    }

    /* renamed from: b, reason: from getter */
    public final AddToTripAction getAddToTripAction() {
        return this.addToTripAction;
    }

    /* renamed from: c, reason: from getter */
    public final RemoveFromTrip getRemoveFromTrip() {
        return this.removeFromTrip;
    }

    /* renamed from: d, reason: from getter */
    public final RemoveFromTripAction getRemoveFromTripAction() {
        return this.removeFromTripAction;
    }

    /* renamed from: e, reason: from getter */
    public final UpdateTrip getUpdateTrip() {
        return this.updateTrip;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferTripUpdateButtonsFragment)) {
            return false;
        }
        OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment = (OfferTripUpdateButtonsFragment) other;
        return Intrinsics.m123810e(this.addToTrip, offerTripUpdateButtonsFragment.addToTrip) && Intrinsics.m123810e(this.removeFromTrip, offerTripUpdateButtonsFragment.removeFromTrip) && Intrinsics.m123810e(this.updateTrip, offerTripUpdateButtonsFragment.updateTrip) && Intrinsics.m123810e(this.addToTripAction, offerTripUpdateButtonsFragment.addToTripAction) && Intrinsics.m123810e(this.removeFromTripAction, offerTripUpdateButtonsFragment.removeFromTripAction) && Intrinsics.m123810e(this.updateTripAction, offerTripUpdateButtonsFragment.updateTripAction);
    }

    /* renamed from: f, reason: from getter */
    public final UpdateTripAction getUpdateTripAction() {
        return this.updateTripAction;
    }

    public int hashCode() {
        AddToTrip addToTrip = this.addToTrip;
        int iHashCode = (addToTrip == null ? 0 : addToTrip.hashCode()) * 31;
        RemoveFromTrip removeFromTrip = this.removeFromTrip;
        int iHashCode2 = (iHashCode + (removeFromTrip == null ? 0 : removeFromTrip.hashCode())) * 31;
        UpdateTrip updateTrip = this.updateTrip;
        int iHashCode3 = (iHashCode2 + (updateTrip == null ? 0 : updateTrip.hashCode())) * 31;
        AddToTripAction addToTripAction = this.addToTripAction;
        int iHashCode4 = (iHashCode3 + (addToTripAction == null ? 0 : addToTripAction.hashCode())) * 31;
        RemoveFromTripAction removeFromTripAction = this.removeFromTripAction;
        int iHashCode5 = (iHashCode4 + (removeFromTripAction == null ? 0 : removeFromTripAction.hashCode())) * 31;
        UpdateTripAction updateTripAction = this.updateTripAction;
        return iHashCode5 + (updateTripAction != null ? updateTripAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OfferTripUpdateButtonsFragment(addToTrip=" + this.addToTrip + ", removeFromTrip=" + this.removeFromTrip + ", updateTrip=" + this.updateTrip + ", addToTripAction=" + this.addToTripAction + ", removeFromTripAction=" + this.removeFromTripAction + ", updateTripAction=" + this.updateTripAction + ")";
    }
}
