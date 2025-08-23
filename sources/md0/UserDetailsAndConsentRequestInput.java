package md0;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserDetailsAndConsentRequestInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001f\u0010\u001cR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001cR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u001cR\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010\u001c¨\u0006$"}, m122960d2 = {"Lmd0/oz4;", "", "Lma/w0;", "", "Lmd0/yh1;", "atoInputs", "", "cmsToken", "", "emailMarketingConsent", "firstName", "flowVariant", "lastName", "referrerURL", "Lmd0/d73;", ULScreensKt.SCENARIO, "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.oz4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UserDetailsAndConsentRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> atoInputs;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> cmsToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> emailMarketingConsent;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> firstName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> flowVariant;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> lastName;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrerURL;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<d73> scenario;

    public UserDetailsAndConsentRequestInput() {
        this(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<IdentityAccountTakeOverInput>> m155320a() {
        return this.atoInputs;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155321b() {
        return this.cmsToken;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m155322c() {
        return this.emailMarketingConsent;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m155323d() {
        return this.firstName;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m155324e() {
        return this.flowVariant;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDetailsAndConsentRequestInput)) {
            return false;
        }
        UserDetailsAndConsentRequestInput userDetailsAndConsentRequestInput = (UserDetailsAndConsentRequestInput) other;
        return Intrinsics.m123810e(this.atoInputs, userDetailsAndConsentRequestInput.atoInputs) && Intrinsics.m123810e(this.cmsToken, userDetailsAndConsentRequestInput.cmsToken) && Intrinsics.m123810e(this.emailMarketingConsent, userDetailsAndConsentRequestInput.emailMarketingConsent) && Intrinsics.m123810e(this.firstName, userDetailsAndConsentRequestInput.firstName) && Intrinsics.m123810e(this.flowVariant, userDetailsAndConsentRequestInput.flowVariant) && Intrinsics.m123810e(this.lastName, userDetailsAndConsentRequestInput.lastName) && Intrinsics.m123810e(this.referrerURL, userDetailsAndConsentRequestInput.referrerURL) && Intrinsics.m123810e(this.scenario, userDetailsAndConsentRequestInput.scenario);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m155325f() {
        return this.lastName;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<String> m155326g() {
        return this.referrerURL;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<d73> m155327h() {
        return this.scenario;
    }

    public int hashCode() {
        return (((((((((((((this.atoInputs.hashCode() * 31) + this.cmsToken.hashCode()) * 31) + this.emailMarketingConsent.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.flowVariant.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.referrerURL.hashCode()) * 31) + this.scenario.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserDetailsAndConsentRequestInput(atoInputs=" + this.atoInputs + ", cmsToken=" + this.cmsToken + ", emailMarketingConsent=" + this.emailMarketingConsent + ", firstName=" + this.firstName + ", flowVariant=" + this.flowVariant + ", lastName=" + this.lastName + ", referrerURL=" + this.referrerURL + ", scenario=" + this.scenario + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserDetailsAndConsentRequestInput(@NotNull AbstractC46506w0<? extends List<IdentityAccountTakeOverInput>> atoInputs, @NotNull AbstractC46506w0<String> cmsToken, @NotNull AbstractC46506w0<Boolean> emailMarketingConsent, @NotNull AbstractC46506w0<String> firstName, @NotNull AbstractC46506w0<String> flowVariant, @NotNull AbstractC46506w0<String> lastName, @NotNull AbstractC46506w0<String> referrerURL, @NotNull AbstractC46506w0<? extends d73> scenario) {
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        Intrinsics.checkNotNullParameter(cmsToken, "cmsToken");
        Intrinsics.checkNotNullParameter(emailMarketingConsent, "emailMarketingConsent");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(flowVariant, "flowVariant");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(referrerURL, "referrerURL");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        this.atoInputs = atoInputs;
        this.cmsToken = cmsToken;
        this.emailMarketingConsent = emailMarketingConsent;
        this.firstName = firstName;
        this.flowVariant = flowVariant;
        this.lastName = lastName;
        this.referrerURL = referrerURL;
        this.scenario = scenario;
    }

    public /* synthetic */ UserDetailsAndConsentRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08);
    }
}
