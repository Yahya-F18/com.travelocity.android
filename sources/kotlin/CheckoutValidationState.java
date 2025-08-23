package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideValidationBannerHandling.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0081\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0015B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lsk0/y0;", "", "", "totalErrorCount", "", "Lsk0/a1;", "moduleErrors", "", "withScroll", "<init>", "(ILjava/util/List;Z)V", "b", "(ILjava/util/List;Z)Lsk0/y0;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "e", "Ljava/util/List;", "d", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk0.y0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CheckoutValidationState {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    @NotNull
    public static final CheckoutValidationState f276811e = new CheckoutValidationState(0, C41063f.m123527n(), false, 4, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int totalErrorCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ModuleValidationState> moduleErrors;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean withScroll;

    /* compiled from: ClientSideValidationBannerHandling.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsk0/y0$a;", "", "<init>", "()V", "Lsk0/y0;", "initialState", "Lsk0/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsk0/y0;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sk0.y0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CheckoutValidationState m215881a() {
            return CheckoutValidationState.f276811e;
        }

        public Companion() {
        }
    }

    public CheckoutValidationState(int i14, @NotNull List<ModuleValidationState> moduleErrors, boolean z14) {
        Intrinsics.checkNotNullParameter(moduleErrors, "moduleErrors");
        this.totalErrorCount = i14;
        this.moduleErrors = moduleErrors;
        this.withScroll = z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ CheckoutValidationState m215876c(CheckoutValidationState checkoutValidationState, int i14, List list, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = checkoutValidationState.totalErrorCount;
        }
        if ((i15 & 2) != 0) {
            list = checkoutValidationState.moduleErrors;
        }
        if ((i15 & 4) != 0) {
            z14 = checkoutValidationState.withScroll;
        }
        return checkoutValidationState.m215877b(i14, list, z14);
    }

    @NotNull
    /* renamed from: b */
    public final CheckoutValidationState m215877b(int totalErrorCount, @NotNull List<ModuleValidationState> moduleErrors, boolean withScroll) {
        Intrinsics.checkNotNullParameter(moduleErrors, "moduleErrors");
        return new CheckoutValidationState(totalErrorCount, moduleErrors, withScroll);
    }

    @NotNull
    /* renamed from: d */
    public final List<ModuleValidationState> m215878d() {
        return this.moduleErrors;
    }

    /* renamed from: e, reason: from getter */
    public final int getTotalErrorCount() {
        return this.totalErrorCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutValidationState)) {
            return false;
        }
        CheckoutValidationState checkoutValidationState = (CheckoutValidationState) other;
        return this.totalErrorCount == checkoutValidationState.totalErrorCount && Intrinsics.m123810e(this.moduleErrors, checkoutValidationState.moduleErrors) && this.withScroll == checkoutValidationState.withScroll;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getWithScroll() {
        return this.withScroll;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.totalErrorCount) * 31) + this.moduleErrors.hashCode()) * 31) + Boolean.hashCode(this.withScroll);
    }

    @NotNull
    public String toString() {
        return "CheckoutValidationState(totalErrorCount=" + this.totalErrorCount + ", moduleErrors=" + this.moduleErrors + ", withScroll=" + this.withScroll + ")";
    }

    public /* synthetic */ CheckoutValidationState(int i14, List list, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, list, (i15 & 4) != 0 ? true : z14);
    }
}
