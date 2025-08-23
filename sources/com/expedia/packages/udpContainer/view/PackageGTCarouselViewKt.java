package com.expedia.packages.udpContainer.view;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.udpContainer.handler.GTCarouselCallbackEventsKt;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerEvent;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.ProductShoppingCriteriaInput;
import zh2.AbstractC87369h;
import zh2.AbstractC87370i;

/* compiled from: PackageGTCarouselView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", "PackagesGTCarouselView", "(Lmd0/u40;Lmd0/ty2;Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackageGTCarouselViewKt {
    /* JADX WARN: Removed duplicated region for block: B:53:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PackagesGTCarouselView(@org.jetbrains.annotations.NotNull final md0.ContextInput r18, @org.jetbrains.annotations.NotNull final md0.ProductShoppingCriteriaInput r19, @org.jetbrains.annotations.NotNull final com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.udpContainer.view.PackageGTCarouselViewKt.PackagesGTCarouselView(md0.u40, md0.ty2, com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesGTCarouselView$lambda$1$lambda$0(AbstractC87369h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesGTCarouselView$lambda$3$lambda$2(PackageUDPContainerViewModel packageUDPContainerViewModel, AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC87370i.SummaryFooterViewButtonAction) {
            packageUDPContainerViewModel.getAction().invoke(new PackageUDPContainerEvent.GTCarouselInteractionEvents(GTCarouselCallbackEventsKt.toGTCarouselCallbackEvent((AbstractC87370i.SummaryFooterViewButtonAction) it)));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesGTCarouselView$lambda$6(ContextInput contextInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, PackageUDPContainerViewModel packageUDPContainerViewModel, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PackagesGTCarouselView(contextInput, productShoppingCriteriaInput, packageUDPContainerViewModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
