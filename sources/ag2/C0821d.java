package ag2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import iz2.InterfaceC35840b;
import jf2.C36589b;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qr1.C62959d;
import qr1.C62965j;
import qr1.C62970o;
import rz2.C66903q;
import tb2.C72080x;
import tb2.LodgingMessagingResultData;
import tz2.InterfaceC74591w;

/* compiled from: PropertyLevelOffersMessage.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltb2/e;", "data", "Lkotlin/Function1;", "Liz2/b;", "", "Lcom/eg/shareduicomponents/lodging/common/messagingcard/LinkActionClick;", "onLinkActionClick", "b", "(Landroidx/compose/ui/Modifier;Ltb2/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ag2.d */
/* loaded from: classes19.dex */
public final class C0821d {

    /* compiled from: PropertyLevelOffersMessage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ag2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f4050d;

        /* renamed from: e */
        public final /* synthetic */ LodgingMessagingResultData f4051e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC35840b, Unit> f4052f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, LodgingMessagingResultData lodgingMessagingResultData, Function1<? super InterfaceC35840b, Unit> function1) {
            this.f4050d = modifier;
            this.f4051e = lodgingMessagingResultData;
            this.f4052f = function1;
        }

        /* renamed from: a */
        public final void m2665a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-942958929, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.offers.PropertyLevelOffersMessage.<anonymous> (PropertyLevelOffersMessage.kt:48)");
            }
            C72080x.m224892B(this.f4050d.then(C3519q2.m15206a(Modifier.INSTANCE, "propertyLevelOffersMessage")), this.f4051e, null, 0.0f, null, this.f4052f, interfaceC3048a, ((C62970o.f251191d | C62959d.f251130g) | C62965j.f251167c) << 3, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m2665a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m2663b(Modifier modifier, final LodgingMessagingResultData lodgingMessagingResultData, @NotNull final Function1<? super InterfaceC35840b, Unit> onLinkActionClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(onLinkActionClick, "onLinkActionClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1291853329);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingMessagingResultData) : interfaceC3048aMo12172C.mo12203Q(lodgingMessagingResultData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkActionClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1291853329, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.offers.PropertyLevelOffersMessage (PropertyLevelOffersMessage.kt:46)");
            }
            C53482q.m167585a(C66903q.m209722U().m167645d(new C36589b((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()))), C76975c.m241308e(-942958929, true, new a(modifier, lodgingMessagingResultData, onLinkActionClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ag2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0821d.m2664c(modifier2, lodgingMessagingResultData, onLinkActionClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m2664c(Modifier modifier, LodgingMessagingResultData lodgingMessagingResultData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2663b(modifier, lodgingMessagingResultData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
