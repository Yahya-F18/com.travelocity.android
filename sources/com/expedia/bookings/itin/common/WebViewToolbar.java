package com.expedia.bookings.itin.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.itin.common.toolbar.ItinToolbarViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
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

/* compiled from: WebViewToolbar.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/WebViewToolbar;", "Lcom/expedia/android/design/component/UDSToolbar;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbarTitleText", "Lcom/eg/android/ui/components/TextView;", "getToolbarTitleText", "()Lcom/eg/android/ui/components/TextView;", "toolbarSubTitleText", "getToolbarSubTitleText", "toolbarShareIcon", "Landroid/view/MenuItem;", "getToolbarShareIcon", "()Landroid/view/MenuItem;", "toolbarShareIcon$delegate", "Lkotlin/Lazy;", "<set-?>", "Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class WebViewToolbar extends UDSToolbar {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(WebViewToolbar.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/toolbar/ItinToolbarViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: toolbarShareIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy toolbarShareIcon;

    @NotNull
    private final TextView toolbarSubTitleText;

    @NotNull
    private final TextView toolbarTitleText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewToolbar(@NotNull Context context, @NotNull AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.toolbarTitleText = getToolbarTitle();
        this.toolbarSubTitleText = getToolbarSubtitle();
        this.toolbarShareIcon = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.common.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebViewToolbar.toolbarShareIcon_delegate$lambda$0(this.f48466d);
            }
        });
        this.viewModel = new NotNullObservableProperty<ItinToolbarViewModel>() { // from class: com.expedia.bookings.itin.common.WebViewToolbar$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinToolbarViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<String> toolbarTitleSubject = this.this$0.getViewModel().getToolbarTitleSubject();
                final WebViewToolbar webViewToolbar = this.this$0;
                toolbarTitleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.WebViewToolbar$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        webViewToolbar.setToolbarTitle(str);
                    }
                });
                C78332b<String> toolbarSubTitleSubject = this.this$0.getViewModel().getToolbarSubTitleSubject();
                final WebViewToolbar webViewToolbar2 = this.this$0;
                toolbarSubTitleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.WebViewToolbar$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        webViewToolbar2.setToolbarSubtitle(str);
                    }
                });
                C78332b<Boolean> shareIconVisibleSubject = this.this$0.getViewModel().getShareIconVisibleSubject();
                final WebViewToolbar webViewToolbar3 = this.this$0;
                shareIconVisibleSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.WebViewToolbar$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        webViewToolbar3.getToolbarShareIcon().setVisible(bool.booleanValue());
                    }
                });
            }
        };
        inflateMenu(C10001R.menu.share_menu);
        getToolbarShareIcon().setVisible(false);
        setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.common.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewToolbar._init_$lambda$2(this.f48467d, view);
            }
        });
        getToolbarShareIcon().setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.expedia.bookings.itin.common.f
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return WebViewToolbar._init_$lambda$3(this.f48468a, menuItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(WebViewToolbar webViewToolbar, View view) {
        webViewToolbar.getViewModel().getNavigationBackPressedSubject().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$3(WebViewToolbar webViewToolbar, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        webViewToolbar.getViewModel().getShareIconClickedSubject().onNext(Unit.f159932a);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenuItem toolbarShareIcon_delegate$lambda$0(WebViewToolbar webViewToolbar) {
        return webViewToolbar.getMenu().findItem(C10001R.id.menu_share);
    }

    @NotNull
    public final MenuItem getToolbarShareIcon() {
        Object value = this.toolbarShareIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MenuItem) value;
    }

    @NotNull
    public final TextView getToolbarSubTitleText() {
        return this.toolbarSubTitleText;
    }

    @NotNull
    public final TextView getToolbarTitleText() {
        return this.toolbarTitleText;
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
