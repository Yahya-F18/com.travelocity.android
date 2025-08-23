package com.expedia.p125lx.infosite.redemption.view;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import jr3.C37921a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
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

/* compiled from: LXRedemptionWidget.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0018\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u000fR\u001b\u0010%\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R+\u00109\u001a\u0002012\u0006\u00102\u001a\u0002018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, m122960d2 = {"Lcom/expedia/lx/infosite/redemption/view/LXRedemptionWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "resetRedemptionView", "()V", "Lcom/eg/android/ui/components/TextView;", "redemptionTitle$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRedemptionTitle", "()Lcom/eg/android/ui/components/TextView;", "redemptionTitle", "redemptionContent$delegate", "getRedemptionContent", "redemptionContent", "Landroid/view/View;", "redemptionDistanceContainer$delegate", "getRedemptionDistanceContainer", "()Landroid/view/View;", "redemptionDistanceContainer", "Landroid/widget/ImageView;", "redemptionDistanceIcon$delegate", "getRedemptionDistanceIcon", "()Landroid/widget/ImageView;", "redemptionDistanceIcon", "redemptionDistanceText$delegate", "getRedemptionDistanceText", "redemptionDistanceText", "Lcom/expedia/android/design/component/UDSLink;", "seeAllPoints$delegate", "getSeeAllPoints", "()Lcom/expedia/android/design/component/UDSLink;", "seeAllPoints", "Lcom/expedia/lx/infosite/redemption/view/LXRedemptionLocationPopUp;", "lxRedemptionLocationPopUpView$delegate", "Lkotlin/Lazy;", "getLxRedemptionLocationPopUpView", "()Lcom/expedia/lx/infosite/redemption/view/LXRedemptionLocationPopUp;", "lxRedemptionLocationPopUpView", "Landroidx/appcompat/app/c;", "redemptionLocationDialog$delegate", "getRedemptionLocationDialog", "()Landroidx/appcompat/app/c;", "redemptionLocationDialog", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXRedemptionWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXRedemptionWidget.class, "redemptionTitle", "getRedemptionTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXRedemptionWidget.class, "redemptionContent", "getRedemptionContent()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXRedemptionWidget.class, "redemptionDistanceContainer", "getRedemptionDistanceContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXRedemptionWidget.class, "redemptionDistanceIcon", "getRedemptionDistanceIcon()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXRedemptionWidget.class, "redemptionDistanceText", "getRedemptionDistanceText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXRedemptionWidget.class, "seeAllPoints", "getSeeAllPoints()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXRedemptionWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: lxRedemptionLocationPopUpView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxRedemptionLocationPopUpView;

    /* renamed from: redemptionContent$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redemptionContent;

    /* renamed from: redemptionDistanceContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redemptionDistanceContainer;

    /* renamed from: redemptionDistanceIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redemptionDistanceIcon;

    /* renamed from: redemptionDistanceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redemptionDistanceText;

    /* renamed from: redemptionLocationDialog$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy redemptionLocationDialog;

    /* renamed from: redemptionTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty redemptionTitle;

    /* renamed from: seeAllPoints$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty seeAllPoints;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXRedemptionWidget(@NotNull final Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.redemptionTitle = KotterKnifeKt.bindView(this, C16007R.id.redemption_title);
        this.redemptionContent = KotterKnifeKt.bindView(this, C16007R.id.redemption_content);
        this.redemptionDistanceContainer = KotterKnifeKt.bindView(this, C16007R.id.redemption_distance_container);
        this.redemptionDistanceIcon = KotterKnifeKt.bindView(this, C16007R.id.distance_icon);
        this.redemptionDistanceText = KotterKnifeKt.bindView(this, C16007R.id.redemption_location_distance);
        this.seeAllPoints = KotterKnifeKt.bindView(this, C16007R.id.see_all_points);
        this.lxRedemptionLocationPopUpView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.redemption.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXRedemptionWidget.lxRedemptionLocationPopUpView_delegate$lambda$0(context, this);
            }
        });
        this.redemptionLocationDialog = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.redemption.view.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXRedemptionWidget.redemptionLocationDialog_delegate$lambda$3(context, this);
            }
        });
        View.inflate(context, C16007R.layout.lx_redemption_widget, this);
        getRedemptionTitle().setText(context.getString(C16007R.string.lx_activity_redemption_point));
        this.viewModel = new NotNullObservableProperty<LXRedemptionWidgetViewModel>() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXRedemptionWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXRedemptionWidgetViewModel lXRedemptionWidgetViewModel = newValue;
                C78332b<Unit> refreshViewStream = lXRedemptionWidgetViewModel.getRefreshViewStream();
                final LXRedemptionWidget lXRedemptionWidget = this.this$0;
                refreshViewStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXRedemptionWidget.resetRedemptionView();
                    }
                });
                C78332b<Integer> redemptionDistanceIconStream = lXRedemptionWidgetViewModel.getRedemptionDistanceIconStream();
                final LXRedemptionWidget lXRedemptionWidget2 = this.this$0;
                redemptionDistanceIconStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        ImageView redemptionDistanceIcon = lXRedemptionWidget2.getRedemptionDistanceIcon();
                        Intrinsics.m123812g(num);
                        redemptionDistanceIcon.setImageResource(num.intValue());
                        lXRedemptionWidget2.getRedemptionDistanceIcon().setVisibility(0);
                    }
                });
                C78332b<String> redemptionDistanceTextStream = lXRedemptionWidgetViewModel.getRedemptionDistanceTextStream();
                final LXRedemptionWidget lXRedemptionWidget3 = this.this$0;
                redemptionDistanceTextStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionWidget$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        lXRedemptionWidget3.getRedemptionDistanceText().setText(str);
                        lXRedemptionWidget3.getRedemptionDistanceText().setVisibility(0);
                        lXRedemptionWidget3.getRedemptionDistanceContainer().setVisibility(0);
                    }
                });
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXRedemptionWidgetViewModel.getRedemptionContentStream(), this.this$0.getRedemptionContent());
                C78332b<List<LXRedemptionAddress>> redemptionAddressStream = lXRedemptionWidgetViewModel.getRedemptionAddressStream();
                final LXRedemptionWidget lXRedemptionWidget4 = this.this$0;
                final Context context2 = context;
                redemptionAddressStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionWidget$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<LXRedemptionAddress> list) {
                        if (list.size() > 1) {
                            lXRedemptionWidget4.getLxRedemptionLocationPopUpView().getViewModel().getRedemptionLocationStream().onNext(list);
                            lXRedemptionWidget4.getSeeAllPoints().setVisibility(0);
                            lXRedemptionWidget4.getSeeAllPoints().setContentDescription(C37921a.m113651c(context2, C16007R.string.lx_read_more_cont_desc_TEMPLATE).m113662l("section_title", lXRedemptionWidget4.getRedemptionTitle().getText()).m113657b().toString());
                        }
                    }
                });
                UDSLink seeAllPoints = this.this$0.getSeeAllPoints();
                final LXRedemptionWidget lXRedemptionWidget5 = this.this$0;
                seeAllPoints.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionWidget$viewModel$2$5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        lXRedemptionWidget5.getViewModel().trackLinkLXRedemptionReadMore();
                        lXRedemptionWidget5.getRedemptionLocationDialog().show();
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXRedemptionLocationPopUp getLxRedemptionLocationPopUpView() {
        return (LXRedemptionLocationPopUp) this.lxRedemptionLocationPopUpView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DialogInterfaceC1561c getRedemptionLocationDialog() {
        return (DialogInterfaceC1561c) this.redemptionLocationDialog.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXRedemptionLocationPopUp lxRedemptionLocationPopUpView_delegate$lambda$0(Context context, LXRedemptionWidget lXRedemptionWidget) {
        LXRedemptionLocationPopUp lXRedemptionLocationPopUp = new LXRedemptionLocationPopUp(context, null);
        lXRedemptionLocationPopUp.setViewModel(lXRedemptionWidget.getViewModel().getRedemptionLocationPopUpViewModel());
        return lXRedemptionLocationPopUp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogInterfaceC1561c redemptionLocationDialog_delegate$lambda$3(Context context, final LXRedemptionWidget lXRedemptionWidget) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setView((View) lXRedemptionWidget.getLxRedemptionLocationPopUpView());
        uDSAlertDialogBuilder.setPositiveButton(C9671R.string.toolbar_nav_icon_close_cont_desc, new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.redemption.view.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.expedia.lx.infosite.redemption.view.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                LXRedemptionWidget.redemptionLocationDialog_delegate$lambda$3$lambda$2(this.f53211d, dialogInterface);
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void redemptionLocationDialog_delegate$lambda$3$lambda$2(LXRedemptionWidget lXRedemptionWidget, DialogInterface dialogInterface) {
        lXRedemptionWidget.getViewModel().trackLinkLXRedemptionPopUpDone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetRedemptionView() {
        getRedemptionDistanceIcon().setVisibility(8);
        getRedemptionDistanceText().setVisibility(8);
        getSeeAllPoints().setVisibility(8);
        getRedemptionDistanceContainer().setVisibility(8);
    }

    @NotNull
    public final TextView getRedemptionContent() {
        return (TextView) this.redemptionContent.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final View getRedemptionDistanceContainer() {
        return (View) this.redemptionDistanceContainer.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ImageView getRedemptionDistanceIcon() {
        return (ImageView) this.redemptionDistanceIcon.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getRedemptionDistanceText() {
        return (TextView) this.redemptionDistanceText.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getRedemptionTitle() {
        return (TextView) this.redemptionTitle.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSLink getSeeAllPoints() {
        return (UDSLink) this.seeAllPoints.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final LXRedemptionWidgetViewModel getViewModel() {
        return (LXRedemptionWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[6]);
    }

    public final void setViewModel(@NotNull LXRedemptionWidgetViewModel lXRedemptionWidgetViewModel) {
        Intrinsics.checkNotNullParameter(lXRedemptionWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[6], lXRedemptionWidgetViewModel);
    }
}
