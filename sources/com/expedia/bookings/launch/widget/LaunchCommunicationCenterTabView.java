package com.expedia.bookings.launch.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.C4151y;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import com.expedia.bookings.launch.p080vm.LaunchTabViewModel;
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
import xv3.C84086k;

/* compiled from: LaunchCommunicationCenterTabView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/LaunchCommunicationCenterTabView;", "Lcom/expedia/bookings/launch/widget/LaunchTabView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "tabBadge", "Landroid/widget/ImageView;", "getTabBadge", "()Landroid/widget/ImageView;", "tabBadge$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", "setViewModel", "(Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "inflate", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LaunchCommunicationCenterTabView extends LaunchTabView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LaunchCommunicationCenterTabView.class, "tabBadge", "getTabBadge()Landroid/widget/ImageView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LaunchCommunicationCenterTabView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/launch/vm/LaunchTabViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: tabBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty tabBadge;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchCommunicationCenterTabView(@NotNull final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabBadge = KotterKnifeKt.bindView(this, C9869R.id.tab_badge);
        this.viewModel = new NotNullObservableProperty<LaunchTabViewModel>() { // from class: com.expedia.bookings.launch.widget.LaunchCommunicationCenterTabView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LaunchTabViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LaunchTabViewModel launchTabViewModel = newValue;
                super/*com.expedia.bookings.launch.widget.LaunchTabView*/.setViewModel(launchTabViewModel);
                AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(context);
                if (appCompatActivityFindActivity != null) {
                    C84086k.m264625d(C4151y.m18797a(appCompatActivityFindActivity), null, null, new LaunchCommunicationCenterTabView$viewModel$2$1$1(launchTabViewModel, this.this$0, null), 3, null);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getTabBadge() {
        return (ImageView) this.tabBadge.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.bookings.launch.widget.LaunchTabView
    @NotNull
    public LaunchTabViewModel getViewModel() {
        return (LaunchTabViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.expedia.bookings.launch.widget.LaunchTabView
    public void inflate() {
        View.inflate(getContext(), C9869R.layout.launch_badge_notifications_tab_view, this);
    }

    @Override // com.expedia.bookings.launch.widget.LaunchTabView
    public void setViewModel(@NotNull LaunchTabViewModel launchTabViewModel) {
        Intrinsics.checkNotNullParameter(launchTabViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], launchTabViewModel);
    }
}
