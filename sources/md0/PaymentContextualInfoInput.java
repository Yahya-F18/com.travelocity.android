package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentContextualInfoInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lmd0/tn2;", "", "Lma/w0;", "", "bin", "encodedBrowserMetadata", "etzToken", "providerConfirmationStatus", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.tn2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentContextualInfoInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> bin;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> encodedBrowserMetadata;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> etzToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> providerConfirmationStatus;

    public PaymentContextualInfoInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m158678a() {
        return this.bin;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m158679b() {
        return this.encodedBrowserMetadata;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m158680c() {
        return this.etzToken;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m158681d() {
        return this.providerConfirmationStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentContextualInfoInput)) {
            return false;
        }
        PaymentContextualInfoInput paymentContextualInfoInput = (PaymentContextualInfoInput) other;
        return Intrinsics.m123810e(this.bin, paymentContextualInfoInput.bin) && Intrinsics.m123810e(this.encodedBrowserMetadata, paymentContextualInfoInput.encodedBrowserMetadata) && Intrinsics.m123810e(this.etzToken, paymentContextualInfoInput.etzToken) && Intrinsics.m123810e(this.providerConfirmationStatus, paymentContextualInfoInput.providerConfirmationStatus);
    }

    public int hashCode() {
        return (((((this.bin.hashCode() * 31) + this.encodedBrowserMetadata.hashCode()) * 31) + this.etzToken.hashCode()) * 31) + this.providerConfirmationStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentContextualInfoInput(bin=" + this.bin + ", encodedBrowserMetadata=" + this.encodedBrowserMetadata + ", etzToken=" + this.etzToken + ", providerConfirmationStatus=" + this.providerConfirmationStatus + ")";
    }

    public PaymentContextualInfoInput(@NotNull AbstractC46506w0<String> bin, @NotNull AbstractC46506w0<String> encodedBrowserMetadata, @NotNull AbstractC46506w0<String> etzToken, @NotNull AbstractC46506w0<String> providerConfirmationStatus) {
        Intrinsics.checkNotNullParameter(bin, "bin");
        Intrinsics.checkNotNullParameter(encodedBrowserMetadata, "encodedBrowserMetadata");
        Intrinsics.checkNotNullParameter(etzToken, "etzToken");
        Intrinsics.checkNotNullParameter(providerConfirmationStatus, "providerConfirmationStatus");
        this.bin = bin;
        this.encodedBrowserMetadata = encodedBrowserMetadata;
        this.etzToken = etzToken;
        this.providerConfirmationStatus = providerConfirmationStatus;
    }

    public /* synthetic */ PaymentContextualInfoInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
