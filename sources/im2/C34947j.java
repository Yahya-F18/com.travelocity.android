package im2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import dm2.C22464h0;
import em2.C25173a;
import fm2.AbstractC27551b;
import fm2.AbstractC27554c;
import fm2.C27606t0;
import fm2.C27610u1;
import gm2.EnumC30365s;
import hq1.C32718a;
import im2.C34947j;
import java.util.List;
import jq1.EnumC37810k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.EnumC43634c;
import md0.EnumC46996bm;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoInfo;
import p453ns.ProductCategorizedContent;
import p453ns.ProductCategorizedImages;
import p453ns.ProductImage;
import p453ns.ProductImageInfo;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageAttributes;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import tm2.C73742t0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78228k;

/* compiled from: ProductGalleryFullScreenCarousel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aS\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001al\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a?\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lns/m$a;", "content", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Landroidx/media3/exoplayer/k;", "player", "", "isPinchToZoomEnabled", "Lkotlin/Function1;", "Lfm2/c;", "", "actionHandler", "h", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/foundation/pager/PagerState;Landroidx/media3/exoplayer/k;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lns/i;", "Lfm2/b;", "Lkotlin/ParameterName;", "name", "interaction", "m", "(ZLns/i;Landroidx/media3/exoplayer/k;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "isSwipeLeft", "Ljq1/k;", "imageSwipe", "x", "(ZLjq1/k;)Ljq1/k;", "Lem/s;", "item", "r", "(Landroidx/compose/ui/Modifier;Lem/s;Landroidx/media3/exoplayer/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: im2.j */
/* loaded from: classes2.dex */
public final class C34947j {

    /* compiled from: ProductGalleryFullScreenCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: im2.j$a */
    public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductCategorizedImages.CategoryContent> f133190d;

