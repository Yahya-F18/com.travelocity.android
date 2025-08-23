package com.expedia.bookings.itin.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: ItinToolbar.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ItinToolbar;", "Lcom/expedia/android/design/component/UDSToolbar;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbarShareIcon", "Landroid/view/MenuItem;", "getToolbarShareIcon", "()Landroid/view/MenuItem;", "toolbarShareIcon$delegate", "Lkotlin/Lazy;", "<set-?>", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinToolbar extends UDSToolbar {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(ItinToolbar.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: toolbarShareIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy toolbarShareIcon;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinToolbar(@NotNull final Context context, @NotNull AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.toolbarShareIcon = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.common.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ItinToolbar.toolbarShareIcon_delegate$lambda$1(this.f48463d, context);
            }
        });
        this.viewModel = new NotNullObservableProperty<ItinToolbarViewModel>() { // from class: com.expedia.bookings.itin.common.ItinToolbar$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinToolbarViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinToolbarViewModel itinToolbarViewModel = newValue;
                C78332b<String> toolbarTitleSubject = itinToolbarViewModel.getToolbarTitleSubject();
                final ItinToolbar itinToolbar = this.this$0;
                toolbarTitleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.ItinToolbar$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        itinToolbar.setToolbarTitle(str);
                    }
                });
                C78332b<String> toolbarSubTitleSubject = itinToolbarViewModel.getToolbarSubTitleSubject();
                final ItinToolbar itinToolbar2 = this.this$0;
                toolbarSubTitleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.ItinToolbar$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        itinToolbar2.setToolbarSubtitle(str);
                    }
                });
                ObservableViewExtensionsKt.subscribeContentDescription(itinToolbarViewModel.getFolderContentDescriptionSubject(), this.this$0.getToolbarSubtitle());
                C78332b<Boolean> shareIconVisibleSubject = itinToolbarViewModel.getShareIconVisibleSubject();
                final ItinToolbar itinToolbar3 = this.this$0;
                shareIconVisibleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.ItinToolbar$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        itinToolbar3.getToolbarShareIcon().setVisible(bool.booleanValue());
                    }
                });
                C78332b<ItinShareTextTemplates> showShareDialogSubject = itinToolbarViewModel.getShowShareDialogSubject();
                final Context context2 = context;
                showShareDialogSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.ItinToolbar$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinShareTextTemplates itinShareTextTemplates) {
                        ItinShareDialog itinShareDialog = new ItinShareDialog(context2);
                        Intrinsics.m123812g(itinShareTextTemplates);
                        itinShareDialog.show(itinShareTextTemplates);
                    }
                });
            }
        };
        setNavIcon(context.getDrawable(C18515R.drawable.icon__arrow_back));
        setNavIconContentDescription(context.getText(C9671R.string.toolbar_nav_icon_cont_desc));
        setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.common.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItinToolbar._init_$lambda$3(this.f48465d, view);
            }
        });
        inflateMenu(C10001R.menu.share_menu);
        getToolbarShareIcon().setVisible(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(ItinToolbar itinToolbar, View view) {
        itinToolbar.getViewModel().getNavigationBackPressedSubject().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenuItem toolbarShareIcon_delegate$lambda$1(final ItinToolbar itinToolbar, Context context) {
        MenuItem menuItemFindItem = itinToolbar.getMenu().findItem(C10001R.id.menu_share);
        Intrinsics.m123813h(menuItemFindItem, "null cannot be cast to non-null type android.view.MenuItem");
        menuItemFindItem.setContentDescription(context.getString(C9867R.string.share_menu_btn_cont_desc));
        menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.expedia.bookings.itin.common.a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ItinToolbar.toolbarShareIcon_delegate$lambda$1$lambda$0(this.f48462a, menuItem);
            }
        });
        return menuItemFindItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toolbarShareIcon_delegate$lambda$1$lambda$0(ItinToolbar itinToolbar, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        itinToolbar.getViewModel().getShareIconClickedSubject().onNext(Unit.f159932a);
        return true;
    }

    @NotNull
    public final MenuItem getToolbarShareIcon() {
        return (MenuItem) this.toolbarShareIcon.getValue();
    }

    @NotNull
    public final ItinToolbarViewModel getViewModel() {
        return (ItinToolbarViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull ItinToolbarViewModel itinToolbarViewModel) {
        Intrinsics.checkNotNullParameter(itinToolbarViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], itinToolbarViewModel);
    }
}
