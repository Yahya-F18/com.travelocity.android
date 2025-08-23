package com.expedia.bookings.car.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.view.AbstractC1524s;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.car.p072vm.CarWebViewActivityViewModel;
import com.expedia.bookings.car.view.CarWebView;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p052c3.C7442c;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;

/* compiled from: CarWebViewActivity.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0006\u0010 \u001a\u00020\u001dJ\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0016@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/car/activity/CarWebViewActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "carWebView", "Lcom/expedia/bookings/car/view/CarWebView;", "getCarWebView", "()Lcom/expedia/bookings/car/view/CarWebView;", "carWebView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "value", "Lcom/expedia/bookings/car/vm/CarWebViewActivityViewModel;", "carWebViewActivityViewModel", "getCarWebViewActivityViewModel", "()Lcom/expedia/bookings/car/vm/CarWebViewActivityViewModel;", "setCarWebViewActivityViewModel", "(Lcom/expedia/bookings/car/vm/CarWebViewActivityViewModel;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "getEndpointProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "setEndpointProvider", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setToolBar", "removeTopInsetPadding", "onDestroy", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarWebViewActivity extends Hilt_CarWebViewActivity {

    @NotNull
    public static final String CAR_SEARCH_PAGE_URL = "carSearchPageUrl";
    public CarWebViewActivityViewModel carWebViewActivityViewModel;
    public EndpointProviderInterface endpointProvider;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarWebViewActivity.class, "carWebView", "getCarWebView()Lcom/expedia/bookings/car/view/CarWebView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarWebViewActivity.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: carWebView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty carWebView = KotterKnifeKt.bindView(this, C9869R.id.car_web_view);

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C10001R.id.web_view_toolbar);

    /* compiled from: CarWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/car/activity/CarWebViewActivity$Companion;", "", "<init>", "()V", "CAR_SEARCH_PAGE_URL", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) CarWebViewActivity.class);
            if (url != null) {
                intent.putExtra("carSearchPageUrl", url);
            }
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CarWebView getCarWebView() {
        return (CarWebView) this.carWebView.getValue(this, $$delegatedProperties[0]);
    }

    private final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[1]);
    }

    private final void removeTopInsetPadding() {
        C46023c1.m144960C0(getWindow().getDecorView(), new InterfaceC46050j0() { // from class: com.expedia.bookings.car.activity.f
            @Override // p423m3.InterfaceC46050j0
            public final C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
                return CarWebViewActivity.removeTopInsetPadding$lambda$1(view, c46032e2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C46032e2 removeTopInsetPadding$lambda$1(View v14, C46032e2 insets) {
        Intrinsics.checkNotNullParameter(v14, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C7442c c7442cM145178f = insets.m145178f(C46032e2.l.m145242i());
        Intrinsics.checkNotNullExpressionValue(c7442cM145178f, "getInsets(...)");
        return C46023c1.m144993Z(v14, insets.m145187o(0, c7442cM145178f.f38453b, 0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setToolBar$lambda$0(CarWebViewActivity carWebViewActivity, View view) {
        carWebViewActivity.getOnBackPressedDispatcher().m4808l();
    }

    @NotNull
    public final CarWebViewActivityViewModel getCarWebViewActivityViewModel() {
        CarWebViewActivityViewModel carWebViewActivityViewModel = this.carWebViewActivityViewModel;
        if (carWebViewActivityViewModel != null) {
            return carWebViewActivityViewModel;
        }
        Intrinsics.m123828w("carWebViewActivityViewModel");
        return null;
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProvider() {
        EndpointProviderInterface endpointProviderInterface = this.endpointProvider;
        if (endpointProviderInterface != null) {
            return endpointProviderInterface;
        }
        Intrinsics.m123828w("endpointProvider");
        return null;
    }

    @Override // com.expedia.bookings.car.activity.Hilt_CarWebViewActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String url;
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.car_web_view_activity);
        C10637Ui.showTransparentStatusBar(this);
        getCarWebView().setViewModel(getCarWebViewActivityViewModel().getCarWebViewViewModel());
        Bundle extras = getIntent().getExtras();
        if (extras == null || (url = extras.getString("carSearchPageUrl")) == null) {
            url = getCarWebViewActivityViewModel().getCarWebViewViewModel().getUrl();
        }
        getCarWebView().getViewModel().postUrl(url);
        setToolBar();
        removeTopInsetPadding();
        getOnBackPressedDispatcher().m4805i(this, new AbstractC1524s() { // from class: com.expedia.bookings.car.activity.CarWebViewActivity$onCreate$backPressedCallback$1
            {
                super(true);
            }

            @Override // androidx.view.AbstractC1524s
            public void handleOnBackPressed() {
                this.this$0.getCarWebViewActivityViewModel().trackCarWebViewBack();
                if (this.this$0.getCarWebView().back()) {
                    return;
                }
                this.this$0.finish();
            }
        });
    }

    @Override // com.expedia.bookings.car.activity.Hilt_CarWebViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getCarWebViewActivityViewModel().onDestroy();
    }

    public final void setCarWebViewActivityViewModel(@NotNull CarWebViewActivityViewModel carWebViewActivityViewModel) {
        Intrinsics.checkNotNullParameter(carWebViewActivityViewModel, "<set-?>");
        this.carWebViewActivityViewModel = carWebViewActivityViewModel;
    }

    public final void setEndpointProvider(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "<set-?>");
        this.endpointProvider = endpointProviderInterface;
    }

    public final void setToolBar() {
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.car.activity.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarWebViewActivity.setToolBar$lambda$0(this.f48203d, view);
            }
        });
    }
}
