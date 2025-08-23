package com.expedia.profile.dashboard;

import kotlin.Metadata;
import md0.AffiliatesClientContextInput;
import md0.UniversalProfileAdditionalTravelerContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileContextProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "", "Lmd0/nt4;", "getClientInfoInput", "()Lmd0/nt4;", "clientInfoInput", "Lmd0/qu4;", "getContextInput", "()Lmd0/qu4;", "contextInput", "Lmd0/hs4;", "getAtContextInput", "()Lmd0/hs4;", "atContextInput", "Lmd0/iu4;", "getProfileCompletenessContextInput", "()Lmd0/iu4;", "profileCompletenessContextInput", "Lmd0/s7;", "getAffiliatesClientContextInput", "()Lmd0/s7;", "affiliatesClientContextInput", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface UniversalProfileContextProvider {
    @NotNull
    AffiliatesClientContextInput getAffiliatesClientContextInput();

    @NotNull
    UniversalProfileAdditionalTravelerContextInput getAtContextInput();

    @NotNull
    UniversalProfileClientInfoInput getClientInfoInput();

    @NotNull
    UniversalProfileContextInput getContextInput();

    @NotNull
    UniversalProfileCompletenessModuleContextInput getProfileCompletenessContextInput();
}
