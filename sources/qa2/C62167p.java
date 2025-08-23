package qa2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.location.GeofenceStatusCodes;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsHeading;
import i92.C33921a;
import i92.C33925e;
import i92.C33926f;
import java.util.List;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import nu.InsurtechProductCarousel;
import nu.InsurtechProductCarouselItem;
import p390ku.InsurtechStandardMessagingCard;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import sb3.EnumC68178c;
import tz2.InterfaceC74589u;

/* compiled from: InsurtechProductCollection.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a=\u0010\u001b\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aA\u0010 \u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b \u0010!\u001a?\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b$\u0010%\u001aG\u0010)\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00182\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b)\u0010*\u001a!\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lgu/d$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lke/s3;", "", "onItemClick", "s", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "J", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lnu/b2;", "data", "Ltz2/u;", "telemetryLog", "D", "(Landroidx/compose/ui/Modifier;Lnu/b2;Ltz2/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "heading", "G", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "Lnu/b2$b;", "list", "B", "(Ljava/util/List;Ltz2/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lnu/h2;", "item", "onClick", "w", "(Landroidx/compose/ui/Modifier;Lnu/h2;Ltz2/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "z", "(Landroidx/compose/foundation/layout/f1;Lnu/h2;Ltz2/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lku/r9$d;", OTUXParamsKeys.OT_UX_LINKS, "linkAction", "o", "(Lnu/h2;Ljava/util/List;Ltz2/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lku/r9$b;", "graphic", "u", "(Lku/r9$b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qa2.p */
/* loaded from: classes19.dex */
public final class C62167p {

