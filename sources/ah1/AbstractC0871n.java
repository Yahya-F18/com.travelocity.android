package ah1;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentAnimation.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:\u0003\u0005\u0004\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m122960d2 = {"Lah1/n;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lah1/n$a;", "Lah1/n$c;", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.n */
/* loaded from: classes14.dex */
public abstract class AbstractC0871n {

    /* compiled from: ContentAnimation.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lah1/n$a;", "Lah1/n;", "Landroidx/compose/animation/u;", "enterTransition", "Landroidx/compose/animation/w;", "exitTransition", "<init>", "(Landroidx/compose/animation/u;Landroidx/compose/animation/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Landroidx/compose/animation/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/animation/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/animation/w;", "()Landroidx/compose/animation/w;", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.n$a, reason: from toString */
    public static final /* data */ class Animate extends AbstractC0871n {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC1840u enterTransition;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC1844w exitTransition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Animate(@NotNull AbstractC1840u enterTransition, @NotNull AbstractC1844w exitTransition) {
            super(null);
            Intrinsics.checkNotNullParameter(enterTransition, "enterTransition");
            Intrinsics.checkNotNullParameter(exitTransition, "exitTransition");
            this.enterTransition = enterTransition;
            this.exitTransition = exitTransition;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC1840u getEnterTransition() {
            return this.enterTransition;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AbstractC1844w getExitTransition() {
            return this.exitTransition;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Animate)) {
                return false;
            }
            Animate animate = (Animate) other;
            return Intrinsics.m123810e(this.enterTransition, animate.enterTransition) && Intrinsics.m123810e(this.exitTransition, animate.exitTransition);
        }

        public int hashCode() {
            return (this.enterTransition.hashCode() * 31) + this.exitTransition.hashCode();
        }

        @NotNull
        public String toString() {
            return "Animate(enterTransition=" + this.enterTransition + ", exitTransition=" + this.exitTransition + ")";
        }
    }

    /* compiled from: ContentAnimation.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lah1/n$c;", "Lah1/n;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.n$c */
    public static final /* data */ class c extends AbstractC0871n {

        /* renamed from: b */
        @NotNull
        public static final c f4267b = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return -695722720;
        }

        @NotNull
        public String toString() {
            return ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
        }
    }

    public /* synthetic */ AbstractC0871n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC0871n() {
    }
}
