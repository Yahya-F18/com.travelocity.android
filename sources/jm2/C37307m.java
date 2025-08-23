package jm2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b22.C5886h;
import bm2.C6738a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import db3.C21585p;
import dm2.C22473q;
import em2.C25173a;
import fm2.AbstractC27554c;
import fm2.C27606t0;
import gm2.EnumC30361o;
import gm2.ProductFullGalleryConfig;
import gm2.ProductFullGalleryData;
import gm2.ProductGalleryFullSheetData;
import hm2.C32394b;
import iz2.InterfaceC35841c;
import jm2.C37307m;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ls.ProductGalleryQuery;
import md0.ProductIdentifierInput;
import mo.RandomAccessOneQuery;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p453ns.ProductDialogToolbar;
import p453ns.ProductGalleryDialog;
import p453ns.ProductImageGallery;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: ProductGalleryFullSheet.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ae\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0000\u0018\u00010\u00172\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Luz2/d;", "Lls/a$b;", "result", "Lgm2/n;", "productGalleryFullSheetData", "Liz2/c;", "forceRefresh", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lfm2/c;", "", "actionHandler", "Lkotlin/Function0;", "onDismiss", PhoneLaunchActivity.TAG, "(Luz2/d;Lgm2/n;Liz2/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lmd0/jx2;", "productIdentifier", "Lgm2/k;", "fullGalleryData", "Lns/s;", "toolbarData", "Ln0/d3;", "Lmo/a$b;", "ugcdata", "e", "(Lmd0/jx2;Lgm2/k;Lns/s;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jm2.m */
/* loaded from: classes2.dex */
public final class C37307m {

