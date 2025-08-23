package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesStripeSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001:\r.37?C15AE&(+=Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b3\u00109R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b7\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b&\u0010I¨\u0006J"}, m122960d2 = {"Lkc/iq;", "Lma/m0;", "Lkc/iq$g;", "getLinkButton", "Lkc/iq$h;", "getLinkCoachMark", "", "Lkc/iq$i;", "impressionAnalytics", "Lkc/iq$l;", "toolboxButton", "Lkc/iq$m;", "toolboxCoachMark", "Lkc/iq$j;", "statsButton", "Lkc/iq$k;", "statsCoachMark", "Lkc/iq$b;", "addToCollectionButton", "Lkc/iq$c;", "addToCollectionCoachMark", "Lkc/iq$d;", "addTravelVideoButton", "Lkc/iq$e;", "addTravelVideoCoachMark", "<init>", "(Lkc/iq$g;Lkc/iq$h;Ljava/util/List;Lkc/iq$l;Lkc/iq$m;Lkc/iq$j;Lkc/iq$k;Lkc/iq$b;Lkc/iq$c;Lkc/iq$d;Lkc/iq$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkc/iq$g;", "e", "()Lkc/iq$g;", "Lkc/iq$h;", PhoneLaunchActivity.TAG, "()Lkc/iq$h;", "Ljava/util/List;", "g", "()Ljava/util/List;", "Lkc/iq$l;", "j", "()Lkc/iq$l;", "h", "Lkc/iq$m;", "k", "()Lkc/iq$m;", "i", "Lkc/iq$j;", "()Lkc/iq$j;", "Lkc/iq$k;", "()Lkc/iq$k;", "Lkc/iq$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/iq$b;", "l", "Lkc/iq$c;", "b", "()Lkc/iq$c;", "m", "Lkc/iq$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/iq$d;", "n", "Lkc/iq$e;", "()Lkc/iq$e;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.iq, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesStripeSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final GetLinkButton getLinkButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final GetLinkCoachMark getLinkCoachMark;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToolboxButton toolboxButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ToolboxCoachMark toolboxCoachMark;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final StatsButton statsButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final StatsCoachMark statsCoachMark;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final AddToCollectionButton addToCollectionButton;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final AddToCollectionCoachMark addToCollectionCoachMark;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final AddTravelVideoButton addTravelVideoButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final AddTravelVideoCoachMark addTravelVideoCoachMark;

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$a;", "", "", "__typename", "Lkc/gm;", "affiliatesSelectVideoAction", "<init>", "(Ljava/lang/String;Lkc/gm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/gm;", "()Lkc/gm;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesSelectVideoAction affiliatesSelectVideoAction;

        public Action(@NotNull String __typename, AffiliatesSelectVideoAction affiliatesSelectVideoAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesSelectVideoAction = affiliatesSelectVideoAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesSelectVideoAction getAffiliatesSelectVideoAction() {
            return this.affiliatesSelectVideoAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.affiliatesSelectVideoAction, action.affiliatesSelectVideoAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesSelectVideoAction affiliatesSelectVideoAction = this.affiliatesSelectVideoAction;
            return iHashCode + (affiliatesSelectVideoAction == null ? 0 : affiliatesSelectVideoAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", affiliatesSelectVideoAction=" + this.affiliatesSelectVideoAction + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$b;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$b, reason: from toString */
    public static final /* data */ class AddToCollectionButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public AddToCollectionButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof AddToCollectionButton)) {
                return false;
            }
            AddToCollectionButton addToCollectionButton = (AddToCollectionButton) other;
            return Intrinsics.m123810e(this.__typename, addToCollectionButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, addToCollectionButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddToCollectionButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$c;", "", "", "__typename", "Lkc/j4;", "affiliatesCoachMark", "<init>", "(Ljava/lang/String;Lkc/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/j4;", "()Lkc/j4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$c, reason: from toString */
    public static final /* data */ class AddToCollectionCoachMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCoachMark affiliatesCoachMark;

        public AddToCollectionCoachMark(@NotNull String __typename, @NotNull AffiliatesCoachMark affiliatesCoachMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
            this.__typename = __typename;
            this.affiliatesCoachMark = affiliatesCoachMark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCoachMark getAffiliatesCoachMark() {
            return this.affiliatesCoachMark;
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
            if (!(other instanceof AddToCollectionCoachMark)) {
                return false;
            }
            AddToCollectionCoachMark addToCollectionCoachMark = (AddToCollectionCoachMark) other;
            return Intrinsics.m123810e(this.__typename, addToCollectionCoachMark.__typename) && Intrinsics.m123810e(this.affiliatesCoachMark, addToCollectionCoachMark.affiliatesCoachMark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCoachMark.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddToCollectionCoachMark(__typename=" + this.__typename + ", affiliatesCoachMark=" + this.affiliatesCoachMark + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lkc/iq$d;", "", "Lkc/iq$f;", "button", "", "showActionProgress", "Lkc/iq$a;", "action", "<init>", "(Lkc/iq$f;Ljava/lang/Boolean;Lkc/iq$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/iq$f;", "b", "()Lkc/iq$f;", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "Lkc/iq$a;", "()Lkc/iq$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$d, reason: from toString */
    public static final /* data */ class AddTravelVideoButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean showActionProgress;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        public AddTravelVideoButton(@NotNull Button button, Boolean bool, @NotNull Action action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.showActionProgress = bool;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Button getButton() {
            return this.button;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getShowActionProgress() {
            return this.showActionProgress;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddTravelVideoButton)) {
                return false;
            }
            AddTravelVideoButton addTravelVideoButton = (AddTravelVideoButton) other;
            return Intrinsics.m123810e(this.button, addTravelVideoButton.button) && Intrinsics.m123810e(this.showActionProgress, addTravelVideoButton.showActionProgress) && Intrinsics.m123810e(this.action, addTravelVideoButton.action);
        }

        public int hashCode() {
            int iHashCode = this.button.hashCode() * 31;
            Boolean bool = this.showActionProgress;
            return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddTravelVideoButton(button=" + this.button + ", showActionProgress=" + this.showActionProgress + ", action=" + this.action + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$e;", "", "", "__typename", "Lkc/j4;", "affiliatesCoachMark", "<init>", "(Ljava/lang/String;Lkc/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/j4;", "()Lkc/j4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$e, reason: from toString */
    public static final /* data */ class AddTravelVideoCoachMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCoachMark affiliatesCoachMark;

        public AddTravelVideoCoachMark(@NotNull String __typename, @NotNull AffiliatesCoachMark affiliatesCoachMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
            this.__typename = __typename;
            this.affiliatesCoachMark = affiliatesCoachMark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCoachMark getAffiliatesCoachMark() {
            return this.affiliatesCoachMark;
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
            if (!(other instanceof AddTravelVideoCoachMark)) {
                return false;
            }
            AddTravelVideoCoachMark addTravelVideoCoachMark = (AddTravelVideoCoachMark) other;
            return Intrinsics.m123810e(this.__typename, addTravelVideoCoachMark.__typename) && Intrinsics.m123810e(this.affiliatesCoachMark, addTravelVideoCoachMark.affiliatesCoachMark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCoachMark.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddTravelVideoCoachMark(__typename=" + this.__typename + ", affiliatesCoachMark=" + this.affiliatesCoachMark + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006%"}, m122960d2 = {"Lkc/iq$f;", "", "", "__typename", "Lke/d3;", "uITertiaryButton", "Lke/c4;", "uiSecondaryButton", "Lke/w3;", "uiPrimaryButton", "Lkc/sy;", "eGDSOverlayButton", "<init>", "(Ljava/lang/String;Lke/d3;Lke/c4;Lke/w3;Lkc/sy;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lke/d3;", "()Lke/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/c4;", "d", "()Lke/c4;", "Lke/w3;", "()Lke/w3;", "Lkc/sy;", "()Lkc/sy;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$f, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UITertiaryButton uITertiaryButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UiSecondaryButton uiSecondaryButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final EGDSOverlayButton eGDSOverlayButton;

        public Button(@NotNull String __typename, UITertiaryButton uITertiaryButton, UiSecondaryButton uiSecondaryButton, UiPrimaryButton uiPrimaryButton, EGDSOverlayButton eGDSOverlayButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uITertiaryButton = uITertiaryButton;
            this.uiSecondaryButton = uiSecondaryButton;
            this.uiPrimaryButton = uiPrimaryButton;
            this.eGDSOverlayButton = eGDSOverlayButton;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSOverlayButton getEGDSOverlayButton() {
            return this.eGDSOverlayButton;
        }

        /* renamed from: b, reason: from getter */
        public final UITertiaryButton getUITertiaryButton() {
            return this.uITertiaryButton;
        }

        /* renamed from: c, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
        }

        /* renamed from: d, reason: from getter */
        public final UiSecondaryButton getUiSecondaryButton() {
            return this.uiSecondaryButton;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.uITertiaryButton, button.uITertiaryButton) && Intrinsics.m123810e(this.uiSecondaryButton, button.uiSecondaryButton) && Intrinsics.m123810e(this.uiPrimaryButton, button.uiPrimaryButton) && Intrinsics.m123810e(this.eGDSOverlayButton, button.eGDSOverlayButton);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UITertiaryButton uITertiaryButton = this.uITertiaryButton;
            int iHashCode2 = (iHashCode + (uITertiaryButton == null ? 0 : uITertiaryButton.hashCode())) * 31;
            UiSecondaryButton uiSecondaryButton = this.uiSecondaryButton;
            int iHashCode3 = (iHashCode2 + (uiSecondaryButton == null ? 0 : uiSecondaryButton.hashCode())) * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            int iHashCode4 = (iHashCode3 + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode())) * 31;
            EGDSOverlayButton eGDSOverlayButton = this.eGDSOverlayButton;
            return iHashCode4 + (eGDSOverlayButton != null ? eGDSOverlayButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", uITertiaryButton=" + this.uITertiaryButton + ", uiSecondaryButton=" + this.uiSecondaryButton + ", uiPrimaryButton=" + this.uiPrimaryButton + ", eGDSOverlayButton=" + this.eGDSOverlayButton + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$g;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$g, reason: from toString */
    public static final /* data */ class GetLinkButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public GetLinkButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof GetLinkButton)) {
                return false;
            }
            GetLinkButton getLinkButton = (GetLinkButton) other;
            return Intrinsics.m123810e(this.__typename, getLinkButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, getLinkButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetLinkButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$h;", "", "", "__typename", "Lkc/j4;", "affiliatesCoachMark", "<init>", "(Ljava/lang/String;Lkc/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/j4;", "()Lkc/j4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$h, reason: from toString */
    public static final /* data */ class GetLinkCoachMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCoachMark affiliatesCoachMark;

        public GetLinkCoachMark(@NotNull String __typename, @NotNull AffiliatesCoachMark affiliatesCoachMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
            this.__typename = __typename;
            this.affiliatesCoachMark = affiliatesCoachMark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCoachMark getAffiliatesCoachMark() {
            return this.affiliatesCoachMark;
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
            if (!(other instanceof GetLinkCoachMark)) {
                return false;
            }
            GetLinkCoachMark getLinkCoachMark = (GetLinkCoachMark) other;
            return Intrinsics.m123810e(this.__typename, getLinkCoachMark.__typename) && Intrinsics.m123810e(this.affiliatesCoachMark, getLinkCoachMark.affiliatesCoachMark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCoachMark.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetLinkCoachMark(__typename=" + this.__typename + ", affiliatesCoachMark=" + this.affiliatesCoachMark + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$i;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$i, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesImpressionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$j;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$j, reason: from toString */
    public static final /* data */ class StatsButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public StatsButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof StatsButton)) {
                return false;
            }
            StatsButton statsButton = (StatsButton) other;
            return Intrinsics.m123810e(this.__typename, statsButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, statsButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatsButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$k;", "", "", "__typename", "Lkc/j4;", "affiliatesCoachMark", "<init>", "(Ljava/lang/String;Lkc/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/j4;", "()Lkc/j4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$k, reason: from toString */
    public static final /* data */ class StatsCoachMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCoachMark affiliatesCoachMark;

        public StatsCoachMark(@NotNull String __typename, @NotNull AffiliatesCoachMark affiliatesCoachMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
            this.__typename = __typename;
            this.affiliatesCoachMark = affiliatesCoachMark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCoachMark getAffiliatesCoachMark() {
            return this.affiliatesCoachMark;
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
            if (!(other instanceof StatsCoachMark)) {
                return false;
            }
            StatsCoachMark statsCoachMark = (StatsCoachMark) other;
            return Intrinsics.m123810e(this.__typename, statsCoachMark.__typename) && Intrinsics.m123810e(this.affiliatesCoachMark, statsCoachMark.affiliatesCoachMark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCoachMark.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatsCoachMark(__typename=" + this.__typename + ", affiliatesCoachMark=" + this.affiliatesCoachMark + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$l;", "", "", "__typename", "Lkc/c3;", "affiliatesButton", "<init>", "(Ljava/lang/String;Lkc/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/c3;", "()Lkc/c3;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$l, reason: from toString */
    public static final /* data */ class ToolboxButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesButton affiliatesButton;

        public ToolboxButton(@NotNull String __typename, @NotNull AffiliatesButton affiliatesButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesButton, "affiliatesButton");
            this.__typename = __typename;
            this.affiliatesButton = affiliatesButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesButton getAffiliatesButton() {
            return this.affiliatesButton;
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
            if (!(other instanceof ToolboxButton)) {
                return false;
            }
            ToolboxButton toolboxButton = (ToolboxButton) other;
            return Intrinsics.m123810e(this.__typename, toolboxButton.__typename) && Intrinsics.m123810e(this.affiliatesButton, toolboxButton.affiliatesButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolboxButton(__typename=" + this.__typename + ", affiliatesButton=" + this.affiliatesButton + ")";
        }
    }

    /* compiled from: AffiliatesStripeSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/iq$m;", "", "", "__typename", "Lkc/j4;", "affiliatesCoachMark", "<init>", "(Ljava/lang/String;Lkc/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/j4;", "()Lkc/j4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.iq$m, reason: from toString */
    public static final /* data */ class ToolboxCoachMark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCoachMark affiliatesCoachMark;

        public ToolboxCoachMark(@NotNull String __typename, @NotNull AffiliatesCoachMark affiliatesCoachMark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesCoachMark, "affiliatesCoachMark");
            this.__typename = __typename;
            this.affiliatesCoachMark = affiliatesCoachMark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCoachMark getAffiliatesCoachMark() {
            return this.affiliatesCoachMark;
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
            if (!(other instanceof ToolboxCoachMark)) {
                return false;
            }
            ToolboxCoachMark toolboxCoachMark = (ToolboxCoachMark) other;
            return Intrinsics.m123810e(this.__typename, toolboxCoachMark.__typename) && Intrinsics.m123810e(this.affiliatesCoachMark, toolboxCoachMark.affiliatesCoachMark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesCoachMark.hashCode();
        }

        @NotNull
        public String toString() {
            return "ToolboxCoachMark(__typename=" + this.__typename + ", affiliatesCoachMark=" + this.affiliatesCoachMark + ")";
        }
    }

    public AffiliatesStripeSuccessResponse(@NotNull GetLinkButton getLinkButton, @NotNull GetLinkCoachMark getLinkCoachMark, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull ToolboxButton toolboxButton, @NotNull ToolboxCoachMark toolboxCoachMark, @NotNull StatsButton statsButton, @NotNull StatsCoachMark statsCoachMark, AddToCollectionButton addToCollectionButton, AddToCollectionCoachMark addToCollectionCoachMark, AddTravelVideoButton addTravelVideoButton, AddTravelVideoCoachMark addTravelVideoCoachMark) {
        Intrinsics.checkNotNullParameter(getLinkButton, "getLinkButton");
        Intrinsics.checkNotNullParameter(getLinkCoachMark, "getLinkCoachMark");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(toolboxButton, "toolboxButton");
        Intrinsics.checkNotNullParameter(toolboxCoachMark, "toolboxCoachMark");
        Intrinsics.checkNotNullParameter(statsButton, "statsButton");
        Intrinsics.checkNotNullParameter(statsCoachMark, "statsCoachMark");
        this.getLinkButton = getLinkButton;
        this.getLinkCoachMark = getLinkCoachMark;
        this.impressionAnalytics = impressionAnalytics;
        this.toolboxButton = toolboxButton;
        this.toolboxCoachMark = toolboxCoachMark;
        this.statsButton = statsButton;
        this.statsCoachMark = statsCoachMark;
        this.addToCollectionButton = addToCollectionButton;
        this.addToCollectionCoachMark = addToCollectionCoachMark;
        this.addTravelVideoButton = addTravelVideoButton;
        this.addTravelVideoCoachMark = addTravelVideoCoachMark;
    }

    /* renamed from: a, reason: from getter */
    public final AddToCollectionButton getAddToCollectionButton() {
        return this.addToCollectionButton;
    }

    /* renamed from: b, reason: from getter */
    public final AddToCollectionCoachMark getAddToCollectionCoachMark() {
        return this.addToCollectionCoachMark;
    }

    /* renamed from: c, reason: from getter */
    public final AddTravelVideoButton getAddTravelVideoButton() {
        return this.addTravelVideoButton;
    }

    /* renamed from: d, reason: from getter */
    public final AddTravelVideoCoachMark getAddTravelVideoCoachMark() {
        return this.addTravelVideoCoachMark;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final GetLinkButton getGetLinkButton() {
        return this.getLinkButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesStripeSuccessResponse)) {
            return false;
        }
        AffiliatesStripeSuccessResponse affiliatesStripeSuccessResponse = (AffiliatesStripeSuccessResponse) other;
        return Intrinsics.m123810e(this.getLinkButton, affiliatesStripeSuccessResponse.getLinkButton) && Intrinsics.m123810e(this.getLinkCoachMark, affiliatesStripeSuccessResponse.getLinkCoachMark) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesStripeSuccessResponse.impressionAnalytics) && Intrinsics.m123810e(this.toolboxButton, affiliatesStripeSuccessResponse.toolboxButton) && Intrinsics.m123810e(this.toolboxCoachMark, affiliatesStripeSuccessResponse.toolboxCoachMark) && Intrinsics.m123810e(this.statsButton, affiliatesStripeSuccessResponse.statsButton) && Intrinsics.m123810e(this.statsCoachMark, affiliatesStripeSuccessResponse.statsCoachMark) && Intrinsics.m123810e(this.addToCollectionButton, affiliatesStripeSuccessResponse.addToCollectionButton) && Intrinsics.m123810e(this.addToCollectionCoachMark, affiliatesStripeSuccessResponse.addToCollectionCoachMark) && Intrinsics.m123810e(this.addTravelVideoButton, affiliatesStripeSuccessResponse.addTravelVideoButton) && Intrinsics.m123810e(this.addTravelVideoCoachMark, affiliatesStripeSuccessResponse.addTravelVideoCoachMark);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final GetLinkCoachMark getGetLinkCoachMark() {
        return this.getLinkCoachMark;
    }

    @NotNull
    /* renamed from: g */
    public final List<ImpressionAnalytic> m117992g() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final StatsButton getStatsButton() {
        return this.statsButton;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.getLinkButton.hashCode() * 31) + this.getLinkCoachMark.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.toolboxButton.hashCode()) * 31) + this.toolboxCoachMark.hashCode()) * 31) + this.statsButton.hashCode()) * 31) + this.statsCoachMark.hashCode()) * 31;
        AddToCollectionButton addToCollectionButton = this.addToCollectionButton;
        int iHashCode2 = (iHashCode + (addToCollectionButton == null ? 0 : addToCollectionButton.hashCode())) * 31;
        AddToCollectionCoachMark addToCollectionCoachMark = this.addToCollectionCoachMark;
        int iHashCode3 = (iHashCode2 + (addToCollectionCoachMark == null ? 0 : addToCollectionCoachMark.hashCode())) * 31;
        AddTravelVideoButton addTravelVideoButton = this.addTravelVideoButton;
        int iHashCode4 = (iHashCode3 + (addTravelVideoButton == null ? 0 : addTravelVideoButton.hashCode())) * 31;
        AddTravelVideoCoachMark addTravelVideoCoachMark = this.addTravelVideoCoachMark;
        return iHashCode4 + (addTravelVideoCoachMark != null ? addTravelVideoCoachMark.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final StatsCoachMark getStatsCoachMark() {
        return this.statsCoachMark;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final ToolboxButton getToolboxButton() {
        return this.toolboxButton;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final ToolboxCoachMark getToolboxCoachMark() {
        return this.toolboxCoachMark;
    }

    @NotNull
    public String toString() {
        return "AffiliatesStripeSuccessResponse(getLinkButton=" + this.getLinkButton + ", getLinkCoachMark=" + this.getLinkCoachMark + ", impressionAnalytics=" + this.impressionAnalytics + ", toolboxButton=" + this.toolboxButton + ", toolboxCoachMark=" + this.toolboxCoachMark + ", statsButton=" + this.statsButton + ", statsCoachMark=" + this.statsCoachMark + ", addToCollectionButton=" + this.addToCollectionButton + ", addToCollectionCoachMark=" + this.addToCollectionCoachMark + ", addTravelVideoButton=" + this.addTravelVideoButton + ", addTravelVideoCoachMark=" + this.addTravelVideoCoachMark + ")";
    }
}
