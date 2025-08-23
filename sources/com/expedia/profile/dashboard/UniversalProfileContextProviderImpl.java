package com.expedia.profile.dashboard;

import androidx.core.app.C3747q;
import kotlin.C36771f4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.PushNotificationPreferencesCompletenessModuleRequestInput;
import md0.UniversalProfileAdditionalTravelerContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.UniversalProfileCompletenessModuleRequestInput;
import md0.UniversalProfileContextInput;
import md0.ot4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileContextProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/profile/dashboard/UniversalProfileContextProviderImpl;", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "Landroidx/core/app/q;", "notificationManagerCompat", "<init>", "(Landroidx/core/app/q;)V", "Landroidx/core/app/q;", "Lmd0/nt4;", "clientInfoInput", "Lmd0/nt4;", "getClientInfoInput", "()Lmd0/nt4;", "Lmd0/qu4;", "contextInput", "Lmd0/qu4;", "getContextInput", "()Lmd0/qu4;", "Lmd0/hs4;", "atContextInput", "Lmd0/hs4;", "getAtContextInput", "()Lmd0/hs4;", "Lmd0/s7;", "affiliatesClientContextInput", "Lmd0/s7;", "getAffiliatesClientContextInput", "()Lmd0/s7;", "Lmd0/iu4;", "getProfileCompletenessContextInput", "()Lmd0/iu4;", "profileCompletenessContextInput", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UniversalProfileContextProviderImpl implements UniversalProfileContextProvider {
    public static final int $stable = 8;

    @NotNull
    private final AffiliatesClientContextInput affiliatesClientContextInput;

    @NotNull
    private final UniversalProfileAdditionalTravelerContextInput atContextInput;

    @NotNull
    private final UniversalProfileClientInfoInput clientInfoInput;

    @NotNull
    private final UniversalProfileContextInput contextInput;

    @NotNull
    private final C3747q notificationManagerCompat;

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalProfileContextProviderImpl(@NotNull C3747q notificationManagerCompat) {
        Intrinsics.checkNotNullParameter(notificationManagerCompat, "notificationManagerCompat");
        this.notificationManagerCompat = notificationManagerCompat;
        this.clientInfoInput = new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, 0 == true ? 1 : 0);
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        AbstractC46506w0 abstractC46506w03 = null;
        AbstractC46506w0 abstractC46506w04 = null;
        this.contextInput = new UniversalProfileContextInput(null, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, null, null, null, null, null, null, null, null, 8191, null);
        this.atContextInput = new UniversalProfileAdditionalTravelerContextInput(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, 15, 0 == true ? 1 : 0);
        this.affiliatesClientContextInput = AffiliatesClientContextInput.m157154b(C36771f4.f141304a.m110173d(), null, null, AbstractC46506w0.INSTANCE.m146518b("accountDashboardNavigator"), null, null, 27, null);
    }

    @Override // com.expedia.profile.dashboard.UniversalProfileContextProvider
    @NotNull
    public AffiliatesClientContextInput getAffiliatesClientContextInput() {
        return this.affiliatesClientContextInput;
    }

    @Override // com.expedia.profile.dashboard.UniversalProfileContextProvider
    @NotNull
    public UniversalProfileAdditionalTravelerContextInput getAtContextInput() {
        return this.atContextInput;
    }

    @Override // com.expedia.profile.dashboard.UniversalProfileContextProvider
    @NotNull
    public UniversalProfileClientInfoInput getClientInfoInput() {
        return this.clientInfoInput;
    }

    @Override // com.expedia.profile.dashboard.UniversalProfileContextProvider
    @NotNull
    public UniversalProfileContextInput getContextInput() {
        return this.contextInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.profile.dashboard.UniversalProfileContextProvider
    @NotNull
    public UniversalProfileCompletenessModuleContextInput getProfileCompletenessContextInput() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        DefaultConstructorMarker defaultConstructorMarker = null;
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w02 = null;
        AbstractC46506w0 abstractC46506w03 = null;
        return new UniversalProfileCompletenessModuleContextInput(companion.m146518b(new UniversalProfileCompletenessModuleRequestInput(abstractC46506w03, null, 0 == true ? 1 : 0, companion.m146518b(new PushNotificationPreferencesCompletenessModuleRequestInput(companion.m146518b(Boolean.valueOf(this.notificationManagerCompat.m16421a())), abstractC46506w0, abstractC46506w02, 6, defaultConstructorMarker)), 7, defaultConstructorMarker)), null, abstractC46506w03, 6, 0 == true ? 1 : 0);
    }
}
