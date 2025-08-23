package com.expedia.bookings.utils;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.dialog.helper.UDSDialogDefaultHelper;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.squareup.picasso.C20383s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDialogWithImageHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/UDSDialogWithImageHelperImpl;", "Lcom/expedia/android/design/component/dialog/helper/UDSDialogDefaultHelper;", "Lcom/squareup/picasso/s;", "picasso", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "<init>", "(Lcom/squareup/picasso/s;Lcom/expedia/bookings/androidcommon/utils/UriProvider;)V", "Landroid/widget/LinearLayout;", "mainContainer", "", "imageUrl", "", "loadImageIfApplicable", "(Landroid/widget/LinearLayout;Ljava/lang/String;)V", "Lcom/squareup/picasso/s;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UDSDialogWithImageHelperImpl extends UDSDialogDefaultHelper {
    public static final int $stable = 8;

    @NotNull
    private final C20383s picasso;

    @NotNull
    private final UriProvider uriProvider;

    public UDSDialogWithImageHelperImpl(@NotNull C20383s picasso, @NotNull UriProvider uriProvider) {
        Intrinsics.checkNotNullParameter(picasso, "picasso");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        this.picasso = picasso;
        this.uriProvider = uriProvider;
    }

    @Override // com.expedia.android.design.component.dialog.helper.UDSDialogDefaultHelper
    public void loadImageIfApplicable(@NotNull LinearLayout mainContainer, String imageUrl) {
        Intrinsics.checkNotNullParameter(mainContainer, "mainContainer");
        if (imageUrl != null) {
            View viewFindViewById = mainContainer.findViewById(C9671R.id.dialog_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById;
            imageView.setVisibility(0);
            this.picasso.m59241o(this.uriProvider.parse(imageUrl)).m59274d().m59271a().m59277g(imageView);
        }
    }
}
