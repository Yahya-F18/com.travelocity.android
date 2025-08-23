package com.expedia.bookings.dagger;

import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.legal.actionhandler.LegalActionHandler;
import com.expedia.profile.legal.actionhandler.LegalActionHandlerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.UniversalProfileAdditionalTravelerContextInput;
import md0.qv4;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegalInfoModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LegalInfoModule;", "", "bindsLegalActionHandler", "Lcom/expedia/profile/legal/actionhandler/LegalActionHandler;", "impl", "Lcom/expedia/profile/legal/actionhandler/LegalActionHandlerImpl;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface LegalInfoModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: LegalInfoModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LegalInfoModule$Companion;", "", "<init>", "()V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "universalProfileContextProvider", "Lmd0/hs4;", "providesUniversalProfileAdditionalTravelerContextInput", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)Lmd0/hs4;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final UniversalProfileAdditionalTravelerContextInput providesUniversalProfileAdditionalTravelerContextInput(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
            Intrinsics.checkNotNullParameter(universalProfileContextProvider, "universalProfileContextProvider");
            return UniversalProfileAdditionalTravelerContextInput.m151229b(universalProfileContextProvider.getAtContextInput(), null, null, AbstractC46506w0.INSTANCE.m146518b(qv4.f198661j), null, 11, null);
        }
    }

    @NotNull
    LegalActionHandler bindsLegalActionHandler(@NotNull LegalActionHandlerImpl impl);
}
