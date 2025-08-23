package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gm2.AbstractC30367u;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lgm2/p;", "Lvj0/c;", "Lgm2/u$a;", "Lgm2/h;", "topic", "payload", "<init>", "(Lgm2/u$a;Lgm2/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgm2/u$a;", "b", "()Lgm2/u$a;", "Lgm2/h;", "()Lgm2/h;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.p, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ProductGalleryOpenImageSignal implements InterfaceC77834c<AbstractC30367u.a, OpenSingleImageData> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC30367u.a topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final OpenSingleImageData payload;

    public ProductGalleryOpenImageSignal(@NotNull AbstractC30367u.a topic, @NotNull OpenSingleImageData payload) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.topic = topic;
        this.payload = payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: a, reason: from getter */
    public OpenSingleImageData getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC30367u.a getTopic() {
        return this.topic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductGalleryOpenImageSignal)) {
            return false;
        }
        ProductGalleryOpenImageSignal productGalleryOpenImageSignal = (ProductGalleryOpenImageSignal) other;
        return Intrinsics.m123810e(this.topic, productGalleryOpenImageSignal.topic) && Intrinsics.m123810e(this.payload, productGalleryOpenImageSignal.payload);
    }

    public int hashCode() {
        return (this.topic.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProductGalleryOpenImageSignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    public /* synthetic */ ProductGalleryOpenImageSignal(AbstractC30367u.a aVar, OpenSingleImageData openSingleImageData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC30367u.a.f113638a : aVar, openSingleImageData);
    }
}
