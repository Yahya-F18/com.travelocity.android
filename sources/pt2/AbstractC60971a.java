package pt2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wt2.InterfaceC80868c;

/* compiled from: TripsInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lpt2/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lpt2/a$a;", "Lpt2/a$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt2.a */
/* loaded from: classes2.dex */
public abstract class AbstractC60971a {

    /* compiled from: TripsInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lpt2/a$a;", "Lpt2/a;", "Lke/l;", "analytics", "<init>", "(Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "()Lke/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt2.a$a, reason: from toString */
    public static final /* data */ class CreateNewTripAction extends AbstractC60971a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics analytics;

        /* JADX WARN: Multi-variable type inference failed */
        public CreateNewTripAction() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateNewTripAction) && Intrinsics.m123810e(this.analytics, ((CreateNewTripAction) other).analytics);
        }

        public int hashCode() {
            ClientSideAnalytics clientSideAnalytics = this.analytics;
            if (clientSideAnalytics == null) {
                return 0;
            }
            return clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateNewTripAction(analytics=" + this.analytics + ")";
        }

        public /* synthetic */ CreateNewTripAction(ClientSideAnalytics clientSideAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : clientSideAnalytics);
        }

        public CreateNewTripAction(ClientSideAnalytics clientSideAnalytics) {
            super(null);
            this.analytics = clientSideAnalytics;
        }
    }

    /* compiled from: TripsInteraction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lpt2/a$b;", "Lpt2/a;", "Lke/l;", "analytics", "Lwt2/c;", "navigationAction", "<init>", "(Lke/l;Lwt2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "getAnalytics", "()Lke/l;", "b", "Lwt2/c;", "()Lwt2/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt2.a$b, reason: from toString */
    public static final /* data */ class UILinkNavigationAction extends AbstractC60971a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics analytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC80868c navigationAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UILinkNavigationAction(ClientSideAnalytics clientSideAnalytics, @NotNull InterfaceC80868c navigationAction) {
            super(null);
            Intrinsics.checkNotNullParameter(navigationAction, "navigationAction");
            this.analytics = clientSideAnalytics;
            this.navigationAction = navigationAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC80868c getNavigationAction() {
            return this.navigationAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UILinkNavigationAction)) {
                return false;
            }
            UILinkNavigationAction uILinkNavigationAction = (UILinkNavigationAction) other;
            return Intrinsics.m123810e(this.analytics, uILinkNavigationAction.analytics) && Intrinsics.m123810e(this.navigationAction, uILinkNavigationAction.navigationAction);
        }

        public int hashCode() {
            ClientSideAnalytics clientSideAnalytics = this.analytics;
            return ((clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31) + this.navigationAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "UILinkNavigationAction(analytics=" + this.analytics + ", navigationAction=" + this.navigationAction + ")";
        }
    }

    public /* synthetic */ AbstractC60971a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC60971a() {
    }
}
