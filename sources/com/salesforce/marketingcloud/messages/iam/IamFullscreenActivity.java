package com.salesforce.marketingcloud.messages.iam;

import android.R;
import android.app.PendingIntent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import p423m3.C46023c1;

/* loaded from: classes11.dex */
public class IamFullscreenActivity extends AbstractViewOnClickListenerC20232f {

    /* renamed from: f */
    protected View f69088f;

    /* renamed from: g */
    private C20237k f69089g;

    /* renamed from: h */
    private InAppMessage f69090h;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.IamFullscreenActivity$a */
    public static /* synthetic */ class C20217a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69091a;

        /* renamed from: b */
        static final /* synthetic */ int[] f69092b;

        static {
            int[] iArr = new int[InAppMessage.Type.values().length];
            f69092b = iArr;
            try {
                iArr[InAppMessage.Type.full.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69092b[InAppMessage.Type.fullImageFill.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[InAppMessage.LayoutOrder.values().length];
            f69091a = iArr2;
            try {
                iArr2[InAppMessage.LayoutOrder.ImageTitleBody.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69091a[InAppMessage.LayoutOrder.TitleImageBody.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    private int m58413a(InAppMessage inAppMessage) {
        int i14 = C20059R.layout.mcsdk_iam_full_inset_itb;
        int i15 = C20217a.f69092b[inAppMessage.type().ordinal()];
        if (i15 == 1) {
            int i16 = C20217a.f69091a[inAppMessage.layoutOrder().ordinal()];
            if (i16 == 1) {
                return (inAppMessage.media() == null || inAppMessage.media().size() != InAppMessage.Media.ImageSize.e2e) ? C20059R.layout.mcsdk_iam_full_inset_itb : C20059R.layout.mcsdk_iam_full_e2e_itb;
            }
            if (i16 == 2) {
                return (inAppMessage.media() == null || inAppMessage.media().size() != InAppMessage.Media.ImageSize.e2e) ? C20059R.layout.mcsdk_iam_full_inset_tib : C20059R.layout.mcsdk_iam_full_e2e_tib;
            }
        } else if (i15 == 2) {
            return (inAppMessage.media() == null || inAppMessage.media().size() != InAppMessage.Media.ImageSize.e2e) ? C20059R.layout.mcsdk_iam_fif_inset_itb : C20059R.layout.mcsdk_iam_fif_e2e_itb;
        }
        return i14;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo58410b(InAppMessage.Button button) throws PendingIntent.CanceledException {
        super.mo58410b(button);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, android.app.Activity
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.view.ComponentActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, android.view.View.OnClickListener
    public /* bridge */ /* synthetic */ void onClick(View view) throws PendingIntent.CanceledException {
        super.onClick(view);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        C20237k c20237k;
        super.onConfigurationChanged(configuration);
        InAppMessage inAppMessage = this.f69090h;
        if (inAppMessage == null || inAppMessage.type() != InAppMessage.Type.fullImageFill || configuration.orientation != 2 || (c20237k = this.f69089g) == null) {
            return;
        }
        c20237k.m58492a(C20236j.m58480a(c20237k.m58495c(), this.f69089g.m58494b()));
        finish();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isFinishing()) {
            return;
        }
        this.f69088f = findViewById(R.id.content);
        C20237k c20237kM58471c = m58471c();
        this.f69089g = c20237kM58471c;
        InAppMessage inAppMessageM58496d = c20237kM58471c.m58496d();
        this.f69090h = inAppMessageM58496d;
        setContentView(m58413a(inAppMessageM58496d));
        new C20231e(this, this.f69089g.m58502k()).m58460a(this.f69088f, this.f69089g);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        View view = this.f69088f;
        if (view != null) {
            C46023c1.m144960C0(view, null);
        }
        super.onDestroy();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout.SwipeDismissListener
    public /* bridge */ /* synthetic */ void onDismissed() {
        super.onDismissed();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public /* bridge */ /* synthetic */ void onRequestPermissionsResult(int i14, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i14, strArr, iArr);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout.SwipeDismissListener
    public /* bridge */ /* synthetic */ void onSwipeStarted() {
        super.onSwipeStarted();
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout.SwipeDismissListener
    public /* bridge */ /* synthetic */ void onViewSettled() {
        super.onViewSettled();
    }
}
