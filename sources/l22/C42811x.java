package l22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l22.C42811x;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.d01;
import q22.AncillaryCardActions;
import q22.PreLoadAncillaryCardSection;
import s22.C67121f;

/* compiled from: FlightsAncillaryCard.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aW\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/b01;", "ancillaryCriteria", "Lq22/f;", "actions", "", "inlineErrorMessage", "Lq22/p;", "preloadData", "", "sendTrackerEvents", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "b", "(Landroidx/compose/ui/Modifier;Lmd0/b01;Lq22/f;Ljava/lang/String;Lq22/p;ZLmd0/db3;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l22.x */
/* loaded from: classes19.dex */
public final class C42811x {

    /* compiled from: FlightsAncillaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l22.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AncillaryCardActions f170642d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingContextInput f170643e;

        /* renamed from: f */
        public final /* synthetic */ FlightsAncillaryCriteriaInput f170644f;

        /* renamed from: g */
        public final /* synthetic */ String f170645g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f170646h;

        /* renamed from: i */
        public final /* synthetic */ PreLoadAncillaryCardSection f170647i;

        /* renamed from: j */
        public final /* synthetic */ boolean f170648j;

        public a(AncillaryCardActions ancillaryCardActions, ShoppingContextInput shoppingContextInput, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, String str, InterfaceC53449i1<String> interfaceC53449i1, PreLoadAncillaryCardSection preLoadAncillaryCardSection, boolean z14) {
            this.f170642d = ancillaryCardActions;
            this.f170643e = shoppingContextInput;
            this.f170644f = flightsAncillaryCriteriaInput;
            this.f170645g = str;
            this.f170646h = interfaceC53449i1;
            this.f170647i = preLoadAncillaryCardSection;
            this.f170648j = z14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m135031k() {
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m135032m(AncillaryCardActions ancillaryCardActions, d01 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ancillaryCardActions.m193009h().invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m135033n(AncillaryCardActions ancillaryCardActions) {
            ancillaryCardActions.m193008g().invoke();
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m135034i(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1416390396, i14, -1, "com.eg.shareduicomponents.flights.ancillary.FlightsAncillaryCard.<anonymous>.<anonymous> (FlightsAncillaryCard.kt:33)");
            }
            Function0<Unit> function0M193011j = this.f170642d.m193011j();
            AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(this.f170643e);
            FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput = this.f170644f;
            String str = this.f170645g;
            InterfaceC53449i1<String> interfaceC53449i1 = this.f170646h;
            interfaceC3048a.mo12271u(-1267149146);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: l22.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42811x.a.m135031k();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            PreLoadAncillaryCardSection preLoadAncillaryCardSection = this.f170647i;
            interfaceC3048a.mo12271u(-1267144985);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f170642d);
            final AncillaryCardActions ancillaryCardActions = this.f170642d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: l22.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42811x.a.m135032m(ancillaryCardActions, (d01) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            boolean z14 = this.f170648j;
            interfaceC3048a.mo12271u(-1267140015);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f170642d);
            final AncillaryCardActions ancillaryCardActions2 = this.f170642d;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: l22.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42811x.a.m135033n(ancillaryCardActions2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C67121f.m210461b(null, flightsAncillaryCriteriaInput, abstractC46506w0M146519c, null, null, null, false, null, null, null, str, interfaceC53449i1, function0, function0M193011j, preLoadAncillaryCardSection, function1, z14, (Function0) objMo12199O3, interfaceC3048a, 0, 432, 1017);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m135034i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135026b(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final md0.FlightsAncillaryCriteriaInput r22, @org.jetbrains.annotations.NotNull final q22.AncillaryCardActions r23, java.lang.String r24, q22.PreLoadAncillaryCardSection r25, boolean r26, md0.ShoppingContextInput r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l22.C42811x.m135026b(androidx.compose.ui.Modifier, md0.b01, q22.f, java.lang.String, q22.p, boolean, md0.db3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m135027c(Modifier modifier, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, AncillaryCardActions ancillaryCardActions, String str, PreLoadAncillaryCardSection preLoadAncillaryCardSection, boolean z14, ShoppingContextInput shoppingContextInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135026b(modifier, flightsAncillaryCriteriaInput, ancillaryCardActions, str, preLoadAncillaryCardSection, z14, shoppingContextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
