package pt2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import y40.TripsSelectPackagePrimer;

/* compiled from: TripsUICardAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lpt2/b;", "Lpt2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lpt2/b$a;", "Lpt2/b$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt2.b */
/* loaded from: classes2.dex */
public interface InterfaceC60972b extends InterfaceC60973c {

    /* compiled from: TripsUICardAction.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"¨\u0006#"}, m122960d2 = {"Lpt2/b$a;", "Lpt2/b;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "Lke/s3$b;", "resource", "Lmd0/uq4;", "target", "<init>", "(Ljava/lang/String;Lke/l;Lke/s3$b;Lmd0/uq4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Lke/l;", "getAnalytics", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/s3$b;", "()Lke/s3$b;", "d", "Lmd0/uq4;", "()Lmd0/uq4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt2.b$a, reason: from toString */
    public static final /* data */ class Link implements InterfaceC60972b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction.Resource resource;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final uq4 target;

        public Link(String str, @NotNull ClientSideAnalytics analytics, @NotNull UiLinkAction.Resource resource, @NotNull uq4 target) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            this.accessibility = str;
            this.analytics = analytics;
            this.resource = resource;
            this.target = target;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiLinkAction.Resource getResource() {
            return this.resource;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final uq4 getTarget() {
            return this.target;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.m123810e(this.accessibility, link.accessibility) && Intrinsics.m123810e(this.analytics, link.analytics) && Intrinsics.m123810e(this.resource, link.resource) && this.target == link.target;
        }

        @Override // pt2.InterfaceC60973c
        public String getAccessibility() {
            return this.accessibility;
        }

        @Override // pt2.InterfaceC60973c
        @NotNull
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode();
        }

        @NotNull
        public String toString() {
            return "Link(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", resource=" + this.resource + ", target=" + this.target + ")";
        }
    }

    /* compiled from: TripsUICardAction.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lpt2/b$b;", "Lpt2/b;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "Ly40/k;", "primer", "<init>", "(Ljava/lang/String;Lke/l;Ly40/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "Lke/l;", "getAnalytics", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly40/k;", "()Ly40/k;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt2.b$b, reason: from toString */
    public static final /* data */ class TripsViewPackage implements InterfaceC60972b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsSelectPackagePrimer primer;

        public TripsViewPackage(String str, @NotNull ClientSideAnalytics analytics, @NotNull TripsSelectPackagePrimer primer) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(primer, "primer");
            this.accessibility = str;
            this.analytics = analytics;
            this.primer = primer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsSelectPackagePrimer getPrimer() {
            return this.primer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripsViewPackage)) {
                return false;
            }
            TripsViewPackage tripsViewPackage = (TripsViewPackage) other;
            return Intrinsics.m123810e(this.accessibility, tripsViewPackage.accessibility) && Intrinsics.m123810e(this.analytics, tripsViewPackage.analytics) && Intrinsics.m123810e(this.primer, tripsViewPackage.primer);
        }

        @Override // pt2.InterfaceC60973c
        public String getAccessibility() {
            return this.accessibility;
        }

        @Override // pt2.InterfaceC60973c
        @NotNull
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.primer.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsViewPackage(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", primer=" + this.primer + ")";
        }
    }
}
