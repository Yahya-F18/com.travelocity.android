package ei2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.LodgingCardData;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import du3.C23268a;
import gb3.C29275d;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import p497oy.LodgingCard;
import p497oy.ProductCardContent;
import p497oy.ProductCardSheetListContent;
import p497oy.ProductCardSheetTabularContent;
import p497oy.ShoppingProductCardSheet;
import p607t1.C71330i;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingJoinListOverlaysContainer.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a;\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u0010\u001a\u00020\u00072\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0014\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u001a\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"", "actionId", "Lcd2/k;", "card", "", "isVisible", "Lkotlin/Function0;", "", "onClose", "q", "(Ljava/lang/String;Lcd2/k;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Loy/c1$l;", "contents", "Loy/c1$m0;", "overlay", "m", "(Ljava/util/List;Loy/c1$m0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Loy/ra$a;", "contentData", "x", "(Lkotlin/jvm/functions/Function0;Ljava/util/List;Loy/ra$a;Landroidx/compose/runtime/a;I)V", "Loy/za;", "cardListContent", "Loy/nb;", "cardSheetTabularContent", "z", "(Loy/za;Loy/nb;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "title", "subTitle", "B", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ei2.n */
/* loaded from: classes19.dex */
public final class C24846n {

    /* compiled from: ShoppingJoinListOverlaysContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodgingProductCard.summary.action.ShoppingJoinListOverlaysContainerKt$ShoppingJoinListOverlaysContainer$3$1", m123675f = "ShoppingJoinListOverlaysContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ei2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f89088d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCard.Action f89089e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f89090f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LodgingCard.Action action, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f89089e = action;
            this.f89090f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f89089e, this.f89090f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f89088d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LodgingCard.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = this.f89089e.getOnShoppingNavigateToOverlay();
            LodgingCard.Analytics1 analytics = onShoppingNavigateToOverlay != null ? onShoppingNavigateToOverlay.getAnalytics() : null;
            if (analytics != null) {
                InterfaceC74590v.a.m234672f(this.f89090f, analytics.getClientSideAnalytics().getReferrerId(), analytics.getClientSideAnalytics().getLinkName(), null, null, 12, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingJoinListOverlaysContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ei2.n$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f89091d;

        /* renamed from: e */
        public final /* synthetic */ String f89092e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f89093f;

        /* renamed from: g */
        public final /* synthetic */ ProductCardSheetListContent f89094g;

        /* renamed from: h */
        public final /* synthetic */ ProductCardSheetTabularContent f89095h;

        /* renamed from: i */
        public final /* synthetic */ List<LodgingCard.Content> f89096i;

        public b(String str, String str2, Function0<Unit> function0, ProductCardSheetListContent productCardSheetListContent, ProductCardSheetTabularContent productCardSheetTabularContent, List<LodgingCard.Content> list) {
            this.f89091d = str;
            this.f89092e = str2;
            this.f89093f = function0;
            this.f89094g = productCardSheetListContent;
            this.f89095h = productCardSheetTabularContent;
            this.f89096i = list;
        }

