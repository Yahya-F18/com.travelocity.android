package h52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import e52.C24064h;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p714wr.FlightsDetailsAndFaresSection;
import p760y0.SnapshotStateMap;

/* compiled from: FlightsDetailsAndFaresSection.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¹\u0002\u0010%\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2$\b\u0002\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00152\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u001c\b\u0002\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020!\u0018\u00010\u00042\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u0006H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwr/v6;", "data", "Ly0/x;", "", "", "dialogState", "Lh52/c;", "messagingCardData", "Lkotlin/Function3;", "Llq/j;", "", "onToggleStatusChanged", "Lh52/y;", "journeyHeaderInformationData", "Lh52/b;", "faresInformationData", "addDivider", "Le52/h;", "actionHandler", "", "initialPageIndex", "Lh52/d;", "fareCardPaddingConfig", "selectedTabIndex", "isVariantPriceCTAPlacement", "isVerticalScroll", "faresOnFSRExperimentBucketValue", "expandedElements", "Lkotlin/Function2;", "", "onFabScrollToInfo", "Lmd0/cx0;", "pmpStates", "shouldHighlightFare", "searchFinishedWithError", "b", "(Landroidx/compose/ui/Modifier;Lwr/v6;Ly0/x;Lh52/c;Lkotlin/jvm/functions/Function3;Lh52/y;Lh52/b;ZLe52/h;ILh52/d;IZZILy0/x;Lkotlin/jvm/functions/Function2;Ly0/x;ZZLandroidx/compose/runtime/a;III)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h52.v */
/* loaded from: classes19.dex */
public final class C31399v {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:328:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93562b(androidx.compose.p019ui.Modifier r51, @org.jetbrains.annotations.NotNull final p714wr.FlightsDetailsAndFaresSection r52, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r53, h52.DnfFlightsMessagingCardData r54, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super java.lang.String, kotlin.Unit> r55, h52.C31402y r56, h52.DnfFlightsFaresInformationData r57, boolean r58, e52.C24064h r59, int r60, h52.FareCardPaddingConfig r61, int r62, boolean r63, boolean r64, int r65, p760y0.SnapshotStateMap<java.lang.Integer, java.lang.Boolean> r66, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Boolean, kotlin.Unit> r67, p760y0.SnapshotStateMap<java.lang.Integer, md0.cx0> r68, boolean r69, boolean r70, androidx.compose.runtime.InterfaceC3048a r71, final int r72, final int r73, final int r74) {
        /*
            Method dump skipped, instructions count: 1543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h52.C31399v.m93562b(androidx.compose.ui.Modifier, wr.v6, y0.x, h52.c, kotlin.jvm.functions.Function3, h52.y, h52.b, boolean, e52.h, int, h52.d, int, boolean, boolean, int, y0.x, kotlin.jvm.functions.Function2, y0.x, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m93563c(Modifier modifier, FlightsDetailsAndFaresSection flightsDetailsAndFaresSection, SnapshotStateMap snapshotStateMap, DnfFlightsMessagingCardData dnfFlightsMessagingCardData, Function3 function3, C31402y c31402y, DnfFlightsFaresInformationData dnfFlightsFaresInformationData, boolean z14, C24064h c24064h, int i14, FareCardPaddingConfig fareCardPaddingConfig, int i15, boolean z15, boolean z16, int i16, SnapshotStateMap snapshotStateMap2, Function2 function2, SnapshotStateMap snapshotStateMap3, boolean z17, boolean z18, int i17, int i18, int i19, InterfaceC3048a interfaceC3048a, int i24) {
        m93562b(modifier, flightsDetailsAndFaresSection, snapshotStateMap, dnfFlightsMessagingCardData, function3, c31402y, dnfFlightsFaresInformationData, z14, c24064h, i14, fareCardPaddingConfig, i15, z15, z16, i16, snapshotStateMap2, function2, snapshotStateMap3, z17, z18, interfaceC3048a, C53512x1.m167679a(i17 | 1), C53512x1.m167679a(i18), i19);
        return Unit.f159932a;
    }
}
