package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.xz3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsView.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001:\t&)$2470+1B\u0081\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0004\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b$\u0010-R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00106\u001a\u0004\b7\u00108R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010:\u0012\u0004\b<\u0010/\u001a\u0004\b2\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b0\u0010?R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b@\u0010(\u001a\u0004\b+\u0010*R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bA\u0010(\u001a\u0004\b9\u0010*¨\u0006B"}, m122960d2 = {"Ls30/ip;", "Lma/m0;", "Ls30/ip$e;", "header", "", "Ls30/ip$c;", "elements", "Ls30/ip$d;", "floatingActionButton", "Ls30/ip$h;", "tripFloatingActionButtons", "Ls30/ip$b;", "customerNotifications", "Ls30/ip$a;", "customerNotificationBanner", "Ls30/ip$g;", "toast", "Lmd0/xz3;", "status", "Ls30/ip$f;", "prefetchOperations", "Ls30/ip$i;", "tripsSideEffects", "<init>", "(Ls30/ip$e;Ljava/util/List;Ls30/ip$d;Ljava/util/List;Ls30/ip$b;Ls30/ip$a;Ls30/ip$g;Lmd0/xz3;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/ip$e;", "e", "()Ls30/ip$e;", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ls30/ip$d;", "()Ls30/ip$d;", "getFloatingActionButton$annotations", "()V", "g", "i", "h", "Ls30/ip$b;", "b", "()Ls30/ip$b;", "Ls30/ip$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/ip$a;", "j", "Ls30/ip$g;", "()Ls30/ip$g;", "getToast$annotations", "k", "Lmd0/xz3;", "()Lmd0/xz3;", "l", "m", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ip, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Header header;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FloatingActionButton floatingActionButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<TripFloatingActionButton> tripFloatingActionButtons;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CustomerNotifications customerNotifications;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final CustomerNotificationBanner customerNotificationBanner;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Toast toast;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final xz3 status;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<PrefetchOperation> prefetchOperations;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final List<TripsSideEffect> tripsSideEffects;

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$a;", "", "", "__typename", "Ls30/j8;", "tripsCustomerNotificationQueryParameters", "<init>", "(Ljava/lang/String;Ls30/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/j8;", "()Ls30/j8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$a, reason: from toString */
    public static final /* data */ class CustomerNotificationBanner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCustomerNotificationQueryParameters tripsCustomerNotificationQueryParameters;

        public CustomerNotificationBanner(@NotNull String __typename, @NotNull TripsCustomerNotificationQueryParameters tripsCustomerNotificationQueryParameters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsCustomerNotificationQueryParameters, "tripsCustomerNotificationQueryParameters");
            this.__typename = __typename;
            this.tripsCustomerNotificationQueryParameters = tripsCustomerNotificationQueryParameters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCustomerNotificationQueryParameters getTripsCustomerNotificationQueryParameters() {
            return this.tripsCustomerNotificationQueryParameters;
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
            if (!(other instanceof CustomerNotificationBanner)) {
                return false;
            }
            CustomerNotificationBanner customerNotificationBanner = (CustomerNotificationBanner) other;
            return Intrinsics.m123810e(this.__typename, customerNotificationBanner.__typename) && Intrinsics.m123810e(this.tripsCustomerNotificationQueryParameters, customerNotificationBanner.tripsCustomerNotificationQueryParameters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsCustomerNotificationQueryParameters.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomerNotificationBanner(__typename=" + this.__typename + ", tripsCustomerNotificationQueryParameters=" + this.tripsCustomerNotificationQueryParameters + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$b;", "", "", "__typename", "Ls30/j8;", "tripsCustomerNotificationQueryParameters", "<init>", "(Ljava/lang/String;Ls30/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/j8;", "()Ls30/j8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$b, reason: from toString */
    public static final /* data */ class CustomerNotifications {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsCustomerNotificationQueryParameters tripsCustomerNotificationQueryParameters;

        public CustomerNotifications(@NotNull String __typename, @NotNull TripsCustomerNotificationQueryParameters tripsCustomerNotificationQueryParameters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsCustomerNotificationQueryParameters, "tripsCustomerNotificationQueryParameters");
            this.__typename = __typename;
            this.tripsCustomerNotificationQueryParameters = tripsCustomerNotificationQueryParameters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsCustomerNotificationQueryParameters getTripsCustomerNotificationQueryParameters() {
            return this.tripsCustomerNotificationQueryParameters;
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
            if (!(other instanceof CustomerNotifications)) {
                return false;
            }
            CustomerNotifications customerNotifications = (CustomerNotifications) other;
            return Intrinsics.m123810e(this.__typename, customerNotifications.__typename) && Intrinsics.m123810e(this.tripsCustomerNotificationQueryParameters, customerNotifications.tripsCustomerNotificationQueryParameters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsCustomerNotificationQueryParameters.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomerNotifications(__typename=" + this.__typename + ", tripsCustomerNotificationQueryParameters=" + this.tripsCustomerNotificationQueryParameters + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$c;", "", "", "__typename", "Ls30/i5;", "tripsComposableElementOrContainer", "<init>", "(Ljava/lang/String;Ls30/i5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/i5;", "()Ls30/i5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$c, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsComposableElementOrContainer tripsComposableElementOrContainer;

        public Element(@NotNull String __typename, @NotNull TripsComposableElementOrContainer tripsComposableElementOrContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsComposableElementOrContainer, "tripsComposableElementOrContainer");
            this.__typename = __typename;
            this.tripsComposableElementOrContainer = tripsComposableElementOrContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsComposableElementOrContainer getTripsComposableElementOrContainer() {
            return this.tripsComposableElementOrContainer;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.tripsComposableElementOrContainer, element.tripsComposableElementOrContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsComposableElementOrContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", tripsComposableElementOrContainer=" + this.tripsComposableElementOrContainer + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$d;", "", "", "__typename", "Ls30/ra;", "tripsFloatingActionButton", "<init>", "(Ljava/lang/String;Ls30/ra;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/ra;", "()Ls30/ra;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$d, reason: from toString */
    public static final /* data */ class FloatingActionButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsFloatingActionButton tripsFloatingActionButton;

        public FloatingActionButton(@NotNull String __typename, @NotNull TripsFloatingActionButton tripsFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsFloatingActionButton, "tripsFloatingActionButton");
            this.__typename = __typename;
            this.tripsFloatingActionButton = tripsFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsFloatingActionButton getTripsFloatingActionButton() {
            return this.tripsFloatingActionButton;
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
            if (!(other instanceof FloatingActionButton)) {
                return false;
            }
            FloatingActionButton floatingActionButton = (FloatingActionButton) other;
            return Intrinsics.m123810e(this.__typename, floatingActionButton.__typename) && Intrinsics.m123810e(this.tripsFloatingActionButton, floatingActionButton.tripsFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "FloatingActionButton(__typename=" + this.__typename + ", tripsFloatingActionButton=" + this.tripsFloatingActionButton + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$e;", "", "", "__typename", "Ls30/rp;", "tripsViewHeader", "<init>", "(Ljava/lang/String;Ls30/rp;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/rp;", "()Ls30/rp;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$e, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsViewHeader tripsViewHeader;

        public Header(@NotNull String __typename, @NotNull TripsViewHeader tripsViewHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsViewHeader, "tripsViewHeader");
            this.__typename = __typename;
            this.tripsViewHeader = tripsViewHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsViewHeader getTripsViewHeader() {
            return this.tripsViewHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.tripsViewHeader, header.tripsViewHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsViewHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", tripsViewHeader=" + this.tripsViewHeader + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$f;", "", "", "__typename", "Ls30/ki;", "tripsPrefetchOperation", "<init>", "(Ljava/lang/String;Ls30/ki;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/ki;", "()Ls30/ki;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$f, reason: from toString */
    public static final /* data */ class PrefetchOperation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPrefetchOperation tripsPrefetchOperation;

        public PrefetchOperation(@NotNull String __typename, @NotNull TripsPrefetchOperation tripsPrefetchOperation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsPrefetchOperation, "tripsPrefetchOperation");
            this.__typename = __typename;
            this.tripsPrefetchOperation = tripsPrefetchOperation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPrefetchOperation getTripsPrefetchOperation() {
            return this.tripsPrefetchOperation;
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
            if (!(other instanceof PrefetchOperation)) {
                return false;
            }
            PrefetchOperation prefetchOperation = (PrefetchOperation) other;
            return Intrinsics.m123810e(this.__typename, prefetchOperation.__typename) && Intrinsics.m123810e(this.tripsPrefetchOperation, prefetchOperation.tripsPrefetchOperation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsPrefetchOperation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrefetchOperation(__typename=" + this.__typename + ", tripsPrefetchOperation=" + this.tripsPrefetchOperation + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$g;", "", "", "__typename", "Ls30/zn;", "tripsToast", "<init>", "(Ljava/lang/String;Ls30/zn;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/zn;", "()Ls30/zn;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$g, reason: from toString */
    public static final /* data */ class Toast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsToast tripsToast;

        public Toast(@NotNull String __typename, @NotNull TripsToast tripsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsToast, "tripsToast");
            this.__typename = __typename;
            this.tripsToast = tripsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsToast getTripsToast() {
            return this.tripsToast;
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
            if (!(other instanceof Toast)) {
                return false;
            }
            Toast toast = (Toast) other;
            return Intrinsics.m123810e(this.__typename, toast.__typename) && Intrinsics.m123810e(this.tripsToast, toast.tripsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toast(__typename=" + this.__typename + ", tripsToast=" + this.tripsToast + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/ip$h;", "", "", "__typename", "Ls30/ra;", "tripsFloatingActionButton", "<init>", "(Ljava/lang/String;Ls30/ra;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/ra;", "()Ls30/ra;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$h, reason: from toString */
    public static final /* data */ class TripFloatingActionButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsFloatingActionButton tripsFloatingActionButton;

        public TripFloatingActionButton(@NotNull String __typename, @NotNull TripsFloatingActionButton tripsFloatingActionButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsFloatingActionButton, "tripsFloatingActionButton");
            this.__typename = __typename;
            this.tripsFloatingActionButton = tripsFloatingActionButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsFloatingActionButton getTripsFloatingActionButton() {
            return this.tripsFloatingActionButton;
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
            if (!(other instanceof TripFloatingActionButton)) {
                return false;
            }
            TripFloatingActionButton tripFloatingActionButton = (TripFloatingActionButton) other;
            return Intrinsics.m123810e(this.__typename, tripFloatingActionButton.__typename) && Intrinsics.m123810e(this.tripsFloatingActionButton, tripFloatingActionButton.tripsFloatingActionButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsFloatingActionButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripFloatingActionButton(__typename=" + this.__typename + ", tripsFloatingActionButton=" + this.tripsFloatingActionButton + ")";
        }
    }

    /* compiled from: TripsView.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Ls30/ip$i;", "", "", "__typename", "Ls30/dm;", "tripsSideEffectAction", "Ls30/o4;", "tripsChangeSaveItemState", "Ls30/fj;", "tripsSaveActionSheet", "<init>", "(Ljava/lang/String;Ls30/dm;Ls30/o4;Ls30/fj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ls30/dm;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/dm;", "Ls30/o4;", "()Ls30/o4;", "Ls30/fj;", "()Ls30/fj;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ip$i, reason: from toString */
    public static final /* data */ class TripsSideEffect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsSideEffectAction tripsSideEffectAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsChangeSaveItemState tripsChangeSaveItemState;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsSaveActionSheet tripsSaveActionSheet;

        public TripsSideEffect(@NotNull String __typename, TripsSideEffectAction c67279dm, TripsChangeSaveItemState tripsChangeSaveItemState, TripsSaveActionSheet c67331fj) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsSideEffectAction = c67279dm;
            this.tripsChangeSaveItemState = tripsChangeSaveItemState;
            this.tripsSaveActionSheet = c67331fj;
        }

        /* renamed from: a, reason: from getter */
        public final TripsChangeSaveItemState getTripsChangeSaveItemState() {
            return this.tripsChangeSaveItemState;
        }

        /* renamed from: b, reason: from getter */
        public final TripsSaveActionSheet getTripsSaveActionSheet() {
            return this.tripsSaveActionSheet;
        }

        /* renamed from: c, reason: from getter */
        public final TripsSideEffectAction getTripsSideEffectAction() {
            return this.tripsSideEffectAction;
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
            if (!(other instanceof TripsSideEffect)) {
                return false;
            }
            TripsSideEffect tripsSideEffect = (TripsSideEffect) other;
            return Intrinsics.m123810e(this.__typename, tripsSideEffect.__typename) && Intrinsics.m123810e(this.tripsSideEffectAction, tripsSideEffect.tripsSideEffectAction) && Intrinsics.m123810e(this.tripsChangeSaveItemState, tripsSideEffect.tripsChangeSaveItemState) && Intrinsics.m123810e(this.tripsSaveActionSheet, tripsSideEffect.tripsSaveActionSheet);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsSideEffectAction c67279dm = this.tripsSideEffectAction;
            int iHashCode2 = (iHashCode + (c67279dm == null ? 0 : c67279dm.hashCode())) * 31;
            TripsChangeSaveItemState tripsChangeSaveItemState = this.tripsChangeSaveItemState;
            int iHashCode3 = (iHashCode2 + (tripsChangeSaveItemState == null ? 0 : tripsChangeSaveItemState.hashCode())) * 31;
            TripsSaveActionSheet c67331fj = this.tripsSaveActionSheet;
            return iHashCode3 + (c67331fj != null ? c67331fj.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripsSideEffect(__typename=" + this.__typename + ", tripsSideEffectAction=" + this.tripsSideEffectAction + ", tripsChangeSaveItemState=" + this.tripsChangeSaveItemState + ", tripsSaveActionSheet=" + this.tripsSaveActionSheet + ")";
        }
    }

    public TripsView(Header header, @NotNull List<Element> elements, FloatingActionButton floatingActionButton, List<TripFloatingActionButton> list, CustomerNotifications customerNotifications, CustomerNotificationBanner customerNotificationBanner, Toast toast, xz3 xz3Var, List<PrefetchOperation> list2, List<TripsSideEffect> list3) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.header = header;
        this.elements = elements;
        this.floatingActionButton = floatingActionButton;
        this.tripFloatingActionButtons = list;
        this.customerNotifications = customerNotifications;
        this.customerNotificationBanner = customerNotificationBanner;
        this.toast = toast;
        this.status = xz3Var;
        this.prefetchOperations = list2;
        this.tripsSideEffects = list3;
    }

    /* renamed from: a, reason: from getter */
    public final CustomerNotificationBanner getCustomerNotificationBanner() {
        return this.customerNotificationBanner;
    }

    /* renamed from: b, reason: from getter */
    public final CustomerNotifications getCustomerNotifications() {
        return this.customerNotifications;
    }

    @NotNull
    /* renamed from: c */
    public final List<Element> m211534c() {
        return this.elements;
    }

    /* renamed from: d, reason: from getter */
    public final FloatingActionButton getFloatingActionButton() {
        return this.floatingActionButton;
    }

    /* renamed from: e, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsView)) {
            return false;
        }
        TripsView tripsView = (TripsView) other;
        return Intrinsics.m123810e(this.header, tripsView.header) && Intrinsics.m123810e(this.elements, tripsView.elements) && Intrinsics.m123810e(this.floatingActionButton, tripsView.floatingActionButton) && Intrinsics.m123810e(this.tripFloatingActionButtons, tripsView.tripFloatingActionButtons) && Intrinsics.m123810e(this.customerNotifications, tripsView.customerNotifications) && Intrinsics.m123810e(this.customerNotificationBanner, tripsView.customerNotificationBanner) && Intrinsics.m123810e(this.toast, tripsView.toast) && this.status == tripsView.status && Intrinsics.m123810e(this.prefetchOperations, tripsView.prefetchOperations) && Intrinsics.m123810e(this.tripsSideEffects, tripsView.tripsSideEffects);
    }

    /* renamed from: f */
    public final List<PrefetchOperation> m211537f() {
        return this.prefetchOperations;
    }

    /* renamed from: g, reason: from getter */
    public final xz3 getStatus() {
        return this.status;
    }

    /* renamed from: h, reason: from getter */
    public final Toast getToast() {
        return this.toast;
    }

    public int hashCode() {
        Header header = this.header;
        int iHashCode = (((header == null ? 0 : header.hashCode()) * 31) + this.elements.hashCode()) * 31;
        FloatingActionButton floatingActionButton = this.floatingActionButton;
        int iHashCode2 = (iHashCode + (floatingActionButton == null ? 0 : floatingActionButton.hashCode())) * 31;
        List<TripFloatingActionButton> list = this.tripFloatingActionButtons;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CustomerNotifications customerNotifications = this.customerNotifications;
        int iHashCode4 = (iHashCode3 + (customerNotifications == null ? 0 : customerNotifications.hashCode())) * 31;
        CustomerNotificationBanner customerNotificationBanner = this.customerNotificationBanner;
        int iHashCode5 = (iHashCode4 + (customerNotificationBanner == null ? 0 : customerNotificationBanner.hashCode())) * 31;
        Toast toast = this.toast;
        int iHashCode6 = (iHashCode5 + (toast == null ? 0 : toast.hashCode())) * 31;
        xz3 xz3Var = this.status;
        int iHashCode7 = (iHashCode6 + (xz3Var == null ? 0 : xz3Var.hashCode())) * 31;
        List<PrefetchOperation> list2 = this.prefetchOperations;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<TripsSideEffect> list3 = this.tripsSideEffects;
        return iHashCode8 + (list3 != null ? list3.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<TripFloatingActionButton> m211540i() {
        return this.tripFloatingActionButtons;
    }

    /* renamed from: j */
    public final List<TripsSideEffect> m211541j() {
        return this.tripsSideEffects;
    }

    @NotNull
    public String toString() {
        return "TripsView(header=" + this.header + ", elements=" + this.elements + ", floatingActionButton=" + this.floatingActionButton + ", tripFloatingActionButtons=" + this.tripFloatingActionButtons + ", customerNotifications=" + this.customerNotifications + ", customerNotificationBanner=" + this.customerNotificationBanner + ", toast=" + this.toast + ", status=" + this.status + ", prefetchOperations=" + this.prefetchOperations + ", tripsSideEffects=" + this.tripsSideEffects + ")";
    }
}
