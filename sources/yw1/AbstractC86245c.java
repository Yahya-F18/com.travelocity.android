package yw1;

import ax1.DealsListingData;
import bx1.NoDealsFoundData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealDiscoveryListingResult.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lyw1/c;", "", "<init>", "()V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyw1/c$a;", "Lyw1/c$b;", "Lyw1/c$c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw1.c */
/* loaded from: classes18.dex */
public abstract class AbstractC86245c {

    /* compiled from: DealDiscoveryListingResult.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lyw1/c$a;", "Lyw1/c;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw1.c$a, reason: from toString */
    public static final /* data */ class DataFailure extends AbstractC86245c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataFailure(@NotNull Throwable throwable) {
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
            return (other instanceof DataFailure) && Intrinsics.m123810e(this.throwable, ((DataFailure) other).throwable);
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        @NotNull
        public String toString() {
            return "DataFailure(throwable=" + this.throwable + ")";
        }
    }

    /* compiled from: DealDiscoveryListingResult.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lyw1/c$b;", "Lyw1/c;", "Lax1/r;", "dealsListingData", "<init>", "(Lax1/r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lax1/r;", "()Lax1/r;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw1.c$b, reason: from toString */
    public static final /* data */ class DealPresent extends AbstractC86245c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DealsListingData dealsListingData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DealPresent(@NotNull DealsListingData dealsListingData) {
            super(null);
            Intrinsics.checkNotNullParameter(dealsListingData, "dealsListingData");
            this.dealsListingData = dealsListingData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DealsListingData getDealsListingData() {
            return this.dealsListingData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DealPresent) && Intrinsics.m123810e(this.dealsListingData, ((DealPresent) other).dealsListingData);
        }

        public int hashCode() {
            return this.dealsListingData.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealPresent(dealsListingData=" + this.dealsListingData + ")";
        }
    }

    /* compiled from: DealDiscoveryListingResult.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lyw1/c$c;", "Lyw1/c;", "Lbx1/d;", "noDealResultData", "<init>", "(Lbx1/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbx1/d;", "()Lbx1/d;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw1.c$c, reason: from toString */
    public static final /* data */ class NoDealResult extends AbstractC86245c {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final NoDealsFoundData noDealResultData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoDealResult(@NotNull NoDealsFoundData noDealResultData) {
            super(null);
            Intrinsics.checkNotNullParameter(noDealResultData, "noDealResultData");
            this.noDealResultData = noDealResultData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NoDealsFoundData getNoDealResultData() {
            return this.noDealResultData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoDealResult) && Intrinsics.m123810e(this.noDealResultData, ((NoDealResult) other).noDealResultData);
        }

        public int hashCode() {
            return this.noDealResultData.hashCode();
        }

        @NotNull
        public String toString() {
            return "NoDealResult(noDealResultData=" + this.noDealResultData + ")";
        }
    }

    public /* synthetic */ AbstractC86245c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC86245c() {
    }
}
