package com.expedia.hotels.searchresults.prebundle;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ee2.C24660q;
import ee2.PBBundledEntryCardAction;
import ee2.PBBundledEntryCardAnalytics;
import ee2.PBBundledEntryCardVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PBPackageEntryCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PBPackageEntryCard$Content$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ PBPackageEntryCard this$0;

    public PBPackageEntryCard$Content$1$1(PBPackageEntryCard pBPackageEntryCard) {
        this.this$0 = pBPackageEntryCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(PBPackageEntryCard pBPackageEntryCard, PBBundledEntryCardAction buttonAction) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        pBPackageEntryCard.getOnExploreClick().invoke(buttonAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(PBPackageEntryCard pBPackageEntryCard, PBBundledEntryCardVO it) {
        Intrinsics.checkNotNullParameter(it, "it");
        pBPackageEntryCard.getOnDataReceived().invoke(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(PBPackageEntryCard pBPackageEntryCard, PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics) {
        if (pBBundledEntryCardAnalytics != null) {
            pBPackageEntryCard.getOnBannerShown().invoke(pBBundledEntryCardAnalytics);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1179224806, i14, -1, "com.expedia.hotels.searchresults.prebundle.PBPackageEntryCard.Content.<anonymous>.<anonymous> (PBPackageEntryCard.kt:38)");
        }
        String sessionID = this.this$0.getSessionID();
        interfaceC3048a.mo12271u(582677140);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final PBPackageEntryCard pBPackageEntryCard = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PBPackageEntryCard$Content$1$1.invoke$lambda$1$lambda$0(pBPackageEntryCard, (PBBundledEntryCardAction) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(582686842);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
        final PBPackageEntryCard pBPackageEntryCard2 = this.this$0;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PBPackageEntryCard$Content$1$1.invoke$lambda$3$lambda$2(pBPackageEntryCard2, (PBBundledEntryCardVO) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function12 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(582682063);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
        final PBPackageEntryCard pBPackageEntryCard3 = this.this$0;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.hotels.searchresults.prebundle.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PBPackageEntryCard$Content$1$1.invoke$lambda$6$lambda$5(pBPackageEntryCard3, (PBBundledEntryCardAnalytics) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C24660q.m72921o(sessionID, null, null, function1, null, null, function12, (Function1) objMo12199O3, interfaceC3048a, 0, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
