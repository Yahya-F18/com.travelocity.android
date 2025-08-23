package com.expedia.packages.udpContainer.view;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.network.extensions.PackagesUdpExtensions;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEvent;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewState;
import fk2.AbstractC27433b;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.MultiItemProductsInput;
import md0.ShoppedProductInput;

/* compiled from: PackageOneKeyLoyaltyBannerView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;", "state", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "primers", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "PackagesOneKeyLoyaltyBanner", "(Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewState;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "shoppingPathPrimers", "Lmd0/jd2;", "toMultiItemProductsInput", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)Lmd0/jd2;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageOneKeyLoyaltyBannerViewKt {
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PackagesOneKeyLoyaltyBanner(@org.jetbrains.annotations.NotNull final com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewState r22, @org.jetbrains.annotations.NotNull final com.expedia.packages.shared.data.ShoppingPathPrimers r23, @org.jetbrains.annotations.NotNull final com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udpContainer.view.PackageOneKeyLoyaltyBannerViewKt.PackagesOneKeyLoyaltyBanner(com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewState, com.expedia.packages.shared.data.ShoppingPathPrimers, com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesOneKeyLoyaltyBanner$lambda$3$lambda$2(PackageUDPContainerViewModel packageUDPContainerViewModel, Context context, AbstractC27433b interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        if (interaction instanceof AbstractC27433b.oneKeyButtonClick) {
            String onButtonClickResourceString = ((AbstractC27433b.oneKeyButtonClick) interaction).getOnButtonClickResourceString();
            if (onButtonClickResourceString != null) {
                packageUDPContainerViewModel.getAction().invoke(new PackageUDPContainerEvent.OneKeyLoyaltyBannerInteractionEvent(onButtonClickResourceString, context));
            }
        } else {
            if (!(interaction instanceof AbstractC27433b.oneKeyLinkClick)) {
                throw new NoWhenBranchMatchedException();
            }
            String onLinkClickResource = ((AbstractC27433b.oneKeyLinkClick) interaction).getOnLinkClickResource();
            if (onLinkClickResource != null) {
                packageUDPContainerViewModel.getAction().invoke(new PackageUDPContainerEvent.OneKeyLoyaltyBannerInteractionEvent(onLinkClickResource, context));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesOneKeyLoyaltyBanner$lambda$4(PackageUDPContainerViewState packageUDPContainerViewState, ShoppingPathPrimers shoppingPathPrimers, PackageUDPContainerViewModel packageUDPContainerViewModel, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PackagesOneKeyLoyaltyBanner(packageUDPContainerViewState, shoppingPathPrimers, packageUDPContainerViewModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final MultiItemProductsInput toMultiItemProductsInput(ShoppingPathPrimers shoppingPathPrimers) {
        ShoppedProductInput shoppedProductInput;
        List<ShoppedProductInput> shoppedProducts = PackagesUdpExtensions.INSTANCE.getShoppedProducts(shoppingPathPrimers);
        if (shoppedProducts == null || (shoppedProductInput = (ShoppedProductInput) CollectionsKt.m123365x0(shoppedProducts, 0)) == null) {
            return null;
        }
        return shoppedProductInput.getProducts();
    }
}
