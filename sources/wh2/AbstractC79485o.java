package wh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: UpgradeNudgeManager.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0007¨\u0006\b"}, m122960d2 = {"Lwh2/o;", "Lvj0/c;", "", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwh2/o$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wh2.o */
/* loaded from: classes19.dex */
public abstract class AbstractC79485o implements InterfaceC77834c<Unit, Boolean> {

    /* compiled from: UpgradeNudgeManager.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwh2/o$a;", "Lwh2/o;", "", "topic", "", "payload", "<init>", "(Lkotlin/Unit;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Unit;", "b", "()Lkotlin/Unit;", "Z", "()Ljava/lang/Boolean;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wh2.o$a, reason: from toString */
    public static final /* data */ class OpenRoomDetails extends AbstractC79485o {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Unit topic;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean payload;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenRoomDetails(@NotNull Unit topic, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(topic, "topic");
            this.topic = topic;
            this.payload = z14;
        }

        @Override // vj0.InterfaceC77834c
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean getPayload() {
            return Boolean.valueOf(this.payload);
        }

        @Override // vj0.InterfaceC77834c
        @NotNull
        /* renamed from: b, reason: from getter */
        public Unit getTopic() {
            return this.topic;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenRoomDetails)) {
                return false;
            }
            OpenRoomDetails openRoomDetails = (OpenRoomDetails) other;
            return Intrinsics.m123810e(this.topic, openRoomDetails.topic) && this.payload == openRoomDetails.payload;
        }

        public int hashCode() {
            return (this.topic.hashCode() * 31) + Boolean.hashCode(this.payload);
        }

        @NotNull
        public String toString() {
            return "OpenRoomDetails(topic=" + this.topic + ", payload=" + this.payload + ")";
        }
    }

    public /* synthetic */ AbstractC79485o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC79485o() {
    }
}