        /* renamed from: a */
        public final void m73719a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1288614525, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.ShoppingJoinOverlaySheet.<anonymous> (ShoppingJoinListOverlaysContainer.kt:119)");
            }
            String str = this.f89091d;
            String str2 = this.f89092e;
            Function0<Unit> function0 = this.f89093f;
            ProductCardSheetListContent productCardSheetListContent = this.f89094g;
            ProductCardSheetTabularContent productCardSheetTabularContent = this.f89095h;
            List<LodgingCard.Content> list = this.f89096i;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C24846n.m73689B(str, str2, function0, interfaceC3048a, 0);
            C24846n.m73718z(productCardSheetListContent, productCardSheetTabularContent, list, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m73719a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m73688A(ProductCardSheetListContent productCardSheetListContent, ProductCardSheetTabularContent productCardSheetTabularContent, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m73718z(productCardSheetListContent, productCardSheetTabularContent, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m73689B(String str, String str2, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        final String str3;
        final String str4;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1521306028);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            str4 = str2;
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1521306028, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.Toolbar (ShoppingJoinListOverlaysContainer.kt:160)");
            }
            function02 = function0;
            str3 = str;
            str4 = str2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29275d.m87111b(new EGDSToolBarAttributes(C2654u.m10476a(interfaceC3048aMo12172C, 0) ? EnumC54975x.f217496e : EnumC54975x.f217497f, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, null, false, C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048aMo12172C, 0), function0, 6, null), new EGDSToolBarTitleItem(str, str2, null, 4, null), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "ShoppingJoinListOverlayContainerTitle"), null, interfaceC3048a2, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24846n.m73690C(str3, str4, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m73690C(String str, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73689B(str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m73705m(final List<LodgingCard.Content> list, final LodgingCard.Overlay overlay, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        final Function0<Unit> function02;
        Object next;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(660114176);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(overlay) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) != 1170 || !interfaceC3048aMo12172C.mo12229d()) {
            if (i17 != 0) {
                z14 = false;
            }
            z15 = z14;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(587301434);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ei2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C24846n.m73706n();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            function02 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(660114176, i16, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.ShoppingJoinListOverlays (ShoppingJoinListOverlaysContainer.kt:83)");
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.m123810e(((LodgingCard.Content) next).getProductCardContent().getContentId(), overlay.getProductCardOverLay().getContentId())) {
                            break;
                        }
                    }
                }
                LodgingCard.Content content = (LodgingCard.Content) next;
                if (content != null) {
                    ProductCardContent.Content content2 = content.getProductCardContent().getContent();
                    if (z15) {
                        m73716x(function02, list, content2, interfaceC3048aMo12172C, ((i16 >> 9) & 14) | ((i16 << 3) & 112));
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F != null) {
                interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.k
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C24846n.m73707o(list, overlay, z15, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        interfaceC3048aMo12172C.mo12256p();
        z15 = z14;
        function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ei2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24846n.m73708p(list, overlay, z15, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m73706n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m73707o(List list, LodgingCard.Overlay overlay, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73705m(list, overlay, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m73708p(List list, LodgingCard.Overlay overlay, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73705m(list, overlay, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012c  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73709q(@org.jetbrains.annotations.NotNull final java.lang.String r14, final cd2.LodgingCardData r15, boolean r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.C24846n.m73709q(java.lang.String, cd2.k, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m73710r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m73711s(LodgingCard.Overlay overlay, Function0 function0, InterfaceC74590v interfaceC74590v) {
        ShoppingProductCardSheet shoppingProductCardSheet = overlay.getProductCardOverLay().getOverlay().getShoppingProductCardSheet();
        ShoppingProductCardSheet.CloseAnalytics closeAnalytics = shoppingProductCardSheet != null ? shoppingProductCardSheet.getCloseAnalytics() : null;
        if (closeAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, closeAnalytics.getReferrerId(), closeAnalytics.getLinkName(), null, null, 12, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m73712t(String str, LodgingCardData lodgingCardData, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73709q(str, lodgingCardData, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m73713u(String str, LodgingCardData lodgingCardData, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73709q(str, lodgingCardData, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m73714v(String str, LodgingCardData lodgingCardData, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73709q(str, lodgingCardData, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m73715w(String str, LodgingCardData lodgingCardData, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73709q(str, lodgingCardData, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0089 A[PHI: r11
  0x0089: PHI (r11v6 java.lang.String) = (r11v1 java.lang.String), (r11v7 java.lang.String) binds: [B:50:0x0093, B:44:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73716x(kotlin.jvm.functions.Function0<kotlin.Unit> r16, java.util.List<p497oy.LodgingCard.Content> r17, final p497oy.ProductCardContent.Content r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.C24846n.m73716x(kotlin.jvm.functions.Function0, java.util.List, oy.ra$a, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: y */
    public static final Unit m73717y(Function0 function0, List list, ProductCardContent.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73716x(function0, list, content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m73718z(final ProductCardSheetListContent productCardSheetListContent, final ProductCardSheetTabularContent productCardSheetTabularContent, final List<LodgingCard.Content> list, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        long jM47206S3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1888191307);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productCardSheetListContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productCardSheetTabularContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1888191307, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.ShoppingOverlayContainer (ShoppingJoinListOverlaysContainer.kt:133)");
            }
            boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "ShoppingOverlayContainerRoot"), 0.0f, 1, null);
            if (zM10476a) {
                interfaceC3048aMo12172C.mo12271u(-80895408);
                jM47206S3 = C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-80893768);
                jM47206S3 = C18516a.f60310a.m47206S3(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM6778d = C1882e.m6778d(modifierM7571f, jM47206S3, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(modifierM6778d, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (productCardSheetListContent != null) {
                interfaceC3048aMo12172C.mo12271u(-98828396);
                C24852t.m73725f(productCardSheetListContent, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (productCardSheetTabularContent != null) {
                interfaceC3048aMo12172C.mo12271u(-98610652);
                C24845m0.m73683y(list, productCardSheetTabularContent, interfaceC3048aMo12172C, ((i15 >> 6) & 14) | (i15 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-98455931);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24846n.m73688A(productCardSheetListContent, productCardSheetTabularContent, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