        /* renamed from: e */
        public final /* synthetic */ boolean f133191e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f133192f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f133193g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f133194h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<EnumC37810k> f133195i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ProductCategorizedImages.CategoryContent> list, boolean z14, InterfaceC4371k interfaceC4371k, Function1<? super AbstractC27554c, Unit> function1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<EnumC37810k> interfaceC53449i1) {
            this.f133190d = list;
            this.f133191e = z14;
            this.f133192f = interfaceC4371k;
            this.f133193g = function1;
            this.f133194h = interfaceC74590v;
            this.f133195i = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m104482i(String str, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, str);
            C77035t.m241666u0(semantics, "productGalleryFullScreenImageItemContainer");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m104483k(InterfaceC74590v interfaceC74590v, int i14, InterfaceC53449i1 interfaceC53449i1, AbstractC27551b interaction) {
            Intrinsics.checkNotNullParameter(interaction, "interaction");
            if (interaction instanceof AbstractC27551b.ImageSwipe) {
                C34947j.m104465j(interfaceC53449i1, C34947j.m104479x(((AbstractC27551b.ImageSwipe) interaction).getIsSwipeLeft(), C34947j.m104464i(interfaceC53449i1)));
            } else if (interaction instanceof AbstractC27551b.ImagePinch) {
                C27606t0.m82013d1(interfaceC74590v, C25173a.f90559a.m74841m(i14));
            } else {
                if (!(interaction instanceof AbstractC27551b.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                C27606t0.m82013d1(interfaceC74590v, C25173a.f90559a.m74829a(i14));
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m104484h(InterfaceC2296u HorizontalPager, final int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            ProductCategorizedImages.CategoryContent categoryContent;
            ProductCategorizedImages.CategoryContent categoryContent2;
            ProductCategorizedContent productCategorizedContent;
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1729847617, i15, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenCarousel.<anonymous> (ProductGalleryFullScreenCarousel.kt:77)");
            }
            List<ProductCategorizedImages.CategoryContent> list = this.f133190d;
            int size = list != null ? list.size() : 0;
            List<ProductCategorizedImages.CategoryContent> list2 = this.f133190d;
            ProductCategorizedContent productCategorizedContent2 = null;
            final String strM81997X0 = C27606t0.m81997X0(i14, size, (list2 == null || (categoryContent2 = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list2, i14)) == null || (productCategorizedContent = categoryContent2.getProductCategorizedContent()) == null) ? null : C22464h0.m65638b(productCategorizedContent), interfaceC3048a, (i15 >> 3) & 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-1913616106);
            boolean zMo12268t = interfaceC3048a.mo12268t(strM81997X0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: im2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34947j.a.m104482i(strM81997X0, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            boolean z14 = true;
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            List<ProductCategorizedImages.CategoryContent> list3 = this.f133190d;
            if (list3 != null && (categoryContent = (ProductCategorizedImages.CategoryContent) CollectionsKt.m123365x0(list3, i14)) != null) {
                productCategorizedContent2 = categoryContent.getProductCategorizedContent();
            }
            boolean z15 = this.f133191e;
            ProductCategorizedContent productCategorizedContent3 = productCategorizedContent2;
            InterfaceC4371k interfaceC4371k = this.f133192f;
            Function1<AbstractC27554c, Unit> function1 = this.f133193g;
            interfaceC3048a.mo12271u(-1913603374);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f133194h);
            if ((((i15 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12283y(i14)) && (i15 & 48) != 32) {
                z14 = false;
            }
            boolean z16 = z14 | zMo12203Q;
            final InterfaceC74590v interfaceC74590v = this.f133194h;
            final InterfaceC53449i1<EnumC37810k> interfaceC53449i1 = this.f133195i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: im2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34947j.a.m104483k(interfaceC74590v, i14, interfaceC53449i1, (AbstractC27551b) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C34947j.m104468m(z15, productCategorizedContent3, interfaceC4371k, modifierM241498f, function1, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m104484h(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m104463h(@NotNull final Modifier modifier, final List<ProductCategorizedImages.CategoryContent> list, @NotNull final PagerState pagerState, @NotNull final InterfaceC4371k player, final boolean z14, @NotNull final Function1<? super AbstractC27554c, Unit> actionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1763552863);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(player) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1763552863, i16, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.ProductGalleryFullScreenCarousel (ProductGalleryFullScreenCarousel.kt:64)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(270991202);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(EnumC37810k.f145263h, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM232451W = C73742t0.m232451W((EnumC43634c) interfaceC3048aMo12172C.mo12231e(C21585p.m63427h()));
            final Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(271002898);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(modifierM7352o);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: im2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34947j.m104466k(modifierM7352o, (Modifier) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2287l.m8566a(pagerState, C78228k.m245703f(modifier, zM232451W, (Function1) objMo12199O2, null, 4, null), null, null, 0, 0.0f, null, null, false, false, null, null, null, C76975c.m241308e(-1729847617, true, new a(list, z14, player, actionHandler, interfaceC74590vM234673a, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048a2, (i16 >> 6) & 14, 3072, 8188);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34947j.m104467l(modifier, list, pagerState, player, z14, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final EnumC37810k m104464i(InterfaceC53449i1<EnumC37810k> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: j */
    public static final void m104465j(InterfaceC53449i1<EnumC37810k> interfaceC53449i1, EnumC37810k enumC37810k) {
        interfaceC53449i1.setValue(enumC37810k);
    }

    /* renamed from: k */
    public static final Modifier m104466k(Modifier modifier, Modifier conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return modifier;
    }

    /* renamed from: l */
    public static final Unit m104467l(Modifier modifier, List list, PagerState pagerState, InterfaceC4371k interfaceC4371k, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104463h(modifier, list, pagerState, interfaceC4371k, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0174  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104468m(final boolean r23, final p453ns.ProductCategorizedContent r24, final androidx.media3.exoplayer.InterfaceC4371k r25, androidx.compose.p019ui.Modifier r26, final kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super fm2.AbstractC27551b, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.C34947j.m104468m(boolean, ns.i, androidx.media3.exoplayer.k, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final EGDSImageAttributes m104469n(ProductCategorizedContent productCategorizedContent) {
        ProductCategorizedContent.OnProductImageInfo onProductImageInfo;
        ProductImageInfo productImageInfo;
        ProductImageInfo.Image image;
        ProductImage productImage;
        EnumC46996bm aspectRatio = (productCategorizedContent == null || (onProductImageInfo = productCategorizedContent.getOnProductImageInfo()) == null || (productImageInfo = onProductImageInfo.getProductImageInfo()) == null || (image = productImageInfo.getImage()) == null || (productImage = image.getProductImage()) == null) ? null : productImage.getAspectRatio();
        EnumC62199a enumC62199a = EnumC62199a.f247572i;
        EnumC62199a enumC62199aM96930d = C32718a.m96930d(aspectRatio, enumC62199a);
        AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
        String strM65644h = productCategorizedContent != null ? C22464h0.m65644h(productCategorizedContent) : null;
        if (strM65644h == null) {
            strM65644h = "";
        }
        return new EGDSImageAttributes(new AbstractC62206h.Remote(strM65644h, false, null, false, 14, null), fillMaxWidth, enumC62199aM96930d, null, enumC62199aM96930d == enumC62199a ? EnumC62201c.f247587e : EnumC62201c.f247586d, 0, 40, null);
    }

    /* renamed from: o */
    public static final Unit m104470o(boolean z14, ProductCategorizedContent productCategorizedContent, InterfaceC4371k interfaceC4371k, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m104468m(z14, productCategorizedContent, interfaceC4371k, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m104471p(AbstractC27551b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m104472q(ProductCategorizedContent productCategorizedContent, Function1 function1) {
        if (productCategorizedContent != null && C22464h0.m65652p(productCategorizedContent)) {
            function1.invoke(new AbstractC27554c.ProductGalleryVideoTracking(productCategorizedContent != null ? C22464h0.m65649m(productCategorizedContent) : null, "Single Image View", null, null, EnumC30365s.f113629g, 12, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m104473r(Modifier modifier, final ProductVideoInfo productVideoInfo, final InterfaceC4371k interfaceC4371k, final Function1<? super AbstractC27554c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(500616032);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(productVideoInfo) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC4371k) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(500616032, i16, -1, "com.eg.shareduicomponents.product.gallery.fullscreen.VideoItemContent (ProductGalleryFullScreenCarousel.kt:203)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C27610u1.m82078A(productVideoInfo, interfaceC4371k, function1, interfaceC3048aMo12172C, (i16 >> 3) & 1022);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34947j.m104474s(modifier2, productVideoInfo, interfaceC4371k, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m104474s(Modifier modifier, ProductVideoInfo productVideoInfo, InterfaceC4371k interfaceC4371k, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m104473r(modifier, productVideoInfo, interfaceC4371k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final EnumC37810k m104479x(boolean z14, EnumC37810k enumC37810k) {
        if (z14) {
            EnumC37810k enumC37810k2 = EnumC37810k.f145259d;
            return enumC37810k == enumC37810k2 ? EnumC37810k.f145261f : enumC37810k2;
        }
        EnumC37810k enumC37810k3 = EnumC37810k.f145260e;
        return enumC37810k == enumC37810k3 ? EnumC37810k.f145262g : enumC37810k3;
    }
}
