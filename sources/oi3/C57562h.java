package oi3;

import android.app.Dialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.FragmentActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.FacebookException;
import com.facebook.internal.DialogC18627a;
import com.facebook.internal.WebDialog;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: FacebookDialogFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \t2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J#\u0010\u0016\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\bR$\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Loi3/h;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "e", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onResume", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", "values", "Lcom/facebook/FacebookException;", "error", "h", "(Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "m", "d", "Landroid/app/Dialog;", "getInnerDialog", "()Landroid/app/Dialog;", "n", "(Landroid/app/Dialog;)V", "innerDialog", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.h */
/* loaded from: classes8.dex */
public final class C57562h extends DialogInterfaceOnCancelListenerC4017l {

    /* renamed from: d, reason: from kotlin metadata */
    public Dialog innerDialog;

    /* renamed from: f */
    public static final void m179879f(C57562h this$0, Bundle bundle, FacebookException facebookException) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m179882h(bundle, facebookException);
    }

    /* renamed from: g */
    public static final void m179880g(C57562h this$0, Bundle bundle, FacebookException facebookException) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m179883m(bundle);
    }

    /* renamed from: e */
    public final void m179881e() throws PackageManager.NameNotFoundException {
        FragmentActivity activity;
        WebDialog webDialogM48995a;
        if (this.innerDialog == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            C57555d0 c57555d0 = C57555d0.f228766a;
            Intrinsics.checkNotNullExpressionValue(intent, "intent");
            Bundle bundleM179828v = C57555d0.m179828v(intent);
            if (bundleM179828v != null ? bundleM179828v.getBoolean("is_fallback", false) : false) {
                String string = bundleM179828v != null ? bundleM179828v.getString("url") : null;
                if (C57569k0.m179918X(string)) {
                    C57569k0.m179928e0("FacebookDialogFragment", "Cannot start a fallback WebDialog with an empty/missing 'url'");
                    activity.finish();
                    return;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{C18749v.m49443m()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                DialogC18627a.Companion companion = DialogC18627a.INSTANCE;
                if (string == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                webDialogM48995a = companion.m48995a(activity, string, str);
                webDialogM48995a.m48964B(new WebDialog.InterfaceC18624d() { // from class: oi3.g
                    @Override // com.facebook.internal.WebDialog.InterfaceC18624d
                    /* renamed from: a */
                    public final void mo48988a(Bundle bundle, FacebookException facebookException) {
                        C57562h.m179880g(this.f228793a, bundle, facebookException);
                    }
                });
            } else {
                String string2 = bundleM179828v == null ? null : bundleM179828v.getString("action");
                Bundle bundle = bundleM179828v != null ? bundleM179828v.getBundle(Navigation.CAR_SEARCH_PARAMS) : null;
                if (C57569k0.m179918X(string2)) {
                    C57569k0.m179928e0("FacebookDialogFragment", "Cannot start a WebDialog with an empty/missing 'actionName'");
                    activity.finish();
                    return;
                } else {
                    if (string2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    webDialogM48995a = new WebDialog.C18621a(activity, string2, bundle).m48982h(new WebDialog.InterfaceC18624d() { // from class: oi3.f
                        @Override // com.facebook.internal.WebDialog.InterfaceC18624d
                        /* renamed from: a */
                        public final void mo48988a(Bundle bundle2, FacebookException facebookException) {
                            C57562h.m179879f(this.f228790a, bundle2, facebookException);
                        }
                    }).mo48975a();
                }
            }
            this.innerDialog = webDialogM48995a;
        }
    }

    /* renamed from: h */
    public final void m179882h(Bundle values, FacebookException error) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        C57555d0 c57555d0 = C57555d0.f228766a;
        Intent intent = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "fragmentActivity.intent");
        activity.setResult(error == null ? -1 : 0, C57555d0.m179821m(intent, values, error));
        activity.finish();
    }

    /* renamed from: m */
    public final void m179883m(Bundle values) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent();
        if (values == null) {
            values = new Bundle();
        }
        intent.putExtras(values);
        activity.setResult(-1, intent);
        activity.finish();
    }

    /* renamed from: n */
    public final void m179884n(Dialog dialog) {
        this.innerDialog = dialog;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if ((this.innerDialog instanceof WebDialog) && isResumed()) {
            Dialog dialog = this.innerDialog;
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((WebDialog) dialog).m48972x();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) throws PackageManager.NameNotFoundException {
        super.onCreate(savedInstanceState);
        m179881e();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = this.innerDialog;
        if (dialog != null) {
            if (dialog != null) {
                return dialog;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.app.Dialog");
        }
        m179882h(null, null);
        setShowsDialog(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = this.innerDialog;
        if (dialog instanceof WebDialog) {
            if (dialog == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.WebDialog");
            }
            ((WebDialog) dialog).m48972x();
        }
    }
}
