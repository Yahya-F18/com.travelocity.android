package w22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lw22/j1;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw22/j1$a;", "Lw22/j1$b;", "Lw22/j1$c;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.j1 */
/* loaded from: classes19.dex */
public abstract class AbstractC78741j1 {

    /* compiled from: SeatSelectionHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lw22/j1$a;", "Lw22/j1;", "<init>", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.j1$a */
    public static final class a extends AbstractC78741j1 {

        /* renamed from: a */
        @NotNull
        public static final a f323155a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: SeatSelectionHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lw22/j1$b;", "Lw22/j1;", "<init>", "()V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.j1$b */
    public static final class b extends AbstractC78741j1 {

        /* renamed from: a */
        @NotNull
        public static final b f323156a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: SeatSelectionHelper.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lw22/j1$c;", "Lw22/j1;", "action", "<init>", "(Lw22/j1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lw22/j1;", "()Lw22/j1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w22.j1$c, reason: from toString */
    public static final /* data */ class ShowDialog extends AbstractC78741j1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AbstractC78741j1 action;

        public ShowDialog(AbstractC78741j1 abstractC78741j1) {
            super(null);
            this.action = abstractC78741j1;
        }

        /* renamed from: a, reason: from getter */
        public final AbstractC78741j1 getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowDialog) && Intrinsics.m123810e(this.action, ((ShowDialog) other).action);
        }

        public int hashCode() {
            AbstractC78741j1 abstractC78741j1 = this.action;
            if (abstractC78741j1 == null) {
                return 0;
            }
            return abstractC78741j1.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowDialog(action=" + this.action + ")";
        }
    }

    public /* synthetic */ AbstractC78741j1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC78741j1() {
    }
}
