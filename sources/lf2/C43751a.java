package lf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: BottomBar.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Llf2/a;", "Lvj0/c;", "Llf2/a$a;", "", "topic", "payload", "<init>", "(Llf2/a$a;Lkotlin/Unit;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llf2/a$a;", "b", "()Llf2/a$a;", "Lkotlin/Unit;", "()Lkotlin/Unit;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf2.a */
/* loaded from: classes19.dex */
public final class C43751a implements InterfaceC77834c<BottomBarButtonTopic, Unit> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final BottomBarButtonTopic topic;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Unit payload;

    /* compiled from: BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llf2/a$a;", "", "", "propertyId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.a$a, reason: from toString */
    public static final /* data */ class BottomBarButtonTopic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String propertyId;

        public BottomBarButtonTopic(@NotNull String propertyId) {
            Intrinsics.checkNotNullParameter(propertyId, "propertyId");
            this.propertyId = propertyId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPropertyId() {
            return this.propertyId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BottomBarButtonTopic) && Intrinsics.m123810e(this.propertyId, ((BottomBarButtonTopic) other).propertyId);
        }

        public int hashCode() {
            return this.propertyId.hashCode();
        }

        @NotNull
        public String toString() {
            return "BottomBarButtonTopic(propertyId=" + this.propertyId + ")";
        }
    }

    public C43751a(@NotNull BottomBarButtonTopic topic, @NotNull Unit payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.topic = topic;
        this.payload = payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public Unit getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public BottomBarButtonTopic getTopic() {
        return this.topic;
    }

    public /* synthetic */ C43751a(BottomBarButtonTopic bottomBarButtonTopic, Unit unit, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(bottomBarButtonTopic, (i14 & 2) != 0 ? Unit.f159932a : unit);
    }
}
