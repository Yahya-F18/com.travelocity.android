package com.expedia.bookings.androidcommon.mojo.adapters.image;

import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62202d;
import qc3.EnumC62203e;

/* compiled from: MJImageView.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expediagroup/ui/platform/mojo/protocol/model/ImageElement;", "model", "", "MJImageView", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/ImageElement;Landroidx/compose/runtime/a;I)V", "Lqc3/f;", "getEGDSImageRoundCorner", "(Lcom/expediagroup/ui/platform/mojo/protocol/model/ImageElement;)Lqc3/f;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MJImageViewKt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MJImageView(@org.jetbrains.annotations.NotNull final com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.mojo.adapters.image.MJImageViewKt.MJImageView(com.expediagroup.ui.platform.mojo.protocol.model.ImageElement, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MJImageView$lambda$0(ImageElement imageElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MJImageView(imageElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    public static final EGDSImageRoundCorner getEGDSImageRoundCorner(@NotNull ImageElement model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ArrayList arrayList = new ArrayList();
        if (model.getRoundCorners() == null) {
            return new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null);
        }
        List<String> roundCorners = model.getRoundCorners();
        Intrinsics.m123812g(roundCorners);
        for (String str : roundCorners) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -1682792238:
                        if (str.equals("bottomLeft")) {
                            arrayList.add(EnumC62202d.f247595f);
                            break;
                        } else {
                            break;
                        }
                    case -1140120836:
                        if (str.equals("topLeft")) {
                            arrayList.add(EnumC62202d.f247600k);
                            break;
                        } else {
                            break;
                        }
                    case -978346553:
                        if (str.equals("topRight")) {
                            arrayList.add(EnumC62202d.f247601l);
                            break;
                        } else {
                            break;
                        }
                    case -621290831:
                        if (str.equals("bottomRight")) {
                            arrayList.add(EnumC62202d.f247596g);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return new EGDSImageRoundCorner(EnumC62203e.f247605f, arrayList);
    }
}
