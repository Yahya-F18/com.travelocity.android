package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.wf1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveItemViewData.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lkb2/z1;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lkb2/z1$a;", "Lkb2/z1$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.z1 */
/* loaded from: classes19.dex */
public abstract class AbstractC39132z1 {

    /* compiled from: TripsSaveItemViewData.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lkb2/z1$a;", "Lkb2/z1;", "Lkb2/q1;", "button", "<init>", "(Lkb2/q1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/q1;", "()Lkb2/q1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.z1$a, reason: from toString */
    public static final /* data */ class TripsSaveItemButtonView extends AbstractC39132z1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC39105q1 button;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsSaveItemButtonView(@NotNull AbstractC39105q1 button) {
            super(null);
            Intrinsics.checkNotNullParameter(button, "button");
            this.button = button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC39105q1 getButton() {
            return this.button;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsSaveItemButtonView) && Intrinsics.m123810e(this.button, ((TripsSaveItemButtonView) other).button);
        }

        public int hashCode() {
            return this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsSaveItemButtonView(button=" + this.button + ")";
        }
    }

    /* compiled from: TripsSaveItemViewData.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lkb2/z1$b;", "Lkb2/z1;", "Lmd0/wf1;", "heartView", "<init>", "(Lmd0/wf1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/wf1;", "getHeartView", "()Lmd0/wf1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.z1$b, reason: from toString */
    public static final /* data */ class TripsSaveItemHeartView extends AbstractC39132z1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final wf1 heartView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TripsSaveItemHeartView(@NotNull wf1 heartView) {
            super(null);
            Intrinsics.checkNotNullParameter(heartView, "heartView");
            this.heartView = heartView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsSaveItemHeartView) && this.heartView == ((TripsSaveItemHeartView) other).heartView;
        }

        public int hashCode() {
            return this.heartView.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsSaveItemHeartView(heartView=" + this.heartView + ")";
        }
    }

    public /* synthetic */ AbstractC39132z1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC39132z1() {
    }
}
