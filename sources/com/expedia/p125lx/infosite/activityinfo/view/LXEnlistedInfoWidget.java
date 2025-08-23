package com.expedia.p125lx.infosite.activityinfo.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expedia.p125lx.infosite.activityinfo.viewmodel.LXEnlistedInfoWidgetViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXEnlistedInfoWidget.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/view/LXEnlistedInfoWidget;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "prepareEnlistedInfoSection", "", "enlistedInfo", "Lcom/expedia/lx/infosite/activityinfo/Content$EnlistedInfo;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXEnlistedInfoWidget extends RecyclerView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(LXEnlistedInfoWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXEnlistedInfoWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXEnlistedInfoWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<LXEnlistedInfoWidgetViewModel>() { // from class: com.expedia.lx.infosite.activityinfo.view.LXEnlistedInfoWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXEnlistedInfoWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<Content.EnlistedInfo> infoStream = newValue.getInfoStream();
                final LXEnlistedInfoWidget lXEnlistedInfoWidget = this.this$0;
                infoStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.view.LXEnlistedInfoWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Content.EnlistedInfo enlistedInfo) {
                        LXEnlistedInfoWidget lXEnlistedInfoWidget2 = lXEnlistedInfoWidget;
                        Intrinsics.m123812g(enlistedInfo);
                        lXEnlistedInfoWidget2.prepareEnlistedInfoSection(enlistedInfo);
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareEnlistedInfoSection(Content.EnlistedInfo enlistedInfo) {
        setLayoutManager(new LinearLayoutManager(getContext()));
        setAdapter(new LXEnlistedInfoWidgetListAdapter(enlistedInfo, getViewModel()));
    }

    @NotNull
    public final LXEnlistedInfoWidgetViewModel getViewModel() {
        return (LXEnlistedInfoWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull LXEnlistedInfoWidgetViewModel lXEnlistedInfoWidgetViewModel) {
        Intrinsics.checkNotNullParameter(lXEnlistedInfoWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], lXEnlistedInfoWidgetViewModel);
    }
}
