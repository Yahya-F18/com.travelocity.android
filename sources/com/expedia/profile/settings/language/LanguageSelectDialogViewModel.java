package com.expedia.profile.settings.language;

import aw3.InterfaceC5625s0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LanguageSelectDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModel;", "", "", "showLanguageSelectDialog", "()V", "hideLanguageSelectDialog", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "selectLanguage", "(I)V", "confirmSelectedLanguage", "Law3/s0;", "Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "getLanguageSelectDialogState", "()Law3/s0;", "languageSelectDialogState", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LanguageSelectDialogViewModel {
    void confirmSelectedLanguage();

    @NotNull
    InterfaceC5625s0<LanguageSelectDialogState> getLanguageSelectDialogState();

    void hideLanguageSelectDialog();

    void selectLanguage(int index);

    void showLanguageSelectDialog();
}
