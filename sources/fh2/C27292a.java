package fh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q71.Event;
import q71.Experience;
import q71.PriceInsightModuleFailed;
import r71.PriceInsightModulePresented;
import tz2.InterfaceC74590v;

/* compiled from: TrackPriceInsights.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a!\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ltz2/v;", "", "payload", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;)V", "b", "", "expanded", "Lsy/jd;", "expandoCard", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;ZLsy/jd;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh2.a */
/* loaded from: classes19.dex */
public final class C27292a {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r1
  0x0023: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:17:0x0035, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81146a(@org.jetbrains.annotations.NotNull tz2.InterfaceC74590v r9, boolean r10, @org.jetbrains.annotations.NotNull sy.PriceInsightExpandoCard r11) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "expandoCard"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = ""
            r1 = 0
            if (r10 == 0) goto L25
            sy.jd$b r10 = r11.getExpandAnalytics()
            if (r10 == 0) goto L1f
            ke.l r10 = r10.getClientSideAnalytics()
            if (r10 == 0) goto L1f
            java.lang.String r1 = r10.getReferrerId()
        L1f:
            if (r1 != 0) goto L23
        L21:
            r3 = r0
            goto L38
        L23:
            r3 = r1
            goto L38
        L25:
            sy.jd$a r10 = r11.getCollapseAnalytics()
            if (r10 == 0) goto L35
            ke.l r10 = r10.getClientSideAnalytics()
            if (r10 == 0) goto L35
            java.lang.String r1 = r10.getReferrerId()
        L35:
            if (r1 != 0) goto L23
            goto L21
        L38:
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r2 = r9
            tz2.InterfaceC74590v.a.m234672f(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fh2.C27292a.m81146a(tz2.v, boolean, sy.jd):void");
    }

    /* renamed from: b */
    public static final void m81147b(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(PriceInsightModuleFailed.INSTANCE.m193479a(Event.INSTANCE.m193475a().m193474a(), Experience.INSTANCE.m193477a("Product Details").m193476a()).m193478a(), str);
    }

    /* renamed from: c */
    public static final void m81148c(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(PriceInsightModulePresented.INSTANCE.m198561a(r71.Event.INSTANCE.m198557a().m198556a(), r71.Experience.INSTANCE.m198559a("Product Details").m198558a()).m198560a(), str);
    }
}
