package tv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import da0.TripsUINoteSheet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEGSignal.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m122960d2 = {"Ltv2/p0;", "Ltv2/l0;", "Ltv2/p0$a;", "payload", "<init>", "(Ltv2/p0$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltv2/p0$a;", "()Ltv2/p0$a;", "Ltv2/r0;", "b", "Ltv2/r0;", "()Ltv2/r0;", "topic", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.p0 */
/* loaded from: classes2.dex */
public final class C74257p0 extends AbstractC74249l0<Payload> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Payload payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EnumC74261r0 topic;

    /* compiled from: TripsEGSignal.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ltv2/p0$a;", "", "Lda0/m;", "noteSheet", "", "isOpen", "<init>", "(Lda0/m;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lda0/m;", "()Lda0/m;", "b", "Z", "()Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tv2.p0$a, reason: from toString */
    public static final /* data */ class Payload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final TripsUINoteSheet noteSheet;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isOpen;

        public Payload(TripsUINoteSheet tripsUINoteSheet, boolean z14) {
            this.noteSheet = tripsUINoteSheet;
            this.isOpen = z14;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUINoteSheet getNoteSheet() {
            return this.noteSheet;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsOpen() {
            return this.isOpen;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.m123810e(this.noteSheet, payload.noteSheet) && this.isOpen == payload.isOpen;
        }

        public int hashCode() {
            TripsUINoteSheet tripsUINoteSheet = this.noteSheet;
            return ((tripsUINoteSheet == null ? 0 : tripsUINoteSheet.hashCode()) * 31) + Boolean.hashCode(this.isOpen);
        }

        @NotNull
        public String toString() {
            return "Payload(noteSheet=" + this.noteSheet + ", isOpen=" + this.isOpen + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74257p0(@NotNull Payload payload) {
        super(null);
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payload = payload;
        this.topic = EnumC74261r0.f300072O;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public Payload getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public EnumC74261r0 getTopic() {
        return this.topic;
    }
}
