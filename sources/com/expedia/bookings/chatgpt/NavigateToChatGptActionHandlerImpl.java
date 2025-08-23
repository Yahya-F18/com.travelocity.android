package com.expedia.bookings.chatgpt;

import android.content.Context;
import android.os.Bundle;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.action.NavigateToChatGptAction;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptEntryPoint;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.NavigateToChatGptActionHandler;
import com.expedia.bookings.deeplink.ChatGPTDeepLink;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.storefront.signin.NavigateToSignInActionHandler;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.NavUtils;
import hy2.C33375v2;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: NavigateToChatGptActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ1\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/chatgpt/NavigateToChatGptActionHandlerImpl;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/NavigateToChatGptActionHandler;", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "navigateToSignInActionHandler", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "chatGptTracker", "Lhy2/v2;", "aiAgentTracker", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/account/user/IUserStateManager;", "iUserStateManager", "<init>", "(Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;Lhy2/v2;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/account/user/IUserStateManager;)V", "Li7/p;", "navController", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "bundle", "", "navigationForHome", "(Li7/p;Landroid/content/Context;Landroid/os/Bundle;)V", "navigationForDiscover", "(Landroid/content/Context;)V", "", "isTuidAndExpUserIdPresent", "()Z", "isSignedIn", "Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;", "action", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;", "entryPoint", "handleNavigateToChatGptAction", "(Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;Landroid/content/Context;Li7/p;Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptEntryPoint;)V", "Lcom/expedia/bookings/storefront/signin/NavigateToSignInActionHandler;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "Lhy2/v2;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/account/user/IUserStateManager;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NavigateToChatGptActionHandlerImpl implements NavigateToChatGptActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final C33375v2 aiAgentTracker;

    @NotNull
    private final ChatGptTracking chatGptTracker;

    @NotNull
    private final IUserStateManager iUserStateManager;

    @NotNull
    private final NavigateToSignInActionHandler navigateToSignInActionHandler;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    public NavigateToChatGptActionHandlerImpl(@NotNull NavigateToSignInActionHandler navigateToSignInActionHandler, @NotNull ChatGptTracking chatGptTracker, @NotNull C33375v2 aiAgentTracker, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull IUserStateManager iUserStateManager) {
        Intrinsics.checkNotNullParameter(navigateToSignInActionHandler, "navigateToSignInActionHandler");
        Intrinsics.checkNotNullParameter(chatGptTracker, "chatGptTracker");
        Intrinsics.checkNotNullParameter(aiAgentTracker, "aiAgentTracker");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(iUserStateManager, "iUserStateManager");
        this.navigateToSignInActionHandler = navigateToSignInActionHandler;
        this.chatGptTracker = chatGptTracker;
        this.aiAgentTracker = aiAgentTracker;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.iUserStateManager = iUserStateManager;
    }

    private final boolean isSignedIn() {
        return this.iUserStateManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTuidAndExpUserIdPresent() {
        String tuidString;
        String expediaUserId = this.iUserStateManager.getExpediaUserId();
        return (expediaUserId == null || StringsKt.m130339n0(expediaUserId) || (tuidString = this.iUserStateManager.getTuidString()) == null || StringsKt.m130339n0(tuidString)) ? false : true;
    }

    private final void navigationForDiscover(final Context context) {
        if (isSignedIn() && isTuidAndExpUserIdPresent()) {
            NavUtils.goToChatGptVacActivity(context, new ChatGPTDeepLink(null, null, null, null, false, null, 63, null));
            return;
        }
        this.chatGptTracker.trackChatGptSignInShown();
        this.navigateToSignInActionHandler.handleNavigateToSignInAction(context);
        Intrinsics.m123812g(this.userLoginStateChangeListener.getUserLoginStateChanged().distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.chatgpt.NavigateToChatGptActionHandlerImpl.navigationForDiscover.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.booleanValue() && NavigateToChatGptActionHandlerImpl.this.isTuidAndExpUserIdPresent()) {
                    NavUtils.goToChatGptVacActivity(context, new ChatGPTDeepLink(null, null, null, null, false, null, 63, null));
                }
            }
        }));
    }

    private final void navigationForHome(final C33747p navController, Context context, final Bundle bundle) {
        if (isSignedIn() && isTuidAndExpUserIdPresent()) {
            if (navController != null) {
                navController.m100268P(C9869R.id.action_navigate_to_vacActivity, bundle);
            }
        } else {
            this.aiAgentTracker.m98842c();
            this.navigateToSignInActionHandler.handleNavigateToSignInAction(context);
            this.userLoginStateChangeListener.getUserLoginStateChanged().distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.chatgpt.NavigateToChatGptActionHandlerImpl.navigationForHome.1
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean it) {
                    C33747p c33747p;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.booleanValue() && NavigateToChatGptActionHandlerImpl.this.isTuidAndExpUserIdPresent() && (c33747p = navController) != null) {
                        c33747p.m100268P(C9869R.id.action_navigate_to_vacActivity, bundle);
                    }
                }
            });
        }
    }

    @Override // com.expedia.bookings.androidcommon.aiagent.chatgpt.NavigateToChatGptActionHandler
    public void handleNavigateToChatGptAction(@NotNull NavigateToChatGptAction action, @NotNull Context context, C33747p navController, @NotNull ChatGptEntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        if (!Intrinsics.m123810e(entryPoint, ChatGptEntryPoint.HomeEntryPoint.INSTANCE)) {
            if (!Intrinsics.m123810e(entryPoint, ChatGptEntryPoint.DiscoverTabEntryPoint.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this.chatGptTracker.trackEventChatGptDiscoverEntryTapped();
            navigationForDiscover(context);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(Constants.ARG_AI_AGENT_TYPE, action.getAIAgentType().toString());
        String initialPrompt = action.getInitialPrompt();
        if (StringsKt.m130339n0(initialPrompt)) {
            this.chatGptTracker.trackEventChatGptHomeEntryTapped();
            navigationForHome(navController, context, bundle);
        } else {
            bundle.putString(Constants.INITIAL_PROMPT_FOR_CHAT, initialPrompt);
            navigationForHome(navController, context, bundle);
        }
    }
}