    /* compiled from: ProductGalleryFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jm2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductGalleryQuery.Data> f143256d;

        /* renamed from: e */
        public final /* synthetic */ ProductGalleryFullSheetData f143257e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f143258f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f143259g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC35841c f143260h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d, ProductGalleryFullSheetData productGalleryFullSheetData, Function0<Unit> function0, Function1<? super AbstractC27554c, Unit> function1, InterfaceC35841c interfaceC35841c) {
            this.f143256d = abstractC76863d;
            this.f143257e = productGalleryFullSheetData;
            this.f143258f = function0;
            this.f143259g = function1;
            this.f143260h = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m111522i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m111523k(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m111524h(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3M26544h;
            ProductImageGallery.ThumbnailGalleryDialog thumbnailGalleryDialog;
            ProductGalleryDialog productGalleryDialog;
            ProductGalleryDialog.Toolbar toolbar;
            ProductGalleryQuery.ProductGallery productGallery;
            ProductImageGallery productImageGallery;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-92445031, i14, -1, "com.eg.shareduicomponents.product.gallery.fullsheet.ProductGalleryFullSheet.<anonymous> (ProductGalleryFullSheet.kt:71)");
            }
            AbstractC76863d<ProductGalleryQuery.Data> abstractC76863d = this.f143256d;
            if ((abstractC76863d instanceof AbstractC76863d.Success) || (abstractC76863d instanceof AbstractC76863d.Loading)) {
                interfaceC3048a.mo12271u(-280358510);
                interfaceC3048a.mo12271u(-1117422542);
                if (C6738a.m29134d((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()))) {
                    interfaceC53426d3M26544h = C5886h.m26544h("ugc_content_on_images_script_tpl", null, this.f143257e.getProductIdentifier(), null, false, null, null, interfaceC3048a, 6, 122);
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    interfaceC53426d3M26544h = null;
                }
                interfaceC3048a2.mo12262r();
                if (this.f143256d instanceof AbstractC76863d.Loading) {
                    interfaceC3048a2.mo12271u(-279926804);
                    C37315u.m111535h(this.f143257e.getProductName(), 0, this.f143258f, interfaceC3048a2, 0, 2);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-279642286);
                    ProductGalleryQuery.Data dataMo240752a = this.f143256d.mo240752a();
                    ProductImageGallery productImageGalleryM95943c = (dataMo240752a == null || (productGallery = dataMo240752a.getProductGallery()) == null || (productImageGallery = productGallery.getProductImageGallery()) == null) ? null : C32394b.m95943c(productImageGallery);
                    ProductDialogToolbar productDialogToolbar = (productImageGalleryM95943c == null || (thumbnailGalleryDialog = productImageGalleryM95943c.getThumbnailGalleryDialog()) == null || (productGalleryDialog = thumbnailGalleryDialog.getProductGalleryDialog()) == null || (toolbar = productGalleryDialog.getToolbar()) == null) ? null : toolbar.getProductDialogToolbar();
                    String productIdentifierId = productImageGalleryM95943c != null ? productImageGalleryM95943c.getProductIdentifierId() : null;
                    ProductIdentifierInput productIdentifier = this.f143257e.getProductIdentifier();
                    ProductFullGalleryData productFullGalleryDataM95944d = productImageGalleryM95943c != null ? C32394b.m95944d(productImageGalleryM95943c, productIdentifierId) : null;
                    Function1<AbstractC27554c, Unit> function1 = this.f143259g;
                    interfaceC3048a2.mo12271u(-1117374074);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(this.f143258f);
                    final Function0<Unit> function0 = this.f143258f;
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: jm2.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C37307m.a.m111522i(function0);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C37307m.m111513e(productIdentifier, productFullGalleryDataM95944d, productDialogToolbar, interfaceC53426d3M26544h, function1, (Function0) objMo12199O, interfaceC3048a3, 0);
                    interfaceC3048a2 = interfaceC3048a3;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(-1117424537);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-278647868);
                String productName = this.f143257e.getProductName();
                interfaceC3048a.mo12271u(-1117361848);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f143260h);
                final InterfaceC35841c interfaceC35841c = this.f143260h;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jm2.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C37307m.a.m111523k(interfaceC35841c);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C37300f.m111504d(productName, (Function0) objMo12199O2, this.f143258f, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m111524h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductGalleryFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jm2.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductIdentifierInput f143261d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC27554c.GalleryDialog f143262e;

        /* renamed from: f */
        public final /* synthetic */ ProductFullGalleryData f143263f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> f143264g;

        /* renamed from: h */
        public final /* synthetic */ ProductDialogToolbar f143265h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC27554c, Unit> f143266i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f143267j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f143268k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ProductIdentifierInput productIdentifierInput, AbstractC27554c.GalleryDialog galleryDialog, ProductFullGalleryData productFullGalleryData, InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3, ProductDialogToolbar productDialogToolbar, Function1<? super AbstractC27554c, Unit> function1, InterfaceC74590v interfaceC74590v, Function0<Unit> function0) {
            this.f143261d = productIdentifierInput;
            this.f143262e = galleryDialog;
            this.f143263f = productFullGalleryData;
            this.f143264g = interfaceC53426d3;
            this.f143265h = productDialogToolbar;
            this.f143266i = function1;
            this.f143267j = interfaceC74590v;
            this.f143268k = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m111526h(InterfaceC74590v interfaceC74590v, Function0 function0) {
            C27606t0.m82013d1(interfaceC74590v, C25173a.f90559a.m74830b());
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m111527g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2022338943, i14, -1, "com.eg.shareduicomponents.product.gallery.fullsheet.ProductGalleryFullSheet.<anonymous> (ProductGalleryFullSheet.kt:142)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "productFullGallery");
            ProductIdentifierInput productIdentifierInput = this.f143261d;
            String id4 = productIdentifierInput != null ? productIdentifierInput.getId() : null;
            if (id4 == null) {
                id4 = "";
            }
            String str = id4;
            ProductFullGalleryConfig productFullGalleryConfig = new ProductFullGalleryConfig(true, this.f143262e.getCurrentIndex(), this.f143262e.getProductGalleryListType(), this.f143262e.getSelectedLabel(), this.f143262e.getShowSeeAllReviewsButton(), this.f143262e.getNavigationIconData());
            ProductFullGalleryData productFullGalleryData = this.f143263f;
            InterfaceC53426d3<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3 = this.f143264g;
            ProductDialogToolbar productDialogToolbar = this.f143265h;
            ProductIdentifierInput productIdentifierInput2 = this.f143261d;
            Function1<AbstractC27554c, Unit> function1 = this.f143266i;
            interfaceC3048a.mo12271u(-1117301514);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f143267j) | interfaceC3048a.mo12268t(this.f143268k);
            final InterfaceC74590v interfaceC74590v = this.f143267j;
            final Function0<Unit> function0 = this.f143268k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jm2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37307m.b.m111526h(interfaceC74590v, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22473q.m65686x(modifierM15206a, productFullGalleryData, interfaceC53426d3, str, productDialogToolbar, productFullGalleryConfig, productIdentifierInput2, function1, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m111527g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m111513e(final ProductIdentifierInput productIdentifierInput, final ProductFullGalleryData productFullGalleryData, final ProductDialogToolbar productDialogToolbar, final InterfaceC53426d3<? extends AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC53426d3, final Function1<? super AbstractC27554c, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-290841409);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productIdentifierInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productFullGalleryData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productDialogToolbar) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-290841409, i15, -1, "com.eg.shareduicomponents.product.gallery.fullsheet.ProductGalleryFullSheet (ProductGalleryFullSheet.kt:131)");
            }
            C53482q.m167585a(C21585p.m63427h().m167645d(C43635d.m137068a(interfaceC3048aMo12172C, 0)), C76975c.m241308e(2022338943, true, new b(productIdentifierInput, new AbstractC27554c.GalleryDialog(EnumC30361o.f113617d, 0, null, false, null, 28, null), productFullGalleryData, interfaceC53426d3, productDialogToolbar, function1, C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())), function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jm2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37307m.m111518j(productIdentifierInput, productFullGalleryData, productDialogToolbar, interfaceC53426d3, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m111514f(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<ls.ProductGalleryQuery.Data> r22, @org.jetbrains.annotations.NotNull final gm2.ProductGalleryFullSheetData r23, iz2.InterfaceC35841c r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function1<? super fm2.AbstractC27554c, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jm2.C37307m.m111514f(uz2.d, gm2.n, iz2.c, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m111515g(AbstractC27554c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m111516h(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m111517i(AbstractC76863d abstractC76863d, ProductGalleryFullSheetData productGalleryFullSheetData, InterfaceC35841c interfaceC35841c, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m111514f(abstractC76863d, productGalleryFullSheetData, interfaceC35841c, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m111518j(ProductIdentifierInput productIdentifierInput, ProductFullGalleryData productFullGalleryData, ProductDialogToolbar productDialogToolbar, InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m111513e(productIdentifierInput, productFullGalleryData, productDialogToolbar, interfaceC53426d3, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
