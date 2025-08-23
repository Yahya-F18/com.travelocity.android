package com.expedia.bookings.customerfirst.p074vm;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.SocialUtils;
import com.expedia.bookings.customerfirst.model.CustomerFirstSupportModel;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.utils.PlayStoreUtil;
import com.expedia.bookings.utils.navigation.BaseNavUtils;
import java.util.List;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: CustomerFirstSupportViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00060\u00060\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R1\u0010\"\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \u001d*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00120\u00120\u001c8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/customerfirst/vm/CustomerFirstSupportViewModel;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;", "customerFirstSupportModel", "", "customerSupportInvokeApps", "(Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;)V", "showAppNotPresentDialog", "(Landroid/content/Context;Lcom/expedia/bookings/customerfirst/model/CustomerFirstSupportModel;)V", "openAppConfirmationDialog", "", "supportAppUri", "openCustomerSupportURI", "(Landroid/content/Context;I)V", "", "getCustomerFirstSupportList", "()Ljava/util/List;", "", "getTitleText", "()Ljava/lang/CharSequence;", "getSubtitleText", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lvt3/b;", "kotlin.jvm.PlatformType", "customerFirstSupportObservable", "Lvt3/b;", "getCustomerFirstSupportObservable", "()Lvt3/b;", "refreshCustomerSupportSubject", "getRefreshCustomerSupportSubject", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CustomerFirstSupportViewModel {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final C78332b<CustomerFirstSupportModel> customerFirstSupportObservable;

    @NotNull
    private final C78332b<List<CustomerFirstSupportModel>> refreshCustomerSupportSubject;

    public CustomerFirstSupportViewModel(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        C78332b<CustomerFirstSupportModel> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.customerFirstSupportObservable = c78332bM246056c;
        C78332b<List<CustomerFirstSupportModel>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.refreshCustomerSupportSubject = c78332bM246056c2;
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.customerfirst.vm.CustomerFirstSupportViewModel.1

            /* compiled from: CustomerFirstSupportViewModel.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.bookings.customerfirst.vm.CustomerFirstSupportViewModel$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CustomerFirstSupportModel.values().length];
                    try {
                        iArr[CustomerFirstSupportModel.TWITTER.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CustomerFirstSupportModel.FACEBOOK.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CustomerFirstSupportModel.PHONE_CALL.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[CustomerFirstSupportModel.HELP_TOPICS.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(CustomerFirstSupportModel customerFirstSupportModel) {
                int i14 = customerFirstSupportModel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[customerFirstSupportModel.ordinal()];
                if (i14 == 1) {
                    CustomerFirstSupportViewModel customerFirstSupportViewModel = CustomerFirstSupportViewModel.this;
                    Intrinsics.m123812g(customerFirstSupportModel);
                    customerFirstSupportViewModel.customerSupportInvokeApps(customerFirstSupportModel);
                } else if (i14 == 2) {
                    CustomerFirstSupportViewModel customerFirstSupportViewModel2 = CustomerFirstSupportViewModel.this;
                    Intrinsics.m123812g(customerFirstSupportModel);
                    customerFirstSupportViewModel2.customerSupportInvokeApps(customerFirstSupportModel);
                } else if (i14 == 3) {
                    SocialUtils.call(CustomerFirstSupportViewModel.this.getContext(), CustomerFirstSupportViewModel.this.getContext().getString(customerFirstSupportModel.getUriResId()));
                } else {
                    if (i14 != 4) {
                        return;
                    }
                    BaseNavUtils.startActivity(CustomerFirstSupportViewModel.this.getContext(), new WebViewActivity.IntentBuilder(CustomerFirstSupportViewModel.this.getContext()).setUrl(CustomerFirstSupportViewModel.this.getContext().getString(C9869R.string.customer_first_help_topics_url)).setTitle(C9869R.string.customer_first_help_topics).setRetryOnFailure(true).getIntent(), null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void customerSupportInvokeApps(CustomerFirstSupportModel customerFirstSupportModel) {
        Context context = this.context;
        if (DeviceUtils.isPackageInstalled(context, context.getString(customerFirstSupportModel.getPackageNameResId()))) {
            openAppConfirmationDialog(this.context, customerFirstSupportModel);
        } else {
            showAppNotPresentDialog(this.context, customerFirstSupportModel);
        }
    }

    private final void openAppConfirmationDialog(final Context context, final CustomerFirstSupportModel customerFirstSupportModel) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(C37921a.m113653e(context.getString(C9869R.string.customer_first_open_app_confirmation_TEMPLATE)).m113662l("app_name", context.getString(customerFirstSupportModel.getNameResId())).m113662l("brand", context.getString(C9869R.string.brand_name)).m113657b().toString());
        builder.setPositiveButton(C9869R.string.open, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.customerfirst.vm.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                CustomerFirstSupportViewModel.openAppConfirmationDialog$lambda$2(this.f48236d, context, customerFirstSupportModel, dialogInterface, i14);
            }
        });
        builder.setNegativeButton(C10001R.string.cancel_button_text, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.customerfirst.vm.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAppConfirmationDialog$lambda$2(CustomerFirstSupportViewModel customerFirstSupportViewModel, Context context, CustomerFirstSupportModel customerFirstSupportModel, DialogInterface dialogInterface, int i14) {
        customerFirstSupportViewModel.openCustomerSupportURI(context, customerFirstSupportModel.getUriResId());
    }

    private final void openCustomerSupportURI(Context context, int supportAppUri) {
        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(context.getString(supportAppUri))));
    }

    private final void showAppNotPresentDialog(final Context context, final CustomerFirstSupportModel customerFirstSupportModel) {
        new AlertDialog.Builder(context).setMessage(C37921a.m113653e(context.getString(C9869R.string.customer_first_app_not_present_TEMPLATE)).m113662l("app_name", context.getString(customerFirstSupportModel.getNameResId())).m113657b().toString()).setPositiveButton(C9869R.string.download, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.customerfirst.vm.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                CustomerFirstSupportViewModel.showAppNotPresentDialog$lambda$0(context, customerFirstSupportModel, dialogInterface, i14);
            }
        }).setNegativeButton(C10001R.string.cancel_button_text, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.customerfirst.vm.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAppNotPresentDialog$lambda$0(Context context, CustomerFirstSupportModel customerFirstSupportModel, DialogInterface dialogInterface, int i14) {
        String string = context.getString(customerFirstSupportModel.getPackageNameResId());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PlayStoreUtil.openPlayStore(context, string);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final List<CustomerFirstSupportModel> getCustomerFirstSupportList() {
        return ArraysKt___ArraysJvmKt.m123146d(CustomerFirstSupportModel.values()).subList(0, r2.size() - 1);
    }

    @NotNull
    public final C78332b<CustomerFirstSupportModel> getCustomerFirstSupportObservable() {
        return this.customerFirstSupportObservable;
    }

    @NotNull
    public final C78332b<List<CustomerFirstSupportModel>> getRefreshCustomerSupportSubject() {
        return this.refreshCustomerSupportSubject;
    }

    public final CharSequence getSubtitleText() {
        return PointOfSale.getPointOfSale(this.context).isTravelocityPremiumSupported() ? this.context.getString(C9869R.string.customer_first_we_are_here_for_you_subtitle) : this.context.getString(C9869R.string.customer_first_guarantee_subtitle);
    }

    public final CharSequence getTitleText() {
        return PointOfSale.getPointOfSale(this.context).isTravelocityPremiumSupported() ? this.context.getString(C9869R.string.customer_first_chat_with_us_now_title) : this.context.getString(C9869R.string.customer_first_guarantee_title);
    }
}
