package com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42753b;

/* compiled from: SpannableTextAlignedCenterHorizontally.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\b\u0003\u001a=\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "Landroidx/compose/ui/layout/c1;", "placeables", "Ll2/b;", "constraints", "Lkotlin/Triple;", "", "", "b", "(Ljava/util/List;J)Lkotlin/Triple;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.a0 */
/* loaded from: classes18.dex */
public final class C9071a0 {
    /* renamed from: b */
    public static final Triple<Integer, Integer, List<Integer>> m35813b(List<? extends AbstractC3298c1> list, long j14) {
        ArrayList arrayList = new ArrayList();
        int iM123529p = C41063f.m123529p(list);
        int iM134727l = C42753b.m134727l(j14);
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        for (Object obj : list) {
            int i24 = i16 + 1;
            if (i16 < 0) {
                C41063f.m123537x();
            }
            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) obj;
            if (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + i17 > iM134727l && i18 != abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) {
                i14 += i19;
                arrayList.add(Integer.valueOf((iM134727l - i17) / 2));
                i19 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                i17 = 0;
            } else if (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() > i19) {
                i19 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
            i18 = abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            i17 += abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            if (i16 == iM123529p) {
                arrayList.add(Integer.valueOf((iM134727l - i17) / 2));
                i15 = i19;
            }
            if (i16 == iM123529p && i14 == 0) {
                arrayList.remove(0);
                arrayList.add(0);
                iM134727l = i17;
            }
            i16 = i24;
        }
        return new Triple<>(Integer.valueOf(i14 + i15), Integer.valueOf(iM134727l), arrayList);
    }
}
