package com.expedia.bookings.androidcommon.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Strings;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expediagroup.egds.components.core.composables.C18450q;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: DialogFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dialog/DialogFactory;", "", "<init>", "()V", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DialogFactory {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: DialogFactory.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ_\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001b2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b$\u0010%JU\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dialog/DialogFactory$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isContextValidActivity", "(Landroid/content/Context;)Z", "Landroidx/appcompat/app/c;", "showNoPropertiesFoundInThisAreaDialog", "(Landroid/content/Context;)Landroidx/appcompat/app/c;", "Lkotlin/Function0;", "", "retryFun", "cancelFun", "showNoInternetRetryDialog", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/c;", "onDismissRequest", "onRetry", "NoInternetRetryDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "showTimeoutDialog", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/c;", "action", "", GrowthMobileProviderImpl.MESSAGE, "createErrorDialog", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Landroidx/appcompat/app/c;", "title", "positiveButtonText", "positiveFun", "negativeButtonText", "negativeFun", "createAlertDialog", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/c;", "retryText", "cancelText", "showRetryCancelDialog", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/c;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit NoInternetRetryDialog$lambda$2(Companion companion, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            companion.NoInternetRetryDialog(function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
            return Unit.f159932a;
        }

        public static /* synthetic */ DialogInterfaceC1561c createAlertDialog$default(Companion companion, Context context, String str, String str2, String str3, Function0 function0, String str4, Function0 function02, int i14, Object obj) {
            if ((i14 & 8) != 0) {
                str3 = context.getString(C10001R.string.button_text_ok);
            }
            String str5 = str3;
            if ((i14 & 32) != 0) {
                str4 = null;
            }
            return companion.createAlertDialog(context, str, str2, str5, function0, str4, (i14 & 64) != 0 ? new Function0() { // from class: s53.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            } : function02);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createAlertDialog$lambda$6(Function0 function0, DialogInterface dialogInterface, int i14) {
            dialogInterface.dismiss();
            function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createAlertDialog$lambda$7(Function0 function0, DialogInterface dialogInterface, int i14) {
            dialogInterface.dismiss();
            function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createErrorDialog$lambda$3(Function0 function0, DialogInterface dialogInterface, int i14) {
            dialogInterface.dismiss();
            function0.invoke();
        }

        private final boolean isContextValidActivity(Context context) {
            if (!(context instanceof Activity)) {
                return true;
            }
            Activity activity = (Activity) context;
            return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DialogInterfaceC1561c showNoInternetRetryDialog$default(Companion companion, Context context, Function0 function0, Function0 function02, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                function0 = null;
            }
            return companion.showNoInternetRetryDialog(context, function0, function02);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRetryCancelDialog$lambda$10$lambda$9(Function0 function0, DialogInterface dialogInterface, int i14) {
            dialogInterface.dismiss();
            function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRetryCancelDialog$lambda$8(Function0 function0, DialogInterface dialogInterface, int i14) {
            dialogInterface.dismiss();
            function0.invoke();
        }

        public final void NoInternetRetryDialog(@NotNull Function0<Unit> onDismissRequest, @NotNull final Function0<Unit> onRetry, InterfaceC3048a interfaceC3048a, final int i14) {
            int i15;
            final Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
            Intrinsics.checkNotNullParameter(onRetry, "onRetry");
            InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1567461273);
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048aMo12172C.mo12203Q(onDismissRequest) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048aMo12172C.mo12203Q(onRetry) ? 32 : 16;
            }
            if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
                interfaceC3048aMo12172C.mo12256p();
                function0 = onDismissRequest;
            } else {
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1567461273, i15, -1, "com.expedia.bookings.androidcommon.dialog.DialogFactory.Companion.NoInternetRetryDialog (DialogFactory.kt:45)");
                }
                function0 = onDismissRequest;
                C18450q.m46268e(C71330i.m223057b(C10001R.string.error_no_internet, interfaceC3048aMo12172C, 0), EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(C71330i.m223057b(C10001R.string.cancel_button_text, interfaceC3048aMo12172C, 0), false, onDismissRequest), new EGDSDialogButtonAttributes(C71330i.m223057b(C10001R.string.retry, interfaceC3048aMo12172C, 0), false, onRetry)}, function0, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48 | ((i15 << 9) & 7168));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: s53.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DialogFactory.Companion.NoInternetRetryDialog$lambda$2(this.f271552d, function0, onRetry, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        @JvmStatic
        public final DialogInterfaceC1561c createAlertDialog(@NotNull Context context, String title, @NotNull String message, @NotNull String positiveButtonText, @NotNull final Function0<Unit> positiveFun, String negativeButtonText, @NotNull final Function0<Unit> negativeFun) {
            UDSAlertDialogBuilder uDSAlertDialogBuilder;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
            Intrinsics.checkNotNullParameter(positiveFun, "positiveFun");
            Intrinsics.checkNotNullParameter(negativeFun, "negativeFun");
            if (isContextValidActivity(context)) {
                uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
                if (title != null) {
                    uDSAlertDialogBuilder.setTitle((CharSequence) title);
                }
                uDSAlertDialogBuilder.setMessage((CharSequence) message);
                uDSAlertDialogBuilder.setPositiveButton((CharSequence) positiveButtonText, new DialogInterface.OnClickListener() { // from class: s53.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i14) {
                        DialogFactory.Companion.createAlertDialog$lambda$6(positiveFun, dialogInterface, i14);
                    }
                });
                if (Strings.isNotEmpty(negativeButtonText)) {
                    uDSAlertDialogBuilder.setNegativeButton((CharSequence) String.valueOf(negativeButtonText), new DialogInterface.OnClickListener() { // from class: s53.e
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i14) {
                            DialogFactory.Companion.createAlertDialog$lambda$7(negativeFun, dialogInterface, i14);
                        }
                    });
                }
            } else {
                uDSAlertDialogBuilder = null;
            }
            if (uDSAlertDialogBuilder != null) {
                return uDSAlertDialogBuilder.create();
            }
            return null;
        }

        @NotNull
        public final DialogInterfaceC1561c createErrorDialog(@NotNull Context context, @NotNull final Function0<Unit> action, @NotNull String message) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(message, "message");
            UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
            uDSAlertDialogBuilder.setMessage((CharSequence) message);
            uDSAlertDialogBuilder.setCancelable(false);
            uDSAlertDialogBuilder.setPositiveButton((CharSequence) context.getString(C10001R.string.error_popup_okay_label), new DialogInterface.OnClickListener() { // from class: s53.h
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    DialogFactory.Companion.createErrorDialog$lambda$3(action, dialogInterface, i14);
                }
            });
            DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
            Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
            return dialogInterfaceC1561cCreate;
        }

        @JvmStatic
        public final DialogInterfaceC1561c showNoInternetRetryDialog(@NotNull Context context, Function0<Unit> retryFun, @NotNull Function0<Unit> cancelFun) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cancelFun, "cancelFun");
            String string = context.getString(C10001R.string.error_no_internet);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getResources().getString(C10001R.string.retry);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getResources().getString(C10001R.string.cancel_button_text);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return showRetryCancelDialog(context, "", string, string2, string3, retryFun, cancelFun);
        }

        public final DialogInterfaceC1561c showNoPropertiesFoundInThisAreaDialog(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getString(C10001R.string.no_results_found_title);
            String string2 = context.getString(C10001R.string.no_results_found_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DialogInterfaceC1561c dialogInterfaceC1561cCreateAlertDialog$default = createAlertDialog$default(this, context, string, string2, null, new Function0() { // from class: s53.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            }, null, null, 104, null);
            if (dialogInterfaceC1561cCreateAlertDialog$default != null) {
                dialogInterfaceC1561cCreateAlertDialog$default.show();
            }
            return dialogInterfaceC1561cCreateAlertDialog$default;
        }

        public final DialogInterfaceC1561c showRetryCancelDialog(@NotNull Context context, @NotNull String title, @NotNull String message, @NotNull String retryText, @NotNull String cancelText, final Function0<Unit> retryFun, @NotNull final Function0<Unit> cancelFun) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(retryText, "retryText");
            Intrinsics.checkNotNullParameter(cancelText, "cancelText");
            Intrinsics.checkNotNullParameter(cancelFun, "cancelFun");
            if (!isContextValidActivity(context)) {
                return null;
            }
            UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
            uDSAlertDialogBuilder.setTitle((CharSequence) title).setMessage((CharSequence) message).setNegativeButton((CharSequence) cancelText, new DialogInterface.OnClickListener() { // from class: s53.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    DialogFactory.Companion.showRetryCancelDialog$lambda$8(cancelFun, dialogInterface, i14);
                }
            }).setCancelable(false);
            if (retryFun != null) {
                uDSAlertDialogBuilder.setPositiveButton((CharSequence) retryText, new DialogInterface.OnClickListener() { // from class: s53.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i14) {
                        DialogFactory.Companion.showRetryCancelDialog$lambda$10$lambda$9(retryFun, dialogInterface, i14);
                    }
                });
            }
            return uDSAlertDialogBuilder.show();
        }

        public final DialogInterfaceC1561c showTimeoutDialog(@NotNull Context context, @NotNull BrandNameSource brandNameSource, @NotNull Function0<Unit> retryFun, @NotNull Function0<Unit> cancelFun) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
            Intrinsics.checkNotNullParameter(retryFun, "retryFun");
            Intrinsics.checkNotNullParameter(cancelFun, "cancelFun");
            String string = C37921a.m113651c(context, C10001R.string.error_server_TEMPLATE).m113662l("brand", brandNameSource.getBrandName()).m113657b().toString();
            String string2 = context.getResources().getString(C10001R.string.retry);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = context.getResources().getString(C10001R.string.cancel_button_text);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return showRetryCancelDialog(context, "", string, string2, string3, retryFun, cancelFun);
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final DialogInterfaceC1561c createAlertDialog(@NotNull Context context, String str, @NotNull String str2, @NotNull String str3, @NotNull Function0<Unit> function0, String str4, @NotNull Function0<Unit> function02) {
        return INSTANCE.createAlertDialog(context, str, str2, str3, function0, str4, function02);
    }

    @JvmStatic
    public static final DialogInterfaceC1561c showNoInternetRetryDialog(@NotNull Context context, Function0<Unit> function0, @NotNull Function0<Unit> function02) {
        return INSTANCE.showNoInternetRetryDialog(context, function0, function02);
    }
}
