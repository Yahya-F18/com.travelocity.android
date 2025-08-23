package com.salesforce.marketingcloud.messages.iam;

import android.R;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class IamModalActivity extends AbstractViewOnClickListenerC20232f implements View.OnClickListener {

    /* renamed from: com.salesforce.marketingcloud.messages.iam.IamModalActivity$a */
    public static /* synthetic */ class C20218a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69093a;

        static {
            int[] iArr = new int[InAppMessage.LayoutOrder.values().length];
            f69093a = iArr;
            try {
                iArr[InAppMessage.LayoutOrder.ImageTitleBody.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69093a[InAppMessage.LayoutOrder.TitleImageBody.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public int m58414a(InAppMessage inAppMessage) {
        int i14 = C20059R.layout.mcsdk_iam_modal_inset_itb;
        InAppMessage.Media media = inAppMessage.media();
        int i15 = C20218a.f69093a[inAppMessage.layoutOrder().ordinal()];
        return i15 != 1 ? i15 != 2 ? i14 : (media == null || media.size() != InAppMessage.Media.ImageSize.e2e) ? C20059R.layout.mcsdk_iam_modal_inset_tib : C20059R.layout.mcsdk_iam_modal_e2e_tib : (media == null || media.size() != InAppMessage.Media.ImageSize.e2e) ? C20059R.layout.mcsdk_iam_modal_inset_itb : C20059R.layout.mcsdk_iam_modal_e2e_itb;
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

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isFinishing()) {
            return;
        }
        setContentView(m58414a(m58471c().m58496d()));
        new C20238l(this, m58471c().m58502k()).m58460a(findViewById(R.id.content), m58471c());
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
