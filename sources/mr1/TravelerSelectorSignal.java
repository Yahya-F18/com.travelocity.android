package mr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mr1.AbstractC53096e;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import vj0.InterfaceC77834c;

/* compiled from: LodgingPropertySignals.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lmr1/j;", "Lvj0/c;", "Lmr1/e$h;", "Lq10/i;", "topic", "payload", "<init>", "(Lmr1/e$h;Lq10/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmr1/e$h;", "b", "()Lmr1/e$h;", "Lq10/i;", "()Lq10/i;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mr1.j, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TravelerSelectorSignal implements InterfaceC77834c<AbstractC53096e.h, EGDSBasicTravelerSelectorFragment> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC53096e.h topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSBasicTravelerSelectorFragment payload;

    public TravelerSelectorSignal(@NotNull AbstractC53096e.h topic, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = eGDSBasicTravelerSelectorFragment;
    }

    @Override // vj0.InterfaceC77834c
    /* renamed from: a, reason: from getter */
    public EGDSBasicTravelerSelectorFragment getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC53096e.h getTopic() {
        return this.topic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerSelectorSignal)) {
            return false;
        }
        TravelerSelectorSignal travelerSelectorSignal = (TravelerSelectorSignal) other;
        return Intrinsics.m123810e(this.topic, travelerSelectorSignal.topic) && Intrinsics.m123810e(this.payload, travelerSelectorSignal.payload);
    }

    public int hashCode() {
        int iHashCode = this.topic.hashCode() * 31;
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment = this.payload;
        return iHashCode + (eGDSBasicTravelerSelectorFragment == null ? 0 : eGDSBasicTravelerSelectorFragment.hashCode());
    }

    @NotNull
    public String toString() {
        return "TravelerSelectorSignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }
}
