package com.expedia.bookings.androidcommon.error.legacy;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.error.legacy.BaseErrorViewModel;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: BaseErrorPresenter.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010+J\b\u00105\u001a\u00020/H\u0016J\b\u00106\u001a\u00020/H\u0016J\b\u00107\u001a\u000208H\u0016J\u0016\u00109\u001a\u00020/2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u000208J\u0006\u0010=\u001a\u00020/R\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0011\u001a\u0004\b#\u0010$R+\u0010'\u001a\u00028\u00002\u0006\u0010&\u001a\u00028\u00008F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0018\u00101\u001a\n 3*\u0004\u0018\u00010202X\u0082\u000e¢\u0006\u0004\n\u0002\u00104¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorPresenter;", "T", "Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "widget", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "root", "Landroid/view/ViewGroup;", "getRoot", "()Landroid/view/ViewGroup;", "root$delegate", "Lkotlin/properties/ReadOnlyProperty;", "errorImage", "Landroid/widget/ImageView;", "getErrorImage", "()Landroid/widget/ImageView;", "errorImage$delegate", "errorButton", "Lcom/expedia/android/design/component/UDSButton;", "getErrorButton", "()Lcom/expedia/android/design/component/UDSButton;", "errorButton$delegate", "errorText", "Landroid/widget/TextView;", "getErrorText", "()Landroid/widget/TextView;", "errorText$delegate", "standardToolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getStandardToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "standardToolbar$delegate", "<set-?>", "viewmodel", "getViewmodel", "()Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", "setViewmodel", "(Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "setupViewModel", "", "vm", "navIcon", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "kotlin.jvm.PlatformType", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "onDestroy", "setupStatusBar", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "", "animationUpdate", PhoneLaunchActivity.TAG, "", "forward", "animationFinalize", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class BaseErrorPresenter<T extends BaseErrorViewModel> extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BaseErrorPresenter.class, "root", "getRoot()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseErrorPresenter.class, "errorImage", "getErrorImage()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseErrorPresenter.class, "errorButton", "getErrorButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseErrorPresenter.class, "errorText", "getErrorText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseErrorPresenter.class, "standardToolbar", "getStandardToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(BaseErrorPresenter.class, "viewmodel", "getViewmodel()Lcom/expedia/bookings/androidcommon/error/legacy/BaseErrorViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: errorButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorButton;

    /* renamed from: errorImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorImage;

    /* renamed from: errorText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorText;
    private ArrowXDrawable navIcon;

    /* renamed from: root$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty root;

    /* renamed from: standardToolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty standardToolbar;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    public /* synthetic */ BaseErrorPresenter(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i15 & 4) != 0 ? C10001R.layout.error_widget : i14);
    }

    public final void animationFinalize() {
        this.navIcon.setParameter(ArrowXDrawableUtil.ArrowDrawableType.BACK.getType());
    }

    public final void animationUpdate(float f14, boolean forward) {
        if (!forward) {
            f14 = Math.abs(1 - f14);
        }
        this.navIcon.setParameter(f14);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter
    public boolean back() {
        getViewmodel().getClickBack().onNext(Unit.f159932a);
        return true;
    }

    @NotNull
    public final UDSButton getErrorButton() {
        return (UDSButton) this.errorButton.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ImageView getErrorImage() {
        return (ImageView) this.errorImage.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getErrorText() {
        return (TextView) this.errorText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final ViewGroup getRoot() {
        return (ViewGroup) this.root.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSToolbar getStandardToolbar() {
        return (UDSToolbar) this.standardToolbar.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final T getViewmodel() {
        return (T) this.viewmodel.getValue(this, $$delegatedProperties[5]);
    }

    public final void setViewmodel(@NotNull T t14) {
        Intrinsics.checkNotNullParameter(t14, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[5], t14);
    }

    public void setupStatusBar() {
        if (C10637Ui.getStatusBarHeight(getContext()) > 0) {
            addView(C10637Ui.setUpStatusBar(getContext(), getStandardToolbar(), getRoot()));
        }
    }

    public void setupViewModel(@NotNull final T vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        vm4.getImageObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter.setupViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                ImageView errorImage = BaseErrorPresenter.this.getErrorImage();
                IFetchResources fetchResources = vm4.getFetchResources();
                Intrinsics.m123812g(num);
                errorImage.setImageDrawable(fetchResources.drawable(num.intValue()));
            }
        });
        vm4.getButtonOneTextObservable().subscribe(new InterfaceC88517g(this) { // from class: com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter.setupViewModel.2
            final /* synthetic */ BaseErrorPresenter<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                this.this$0.getErrorButton().setText(str);
            }
        });
        ObservableViewExtensionsKt.subscribeText(vm4.getErrorMessageObservable(), getErrorText());
        vm4.getTitleObservable().subscribe(new InterfaceC88517g(this) { // from class: com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter.setupViewModel.3
            final /* synthetic */ BaseErrorPresenter<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                this.this$0.getStandardToolbar().setToolbarTitle(str);
            }
        });
        vm4.getSubTitleObservable().subscribe(new InterfaceC88517g(this) { // from class: com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter.setupViewModel.4
            final /* synthetic */ BaseErrorPresenter<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                this.this$0.getStandardToolbar().setToolbarSubtitle(str);
            }
        });
        ViewOnClickExtensionsKt.subscribeOnClick(getErrorButton(), vm4.getErrorButtonClickedObservable());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseErrorPresenter(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.root = KotterKnifeKt.bindView(this, C10001R.id.main_container);
        this.errorImage = KotterKnifeKt.bindView(this, C10001R.id.error_image);
        this.errorButton = KotterKnifeKt.bindView(this, C10001R.id.error_action_button);
        this.errorText = KotterKnifeKt.bindView(this, C10001R.id.error_text);
        this.standardToolbar = KotterKnifeKt.bindView(this, C10001R.id.error_toolbar);
        this.viewmodel = new NotNullObservableProperty<T>() { // from class: com.expedia.bookings.androidcommon.error.legacy.BaseErrorPresenter$special$$inlined$notNullAndObservable$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(T newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.this$0.setupViewModel((BaseErrorViewModel) newValue);
            }
        };
        this.navIcon = ArrowXDrawableUtil.getNavigationIconDrawable(context, ArrowXDrawableUtil.ArrowDrawableType.BACK);
        View.inflate(getContext(), i14, this);
        this.navIcon.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        setupStatusBar();
        getStandardToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.error.legacy.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47598d.back();
            }
        });
    }

    public void onDestroy() {
    }
}
