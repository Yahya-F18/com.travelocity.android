package gm2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gm2.AbstractC30367u;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77834c;

/* compiled from: ProductGalleryData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lgm2/c;", "Lvj0/c;", "Lgm2/u$d;", "Lgm2/b;", "topic", "payload", "<init>", "(Lgm2/u$d;Lgm2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgm2/u$d;", "b", "()Lgm2/u$d;", "Lgm2/b;", "()Lgm2/b;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gm2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class GallerySeeAllReviewsButtonCLickSignal implements InterfaceC77834c<AbstractC30367u.d, GallerySeeAllReviewsButtonCLickData> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC30367u.d topic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final GallerySeeAllReviewsButtonCLickData payload;

    /* JADX WARN: Multi-variable type inference failed */
    public GallerySeeAllReviewsButtonCLickSignal() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // vj0.InterfaceC77834c
    /* renamed from: a, reason: from getter */
    public GallerySeeAllReviewsButtonCLickData getPayload() {
        return this.payload;
    }

    @Override // vj0.InterfaceC77834c
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC30367u.d getTopic() {
        return this.topic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GallerySeeAllReviewsButtonCLickSignal)) {
            return false;
        }
        GallerySeeAllReviewsButtonCLickSignal gallerySeeAllReviewsButtonCLickSignal = (GallerySeeAllReviewsButtonCLickSignal) other;
        return Intrinsics.m123810e(this.topic, gallerySeeAllReviewsButtonCLickSignal.topic) && Intrinsics.m123810e(this.payload, gallerySeeAllReviewsButtonCLickSignal.payload);
    }

    public int hashCode() {
        int iHashCode = this.topic.hashCode() * 31;
        GallerySeeAllReviewsButtonCLickData gallerySeeAllReviewsButtonCLickData = this.payload;
        return iHashCode + (gallerySeeAllReviewsButtonCLickData == null ? 0 : gallerySeeAllReviewsButtonCLickData.hashCode());
    }

    @NotNull
    public String toString() {
        return "GallerySeeAllReviewsButtonCLickSignal(topic=" + this.topic + ", payload=" + this.payload + ")";
    }

    public GallerySeeAllReviewsButtonCLickSignal(@NotNull AbstractC30367u.d topic, GallerySeeAllReviewsButtonCLickData gallerySeeAllReviewsButtonCLickData) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.topic = topic;
        this.payload = gallerySeeAllReviewsButtonCLickData;
    }

    public /* synthetic */ GallerySeeAllReviewsButtonCLickSignal(AbstractC30367u.d dVar, GallerySeeAllReviewsButtonCLickData gallerySeeAllReviewsButtonCLickData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC30367u.d.f113641a : dVar, (i14 & 2) != 0 ? null : gallerySeeAllReviewsButtonCLickData);
    }
}
