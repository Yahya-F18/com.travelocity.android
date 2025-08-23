package yd0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FOPItemInput.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R(\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b$\u0010\u0011R(\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001c\u0012\u0004\b&\u0010\u001f\u001a\u0004\b%\u0010\u001d¨\u0006'"}, m122960d2 = {"Lyd0/p;", "", "", "id", "Lma/w0;", "Lyd0/k0;", "paymentContextualInfo", "Lyd0/p0;", "paymentMethod", "Lyd0/o0;", "paymentMethodConfiguration", "state", "Lyd0/u0;", "storedCardInstrument", "<init>", "(Ljava/lang/String;Lma/w0;Lyd0/p0;Lma/w0;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", "getPaymentContextualInfo$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyd0/p0;", "()Lyd0/p0;", "d", "e", PhoneLaunchActivity.TAG, "getStoredCardInstrument$annotations", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.p, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FOPItemInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentContextualInfoInput> paymentContextualInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85269p0 paymentMethod;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PaymentMethodConfigurationInput> paymentMethodConfiguration;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String state;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<StoredCardInstrumentInput> storedCardInstrument;

    public FOPItemInput(@NotNull String id4, @NotNull AbstractC46506w0<PaymentContextualInfoInput> paymentContextualInfo, @NotNull EnumC85269p0 paymentMethod, @NotNull AbstractC46506w0<PaymentMethodConfigurationInput> paymentMethodConfiguration, @NotNull String state, @NotNull AbstractC46506w0<StoredCardInstrumentInput> storedCardInstrument) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(paymentContextualInfo, "paymentContextualInfo");
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(paymentMethodConfiguration, "paymentMethodConfiguration");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(storedCardInstrument, "storedCardInstrument");
        this.id = id4;
        this.paymentContextualInfo = paymentContextualInfo;
        this.paymentMethod = paymentMethod;
        this.paymentMethodConfiguration = paymentMethodConfiguration;
        this.state = state;
        this.storedCardInstrument = storedCardInstrument;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<PaymentContextualInfoInput> m268018b() {
        return this.paymentContextualInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC85269p0 getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<PaymentMethodConfigurationInput> m268020d() {
        return this.paymentMethodConfiguration;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FOPItemInput)) {
            return false;
        }
        FOPItemInput fOPItemInput = (FOPItemInput) other;
        return Intrinsics.m123810e(this.id, fOPItemInput.id) && Intrinsics.m123810e(this.paymentContextualInfo, fOPItemInput.paymentContextualInfo) && this.paymentMethod == fOPItemInput.paymentMethod && Intrinsics.m123810e(this.paymentMethodConfiguration, fOPItemInput.paymentMethodConfiguration) && Intrinsics.m123810e(this.state, fOPItemInput.state) && Intrinsics.m123810e(this.storedCardInstrument, fOPItemInput.storedCardInstrument);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<StoredCardInstrumentInput> m268022f() {
        return this.storedCardInstrument;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.paymentContextualInfo.hashCode()) * 31) + this.paymentMethod.hashCode()) * 31) + this.paymentMethodConfiguration.hashCode()) * 31) + this.state.hashCode()) * 31) + this.storedCardInstrument.hashCode();
    }

    @NotNull
    public String toString() {
        return "FOPItemInput(id=" + this.id + ", paymentContextualInfo=" + this.paymentContextualInfo + ", paymentMethod=" + this.paymentMethod + ", paymentMethodConfiguration=" + this.paymentMethodConfiguration + ", state=" + this.state + ", storedCardInstrument=" + this.storedCardInstrument + ")";
    }

    public /* synthetic */ FOPItemInput(String str, AbstractC46506w0 abstractC46506w0, EnumC85269p0 enumC85269p0, AbstractC46506w0 abstractC46506w02, String str2, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, enumC85269p0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, str2, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
