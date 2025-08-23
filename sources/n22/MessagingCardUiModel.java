package n22;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.AbstractC65899b;

/* compiled from: AncillaryErrorCard.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ln22/e;", "", "", "heading", GrowthMobileProviderImpl.MESSAGE, "Lrr1/b;", "graphic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lrr1/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lrr1/b;", "()Lrr1/b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n22.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MessagingCardUiModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC65899b graphic;

    public MessagingCardUiModel(String str, @NotNull String message, AbstractC65899b abstractC65899b) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.heading = str;
        this.message = message;
        this.graphic = abstractC65899b;
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC65899b getGraphic() {
        return this.graphic;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagingCardUiModel)) {
            return false;
        }
        MessagingCardUiModel messagingCardUiModel = (MessagingCardUiModel) other;
        return Intrinsics.m123810e(this.heading, messagingCardUiModel.heading) && Intrinsics.m123810e(this.message, messagingCardUiModel.message) && Intrinsics.m123810e(this.graphic, messagingCardUiModel.graphic);
    }

    public int hashCode() {
        String str = this.heading;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
        AbstractC65899b abstractC65899b = this.graphic;
        return iHashCode + (abstractC65899b != null ? abstractC65899b.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagingCardUiModel(heading=" + this.heading + ", message=" + this.message + ", graphic=" + this.graphic + ")";
    }
}
