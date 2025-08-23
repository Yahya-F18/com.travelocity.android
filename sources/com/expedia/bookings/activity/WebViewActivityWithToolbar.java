package com.expedia.bookings.activity;

import android.content.Context;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.itin.common.WebViewToolbar;
import com.expedia.bookings.itin.common.WebViewToolbarViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: WebViewActivityWithToolbar.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\b\u0010\u0006\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/activity/WebViewActivityWithToolbar;", "Lcom/expedia/bookings/activity/WebViewActivity;", "<init>", "()V", "toolbar", "Lcom/expedia/bookings/itin/common/WebViewToolbar;", "getToolbar", "()Lcom/expedia/bookings/itin/common/WebViewToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/common/WebViewToolbarViewModel;", "toolbarViewModel", "getToolbarViewModel", "()Lcom/expedia/bookings/itin/common/WebViewToolbarViewModel;", "setToolbarViewModel", "(Lcom/expedia/bookings/itin/common/WebViewToolbarViewModel;)V", "toolbarViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "inflateView", "", "setToolBar", "Lcom/expedia/android/design/component/UDSToolbar;", "finish", "IntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class WebViewActivityWithToolbar extends WebViewActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(WebViewActivityWithToolbar.class, "toolbar", "getToolbar()Lcom/expedia/bookings/itin/common/WebViewToolbar;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(WebViewActivityWithToolbar.class, "toolbarViewModel", "getToolbarViewModel()Lcom/expedia/bookings/itin/common/WebViewToolbarViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C9869R.id.widget_itin_toolbar);

    /* renamed from: toolbarViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty toolbarViewModel = new NotNullObservableProperty<WebViewToolbarViewModel>() { // from class: com.expedia.bookings.activity.WebViewActivityWithToolbar$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.util.NotNullObservableProperty
        public void afterChange(WebViewToolbarViewModel newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            C78332b<Unit> navigationBackPressedSubject = newValue.getNavigationBackPressedSubject();
            final WebViewActivityWithToolbar webViewActivityWithToolbar = this.this$0;
            navigationBackPressedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.activity.WebViewActivityWithToolbar$toolbarViewModel$2$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    webViewActivityWithToolbar.finish();
                }
            });
        }
    };

    /* compiled from: WebViewActivityWithToolbar.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/activity/WebViewActivityWithToolbar$IntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class IntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IntentBuilder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            getIntent().setClass(context, WebViewActivityWithToolbar.class);
        }
    }

    private final WebViewToolbar getToolbar() {
        return (WebViewToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, C9671R.anim.slide_down);
    }

    @NotNull
    public final WebViewToolbarViewModel getToolbarViewModel() {
        return (WebViewToolbarViewModel) this.toolbarViewModel.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    public void inflateView() {
        setContentView(C9869R.layout.web_view_sharable_toolbar);
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    public void setToolBar() {
        setToolbarViewModel(new WebViewToolbarViewModel());
        getToolbar().setViewModel(getToolbarViewModel());
        getToolbarViewModel().getShareIconVisibleSubject().onNext(Boolean.FALSE);
    }

    public final void setToolbarViewModel(@NotNull WebViewToolbarViewModel webViewToolbarViewModel) {
        Intrinsics.checkNotNullParameter(webViewToolbarViewModel, "<set-?>");
        this.toolbarViewModel.setValue(this, $$delegatedProperties[1], webViewToolbarViewModel);
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    @NotNull
    /* renamed from: getToolbar, reason: collision with other method in class */
    public UDSToolbar mo279859getToolbar() {
        return getToolbar();
    }
}
