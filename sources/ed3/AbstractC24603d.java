package ed3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSliderType.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Led3/d;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Led3/d$a;", "Led3/d$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ed3.d */
/* loaded from: classes7.dex */
public abstract class AbstractC24603d {

    /* compiled from: EGDSSliderType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Led3/d$a;", "Led3/d;", "", "steps", "", "visibleTicks", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ed3.d$a, reason: from toString */
    public static final /* data */ class DualTicked extends AbstractC24603d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int steps;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean visibleTicks;

        public DualTicked(int i14, boolean z14) {
            super(null);
            this.steps = i14;
            this.visibleTicks = z14;
        }

        /* renamed from: a, reason: from getter */
        public final int getSteps() {
            return this.steps;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getVisibleTicks() {
            return this.visibleTicks;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DualTicked)) {
                return false;
            }
            DualTicked dualTicked = (DualTicked) other;
            return this.steps == dualTicked.steps && this.visibleTicks == dualTicked.visibleTicks;
        }

        public int hashCode() {
            return (Integer.hashCode(this.steps) * 31) + Boolean.hashCode(this.visibleTicks);
        }

        @NotNull
        public String toString() {
            return "DualTicked(steps=" + this.steps + ", visibleTicks=" + this.visibleTicks + ")";
        }
    }

    /* compiled from: EGDSSliderType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Led3/d$b;", "Led3/d;", "", "steps", "", "visibleTicks", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ed3.d$b, reason: from toString */
    public static final /* data */ class SingleTicked extends AbstractC24603d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int steps;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean visibleTicks;

        public SingleTicked(int i14, boolean z14) {
            super(null);
            this.steps = i14;
            this.visibleTicks = z14;
        }

        /* renamed from: a, reason: from getter */
        public final int getSteps() {
            return this.steps;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getVisibleTicks() {
            return this.visibleTicks;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleTicked)) {
                return false;
            }
            SingleTicked singleTicked = (SingleTicked) other;
            return this.steps == singleTicked.steps && this.visibleTicks == singleTicked.visibleTicks;
        }

        public int hashCode() {
            return (Integer.hashCode(this.steps) * 31) + Boolean.hashCode(this.visibleTicks);
        }

        @NotNull
        public String toString() {
            return "SingleTicked(steps=" + this.steps + ", visibleTicks=" + this.visibleTicks + ")";
        }
    }

    public /* synthetic */ AbstractC24603d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC24603d() {
    }
}
