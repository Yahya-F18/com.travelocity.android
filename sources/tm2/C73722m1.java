package tm2;

import androidx.compose.foundation.text.selection.C2638y;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingButton;
import p214em.ShoppingImage;
import p449nk.ProductLocationQuery;
import p497oy.ShoppingLink;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pk.ProductLocationAddress;
import qr1.C62963h;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tz2.AbstractC74583o;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ProductLocationMapSection.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aQ\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aM\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00072\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aA\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a/\u0010#\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\"H\u0007¢\u0006\u0004\b#\u0010$¨\u0006&²\u0006\f\u0010%\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lnk/b$b;", "data", "", "isRedesignEnabled", "Lkotlin/Function1;", "", "", "onMapClicked", "y", "(Landroidx/compose/ui/Modifier;Lnk/b$b;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "addressLine", "Lem/p0;", "staticMap", "Loy/ce;", "seeAllLinkData", "Lpk/b;", "productLocationAddress", "onClick", "I", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lem/p0;Loy/ce;Lpk/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lpk/y0$a;", "actions", "C", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Lpk/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/ui/Modifier;Lpk/b;Landroidx/compose/runtime/a;II)V", "mapClick", "N", "(Landroidx/compose/ui/Modifier;Lem/p0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lem/l0;", "mapExpandButtonData", "Lkotlin/Function0;", "u", "(Landroidx/compose/ui/Modifier;Lem/l0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isMapUpdateEnabled", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm2.m1 */
/* loaded from: classes2.dex */
public final class C73722m1 {

