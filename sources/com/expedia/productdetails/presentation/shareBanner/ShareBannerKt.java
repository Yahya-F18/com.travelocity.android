package com.expedia.productdetails.presentation.shareBanner;

import android.content.ContentResolver;
import android.content.Context;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareBanner.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailParamsState", "Lcom/expedia/productdetails/presentation/shareBanner/ShareBannerViewModel;", "viewModel", "", "ShareBanner", "(Ln0/d3;Lcom/expedia/productdetails/presentation/shareBanner/ShareBannerViewModel;Landroidx/compose/runtime/a;II)V", "", "showBanner", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ShareBannerKt {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShareBanner(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsInputState> r33, com.expedia.productdetails.presentation.shareBanner.ShareBannerViewModel r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.shareBanner.ShareBannerKt.ShareBanner(n0.d3, com.expedia.productdetails.presentation.shareBanner.ShareBannerViewModel, androidx.compose.runtime.a, int, int):void");
    }

    private static final boolean ShareBanner$lambda$0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 ShareBanner$lambda$3$lambda$2(final ShareBannerViewModel shareBannerViewModel, Context context, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        shareBannerViewModel.startDetection(contentResolver);
        return new InterfaceC53418c0() { // from class: com.expedia.productdetails.presentation.shareBanner.ShareBannerKt$ShareBanner$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                shareBannerViewModel.stopDetection();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBanner$lambda$4(InterfaceC53426d3 interfaceC53426d3, ShareBannerViewModel shareBannerViewModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShareBanner(interfaceC53426d3, shareBannerViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBanner$lambda$6$lambda$5(ShareBannerViewModel shareBannerViewModel) {
        shareBannerViewModel.hideShareBanner();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBanner$lambda$9(InterfaceC53426d3 interfaceC53426d3, ShareBannerViewModel shareBannerViewModel, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ShareBanner(interfaceC53426d3, shareBannerViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
