package com.expedia.bookings.dagger;

import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4086d1;
import bw1.InterfaceC7128b;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.profile.communicationpref.ChannelFormActionHandler;
import com.expedia.profile.communicationpref.CommunicationPrefActionHandlerImpl;
import com.expedia.profile.fragment.CommunicationPrefViewModel;
import ew1.InterfaceC25852b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationPrefModule.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/dagger/CommunicationPrefModule;", "", "Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;", "impl", "Lew1/b;", "bindsCommunicationPrefActionHandler", "(Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;)Lew1/b;", "Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;", "Lbw1/b;", "bindsChannelFormActionHandler", "(Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;)Lbw1/b;", "Lcom/expedia/profile/fragment/CommunicationPrefViewModel;", "viewModel", "Landroidx/lifecycle/d1;", "providesCommunicationPrefViewModelKey", "(Lcom/expedia/profile/fragment/CommunicationPrefViewModel;)Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/dagger/ProfileNavigationFragmentLifeCycle;", "callbacks", "Landroidx/fragment/app/FragmentManager$l;", "provideFragmentLifecycleCallbacks", "(Lcom/expedia/bookings/dagger/ProfileNavigationFragmentLifeCycle;)Landroidx/fragment/app/FragmentManager$l;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CommunicationPrefModule {
    @NotNull
    InterfaceC7128b bindsChannelFormActionHandler(@NotNull ChannelFormActionHandler impl);

    @NotNull
    InterfaceC25852b bindsCommunicationPrefActionHandler(@NotNull CommunicationPrefActionHandlerImpl impl);

    @NotNull
    FragmentManager.AbstractC3984l provideFragmentLifecycleCallbacks(@NotNull ProfileNavigationFragmentLifeCycle callbacks);

    @ViewModelKey(CommunicationPrefViewModel.class)
    @NotNull
    AbstractC4086d1 providesCommunicationPrefViewModelKey(@NotNull CommunicationPrefViewModel viewModel);
}
