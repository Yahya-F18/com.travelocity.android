package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileContextInput.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0002\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0002\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0002\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0002\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0080\u0002\u0010\u001e\u001a\u00020\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00022\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00022\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00022\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b-\u0010*R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b.\u0010*R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b/\u0010*R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b0\u0010*R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00028\u0006¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b1\u0010*R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00028\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b2\u0010*R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00028\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b3\u0010*R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00028\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b4\u0010*R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b5\u0010*R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00028\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b6\u0010*R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00028\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*¨\u00068"}, m122960d2 = {"Lmd0/qu4;", "", "Lma/w0;", "", "Lmd0/cs4;", "accountTakeOverWidgets", "", "additionalTravelerIdentifier", "cmsToken", "Lmd0/wt4;", "communicationPreferencesCategoryType", "Lmd0/zt4;", "communicationPreferencesFormType", "Lmd0/tt4;", "communicationPreferencesUnsubscribeContext", "Lmd0/ku4;", "completenessModulePromptType", "Lmd0/qv4;", "experienceType", "Lmd0/pw4;", "informationFormType", "", "isPushDeviceSettingsEnabled", "pageId", "Lmd0/wx4;", "settingsFormType", "Lmd0/ey4;", "subExperienceType", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)Lmd0/qu4;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "o", "l", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qu4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UniversalProfileAccountTakeOverWidgetRequestInput>> accountTakeOverWidgets;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> additionalTravelerIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> cmsToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<wt4> communicationPreferencesCategoryType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<zt4> communicationPreferencesFormType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<UniversalProfileCommunicationPreferenceUnsubRequestInput> communicationPreferencesUnsubscribeContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ku4> completenessModulePromptType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<qv4> experienceType;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<pw4> informationFormType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isPushDeviceSettingsEnabled;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<wx4> settingsFormType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ey4> subExperienceType;

    public UniversalProfileContextInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* renamed from: b */
    public static /* synthetic */ UniversalProfileContextInput m156402b(UniversalProfileContextInput universalProfileContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC46506w0 = universalProfileContextInput.accountTakeOverWidgets;
        }
        return universalProfileContextInput.m156403a(abstractC46506w0, (i14 & 2) != 0 ? universalProfileContextInput.additionalTravelerIdentifier : abstractC46506w02, (i14 & 4) != 0 ? universalProfileContextInput.cmsToken : abstractC46506w03, (i14 & 8) != 0 ? universalProfileContextInput.communicationPreferencesCategoryType : abstractC46506w04, (i14 & 16) != 0 ? universalProfileContextInput.communicationPreferencesFormType : abstractC46506w05, (i14 & 32) != 0 ? universalProfileContextInput.communicationPreferencesUnsubscribeContext : abstractC46506w06, (i14 & 64) != 0 ? universalProfileContextInput.completenessModulePromptType : abstractC46506w07, (i14 & 128) != 0 ? universalProfileContextInput.experienceType : abstractC46506w08, (i14 & 256) != 0 ? universalProfileContextInput.informationFormType : abstractC46506w09, (i14 & 512) != 0 ? universalProfileContextInput.isPushDeviceSettingsEnabled : abstractC46506w010, (i14 & 1024) != 0 ? universalProfileContextInput.pageId : abstractC46506w011, (i14 & 2048) != 0 ? universalProfileContextInput.settingsFormType : abstractC46506w012, (i14 & 4096) != 0 ? universalProfileContextInput.subExperienceType : abstractC46506w013);
    }

    @NotNull
    /* renamed from: a */
    public final UniversalProfileContextInput m156403a(@NotNull AbstractC46506w0<? extends List<UniversalProfileAccountTakeOverWidgetRequestInput>> accountTakeOverWidgets, @NotNull AbstractC46506w0<String> additionalTravelerIdentifier, @NotNull AbstractC46506w0<String> cmsToken, @NotNull AbstractC46506w0<? extends wt4> communicationPreferencesCategoryType, @NotNull AbstractC46506w0<? extends zt4> communicationPreferencesFormType, @NotNull AbstractC46506w0<UniversalProfileCommunicationPreferenceUnsubRequestInput> communicationPreferencesUnsubscribeContext, @NotNull AbstractC46506w0<? extends ku4> completenessModulePromptType, @NotNull AbstractC46506w0<? extends qv4> experienceType, @NotNull AbstractC46506w0<? extends pw4> informationFormType, @NotNull AbstractC46506w0<Boolean> isPushDeviceSettingsEnabled, @NotNull AbstractC46506w0<String> pageId, @NotNull AbstractC46506w0<? extends wx4> settingsFormType, @NotNull AbstractC46506w0<? extends ey4> subExperienceType) {
        Intrinsics.checkNotNullParameter(accountTakeOverWidgets, "accountTakeOverWidgets");
        Intrinsics.checkNotNullParameter(additionalTravelerIdentifier, "additionalTravelerIdentifier");
        Intrinsics.checkNotNullParameter(cmsToken, "cmsToken");
        Intrinsics.checkNotNullParameter(communicationPreferencesCategoryType, "communicationPreferencesCategoryType");
        Intrinsics.checkNotNullParameter(communicationPreferencesFormType, "communicationPreferencesFormType");
        Intrinsics.checkNotNullParameter(communicationPreferencesUnsubscribeContext, "communicationPreferencesUnsubscribeContext");
        Intrinsics.checkNotNullParameter(completenessModulePromptType, "completenessModulePromptType");
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        Intrinsics.checkNotNullParameter(informationFormType, "informationFormType");
        Intrinsics.checkNotNullParameter(isPushDeviceSettingsEnabled, "isPushDeviceSettingsEnabled");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(settingsFormType, "settingsFormType");
        Intrinsics.checkNotNullParameter(subExperienceType, "subExperienceType");
        return new UniversalProfileContextInput(accountTakeOverWidgets, additionalTravelerIdentifier, cmsToken, communicationPreferencesCategoryType, communicationPreferencesFormType, communicationPreferencesUnsubscribeContext, completenessModulePromptType, experienceType, informationFormType, isPushDeviceSettingsEnabled, pageId, settingsFormType, subExperienceType);
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<UniversalProfileAccountTakeOverWidgetRequestInput>> m156404c() {
        return this.accountTakeOverWidgets;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m156405d() {
        return this.additionalTravelerIdentifier;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m156406e() {
        return this.cmsToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileContextInput)) {
            return false;
        }
        UniversalProfileContextInput universalProfileContextInput = (UniversalProfileContextInput) other;
        return Intrinsics.m123810e(this.accountTakeOverWidgets, universalProfileContextInput.accountTakeOverWidgets) && Intrinsics.m123810e(this.additionalTravelerIdentifier, universalProfileContextInput.additionalTravelerIdentifier) && Intrinsics.m123810e(this.cmsToken, universalProfileContextInput.cmsToken) && Intrinsics.m123810e(this.communicationPreferencesCategoryType, universalProfileContextInput.communicationPreferencesCategoryType) && Intrinsics.m123810e(this.communicationPreferencesFormType, universalProfileContextInput.communicationPreferencesFormType) && Intrinsics.m123810e(this.communicationPreferencesUnsubscribeContext, universalProfileContextInput.communicationPreferencesUnsubscribeContext) && Intrinsics.m123810e(this.completenessModulePromptType, universalProfileContextInput.completenessModulePromptType) && Intrinsics.m123810e(this.experienceType, universalProfileContextInput.experienceType) && Intrinsics.m123810e(this.informationFormType, universalProfileContextInput.informationFormType) && Intrinsics.m123810e(this.isPushDeviceSettingsEnabled, universalProfileContextInput.isPushDeviceSettingsEnabled) && Intrinsics.m123810e(this.pageId, universalProfileContextInput.pageId) && Intrinsics.m123810e(this.settingsFormType, universalProfileContextInput.settingsFormType) && Intrinsics.m123810e(this.subExperienceType, universalProfileContextInput.subExperienceType);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<wt4> m156407f() {
        return this.communicationPreferencesCategoryType;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<zt4> m156408g() {
        return this.communicationPreferencesFormType;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<UniversalProfileCommunicationPreferenceUnsubRequestInput> m156409h() {
        return this.communicationPreferencesUnsubscribeContext;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.accountTakeOverWidgets.hashCode() * 31) + this.additionalTravelerIdentifier.hashCode()) * 31) + this.cmsToken.hashCode()) * 31) + this.communicationPreferencesCategoryType.hashCode()) * 31) + this.communicationPreferencesFormType.hashCode()) * 31) + this.communicationPreferencesUnsubscribeContext.hashCode()) * 31) + this.completenessModulePromptType.hashCode()) * 31) + this.experienceType.hashCode()) * 31) + this.informationFormType.hashCode()) * 31) + this.isPushDeviceSettingsEnabled.hashCode()) * 31) + this.pageId.hashCode()) * 31) + this.settingsFormType.hashCode()) * 31) + this.subExperienceType.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<ku4> m156410i() {
        return this.completenessModulePromptType;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<qv4> m156411j() {
        return this.experienceType;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<pw4> m156412k() {
        return this.informationFormType;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m156413l() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<wx4> m156414m() {
        return this.settingsFormType;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<ey4> m156415n() {
        return this.subExperienceType;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<Boolean> m156416o() {
        return this.isPushDeviceSettingsEnabled;
    }

    @NotNull
    public String toString() {
        return "UniversalProfileContextInput(accountTakeOverWidgets=" + this.accountTakeOverWidgets + ", additionalTravelerIdentifier=" + this.additionalTravelerIdentifier + ", cmsToken=" + this.cmsToken + ", communicationPreferencesCategoryType=" + this.communicationPreferencesCategoryType + ", communicationPreferencesFormType=" + this.communicationPreferencesFormType + ", communicationPreferencesUnsubscribeContext=" + this.communicationPreferencesUnsubscribeContext + ", completenessModulePromptType=" + this.completenessModulePromptType + ", experienceType=" + this.experienceType + ", informationFormType=" + this.informationFormType + ", isPushDeviceSettingsEnabled=" + this.isPushDeviceSettingsEnabled + ", pageId=" + this.pageId + ", settingsFormType=" + this.settingsFormType + ", subExperienceType=" + this.subExperienceType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalProfileContextInput(@NotNull AbstractC46506w0<? extends List<UniversalProfileAccountTakeOverWidgetRequestInput>> accountTakeOverWidgets, @NotNull AbstractC46506w0<String> additionalTravelerIdentifier, @NotNull AbstractC46506w0<String> cmsToken, @NotNull AbstractC46506w0<? extends wt4> communicationPreferencesCategoryType, @NotNull AbstractC46506w0<? extends zt4> communicationPreferencesFormType, @NotNull AbstractC46506w0<UniversalProfileCommunicationPreferenceUnsubRequestInput> communicationPreferencesUnsubscribeContext, @NotNull AbstractC46506w0<? extends ku4> completenessModulePromptType, @NotNull AbstractC46506w0<? extends qv4> experienceType, @NotNull AbstractC46506w0<? extends pw4> informationFormType, @NotNull AbstractC46506w0<Boolean> isPushDeviceSettingsEnabled, @NotNull AbstractC46506w0<String> pageId, @NotNull AbstractC46506w0<? extends wx4> settingsFormType, @NotNull AbstractC46506w0<? extends ey4> subExperienceType) {
        Intrinsics.checkNotNullParameter(accountTakeOverWidgets, "accountTakeOverWidgets");
        Intrinsics.checkNotNullParameter(additionalTravelerIdentifier, "additionalTravelerIdentifier");
        Intrinsics.checkNotNullParameter(cmsToken, "cmsToken");
        Intrinsics.checkNotNullParameter(communicationPreferencesCategoryType, "communicationPreferencesCategoryType");
        Intrinsics.checkNotNullParameter(communicationPreferencesFormType, "communicationPreferencesFormType");
        Intrinsics.checkNotNullParameter(communicationPreferencesUnsubscribeContext, "communicationPreferencesUnsubscribeContext");
        Intrinsics.checkNotNullParameter(completenessModulePromptType, "completenessModulePromptType");
        Intrinsics.checkNotNullParameter(experienceType, "experienceType");
        Intrinsics.checkNotNullParameter(informationFormType, "informationFormType");
        Intrinsics.checkNotNullParameter(isPushDeviceSettingsEnabled, "isPushDeviceSettingsEnabled");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(settingsFormType, "settingsFormType");
        Intrinsics.checkNotNullParameter(subExperienceType, "subExperienceType");
        this.accountTakeOverWidgets = accountTakeOverWidgets;
        this.additionalTravelerIdentifier = additionalTravelerIdentifier;
        this.cmsToken = cmsToken;
        this.communicationPreferencesCategoryType = communicationPreferencesCategoryType;
        this.communicationPreferencesFormType = communicationPreferencesFormType;
        this.communicationPreferencesUnsubscribeContext = communicationPreferencesUnsubscribeContext;
        this.completenessModulePromptType = completenessModulePromptType;
        this.experienceType = experienceType;
        this.informationFormType = informationFormType;
        this.isPushDeviceSettingsEnabled = isPushDeviceSettingsEnabled;
        this.pageId = pageId;
        this.settingsFormType = settingsFormType;
        this.subExperienceType = subExperienceType;
    }

    public /* synthetic */ UniversalProfileContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013);
    }
}
