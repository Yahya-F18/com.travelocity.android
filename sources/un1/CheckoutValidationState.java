package un1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientSideValidationBannerHandling.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lun1/a;", "", "", "totalErrorCount", "", "Lun1/d;", "moduleErrors", "<init>", "(ILjava/util/List;)V", "b", "(ILjava/util/List;)Lun1/a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: un1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CheckoutValidationState {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final CheckoutValidationState f308497d = new CheckoutValidationState(0, C41063f.m123527n());

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int totalErrorCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ModuleValidationState> moduleErrors;

    /* compiled from: ClientSideValidationBannerHandling.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lun1/a$a;", "", "<init>", "()V", "Lun1/a;", "initialState", "Lun1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lun1/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: un1.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CheckoutValidationState m238217a() {
            return CheckoutValidationState.f308497d;
        }

        public Companion() {
        }
    }

    public CheckoutValidationState(int i14, @NotNull List<ModuleValidationState> moduleErrors) {
        Intrinsics.checkNotNullParameter(moduleErrors, "moduleErrors");
        this.totalErrorCount = i14;
        this.moduleErrors = moduleErrors;
    }

    @NotNull
    /* renamed from: b */
    public final CheckoutValidationState m238214b(int totalErrorCount, @NotNull List<ModuleValidationState> moduleErrors) {
        Intrinsics.checkNotNullParameter(moduleErrors, "moduleErrors");
        return new CheckoutValidationState(totalErrorCount, moduleErrors);
    }

    @NotNull
    /* renamed from: c */
    public final List<ModuleValidationState> m238215c() {
        return this.moduleErrors;
    }

    /* renamed from: d, reason: from getter */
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
        return this.totalErrorCount == checkoutValidationState.totalErrorCount && Intrinsics.m123810e(this.moduleErrors, checkoutValidationState.moduleErrors);
    }

    public int hashCode() {
        return (Integer.hashCode(this.totalErrorCount) * 31) + this.moduleErrors.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutValidationState(totalErrorCount=" + this.totalErrorCount + ", moduleErrors=" + this.moduleErrors + ")";
    }
}
