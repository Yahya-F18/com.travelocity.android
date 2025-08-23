package com.expedia.bookings.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler;
import com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandlerImpl;
import com.expedia.profile.helpfeedback.actionhandler.HelpFeedbackActionHandler;
import com.expedia.profile.helpfeedback.actionhandler.HelpFeedbackActionHandlerImpl;
import com.expedia.profile.helpfeedback.viewmodel.HelpFeedbackChatViewModel;
import com.expedia.profile.helpfeedback.viewmodel.HelpFeedbackChatViewModelImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.UniversalProfileContextInput;
import md0.qv4;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpFeedbackModule.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HelpFeedbackModule;", "", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandlerImpl;", "impl", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "bindsHelpCenterExpediaActionHandler", "(Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandlerImpl;)Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandlerImpl;", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;", "bindsCommunicationPrefActionHandler", "(Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandlerImpl;)Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;", "Lcom/expedia/profile/helpfeedback/viewmodel/HelpFeedbackChatViewModelImpl;", "viewModel", "Landroidx/lifecycle/d1;", "bindsHelpFeedbackChatViewModel", "(Lcom/expedia/profile/helpfeedback/viewmodel/HelpFeedbackChatViewModelImpl;)Landroidx/lifecycle/d1;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HelpFeedbackModule {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: HelpFeedbackModule.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HelpFeedbackModule$Companion;", "", "<init>", "()V", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "universalProfileContextProvider", "Lmd0/qu4;", "providesUniversalProfileContextInput", "(Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)Lmd0/qu4;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final UniversalProfileContextInput providesUniversalProfileContextInput(@NotNull UniversalProfileContextProvider universalProfileContextProvider) {
            Intrinsics.checkNotNullParameter(universalProfileContextProvider, "universalProfileContextProvider");
            return UniversalProfileContextInput.m156402b(universalProfileContextProvider.getContextInput(), null, null, null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(qv4.f198660i), null, null, null, null, null, 8063, null);
        }
    }

    @NotNull
    HelpFeedbackActionHandler bindsCommunicationPrefActionHandler(@NotNull HelpFeedbackActionHandlerImpl impl);

    @NotNull
    HelpCenterExpediaActionHandler bindsHelpCenterExpediaActionHandler(@NotNull HelpCenterExpediaActionHandlerImpl impl);

    @ViewModelKey(HelpFeedbackChatViewModel.class)
    @NotNull
    AbstractC4086d1 bindsHelpFeedbackChatViewModel(@NotNull HelpFeedbackChatViewModelImpl viewModel);
}
