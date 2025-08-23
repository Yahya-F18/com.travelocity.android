package com.expedia.profile.dagger;

import com.expedia.bookings.apollographql.fragment.AccountFormSubmitAction;
import com.expedia.bookings.apollographql.fragment.FormSubmitAction;
import com.expedia.bookings.apollographql.fragment.LinkAction;
import com.expedia.bookings.apollographql.fragment.ReloadAction;
import com.expedia.bookings.data.sdui.transformer.GQLActionTransformer;
import com.expedia.profile.transformer.action.AccountFormSubmitActionTransformer;
import com.expedia.profile.transformer.action.FormSubmitActionTransformer;
import com.expedia.profile.transformer.action.LinkActionTransformer;
import com.expedia.profile.transformer.action.ReloadActionTransformer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GQLFragmentToActionModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH'¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/dagger/GQLFragmentToActionModule;", "", "provideLinkActionTransformer", "Lcom/expedia/bookings/data/sdui/transformer/GQLActionTransformer;", "transformer", "Lcom/expedia/profile/transformer/action/LinkActionTransformer;", "provideFormSubmitActionTransformer", "Lcom/expedia/profile/transformer/action/FormSubmitActionTransformer;", "provideReloadActionTransformer", "Lcom/expedia/profile/transformer/action/ReloadActionTransformer;", "provideAccountFormSubmitActionTransformer", "Lcom/expedia/profile/transformer/action/AccountFormSubmitActionTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface GQLFragmentToActionModule {
    @ActionClassKey(AccountFormSubmitAction.class)
    @NotNull
    GQLActionTransformer provideAccountFormSubmitActionTransformer(@NotNull AccountFormSubmitActionTransformer transformer);

    @ActionClassKey(FormSubmitAction.class)
    @NotNull
    GQLActionTransformer provideFormSubmitActionTransformer(@NotNull FormSubmitActionTransformer transformer);

    @ActionClassKey(LinkAction.class)
    @NotNull
    GQLActionTransformer provideLinkActionTransformer(@NotNull LinkActionTransformer transformer);

    @ActionClassKey(ReloadAction.class)
    @NotNull
    GQLActionTransformer provideReloadActionTransformer(@NotNull ReloadActionTransformer transformer);
}
