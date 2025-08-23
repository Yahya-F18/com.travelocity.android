package com.expedia.bookings.storefront.sponsoredcontent;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SponsoredContentClickActionHandler.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.bookings.storefront.sponsoredcontent.SponsoredContentClickActionHandlerImpl$handleSponsoredAdsClickAction$adjustedUrl$1 */
/* loaded from: classes5.dex */
public /* synthetic */ class C12705x61b92851 extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
    public C12705x61b92851(Object obj) {
        super(2, obj, SponsoredContentClickActionHandlerImpl.class, "sendCustomActionToRum", "sendCustomActionToRum(Ljava/lang/String;Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke2(str, map);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p04, Map<String, ? extends Object> p14) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        Intrinsics.checkNotNullParameter(p14, "p1");
        ((SponsoredContentClickActionHandlerImpl) this.receiver).sendCustomActionToRum(p04, p14);
    }
}
