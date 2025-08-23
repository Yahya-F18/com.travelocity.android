package jx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsDiscoverySearchFormAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Ljx1/a;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljx1/a$a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jx1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC38409a {

    /* compiled from: DealsDiscoverySearchFormAction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljx1/a$a;", "Ljx1/a;", "Lyw1/d;", "resultInput", "<init>", "(Lyw1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyw1/d;", "()Lyw1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jx1.a$a, reason: from toString */
    public static final /* data */ class OnSearchButtonClicked extends AbstractC38409a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealDiscoveryResultInput resultInput;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnSearchButtonClicked(@NotNull DealDiscoveryResultInput resultInput) {
            super(null);
            Intrinsics.checkNotNullParameter(resultInput, "resultInput");
            this.resultInput = resultInput;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealDiscoveryResultInput getResultInput() {
            return this.resultInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnSearchButtonClicked) && Intrinsics.m123810e(this.resultInput, ((OnSearchButtonClicked) other).resultInput);
        }

        public int hashCode() {
            return this.resultInput.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSearchButtonClicked(resultInput=" + this.resultInput + ")";
        }
    }

    public /* synthetic */ AbstractC38409a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC38409a() {
    }
}
