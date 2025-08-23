package com.expedia.bookings.androidcommon.socialshare;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareButton;
import com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: GrowthShareButton.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001d\u0010\u0012J\u001b\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "shareParams", "Landroidx/appcompat/app/c;", "createScreenshotDialog", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)Landroidx/appcompat/app/c;", "dialog", "", "setUpScreenshotDialog", "(Landroidx/appcompat/app/c;Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "showErrorDialog", "()V", "", "showProgressDialog", "()Z", "setupProgressDialog", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "vm", "setViewModel", "(Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;)V", "onDetachedFromWindow", "Lvt3/b;", "", "descriptionObservable", "subscribeShareButtonDescription", "(Lvt3/b;)V", "Landroid/graphics/ColorFilter;", "cf", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "viewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "Landroid/widget/ImageButton;", "shareButton", "Landroid/widget/ImageButton;", "getShareButton", "()Landroid/widget/ImageButton;", "setShareButton", "(Landroid/widget/ImageButton;)V", "progressDialog", "Landroidx/appcompat/app/c;", "errorDialog", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GrowthShareButton extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private DialogInterfaceC1561c errorDialog;
    private DialogInterfaceC1561c progressDialog;
    private ImageButton shareButton;
    private GrowthShareViewModel viewModel;

    /* compiled from: GrowthShareButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.androidcommon.socialshare.GrowthShareButton$setViewModel$3 */
    public static final class C105563<T> implements InterfaceC88517g {
        final /* synthetic */ GrowthShareViewModel $vm;
        final /* synthetic */ GrowthShareButton this$0;

        public C105563(GrowthShareViewModel growthShareViewModel, GrowthShareButton growthShareButton) {
            this.$vm = growthShareViewModel;
            this.this$0 = growthShareButton;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$0(GrowthShareViewModel growthShareViewModel, File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            growthShareViewModel.setScreenshotFile(file);
            return Unit.f159932a;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Unit unit) {
            IScreenshotUtil screenshotUtil = this.$vm.getScreenshotUtil();
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GrowthShareButton growthShareButton = this.this$0;
            final GrowthShareViewModel growthShareViewModel = this.$vm;
            screenshotUtil.screenshot(context, growthShareButton, new Function1() { // from class: com.expedia.bookings.androidcommon.socialshare.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GrowthShareButton.C105563.accept$lambda$0(growthShareViewModel, (File) obj);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrowthShareButton(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DialogInterfaceC1561c createScreenshotDialog(Context context, final ShareParams shareParams) {
        final DialogInterfaceC1561c dialogInterfaceC1561cCreate = new UDSAlertDialogBuilder(context).create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        Window window = dialogInterfaceC1561cCreate.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        dialogInterfaceC1561cCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.expedia.bookings.androidcommon.socialshare.h
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f47980a.setUpScreenshotDialog(dialogInterfaceC1561cCreate, shareParams);
            }
        });
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpScreenshotDialog(final DialogInterfaceC1561c dialog, final ShareParams shareParams) {
        dialog.setContentView(C10001R.layout.screenshot_alert_dialog_view);
        ImageView imageView = (ImageView) dialog.findViewById(C10001R.id.screenshot_view);
        if (imageView != null) {
            File screenshotFile = shareParams.getScreenshotFile();
            Intrinsics.m123812g(screenshotFile);
            imageView.setImageBitmap(BitmapFactory.decodeFile(screenshotFile.getAbsolutePath()));
        }
        UDSButton uDSButton = (UDSButton) dialog.findViewById(C10001R.id.share_button);
        if (uDSButton != null) {
            uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.socialshare.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrowthShareButton.setUpScreenshotDialog$lambda$7(this.f47983d, shareParams, dialog, view);
                }
            });
        }
        UDSButton uDSButton2 = (UDSButton) dialog.findViewById(C10001R.id.not_now_button);
        if (uDSButton2 != null) {
            uDSButton2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.socialshare.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrowthShareButton.setUpScreenshotDialog$lambda$8(this.f47986d, shareParams, dialog, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpScreenshotDialog$lambda$7(GrowthShareButton growthShareButton, ShareParams shareParams, DialogInterfaceC1561c dialogInterfaceC1561c, View view) {
        C78332b<ShareParams> screenshotShareClicked;
        GrowthShareViewModel growthShareViewModel = growthShareButton.viewModel;
        if (growthShareViewModel != null && (screenshotShareClicked = growthShareViewModel.getScreenshotShareClicked()) != null) {
            screenshotShareClicked.onNext(shareParams);
        }
        dialogInterfaceC1561c.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpScreenshotDialog$lambda$8(GrowthShareButton growthShareButton, ShareParams shareParams, DialogInterfaceC1561c dialogInterfaceC1561c, View view) {
        C78332b<ShareParams> notNowClicked;
        GrowthShareViewModel growthShareViewModel = growthShareButton.viewModel;
        if (growthShareViewModel != null && (notNowClicked = growthShareViewModel.getNotNowClicked()) != null) {
            notNowClicked.onNext(shareParams);
        }
        dialogInterfaceC1561c.dismiss();
    }

    private final void setupProgressDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final DialogInterfaceC1561c dialogInterfaceC1561cCreate = new UDSAlertDialogBuilder(context).create();
        Window window = dialogInterfaceC1561cCreate.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        dialogInterfaceC1561cCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.expedia.bookings.androidcommon.socialshare.g
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GrowthShareButton.setupProgressDialog$lambda$13$lambda$12(dialogInterfaceC1561cCreate, this, dialogInterface);
            }
        });
        this.progressDialog = dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupProgressDialog$lambda$13$lambda$12(DialogInterfaceC1561c dialogInterfaceC1561c, GrowthShareButton growthShareButton, DialogInterface dialogInterface) {
        dialogInterfaceC1561c.setCancelable(false);
        dialogInterfaceC1561c.setContentView(C10001R.layout.process_dialog_layout);
        View viewFindViewById = dialogInterfaceC1561c.findViewById(C10001R.id.progress_dialog_container);
        if (viewFindViewById != null) {
            AccessibilityUtil.delayedFocusToView(viewFindViewById, 0L);
            String string = dialogInterfaceC1561c.getContext().getString(C10001R.string.growth_share_loading_spinner_content_description);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            viewFindViewById.setContentDescription(string);
            growthShareButton.announceForAccessibility(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorDialog() {
        DialogInterfaceC1561c dialogInterfaceC1561c = this.errorDialog;
        if (dialogInterfaceC1561c != null) {
            dialogInterfaceC1561c.show();
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = new UDSAlertDialogBuilder(context).setMessage((CharSequence) getContext().getString(C10001R.string.growth_share_dialog_error_message)).setPositiveButton((CharSequence) getContext().getString(C10001R.string.button_text_ok), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.androidcommon.socialshare.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).create();
        Window window = dialogInterfaceC1561cCreate.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        dialogInterfaceC1561cCreate.show();
        this.errorDialog = dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean showProgressDialog() {
        if (!(getContext() instanceof Activity)) {
            return false;
        }
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) context).isDestroyed()) {
            return false;
        }
        Context context2 = getContext();
        Intrinsics.m123813h(context2, "null cannot be cast to non-null type android.app.Activity");
        if (((Activity) context2).isFinishing()) {
            return false;
        }
        if (this.progressDialog != null) {
            return !r0.isShowing();
        }
        setupProgressDialog();
        return true;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final ImageButton getShareButton() {
        return this.shareButton;
    }

    public final GrowthShareViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ImageButton imageButton = this.shareButton;
        if (imageButton != null) {
            ViewOnClickExtensionsKt.clearOnClickListener(imageButton);
        }
        this.shareButton = null;
        DialogInterfaceC1561c dialogInterfaceC1561c = this.progressDialog;
        if (dialogInterfaceC1561c != null) {
            dialogInterfaceC1561c.setOnShowListener(null);
            dialogInterfaceC1561c.dismiss();
            this.progressDialog = null;
        }
        DialogInterfaceC1561c dialogInterfaceC1561c2 = this.errorDialog;
        if (dialogInterfaceC1561c2 != null) {
            dialogInterfaceC1561c2.setOnShowListener(null);
            dialogInterfaceC1561c2.dismiss();
            this.errorDialog = null;
        }
        GrowthShareViewModel growthShareViewModel = this.viewModel;
        if (growthShareViewModel != null) {
            growthShareViewModel.cleanUp();
            this.viewModel = null;
        }
        this.compositeDisposable.m264282e();
        super.onDetachedFromWindow();
    }

    public final void setColorFilter(@NotNull ColorFilter cf4) {
        Intrinsics.checkNotNullParameter(cf4, "cf");
        ImageButton imageButton = this.shareButton;
        if (imageButton != null) {
            imageButton.setColorFilter(cf4);
        }
    }

    public final void setShareButton(ImageButton imageButton) {
        this.shareButton = imageButton;
    }

    public final void setViewModel(@NotNull final GrowthShareViewModel vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        this.viewModel = vm4;
        ImageButton imageButton = (ImageButton) findViewById(C10001R.id.share_button);
        this.shareButton = imageButton;
        if (imageButton != null) {
            ViewOnClickExtensionsKt.subscribeOnClick(imageButton, vm4.getShareButtonClickedObservable());
        }
        InterfaceC83962c interfaceC83962cSubscribe = vm4.getShowErrorDialogObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.socialshare.GrowthShareButton.setViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                if (bool.booleanValue()) {
                    GrowthShareButton.this.showErrorDialog();
                    return;
                }
                DialogInterfaceC1561c dialogInterfaceC1561c = GrowthShareButton.this.errorDialog;
                if (dialogInterfaceC1561c != null) {
                    dialogInterfaceC1561c.dismiss();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeContentDescription(vm4.getShareButtonDescriptionObservable(), this.shareButton), this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = vm4.getShowProgressDialogObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.socialshare.GrowthShareButton.setViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                DialogInterfaceC1561c dialogInterfaceC1561c;
                if (bool.booleanValue()) {
                    if (!GrowthShareButton.this.showProgressDialog() || (dialogInterfaceC1561c = GrowthShareButton.this.progressDialog) == null) {
                        return;
                    }
                    dialogInterfaceC1561c.show();
                    return;
                }
                DialogInterfaceC1561c dialogInterfaceC1561c2 = GrowthShareButton.this.progressDialog;
                if (dialogInterfaceC1561c2 != null) {
                    dialogInterfaceC1561c2.dismiss();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = vm4.getTakeScreenshotObservable().subscribe(new C105563(vm4, this));
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        if (!vm4.getShareParamsObservable().m246058d()) {
            InterfaceC83962c interfaceC83962cSubscribe4 = vm4.getShareParamsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.socialshare.GrowthShareButton.setViewModel.4
                @Override // zs3.InterfaceC88517g
                public final void accept(ShareParams shareParams) {
                    IShareUtils shareUtil = vm4.getShareUtil();
                    Context context = this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Intrinsics.m123812g(shareParams);
                    Intent growthShareIntent$default = IShareUtils.DefaultImpls.getGrowthShareIntent$default(shareUtil, context, shareParams, null, 4, null);
                    Boolean saveOnShareEnabled = vm4.getSaveOnShareEnabled();
                    if (saveOnShareEnabled != null) {
                        if (!saveOnShareEnabled.booleanValue()) {
                            saveOnShareEnabled = null;
                        }
                        if (saveOnShareEnabled != null) {
                            GrowthShareButton growthShareButton = this;
                            Context context2 = growthShareButton.getContext();
                            Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                            if (activity != null) {
                                activity.startActivityForResult(growthShareIntent$default, 110);
                                return;
                            } else {
                                growthShareButton.getContext().startActivity(growthShareIntent$default);
                                return;
                            }
                        }
                    }
                    this.getContext().startActivity(growthShareIntent$default);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
        }
        InterfaceC83962c interfaceC83962cSubscribe5 = vm4.getShowScreenshotDialogObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.socialshare.GrowthShareButton.setViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(ShareParams shareParams) {
                GrowthShareButton growthShareButton = GrowthShareButton.this;
                Context context = growthShareButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.m123812g(shareParams);
                growthShareButton.createScreenshotDialog(context, shareParams).show();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe5, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe5, this.compositeDisposable);
    }

    public final void subscribeShareButtonDescription(@NotNull C78332b<String> descriptionObservable) {
        Intrinsics.checkNotNullParameter(descriptionObservable, "descriptionObservable");
        ImageButton imageButton = this.shareButton;
        if (imageButton != null) {
            DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeContentDescription(descriptionObservable, imageButton), this.compositeDisposable);
        }
    }
}
