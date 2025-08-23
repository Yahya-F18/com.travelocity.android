package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lvx2/g0;", "Lvx2/y;", "", "start", "", "eventId", "participantId", "Lvx2/z;", "indicatorType", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lvx2/z;)V", "b", "(ZLjava/lang/String;Ljava/lang/String;Lvx2/z;)Lvx2/g0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "d", "()Z", "Ljava/lang/String;", "getEventId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvx2/z;", "getIndicatorType", "()Lvx2/z;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.g0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TypingIndicatorEvent extends AbstractC78544y {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean start;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String participantId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78545z indicatorType;

    public /* synthetic */ TypingIndicatorEvent(boolean z14, String str, String str2, EnumC78545z enumC78545z, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? EnumC78545z.f321813f : enumC78545z);
    }

    /* renamed from: c */
    public static /* synthetic */ TypingIndicatorEvent m246482c(TypingIndicatorEvent typingIndicatorEvent, boolean z14, String str, String str2, EnumC78545z enumC78545z, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = typingIndicatorEvent.start;
        }
        if ((i14 & 2) != 0) {
            str = typingIndicatorEvent.eventId;
        }
        if ((i14 & 4) != 0) {
            str2 = typingIndicatorEvent.participantId;
        }
        if ((i14 & 8) != 0) {
            enumC78545z = typingIndicatorEvent.indicatorType;
        }
        return typingIndicatorEvent.m246483b(z14, str, str2, enumC78545z);
    }

    @Override // vx2.AbstractC78544y
    /* renamed from: a, reason: from getter */
    public String getParticipantId() {
        return this.participantId;
    }

    @NotNull
    /* renamed from: b */
    public final TypingIndicatorEvent m246483b(boolean start, @NotNull String eventId, String participantId, @NotNull EnumC78545z indicatorType) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(indicatorType, "indicatorType");
        return new TypingIndicatorEvent(start, eventId, participantId, indicatorType);
    }

    /* renamed from: d, reason: from getter */
    public final boolean getStart() {
        return this.start;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypingIndicatorEvent)) {
            return false;
        }
        TypingIndicatorEvent typingIndicatorEvent = (TypingIndicatorEvent) other;
        return this.start == typingIndicatorEvent.start && Intrinsics.m123810e(this.eventId, typingIndicatorEvent.eventId) && Intrinsics.m123810e(this.participantId, typingIndicatorEvent.participantId) && this.indicatorType == typingIndicatorEvent.indicatorType;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.start) * 31) + this.eventId.hashCode()) * 31;
        String str = this.participantId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.indicatorType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TypingIndicatorEvent(start=" + this.start + ", eventId=" + this.eventId + ", participantId=" + this.participantId + ", indicatorType=" + this.indicatorType + ")";
    }

    public TypingIndicatorEvent(boolean z14, @NotNull String eventId, String str, @NotNull EnumC78545z indicatorType) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(indicatorType, "indicatorType");
        this.start = z14;
        this.eventId = eventId;
        this.participantId = str;
        this.indicatorType = indicatorType;
    }
}
