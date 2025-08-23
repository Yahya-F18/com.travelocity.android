package vc2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nq1.RoomsAndRatesImageData;
import org.jetbrains.annotations.NotNull;
import vc2.AbstractC77640p;
import vj0.InterfaceC77834c;

/* compiled from: PropertyGalleryData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lvc2/q;", "Lvj0/c;", "Lvc2/p;", "Lnq1/j0;", "Lvc2/p$a;", "topic", "payload", "<init>", "(Lvc2/p$a;Lnq1/j0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvc2/p$a;", "b", "()Lvc2/p$a;", "Lnq1/j0;", "()Lnq1/j0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vc2.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyUnitSignal implements InterfaceC77834c<AbstractC77640p, RoomsAndRatesImageData> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC77640p.a topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final RoomsAndRatesImageData payload;

    public PropertyUnitSignal(@NotNull AbstractC77640p.a topic, RoomsAndRatesImageData roomsAndRatesImageData) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = roomsAndRatesImageData;
    }

    @Override // vj0.InterfaceC77834c
    /* renamed from: a, reason: from getter */
    public RoomsAndRatesImageData getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC77640p.a getTopic() {
        return this.topic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyUnitSignal)) {
            return false;
        }
        PropertyUnitSignal propertyUnitSignal = (PropertyUnitSignal) other;
        return Intrinsics.m123810e(this.topic, propertyUnitSignal.topic) && Intrinsics.m123810e(this.payload, propertyUnitSignal.payload);
    }

    public int hashCode() {
        int iHashCode = this.topic.hashCode() * 31;
        RoomsAndRatesImageData roomsAndRatesImageData = this.payload;
        return iHashCode + (roomsAndRatesImageData == null ? 0 : roomsAndRatesImageData.hashCode());
    }

    @NotNull
    public String toString() {
        return "PropertyUnitSignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    public /* synthetic */ PropertyUnitSignal(AbstractC77640p.a aVar, RoomsAndRatesImageData roomsAndRatesImageData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC77640p.a.f316691a : aVar, roomsAndRatesImageData);
    }
}
