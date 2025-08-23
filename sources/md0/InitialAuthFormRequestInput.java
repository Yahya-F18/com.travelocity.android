package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InitialAuthFormRequestInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lmd0/po1;", "", "Lma/w0;", "", "Lmd0/yh1;", "atoInputs", "", "emailInput", "referrerURL", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.po1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class InitialAuthFormRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emailInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrerURL;

    public InitialAuthFormRequestInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> m155736a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155737b() {
        return this.emailInput;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m155738c() {
        return this.referrerURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialAuthFormRequestInput)) {
            return false;
        }
        InitialAuthFormRequestInput initialAuthFormRequestInput = (InitialAuthFormRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, initialAuthFormRequestInput.atoInputs) && Intrinsics.m123810e(this.emailInput, initialAuthFormRequestInput.emailInput) && Intrinsics.m123810e(this.referrerURL, initialAuthFormRequestInput.referrerURL);
    }

    public int hashCode() {
        return (((this.atoInputs.hashCode() * 31) + this.emailInput.hashCode()) * 31) + this.referrerURL.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitialAuthFormRequestInput(atoInputs=" + this.atoInputs + ", emailInput=" + this.emailInput + ", referrerURL=" + this.referrerURL + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InitialAuthFormRequestInput(@NotNull AbstractC46506w0<? extends List<IdentityAccountTakeOverInput>> atoInputs, @NotNull AbstractC46506w0<String> emailInput, @NotNull AbstractC46506w0<String> referrerURL) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(emailInput, "emailInput");
        Intrinsics.checkNotNullParameter(referrerURL, "referrerURL");
        this.atoInputs = atoInputs;
        this.emailInput = emailInput;
        this.referrerURL = referrerURL;
    }

    public /* synthetic */ InitialAuthFormRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