    /* compiled from: ProductLocationMapSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm2.m1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f297883d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f297884e;

        public a(String str, Modifier modifier) {
            this.f297883d = str;
            this.f297884e = modifier;
        }

        /* renamed from: a */
        public final void m232382a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2076171937, i14, -1, "com.eg.shareduicomponents.product.location.ProductLocationAddress.<anonymous>.<anonymous> (ProductLocationMapSection.kt:286)");
            }
            C18465v0.m46468a(this.f297883d, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(this.f297884e, "addressLine"), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232382a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductLocationMapSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tm2.m1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShoppingImage f297885d;

        /* renamed from: e */
        public final /* synthetic */ boolean f297886e;

        /* renamed from: f */
        public final /* synthetic */ ProductLocationAddress f297887f;

        /* renamed from: g */
        public final /* synthetic */ String f297888g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f297889h;

        /* renamed from: i */
        public final /* synthetic */ String f297890i;

        /* renamed from: j */
        public final /* synthetic */ String f297891j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ShoppingImage shoppingImage, boolean z14, ProductLocationAddress productLocationAddress, String str, Function1<? super String, Unit> function1, String str2, String str3) {
            this.f297885d = shoppingImage;
            this.f297886e = z14;
            this.f297887f = productLocationAddress;
            this.f297888g = str;
            this.f297889h = function1;
            this.f297890i = str2;
            this.f297891j = str3;
        }

        /* renamed from: i */
        public static final Unit m232385i(Function1 function1, String str) {
            function1.invoke(str);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m232386k(Function1 function1, String str) {
            function1.invoke(str);
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m232387h(androidx.compose.runtime.InterfaceC3048a r29, int r30) {
            /*
                Method dump skipped, instructions count: 520
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: tm2.C73722m1.b.m232387h(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232387h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m232339A(Lazy<Boolean> lazy) {
        return lazy.getValue().booleanValue();
    }

    /* renamed from: B */
    public static final Unit m232340B(Modifier modifier, ProductLocationQuery.Data data, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232380y(modifier, data, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013b  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232341C(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, final java.util.List<pk.ProductLocationStaticMap.Action> r36, final pk.ProductLocationAddress r37, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73722m1.m232341C(androidx.compose.ui.Modifier, java.lang.String, java.util.List, pk.b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: D */
    public static final Unit m232342D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m232343E(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + "   " + str2);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m232344F(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m232345G(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m232346H(Modifier modifier, String str, List list, ProductLocationAddress productLocationAddress, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232341C(modifier, str, list, productLocationAddress, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m232347I(@NotNull final Modifier modifier, @NotNull final String addressLine, final ShoppingImage shoppingImage, final ShoppingLink shoppingLink, final ProductLocationAddress productLocationAddress, @NotNull Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ProductLocationAddress productLocationAddress2;
        final Function1<? super String, Unit> function1;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(addressLine, "addressLine");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(157707799);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(addressLine) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingImage) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingLink) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            productLocationAddress2 = productLocationAddress;
            i15 |= interfaceC3048aMo12172C.mo12203Q(productLocationAddress2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            productLocationAddress2 = productLocationAddress;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = onClick;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(157707799, i16, -1, "com.eg.shareduicomponents.product.location.ProductLocationStaticMapV2 (ProductLocationMapSection.kt:117)");
            }
            boolean zM29131a = C6738a.m29131a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            final String text = shoppingLink != null ? shoppingLink.getText() : null;
            if (text == null) {
                text = "";
            }
            String actionId = shoppingLink != null ? shoppingLink.getActionId() : null;
            if (actionId == null) {
                actionId = "";
            }
            String imageActionId = shoppingImage != null ? shoppingImage.getImageActionId() : null;
            final String str = imageActionId != null ? imageActionId : "";
            interfaceC3048aMo12172C.mo12271u(1707335874);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: tm2.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73722m1.m232350L((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifier, true, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(1707337170);
            boolean zMo12268t = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(text);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: tm2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73722m1.m232351M(addressLine, text, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
            function1 = onClick;
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-1482038906, true, new b(shoppingImage, zM29131a, productLocationAddress2, text, onClick, actionId, str), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            interfaceC3048aMo12172C.mo12271u(1707421466);
            boolean zMo12268t2 = ((458752 & i16) == 131072) | interfaceC3048aMo12172C.mo12268t(str);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: tm2.x0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73722m1.m232348J(function1, str);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18436j.m46018h(eGDSCardAttributes, modifierM241495c, (Function0) objMo12199O3, interfaceC3048a2, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super String, Unit> function12 = function1;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73722m1.m232349K(modifier, addressLine, shoppingImage, shoppingLink, productLocationAddress, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m232348J(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m232349K(Modifier modifier, String str, ShoppingImage shoppingImage, ShoppingLink shoppingLink, ProductLocationAddress productLocationAddress, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232347I(modifier, str, shoppingImage, shoppingLink, productLocationAddress, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m232350L(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m232351M(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + "   " + str2);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232352N(androidx.compose.p019ui.Modifier r24, final p214em.ShoppingImage r25, boolean r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73722m1.m232352N(androidx.compose.ui.Modifier, em.p0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m232353O(Modifier modifier, ShoppingImage shoppingImage, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232352N(modifier, shoppingImage, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m232354P(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m232355Q(Modifier modifier, ShoppingImage shoppingImage, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232352N(modifier, shoppingImage, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m232374s(final Modifier modifier, final ProductLocationAddress productLocationAddress, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        List<String> listM188644a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1350961918);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(productLocationAddress) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1350961918, i16, -1, "com.eg.shareduicomponents.product.location.ProductLocationAddress (ProductLocationMapSection.kt:280)");
            }
            String strE0 = (productLocationAddress == null || (listM188644a = productLocationAddress.m188644a()) == null) ? null : CollectionsKt.m123302E0(listM188644a, ", ", null, null, 0, null, null, 62, null);
            if (strE0 != null) {
                C2638y.m10363b(null, C76975c.m241308e(-2076171937, true, new a(strE0, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73722m1.m232375t(modifier, productLocationAddress, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m232375t(Modifier modifier, ProductLocationAddress productLocationAddress, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m232374s(modifier, productLocationAddress, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m232376u(@NotNull final Modifier modifier, final ShoppingButton shoppingButton, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ShoppingButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-376697624);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-376697624, i15, -1, "com.eg.shareduicomponents.product.location.ProductLocationMapExpandButton (ProductLocationMapSection.kt:341)");
            }
            String token = (shoppingButton == null || (icon = shoppingButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(-315888084);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12262r();
            AbstractC82436f iconOnly = numM195972m != null ? new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
            interfaceC3048aMo12172C.mo12271u(-315882046);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingButton);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: tm2.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C73722m1.m232377v(shoppingButton, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
            AbstractC82441k.Overlay overlay = new AbstractC82441k.Overlay(EnumC82438h.f340256j);
            interfaceC3048aMo12172C.mo12271u(-315873857);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: tm2.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C73722m1.m232378w(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(overlay, (Function0) objMo12199O2, modifierM241498f, iconOnly, null, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1008);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tm2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C73722m1.m232379x(modifier, shoppingButton, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m232377v(ShoppingButton shoppingButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        String accessibility = shoppingButton != null ? shoppingButton.getAccessibility() : null;
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m232378w(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m232379x(Modifier modifier, ShoppingButton shoppingButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m232376u(modifier, shoppingButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ff  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232380y(androidx.compose.p019ui.Modifier r22, final p449nk.ProductLocationQuery.Data r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm2.C73722m1.m232380y(androidx.compose.ui.Modifier, nk.b$b, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final boolean m232381z(AbstractC74583o abstractC74583o) {
        return C6738a.m29137g(abstractC74583o);
    }
}
