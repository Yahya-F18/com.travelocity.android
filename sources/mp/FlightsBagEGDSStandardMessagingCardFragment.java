package mp;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;

/* compiled from: FlightsBagEGDSStandardMessagingCardFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, m122960d2 = {"Lmp/u0;", "Lma/m0;", "", GrowthMobileProviderImpl.MESSAGE, "Lmp/u0$a;", "graphic", "background", "<init>", "(Ljava/lang/String;Lmp/u0$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lmp/u0$a;", "b", "()Lmp/u0$a;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp.u0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsBagEGDSStandardMessagingCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String background;

    /* compiled from: FlightsBagEGDSStandardMessagingCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmp/u0$a;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mp.u0$a, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IconFragment iconFragment;

        public Graphic(@NotNull String __typename, IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.iconFragment, graphic.iconFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IconFragment iconFragment = this.iconFragment;
            return iHashCode + (iconFragment == null ? 0 : iconFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    public FlightsBagEGDSStandardMessagingCardFragment(@NotNull String message, Graphic graphic, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.graphic = graphic;
        this.background = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    /* renamed from: b, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsBagEGDSStandardMessagingCardFragment)) {
            return false;
        }
        FlightsBagEGDSStandardMessagingCardFragment flightsBagEGDSStandardMessagingCardFragment = (FlightsBagEGDSStandardMessagingCardFragment) other;
        return Intrinsics.m123810e(this.message, flightsBagEGDSStandardMessagingCardFragment.message) && Intrinsics.m123810e(this.graphic, flightsBagEGDSStandardMessagingCardFragment.graphic) && Intrinsics.m123810e(this.background, flightsBagEGDSStandardMessagingCardFragment.background);
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        Graphic graphic = this.graphic;
        int iHashCode2 = (iHashCode + (graphic == null ? 0 : graphic.hashCode())) * 31;
        String str = this.background;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBagEGDSStandardMessagingCardFragment(message=" + this.message + ", graphic=" + this.graphic + ", background=" + this.background + ")";
    }
}
