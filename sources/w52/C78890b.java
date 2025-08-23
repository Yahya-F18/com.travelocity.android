package w52;

import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p307i2.C33529t;
import p714wr.FlightsShoppingTextSectionFragment;
import qq1.C62919e0;

/* compiled from: FlightsStandardOfferTertiarySection.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lw52/d;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lw52/d;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w52.b */
/* loaded from: classes19.dex */
public final class C78890b {

    /* compiled from: FlightsStandardOfferTertiarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w52.b$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<FlightsShoppingTextSectionFragment.InlineContent> f323711d;

        public a(List<FlightsShoppingTextSectionFragment.InlineContent> list) {
            this.f323711d = list;
        }

        /* renamed from: a */
        public final void m247644a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(455498235, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsstandardoffercard.tertiary.FlightsStandardOfferTertiarySection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsStandardOfferTertiarySection.kt:34)");
            }
            Iterator<T> it = this.f323711d.iterator();
            while (it.hasNext()) {
                FlightsShoppingTextSectionFragment.OnEGDSStylizedText1 onEGDSStylizedText = ((FlightsShoppingTextSectionFragment.InlineContent) it.next()).getOnEGDSStylizedText();
                EgdsStylizedText egdsStylizedText = onEGDSStylizedText != null ? onEGDSStylizedText.getEgdsStylizedText() : null;
                interfaceC3048a.mo12271u(-2029028453);
                if (egdsStylizedText == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C62919e0.m195855b(Modifier.INSTANCE, egdsStylizedText, C33529t.INSTANCE.m99604b(), 2, 0, interfaceC3048a2, 3462, 16);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m247644a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247642b(@org.jetbrains.annotations.NotNull final w52.FlightsTertiarySectionContentData r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w52.C78890b.m247642b(w52.d, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m247643c(FlightsTertiarySectionContentData flightsTertiarySectionContentData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247642b(flightsTertiarySectionContentData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
