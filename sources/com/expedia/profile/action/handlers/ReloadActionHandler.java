package com.expedia.profile.action.handlers;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.profile.SDUIProfileActions;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.personalinfo.PageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReloadActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/profile/action/handlers/ReloadActionHandler;", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "pageLoader", "Lcom/expedia/profile/personalinfo/PageLoader;", "<init>", "(Lcom/expedia/profile/personalinfo/PageLoader;)V", "handle", "", "action", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ReloadActionHandler implements ActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final PageLoader pageLoader;

    public ReloadActionHandler(@NotNull PageLoader pageLoader) {
        Intrinsics.checkNotNullParameter(pageLoader, "pageLoader");
        this.pageLoader = pageLoader;
    }

    @Override // com.expedia.bookings.data.sdui.transformer.ActionHandler
    public void handle(@NotNull SDUIAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof SDUIProfileActions.ReloadAction) {
            this.pageLoader.load();
        }
    }
}