    /* compiled from: InsurtechProductCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa2.p$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechProductCarouselItem f247238d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f247239e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f247240f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InsurtechProductCarouselItem insurtechProductCarouselItem, InterfaceC74589u interfaceC74589u, Function1<? super UiLinkAction, Unit> function1) {
            this.f247238d = insurtechProductCarouselItem;
            this.f247239e = interfaceC74589u;
            this.f247240f = function1;
        }

        /* renamed from: a */
        public final void m193681a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-85151530, i14, -1, "com.eg.shareduicomponents.insurtech.productCollection.ProductCollectionCard.<anonymous> (InsurtechProductCollection.kt:299)");
            }
            C62167p.m193680z(paddingValues, this.f247238d, this.f247239e, this.f247240f, interfaceC3048a, i14 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m193681a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechProductCollection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qa2.p$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<InsurtechProductCarousel.Item> f247241d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f247242e;

        /* renamed from: f */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f247243f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<InsurtechProductCarousel.Item> list, InterfaceC74589u interfaceC74589u, Function1<? super UiLinkAction, Unit> function1) {
            this.f247241d = list;
            this.f247242e = interfaceC74589u;
            this.f247243f = function1;
        }

        /* renamed from: a */
        public final void m193682a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(592593745, i15, -1, "com.eg.shareduicomponents.insurtech.productCollection.ProductCollectionCarousel.<anonymous> (InsurtechProductCollection.kt:250)");
            }
            InsurtechProductCarouselItem insurtechProductCarouselItem = this.f247241d.get(i14).getInsurtechProductCarouselItem();
            if (insurtechProductCarouselItem != null) {
                C62167p.m193677w(null, insurtechProductCarouselItem, this.f247242e, this.f247243f, interfaceC3048a, 0, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m193682a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m193642A(InterfaceC2006f1 interfaceC2006f1, InsurtechProductCarouselItem insurtechProductCarouselItem, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193680z(interfaceC2006f1, insurtechProductCarouselItem, interfaceC74589u, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193643B(final java.util.List<nu.InsurtechProductCarousel.Item> r24, tz2.InterfaceC74589u r25, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193643B(java.util.List, tz2.u, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m193644C(List list, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193643B(list, interfaceC74589u, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01af  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193645D(androidx.compose.p019ui.Modifier r17, nu.InsurtechProductCarousel r18, tz2.InterfaceC74589u r19, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193645D(androidx.compose.ui.Modifier, nu.b2, tz2.u, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m193646E(InterfaceC74589u interfaceC74589u) {
        C33925e.f128563a.m100893d(interfaceC74589u, new C33926f("PRODUCT_COLLECTION", "home", null, null, 12, null));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m193647F(Modifier modifier, InsurtechProductCarousel insurtechProductCarousel, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193645D(modifier, insurtechProductCarousel, interfaceC74589u, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m193648G(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(456186946);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(456186946, i15, -1, "com.eg.shareduicomponents.insurtech.productCollection.ProductCollectionHeading (InsurtechProductCollection.kt:184)");
            }
            um0 um0Var = um0.f202304k;
            EgdsHeading egdsHeading = new EgdsHeading(str, um0Var);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7351n(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "ProductCollectionCarouselTitle");
            interfaceC3048aMo12172C.mo12271u(-490740432);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qa2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62167p.m193649H((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), egdsHeading, null, um0Var, 0, interfaceC3048aMo12172C, 3072, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qa2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62167p.m193650I(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m193649H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m193650I(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m193648G(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m193651J(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2126445631);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2126445631, i16, -1, "com.eg.shareduicomponents.insurtech.productCollection.ProductCollectionSkeleton (InsurtechProductCollection.kt:130)");
            }
            modifier3 = modifier4;
            C18436j.m46020j(true, C2043r1.m7573h(C3519q2.m15206a(modifier4, "ProductCollectionCarouselLoading"), 0.0f, 1, null), null, null, EnumC68178c.f272728e, false, false, false, null, null, C62152a.f247184a.m193640a(), interfaceC3048aMo12172C, 24582, 6, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qa2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C62167p.m193652K(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m193652K(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193651J(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193669o(final nu.InsurtechProductCarouselItem r24, final java.util.List<p390ku.InsurtechStandardMessagingCard.Link> r25, tz2.InterfaceC74589u r26, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193669o(nu.h2, java.util.List, tz2.u, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m193670p(InsurtechStandardMessagingCard.Link link, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = link.getAction().getUiLinkAction().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(clearAndSetSemantics, accessibility);
        }
        C77035t.m241640h0(clearAndSetSemantics, true);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m193671q(InsurtechProductCarouselItem insurtechProductCarouselItem, InterfaceC74589u interfaceC74589u, Function1 function1) {
        UiLinkAction uiLinkAction;
        String value;
        InsurtechProductCarouselItem.LinkAction linkAction = insurtechProductCarouselItem.getLinkAction();
        if (linkAction != null && (uiLinkAction = linkAction.getUiLinkAction()) != null) {
            C33925e c33925e = C33925e.f128563a;
            HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
            if (httpURI == null || (value = httpURI.getValue()) == null) {
                value = "";
            }
            c33925e.m100893d(interfaceC74589u, new C33921a("PRODUCT_COLLECTION", "home", null, C41076s.m123584f(TuplesKt.m122991a("url", value)), 4, null));
            function1.invoke(uiLinkAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m193672r(InsurtechProductCarouselItem insurtechProductCarouselItem, List list, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193669o(insurtechProductCarouselItem, list, interfaceC74589u, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193673s(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<gu.InsurtechProductCollectionQuery.Data>> r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193673s(n0.d3, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m193674t(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193673s(interfaceC53426d3, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193675u(final p390ku.InsurtechStandardMessagingCard.Graphic r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193675u(ku.r9$b, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m193676v(InsurtechStandardMessagingCard.Graphic graphic, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193675u(graphic, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193677w(androidx.compose.p019ui.Modifier r21, final nu.InsurtechProductCarouselItem r22, tz2.InterfaceC74589u r23, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193677w(androidx.compose.ui.Modifier, nu.h2, tz2.u, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m193678x(InsurtechProductCarouselItem insurtechProductCarouselItem, InterfaceC74589u interfaceC74589u, Function1 function1) {
        UiLinkAction uiLinkAction;
        String value;
        InsurtechProductCarouselItem.LinkAction linkAction = insurtechProductCarouselItem.getLinkAction();
        if (linkAction != null && (uiLinkAction = linkAction.getUiLinkAction()) != null) {
            C33925e c33925e = C33925e.f128563a;
            HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
            if (httpURI == null || (value = httpURI.getValue()) == null) {
                value = "";
            }
            c33925e.m100893d(interfaceC74589u, new C33921a("PRODUCT_COLLECTION", "home", null, C41076s.m123584f(TuplesKt.m122991a("url", value)), 4, null));
            function1.invoke(uiLinkAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m193679y(Modifier modifier, InsurtechProductCarouselItem insurtechProductCarouselItem, InterfaceC74589u interfaceC74589u, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m193677w(modifier, insurtechProductCarouselItem, interfaceC74589u, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m193680z(final androidx.compose.foundation.layout.InterfaceC2006f1 r28, final nu.InsurtechProductCarouselItem r29, tz2.InterfaceC74589u r30, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qa2.C62167p.m193680z(androidx.compose.foundation.layout.f1, nu.h2, tz2.u, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
