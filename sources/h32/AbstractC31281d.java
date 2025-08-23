package h32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q30.UILinkActionFragment;

/* compiled from: PackageStaticCrossSellCardInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lh32/d;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lh32/d$a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h32.d */
/* loaded from: classes19.dex */
public abstract class AbstractC31281d {

    /* compiled from: PackageStaticCrossSellCardInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lh32/d$a;", "Lh32/d;", "Lq30/p;", "action", "<init>", "(Lq30/p;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq30/p;", "()Lq30/p;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h32.d$a */
    public static final class a extends AbstractC31281d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final UILinkActionFragment action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull UILinkActionFragment action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UILinkActionFragment getAction() {
            return this.action;
        }
    }

    public /* synthetic */ AbstractC31281d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC31281d() {
    }
}
