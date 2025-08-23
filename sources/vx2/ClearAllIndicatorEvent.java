package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvx2/r;", "Lvx2/y;", "", "participantId", "Lvx2/z;", "indicatorType", "<init>", "(Ljava/lang/String;Lvx2/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lvx2/z;", "getIndicatorType", "()Lvx2/z;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.r, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ClearAllIndicatorEvent extends AbstractC78544y {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String participantId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78545z indicatorType;

    /* JADX WARN: Multi-variable type inference failed */
    public ClearAllIndicatorEvent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // vx2.AbstractC78544y
    /* renamed from: a, reason: from getter */
    public String getParticipantId() {
        return this.participantId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClearAllIndicatorEvent)) {
            return false;
        }
        ClearAllIndicatorEvent clearAllIndicatorEvent = (ClearAllIndicatorEvent) other;
        return Intrinsics.m123810e(this.participantId, clearAllIndicatorEvent.participantId) && this.indicatorType == clearAllIndicatorEvent.indicatorType;
    }

    public int hashCode() {
        String str = this.participantId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.indicatorType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClearAllIndicatorEvent(participantId=" + this.participantId + ", indicatorType=" + this.indicatorType + ")";
    }

    public /* synthetic */ ClearAllIndicatorEvent(String str, EnumC78545z enumC78545z, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? EnumC78545z.f321815h : enumC78545z);
    }

    public ClearAllIndicatorEvent(String str, @NotNull EnumC78545z indicatorType) {
        Intrinsics.checkNotNullParameter(indicatorType, "indicatorType");
        this.participantId = str;
        this.indicatorType = indicatorType;
    }
}
