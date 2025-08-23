package mr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateRangeInput;
import mr1.AbstractC53096e;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: LodgingPropertySignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lmr1/a;", "Lvj0/c;", "Lmr1/e$a;", "Lmr1/a$a;", "payload", "<init>", "(Lmr1/a$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmr1/a$a;", "()Lmr1/a$a;", "b", "Lmr1/e$a;", "()Lmr1/e$a;", "topic", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mr1.a */
/* loaded from: classes18.dex */
public final class C53092a implements InterfaceC77834c<AbstractC53096e.a, DatesChangedPayload> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DatesChangedPayload payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC53096e.a topic;

    /* compiled from: LodgingPropertySignals.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmr1/a$a;", "", "", "startDateString", "endDateString", "Lmd0/lc0;", "dateRangeInput", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/lc0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lmd0/lc0;", "()Lmd0/lc0;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mr1.a$a, reason: from toString */
    public static final /* data */ class DatesChangedPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String startDateString;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String endDateString;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DateRangeInput dateRangeInput;

        public DatesChangedPayload(@NotNull String startDateString, @NotNull String endDateString, DateRangeInput dateRangeInput) {
            Intrinsics.checkNotNullParameter(startDateString, "startDateString");
            Intrinsics.checkNotNullParameter(endDateString, "endDateString");
            this.startDateString = startDateString;
            this.endDateString = endDateString;
            this.dateRangeInput = dateRangeInput;
        }

        /* renamed from: a, reason: from getter */
        public final DateRangeInput getDateRangeInput() {
            return this.dateRangeInput;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEndDateString() {
            return this.endDateString;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getStartDateString() {
            return this.startDateString;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DatesChangedPayload)) {
                return false;
            }
            DatesChangedPayload datesChangedPayload = (DatesChangedPayload) other;
            return Intrinsics.m123810e(this.startDateString, datesChangedPayload.startDateString) && Intrinsics.m123810e(this.endDateString, datesChangedPayload.endDateString) && Intrinsics.m123810e(this.dateRangeInput, datesChangedPayload.dateRangeInput);
        }

        public int hashCode() {
            int iHashCode = ((this.startDateString.hashCode() * 31) + this.endDateString.hashCode()) * 31;
            DateRangeInput dateRangeInput = this.dateRangeInput;
            return iHashCode + (dateRangeInput == null ? 0 : dateRangeInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "DatesChangedPayload(startDateString=" + this.startDateString + ", endDateString=" + this.endDateString + ", dateRangeInput=" + this.dateRangeInput + ")";
        }
    }

    public C53092a(@NotNull DatesChangedPayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = AbstractC53096e.a.f212926a;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public DatesChangedPayload getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC53096e.a getTopic() {
        return this.topic;
    }
}
