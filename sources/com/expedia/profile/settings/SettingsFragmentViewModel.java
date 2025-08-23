package com.expedia.profile.settings;

import ad3.EGDSRadioButtonAttributes;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.settings.language.LanguageSelectDialogState;
import com.expedia.profile.settings.language.LanguageSelectDialogViewModel;
import com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate;
import com.expedia.util.SystemTimeSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import fw3.C28469j;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC88677m0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.ox4;
import org.jetbrains.annotations.NotNull;
import rw1.InterfaceC66098b0;
import rw1.InterfaceC66100c0;

/* compiled from: SettingsFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B1\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0013J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010\"\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010#\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b#\u0010\u0013J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0004\b%\u0010 J\u0010\u0010&\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b&\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010(R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001f\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020.008\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020.008\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u00105R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020:008F¢\u0006\u0006\u001a\u0004\b;\u00105R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020.008F¢\u0006\u0006\u001a\u0004\b=\u00105R&\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0?008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u00105R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020E0D8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010\u001e\u001a\u00020\u001d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bI\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K008\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u00105¨\u0006N"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsFragmentViewModel;", "Landroidx/lifecycle/d1;", "Lrw1/c0;", "Lcom/expedia/profile/settings/PreferencesHelper;", "Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModel;", "Lcom/expedia/profile/settings/SettingsBaseActionHandlerImpl;", "actionHandler", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/util/SystemTimeSource;", "systemTimeSource", "Lcom/expedia/profile/settings/PreferencesHelperImpl;", "preferencesHelper", "Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModelDelegate;", "languageSelectDialogViewModelDelegate", "<init>", "(Lcom/expedia/profile/settings/SettingsBaseActionHandlerImpl;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/util/SystemTimeSource;Lcom/expedia/profile/settings/PreferencesHelperImpl;Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModelDelegate;)V", "", "navConsumed", "()V", "countrySelectConsumed", "languageSelectConsumed", "themeDialogDismiss", "refreshSettingsPage", "Lrw1/b0;", "action", "handle", "(Lrw1/b0;)V", "onConfigChange", "", "selected", "themeSelection", "(I)V", "themeChanged", "showLanguageSelectDialog", "hideLanguageSelectDialog", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "selectLanguage", "confirmSelectedLanguage", "Lcom/expedia/profile/settings/SettingsBaseActionHandlerImpl;", "Lcom/expedia/util/SystemTimeSource;", "Lcom/expedia/profile/settings/PreferencesHelperImpl;", "Law3/e0;", "Lzv1/m0$a;", "_refreshState", "Law3/e0;", "", "_themeDialogState", "Law3/s0;", "Lcom/expedia/profile/common/NavEvent;", "navState", "Law3/s0;", "getNavState", "()Law3/s0;", "countrySelectFlow", "getCountrySelectFlow", "languageSelectFlow", "getLanguageSelectFlow", "Lzv1/m0;", "getRefreshState", "refreshState", "getThemeDialogState", "themeDialogState", "", "Lmd0/ox4;", "", "getMapState", "mapState", "", "Lad3/a;", "getThemeAttributes", "()Ljava/util/List;", "themeAttributes", "getSelected", "()I", "Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "getLanguageSelectDialogState", "languageSelectDialogState", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SettingsFragmentViewModel extends AbstractC4086d1 implements InterfaceC66100c0, PreferencesHelper, LanguageSelectDialogViewModel {
    public static final int $stable = 8;
    private final /* synthetic */ LanguageSelectDialogViewModelDelegate $$delegate_2;

    @NotNull
    private final InterfaceC5597e0<InterfaceC88677m0.Forced> _refreshState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _themeDialogState;

    @NotNull
    private final SettingsBaseActionHandlerImpl actionHandler;

    @NotNull
    private final InterfaceC5625s0<Boolean> countrySelectFlow;

    @NotNull
    private final InterfaceC5625s0<Boolean> languageSelectFlow;

    @NotNull
    private final InterfaceC5625s0<NavEvent> navState;

    @NotNull
    private final PreferencesHelperImpl preferencesHelper;

    @NotNull
    private final SystemTimeSource systemTimeSource;

    /* compiled from: SettingsFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000b\u0010\u0002\u001a\u00070\u0003¢\u0006\u0002\b\u0004H\n"}, m122960d2 = {"<anonymous>", "", "it", "", "Lkotlin/jvm/internal/EnhancedNullability;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.profile.settings.SettingsFragmentViewModel$1", m123675f = "SettingsFragmentViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.settings.SettingsFragmentViewModel$1 */
    public static final class C177911 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        int label;

        public C177911(Continuation<? super C177911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsFragmentViewModel.this.new C177911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return ((C177911) create(bool, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            SettingsFragmentViewModel.this._refreshState.setValue(new InterfaceC88677m0.Forced(SettingsFragmentViewModel.this.systemTimeSource.currentTimeMillis(), true));
            return Unit.f159932a;
        }
    }

    public SettingsFragmentViewModel(@NotNull SettingsBaseActionHandlerImpl actionHandler, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull SystemTimeSource systemTimeSource, @NotNull PreferencesHelperImpl preferencesHelper, @NotNull LanguageSelectDialogViewModelDelegate languageSelectDialogViewModelDelegate) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(systemTimeSource, "systemTimeSource");
        Intrinsics.checkNotNullParameter(preferencesHelper, "preferencesHelper");
        Intrinsics.checkNotNullParameter(languageSelectDialogViewModelDelegate, "languageSelectDialogViewModelDelegate");
        this.$$delegate_2 = languageSelectDialogViewModelDelegate;
        this.actionHandler = actionHandler;
        this.systemTimeSource = systemTimeSource;
        this.preferencesHelper = preferencesHelper;
        C5608k.m25664O(C5608k.m25669T(C28469j.m84800b(userLoginStateChangeListener.getUserLoginStateChanged()), new C177911(null)), C4089e1.m18680a(this));
        this._refreshState = C5629u0.m25784a(new InterfaceC88677m0.Forced(systemTimeSource.currentTimeMillis(), true));
        this._themeDialogState = actionHandler.getThemeDialogState();
        this.navState = actionHandler.getNavState();
        this.countrySelectFlow = actionHandler.getCountrySelectFlow();
        this.languageSelectFlow = actionHandler.getLanguageSelectFlow();
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void confirmSelectedLanguage() {
        this.$$delegate_2.confirmSelectedLanguage();
    }

    public final void countrySelectConsumed() {
        this.actionHandler.getCountrySelectFlow().setValue(Boolean.FALSE);
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getCountrySelectFlow() {
        return this.countrySelectFlow;
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    @NotNull
    public InterfaceC5625s0<LanguageSelectDialogState> getLanguageSelectDialogState() {
        return this.$$delegate_2.getLanguageSelectDialogState();
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getLanguageSelectFlow() {
        return this.languageSelectFlow;
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    @NotNull
    public InterfaceC5625s0<Map<ox4, String>> getMapState() {
        return this.preferencesHelper.getMapState();
    }

    @NotNull
    public final InterfaceC5625s0<NavEvent> getNavState() {
        return this.navState;
    }

    @NotNull
    public final InterfaceC5625s0<InterfaceC88677m0> getRefreshState() {
        return this._refreshState;
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public int getSelected() {
        return this.preferencesHelper.getSelected();
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    @NotNull
    public List<EGDSRadioButtonAttributes> getThemeAttributes() {
        return this.preferencesHelper.getThemeAttributes();
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getThemeDialogState() {
        return this._themeDialogState;
    }

    @Override // rw1.InterfaceC66100c0
    public void handle(@NotNull InterfaceC66098b0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionHandler.handle(action);
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void hideLanguageSelectDialog() {
        this.$$delegate_2.hideLanguageSelectDialog();
    }

    public final void languageSelectConsumed() {
        this.actionHandler.getLanguageSelectFlow().setValue(Boolean.FALSE);
    }

    public final void navConsumed() {
        this.actionHandler.getNavState().setValue(null);
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public void onConfigChange() {
        this.preferencesHelper.onConfigChange();
    }

    public final void refreshSettingsPage() {
        this._refreshState.setValue(new InterfaceC88677m0.Forced(this.systemTimeSource.currentTimeMillis(), false));
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void selectLanguage(int index) {
        this.$$delegate_2.selectLanguage(index);
    }

    @Override // com.expedia.profile.settings.language.LanguageSelectDialogViewModel
    public void showLanguageSelectDialog() {
        this.$$delegate_2.showLanguageSelectDialog();
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public void themeChanged() {
        this.preferencesHelper.themeChanged();
    }

    public final void themeDialogDismiss() {
        this._themeDialogState.setValue(Boolean.FALSE);
        this.preferencesHelper.themeChanged();
    }

    @Override // com.expedia.profile.settings.PreferencesHelper
    public void themeSelection(int selected) {
        this.preferencesHelper.themeSelection(selected);
    }
}
