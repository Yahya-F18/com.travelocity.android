package com.salesforce.marketingcloud.messages.iam;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.salesforce.marketingcloud.C20059R;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46077q;
import p423m3.InterfaceC46050j0;

@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/salesforce/marketingcloud/messages/iam/IamFullImageFillActivity;", "Lcom/salesforce/marketingcloud/messages/iam/IamFullscreenActivity;", "Lm3/j0;", "<init>", "()V", "", "h", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "Lm3/e2;", "insets", "onApplyWindowInsets", "(Landroid/view/View;Lm3/e2;)Lm3/e2;", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class IamFullImageFillActivity extends IamFullscreenActivity implements InterfaceC46050j0 {
    /* renamed from: h */
    private final void m58412h() {
        requestWindowFeature(1);
        getWindow().setFlags(1536, 1536);
        getWindow().getDecorView().setSystemUiVisibility(4098);
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
    }

    @Override // p423m3.InterfaceC46050j0
    @NotNull
    public C46032e2 onApplyWindowInsets(@NotNull View v14, @NotNull C46032e2 insets) throws Resources.NotFoundException {
        C46077q c46077qM145177e;
        Intrinsics.checkNotNullParameter(v14, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (!isFinishing() && insets.m145186n() && (c46077qM145177e = insets.m145177e()) != null) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(C20059R.dimen.mcsdk_iam_fif_content_padding_top);
            int iM145363d = c46077qM145177e.m145363d();
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(C20059R.dimen.mcsdk_iam_fif_content_padding_bottom);
            int iM145360a = c46077qM145177e.m145360a();
            View viewFindViewById = v14.findViewById(C20059R.id.mcsdk_iam_container);
            if (iM145363d >= dimensionPixelSize) {
                dimensionPixelSize = iM145363d;
            }
            if (iM145360a >= dimensionPixelSize2) {
                dimensionPixelSize2 = iM145360a;
            }
            viewFindViewById.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2);
        }
        C46032e2 c46032e2M145175c = insets.m145175c();
        Intrinsics.checkNotNullExpressionValue(c46032e2M145175c, "consumeSystemWindowInsets(...)");
        return c46032e2M145175c;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.IamFullscreenActivity, com.salesforce.marketingcloud.messages.iam.AbstractViewOnClickListenerC20232f, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        m58412h();
        super.onCreate(savedInstanceState);
        View view = this.f69088f;
        if (view != null) {
            C46023c1.m144960C0(view, this);
        }
    }
}
