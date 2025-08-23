package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Refresh.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0003\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lzv1/m0;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "timeStamp", "", "b", "()Z", "shouldShowLoading", "Lzv1/m0$a;", "Lzv1/m0$b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv1.m0 */
/* loaded from: classes18.dex */
public interface InterfaceC88677m0 {

    /* compiled from: Refresh.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzv1/m0$a;", "Lzv1/m0;", "", "timeStamp", "", "shouldShowLoading", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "Z", "()Z", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv1.m0$a, reason: from toString */
    public static final /* data */ class Forced implements InterfaceC88677m0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timeStamp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean shouldShowLoading;

        public Forced(long j14, boolean z14) {
            this.timeStamp = j14;
            this.shouldShowLoading = z14;
        }

        @Override // kotlin.InterfaceC88677m0
        /* renamed from: a, reason: from getter */
        public long getTimeStamp() {
            return this.timeStamp;
        }

        @Override // kotlin.InterfaceC88677m0
        /* renamed from: b, reason: from getter */
        public boolean getShouldShowLoading() {
            return this.shouldShowLoading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Forced)) {
                return false;
            }
            Forced forced = (Forced) other;
            return this.timeStamp == forced.timeStamp && this.shouldShowLoading == forced.shouldShowLoading;
        }

        public int hashCode() {
            return (Long.hashCode(this.timeStamp) * 31) + Boolean.hashCode(this.shouldShowLoading);
        }

        @NotNull
        public String toString() {
            return "Forced(timeStamp=" + this.timeStamp + ", shouldShowLoading=" + this.shouldShowLoading + ")";
        }
    }

    /* compiled from: Refresh.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzv1/m0$b;", "Lzv1/m0;", "", "timeStamp", "", "shouldShowLoading", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "Z", "()Z", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv1.m0$b, reason: from toString */
    public static final /* data */ class Optional implements InterfaceC88677m0 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timeStamp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean shouldShowLoading;

        public Optional(long j14, boolean z14) {
            this.timeStamp = j14;
            this.shouldShowLoading = z14;
        }

        @Override // kotlin.InterfaceC88677m0
        /* renamed from: a, reason: from getter */
        public long getTimeStamp() {
            return this.timeStamp;
        }

        @Override // kotlin.InterfaceC88677m0
        /* renamed from: b, reason: from getter */
        public boolean getShouldShowLoading() {
            return this.shouldShowLoading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Optional)) {
                return false;
            }
            Optional optional = (Optional) other;
            return this.timeStamp == optional.timeStamp && this.shouldShowLoading == optional.shouldShowLoading;
        }

        public int hashCode() {
            return (Long.hashCode(this.timeStamp) * 31) + Boolean.hashCode(this.shouldShowLoading);
        }

        @NotNull
        public String toString() {
            return "Optional(timeStamp=" + this.timeStamp + ", shouldShowLoading=" + this.shouldShowLoading + ")";
        }
    }

    /* renamed from: a */
    long getTimeStamp();

    /* renamed from: b */
    boolean getShouldShowLoading();
}
