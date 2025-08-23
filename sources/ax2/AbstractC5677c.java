package ax2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIPageHeaderView.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0006\tB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lax2/c;", "", "Lke/m4;", "analytics", "<init>", "(Lke/m4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/m4;", "()Lke/m4;", "b", "Lax2/c$a;", "Lax2/c$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax2.c */
/* loaded from: classes2.dex */
public abstract class AbstractC5677c {

    /* renamed from: a, reason: from kotlin metadata */
    public final UisPrimeClientSideAnalytics analytics;

    /* compiled from: TripsUIPageHeaderView.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lax2/c$a;", "Lax2/c;", "Lke/m4;", "analytics", "<init>", "(Lke/m4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lke/m4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/m4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ax2.c$a, reason: from toString */
    public static final /* data */ class Dismiss extends AbstractC5677c {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UisPrimeClientSideAnalytics analytics;

        public Dismiss(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            super(uisPrimeClientSideAnalytics, null);
            this.analytics = uisPrimeClientSideAnalytics;
        }

        @Override // ax2.AbstractC5677c
        /* renamed from: a, reason: from getter */
        public UisPrimeClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dismiss) && Intrinsics.m123810e(this.analytics, ((Dismiss) other).analytics);
        }

        public int hashCode() {
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.analytics;
            if (uisPrimeClientSideAnalytics == null) {
                return 0;
            }
            return uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dismiss(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: TripsUIPageHeaderView.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lax2/c$b;", "Lax2/c;", "Lke/s3;", "uiLinkAction", "Lke/m4;", "analytics", "<init>", "(Lke/s3;Lke/m4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lke/s3;", "()Lke/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/m4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/m4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ax2.c$b, reason: from toString */
    public static final /* data */ class ViewRewards extends AbstractC5677c {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiLinkAction uiLinkAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UisPrimeClientSideAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewRewards(@NotNull UiLinkAction uiLinkAction, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            super(uisPrimeClientSideAnalytics, null);
            Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
            this.uiLinkAction = uiLinkAction;
            this.analytics = uisPrimeClientSideAnalytics;
        }

        @Override // ax2.AbstractC5677c
        /* renamed from: a, reason: from getter */
        public UisPrimeClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewRewards)) {
                return false;
            }
            ViewRewards viewRewards = (ViewRewards) other;
            return Intrinsics.m123810e(this.uiLinkAction, viewRewards.uiLinkAction) && Intrinsics.m123810e(this.analytics, viewRewards.analytics);
        }

        public int hashCode() {
            int iHashCode = this.uiLinkAction.hashCode() * 31;
            UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.analytics;
            return iHashCode + (uisPrimeClientSideAnalytics == null ? 0 : uisPrimeClientSideAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "ViewRewards(uiLinkAction=" + this.uiLinkAction + ", analytics=" + this.analytics + ")";
        }
    }

    public /* synthetic */ AbstractC5677c(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, DefaultConstructorMarker defaultConstructorMarker) {
        this(uisPrimeClientSideAnalytics);
    }

    /* renamed from: a, reason: from getter */
    public UisPrimeClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    public AbstractC5677c(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        this.analytics = uisPrimeClientSideAnalytics;
    }
}
