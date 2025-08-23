package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSortAndFilter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0007\u0016\u0017\u0012\u0018\u0019\u0014\u001aB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, m122960d2 = {"Lsy/jz;", "Lma/m0;", "", "Lsy/jz$g;", "sortAndFilter", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.jz, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class TravelerSortAndFilter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SortAndFilter> sortAndFilter;

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/jz$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$a, reason: from toString */
    public static final /* data */ class ClickAnalytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics1(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClickAnalytics1)) {
                return false;
            }
            ClickAnalytics1 clickAnalytics1 = (ClickAnalytics1) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics1.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics1.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics1(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/jz$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$b, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/jz$c;", "", "", "__typename", "Lsy/jz$d;", "onIcon", "<init>", "(Ljava/lang/String;Lsy/jz$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/jz$d;", "()Lsy/jz$d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$c, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnIcon onIcon;

        public Graphic(@NotNull String __typename, OnIcon onIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onIcon = onIcon;
        }

        /* renamed from: a, reason: from getter */
        public final OnIcon getOnIcon() {
            return this.onIcon;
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
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.onIcon, graphic.onIcon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnIcon onIcon = this.onIcon;
            return iHashCode + (onIcon == null ? 0 : onIcon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", onIcon=" + this.onIcon + ")";
        }
    }

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/jz$d;", "", "", "title", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$d, reason: from toString */
    public static final /* data */ class OnIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public OnIcon(String str, @NotNull String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.title = str;
            this.token = token;
        }

        /* renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnIcon)) {
                return false;
            }
            OnIcon onIcon = (OnIcon) other;
            return Intrinsics.m123810e(this.title, onIcon.title) && Intrinsics.m123810e(this.token, onIcon.token);
        }

        public int hashCode() {
            String str = this.title;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIcon(title=" + this.title + ", token=" + this.token + ")";
        }
    }

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJV\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b \u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, m122960d2 = {"Lsy/jz$e;", "", "", DialogElement.JSON_PROPERTY_ARIA_LABEL, PillElement.JSON_PROPERTY_LABEL, "", "isSelected", "optionValue", "description", "Lsy/jz$b;", "clickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lsy/jz$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lsy/jz$b;)Lsy/jz$e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PhoneLaunchActivity.TAG, "Z", "h", "()Z", "d", "g", "e", "Lsy/jz$b;", "()Lsy/jz$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$e, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String ariaLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean isSelected;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String optionValue;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ClickAnalytics clickAnalytics;

        public Option(String str, String str2, boolean z14, String str3, String str4, ClickAnalytics clickAnalytics) {
            this.ariaLabel = str;
            this.label = str2;
            this.isSelected = z14;
            this.optionValue = str3;
            this.description = str4;
            this.clickAnalytics = clickAnalytics;
        }

        /* renamed from: b */
        public static /* synthetic */ Option m220553b(Option option, String str, String str2, boolean z14, String str3, String str4, ClickAnalytics clickAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option.ariaLabel;
            }
            if ((i14 & 2) != 0) {
                str2 = option.label;
            }
            if ((i14 & 4) != 0) {
                z14 = option.isSelected;
            }
            if ((i14 & 8) != 0) {
                str3 = option.optionValue;
            }
            if ((i14 & 16) != 0) {
                str4 = option.description;
            }
            if ((i14 & 32) != 0) {
                clickAnalytics = option.clickAnalytics;
            }
            String str5 = str4;
            ClickAnalytics clickAnalytics2 = clickAnalytics;
            return option.m220554a(str, str2, z14, str3, str5, clickAnalytics2);
        }

        @NotNull
        /* renamed from: a */
        public final Option m220554a(String ariaLabel, String label, boolean isSelected, String optionValue, String description, ClickAnalytics clickAnalytics) {
            return new Option(ariaLabel, label, isSelected, optionValue, description, clickAnalytics);
        }

        /* renamed from: c, reason: from getter */
        public final String getAriaLabel() {
            return this.ariaLabel;
        }

        /* renamed from: d, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        /* renamed from: e, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.ariaLabel, option.ariaLabel) && Intrinsics.m123810e(this.label, option.label) && this.isSelected == option.isSelected && Intrinsics.m123810e(this.optionValue, option.optionValue) && Intrinsics.m123810e(this.description, option.description) && Intrinsics.m123810e(this.clickAnalytics, option.clickAnalytics);
        }

        /* renamed from: f, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: g, reason: from getter */
        public final String getOptionValue() {
            return this.optionValue;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public int hashCode() {
            String str = this.ariaLabel;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.label;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31;
            String str3 = this.optionValue;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.description;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            ClickAnalytics clickAnalytics = this.clickAnalytics;
            return iHashCode4 + (clickAnalytics != null ? clickAnalytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Option(ariaLabel=" + this.ariaLabel + ", label=" + this.label + ", isSelected=" + this.isSelected + ", optionValue=" + this.optionValue + ", description=" + this.description + ", clickAnalytics=" + this.clickAnalytics + ")";
        }
    }

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/jz$f;", "", "", "seeLessLabel", "seeMoreLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$f, reason: from toString */
    public static final /* data */ class ShowListOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String seeLessLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String seeMoreLabel;

        public ShowListOptions(@NotNull String seeLessLabel, @NotNull String seeMoreLabel) {
            Intrinsics.checkNotNullParameter(seeLessLabel, "seeLessLabel");
            Intrinsics.checkNotNullParameter(seeMoreLabel, "seeMoreLabel");
            this.seeLessLabel = seeLessLabel;
            this.seeMoreLabel = seeMoreLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getSeeLessLabel() {
            return this.seeLessLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSeeMoreLabel() {
            return this.seeMoreLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowListOptions)) {
                return false;
            }
            ShowListOptions showListOptions = (ShowListOptions) other;
            return Intrinsics.m123810e(this.seeLessLabel, showListOptions.seeLessLabel) && Intrinsics.m123810e(this.seeMoreLabel, showListOptions.seeMoreLabel);
        }

        public int hashCode() {
            return (this.seeLessLabel.hashCode() * 31) + this.seeMoreLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowListOptions(seeLessLabel=" + this.seeLessLabel + ", seeMoreLabel=" + this.seeMoreLabel + ")";
        }
    }

    /* compiled from: TravelerSortAndFilter.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J~\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b)\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b,\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00061"}, m122960d2 = {"Lsy/jz$g;", "", "", "title", PillElement.JSON_PROPERTY_LABEL, "Lsy/jz$c;", "graphic", "", "Lsy/jz$e;", UrlParamsAndKeys.optionsParam, "Lsy/jz$a;", "clickAnalytics", "initiatedAnalytics", "placeholder", "submittedAnalytics", "Lsy/jz$f;", "showListOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lsy/jz$c;Ljava/util/List;Lsy/jz$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsy/jz$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lsy/jz$c;Ljava/util/List;Lsy/jz$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsy/jz$f;)Lsy/jz$g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/jz$c;", "d", "()Lsy/jz$c;", "Ljava/util/List;", "g", "()Ljava/util/List;", "e", "Lsy/jz$a;", "()Lsy/jz$a;", "h", "j", "i", "Lsy/jz$f;", "()Lsy/jz$f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.jz$g, reason: from toString */
    public static final /* data */ class SortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Option> options;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final ClickAnalytics1 clickAnalytics;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String initiatedAnalytics;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String placeholder;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String submittedAnalytics;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final ShowListOptions showListOptions;

        public SortAndFilter(@NotNull String title, String str, Graphic graphic, @NotNull List<Option> options, ClickAnalytics1 clickAnalytics1, String str2, String str3, String str4, ShowListOptions showListOptions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            this.title = title;
            this.label = str;
            this.graphic = graphic;
            this.options = options;
            this.clickAnalytics = clickAnalytics1;
            this.initiatedAnalytics = str2;
            this.placeholder = str3;
            this.submittedAnalytics = str4;
            this.showListOptions = showListOptions;
        }

        /* renamed from: b */
        public static /* synthetic */ SortAndFilter m220563b(SortAndFilter sortAndFilter, String str, String str2, Graphic graphic, List list, ClickAnalytics1 clickAnalytics1, String str3, String str4, String str5, ShowListOptions showListOptions, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = sortAndFilter.title;
            }
            if ((i14 & 2) != 0) {
                str2 = sortAndFilter.label;
            }
            if ((i14 & 4) != 0) {
                graphic = sortAndFilter.graphic;
            }
            if ((i14 & 8) != 0) {
                list = sortAndFilter.options;
            }
            if ((i14 & 16) != 0) {
                clickAnalytics1 = sortAndFilter.clickAnalytics;
            }
            if ((i14 & 32) != 0) {
                str3 = sortAndFilter.initiatedAnalytics;
            }
            if ((i14 & 64) != 0) {
                str4 = sortAndFilter.placeholder;
            }
            if ((i14 & 128) != 0) {
                str5 = sortAndFilter.submittedAnalytics;
            }
            if ((i14 & 256) != 0) {
                showListOptions = sortAndFilter.showListOptions;
            }
            String str6 = str5;
            ShowListOptions showListOptions2 = showListOptions;
            String str7 = str3;
            String str8 = str4;
            ClickAnalytics1 clickAnalytics12 = clickAnalytics1;
            Graphic graphic2 = graphic;
            return sortAndFilter.m220564a(str, str2, graphic2, list, clickAnalytics12, str7, str8, str6, showListOptions2);
        }

        @NotNull
        /* renamed from: a */
        public final SortAndFilter m220564a(@NotNull String title, String label, Graphic graphic, @NotNull List<Option> options, ClickAnalytics1 clickAnalytics, String initiatedAnalytics, String placeholder, String submittedAnalytics, ShowListOptions showListOptions) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            return new SortAndFilter(title, label, graphic, options, clickAnalytics, initiatedAnalytics, placeholder, submittedAnalytics, showListOptions);
        }

        /* renamed from: c, reason: from getter */
        public final ClickAnalytics1 getClickAnalytics() {
            return this.clickAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: e, reason: from getter */
        public final String getInitiatedAnalytics() {
            return this.initiatedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortAndFilter)) {
                return false;
            }
            SortAndFilter sortAndFilter = (SortAndFilter) other;
            return Intrinsics.m123810e(this.title, sortAndFilter.title) && Intrinsics.m123810e(this.label, sortAndFilter.label) && Intrinsics.m123810e(this.graphic, sortAndFilter.graphic) && Intrinsics.m123810e(this.options, sortAndFilter.options) && Intrinsics.m123810e(this.clickAnalytics, sortAndFilter.clickAnalytics) && Intrinsics.m123810e(this.initiatedAnalytics, sortAndFilter.initiatedAnalytics) && Intrinsics.m123810e(this.placeholder, sortAndFilter.placeholder) && Intrinsics.m123810e(this.submittedAnalytics, sortAndFilter.submittedAnalytics) && Intrinsics.m123810e(this.showListOptions, sortAndFilter.showListOptions);
        }

        /* renamed from: f, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: g */
        public final List<Option> m220569g() {
            return this.options;
        }

        /* renamed from: h, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.label;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Graphic graphic = this.graphic;
            int iHashCode3 = (((iHashCode2 + (graphic == null ? 0 : graphic.hashCode())) * 31) + this.options.hashCode()) * 31;
            ClickAnalytics1 clickAnalytics1 = this.clickAnalytics;
            int iHashCode4 = (iHashCode3 + (clickAnalytics1 == null ? 0 : clickAnalytics1.hashCode())) * 31;
            String str2 = this.initiatedAnalytics;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.placeholder;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.submittedAnalytics;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            ShowListOptions showListOptions = this.showListOptions;
            return iHashCode7 + (showListOptions != null ? showListOptions.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final ShowListOptions getShowListOptions() {
            return this.showListOptions;
        }

        /* renamed from: j, reason: from getter */
        public final String getSubmittedAnalytics() {
            return this.submittedAnalytics;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public String toString() {
            return "SortAndFilter(title=" + this.title + ", label=" + this.label + ", graphic=" + this.graphic + ", options=" + this.options + ", clickAnalytics=" + this.clickAnalytics + ", initiatedAnalytics=" + this.initiatedAnalytics + ", placeholder=" + this.placeholder + ", submittedAnalytics=" + this.submittedAnalytics + ", showListOptions=" + this.showListOptions + ")";
        }
    }

    public TravelerSortAndFilter(@NotNull List<SortAndFilter> sortAndFilter) {
        Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
        this.sortAndFilter = sortAndFilter;
    }

    @NotNull
    /* renamed from: a */
    public final List<SortAndFilter> m220544a() {
        return this.sortAndFilter;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TravelerSortAndFilter) && Intrinsics.m123810e(this.sortAndFilter, ((TravelerSortAndFilter) other).sortAndFilter);
    }

    public int hashCode() {
        return this.sortAndFilter.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerSortAndFilter(sortAndFilter=" + this.sortAndFilter + ")";
    }
}
