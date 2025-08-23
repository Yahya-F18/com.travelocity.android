package com.expedia.bookings.account;

import android.content.Context;
import android.view.View;
import android.widget.RadioGroup;
import com.expedia.android.design.component.UDSRadioButton;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppThemeSelectorView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0013H\u0002J\u0014\u0010\u001e\u001a\u00020\u001c*\u00020\u00072\u0006\u0010\u001f\u001a\u00020 H\u0002R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/account/AppThemeSelectorView;", "Landroid/widget/RadioGroup;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "autoThemeButton", "Lcom/expedia/android/design/component/UDSRadioButton;", "getAutoThemeButton", "()Lcom/expedia/android/design/component/UDSRadioButton;", "autoThemeButton$delegate", "Lkotlin/properties/ReadOnlyProperty;", "lightThemeButton", "getLightThemeButton", "lightThemeButton$delegate", "darkThemeButton", "getDarkThemeButton", "darkThemeButton$delegate", "<set-?>", "Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", "setViewModel", "(Lcom/expedia/bookings/account/AppThemeSelectorViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "setActiveSelection", "", "vm", "setThemeOnClick", "setting", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AppThemeSelectorView extends RadioGroup {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(AppThemeSelectorView.class, "autoThemeButton", "getAutoThemeButton()Lcom/expedia/android/design/component/UDSRadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(AppThemeSelectorView.class, "lightThemeButton", "getLightThemeButton()Lcom/expedia/android/design/component/UDSRadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(AppThemeSelectorView.class, "darkThemeButton", "getDarkThemeButton()Lcom/expedia/android/design/component/UDSRadioButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(AppThemeSelectorView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: autoThemeButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty autoThemeButton;

    /* renamed from: darkThemeButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty darkThemeButton;

    /* renamed from: lightThemeButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lightThemeButton;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppThemeSelectorView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.autoThemeButton = KotterKnifeKt.bindView(this, C9869R.id.auto_theme);
        this.lightThemeButton = KotterKnifeKt.bindView(this, C9869R.id.light_theme);
        this.darkThemeButton = KotterKnifeKt.bindView(this, C9869R.id.dark_theme);
        this.viewModel = new NotNullObservableProperty<AppThemeSelectorViewModel>() { // from class: com.expedia.bookings.account.AppThemeSelectorView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(AppThemeSelectorViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.this$0.setActiveSelection(newValue);
                int i14 = this.this$0.getViewModel().isAndroid12orAbove() ? 0 : -1;
                AppThemeSelectorView appThemeSelectorView = this.this$0;
                appThemeSelectorView.setThemeOnClick(appThemeSelectorView.getAutoThemeButton(), i14);
                AppThemeSelectorView appThemeSelectorView2 = this.this$0;
                appThemeSelectorView2.setThemeOnClick(appThemeSelectorView2.getLightThemeButton(), 1);
                AppThemeSelectorView appThemeSelectorView3 = this.this$0;
                appThemeSelectorView3.setThemeOnClick(appThemeSelectorView3.getDarkThemeButton(), 2);
            }
        };
        View.inflate(context, C9869R.layout.app_theme_dialog_view, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSRadioButton getAutoThemeButton() {
        return (UDSRadioButton) this.autoThemeButton.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSRadioButton getDarkThemeButton() {
        return (UDSRadioButton) this.darkThemeButton.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSRadioButton getLightThemeButton() {
        return (UDSRadioButton) this.lightThemeButton.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setActiveSelection(AppThemeSelectorViewModel vm4) {
        int appThemeSetting = vm4.getAppThemeSetting();
        if (appThemeSetting == 1) {
            getLightThemeButton().setChecked(true);
        } else if (appThemeSetting != 2) {
            getAutoThemeButton().setChecked(true);
        } else {
            getDarkThemeButton().setChecked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setThemeOnClick(UDSRadioButton uDSRadioButton, final int i14) {
        uDSRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.account.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppThemeSelectorView.setThemeOnClick$lambda$1(this.f46954d, i14, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setThemeOnClick$lambda$1(AppThemeSelectorView appThemeSelectorView, int i14, View view) {
        appThemeSelectorView.getViewModel().updateAppThemePreference(i14);
    }

    @NotNull
    public final AppThemeSelectorViewModel getViewModel() {
        return (AppThemeSelectorViewModel) this.viewModel.getValue(this, $$delegatedProperties[3]);
    }

    public final void setViewModel(@NotNull AppThemeSelectorViewModel appThemeSelectorViewModel) {
        Intrinsics.checkNotNullParameter(appThemeSelectorViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[3], appThemeSelectorViewModel);
    }
}
