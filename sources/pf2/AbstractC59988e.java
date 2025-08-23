package pf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheaperDatesInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lpf2/e;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpf2/e$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pf2.e */
/* loaded from: classes19.dex */
public abstract class AbstractC59988e {

    /* compiled from: CheaperDatesInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lpf2/e$a;", "Lpf2/e;", "Lmd0/lc0;", "dateRange", "", "toastMessage", "<init>", "(Lmd0/lc0;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lc0;", "()Lmd0/lc0;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pf2.e$a */
    public static final class a extends AbstractC59988e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final DateRangeInput dateRange;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String toastMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull DateRangeInput dateRange, @NotNull String toastMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(dateRange, "dateRange");
            Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
            this.dateRange = dateRange;
            this.toastMessage = toastMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DateRangeInput getDateRange() {
            return this.dateRange;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToastMessage() {
            return this.toastMessage;
        }
    }

    public /* synthetic */ AbstractC59988e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC59988e() {
    }
}
