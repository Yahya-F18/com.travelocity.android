package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.profile.SDUIProfileActions;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.action.handlers.FormSubmitActionHandler;
import com.expedia.profile.action.handlers.LinkActionHandler;
import com.expedia.profile.action.handlers.ReloadActionHandler;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActionHandlerModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH'¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/dagger/ActionHandlerModule;", "", "bindFormSubmitActionHandler", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "handler", "Lcom/expedia/profile/action/handlers/FormSubmitActionHandler;", "bindLinkActionHandler", "Lcom/expedia/profile/action/handlers/LinkActionHandler;", "bindReloadActionHandler", "Lcom/expedia/profile/action/handlers/ReloadActionHandler;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ActionHandlerModule {
    @ActionHandlerClassKey(SDUIProfileActions.SDUIProfileFormSubmitAction.class)
    @NotNull
    ActionHandler bindFormSubmitActionHandler(@NotNull FormSubmitActionHandler handler);

    @ActionHandlerClassKey(SDUIProfileActions.SDUIProfileLinkAction.class)
    @NotNull
    ActionHandler bindLinkActionHandler(@NotNull LinkActionHandler handler);

    @ActionHandlerClassKey(SDUIProfileActions.ReloadAction.class)
    @NotNull
    ActionHandler bindReloadActionHandler(@NotNull ReloadActionHandler handler);
}
