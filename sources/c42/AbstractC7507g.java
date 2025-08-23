package c42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsToast;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p516pp.SeatDetailsUpdateMutation;

/* compiled from: SeatDetailsUpdateResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lc42/g;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lc42/g$a;", "Lc42/g$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c42.g */
/* loaded from: classes19.dex */
public abstract class AbstractC7507g {

    /* compiled from: SeatDetailsUpdateResult.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lc42/g$a;", "Lc42/g;", "Lge/ua;", "toast", "", "Lpp/c$c;", "analytics", "<init>", "(Lge/ua;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/ua;", "b", "()Lge/ua;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.g$a, reason: from toString */
    public static final /* data */ class Error extends AbstractC7507g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EgdsToast toast;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SeatDetailsUpdateMutation.EgcsDisplayAnalytic> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(EgdsToast egdsToast, @NotNull List<SeatDetailsUpdateMutation.EgcsDisplayAnalytic> analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.toast = egdsToast;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<SeatDetailsUpdateMutation.EgcsDisplayAnalytic> m31439a() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsToast getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.toast, error.toast) && Intrinsics.m123810e(this.analytics, error.analytics);
        }

        public int hashCode() {
            EgdsToast egdsToast = this.toast;
            return ((egdsToast == null ? 0 : egdsToast.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(toast=" + this.toast + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: SeatDetailsUpdateResult.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lc42/g$b;", "Lc42/g;", "", "ancillaryId", "Lge/ua;", "toast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.g$b, reason: from toString */
    public static final /* data */ class Success extends AbstractC7507g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String ancillaryId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsToast toast;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String ancillaryId, EgdsToast egdsToast) {
            super(null);
            Intrinsics.checkNotNullParameter(ancillaryId, "ancillaryId");
            this.ancillaryId = ancillaryId;
            this.toast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAncillaryId() {
            return this.ancillaryId;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsToast getToast() {
            return this.toast;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.ancillaryId, success.ancillaryId) && Intrinsics.m123810e(this.toast, success.toast);
        }

        public int hashCode() {
            int iHashCode = this.ancillaryId.hashCode() * 31;
            EgdsToast egdsToast = this.toast;
            return iHashCode + (egdsToast == null ? 0 : egdsToast.hashCode());
        }

        @NotNull
        public String toString() {
            return "Success(ancillaryId=" + this.ancillaryId + ", toast=" + this.toast + ")";
        }
    }

    public /* synthetic */ AbstractC7507g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC7507g() {
    }
}
