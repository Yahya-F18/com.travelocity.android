package rf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: PropertyDetailsSignal.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lrf2/d0;", "Lvj0/c;", "", "topic", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rf2.d0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyDetailsOpenUrlSignal implements InterfaceC77834c<String, String> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String payload;

    public PropertyDetailsOpenUrlSignal(@NotNull String topic, @NotNull String payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.topic = topic;
        this.payload = payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getTopic() {
        return this.topic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyDetailsOpenUrlSignal)) {
            return false;
        }
        PropertyDetailsOpenUrlSignal propertyDetailsOpenUrlSignal = (PropertyDetailsOpenUrlSignal) other;
        return Intrinsics.m123810e(this.topic, propertyDetailsOpenUrlSignal.topic) && Intrinsics.m123810e(this.payload, propertyDetailsOpenUrlSignal.payload);
    }

    public int hashCode() {
        return (this.topic.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyDetailsOpenUrlSignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    public /* synthetic */ PropertyDetailsOpenUrlSignal(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "OPEN_URL" : str, str2);
    }
}
