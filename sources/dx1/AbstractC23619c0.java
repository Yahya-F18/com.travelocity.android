package dx1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ex1.NoDealContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealDiscoveryListingUiModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Ldx1/c0;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldx1/c0$a;", "Ldx1/c0$b;", "Ldx1/c0$c;", "Ldx1/c0$d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dx1.c0 */
/* loaded from: classes18.dex */
public abstract class AbstractC23619c0 {

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ldx1/c0$a;", "Ldx1/c0;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.c0$a, reason: from toString */
    public static final /* data */ class Error extends AbstractC23619c0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.throwable, ((Error) other).throwable);
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(throwable=" + this.throwable + ")";
        }
    }

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ldx1/c0$b;", "Ldx1/c0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.c0$b */
    public static final /* data */ class b extends AbstractC23619c0 {

        /* renamed from: a */
        @NotNull
        public static final b f82723a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return 1432496777;
        }

        @NotNull
        public String toString() {
            return "Loading";
        }
    }

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ldx1/c0$c;", "Ldx1/c0;", "Lex1/m1;", "noDealContent", "Ldx1/a0;", "listingResult", "Lyw1/d;", "resultInput", "<init>", "(Lex1/m1;Ldx1/a0;Lyw1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lex1/m1;", "b", "()Lex1/m1;", "Ldx1/a0;", "()Ldx1/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyw1/d;", "()Lyw1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.c0$c, reason: from toString */
    public static final /* data */ class NoDealResult extends AbstractC23619c0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final NoDealContent noDealContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealDiscoveryResult listingResult;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DealDiscoveryResultInput resultInput;

        public /* synthetic */ NoDealResult(NoDealContent noDealContent, DealDiscoveryResult dealDiscoveryResult, DealDiscoveryResultInput dealDiscoveryResultInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(noDealContent, dealDiscoveryResult, (i14 & 4) != 0 ? null : dealDiscoveryResultInput);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealDiscoveryResult getListingResult() {
            return this.listingResult;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final NoDealContent getNoDealContent() {
            return this.noDealContent;
        }

        /* renamed from: c, reason: from getter */
        public final DealDiscoveryResultInput getResultInput() {
            return this.resultInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoDealResult)) {
                return false;
            }
            NoDealResult noDealResult = (NoDealResult) other;
            return Intrinsics.m123810e(this.noDealContent, noDealResult.noDealContent) && Intrinsics.m123810e(this.listingResult, noDealResult.listingResult) && Intrinsics.m123810e(this.resultInput, noDealResult.resultInput);
        }

        public int hashCode() {
            int iHashCode = ((this.noDealContent.hashCode() * 31) + this.listingResult.hashCode()) * 31;
            DealDiscoveryResultInput dealDiscoveryResultInput = this.resultInput;
            return iHashCode + (dealDiscoveryResultInput == null ? 0 : dealDiscoveryResultInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "NoDealResult(noDealContent=" + this.noDealContent + ", listingResult=" + this.listingResult + ", resultInput=" + this.resultInput + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoDealResult(@NotNull NoDealContent noDealContent, @NotNull DealDiscoveryResult listingResult, DealDiscoveryResultInput dealDiscoveryResultInput) {
            super(null);
            Intrinsics.checkNotNullParameter(noDealContent, "noDealContent");
            Intrinsics.checkNotNullParameter(listingResult, "listingResult");
            this.noDealContent = noDealContent;
            this.listingResult = listingResult;
            this.resultInput = dealDiscoveryResultInput;
        }
    }

    /* compiled from: DealDiscoveryListingUiModel.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ldx1/c0$d;", "Ldx1/c0;", "Ldx1/a0;", "listingResult", "Lyw1/d;", "resultInput", "<init>", "(Ldx1/a0;Lyw1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldx1/a0;", "()Ldx1/a0;", "b", "Lyw1/d;", "()Lyw1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dx1.c0$d, reason: from toString */
    public static final /* data */ class Success extends AbstractC23619c0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealDiscoveryResult listingResult;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DealDiscoveryResultInput resultInput;

        public /* synthetic */ Success(DealDiscoveryResult dealDiscoveryResult, DealDiscoveryResultInput dealDiscoveryResultInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(dealDiscoveryResult, (i14 & 2) != 0 ? null : dealDiscoveryResultInput);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealDiscoveryResult getListingResult() {
            return this.listingResult;
        }

        /* renamed from: b, reason: from getter */
        public final DealDiscoveryResultInput getResultInput() {
            return this.resultInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.listingResult, success.listingResult) && Intrinsics.m123810e(this.resultInput, success.resultInput);
        }

        public int hashCode() {
            int iHashCode = this.listingResult.hashCode() * 31;
            DealDiscoveryResultInput dealDiscoveryResultInput = this.resultInput;
            return iHashCode + (dealDiscoveryResultInput == null ? 0 : dealDiscoveryResultInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "Success(listingResult=" + this.listingResult + ", resultInput=" + this.resultInput + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull DealDiscoveryResult listingResult, DealDiscoveryResultInput dealDiscoveryResultInput) {
            super(null);
            Intrinsics.checkNotNullParameter(listingResult, "listingResult");
            this.listingResult = listingResult;
            this.resultInput = dealDiscoveryResultInput;
        }
    }

    public /* synthetic */ AbstractC23619c0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC23619c0() {
    }
}
