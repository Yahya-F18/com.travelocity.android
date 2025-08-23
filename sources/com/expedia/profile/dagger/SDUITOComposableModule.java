package com.expedia.profile.dagger;

import com.expedia.bookings.data.sdui.element.SDUIButton;
import com.expedia.profile.transformer.SDUIToComposableTransformer;
import com.expedia.profile.transformer.toComposables.ButtonToComposableTransformer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITOComposableModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/profile/dagger/SDUITOComposableModule;", "", "provideButtonTransformer", "Lcom/expedia/profile/transformer/SDUIToComposableTransformer;", "transformer", "Lcom/expedia/profile/transformer/toComposables/ButtonToComposableTransformer;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface SDUITOComposableModule {
    @ComposeClassKey(SDUIButton.class)
    @NotNull
    SDUIToComposableTransformer provideButtonTransformer(@NotNull ButtonToComposableTransformer transformer);
}
