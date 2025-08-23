package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCompletenessModuleRequestInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lmd0/lu4;", "", "Lma/w0;", "Lmd0/qs0;", "emailPreferences", "Lmd0/lc2;", "mobileNumber", "", "pageId", "Lmd0/t33;", "pushNotificationPreferences", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lu4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileCompletenessModuleRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EmailPreferencesCompletenessModuleRequestInput> emailPreferences;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MobileNumberCompletenessModuleRequestInput> mobileNumber;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PushNotificationPreferencesCompletenessModuleRequestInput> pushNotificationPreferences;

    public UniversalProfileCompletenessModuleRequestInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<EmailPreferencesCompletenessModuleRequestInput> m153485a() {
        return this.emailPreferences;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<MobileNumberCompletenessModuleRequestInput> m153486b() {
        return this.mobileNumber;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m153487c() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<PushNotificationPreferencesCompletenessModuleRequestInput> m153488d() {
        return this.pushNotificationPreferences;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCompletenessModuleRequestInput)) {
            return false;
        }
        UniversalProfileCompletenessModuleRequestInput universalProfileCompletenessModuleRequestInput = (UniversalProfileCompletenessModuleRequestInput) other;
        return Intrinsics.m123810e(this.emailPreferences, universalProfileCompletenessModuleRequestInput.emailPreferences) && Intrinsics.m123810e(this.mobileNumber, universalProfileCompletenessModuleRequestInput.mobileNumber) && Intrinsics.m123810e(this.pageId, universalProfileCompletenessModuleRequestInput.pageId) && Intrinsics.m123810e(this.pushNotificationPreferences, universalProfileCompletenessModuleRequestInput.pushNotificationPreferences);
    }

    public int hashCode() {
        return (((((this.emailPreferences.hashCode() * 31) + this.mobileNumber.hashCode()) * 31) + this.pageId.hashCode()) * 31) + this.pushNotificationPreferences.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCompletenessModuleRequestInput(emailPreferences=" + this.emailPreferences + ", mobileNumber=" + this.mobileNumber + ", pageId=" + this.pageId + ", pushNotificationPreferences=" + this.pushNotificationPreferences + ")";
    }

    public UniversalProfileCompletenessModuleRequestInput(@NotNull AbstractC46506w0<EmailPreferencesCompletenessModuleRequestInput> emailPreferences, @NotNull AbstractC46506w0<MobileNumberCompletenessModuleRequestInput> mobileNumber, @NotNull AbstractC46506w0<String> pageId, @NotNull AbstractC46506w0<PushNotificationPreferencesCompletenessModuleRequestInput> pushNotificationPreferences) {
        Intrinsics.checkNotNullParameter(emailPreferences, "emailPreferences");
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(pushNotificationPreferences, "pushNotificationPreferences");
        this.emailPreferences = emailPreferences;
        this.mobileNumber = mobileNumber;
        this.pageId = pageId;
        this.pushNotificationPreferences = pushNotificationPreferences;
    }

    public /* synthetic */ UniversalProfileCompletenessModuleRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
